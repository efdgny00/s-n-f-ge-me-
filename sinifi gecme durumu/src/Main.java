import java.util.Scanner;
public class Main {
    static void main() {
        Scanner input = new Scanner(System.in);
        int mat,fizik,kimya,tarih,turkce;

        System.out.print("matematik: ");
        mat = input.nextInt();

        System.out.print("fizik: ");
        fizik = input.nextInt();

        System.out.print("kimya: ");
        kimya = input.nextInt();

        System.out.print("tarih: ");
        tarih = input.nextInt();

        System.out.print("türkçe: ");
        turkce = input.nextInt();

        double ortalama = (mat + fizik + kimya +  tarih + turkce) / 5;
        System.out.println("ortalamanız: " + ortalama);

        if (ortalama >= 55) {
            System.out.println("tekbirkler sınıfı geçtiniz! ");
        } else
            System.out.println("sınıfta kaldınız!");

    }
}