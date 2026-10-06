package com.github.gmsitalo.estudo.listas.listaencadeada;

public class LinkedListIteratorLinkedList implements LinkedListIterator {
    Node currentNode;

    public LinkedListIteratorLinkedList(Node node) {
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