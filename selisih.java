import java.util.Scanner;

public class selisih {
    public static void main(String[] args) {

        Scanner input= new Scanner(System.in);

        System.out.println("Masukkan angka celcius: ");
        int hasil= input.nextInt();
        
        System.out.println("Hasil : " + hasil * 9/5 + 32 + " F");

    }
}
