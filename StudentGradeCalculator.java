import java.util.Scanner;

public class StudentGradeCalculator {
    public static void inputData() {
        Scanner in = new Scanner(System.in);
        System.out.println("Please Enter Your Name :");
        String name = in.nextLine();
        System.out.println("Enter Your Marks (out of 100) IN : \n MATHS :");
        double maths = in.nextDouble();
        System.out.println("ENGLISH :");
        double english = in.nextDouble();
        System.out.println("HINDI :");
        double hindi = in.nextDouble();
        System.out.println("SCIENCE :");
        double science = in.nextDouble();
        System.out.println("COMPUTER :");
        double computer = in.nextDouble();
        System.out.println("SOCIAL SCIENCE :");
        double socialscience = in.nextDouble();
        calculate( name, maths, english, hindi, science, socialscience, computer);
    }

    public static void calculate(String name,double maths, double english,double hindi,double  science, double socialscience, double computer){
        double sum = maths + english + hindi + science + socialscience + computer;
        double percentage = (sum / 600) * 100;
        char grade =' ';
        if (percentage <= 100 && percentage > 89) {
            grade = 'A';
        } else if (percentage <= 89 && percentage > 79) {
            grade = 'B';
        } else if (percentage <= 79 && percentage > 69) {
            grade = 'C';
        } else if (percentage <= 69 && percentage > 59) {
            grade = 'D';
        }
        else if (percentage <= 59 && percentage > 39) {
            grade = 'E';
        } else if (percentage <= 39 && percentage >0){
            grade = 'F';
        }
        display( name,  sum,  percentage, grade);
    }

    public static void display(String name, double sum, double percentage,char grade) {
        System.out.println(" Name : " + name);
        System.out.println(" Total Marks : " + sum);
        System.out.println(" Percentage : " + percentage);
        System.out.println(" Grades : " + grade);
    }
    public static void main(String[] args) {
       inputData();
    }
}
