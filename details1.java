package Day11;

 class details {
    private int marks=90;
    public void displayMarks(){
        System.out.println("Student marks:"+marks);

    }
    
}
public class details1 {
    public static void main(String[] args) {
        details d = new details();
        d.displayMarks();
    }
}