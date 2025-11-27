import java.util.Scanner;

public class Aula {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o tamanho da matriz: ");
        int n = sc.nextInt();
        int [][] mat = new int[n][n]; // instanciando uma matriz

        for (int i = 0; i < mat.length; i++) { //add valores a matriz
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
            }
        }
        System.out.println("Main diagonal:");
        for (int i = 0; i < mat.length; i++) {
                System.out.println(mat[i][i] + " ");
        }
        System.out.print("Negative numbers: ");
        int count = 0;
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] < 0) {
                    count++;
                }
            }
        }
        System.out.println(count);
        sc.close();
    }
}
/*
5 -3 10
15 8 2
7 9 -4
*/