package day12;
class multilevel{
    String name = "Yasin the great";
    void displayname(){
        System.out.println(name);
    }
}
class emp_id extends multilevel{
    void employee(){
        System.out.println(123);
    }
} 
class age extends emp_id{
    void living(){
        System.out.println(18);
    }    
}   
public class multilevel1{
    public static void main(String[] args){
        age a = new age();
        a.displayname();
        a.employee();
        a.living();
    }
}

 
