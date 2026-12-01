public class LatihanTryCatch {
    public static void main(String[] args){
        try{
            int a = 10;
            int b = 0;
            int hasil = a / b;
            System.out.println("Hasil: " + hasil);
        }catch (ArithmeticException e){
            System.out.println("Terjadi ArithmeticException: " + e.getMessage());
        }

        try  {
            int [] angka = {1,2,3};
            System.out.println(angka[5]);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Terjadi ArrayIndexOutOfBounds: " + e.getMessage());
        }

        System.out.println("Program tetap di jalankan sampai akhir.");
    }
}