class Student {
    private int[] marks;

    public Student(int[] marks) {
        this.marks = marks;
    }

    public double calculateAverage() {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return sum / (double) marks.length;
    }
}

class Main{
    public static void main(String[] args){
        Student s1 = new Student(new int[]{10,20});
        double avg = s1.calculateAverage();
        System.out.println(avg);
    }
}