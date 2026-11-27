package gui;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Dialog;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Panel;

public class ErrorDialog extends Dialog {
    public ErrorDialog(Frame parent, String message) {
        super(parent, "Greška", true);
        setLayout(new BorderLayout(10, 10));
        add(new Label(message), BorderLayout.CENTER);

        Button ok = new Button("U redu");
        ok.addActionListener(e -> dispose());
        Panel p = new Panel();
        p.add(ok);
        add(p, BorderLayout.SOUTH);

        setSize(450, 130);
        setLocationRelativeTo(parent);
    }
}