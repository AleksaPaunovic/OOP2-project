package gui;

import java.awt.BorderLayout;
import java.awt.Checkbox;
import java.awt.Dimension;
import java.awt.Panel;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.AbstractTableModel;

import airport.Airport;
import airport.DataChangeListener;
import airport.Simulation;

import java.util.List;

public class AirportView extends Panel implements DataChangeListener {
    private JTable table;
    private AirportTableModel tableModel;
    private AirportMap airportMap;

    public AirportView(AirportMap airportMap) {
        this.airportMap = airportMap;
        setLayout(new BorderLayout());

        tableModel = new AirportTableModel();
        table = new JTable(tableModel);

        table.getColumnModel().getColumn(0).setMaxWidth(50);
        table.getColumnModel().getColumn(0).setMinWidth(50);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        setPreferredSize(new Dimension(400, 400));

        Simulation.getInstance().addListener(this);
    }

    @Override
    public void onDataChanged() {
        tableModel.fireTableDataChanged();
    }

    private class AirportTableModel extends AbstractTableModel {
        private final String[] columns = {"Vidljiv", "Kod", "Naziv", "X", "Y"};

        @Override
        public int getRowCount() {
            return Simulation.getInstance().getAirports().size();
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
        public Class<?> getColumnClass(int col) {
            if (col == 0) return Boolean.class;
            return String.class;
        }

        @Override
        public boolean isCellEditable(int row, int col) {
            return col == 0;
        }
        
        @Override
        public Object getValueAt(int row, int col) {
            Airport a = Simulation.getInstance().getAirports().get(row);
            switch (col) {
                case 0: return a.isVisible();
                case 1: return a.getCode();
                case 2: return a.getName();
                case 3: return String.valueOf(a.getX());
                case 4: return String.valueOf(a.getY());
                default: return "";
            }
        }

        @Override
        public void setValueAt(Object value, int row, int col) {
            if (col == 0) {
                Airport a = Simulation.getInstance().getAirports().get(row);
                a.setVisible((Boolean) value);
                fireTableCellUpdated(row, col);
                if (airportMap != null) airportMap.repaint();
            }
        }
    }
}