package com.github.gmsitalo.estudo.listas.listaencadeada;

public class SimpleLinkedList implements LinkedList{
    int listLength = 0;
    LinkedListIteratorLinkedList iterator;
    Node firstNode;

    public SimpleLinkedList(int data) {
        Node supportNode = new Node(data);
        firstNode = supportNode;
        this.listLength ++;
        iterator = new LinkedListIteratorLinkedList(supportNode);
    }
    @Override
    public void addFirst(int data) {
        Node supportNode = new Node(data);
        supportNode.setNext(firstNode);
        this.firstNode = supportNode;
        this.listLength ++;
    }
    @Override
    public void addLast(int data) {
        Node currentNode = this.firstNode;
        while (currentNode.getNext() != null) {
            currentNode = currentNode.getNext();
        }
        Node newNode = new Node(data);
        currentNode.setNext(newNode);
        this.listLength ++;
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
        Node newNode2 = new Node(data);
        newNode2.setNext(currentNode.getNext());
        currentNode.setNext(newNode2);
        this.listLength ++;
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
    @Override
public boolean removeAfter(int position) {
    if (position < 0 || position >= this.listLength - 1) {
        return false;
    }
    Node currentNode = this.firstNode;
    for (int i = 0; i < position; i++) {
        currentNode = currentNode.getNext();
    }
    Node nodeToRemove = currentNode.getNext();
    currentNode.setNext(nodeToRemove.getNext());
    this.listLength--;
    return true;
    }
    @Override
    public int getData(int position) {
        if (position < 0 || position >= this.listLength) {
            throw new IndexOutOfBoundsException("Invalid position");
        }
        Node dataNode = this.firstNode;
        for (int i = 0; i < position; i++) {
            dataNode = dataNode.getNext();
        }
        return dataNode.getData();
    }
    @Override
    public int getTotal() {
        int total = 0;
        LinkedListIteratorLinkedList tempIterator = new LinkedListIteratorLinkedList(this.firstNode);
        while (tempIterator.hasNext()) {
            total = tempIterator.getNextElement() + total;
        }
        return total;
    }
    @Override
    public LinkedListIterator getIterator() {
        return new LinkedListIteratorLinkedList(this.firstNode);
    }
    @Override
	public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        LinkedListIterator iter = getIterator();
        while (iter.hasNext()) {
            sb.append(iter.getNextElement());
            if (iter.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
