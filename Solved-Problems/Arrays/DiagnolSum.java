public class DiagnolSum {
    public static int diagnolSum(int matrix[][]) {
        int sum = 0;
        //not optimal.
        /*for(int i=0;i<matrix.length;i++) {
            for(int j=0;j<matrix[0].length;j++) {
                if(i == j) {
                    sum += matrix[i][j];
                }
                else if(i+j == matrix.length-1) {
                    sum+= matrix[i][j];
                }
            }
        }*/

        //optimal way
        for(int i=0;i<matrix.length;i++) {
            //primary diagnoal
            sum += matrix[i][i];

            //secondary diagnoal
            sum += matrix[i][matrix.length-1-i];
        }
        return sum;
    }
    public static void main(String[] args) {
        int matrix[][] = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };
        int sum = diagnolSum(matrix);
        System.out.println("The primary and secondary disgnoal sum is " + sum );
    }
}
