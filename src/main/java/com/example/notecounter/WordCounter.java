package com.example.notecounter;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/** Counts the words in a list of notes. */
public class WordCounter {
    private static final Logger LOG = Logger.getLogger(WordCounter.class.getName());

    /** Told how a count ended. */
    public interface Listener {
        /** The count finished. */
        void onDone(int words);

        /** The count did not finish. */
        void onCancelled();
    }

    /** Counts the words and reports the result to the listener. */
    public void countAll(List<String> notes, Listener listener) {
        int words = 0;
        try {
            for (String note : notes) {
                String trimmed = note.trim();
                if (!trimmed.isEmpty()) {
                    words += trimmed.split("\\s+").length;
                }
            }
        } catch (RuntimeException e) {
            LOG.log(Level.SEVERE, "Word count failed", e);
            listener.onCancelled();
            return;
        }
        listener.onDone(words);
    }
}
