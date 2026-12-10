public class Demo2 {
    public static void main(String[] args) {
        
        // MULTI-DIMENSIONAL ARRAYS (2D)
        // int[][] marks = new int[3][3];
        // marks[0][0] = 23;
        // marks[0][1] = 25;
        // marks[0][2] = 45;

        // marks[1][0] = 34;
        // marks[1][1] = 11;
        // marks[1][2] = 90;        

        // marks[2][0] = 56;
        // marks[2][1] = 23;
        // marks[2][2] = 78;   
    
        // for(int row = 0; row < marks.length; row++) {
        //     for(int col = 0; col < marks[row].length; col++) {
        //         System.out.print(marks[row][col]+" ");
        //     }
        //     System.out.println();
        // }

        // MULTI-DIMENSIONAL ARRAYS (2D) WITH DIFFERENT LENGTH
        // int[][] marks = new int[3][]; // rows are 3, and columns are not fixed

        // marks[0] = new int[1];
        // marks[1] = new int[2];
        // marks[2] = new int[3];

        // marks[0][0] = 23;

        // marks[1][0] = 24;
        // marks[1][1] = 25;
        
        // marks[2][0] = 26;
        // marks[2][1] = 27;
        // marks[2][2] = 28;

        // for(int row = 0; row < marks.length; row++) {
        //     for(int col = 0; col < marks[row].length; col++) {
        //         System.out.print(marks[row][col]+" ");
        //     }
        //     System.out.println();
        // } 
        
        // DIFFERENT WAY OF DECLARING 1D ARRAY
        // int[] rollNums = {101, 102, 103, 104, 105};

        // for(int i = 0; i < rollNums.length; i++) {
        //     System.out.print(rollNums[i]+" ");
        // }

        // DIFFERENT WAY TO DECLARE 2D ARRAY
        int[][] marks = {
            {50, 51, 52}, 
            {53, 54, 55}, 
            {56, 57, 58}
        };

        for(int row = 0; row < marks.length; row++) {
            for(int col = 0; col < marks[row].length; col++) {
                System.out.print(marks[row][col]+" ");
            }
            System.out.println();
        }
    }
}
