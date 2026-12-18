/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bankingsystem;

/**
 *
 * @author amosa
 */


import java.util.ArrayList;

public class ActivityHistory {

    // Node class for the linked list
    private class Node {

        Activity activity;
        Node next;

        public Node(Activity activity) {
            this.activity = activity;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public ActivityHistory() {

        head = null;
        tail = null;
        size = 0;
    }

    // Add a new activity
    public void addActivity(Activity activity) {

        if (activity == null) {
            throw new IllegalArgumentException("Activity cannot be empty.");
        }

        Node newNode = new Node(activity);

        if (head == null) {

            head = newNode;
            tail = newNode;

        } else {

            tail.next = newNode;
            tail = newNode;
        }

        size++;

        // Keep only the last four activities
        if (size > 4) {

            head = head.next;
            size--;
        }
    }

    // Get all activities from the linked list
    public ArrayList<Activity> getActivities() {

        ArrayList<Activity> activities = new ArrayList<>();

        Node current = head;

        while (current != null) {

            activities.add(current.activity);

            current = current.next;
        }

        return activities;
    }
}
