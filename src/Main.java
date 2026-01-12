
//Assignment_2_part1
import java.util.Scanner;

        public class Main {
            public static void main(String[] args) {

                Scanner input = new Scanner(System.in);
                System.out.println("====The Area_Menu ====");
                System.out.println("Choose"+"1"+ "to get the Area of a Circle");
                System.out.println("Choose"+"2"+ " to get the Area of a Rectangle");
                System.out.println("Choose"+"3"+ " to Exit");
                System.out.print("Enter your choice: ");

                int choose = input.nextInt();

                switch (choose) {
                    case 1:
                        // Area of Circle
                        System.out.print("Enter radius: ");
                        double r = input.nextDouble();
                        double circleArea = Math.PI * r * r;
                        System.out.println("Area of Circle = " + circleArea);
                        break;
                    case 2:
                        // Area of Rectangle
                        System.out.print("Enter width: ");
                        double width = input.nextDouble();
                        System.out.print("Enter height: ");
                        double height = input.nextDouble();

                        double rectangleArea = width * height;
                        System.out.println("Area of Rectangle = " + rectangleArea);
                        break;

                    case 3:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

                input.close();

                //Assignment_2_part2 Quadratic Equation
                Scanner Qua = new Scanner(System.in);
                // Read coefficients
                System.out.println("Enter Coefficient a:");
                double a = Qua.nextDouble();
                System.out.println("Enter Coefficient b:");
                double b = Qua.nextDouble();
                System.out.println("Enter Coefficient C:");
                double c = Qua.nextDouble();
                //Print equation form
                System.out.println("The form of the Equation is:" +a +"x^2" +b+"x+" + c +"=0");
                // calculate discriminant
                double discriminant =b*b-4*a*c;
                //check discriminant
                if (discriminant>0) {
                    System.out.println(" Roots are Real and different.");
                    double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
                    double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
                    System.out.println("The 1st  root of the equation =" + root1);
                    System.out.println("The 2nd root of the equation =" + root2);
                } else if (discriminant==0) {
                    System.out.println("roots are real and equal");
                    double root = -b / (2 * a);
                    System.out.println("the root of the equation" + root);
                } else {
                            System.out.println(" roots are complex and different." );
                        }
                    }
                }





