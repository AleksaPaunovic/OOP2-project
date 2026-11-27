package gui;

import java.awt.BorderLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.MenuBar;
import java.awt.Panel;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import timer.InactivityTimer;


public class MainFrame extends Frame {
	private MenuBar mainMenu;
	private AirportForm airportForm;
	private FlightForm flightForm;
	private FlightView flightView;
	private AirportView airportView;
	private AirportMap airportMap;
	
	private void populateWindow() {
		mainMenu = new MainMenu(this);
		setMenuBar(mainMenu);
		
		Panel northPanel = new Panel();
		northPanel.setLayout(new GridLayout(2, 1));
		
		airportForm = new AirportForm();
		northPanel.add(airportForm);
		flightForm = new FlightForm();
		northPanel.add(flightForm);
		
		add(northPanel, BorderLayout.NORTH);
		
		flightView = new FlightView();
		add(flightView, BorderLayout.EAST);
		
		airportMap = new AirportMap();
		add(airportMap, BorderLayout.CENTER);
		
		airportView = new AirportView(airportMap);
		add(airportView, BorderLayout.WEST);
	
	}
		
	public MainFrame() {
		
		addWindowListener(new WindowAdapter() {
		
		@Override
		public void windowClosing(WindowEvent e) {
			
		quit();
		}	
		});
		
		populateWindow();
		
		InactivityTimer.getInstance().initialize(this);
		
		java.awt.Toolkit.getDefaultToolkit().addAWTEventListener(
		        event -> InactivityTimer.getInstance().resetTimer(),
		        java.awt.AWTEvent.MOUSE_EVENT_MASK | java.awt.AWTEvent.KEY_EVENT_MASK
		);
		
		
		pack();
		setVisible(true);
	}
	
	public void quit() {
		InactivityTimer.getInstance().stopTimer();
		try {
			airportMap.stopDrawing();
			InactivityTimer.getInstance().join();
			
		} catch (InterruptedException e1) {
			e1.printStackTrace();
		}
		dispose();
	}
	
	public static void main(String[] args) {
		new MainFrame();
	}
	
	
}
