package Day11;

public class access {
    private int salary=50000;
    int age = 30;
    public String name="Yasin";
    protected String departement="AI-Ds";
    public void display(){

    }
    public static void main(String[] args){
        access e= new access();
        e.display();
        System.out.println("Salary: "+e.salary);
        System.out.println("Age: "+e.age);
        System.out.println("Name: "+e.name);
        System.out.println("Departement: "+e.departement);
    }
}
