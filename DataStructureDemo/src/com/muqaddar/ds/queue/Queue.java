package com.muqaddar.ds.queue;

public interface Queue {

    void enQueue(int element) throws QueueFullException;


    int deQueue() throws QueueEmptyException;

    int peek() throws QueueEmptyException;
}
