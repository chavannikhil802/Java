public class Demo2 {
    public static void main(String[] args) {
        
        // MULTI-DIMENSIONAL ARRAYS
        int[][] marks = new int[3][3];
        marks[0][0] = 23;
        marks[0][1] = 25;
        marks[0][2] = 45;

        marks[1][0] = 34;
        marks[1][1] = 11;
        marks[1][2] = 90;        

        marks[2][0] = 56;
        marks[2][1] = 23;
        marks[2][2] = 78;   
    
        for(int row = 0; row < marks.length; row++) {
            for(int col = 0; col < marks[row].length; col++) {
                System.out.print(marks[row][col]+" ");
            }
            System.out.println();
        }
    }
}
