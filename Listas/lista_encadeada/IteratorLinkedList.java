package lista_encadeada;

public class IteratorLinkedList implements Iterator {
    Node currentNode;

    public IteratorLinkedList (Node node) {
        this.currentNode = node;
    }
    @Override
    public boolean hasNext() {
        return this.currentNode.getNext() != null;
    }
    @Override
    public int getNextElement() {
        int data = this.currentNode.getData();
        this.currentNode = this.currentNode.getNext();
        return data;
    }
}