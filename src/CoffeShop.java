import java.util.Scanner;

public class CoffeShop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--- Coffeshopa Xos gemissiniz ---");
        System.out.println("Yasinizi daxil edin: ");
        int age = sc.nextInt();
        double mebleg = 0;
        double endirim = 0;
        if(age<12){
            System.out.println("12 yasdan kicik musterilerimize icki pulsuzdur.");
            endirim = 100;
        }
        else  if(age>=13&&age<=17){
            System.out.println("Tebrikler siz 20% telebe endirimi qazandiniz.");
            endirim = 20;
        }
        else if(age>=65){
            System.out.println("Tebrikler siz 15% endirim qazandiniz.");
            endirim = 15;
        }
        System.out.println("zehmet olmazsa sifarisinizi menyudan teyin edin");
        System.out.println("1 - Americano");
        System.out.println("2 - Expresso Double");
        System.out.println("3 - Cappucino");
        System.out.println("4 - Latte");
        sc.nextLine();
        String sifaris = sc.nextLine();
        boolean a = true;
        switch(sifaris){
            case "1":
                System.out.println("Sifarisniz : Americano");
                mebleg = 4.40;
                break;
            case "2":
                System.out.println("Sifarisiniz : Expresso Double");
                mebleg = 5;
                break;
            case "3":
                System.out.println("Sifarisiniz : Cappucino");
                mebleg = 6.40;
                break;
            case "4":
                System.out.println("Sifarisiniz : Latte");
                mebleg = 9;
                break;
            default:
                System.out.println("sifaris teyin edilmedi");
                a = false;
                break;
        }
        if(a){
            System.out.println("etmeli oldugunuz odenis : "+ mebleg*(100-endirim)/100);
        }

    }


}
