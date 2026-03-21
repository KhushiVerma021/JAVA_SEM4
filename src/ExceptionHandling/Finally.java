package ExceptionHandling;

public class Finally {
    public static int test(){
        try{
            return 10;

        }
        finally{
            System.out.println("Finally Executed");
        }
    }
    public static void main(String[] args) {
        System.out.println(test());

        try{
            int x= 10/0;
            System.out.println("Outer Try");


        }
        catch(ArithmeticException e){
            System.out.println(e);
            System.out.println("Caught");
        }
        finally{
            try {
                int x = 10 / 0;
                System.out.println("Inner Try");

            }
            catch(ArithmeticException e){
                System.out.println("Caught");
                System.out.println(e);

            }
            finally{
                System.out.println("Finally inside box");
            }
            System.out.println("Finally Block");
        }

    }
}
