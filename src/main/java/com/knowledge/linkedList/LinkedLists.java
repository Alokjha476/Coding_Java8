package com.knowledge.linkedList;

public class LinkedLists {
    Node head;
    private int size;

     LinkedLists() {
        this.size = 0;
    }

    static class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
        }
    }
    // insertion operation
    // add first and add last

    public void addFirst(String data) {
        Node newNode = new Node(data);
        // Linked list is empty and no node present
        size++;
        if (head == null) {
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;

    }

    public void addLast(String data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = newNode;
            return;
        }
        Node currentNode = head;
        while (currentNode.next != null) {
            currentNode = currentNode.next;
        }
        currentNode.next = newNode;
    }

    // delete node first and last

    public void deleteFirst() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        size--;
        head = head.next;
    }

    public void deleteLast() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        size--;
        if (head.next == null) {
            head = null;
            return;
        }
        Node currentNode = head;
        while (currentNode.next.next != null) {
            currentNode = currentNode.next;
        }
        currentNode.next = null;
    }

    public void printList() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node currentNode = head;
        while (currentNode != null) {
            System.out.print(currentNode.data + "->");
            currentNode = currentNode.next;
        }
        System.out.println("null");
    }

    public void getSize() {
        System.out.println("Size of the linked list is: " + size);
    }
    public static void main(String[] args) {
        LinkedLists linkedLists = new LinkedLists();
        linkedLists.addFirst("a");
        linkedLists.addFirst("is");

        linkedLists.addLast("list");

        linkedLists.addFirst("this");
        linkedLists.printList();
        linkedLists.deleteFirst();
        linkedLists.printList();
        linkedLists.deleteLast();
        linkedLists.printList();

        linkedLists.getSize();


    }

}
