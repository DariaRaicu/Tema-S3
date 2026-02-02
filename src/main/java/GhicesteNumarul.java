import java.util.Scanner;

public class GhicesteNumarul {
    public static void main(String[] args) {

        int secret = 7;
        Scanner cititor = new Scanner(System.in);

        int ghicire = 0;

        while (ghicire != secret) {
            System.out.println("Ghiceste numarul:");
            ghicire = cititor.nextInt();

            if  (ghicire == secret){
                System.out.println("Felicitari!");
            }
            else{
                System.out.println("Incearca din nou");
            }
        }

    }
}
