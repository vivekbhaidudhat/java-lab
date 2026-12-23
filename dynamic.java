import java.util.Scanner;
class dynamic {
    public static void main(String args[]){
        Scanner obj = new Scanner(System.in);
		
        System.out.print("Enter first value: ");
        int val1 = obj.nextInt();
		
        System.out.print("Enter second value: ");
        int val2 = obj.nextInt();
		
        System.out.println("Sum of val1 and val2 = " + (val1 + val2));
        System.out.println("Sub of val1 and val2 = " + (val1 - val2));
        System.out.println("Multi of val1 and val2 = " + (val1 * val2));
        if (val2 == 0){
            System.out.println("Cannot divide by 0");
        } else{
            System.out.println("Div of val1 and val2 = " + (val1 / val2));
        }
    }
}
