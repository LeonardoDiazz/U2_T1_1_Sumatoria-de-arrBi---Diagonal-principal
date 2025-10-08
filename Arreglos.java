public class Arreglos {
    public static void main(String[] args) throws Exception{

        int Suma=0;
        int diagonalSum=0;
        
        int[][] arrExample = {
            {2, 5, 0, 1},
            {5, 1, 9, 5},
            {9, 5, 2, 8},
            {4, 0, 0, 4},
            {7, 5, 1, 2}
        };

         for (int i = 0; i < arrExample.length; i++) {
             for (int j = 0; j < arrExample[i].length; j++) {
                 Suma += arrExample[i][j];
                 System.out.println();
            
            

        
            if (i==j){
                diagonalSum+=arrExample[i][j];
            }
        }
        
         }
        int resultado= Suma-diagonalSum;
        System.out.println("\nEl resultado sin diagonal es: " +resultado);
        System.out.println();
                
    }
}