class Demo {
    public static void main(String[] args) {
        // FUNCTIONS IN JAVA

        // CALLING greet() FUNCTION
        greet();
        
        // CALLING sayHello() FUNCTION
        sayHello("Nikhil");

        // CALLING getNumber() FUNCTION
        int x = getNumber();
        System.out.println(x);

        // ANOTHER WAY TO PRINT getNumber()
        System.out.println(getNumber());

        // CALLING multiply() FUNCTION
        System.out.println(multiply(2,4));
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