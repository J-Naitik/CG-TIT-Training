
import java.util.Scanner;

public class cpgmi_3 {

//--------------------------------problem 1
    // static void checkACMode(char season, int temperature) {

    //     if (season == 'S') {

    //         if (temperature > 28) {
    //             System.out.println("High Cool");
    //         }
    //         else if (temperature >= 23) {
    //             System.out.println("Eco Cool");
    //         }
    //         else {
    //             System.out.println("Fan Only");
    //         }

    //     }
    //     else if (season == 'W' ) {

    //         if (temperature < 16) {
    //             System.out.println("High Heat");
    //         }
    //         else if (temperature <= 22) {
    //             System.out.println("Eco Heat");
    //         }
    //         else {
    //             System.out.println("Fan Only");
    //         }

    //     }
    //     else {
    //         System.out.println("Invalid Season");
    //     }
    // }


    // public static void main(String[] args) {

    //     Scanner sc = new Scanner(System.in);

    //     System.out.print("Enter Season (S/W): ");
    //     char season = sc.next().charAt(0);

    //     System.out.print("Enter Temperature: ");
    //     int temperature = sc.nextInt();

    //     checkACMode(season, temperature);

    // }








    



    //-------------------------------prblm 2
    static void checkPermission(int code) {

        int view = 1;
        int edit = 2;
        int delete = 4;

        System.out.println("Code " + code + " -> View: "
                + ((code & view) != 0 ? "Yes" : "No")
                + " | Edit: "
                + ((code & edit) != 0 ? "Yes" : "No")
                + " | Delete: "
                + ((code & delete) != 0 ? "Yes" : "No"));
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Permission Code: ");
        int code = sc.nextInt();

        checkPermission(code);

        sc.close();
    }
}





