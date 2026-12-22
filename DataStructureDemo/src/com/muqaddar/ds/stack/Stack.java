package com.muqaddar.ds.stack;

public interface Stack {

    void pushData(int data)throws CustomMessageException;
    int pullData()throws CustomMessageException;

}
