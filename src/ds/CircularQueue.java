package ds;

public class CircularQueue {

    Object[] data;
    int front;
    int rear;
    int size;
    int capacity;

    public CircularQueue(int capacity){

        this.capacity = capacity;
        data = new Object[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(Object value){

        rear = (rear + 1) % capacity;

        data[rear] = value;

        size++;
    }

    public Object dequeue(){

        Object value = data[front];

        front = (front + 1) % capacity;

        size--;

        return value;
    }
}