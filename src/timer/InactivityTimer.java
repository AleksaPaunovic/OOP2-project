package timer;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Dialog;
import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Panel;

import gui.MainFrame;

public class InactivityTimer extends Thread {
    private MainFrame mainFrame;
    private static final long TIMEOUT_MS = 60000;
    private static final long WARNING_MS = 5000;

    private volatile long lastActivityTime;
    private volatile boolean running = true;
    private volatile boolean paused = false;
    private Dialog warningDialog;
    private Label countdownLabel;
    private static InactivityTimer instance;

    public static InactivityTimer getInstance() {
        if (instance == null) {
            instance = new InactivityTimer();
        }
        return instance;
    }

    private InactivityTimer() {
        setDaemon(true);
        resetTimer();
    }

    public void initialize(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        this.start();
    }

    public void resetTimer() {
        this.lastActivityTime = System.currentTimeMillis();
        EventQueue.invokeLater(() -> {
            if (warningDialog != null) {
                warningDialog.dispose();
                warningDialog = null;
            }
        });
    }

    public void setPaused(boolean paused) {
        this.paused = paused;
        if (!paused) resetTimer();
    }

    public void stopTimer() {
        this.running = false;
        this.interrupt();
    }

    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(1000);

                if (paused) continue;

                long elapsed = System.currentTimeMillis() - lastActivityTime;
                long remaining = (TIMEOUT_MS - elapsed) / 1000;

                if (remaining <= 0) {
                    EventQueue.invokeLater(() -> {
                        if (warningDialog != null) warningDialog.dispose();
                        mainFrame.quit();
                    });
                    break;
                } else if (remaining <= (WARNING_MS / 1000)) {
                    EventQueue.invokeLater(() -> {
                        long rem = (TIMEOUT_MS - (System.currentTimeMillis() - lastActivityTime)) / 1000;
                        if (rem <= 0) return;

                        if (warningDialog == null) {
                            warningDialog = new Dialog(mainFrame, "Upozorenje", false);
                            warningDialog.setLayout(new BorderLayout(10, 10));
                            countdownLabel = new Label("", Label.CENTER);
                            warningDialog.add(countdownLabel, BorderLayout.CENTER);

                            Button continueBtn = new Button("Nastavi rad");
                            continueBtn.addActionListener(e -> resetTimer());
                            Panel p = new Panel();
                            p.add(continueBtn);
                            warningDialog.add(p, BorderLayout.SOUTH);

                            warningDialog.setSize(380, 120);
                            warningDialog.setLocationRelativeTo(mainFrame);
                            warningDialog.setVisible(true);
                        }
                        countdownLabel.setText("Program se zatvara za " + rem + " sek. Želite li da nastavite rad?");
                    });
                }
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}