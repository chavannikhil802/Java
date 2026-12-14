class Demo {
    public static void main(String[] args) {
        // FUNCTIONS IN JAVA

        greet();
        
        sayHello("Nikhil");

        int x = getNumber();
        System.out.println(x);
    }

    // NO INPUT, NO OUTPUT
    static void greet() {
        System.out.println("Hello");
        return;     // return is optional
    }

    // ONLY INPUT, NO OUTPUT
    static void sayHello(String name) {     // Number of parameters can be anything
        System.out.println("Hello "+name);
    } 

    // NO INPUT, ONLY OUTPUT
    static int getNumber() {
        return 10;
    }

    // TAKES INPUT AND GIVES OUTPUT
    static int multiply(int a, int b) {
        return (a * b);
    }
}