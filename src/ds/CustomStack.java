package ds;

public class CustomStack {

    Object[] data;
    int top;

    public CustomStack(int capacity){

        data = new Object[capacity];
        top = -1;
    }

    public void push(Object value){

        top++;
        data[top] = value;
    }

    public Object pop(){

        Object value = data[top];

        top--;

        return value;
    }

    public boolean isEmpty(){

        return top == -1;
    }
}