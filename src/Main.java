class Main {
    public static void main(String[] args) {
        int[][] matrix;
        matrix = new int[5][5];
        int min= -10;
        int max = 10;

        var maximum = max;
        var minimum = min;

        for(int i = 0; i<5; i++){
            for(int j = 0; j<5; j++){
                int randomNum = min + (int)(Math.random() * ((max - min) + 1));
                matrix[i][j] = randomNum;
                System.out.print(matrix[i][j]+"\t");
                if(matrix[i][j]<minimum) {
                    minimum = matrix[i][j];
                }
                if(matrix[i][j]>maximum) {
                    maximum = matrix[i][j];
                }
            }
            System.out.println("");
        }
    String strmaxmin = String.format("maximum value: %s \n minimum value: %s", maximum, minimum);
        System.out.print(strmaxmin);

}
}