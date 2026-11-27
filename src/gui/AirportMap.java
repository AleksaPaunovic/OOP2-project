package gui;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import airport.Airport;
import airport.DataChangeListener;
import airport.Simulation;
import timer.InactivityTimer;

public class AirportMap extends Canvas implements Runnable, DataChangeListener {
    
    private Airport selectedAirport = null;
    private Thread blinkThread;
    private boolean running = true;

    public AirportMap() {
    	Simulation.getInstance().addListener(this);
        setBackground(Color.WHITE);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                //mainFrame.getInactivityTimer().resetTimer(); 
                InactivityTimer.getInstance().resetTimer();
            	
                handleMapClick(e.getX(), e.getY());
            }
        });

        blinkThread = new Thread(this);
        blinkThread.start();
    }

    private void handleMapClick(int mouseX, int mouseY) {
        synchronized (Simulation.getInstance()) {
            Airport clicked = null;
            
            for (Airport a : Simulation.getInstance().getAirports()) {
                if (!a.isVisible()) continue;
                
                int pixelX = convertXToPixel(a.getX());
                int pixelY = convertYToPixel(a.getY());

                if (mouseX >= pixelX - 8 && mouseX <= pixelX + 8 && 
                    mouseY >= pixelY - 8 && mouseY <= pixelY + 8) {
                    clicked = a;
                    break;
                }
            }

            if (clicked != null) {
                if (selectedAirport == clicked) {
                    selectedAirport = null;
                    InactivityTimer.getInstance().setPaused(false);
                } else {
                    selectedAirport = clicked;
                    InactivityTimer.getInstance().setPaused(true);
                }
            } else {
                if (selectedAirport != null) {
                    selectedAirport = null;
                    InactivityTimer.getInstance().setPaused(false); 
                }
            }
        }
        repaint();
    }

    private int convertXToPixel(int x) {
        return (int) (((x + 180) / 360.0) * getWidth());
    }

    private int convertYToPixel(int y) {
        return (int) (((90 - y) / 180.0) * getHeight());
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.LIGHT_GRAY);
        g.drawLine(0, getHeight() / 2, getWidth(), getHeight() / 2);
        g.drawLine(getWidth() / 2, 0, getWidth() / 2, getHeight());

        synchronized (Simulation.getInstance()) {
            for (Airport a : Simulation.getInstance().getAirports()) {
                if (!a.isVisible()) continue; 

                int px = convertXToPixel(a.getX());
                int py = convertYToPixel(a.getY());

                if (a == selectedAirport && a.getBlinkState()) {
                    g.setColor(Color.RED);
                } else {
                    g.setColor(Color.GRAY);
                }

                g.fillRect(px - 6, py - 6, 12, 12);
                
                g.setColor(Color.BLACK);
                g.drawRect(px - 6, py - 6, 12, 12);

                g.setFont(new Font("Arial", Font.BOLD, 11));
                g.drawString(a.getCode(), px + 8, py + 4);
            }
        }
    }
    
    @Override
    public void onDataChanged() {
	    repaint();
    }

    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(500);
                synchronized (Simulation.getInstance()) {
                    if (selectedAirport != null) {
                        selectedAirport.setBlinkState(!selectedAirport.getBlinkState());
                        repaint();
                    }
                }
            } catch (InterruptedException e) {
                break;
            }
        }
    }

    public void stopDrawing() throws InterruptedException {
        this.running = false;
        if (blinkThread != null) {
        	blinkThread.interrupt();
        	blinkThread.join();
        }
    }
}