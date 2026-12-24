package day13a;


class Employee {
    double calculateBonus(double salary) {
        return salary * 0.10;
    }
}

class Manager extends Employee {
    @Override
    double calculateBonus(double salary) {
        return salary * 0.15;
    }
}

public class student123 {
    public static void main(String[] args) {

        Manager m = new Manager();

        double salary = 50000;

        double bonus = m.calculateBonus(salary);

        System.out.println("Salary: " + salary);
        System.out.println("Manager Bonus: " + bonus);
    }
}