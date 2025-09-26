package org.schildawg.utils;


public class LinkedList {
    public int value;
    private LinkedList next;

    public LinkedList(int value, LinkedList next) {
        this.value = value;
        this.next = next;
    }

    public static LinkedList fromArray(int[] array) {
        var head = new LinkedList(0, null);
        var current = head;

        for (int i : array) {
            current.next = new LinkedList(i, null);
            current = current.next;
        }
        return head.next;
    }


    public String toString() {
        var sb = new StringBuilder("[" + value);

        var current = next;
        while (current != null) {
            sb.append(", ").append(current.value);
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}

