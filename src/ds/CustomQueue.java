package ds;

public class CustomQueue {

    Object[] data;
    int front;
    int rear;
    int size;

    public CustomQueue(int capacity){

        data = new Object[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(Object value){

        rear++;
        data[rear] = value;
        size++;
    }

    public Object dequeue(){

        Object value = data[front];

        front++;
        size--;

        return value;
    }

    public boolean isEmpty(){

        return size == 0;
    }
}