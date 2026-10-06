package com.github.gmsitalo.estudo.listas.listaencadeada;

public class Main {
    public static void main(String[] args) {
        LinkedList list = new SimpleLinkedList(2);
        list.addLast(4);
        System.out.println(list.getTotal());
        list.addFirst(9);
        System.out.println(list.getTotal());
        list.insertAfter(2, 7);
        System.out.println(list.toString());
        System.out.println(list.getTotal());
    }
}
