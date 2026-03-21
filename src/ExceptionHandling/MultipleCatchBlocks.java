package ExceptionHandling;

public class MultipleCatchBlocks {
    public static void main(String[] args) {
        try{
            int[] num= {1,2,3};
            System.out.println(num[5]);
        }
        catch(ArithmeticException e){
            System.out.println("Arithmetic Exception occurred");
            System.out.println(e);

        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array index is out of bounds");
            System.out.println(e);
        }
        catch(Exception e){
            System.out.println("General exception caught");
            System.out.println(e);
        }
    }
}
