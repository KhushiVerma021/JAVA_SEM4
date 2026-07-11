package queue;

public class CircularQueue {
    static int rear=-1;
    static int front=-1;
    static int size=5;
    static int[] arr= new int[size];

    static void enqueue(int n) {
        if ((rear + 1) % size == front) {
            System.out.println("Stack Overflow: Queue is full");
            return;
        }
        if (front == -1) {   //only when there is no el
            front = 0;
        }
        rear = (rear + 1) % size;
        arr[rear] = n;

    }

    static void dequeue() {
        if (front == -1) {
            System.out.println("Stack Underflow: Queue is empty");
            return;
        }
        if (front == rear) {  //only when there is one el
            front = rear = -1;
            return;
        }
        front = (front + 1) % size;
    }

    static void display() {
        int i = front;
        while (true) {
            System.out.println(arr[i] + " ");
            if (i == rear) break;   //reached the end of the queue
            i = (i + 1) % size;
        }
    }

    public static void main(String[] args) {
        enqueue(3);
        enqueue(5);
        enqueue(1);
        enqueue(6);
        dequeue();
        display();
    }
}
