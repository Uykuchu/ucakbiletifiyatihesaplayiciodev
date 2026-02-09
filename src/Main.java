import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Yaşınızı giriniz: ");
        int n = input.nextInt();
        if (n < 0) {
            System.out.print("Geçersiz yaş girdiniz.");
            return;
        }
        System.out.print("Kaç KM gideceğinizi giriniz: ");
        double km = input.nextDouble();
        System.out.print("Yolculuk tipini giriniz (1 => Tek Yön , 2 => Gidiş Dönüş ): ");
        int tip = input.nextInt();
        double fiyat;

        if (km >= 0.0) {
            fiyat = km * 0.10;
            System.out.println("İndirimsiz Fiyat: "+fiyat);
        } else {
            System.out.print("Geçersiz kilometre girdiniz.");
            return;
        }
        double yasindirimi = 0;
        if (n <= 11) {
            yasindirimi = fiyat * 0.50;
            System.out.println("Yaş indirimi uygulandı: " + yasindirimi + " TL");
        } else if (n >= 12 && n <= 24) {
            yasindirimi = fiyat * 0.10;
            System.out.println("Yaş indirimi uygulandı: " + yasindirimi + " TL");
        } else if (n >= 65) {
            yasindirimi = fiyat * 0.30;
            System.out.println("Yaş indirimi uygulandı: " + yasindirimi + " TL");
        } else {
            System.out.println("Herhangi Bir Yaş İndirimi Uygulanmadı!");
        }
        fiyat = fiyat - yasindirimi;
        double biletTuruIndirimi= 0 ;
        switch (tip) {
            case 1:
                System.out.println("Plana Göre Herhangi Bir İndirim Uygulanmadı.");
                break;
            case 2:
                biletTuruIndirimi = fiyat * 0.20;
                System.out.println("Plana Göre Uygulanan İndirim: "+biletTuruIndirimi+" TL");
                break;
            default:
                System.out.println("Geçerli bir plan seçilmediği için tek yollu seçilmiştir.");
                break;

        }
        fiyat = fiyat - biletTuruIndirimi;

        System.out.print("Total Fiyat: " + fiyat);
    }
}