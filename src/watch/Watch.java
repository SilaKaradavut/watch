package watch;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Watch extends JFrame {
    private JLabel timeLabel;
    private JTextArea recordedArea;
    private JButton startButton;
    private JButton stopButton;
    private JButton recordButton;
    private JButton restartButton;
    private Timer timer;
    private int elapsedSeconds = 0;
    private int recordCount = 0;

    public Watch() {
        setTitle("Stopwatch");
        setSize(650, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 3, 15, 10));

        JPanel leftPanel = new JPanel(new BorderLayout(5, 10));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 5));
        JLabel elapsedTitle = new JLabel("Elapsed time");
        elapsedTitle.setFont(new Font("SansSerif", Font.PLAIN, 16));
        timeLabel = new JLabel("00:00");
        timeLabel.setFont(new Font("SansSerif", Font.BOLD, 42));
        leftPanel.add(elapsedTitle, BorderLayout.NORTH);
        leftPanel.add(timeLabel, BorderLayout.CENTER);

        JPanel centerPanel = new JPanel(new BorderLayout(5, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(15, 5, 15, 5));
        JLabel controlsTitle = new JLabel("Controls");
        controlsTitle.setFont(new Font("SansSerif", Font.PLAIN, 16));
        JPanel buttonGrid = new JPanel(new GridLayout(2, 2, 10, 10));
        startButton = new JButton("Start");
        stopButton = new JButton("Stop");
        recordButton = new JButton("Record");
        restartButton = new JButton("Restart");
        buttonGrid.add(startButton);
        buttonGrid.add(stopButton);
        buttonGrid.add(recordButton);
        buttonGrid.add(restartButton);
        centerPanel.add(controlsTitle, BorderLayout.NORTH);
        centerPanel.add(buttonGrid, BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new BorderLayout(5, 10));
        rightPanel.setBorder(BorderFactory.createEmptyBorder(15, 5, 15, 15));
        JLabel recordedTitle = new JLabel("Recorded times");
        recordedTitle.setFont(new Font("SansSerif", Font.PLAIN, 16));
        recordedArea = new JTextArea();
        recordedArea.setEditable(false);
        recordedArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(recordedArea);
        rightPanel.add(recordedTitle, BorderLayout.NORTH);
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        add(leftPanel);
        add(centerPanel);
        add(rightPanel);

        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                elapsedSeconds++;
                updateTimeDisplay();
            }
        });

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!timer.isRunning()) {
                    timer.start();
                }
            }
        });

        stopButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (timer.isRunning()) {
                    timer.stop();
                }
            }
        });

        recordButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                recordCount++;
                recordedArea.append(recordCount + " " + formatTime(elapsedSeconds) + "\n");
            }
        });

        restartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                elapsedSeconds = 0;
                recordCount = 0;
                updateTimeDisplay();
                recordedArea.setText("");
                timer.restart();
            }
        });
    }

    private void updateTimeDisplay() {
        timeLabel.setText(formatTime(elapsedSeconds));
    }

    private String formatTime(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Watch().setVisible(true);
            }
        });
    }
}
