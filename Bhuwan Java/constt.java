class area1 {
    int length,width,area;
    area1(int l, int w){
        length = l;
         width = w;
    }
    void calcArea(){
        area = length * width;
    }
    void displayArea(){
        System.out.println("Area = "+ area);
    }
}

public class constt{
    public static void main(String[] args){
        area1 a1 = new area1(110,220);
        a1.calcArea();
        a1.displayArea();
    }
}