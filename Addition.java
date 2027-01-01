/*public class Addition {
    public static void main(String[] args){
        int a=10;
        
        int b=20;
    System.out.println("Addition of the two numbers is: " + (a + b));
}
} */


//USING SCANNER CLASS 

/*import java.util.Scanner;
public class Addition {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the first Number:");
        int a= sc.nextInt();
         System.out.println("Enter the first Number:");
        int b= sc.nextInt();
    System.out.println("Addition of the two numbers is: " + (a + b));
    sc.close();
} 
}*/


//USER-DEFINED METHOD(HAS FOUR TYPES OF METHODS)

/*public class Addition{
        static int add(int a,int b)//method is a block of code that performs particular tasks
        {
            return a+b;
        } 
        public static void main(String[] args) {
            int result=add(10, 30);
            System.out.println("Addition of the two numbers is: " + result);
        }
    }*/

//ARGUMENTS AND PARAMETER
//ARGUMENTS==ACTUAL VALUE
//PARAMETER==VARIABLES RECEVING VALUES

//USING OBJECT
/*public class Addition{
         int add(int a,int b)//method is a block of code that performs particular tasks
        {
            return a+b;
        } 
        public static void main(String[] args) {
            Addition obj= new Addition();
            int result=obj.add(10, 30);
            System.out.println("Addition of the two numbers is: " + result);
        }
    }
*/