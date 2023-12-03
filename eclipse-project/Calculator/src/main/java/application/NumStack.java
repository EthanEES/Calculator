package application;

public class NumStack{
    Stack numStack = new Stack();
    
    public void push(float f){
        Entry e = new Entry(f);
        numStack.push(e);
    }
}
