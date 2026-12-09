/*import java.util.Scanner;

public class elseif {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the marks: ");
        int marks = sc.nextInt();
        if (marks< 0){
            System.out.print("Invalid marks");
        } else if (marks >= 90){
            System.out.print("Grade O");
        } else if (marks >= 80 && marks < 90){
            System.out.print("Grade A+");
        } else if (marks >= 70 && marks < 80){
            System.out.print("Grade A");
        } else if (marks >= 60 && marks < 70){
            System.out.print("Grade B");
        } else if (marks >= 50 && marks < 60){
            System.out.print("Grade C");
        } else if (marks >= 40 && marks < 50){
            System.out.print("Grade D");
        } else {
            System.out.print("Grade F");
        }
    }
    
}
*/
import java.util.Scanner;

public class elseif { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.print("Enter the NO OF UNITS: "); 
        int units = sc.nextInt(); 
        double bill = 0; 
        
        if (units < 0) { 
            System.out.print("Invalid units"); 
        } else if (units <= 200) { 
            System.out.print("No charge"); 
        } else if (units <= 300) { 
            bill = (units - 200) * 2; 
            System.out.print("Charge: " + bill); 
        } else if (units <= 400) { 
            bill = 200 + (units - 300) * 3; 
            System.out.print("Charge: " + bill); 
        } else {
            bill = 200 + 300 + (units - 400) * 4;
            System.out.print("Charge: " + bill);
        }
        
        sc.close();
    } 
}
