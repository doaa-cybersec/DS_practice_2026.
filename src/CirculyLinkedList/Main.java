package CirculyLinkedList;

public class Main {
    public static void main(String[] args){
        CirculyLinkedList<Integer> clist =new CirculyLinkedList<Integer>();
         clist.addFirst(10);
        clist.addFirst(20);

        clist.addLast(30);
        clist.addLast(40);
        clist.addLast(60);
        clist.addLast(50);

        clist.removeFirst();
        clist.removeLast();
        System.out.println(clist.getLast());

        clist.display();
        clist.rotate();
        clist.display();

    }
}
