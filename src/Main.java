import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

class Main{
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Wählen Sie den Startpunkt der Liste: ");
        int start = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Wählen Sie den Endpunkt der Liste: ");
        int ende = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Wählen Sie die Schrittweite der Liste: ");
        int abstand = scanner.nextInt();
        scanner.nextLine();

        String[] list_1 = new String[ende];

        for(int i = start; i < list_1.length; i += abstand){
            System.out.println("Geben Sie das "+ (i+1) + " Wort ein!");
            String test = scanner.nextLine();
            list_1[i] = test;
        }

        System.out.println("Inhalt der Liste: " + Arrays.toString(list_1));
    }
}
