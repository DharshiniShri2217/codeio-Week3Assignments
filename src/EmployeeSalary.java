class EmployeeSalary {
    private String name;
    private String id;
    private int Salary;

    String getName(){
        return name;
    }
     void setName(String name){
        this.name=name;
    }
    String getId(){
        return id;
    }
    void setId(String id){
        this.id=id;
    }
    int getSalary(){
        return Salary;
    }
    void setSalary(int Salary){
        this.Salary=Salary;
    }


}
class Employee{
    public static void main(String[] args) {
        EmployeeSalary e1=new EmployeeSalary();
        e1.setName("Dharshini");
        System.out.println(e1.getName());
        e1.setId("1d23fd");
        System.out.println(e1.getId());
        e1.setSalary(2000000);
        System.out.println(e1.getSalary());
    }
}