package lista_encadeada;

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

	public Iterator getIterator();
}