package gui;

import java.awt.FileDialog;
import java.awt.Frame;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.MenuItem;
import java.io.File;

import exceptions.FileException;
import io.CSVParser;
import io.JSONParser;
import io.Parser;

public class MainMenu extends MenuBar {
	private Frame parent;
	
    public MainMenu(Frame parent) {
    	this.parent = parent;
    	
        Menu fileMenu = new Menu("Fajl");

        MenuItem saveAsCSV = new MenuItem("Sačuvaj kao CSV...");
        MenuItem saveAsJSON = new MenuItem("Sačuvaj kao JSON...");
        MenuItem loadCSV = new MenuItem("Učitaj CSV...");
        MenuItem loadJSON = new MenuItem("Učitaj JSON...");
        MenuItem exit = new MenuItem("Izlaz");

        saveAsCSV.addActionListener(e -> saveFile(new CSVParser(), ".csv"));
        saveAsJSON.addActionListener(e -> saveFile(new JSONParser(), ".json"));
        loadCSV.addActionListener(e -> loadFile(new CSVParser()));
        loadJSON.addActionListener(e -> loadFile(new JSONParser()));
        exit.addActionListener(e -> parent.dispose());

        fileMenu.add(saveAsCSV);
        fileMenu.add(saveAsJSON);
        fileMenu.add(loadCSV);
        fileMenu.add(loadJSON);
        fileMenu.addSeparator();
        fileMenu.add(exit);

        add(fileMenu);
    }

    private void saveFile(Parser parser, String extension) {
        FileDialog dialog = new FileDialog(parent, "Sačuvaj fajl", FileDialog.SAVE);
        dialog.setVisible(true);
        String filename = dialog.getFile();
        if (filename == null) return;

        if (!filename.toLowerCase().endsWith(extension)) filename += extension;

        try {
            parser.save(new File(dialog.getDirectory(), filename));
        } catch (FileException e) {
            new ErrorDialog(parent, e.getMessage()).setVisible(true);
        }
    }

    private void loadFile(Parser parser) {
        FileDialog dialog = new FileDialog(parent, "Učitaj fajl", FileDialog.LOAD);
        dialog.setVisible(true);
        String filename = dialog.getFile();
        if (filename == null) return;

        try {
            parser.load(new File(dialog.getDirectory(), filename));
        } catch (FileException e) {
        	new ErrorDialog(parent, e.getMessage()).setVisible(true);
        }
    }
}