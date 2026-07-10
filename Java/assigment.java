q1 . WAP to calculate area and circumference when radius is 5cm

public class CircleCalculator {
    public static void main(String[] args) {
        double radius = 5.0; 
        double area = Math.PI * radius * radius;
        double circumference = 2 * Math.PI * radius;
        
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + area);
        System.out.println("Circumference: " + circumference);
    }
}




// q2  WAP to calculate celcius when temperature is 66 Fahrenheit.

public class TemperatureConverter {
    public static void main(String[] args) {
        double fahrenheit = 66.0;
        double celsius = (fahrenheit - 32) * 5 / 9;
        
        System.out.println("Fahrenheit: " + fahrenheit);
        System.out.println("Celsius: " + celsius);
    }
}



q3 WAP to swap two numbers using a third variable.

public class SwapWithTemp {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        
        System.out.println("Before: a = " + a + ", b = " + b);
        
        int temp = a;
        a = b;
        b = temp;
        
        System.out.println("After: a = " + a + ", b = " + b);
    }
}


q4

public class SwapWithoutTemp {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        
        System.out.println("Before: a = " + a + ", b = " + b);
        
        a = a + b;
        b = a - b;
        a = a - b;
        
        System.out.println("After: a = " + a + ", b = " + b);
    }
}


q5

public class DaysConverter {
    public static void main(String[] args) {
        int totalDays = 45;
        int weeks = totalDays / 7;
        int remainingDays = totalDays % 7;
        
        System.out.println("Total Days: " + totalDays);
        System.out.println("Weeks: " + weeks);
        System.out.println("Remaining Days: " + remainingDays);
    }
}


q6

public class EvenOddConditional {
    public static void main(String[] args) {
        int number = 7;
        String result = (number % 2 == 0) ? "Even" : "Odd";
        
        System.out.println("Number: " + number + " is " + result);
    }
}


q7

public class MaxNumber {
    public static void main(String[] args) {
        int a = 15;
        int b = 25;
        int larger = (a > b) ? a : b;
        
        System.out.println("Larger value: " + larger);
    }
}


q8

public class AbsoluteValue {
    public static void main(String[] args) {
        int number = -15;
        int absoluteValue = (number < 0) ? -number : number;
        
        System.out.println("Absolute value of " + number + " is " + absoluteValue);
    }
}


q9

public class NumberTypeCheck {
    public static void main(String[] args) {
        int number = -8;
        String result = (number > 0) ? "Positive" : (number < 0) ? "Negative" : "Zero";
        
        System.out.println("The number is: " + result);
    }
}


q10

public class FindMedian {
    public static void main(String[] args) {
        int a = 15;
        int b = 25;
        int c = 20;

        int median = (a > b) 
            ? ((b > c) ? b : (a > c ? c : a)) 
            : ((a > c) ? a : (b > c ? c : b));

        System.out.println("Values: " + a + ", " + b + ", " + c);
        System.out.println("Median value is: " + median);
    }
}


q11

public class EvenOddBitwise {
    public static void main(String[] args) {
        int number = 13;
        String result = ((number & 1) == 0) ? "Even" : "Odd";
        
        System.out.println("Number " + number + " is " + result);
    }
}


q12

public class SwapXOR {
    public static void main(String[] args) {
        int a = 12;
        int b = 25;
        
        System.out.println("Before: a = " + a + ", b = " + b);
        
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        
        System.out.println("After: a = " + a + ", b = " + b);
    }
}





decision making statement are used a given set of statements on the basis of condition. It is used to perform different actions based on different conditions. itt is of 4 types 1 if 2 if-else 3 nested if 4 switch case.

value 