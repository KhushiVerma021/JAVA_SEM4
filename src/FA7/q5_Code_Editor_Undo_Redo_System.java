package FA7;

public class q5_Code_Editor_Undo_Redo_System {

        static class Node {

            int data;
            Node next;

            Node(int data) {

                this.data = data;
            }
        }

        static class StackLinkedList {

            Node top;

            // Push Operation
            void push(int data) {

              Node newNode= new Node(data);
              newNode.next= top;
              top= newNode;
            }

            // Pop Operation
            int pop() {

             if(top==null){
                 return -1;

             }
             int val= top.data;
                top= top.next;
                return val;
            }
        }

        public static void main(String[] args) {

            // PDF Sample Input:
            // 8
            // 1 3 2 1 4 1 2 2 1 6 2 2

            int q = 8;

            int[] queries = {
                    1, 3,
                    2,
                    1, 4,
                    1, 2,
                    2,
                    1, 6,
                    2,
                    2
            };

            StackLinkedList st = new StackLinkedList();

            int i = 0;

            while (i < queries.length) {

                int type = queries[i++];

                // Push
                if (type == 1) {

                    int item = queries[i++];

                    st.push(item);
                }

                // Pop
                else if (type == 2) {

                    System.out.print(st.pop() + " ");
                }
            }
        }
}
