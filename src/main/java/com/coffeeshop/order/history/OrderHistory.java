package com.coffeeshop.order.history;

import com.coffeeshop.order.Order;

import java.util.ArrayDeque;
import java.util.Deque;

public class OrderHistory {

    private final Order order;

    private final Deque<OrderMemento> undoStack =
            new ArrayDeque<>();

    private final Deque<OrderMemento> redoStack =
            new ArrayDeque<>();

    public OrderHistory(Order order) {
        this.order = order;
    }

    public void save() {
        undoStack.push(order.save());
        redoStack.clear();
    }

    public boolean undo() {

        return undoRedo(undoStack, redoStack);
    }

    public boolean redo() {
        return undoRedo(redoStack, undoStack);
    }

    private boolean undoRedo(Deque<OrderMemento> stackFromWhichToRestore, Deque<OrderMemento> stackFromWhichUndoRestore) {
        if (stackFromWhichToRestore.isEmpty()) {
            return false;
        }

        OrderMemento current = order.save();

        OrderMemento peek = stackFromWhichToRestore.peek();
        assert peek != null;
        order.restore(peek);

        stackFromWhichToRestore.pop();
        stackFromWhichUndoRestore.push(current);

        return true;
    }

//    public boolean canUndo() {
//        return !undoStack.isEmpty();
//    }
//
//    public boolean canRedo() {
//        return !redoStack.isEmpty();
//    }
}