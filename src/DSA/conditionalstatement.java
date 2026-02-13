package DSA;

public class conditionalstatement {

    public static void main(String[] args) {

        int number = 10;
        int marks = 78;
        int day = 3;
        int age = 20;

        // 1️⃣ Simple if
        if (number > 0) {
            System.out.println("Number is positive");
        }

        // 2️⃣ if-else
        if (number % 2 == 0) {
            System.out.println("Number is even");
        } else {
            System.out.println("Number is odd");
        }

        // 3️⃣ else-if ladder
        if (marks >= 90) {
            System.out.println("Grade A");
        } else if (marks >= 75) {
            System.out.println("Grade B");
        } else if (marks >= 60) {
            System.out.println("Grade C");
        } else {
            System.out.println("Fail");
        }

        // 4️⃣ Nested if
        if (age >= 18) {
            if (age <= 60) {
                System.out.println("Eligible to work");
            }
        }

        // 5️⃣ Switch statement
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                System.out.println("Invalid day");
        }

        // 6️⃣ Ternary operator
        String result = (number > 0) ? "Positive number" : "Negative number";
        System.out.println(result);
    }
}
