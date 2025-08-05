import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Lütfen boyunuzu (metre cinsinden) giriniz : ");
        double boy = scanner.nextDouble();

        System.out.print("Lütfen kilonuzu giriniz : ");
        double kilo = scanner.nextDouble();


        double indeks = kilo / (boy * boy);

        System.out.println("Vücut kitle indeksiniz : " + indeks);


        if(indeks<18.5){
            System.out.println("Zayıf");
        }
        else if ((18.5<indeks) && (indeks<24.9)){
            System.out.println("İdeal");
        }
        else if ((25<indeks) && (indeks<29.9)) {
            System.out.println("Şişman");
        }
        else if ((30<indeks) && (indeks<34.9)){
                System.out.println("Obez");
        }
        else{
            System.out.println("Aşırı Obez");
        }

}
}