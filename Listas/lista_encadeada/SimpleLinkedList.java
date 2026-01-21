package lista_encadeada;

public class SimpleLinkedList implements LinkedList{
    int listLength;
    IteratorLinkedList iterator;
    Node firstNode;

    public SimpleLinkedList(int data) {
        Node supportNode = new Node(data);
        firstNode = supportNode;
        this.listLength += 1;
        iterator = new IteratorLinkedList(supportNode);
    }
    @Override
    public void addFirst(int data) {
        Node supportNode = new Node(data);
        supportNode.setNext(firstNode);
        this.firstNode = supportNode;
        this.listLength += 1;
    }
    @Override
    public void addLast(int data) {
        Node currentNode = this.firstNode;
        while (currentNode.getNext() != null) {
            currentNode = currentNode.getNext();
        }
        Node newNode = new Node(data);
        currentNode.setNext(newNode);
        this.listLength += 1;
    }
    @Override
    public boolean insertAfter(int inclusionPosition, int data) {
        if (inclusionPosition > this.listLength) {
            return false;
        }
        Node currentNode = this.firstNode;
        for (int i = 0; i < inclusionPosition; i++) {
            currentNode = currentNode.getNext();
        }
        Node newNode = new Node(data);
        currentNode.setNext(newNode);
        this.listLength += 1;
        return true;
    }
    @Override
    public boolean removeFirst() {
        if (firstNode == null) {
            return false;
        }
        this.firstNode = firstNode.getNext();
        listLength -= 1;
        return true;
    }
    @Override
    public boolean removeLast() {
        if (firstNode == null) {
            return false;
        }
        Node currentNode = this.firstNode;
        Node previousNode = null;
        while (currentNode.getNext() != null) {
            previousNode = currentNode;
            currentNode = currentNode.getNext();
        }
        if (previousNode != null) {
            previousNode.setNext(null);
        } else {
            this.firstNode = null;
        }
        this.listLength -= 1;
        return true;
    }
}
