package com.datastructures.linkedlist.singly.doubly.circular;

public class SinglyLinkedList <T>{
    private Node <T> head;
    public SinglyLinkedList(){
        this.head=null;
    }
    public void add(T data){
        Node<T> newNode = new Node<>(data);
        if(head==null){
            head= newNode;
        }else{
            Node<T> current = head;
            while(current.next != null){
                current= current.next;
            }
            current.next= newNode;
        }
    }
    public void addFirst (T data)
    {
        Node <T> newNode = new Node<>(data);
        newNode.next = head;
        head = newNode;
    }
    public T get (int index)
    {
        if(head==null|| index <0)
        {
            return null;
        }
        Node<T> current = head;
        int count =0;
        while (current!= null) {
            if (count == index) {
                return current.data;
            }
            current= current.next;
            count++;
        }
        return null;
    }
    public int size ()
    {
        int count =0;
        Node<T> current = head;
        while (current != null)
        {
            count++;
            current = current.next;
        }
        return count;
    }
    public boolean contains(T data) {
        Node<T> current = head;

        while (current != null) {
            if (current.data.equals(data)) {
                return true;
            }
            current = current.next;
        }

        return false;
    }
    public boolean remove(T data) {
        if (head == null) return false;

        if (head.data.equals(data)) {
            head = head.next;
            return true;
        }

        Node<T> current = head;
        while (current.next != null) {
            if (current.next.data.equals(data)) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }
        return false;
    }



    @Override
    public String toString() {
        if (head == null) {
            return "[]";
        }
        {
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            Node<T> current = head;
            while (current != null) {
                sb.append(current.data);
                if (current.next != null) {
                    sb.append(",");
                }
                current = current.next;
            }
            sb.append("]");
            return sb.toString();

        }
    }
}
