import java.util.Scanner;

public class Traffic {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("-- Traffic light control -- \n1: green \n2: yellow \n3: red");
        System.out.print("\nEnter number for colour of the traffic light control: ");
        int color = scanner.nextInt();
        String result;
        switch (color){
            case 1:
                result = "Green - Go ahead";
                break;
            case 2:
                result = "Yellow - Prepare";
                break;
            case 3:
                result = "Red - Stop";
                break;
            default:
                result = "It is NOT the colour for traffic light control!";
                break;
        }
        System.out.println(result);
    }
}