//public class queue {
import java.util.Scanner;

    public class queue {

        static int[] queue;
        static int front = -1;
        static int rear = -1;
        static int count = 0;
        static int capacity;


        static boolean isEmpty() {
            return count == 0;
        }


        static boolean isFull() {
            return count == capacity;
        }


        static void enqueue(int value) {

            if (isFull()) {
                System.out.println(" Queue waa full");
                return;
            }


            for (int i = 0; i < count; i++) {
                int index = (front + i) % capacity;

                if (queue[index] == value) {
                    System.out.println(" Duplicate value ayaa jiro");
                    return;
                }
            }

            if (isEmpty()) {
                front = 0;
            }

            rear = (rear + 1) % capacity;
            queue[rear] = value;
            count++;

            System.out.println(value + " inserted ayaa la sameyay");
        }


        static void dequeue() {

            if (isEmpty()) {
                System.out.println(" Queue waa empty waxba kuma jiraan");
                return;
            }

            System.out.println("Deleted element: " + queue[front]);

            front = (front + 1) % capacity;
            count--;

            if (count == 0) {
                front = -1;
                rear = -1;
            }
        }


        static void display() {

            if (isEmpty()) {
                System.out.println("Queue waa empty waxba kuma jiraan");
                return;
            }

            System.out.println("Queue elements");

            for (int i = 0; i < count; i++) {
                int index = (front + i) % capacity;
                System.out.print(queue[index] + " ");
            }

            System.out.println();
        }

        // Search for an element
        static void search(int value) {

            if (isEmpty()) {
                System.out.println("Queue is empty waxba kuma jiraan");
                return;
            }

            for (int i = 0; i < count; i++) {
                int index = (front + i) % capacity;

                if (queue[index] == value) {
                    System.out.println(value + " wala helay4queue");
                    return;
                }
            }

            System.out.println(value + "  queue lama helin");
        }

        // Main method
        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            System.out.print("Enter queue capacity ");
            capacity = input.nextInt();

            if (capacity <= 0) {
                System.out.println("Capacity waa inuu ka badnadaa zero");
                input.close();
                return;
            }

            queue = new int[capacity];

            int choice, value;

            do {
                System.out.println("1. Insert");
                System.out.println("2. Delete ");
                System.out.println("3. Display the Queue");
                System.out.println("4. Search");


            System.out.print("DOORO MIDKA RABTO");
                choice = input.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("SOO GELI QIIMAHA ");
                        value = input.nextInt();
                        enqueue(value);
                        break;

                    case 2:
                        dequeue();
                        break;

                    case 3:
                        display();
                        break;

                    case 4:
                        System.out.print("SOO GELI value  AAD RAADINESO: ");
                        value = input.nextInt();
                        search(value);
                        break;




                }

            } while (choice != 5);

            input.close();
        }
    }


