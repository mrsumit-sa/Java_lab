import java.util.Scanner;

class Node {
    int data;
    Node prev, next;

    Node(int data) {
        this.data = data;
        prev = null;
        next = null;
    }
}

class DoublyLinkedList {
    Node head, tail;

    void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }
    void insertAfterPosition(int x, int p) {
        Node temp = head;
        for (int i = 0; i < p; i++) {
            temp = temp.next;
        }

        Node newNode = new Node(x);

        newNode.prev = temp;
        newNode.next = temp.next;

        if (temp.next != null) {
            temp.next.prev = newNode;
        } else {
            tail = newNode;
        }

        temp.next = newNode;
    }
    void printForward() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }
    void printBackward() {
        Node temp = tail;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }

        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        DoublyLinkedList list = new DoublyLinkedList();

        for (int i = 0; i < n; i++) {
            list.insertAtEnd(sc.nextInt());
        }

        int x = sc.nextInt();
        int p = sc.nextInt();

        list.insertAfterPosition(x, p);

        list.printForward();
        list.printBackward();

        sc.close();
    }
}
