import java.util.*;
import java.security.*;

class MerkleTree {
    private List<String> transactions;
    private String root;

    public MerkleTree(List<String> transactions) {
        this.transactions = transactions;
        this.root = buildTree();
    }

    private String buildTree() {
        List<String> level = new ArrayList<>(transactions);

        while (level.size() > 1) {
            List<String> nextLevel = new ArrayList<>();

            for (int i = 0; i < level.size(); i += 2) {
                String left = level.get(i);
                String right = (i + 1 < level.size()) ? level.get(i + 1) : "";
                nextLevel.add(hash(left + right));
            }

            level = nextLevel;
        }
        return level.get(0);
    }

    private String hash(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(input.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) sb.append('0');
                sb.append(hex);
            }
            return sb.toString();
        } catch (Exception e) {
            return null;
        }
    }

    public String getRoot() {
        return root;
    }
}

public class Blockchain1 {
    private List<MerkleTree> blocks = new ArrayList<>();

    public void addBlock(List<String> transactions) {
        blocks.add(new MerkleTree(transactions));
    }

    public String getBlockRoot(int index) {
        return blocks.get(index).getRoot();
    }

    public static void main(String[] args) {
        Blockchain1 bc = new Blockchain1();

        bc.addBlock(Arrays.asList("T1", "T2", "T3"));
        bc.addBlock(Arrays.asList("T4", "T5"));

        System.out.println("Block1 Root: " + bc.getBlockRoot(0));
        System.out.println("Block2 Root: " + bc.getBlockRoot(1));
    }
}
