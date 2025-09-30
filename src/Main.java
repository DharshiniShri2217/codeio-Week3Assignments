//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Rectangle{
    int length;
    int breadth;
    void area(int length,int breadth){
        this.length=length;
        this.breadth=breadth;
        System.out.println("Area of rectangle="+length*breadth);
    }
    void perimeter(int length,int breadth){
        this.length=length;
        this.breadth=breadth;
        System.out.println("Perimeter of Rectangle="+2*(length+breadth));
    }
}
public class Main {
    public static void main(String[] args) {
        Rectangle r1=new Rectangle();
        r1.area(3,6);
        r1.perimeter(5,6);
    }

}