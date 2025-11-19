import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class LexerTest {
    public static void main(String[] args) throws IOException {
        String text = readFile("/Users/thoreschwier/IdeaProjects/Semester_3/CB-WS25-Blatt-4/arithmetik.txt", Charset.defaultCharset());
        Lexer l = new Lexer(text);
        ArrayList<Token> list = l.start();
        for (Token t : list) {
            System.out.println(t.value);
        }
    }

    static String readFile(String path, Charset encoding) throws IOException {
        byte[] encoded = Files.readAllBytes(Paths.get(path));
        return new String(encoded, encoding);
    }
}
