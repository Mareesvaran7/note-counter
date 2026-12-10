package com.example.notecounter;

import com.example.notestore.NoteStore;

import javax.swing.SwingUtilities;

/** Starts the app. */
public final class Main {
    private Main() {
    }

    /** Opens the window with two sample notes. */
    public static void main(String[] args) {
        NoteStore store = new NoteStore();
        store.add("Buy milk and bread");
        store.add("Call the bank");
        SwingUtilities.invokeLater(() -> new NoteCounterWindow(store).setVisible(true));
    }
}
