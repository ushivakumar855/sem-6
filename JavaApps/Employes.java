import java.util.ArrayList;

public class Employee {
    private String name;
    private int salary;
    private int EmpId;
    private ArrayList<String> skills;


    public void addBonus(int bonus) {
        this.salary += bonus;
    }

    public void addSkill(String skill){
        this.skills.add(skill);
    }

    public static void main(String[] args) {
        
    }
}