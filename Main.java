import java.util.Scanner;
public class file {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] A= new int[n];
        for (int i = 0; i < n; i++) {
            A[i]= sc.nextInt();
        }

        int min = A[0];
        int pos = 1;

        for (int i = 1; i < n; i++) {
            if (A[i]< min) {
                min = A[i];
                pos = i + 1;

            }

        }
        System.out.println(min + " " + pos);

    }
}








