package com.datastructures.linkedlist.singly.doubly.circular;

public class CircularNode <T>{
    T data;
    CircularNode<T> next;
    public CircularNode(T data){
        this.data=data;
        this.next=null;
    }
}
