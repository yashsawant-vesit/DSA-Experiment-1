import java.util.*;

class BrowserHistory {
    String[] stack;
    int top;
    int size;

    BrowserHistory(int size) {
        this.size = size;
        stack = new String[size];
        top = -1;
    }

    // Push Operation
    void push(String url) {
        if (top == size - 1) {
            System.out.println("History is Full!");
        } else {
            stack[++top] = url;
            System.out.println(url + " visited.");
        }
    }

    // Pop Operation
    void pop() {
        if (top == -1) {
            System.out.println("No pages in history.");
        } else {
            System.out.println("Going back from: " + stack[top--]);
        }
    }

    // Peek Operation
    void peek() {
        if (top == -1) {
            System.out.println("No current page.");
        } else {
            System.out.println("Current Page: " + stack[top]);
        }
    }

    // Display Operation
    void display() {
        if (top == -1) {
            System.out.println("History is Empty.");
        } else {
            System.out.println("Browser History:");
            for (int i = top; i >= 0; i--) {
                System.out.println(stack[i]);
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BrowserHistory bh = new BrowserHistory(5);

        int choice;
        String url;

        do {
            System.out.println("\n1. Visit Page");
            System.out.println("2. Back");
            System.out.println("3. Current Page");
            System.out.println("4. Display History");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter URL: ");
                    url = sc.nextLine();
                    bh.push(url);
                    break;

                case 2:
                    bh.pop();
                    break;

                case 3:
                    bh.peek();
                    break;

                case 4:
                    bh.display();
                    break;

                case 5:
                    System.out.println("Program Ended.");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}