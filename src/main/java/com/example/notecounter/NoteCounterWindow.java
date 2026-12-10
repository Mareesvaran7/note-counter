package com.example.notecounter;

import com.example.notestore.NoteStore;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/** The main window: one button that counts the words in the notes. */
public class NoteCounterWindow extends JFrame {
    private final NoteStore store;
    private final WordCounter counter = new WordCounter();
    private final JLabel result = new JLabel("Press Count words");

    /** Builds the window for the given notes. */
    public NoteCounterWindow(NoteStore store) {
        super("Note Counter");
        this.store = store;
        setTitle("Note Counter (" + store.getNotes().size() + " notes)");
        JButton countButton = new JButton("Count words");
        countButton.addActionListener(e -> countWords());
        JPanel panel = new JPanel();
        panel.add(countButton);
        panel.add(result);
        add(panel);
        pack();
    }

    void countWords() {
        counter.count(store.getNotes(), new WordCounter.Listener() {
            @Override
            public void onDone(int words) {
                result.setText("Words: " + words);
            }

            @Override
            public void onCancelled() {
                // Nothing to show.
            }
        });
    }
}
