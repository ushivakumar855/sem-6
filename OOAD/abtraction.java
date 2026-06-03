abstract  class Teacher{

    abstract void teach();

    void takeAttendence(){
        System.out.println("EveryDay we come to college to take attaendenc");
    }

}

class ClassProfessor extends Teacher{
    void teach(){
        System.out.println("College teacher teaches using slides");
    }
}

class SchoolTeacher extends Teacher{                // here SchoolTeacher is child class
    @Override // annotation not mendatory but good to have
    void teach(){
        System.out.println("School teacher teachers using board");
    }
}

public  class abtraction{
    public static void main(String[] args) {
        // Teacher t1 = new Teacher();
        Teacher t = new SchoolTeacher();
        System.out.println();
    }
}