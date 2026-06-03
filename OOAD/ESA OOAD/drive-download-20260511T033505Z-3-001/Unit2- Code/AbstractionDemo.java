abstract class Teacher{

    abstract void teach();

    void takeAttendance(){
        System.out.println("Teacher taking attendance");
    }
}

class SchoolTeacher extends Teacher {

    @Override  // annotation - not mandatory -good to have
    void teach(){
        System.out.println("SchoolTeacher teaches using board");
    }
}

class CollegeProfessor extends Teacher{

    void teach() {
        System.out.println("CollegeProf teaches using presentation");
    }
}



public class AbstractionDemo{
    public static void main(String[] args) {
        
        SchoolTeacher t1 = new SchoolTeacher();
        t1.teach();

        CollegeProfessor t2 = new CollegeProfessor();
        t2.teach();
    }
}