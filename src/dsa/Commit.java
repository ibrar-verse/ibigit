package dsa;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Commit implements Serializable {
    public String id;
    public String message;
    public String timestamp;
    public String merkleRoot;
    public Commit parent;
    public Commit secondParent;
    public CustomHashMap<String, String> files;

    public Commit(String message, String merkleRoot, Commit parent, CustomHashMap<String, String> files) throws Exception {
        this.message = message;
        this.merkleRoot = merkleRoot;
        this.parent = parent;
        this.files = files;
        this.timestamp = LocalDateTime.now().toString();
        this.id = HashUtil.sha256(message + timestamp + merkleRoot);
    }
}