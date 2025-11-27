import java.util.Scanner;

public class EWallet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--- Ewallet e xos gelmissiniz :-) ---");
        System.out.println("cari balansinizi daxil edin:");
        double cari = sc.nextDouble();
        if(cari<100){
            System.out.println("Balans aşağıdır. Əlavə edin və 5% bonus qazanın");
        }
        else if(cari>=100&cari<=500){
            System.out.println("Balans stabildir. Bütün əməliyyatlar sığortalanır.");
        }
        else{
            System.out.println("Siz VIP müştərisiniz! Bütün köçürmələr pulsuzdur.");
        }
        System.out.println("emeliyyat novu : ");
        System.out.println(" 1 - pul kocurme");
        System.out.println(" 2 - balans artirma");
        System.out.println(" 3 - hesab odenisi");
        System.out.println(" 4 - qizil alma");
        sc.nextLine();
        String secim = sc.nextLine();
        switch (secim){
            case "1":
                System.out.println("pul kocurme emeliyyati secildi, kocurulecek deyeri daxil edin");
                double kocurme = sc.nextDouble();
                break;
            case "2":
                System.out.println("balans artirma emeliyyat secildi, artirilacaq deyeri daxil edin");
                double artirma = sc.nextDouble();
                break;
            case"3":
                System.out.println("hesab odenisi emeliyyati secildi, xidmeti menyudan teyin edin");
                String teyin = sc.nextLine();
                break;
            case"4":
                System.out.println("qizil alma emeliyyati secildi, gr-i teyin edin");
                double gr = sc.nextDouble();
                break;
            default:
                System.out.println("seciminiz teyin edile bilmedi");
        }
        System.out.println("bizi secdiyiniz ucun tsk edirik");
    }
}
