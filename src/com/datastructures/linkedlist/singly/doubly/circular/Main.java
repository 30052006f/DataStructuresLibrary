package com.datastructures.linkedlist.singly.doubly.circular;

public class Main {
    public static void main(String[] args) {
        // Lista Simple
        SinglyLinkedList<Integer> simpleList = new SinglyLinkedList<>();
        simpleList.add(10);
        simpleList.addFirst(5);
        simpleList.add(15);
        System.out.println("Simple: " + simpleList);
        System.out.println("Get index 1: " + simpleList.get(1));
        simpleList.remove(10);
        System.out.println("After remove 10: " + simpleList);
        System.out.println("Contains 15: " + simpleList.contains(15));
        System.out.println("Size: " + simpleList.size());

        System.out.println("---------------");

        // Lista Doble
        DoublyLinkedList<Integer> doublyList = new DoublyLinkedList<>();
        doublyList.add(20);
        doublyList.addFirst(15);
        doublyList.add(25);
        System.out.println("Doble: " + doublyList);
        System.out.println("Get index 1: " + doublyList.get(1));
        doublyList.remove(20);
        System.out.println("After remove 20: " + doublyList);
        System.out.println("Contains 25: " + doublyList.contains(25));
        System.out.println("Size: " + doublyList.size());

        System.out.println("---------------");

        // Lista Circular
        CircularLinkedList<Integer> circularList = new CircularLinkedList<>();
        circularList.add(30);
        circularList.addFirst(28);
        circularList.add(32);
        System.out.println("Circular: " + circularList);
        System.out.println("Get index 2: " + circularList.get(2));
        circularList.remove(30);
        System.out.println("After remove 30: " + circularList);
        System.out.println("Contains 28: " + circularList.contains(28));
        System.out.println("Size: " + circularList.size());
    }
}
