import java.util.Scanner;
public class session1exsercise5{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        while(true){
  System.out.println("Hãy nhập vào tử số của phân số thứ nhất");
            int a = sc.nextInt();
            int b;
            // kiểm tra mẫu số hợp lệ hay không //
            do{
            System.out.println("Hãy nhập vào mẫu số phân số thứ nhất");
             b = sc.nextInt();
             if (b==0)System.out.printf("Hãy nhập vào mẫu số khác 0 ( phải hợp lệ)");}
            while(b==0);
            System.out.println("Hãy nhập vào tử số của phân số thứ hai");
            int c = sc.nextInt();
            int d;
            // kiểm tra mẫu số thứ hai//
            do{
                System.out.println("Hãy nhập vào mẫu số phân số thứ hai");
                d = sc.nextInt();
                if (d==0)System.out.printf("Hãy nhập vào mẫu số khác 0 ( phải hợp lệ)");}
            while(d==0);
            int numabcd= a*d+b*c;
            int productabcd= b*d;

            System.out.printf("Tính tổng của hai phân số  %d/%d và %d/%d là:%d/%d%n ",a,b,c,d, numabcd,productabcd); }}
    }
    // không đóng scanner vì đề bài test nhiều case nên e để chạy loop tính được nhiều lượt, bài trước cũng để như vậy mà không dùng sc.close();//
