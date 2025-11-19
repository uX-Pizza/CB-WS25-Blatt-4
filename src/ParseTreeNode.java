import java.util.ArrayList;

public class ParseTreeNode {
    NodeType type;
    String value;
    ArrayList<ParseTreeNode> children;

    public ParseTreeNode(NodeType type, String value) {
        this.type = type;
        this.value = value;
    }

    public void addChildren(ParseTreeNode node) {
        children.add(node);
    }
}