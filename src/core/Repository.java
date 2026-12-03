package core;

import dsa.Commit;
import dsa.CustomHashMap;
import dsa.HashUtil;
import dsa.MerkleTree;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Repository implements Serializable {
    private CustomHashMap<String, String> stagingArea = new CustomHashMap<>();
    private List<String> stagedFiles = new ArrayList<>();
    private CustomHashMap<String, Commit> branches = new CustomHashMap<>();
    private String currentBranch = "main";
    private Commit head = null;

    public void init() {
        File dir = new File(".ibigit");
        if (dir.exists()) {
            System.out.println("Ibigit repository already exists in .ibigit");
            return;
        }
        dir.mkdir();
        branches.put("main", null);
        System.out.println("Initialized empty Ibigit repository in .ibigit");
    }

    public void add(String filePath) throws Exception {
        Path path = Path.of(filePath);
        if (!Files.exists(path)) {
            System.out.println("File not found: " + filePath);
            return;
        }
        String content = Files.readString(path);
        String hash = HashUtil.sha256(content);
        stagingArea.put(filePath, hash);
        if (!stagedFiles.contains(filePath)) {
            stagedFiles.add(filePath);
        }
        System.out.println("Staged: " + filePath);
    }

    public void commit(String message) throws Exception {
        if (stagedFiles.isEmpty()) {
            System.out.println("Nothing to commit. Please add files first.");
            return;
        }
        List<String> hashes = new ArrayList<>();
        CustomHashMap<String, String> snapshot = new CustomHashMap<>();
        for (String fileName : stagedFiles) {
            String hash = stagingArea.get(fileName);
            hashes.add(hash);
            snapshot.put(fileName, hash);
        }
        String merkleRoot = MerkleTree.buildRoot(hashes);
        Commit newCommit = new Commit(message, merkleRoot, head, snapshot);

        head = newCommit;
        branches.put(currentBranch, newCommit);
        stagingArea = new CustomHashMap<>();
        stagedFiles.clear();
        System.out.println("Committed [" + newCommit.id.substring(0, 7) + "]: " + message);
    }

    public void log() {
        Commit current = head;
        if (current == null) {
            System.out.println("No commits yet.");
            return;
        }
        while (current != null) {
            System.out.println("Commit: " + current.id.substring(0, 7) + " | " + current.message + " | " + current.timestamp);
            current = current.parent;
        }
    }

    public void branch(String branchName) {
        if (branches.containsKey(branchName)) {
            System.out.println("Branch already exists: " + branchName);
            return;
        }
        branches.put(branchName, head);
        System.out.println("Created branch: " + branchName);
    }

    public void checkout(String branchName) {
        if (!branches.containsKey(branchName)) {
            System.out.println("Branch does not exist: " + branchName);
            return;
        }
        currentBranch = branchName;
        head = branches.get(branchName);
        System.out.println("Switched to branch: " + branchName);
    }

    public void merge(String otherBranch) throws Exception {
        if (!branches.containsKey(otherBranch)) {
            System.out.println("Branch does not exist: " + otherBranch);
            return;
        }
        if (otherBranch.equals(currentBranch)) {
            System.out.println("Cannot merge a branch into itself.");
            return;
        }
        Commit otherHead = branches.get(otherBranch);
        if (otherHead == null) {
            System.out.println("Nothing to merge from: " + otherBranch);
            return;
        }

        String mergeMessage = "Merged " + otherBranch + " into " + currentBranch;
        String baseRoot = (head != null) ? head.merkleRoot : "";
        String mergedRoot = HashUtil.sha256(baseRoot + otherHead.merkleRoot);
        CustomHashMap<String, String> mergedFiles = (head != null) ? head.files : otherHead.files;

        Commit mergeCommit = new Commit(mergeMessage, mergedRoot, head, mergedFiles);
        mergeCommit.secondParent = otherHead;

        head = mergeCommit;
        branches.put(currentBranch, mergeCommit);
        System.out.println("Merged [" + otherBranch + "] into [" + currentBranch + "] -> " + mergeCommit.id.substring(0, 7));
    }

    public void save() {
        File dir = new File(".ibigit");
        if (!dir.exists()) return;
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(".ibigit/state.ser"))) {
            out.writeObject(this);
        } catch (Exception e) {
            System.out.println("Error saving state: " + e.getMessage());
        }
    }

    public static Repository load() {
        File stateFile = new File(".ibigit/state.ser");
        if (!stateFile.exists()) {
            return new Repository();
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(stateFile))) {
            return (Repository) in.readObject();
        } catch (Exception e) {
            return new Repository();
        }
    }
}