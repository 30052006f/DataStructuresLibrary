package com.datastructures.linkedlist.singly.doubly.circular;

public class CircularLinkedList<T>{
    private CircularNode<T> head;
    public CircularLinkedList()
    {
        this.head=null;
    }
    public void  add(T data)
    {
        CircularNode<T> newNode= new CircularNode<>(data);
        if(head==null)
        {
            head= newNode;
            head.next=head;
        }else{
            CircularNode<T> current = head;
            while(current.next !=head)
            {
                current= current.next;
            }
            current.next= newNode;
            newNode.next=head;

        }

    }
    public T get (int index)
    {
        if(head==null || index< 0)
        {
            return null;
        }
        CircularNode<T> current = head;
        int count =0;
        do{
            if(count==index)
            {
                return current.data;
            }
            current= current.next;
            count++;
        }while (current != head);
        return null;

    }
    public void addFirst(T data)
    {
        CircularNode<T> newNode = new CircularNode<>(data);
        if(head== null)
        {
            head= newNode;
            newNode.next= head;

        }else{
            CircularNode<T> tail = head;
            while(tail.next != head)
            {
                tail=tail.next;
            }
            newNode.next= head;
            tail.next= newNode;
            head= newNode;
        }
    }
    public int size ()
    {
        if(head== null)
        {
            return 0;
        }
        int count =1;
        CircularNode <T>  current = head.next;
        while(current != head)
        {
            count ++;
            current= current.next;
        }
        return count;
    }
    public boolean contains(T data) {
        if (head == null) return false;

        CircularNode<T> current = head;

        do {
            if (current.data.equals(data)) {
                return true;
            }
            current = current.next;
        } while (current != head);

        return false;
    }
    public boolean remove(T data) {
        if (head == null) return false;

        CircularNode<T> current = head;
        CircularNode<T> prev = null;

        do {
            if (current.data.equals(data)) {
                if (current == head) {
                    if (head.next == head) {
                        head = null;
                    } else {
                        CircularNode<T> tail = head;
                        while (tail.next != head) {
                            tail = tail.next;
                        }
                        head = head.next;
                        tail.next = head;
                    }
                } else {
                    prev.next = current.next;
                }
                return true;
            }
            prev = current;
            current = current.next;
        } while (current != head);

        return false;
    }



    @Override
    public String toString()
    {
        if(head==null)
        {
            return "[";
        }
        StringBuilder sb= new StringBuilder();
        sb.append("[");
        CircularNode<T> current = head;
        do{
            sb.append(current.data);
            current = current.next;
            if(current != head)
            {
                sb.append(",");
            }
    }while(current!= head);
        sb.append("]");
        return sb.toString();
    }

}
