class studentdetails{
    String name;
    int rollno;
    int marks;
    void studentdetail(String name,int rollno,int marks){
        this.name=name;
        this.rollno=rollno;
        this.marks=marks;
        System.out.println("Name:"+name);
        System.out.println("Roll no:"+rollno);
        System.out.println("Marks:"+marks);
    }
}
public class Student {
    public static void main(String[] args) {
        studentdetails s1=new studentdetails();
        s1.studentdetail("Dharshini",123456,500);
        System.out.println();
        studentdetails s2=new studentdetails();
        s2.studentdetail("Kavitha",78910,400);
        System.out.println();
        studentdetails s3=new studentdetails();
        s3.studentdetail("Mani",11123,500);
    }
}
