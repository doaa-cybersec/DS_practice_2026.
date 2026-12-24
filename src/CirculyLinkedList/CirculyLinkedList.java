package CirculyLinkedList;

import org.w3c.dom.Node;

public class CirculyLinkedList<E> {
    private Node<E> tail;
    private int size;

    public CirculyLinkedList() {
        tail = null;
        size = 0;
    }

    // Size
    public int size() {
        return size;
    }

    // Is Empty
    public boolean isEmpty() {
        return size() == 0;
    }

    // Add First
    public void addFirst(E data) {
        if (isEmpty()) {
            Node<E> newNode = new Node(data, null);
            tail = newNode;
            newNode.setNext(tail);
        } else {
            Node<E> newNode = new Node(data, tail.getNext());
            tail.setNext(newNode);
        }
        size++;
    }

    // Get First
    public E getFirst() {
        if (isEmpty()) {
            return null;
        }
        return tail.getNext().getData();
    }

    // Remove First
    public E removeFirst() {
        if (isEmpty()) return null;

        E delete = tail.getNext().getData();

        if (tail == tail.getNext())
            tail = null;
        else {
            tail.setNext(tail.getNext().getNext());
        }

        size--;
        return delete;
    }

    // Add Last
    public void addLast(E data) {
        addFirst(data);
        tail = tail.getNext();
    }

    // Get Last
    public E getLast() {
        if (isEmpty()) {
            return null;
        }
        return tail.getData();
    }

    // Remove Last
    public E removeLast() {
        if (isEmpty()) return null;

        E delete = tail.getData();

        if (tail == tail.getNext())
            tail = null;
        else {
            Node<E> temp = tail.getNext();

            while (temp.getNext() != tail) {
                temp = temp.getNext();
            }

            temp.setNext(tail.getNext());
            tail = temp;
        }

        size--;
        return delete;
    }

    // Display
    public void display() {
        if (isEmpty()) return;

        Node<E> temp = tail.getNext();

        do {
            System.out.print(temp.getData() + "-->");
            temp = temp.getNext();

        } while (temp != tail.getNext());

        System.out.println("go first:" + temp.getData());
    }

    // Rotate
    public void rotate() {
        if (tail != null)
            tail = tail.getNext();
    }

    // Node Class
    class Node<E> {

        private E data;
        private Node<E> next;

        public Node(E data, Node<E> next) {
            this.data = data;
            this.next = next;
        }

        public E getData() {
            return data;
        }

        public void setData(E data) {
            this.data = data;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> next) {
            this.next = next;
        }
    }
}



