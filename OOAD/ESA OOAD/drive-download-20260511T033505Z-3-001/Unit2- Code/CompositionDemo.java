class Syllabus{

    void listTopics(){
        System.out.println("Topics are...");
    }
}

class Course {
    Syllabus syllabus = new Syllabus(); // composition- 'has-a'

    void startCourse(){
        System.out.println("Course started");
        syllabus.listTopics();
    }

}


public class CompositionDemo{
    public static void main(String[] args) {
        Course ooadCourse = new Course();
        ooadCourse.startCourse();
    }
}