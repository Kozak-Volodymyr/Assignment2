import java.util.Scanner;

public class Assignment2Part1{
    public static  void main(String[]args)  {
        Scanner sc = new Scanner(System.in);
        double a = readNumbers("Please enter your a: ",sc);
        double b = readNumbers("Please enter your b: ",sc);
        double c = readNumbers("Please enter your c: ",sc);
        findRoots(a,b,c);
    }

    //Used method to read numbers and return they value
    public static Double readNumbers(String text, Scanner sc){
        System.out.print(text);
        return sc.nextDouble();
    }

    //Method which finds discriminant and use it to find roots of equation
    public static void findRoots(double a, double b, double c){
        double discriminant = Math.pow(b,2)-4*a*c;
        if (discriminant > 0) {
            double x1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double x2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.println("There are two roots: "+x1+" and "+x2);
        } else if (discriminant == 0) {
            double x = -b / (2 * a);
            System.out.println("There is one root: "+x);
        } else {
            System.out.println("There are no real roots");
        }
    }


}
