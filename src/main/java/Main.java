import java.util.Scanner;

public class Main {
    public static void main(String... args) {
        Scanner sc = new Scanner(System.in);
        int i;
        do{
            System.out.println("Izbornik:\n1.DodajPolaznika\n2.Dodaj program obrazovanja\n3.Upis polaznika u program obrazovanja" +
                    "\n4.Prebaci polaznika iz jednog programa u drugi\n5.Ispis polaznika po odabranom PO\n6.Zatvor");

        } while(i != 6);
    }
}
