package Stack;

public class StackUsingArray {
    static int size=5;
    static int[] arr= new int[size];
    static int top=-1;
    static void push(int x){
        if(top==size-1){
            System.out.println("Full stack");
            return;
        }
        top++;
        arr[top]=x;
    }
    static int pop(){
        if(top==-1){
            System.out.println("Empty Stack");
            return -1;
        }
        int removed= arr[top];
        top--;
        return removed;

    }
    static int peek(){
        if(top==-1){
            System.out.println("Empty stack");
            return -1;
        }
        return arr[top];
    }
    static boolean isEmpty(){
        return top==-1;
    }
    static void display(){
        for(int i= top; i>=0; i--){
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args) {
        push(10);
        push(20);
        push(30);
        display();
        pop();
        display();
        push(40);
        display();




    }
}
