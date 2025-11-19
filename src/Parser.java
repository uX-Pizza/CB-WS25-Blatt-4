import java.io.IOException;

public class Parser {
    ParseTreeNode root = new ParseTreeNode(NodeType.START, "start");

    public Parser() throws IOException {
        Lexer l = new Lexer("/Users/thoreschwier/IdeaProjects/Semester_3/CB-WS25-Blatt-4/arithmetik.txt");

    }

    public void lbr() {

    }
}
