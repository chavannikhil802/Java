public class Demo4 {
    public static void main(String[] args) {
        // int i = 5;

        // WHILE LOOP
        // while(i < 10) {
        //     System.out.println("loop started");
        // }

        // System.out.println("Loop ended");

        // FOR LOOP
        // for(; ;) {
        //     System.out.println(i);
        // }

        // FOR LOOP - COMMA SEPERATED VARIATION
        // for(int i = 1, j = 1; i <= 10 && j <= 5; i++, j+=2) {
        //     System.out.println(i * j);
        // }

        // FOR LOOP USING BOOLEAN VALUE
        // boolean b = true;
        // for(int i = 0; b == true; i++) {
        //     System.out.println(i);
        //     if(i == 1000) {
        //         b = false;
        //     }
        // }

        // NESTED FOR LOOP - PRINTING PATTERN
        // for(int i = 1; i <= 20; i++) {
        //     for(int j = 1; j <= i; j++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        // break and continue statements
        // for(int i = 1; i <= 10; i++) {
        //     System.out.println(i);

        //     if(i > 5) {
        //         break;
        //     }
        // }

        // PRIME NUMBERS USING FOR LOOP AND BREAK
        // int p = 7, i;

        // for(i = 2; i < p; i++) {
        //     if(p % i == 0) {
        //         System.out.println("The number is not prime");
        //         break;
        //     }
        // }
        // if(i == p) {
        //     System.out.println("i - "+i);
        //     System.out.println("p - "+p);
        //     System.out.println("The number is prime");
        // }

        // CONTINUE STATEMENT
        // for(int i = 1; i <= 10; i++) {

        //     if(i % 2 == 0) {
        //         continue;
        //     }

        //     System.out.println(i);
        // }

        // PRINTING PATTERNS USING BREAK
        // for(int i = 1; i <= 5; i++) {
        //     for(int j = 1; j <= i; j++) {
        //         System.out.print("* ");

        //         if(j >= i) {
        //             break;
        //         }
        //     }
        //     System.out.println();
        // }  
        
        // PRINTING PATTERNS USING CONTINUE
        // for(int i = 1; i <= 5; i++) {
        //     for(int j = 1; j <= i; j++) {
        //         System.out.print("* ");

        //         if(j >= i) {
        //             continue;
        //         }
        //     }
        //     System.out.println();
        // }  
        
        // LABELS
        outer: for(int i = 1; i <= 5; i++) {
            inner: for(int j = 1; j <= i; j++) {
                System.out.print("* ");

                if(j >= 5) {
                    break outer;
                }
            }
            System.out.println();
        }         
    }
}
