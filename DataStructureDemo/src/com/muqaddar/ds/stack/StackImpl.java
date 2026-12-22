package com.muqaddar.ds.stack;

public class StackImpl implements Stack {

     {
        System.out.println("##########Stack Demo#############");
    }

    private int size = 5;
    private int stackArr[] = new int[5];

    private int dataCount = 0;
    private int currentIndex = 0;
    @Override
    public void pushData(int data) throws CustomMessageException{
        if(isFull()){
            throw new CustomMessageException("Stack is full");
        }
        stackArr[currentIndex++] = data;
        dataCount++;
    }
    @Override
    public int pullData() throws CustomMessageException{
        int data = 0;
        if(isEmpty()){
            throw new CustomMessageException("Stack is empty");
        }


        data = stackArr[--currentIndex];
        dataCount--;
        return data;
    }
    public  boolean isFull(){
        if(dataCount == size){
            return true;
        }
        return false;
    }
    public  boolean isEmpty(){
        if(dataCount == 0){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        try{
            Stack stackImpl = new StackImpl();

            stackImpl.pushData(1);
            stackImpl.pushData(2);
            stackImpl.pushData(3);
            stackImpl.pushData(4);
            System.out.println(stackImpl.pullData());
            System.out.println(stackImpl.pullData());
            System.out.println(stackImpl.pullData());
            stackImpl.pushData(10);
            System.out.println(stackImpl.pullData());

        }catch (CustomMessageException ex){
            System.out.println(ex.getMessage());
        }
    }
}
