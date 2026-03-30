package pilha;

public class PilhaStrings {
    private static class No { String v; No nx; No(String v, No nx){ this.v=v; this.nx=nx; } }
    private No topo; private int tam;
    public void push(String v){ topo = new No(v, topo); tam++; }
    public String pop(){ if(isEmpty()) throw new IllegalStateException("Pilha vazia"); String v=topo.v; topo=topo.nx; tam--; return v; }
    public String top(){ if(isEmpty()) throw new IllegalStateException("Pilha vazia"); return topo.v; }
    public boolean isEmpty(){ return tam==0; }
    public int size(){ return tam; }
    @Override public String toString(){ StringBuilder sb=new StringBuilder("[topo -> "); for(No n=topo;n!=null;n=n.nx){ sb.append(n.v); if(n.nx!=null) sb.append(", "); } return sb.append("]").toString(); }
}