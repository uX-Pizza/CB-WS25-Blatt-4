public class Token {
    String value;
    TokenType type;

    public Token(TokenType type, String value) {
        this.type = type;
        this.value = value;
    }
}
