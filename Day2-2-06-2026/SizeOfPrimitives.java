public class SizeOfPrimitives {
    public static void main(String[] args) {
        System.out.println("Size of byte: " + Byte.SIZE + " bits (" + Byte.BYTES + " bytes)");
        System.out.println("Size of short: " + Short.SIZE + " bits (" + Short.BYTES + " bytes)");
        System.out.println("Size of int: " + Integer.SIZE + " bits (" + Integer.BYTES + " bytes)");
        System.out.println("Size of long: " + Long.SIZE + " bits (" + Long.BYTES + " bytes)");
        System.out.println("Size of float: " + Float.SIZE + " bits (" + Float.BYTES + " bytes)");
        System.out.println("Size of double: " + Double.SIZE + " bits (" + Double.BYTES + " bytes)");
        System.out.println("Size of char: " + Character.SIZE + " bits (" + Character.BYTES + " bytes)");
        System.out.println("Size of boolean: JVM dependent (no fixed constant)");
    }
}
