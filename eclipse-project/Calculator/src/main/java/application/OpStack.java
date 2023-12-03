package application;

public class OpStack {
    Stack opStack = new Stack();
    
    public void push(Symbol sym){
        Entry e = new Entry(sym);
        opStack.push(e);
    }
}
