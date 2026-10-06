package com.github.gmsitalo.estudo.listas.listaencadeada;

public interface LinkedList { 
    public void addFirst(int data);
	
	public void addLast(int data);
	
	public boolean insertAfter(int inclusionPosition, int data);
	
	public boolean removeFirst();
	
	public boolean removeLast();
	
	public boolean removeAfter(int position);
	
	public int getData(int position);
	
	public int getTotal();
	
	@Override
	public String toString();

	public LinkedListIterator getIterator();
}