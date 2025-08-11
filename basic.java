import java.util.Scanner;
public class basic {
    public static void main(String[] args) {

        System.out.println("Hello ");
        Scanner ob = new Scanner(System.in);
        int a=ob.nextInt();
        int b=ob.nextInt();
        int c=ob.nextInt();
        int d=ob.nextInt();
        int m=a;
        if (b>m)
            m=b;

        if (c>m)
            m=c;
        if (d>m)
            m=d;
        System.out.print(m);
    }


}
