import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final String IS_PRESENT = "Is present ";
    private static final String D_P = ": ";
    private static final String COMPRESSED_FILE = "files/compressedTree.dat";
    private static final char BREAK_SYMBOL = ']';
    private static final char ROOT_SYMBOL = '^';

    public static void main(String[] args) throws IOException {
        List<String> numbers = Files.readAllLines(Path.of("files/numbers.txt"));
        TreeNode myTree = TreeNode.getNewTree();
        for (String number: numbers) {
            myTree.insert(number);
        }

        String number1 = "18АА0605";
        System.out.println(IS_PRESENT + number1 + D_P + myTree.isPresentNumber(number1));
        String number2 = "18АB0605";
        System.out.println(IS_PRESENT + number2 + D_P + myTree.isPresentNumber(number2));

        List<String> extractedNumbers = myTree.getAllNumbersFromTree();

        System.out.println(numbers);
        System.out.println(extractedNumbers);

        myTree.writeToDataFile(COMPRESSED_FILE);
        TreeNode newTree = TreeNode.getNewTree();
        newTree.readFromDataFile(COMPRESSED_FILE);
    }

    public static class TreeNode {
        char value;
        List<TreeNode> children;

        private TreeNode(char ch) {
            this.value = ch;
            children = new ArrayList<>();
        }

        public static TreeNode getNewTree() {
            return new TreeNode(ROOT_SYMBOL);
        }

        public void insert(String number) {
            if (number == null || number.length() == 0) {
                return;
            }
            char ch = number.charAt(0);
            TreeNode node = getNodeByChar(ch);
            if (node == null) {
                node = new TreeNode(ch);
                children.add(node);
            }
            node.insert(number.substring(1));
        }

        public boolean isPresentNumber(String number) {
            TreeNode current = this;
            for (int i = 0; i < number.length(); ++i) {
                current = current.getNodeByChar(number.charAt(i));
                if (current == null) {
                    return false;
                }
            }
            return true;
        }

        public List<String> getAllNumbersFromTree() {
            List<String> results = new ArrayList<>();
            getAllNumbersFromTree("", results);
            return results;
        }

        public void writeToDataFile(String path) {
            try (PrintWriter writer = new PrintWriter(path)) {
                writeToDataFile(writer);
                writer.flush();
            } catch (FileNotFoundException e) {
                Logger.getGlobal().log(Level.WARNING, "File not found: ", e);
            }
        }

        private void writeToDataFile(PrintWriter writer) {
            writer.print(value);
            if (children != null) {
                for (TreeNode child: children) {
                    child.writeToDataFile(writer);
                }
            }
            writer.print(BREAK_SYMBOL);
        }

        @SuppressWarnings("all")
        public void readFromDataFile(String path) {
            try (FileReader reader = new FileReader(path)) {
                reader.read();
                readFromDataFile(reader);
            } catch (IOException e) {
                Logger.getGlobal().log(Level.WARNING, "IO Trouble: ", e);
            }
        }

        private void readFromDataFile(FileReader reader) throws IOException {
            char ch;
            while ((ch = (char) reader.read()) != BREAK_SYMBOL) {
                TreeNode node = new TreeNode(ch);
                node.readFromDataFile(reader);
                children.add(node);
            }
        }

        private void getAllNumbersFromTree(String s, List<String> results) {
            if (value != ROOT_SYMBOL) {
                s += value;
            }
            if (children.isEmpty()) {
                results.add(s);
            } else {
                for (TreeNode child: children) {
                    child.getAllNumbersFromTree(s, results);
                }
            }
        }

        private TreeNode getNodeByChar(char ch) {
            for (TreeNode node: children) {
                if (node.value == ch) {
                    return node;
                }
            }
            return null;
        }
    }
}
