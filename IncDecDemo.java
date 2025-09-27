class IncDecDemo {
    public static void main(String args[]) {
        int x, y;

        x = 10;
        y = ++x; // prefixado
        System.out.println("y com ++x: " + y); // 11

        x = 10;
        y = x++; // posfixado
        System.out.println("y com x++: " + y); // 10
        System.out.println("x final: " + x);   // 11
    }
}
