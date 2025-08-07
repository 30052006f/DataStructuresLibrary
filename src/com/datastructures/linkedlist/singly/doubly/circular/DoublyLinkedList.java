package com.datastructures.linkedlist.singly.doubly.circular;

public class DoublyLinkedList<T>  {
    private DoublyNode<T> head;
    public DoublyLinkedList (){
        this.head=null;
    }
    public void add (T data)
    {
        DoublyNode <T> newNode = new DoublyNode<>(data);
        if(head==null)
        {
            head= newNode;
        }else{
            DoublyNode<T> current = head;
            while(current.next != null)
            {
                current= current.next;
            }
            current.next= newNode;
            newNode.prev=current;
        }
    }
    public void addFirst(T data)
    {
        DoublyNode<T> newNode = new DoublyNode<>(data);
        if(head== null)
        {
            head=newNode;
        }else{
            newNode.next= head;
            head.prev= newNode;
            head=newNode;
        }
    }
    public T get (int index)
    {
        if(head==null || index <0)
        {
            return null;
        }
        DoublyNode<T> current = head;
        int count =0;
        while (current!= null)
        {
            if(count == index)
            {
                return current.data;
            }
            current = current.next;
            count++;
        }
        return null;
    }
    public int size ()
    {
        int count =0;
        DoublyNode<T> current = head;
        while (current!=null)
        {
            count++;
            current = current.next;
        }
        return count;
    }
    public boolean contains(T data) {
        DoublyNode<T> current = head;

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
            if (head != null) head.prev = null;
            return true;
        }

        DoublyNode<T> current = head;
        while (current != null) {
            if (current.data.equals(data)) {
                if (current.prev != null) current.prev.next = current.next;
                if (current.next != null) current.next.prev = current.prev;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    @Override

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        DoublyNode<T> current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }

}
