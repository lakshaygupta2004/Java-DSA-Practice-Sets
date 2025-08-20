import java.util.LinkedList;

class LL {
    Node head;
    private int size;
    LL(){
        this.size = 0;
    }
    class Node {
        String data;
        Node next;

        Node(String data){
            this.data = data;
            this.next = null;
            size++;
        }
    }
    public void addFirst(String data){
     Node newNode = new Node(data);
     if(head == null){
         head = newNode;
         return;
     }
     newNode.next = head;
     head = newNode;
    }
     public void addLast(String data){
         Node newNode = new Node(data);
         if(head == null){
             head = newNode;
             return;
         }
         Node currNode = head;
         while(currNode.next != null){
             currNode = currNode.next;
         }
         currNode.next = newNode;
     }
     public void printList(){
        if(head == null){
            System.out.println("List is empty");
            return;
        }
         Node currNode = head;
         while(currNode != null){
             System.out.print(currNode.data + "->");
             currNode = currNode.next;
         }
         System.out.println("NULL");
     }
     public void deleteFirst(){
         if(head == null){
             System.out.println("List is empty");
             return;
         }
         size--;
         head = head.next;
     }
     public void deleteLast(){
         if(head == null){
             System.out.println("List is empty");
             return;
         }
         size--;
         if(head.next == null){
             head = null;
             return;
         }
         Node secondLast = head;
         Node lastNode = head.next;
         while(lastNode.next != null){
             lastNode = lastNode.next;
             secondLast = secondLast.next;
         }
         secondLast.next = null;
     }
     public int getSize(){
        return size;
     }
     public void reverseIterate(){
         if(head == null || head.next == null){
             return;
         }
        Node prevNode = head;
        Node currNode = head.next;
        while(currNode != null){
            Node nextNode = currNode.next;
            currNode.next = prevNode;

            prevNode = currNode;
            currNode = nextNode;
        }
        head.next = null;
        head = prevNode;
     }
     public Node reverseRecursive(Node head){
         if(head == null || head.next == null){
             return head;
         }
        Node newHead = reverseRecursive(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
     }
                                                 // Linked List
    public static void main(String[] args) {
        LL list = new LL();
        list.addFirst("A");
        list.addFirst("IS");
        list.printList();
        list.addLast("LIST");
        list.printList();
        list.addFirst("THIS");
        list.printList();
        System.out.println();

        list.reverseIterate();
        list.printList();
        System.out.println();

        list.head = list.reverseRecursive(list.head);
        list.printList();
        System.out.println();

        list.deleteFirst();
        list.printList();
        list.deleteLast();
        list.printList();
        System.out.println(list.getSize());
        list.addFirst("THIS");
        list.printList();
        System.out.println(list.getSize());
        System.out.println();

        LinkedList<String> list1 = new LinkedList<String>();
        list1.addFirst("hello!");
        list1.addLast("LEARNER");
        System.out.println(list1);
        System.out.println(list1.size());

        for(int i=0; i<list1.size(); i++){
            System.out.print(list1.get(i) + " -> ");
        }
        System.out.print("null");
        System.out.println();

        list1.removeFirst();
        System.out.println(list1);
        list1.removeLast();
        System.out.println(list1);
        System.out.println(list1.size());
    }
}