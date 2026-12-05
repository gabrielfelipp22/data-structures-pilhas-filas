package pilha_fila;

public class QueueNode {
	private Integer dado;
	private QueueNode next;
	
	public QueueNode(Integer dado, QueueNode next) {
		this.dado = dado;
		this.next = next;
	}
	public Integer getDado() {
		return dado;
	}
	public QueueNode getNext() {
		return next;
	}
	
	public void setNext(QueueNode next) {
	    this.next = next;
	}
}
