package TAD;

public class LlistaNodes {

    Node head, tail;
    int numNodes;

    public LlistaNodes(){
        head=null;
        tail=null;
        numNodes=0;
    }

    public boolean isEmpty(){
        return head==null && tail==null;
    }

    public void preppend(int v){
        if(isEmpty()){
            Node n= new Node(v);
            head=n;
            tail=n;
        }else{
            Node n= new Node(v,head);
            head= n;
        }
        numNodes++;
    }

    public void append(int v){
        if(isEmpty()){
            Node n= new Node(v);
            head=n;
            tail=n;
        }else{
            Node n= new Node(v);
            tail.seg=n;
            tail=n;
        }
        numNodes++;
    }

    public void insertAt(int i, int v){
        if(i==0){
            preppend(v);
        } else if (i==numNodes-1) {
            append(v);
        }else{
            int k=0;
            Node nAnt= head;
            while(k<i-1){
                nAnt= nAnt.seg;
                k++;
            }
            Node nSeg= nAnt.seg;
            Node nouNode= new Node(v,nSeg);
            nAnt= nouNode;
            numNodes++;
        }
    }

    public int numElements(){
        int n=0;
        Node x= head;
        while(x.seg!=null){
            x = x.seg;
            n++;
        }
        return n;
    }

    public int numElements2(){
        return numNodes;
    }

    public int getFirst(){return head.valor;}
    public int getLAst(){return tail.valor;}

    public int getElementAt(int i){
        if(i<numNodes){
            int k=0;
            Node n= head;
            while(k<i){
                n=n.seg;
                k++;
            }
            return n.valor;
        }else{
            return -1;
        }
    }

}
