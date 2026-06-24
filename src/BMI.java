import java.util.Scanner;

public class BMI {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
        System.out.println("--BMI Calculator--");
        System.out.print("Enter your height(m): ");
        double h = scanner.nextDouble();
        System.out.print("Enter your weight(kg): ");
        double w = scanner.nextDouble();
        double BMI = w/(h*h);
        String result;
        if (BMI<18.5){
            result = "Underweight";
        } else if (BMI>=18.5 && BMI<25){
            result = "Normal";
        }else if (BMI>=25 && BMI<30){
            result = "Overweight";
        }else {
            result = "Obese";
        }
        System.out.println("Your BMI: "+BMI+"\nYou are: "+result);


    }
}
