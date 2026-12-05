package pilha_fila;

public class StackNode {
	private Integer dado;
	private StackNode next;
	
	public StackNode(Integer dado, StackNode next) {
		this.dado =dado;
		this.next = next;
	}
	public Integer getDado() {
		return dado;
	}
	public StackNode getNext() {
		return next;
	}
	
	public void setNext(StackNode next) {
	    this.next = next;
	}
}
