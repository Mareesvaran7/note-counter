package com.example.notecounter;

import com.example.notestore.NoteStore;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.util.List;

/** The main window: counts the words in the notes and remembers the last count. */
public class NoteCounterWindow extends JFrame {
    private final NoteStore store;
    private final WordCounter counter = new WordCounter();
    private final JLabel result = new JLabel("Press Count words");
    private List<String> countedNotes;
    private int countedWords;

    /** Builds the window for the given notes. */
    public NoteCounterWindow(NoteStore store) {
        super("Note Counter");
        this.store = store;
        JButton countButton = new JButton("Count words");
        countButton.addActionListener(e -> countWords());
        JButton recountButton = new JButton("\u21bb");
        recountButton.addActionListener(e -> recount());
        JPanel panel = new JPanel();
        panel.add(countButton);
        panel.add(recountButton);
        panel.add(result);
        add(panel);
        pack();
    }

    void countWords() {
        if (countedNotes != null && countedNotes.equals(store.getNotes())) {
            showCount(countedWords);
            return;
        }
        recount();
    }

    private void recount() {
        List<String> notes = store.getNotes();
        counter.count(notes, new WordCounter.Listener() {
            @Override
            public void onDone(int words) {
                countedNotes = notes;
                countedWords = words;
                showCount(words);
            }

            @Override
            public void onCancelled() {
                JOptionPane.showMessageDialog(NoteCounterWindow.this, "Canceled");
            }
        });
    }

    private void showCount(int words) {
        result.setText("Words: " + words);
        JOptionPane.showMessageDialog(this, "Words: " + words);
    }
}
