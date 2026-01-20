package lista_encadeada;

public interface LinkedList { 
    public void addFirst(int dado);
	
	public void addLast(int dado);
	
	public boolean insertAfter(int posicaoInclusao, int dado);
	
	public boolean removeFirst();
	
	public boolean removeLast();
	
	public boolean removeAfter(int posicao);
	
	public int getData(int posicao);
	
	public int getTotal();
	
	@Override
	public String toString();

	Iterator getIterator();
}