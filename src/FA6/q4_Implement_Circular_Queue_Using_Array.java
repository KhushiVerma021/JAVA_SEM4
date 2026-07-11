package FA6;

public class q4_Implement_Circular_Queue_Using_Array {
    static class CircularQueue {

        int[] arr;
        int front;
        int rear;
        int size;

        CircularQueue(int n) {

            arr = new int[n];

            front = -1;
            rear = -1;

            size = n;
        }

        // Enqueue Operation
        void enqueue(int data) {
            if((rear+1)%size==front){
                System.out.println("-2");
                return;
            }

            if(front==-1){
                front=rear=0;
            }
            else{
                rear= (rear+1)%size;
            }
            arr[rear]= data;


        }

        // Dequeue Operation
        int dequeue() {
          if(front==-1){
              return -1;
          }
          int val= arr[front];
          if(front==rear){
              front=rear=-1;
          }
          else{
              front= (front+1)%size;
          }
          return val;
        }
    }

    public static void main(String[] args) {

        // PDF Sample Input:
        // 1 10
        // 1 20
        // 1 30
        // 2 2 2

        int q = 6;

        int[] queries = {
                1, 10,
                1, 20,
                1, 30,
                2,
                2,
                2
        };

        CircularQueue cq = new CircularQueue(q);

        int i = 0;

        while (i < queries.length) {

            int type = queries[i++];

            // Enqueue
            if (type == 1) {

                int item = queries[i++];

                cq.enqueue(item);
            }

            // Dequeue
            else if (type == 2) {

                System.out.print(cq.dequeue() + " ");
            }
        }
    }
}
