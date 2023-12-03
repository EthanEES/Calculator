package application;

public class StrStack {
    Stack numStack = new Stack();
    
    public void push(String str){
        Entry e = new Entry(str);
        numStack.push(e);
    }
}
