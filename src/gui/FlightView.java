package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Panel;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.AbstractTableModel;

import airport.DataChangeListener;
import airport.Flight;
import airport.Simulation;

public class FlightView extends Panel implements DataChangeListener {
    private JTable table;
    private FlightTableModel tableModel;

    public FlightView() {
        setLayout(new BorderLayout());

        tableModel = new FlightTableModel();
        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        setPreferredSize(new Dimension(300, 400));

        Simulation.getInstance().addListener(this);
    }

    @Override
    public void onDataChanged() {
        tableModel.fireTableDataChanged();
    }

    private class FlightTableModel extends AbstractTableModel {
        private final String[] columns = {"Od", "Do", "Polazak", "Trajanje"};

        @Override
        public int getRowCount() {
            return Simulation.getInstance().getFlights().size();
        }

        @Override
        public int getColumnCount() {
            return columns.length;
        }

        @Override
        public String getColumnName(int col) {
            return columns[col];
        }

        @Override
        public Object getValueAt(int row, int col) {
            Flight f = Simulation.getInstance().getFlights().get(row);
            switch (col) {
                case 0: return f.getFrom();
                case 1: return f.getTo();
                case 2: return String.format("%02d:%02d", f.getDepartureHours(), f.getDepartureMinutes());
                case 3: return f.getDuration() + " min";
                default: return "";
            }
        }
    }
}