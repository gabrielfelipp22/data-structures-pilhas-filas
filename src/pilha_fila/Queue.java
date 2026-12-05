package pilha_fila;

public class Queue implements Queue_IF{
	private QueueNode head;
	private QueueNode tail;
	private int tamanho;
	private int quantidadeAtualDeElementos;
	
	
	public Queue (int tamanho) {
		this.head = null;
		this.tail = null;
		this.quantidadeAtualDeElementos = 0;
		this.tamanho = tamanho;
	}
	
	@Override
	public void enqueue(Integer novoElemento) {  // Nessa função, é adicionado um elemento no inicio da fila, onde é 
		if(isFull() != true) {                   // é alterado o tail, que passa a apontar a esse novo elemento.
			QueueNode novoNo = new QueueNode(novoElemento, null);
			if(head == null && tail == null ) {
				head = novoNo;
				tail = novoNo;
				quantidadeAtualDeElementos++;
			}else {
				tail.setNext(novoNo);
				tail = novoNo;
				quantidadeAtualDeElementos++;
			}
		}
		
	}

	@Override
	public Integer dequeue() { // Guarda o elemento a ser retirado e retorna ele. Assim como retira ele da fila, atualizando o head. 
		if(isEmpty() != true) { // o primeiro elemento da fila. 
			int noRemovido = head.getDado();
			if(head == tail) {
				head = tail = null;
				quantidadeAtualDeElementos--;
				return noRemovido;
			}else {
			head = head.getNext();
			quantidadeAtualDeElementos--;
			return noRemovido;
			}
		}
		return null;
	}

	@Override
	public boolean isEmpty() { // Analisa se a fila está vazia a retorna true ou false. 
		if(head == null) {
			return true;
		}else {
			return false;
		}
	}

	@Override
	public boolean isFull() { // Analisa se a fila está cheia a retorna true ou false.
		if(tamanho == quantidadeAtualDeElementos) {
			return true;
		}else {
			return false;
		}
	}

	@Override
	public Integer peek() { // Retorna o primeiro elemento da fila, ou seja, o dado do head.
		if(isEmpty() != true) {
			return head.getDado();
		}
		return null;
	}
	
	@Override
	public Integer[] toArray() { // Agrupa todos os elementos da fila num array. 
		Integer[] vetor = new Integer[quantidadeAtualDeElementos];
		QueueNode auxiliar = head;
		int i  = 0;
		while(auxiliar != null) {
			 vetor[i] = auxiliar.getDado();
			 i++;
			 auxiliar = auxiliar.getNext();
		}
		
		return vetor;
	}

}
