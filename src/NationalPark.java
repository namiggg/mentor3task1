import java.util.Scanner;

public class NationalPark {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--- Park gezintisine xos gelmissiniz ---");
        System.out.println("Parkda hansi fealiyyetle mesgul olacaqsiniz?");
        System.out.println("1-Hiking 2-Camping 3-Biking");
        System.out.println("secimizi edin: ");
        int number = sc.nextInt();
        int endirim = 0;
        if(number==1){
            System.out.println("Hec bir endirim yoxdur.");
        }
        else if(number ==2){
            System.out.println("Cadir levazimatlarina 15% endirim qazandiniz");
            endirim=15;
        }
        else if(number==3){
            System.out.println("Velo icaresine 25% endirim qazandiniz.");
            endirim=25;
        }
        else{
            System.out.println("Yanlis giris");
        }
        System.out.println("4 gezinti masrutundan birini secin: ");
        System.out.println("1 - Mese gezintisi");
        System.out.println("2 - Daga dirmasma");
        System.out.println("3 - cay kenari gezinti");
        System.out.println("4 - parasutle atlama");
        System.out.println(" ");
        System.out.print("Marşrut seçin: ");
        int masrut = sc.nextInt();
        switch(masrut){
            case 1:
                System.out.println("Mese gezintisi secildi");
                System.out.println("cetinlik derecesi: asan");
                System.out.println("texmini vaxt - 1 saat");
                break;
            case 2:
                System.out.println("daga dirmasma secildi");
                System.out.println("cetinlik derecesi: orta-cetin");
                System.out.println("texmini vaxt - 3 saat");
                break;
            case 3:
                System.out.println("cay kenari gezinti secildi");
                System.out.println("cetinlik dercesi: normal");
                System.out.println("texmini vaxt - 2 saat");
                break;
            case 4:
                System.out.println("parasutle atlama secildi");
                System.out.println("cetinlik derecesi: cetin");
                System.out.println("texmini vaxt - 3 saat");
                break;
            default:
                System.out.println("Yanlış marşrut seçimi!");
                break;
        }


    }
}
