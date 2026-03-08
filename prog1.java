import java.util.*;
class prog1{
    public static void main(String[] a){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        System.out.print("hello");
        for(int i=n;i>0;i--){
            System.out.println(n+"x"+i+"="+n*i);
        }
        sc.close();

    }
}