public class DefaultBooleanChar {
    boolean bool;
    char ch;

    public static void main(String[] args) {
        Q5_DefaultBooleanChar obj = new Q5_DefaultBooleanChar();
        System.out.println("Default boolean: " + obj.bool);
        System.out.println("Default char (as int): " + (int) obj.ch);
        System.out.println("Default char (display): '" + obj.ch + "'");
    }
}
