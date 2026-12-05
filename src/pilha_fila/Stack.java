package pilha_fila;

public class Stack implements Stack_IF{
	private StackNode topo;
	private int tamanho;
	private int quantidadeAtualDeElementos;
	
	public Stack(int tamanho) {
		this.topo = null;
		this.tamanho = tamanho;
		this.quantidadeAtualDeElementos = 0;
		
	}
	
	@Override
	public Integer pop() { //Nesse método, ele para de referenciar o topo e passa a referenciar o nó antes dele, sem eliminar
		if(isEmpty() != true ) { // o dado da pilhas, apenas desconectando o nó da pilha.
			Integer noRemovido = topo.getDado();
			topo = topo.getNext();
			quantidadeAtualDeElementos--;
			return noRemovido;
		}
		return null;
	}

	@Override
	public void push(Integer novoElemento) {
		if(isFull() != true) {
			StackNode novoNo = new StackNode(novoElemento, null);
			novoNo.setNext(topo); 
			topo = novoNo;
			quantidadeAtualDeElementos++;
			}		
	}

	@Override
	public boolean isEmpty() {
		//Pega o topo da pilha e analisa se é nulo, se sim, retorna true, se não retorna falso.
		if(topo == null) {
			return true;
		}else {
			return false;
		}
	}

	@Override
	public boolean isFull() {
		// Compara o tamanho da pilha com a quanntidade de elementos presentes, se houver igualdade, a pilha está cheia
		if(tamanho == quantidadeAtualDeElementos ) {
			return true;
		}else {
			return false;
		}
	}

	@Override
	public Integer top() { // Analisa se a pilha está vazia e retorna o dado atraves do topo.dado();
		if(isEmpty() != true) {
			return topo.getDado();
		}
		return null;
	}

	@Override
	public Integer[] toArray() { // Armazena os dados da pilha num array e retorna ele.
		Integer[] vetor = new Integer[quantidadeAtualDeElementos];
		StackNode auxiliar = topo;
		int i  = 0;
		while(auxiliar != null) {
			 vetor[i] = auxiliar.getDado();
			 i++;
			 auxiliar = auxiliar.getNext();
		}
		
		return vetor;
	}

}
