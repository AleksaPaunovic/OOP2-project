package gui;

import java.awt.Button;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;

public abstract class AddForm extends Panel {
    protected Button submit;
    protected Label error;

    protected abstract void onSubmit() throws Exception;
    protected abstract void clearFields();
    
    public AddForm(String title) {
    	setLayout(new GridLayout(3, 1));
    	
    	Panel titlePanel = new Panel();
    	Label titleLabel = new Label(title);
    	titlePanel.add(titleLabel);
    	add(titlePanel);
    	
        submit = new Button("Dodaj");
        error = new Label("");  
        error.setForeground(Color.RED);
        submit.addActionListener(e -> handleSubmit());  
    }

    protected void addSubmitPanel() {
    	Panel submitPanel = new Panel();
        submitPanel.add(submit);
        submitPanel.add(error);  
    	add(submitPanel);
    }
    
    private void handleSubmit() {
        try {
            error.setText("");
            onSubmit();
            clearFields();
        } catch (Exception ex) {
            error.setText(ex.getMessage());
            revalidate();
        }
    }
}