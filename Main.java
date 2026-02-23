import java.awt.*;
import java.sql.SQLOutput;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Scanner;

public class Main {
  public static void main (String[] args) {
//    int[] numbers = {11,2,31,4,52};
//    System.out.println(numbers.length);
//    Arrays.sort(numbers);
//    System.out.println(Arrays.toString(numbers));
//    int x = 3;
//    int y = x++;
//    System.out.println(x);
//    System.out.println(y);
//    float a = 5 * 4 % 3;
//    System.out.println(a);

//    short x = 1;
//    int y = x + 2;
//    System.out.println(y);
//
//    double xx = 1.1;
//    double yy = (int)x + 2;
//    System.out.println(yy);
//
//    String s = "1";
//    int t = Integer.parseInt(s) + 2;
//    System.out.println(t);


//    String message = "Hello World" + "!!";
//    System.out.println(message.endsWith("!!"));
//    System.out.println(message.length());
//    System.out.println(message.replace("!","*"));

//    Point point1 = new Point(1,1);
//    Point point2 = point1;
//    point1.x = 2;
//    System.out.println(point2);

//    System.out.println("Hello World");

//    byte age = 30;
//    long viewsCount = 3_123_456_789L;
//    float price = 10.99F;
//    char letter = 'A';
//    boolean isEligible = false;
//    System.out.println(viewsCount);
//    System.out.println(price);
//    System.out.println(letter);
//    System.out.println(isEligible);

//    Date now = new Date();
//    System.out.println(now);

//    double result = Math.round(Math.random()*100);
//    System.out.println(result);

//    NumberFormat currency = NumberFormat.getCurrencyInstance();
//    String result = currency.format(123986434.4335);
//    System.out.println(result);
//
//    String res = NumberFormat.getPercentInstance().format(0.1);
//    System.out.println(res);

    Scanner scan = new Scanner(System.in);
    System.out.print("AGE : ");
    byte age = scan.nextByte();
    System.out.println("You are " +  age + " years old");


    int temp = 120000;
    System.out.println(NumberFormat.getNumberInstance().format(temp));



  }
}
