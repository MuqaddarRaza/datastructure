package com.muqaddar.ds.queue;

public class QueueImpl implements Queue {

    static {
        System.out.println("##########Queue Demo#############");
    }

    private int queueSize  = 5;
    private int queueArr []= new int[queueSize];
    private int rear = -1;
    private int front = 0;
    private int itemCount = 0;

    public QueueImpl(int queueSize) {
        this.rear = -1;
        this.front = 0;
        this.itemCount = 0;
        this.queueSize = queueSize;

    }

    private boolean isFull(){
        if(itemCount == queueSize){
            return true;
        }
        return false;
    }
    private boolean isEmpty(){
        if(itemCount == 0){
            return true;
        }
        return false;
    }

    @Override
    public  void enQueue(int element)throws QueueFullException{

        //check if queue is full; return the error
        if(isFull()){
            throw new QueueFullException("Queue is full");
        }
        //if queue is not full then put the data in rear and
        if(rear == queueSize -1){
            rear = -1;
        }
        queueArr[++rear] = element;
        itemCount ++;
    }
    @Override
    public int deQueue() throws QueueEmptyException{
        int data = 0;
        if(isEmpty()){
            throw new QueueEmptyException("Queue is Empty");
        }
        data  = queueArr[front++];
        itemCount --;
        if(front == queueSize){
            front = 0;
        }
       return data;
    }

    @Override
    public int peek() throws QueueEmptyException {
        if(isEmpty()){
            throw new QueueEmptyException("queue is empty");
        }
        return queueArr[front];
    }


    public static void main(String[] args) {


        try {

            Queue queue = new QueueImpl(5);

            queue.enQueue(5);
            queue.enQueue(4);
            queue.enQueue(3);
            //System.out.println(queue.deQueue());
            queue.enQueue(2);
            queue.enQueue(1);
            System.out.println(queue.deQueue());
            System.out.println(queue.deQueue());
            System.out.println(queue.deQueue());
            queue.enQueue(10);
            queue.enQueue(11);
            //queue.enQueue(12);
            //queue.enQueue(13);
            //queue.enQueue(14);
            queue.enQueue(15);

            System.out.println(queue.deQueue());
            System.out.println(queue.deQueue());
            System.out.println(queue.peek());
            System.out.println(queue.deQueue());
            System.out.println(queue.deQueue());
            System.out.println(queue.deQueue());
            System.out.println(queue.deQueue());





        } catch (QueueFullException | QueueEmptyException ex) {
            System.out.println(ex.getMessage());
        }

    }

}
