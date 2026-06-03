// class Syllabus{

//     void listTopics(){
//         System.out.println("Topics are...");
//     }
// }

class Course{
    // Syllabus syllabus = new Syllabus(); // composition + 'has a'

    void startCourse(){
        System.out.println("Syllabus started");
    }



}


public class Compostion{

    public static void main(String[] args) {
        Course ooadCourse = new Course();
        ooadCourse.startCourse();
    }

}