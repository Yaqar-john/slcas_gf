package controller;

import model.LibraryItem;
import model.UserAccount;
import util.FileHandler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class LibraryDatabase {

    private ArrayList<LibraryItem> items;
    private ArrayList<UserAccount> users;

    private HashMap<String, LibraryItem> itemCache;

    private Queue<String> reservationQueue;

    public LibraryDatabase() {

        items = FileHandler.loadItems();
        users = FileHandler.loadUsers();

        itemCache = new HashMap<>();
        reservationQueue = new LinkedList<>();
    }


    public void addItem(LibraryItem item) {
        items.add(item);
        FileHandler.saveItem(item);

        itemCache.put(item.getItemId(), item);
    }

    public void addUser(UserAccount user) {
        users.add(user);
        FileHandler.saveUser(user);
    }

    public ArrayList<LibraryItem> getAllItems() {
        return items;
    }

    public ArrayList<UserAccount> getAllUsers() {
        return users;
    }

    public int getTotalItems() {
        return items.size();
    }

    public int getTotalUsers() {
        return users.size();
    }

    public Queue<String> getReservationQueue() {
        return reservationQueue;
    }

    public HashMap<String, LibraryItem> getItemCache() {
        return itemCache;
    }

    public LibraryItem searchItemById(String itemId) {

        if (itemCache.containsKey(itemId)) {
            return itemCache.get(itemId);
        }

        for (LibraryItem item : items) {
            if (item.getItemId().equals(itemId)) {
                itemCache.put(itemId, item);

                return item;
            }
        }

        return null;
    }

    public UserAccount searchUserById(String userId) {
        for (UserAccount user : users) {
            if (user.getUserId().equals(userId)) {
                return user;
            }
        }
        return null;
    }


    public boolean removeItem(String itemId) {

        LibraryItem item = searchItemById(itemId);

        if (item != null) {
            items.remove(item);
            itemCache.remove(itemId);
            return true;
        }

        return false;
    }

    public boolean removeUser(String userId) {

        UserAccount user = searchUserById(userId);

        if (user != null) {
            users.remove(user);
            return true;
        }

        return false;
    }


    public void reserveItem(String userId) {
        reservationQueue.add(userId);
    }

    public String nextReservation() {
        return reservationQueue.poll();
    }

    public boolean hasReservations() {
        return !reservationQueue.isEmpty();
    }
}