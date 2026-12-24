package Day11;
 public class setget {
    private int age;
    private String name;
    private int marks;
    public void setAge(int age){
        this.age= age;
    }
    public int getAge(){
        return age;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setMarks(int marks){
        if(marks>0&&marks<100){
            this.marks=marks;
        }
        else{
           System.out.println("Invalid marks");
        }
    }
    public int getMarks(){
        return marks;
 }  
 public static void main(String[] args){
        setget obj = new setget();
        obj.setAge(20);
        obj.setName("John");
        obj.setMarks(85);
        System.out.println("Age: " + obj.getAge());
        System.out.println("Name: " + obj.getName());
        System.out.println("Marks: " + obj.getMarks());
    }
}

