import java.sql.SQLOutput;
import java.util.Scanner;

public class MovieRating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("baxdiginiz son filmin reytingini daxil edin (1-10) :");
        int reyting = sc.nextInt();
        if(reyting>=1&&reyting<=4){
            System.out.println("Çox pis qiymətləndirmə. Niyə belə bəyənmədiniz?");

        }
        else if(reyting>=5&&reyting<=7){
            System.out.println("Orta qiymətləndirmə. Daha yaxşı filmlər tapaq!");
        }
        else if(reyting>=8&&reyting<=10){
            System.out.println("Əla seçim! Bu filmi dostlarınıza tövsiyə etdiyinizə əmin olun.");
        }
        else{
            System.out.println("Reytinq 1 ilə 10 arasında olmalıdır. Xahiş edirəm yenidən yoxlayın.");
        }
        System.out.println("1 - Sci-Fi");
        System.out.println("2 - Drama");
        System.out.println("3 - Komediya");
        System.out.println("4 - Thriller");
        System.out.println("5 - Qorxu");
        sc.nextLine();
        String secim = sc.nextLine();
        switch (secim){
            case"1":
                System.out.println("Interstellar");
                System.out.println("Inception");
                System.out.println("Blade Runner 2049");
                break;
            case"3":
                System.out.println("The Truman Show");
                break;
            case"4":
                System.out.println("Se7en");
                System.out.println("Memento");
                System.out.println("Split");
                System.out.println("Shutter Island");
                System.out.println("A Beautiful Mind");
                break;
            case"5":
                System.out.println("Saw");
                break;

        }
    }
}
