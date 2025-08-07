import java.util.Scanner;

public class Membalikanangka {
    

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        
        System.out.println("Masukkan jumlah angka yang ingin di acak: ");
        int a= input.nextInt();
        int[] array= new int[a];
        
       

        System.out.println("Masukkan angka-angkanya: ");
        for (int i = 0; i < a; i++) {
            array[i]= input.nextInt();
        }

        
        System.out.println("Array setelah dibalik:");
        for (int i = a - 1; i >= 0; i--) {
            System.out.print(array[i] + " ");
        }

        
    }
}



    

