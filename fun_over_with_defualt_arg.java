class fun_over_with_default_arg {

    public static void main(String args[]) {
        add(23);
    }

    static void add(int a) {
        add(a, 0);
    }

    static void add(int a, int b) {
        System.out.println(a + b);
    }
}
