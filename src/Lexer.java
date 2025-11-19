import java.util.ArrayList;


public class Lexer {
    String text;
    int pos;


    public Lexer(String text) {
        this.text = text;
        this.pos = 0;
    }


    public ArrayList<Token> start() {
        ArrayList<Token> ret = new ArrayList<>();
        Token last;
        do {
            last = nextToken();
            ret.add(last);
        } while (last.type != TokenType.EOF);

        return ret;
    }


    public char peek() {
        return text.charAt(pos);
    }


    public boolean match(char c) {
        if (c == text.charAt(pos + 1)) {
            consume();
            return true;
        } else {
            return false;
        }
    }


    public void consume() {
        pos++;
    }


    public Token nextToken() {
        while (pos < text.length()) {
            switch (peek()) {
                case ' ', '\n', '\r', '\t':
                    clearWS();
                    if (!validPosition()) {
                        return new Token(TokenType.EOF, "EOF");
                    }
                    break;
                case '(':
                    consume();
                    return new Token(TokenType.LBR, "(");
                case ')':
                    consume();
                    return new Token(TokenType.RBR, ")");
                case '+':
                    consume();
                    return new Token(TokenType.ARITHM, "+");
                case '-':
                    consume();
                    return new Token(TokenType.ARITHM, "-");
                case '*':
                    consume();
                    return new Token(TokenType.ARITHM, "*");
                case '/':
                    consume();
                    return new Token(TokenType.ARITHM, "/");
                case '<':
                    consume();
                    return new Token(TokenType.COMP, "<");
                case '>':
                    consume();
                    return new Token(TokenType.COMP, ">");
                case '=':
                    consume();
                    return new Token(TokenType.COMP, "=");
                case ';':
                    consume();
                    if (peek() == ';') {
                        consume();
                        clearComment();
                    }
                    break;
                case '"':
                    String word = readString();
                    return new Token(TokenType.STRING, word);
                default:
                    return expressionToken();
            }
        }
        return new Token(TokenType.EOF, "EOF");
    }


    public boolean validPosition() {
        return pos < text.length();
    }


    public String readString() {
        StringBuilder ret = new StringBuilder();
        consume();
        while (validPosition() && (peek() != '"' && peek() != '\n' && peek() != '\r' && peek() != '\t')) {
            ret.append(peek());
            consume();
        }
        consume();
        return ret.toString();
    }


    public String readExpression() {
        StringBuilder ret = new StringBuilder();
        while (validPosition() && (peek() != ' ' && peek() != '\n' && peek() != '\r' && peek() != '\t' && peek() != '(' && peek() != ')')) {
            ret.append(peek());
            consume();
        }
        return ret.toString();
    }


    public int readNumber() {
        int ret = 0;
        while (validPosition() && Character.isDigit(peek()) && (peek() != ' ' && peek() != '\n' && peek() != '\r' && peek() != '\t' && peek() != '(' && peek() != ')')) {
            ret *= 10;
            ret += (peek() - '0');
            consume();
        }
        return ret;
    }


    public void clearWS() {
        while (validPosition() && (peek() == ' ' | peek() == '\n' | peek() == '\r' | peek() == '\t')) {
            consume();
        }
    }


    public void clearComment() {
        while (validPosition() && peek() != '\n') {
            consume();
        }
    }


    public Token expressionToken() {
        if (Character.isLetter(peek())) {
            String expr = readExpression();
            return switch (expr) { // vielleicht .toLowercase()
                case "print" -> new Token(TokenType.PRINT, "print");
                case "str" -> new Token(TokenType.STR, "str");
                case "list" -> new Token(TokenType.LIST, "list");
                case "call" -> new Token(TokenType.CALL, "call");
                case "if" -> new Token(TokenType.IF, "if");
                case "do" -> new Token(TokenType.DO, "do");
                case "def" -> new Token(TokenType.DEF, "def");
                case "defn" -> new Token(TokenType.DEFN, "defn");
                case "let" -> new Token(TokenType.LET, "let");
                case "head" -> new Token(TokenType.HEAD, "head");
                case "tail" -> new Token(TokenType.TAIL, "tail");
                case "nth" -> new Token(TokenType.NTH, "nth");
                case "true" -> new Token(TokenType.TRUE, "true");
                case "false" -> new Token(TokenType.FALSE, "false");
                default -> new Token(TokenType.ID, expr);
            };
        } else if (Character.isDigit(peek())) {
            return new Token(TokenType.NUM, Integer.toString(readNumber()));
        } else {
            System.out.println("Symbol " + peek() + " cannot be matched");
            System.exit(1);
            return null;
        }
    }
}
