//Swapping with using a third vasriable
public class swapping_1 {
    public static void main(){
        int a,b,c;
        a = 10;
        b=12;
        System.out.println("Before swapping:");
        System.out.println("a =" + a);
        System.out.println("b = "+b);
        //swap
        c=a;
        a=b;
        b=c;
        System.out.println("After swapping:");
        System.out.println("a =" + a);
        System.out.println("b = "+b);
    }
}
