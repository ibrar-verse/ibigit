package dsa;

import java.util.ArrayList;
import java.util.List;

public class MerkleTree {
    public static String buildRoot(List<String> fileHashes) throws Exception {
        if (fileHashes == null || fileHashes.isEmpty()) {
            return HashUtil.sha256("");
        }
        // Step 4B (the tournament loop) will go right here!
        List<String> currentLevel = new ArrayList<>(fileHashes);
        while (currentLevel.size() > 1) {
            List<String> nextLevel = new ArrayList<>();
            for (int i = 0; i < currentLevel.size(); i += 2) {
                String left = currentLevel.get(i);
                String right = (i + 1 < currentLevel.size()) ? currentLevel.get(i + 1) : left;
                nextLevel.add(HashUtil.sha256(left + right));
            }
            currentLevel = nextLevel;
        }
        return currentLevel.get(0);
    }
}