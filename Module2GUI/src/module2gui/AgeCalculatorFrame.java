package module2gui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.*;
import java.util.Date;

/**
 * A simple Swing GUI that lets a user pick their birth date,
 * then calculates and displays their age when a button is clicked.
 *
 * Uses: JFrame, JPanel, JButton, JLabel, JSpinner, ActionListener.
 */
public class AgeCalculatorFrame extends JFrame {

    private final JSpinner birthDateSpinner;
    private final JLabel resultLabel;

    public AgeCalculatorFrame() {
        super("Age Calculator");

        // --- frame basics (from this week's overview: create a frame, set size/title/close op, visibility) ---
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 220);
        setLocationRelativeTo(null); // center on screen

        // --- main content panel with a layout manager (clean, resizable UI) ---
        JPanel content = new JPanel(new GridBagLayout());
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Label + date spinner (spinner is one of the controls mentioned this week)
        JLabel birthLabel = new JLabel("Birth date (MM/dd/yyyy):");
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        content.add(birthLabel, gbc);

        birthDateSpinner = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor editor = new JSpinner.DateEditor(birthDateSpinner, "MM/dd/yyyy");
        birthDateSpinner.setEditor(editor);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        content.add(birthDateSpinner, gbc);

        // Calculate + Clear buttons (buttons + event handling = core of this module)
        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        JButton calcBtn = new JButton("Calculate Age");
        JButton clearBtn = new JButton("Clear");
        buttonRow.add(calcBtn);
        buttonRow.add(clearBtn);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        content.add(buttonRow, gbc);

        // Result label (output area inside the panel)
        resultLabel = new JLabel(" ");
        resultLabel.setFont(resultLabel.getFont().deriveFont(Font.BOLD, 14f));
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        content.add(resultLabel, gbc);

        setContentPane(content);

        // --- event handlers (ActionListener) ---
        // When the user clicks "Calculate Age", compute and display.
        calcBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateAgeAndShow();
            }
        });

        // Optional: clear state
        clearBtn.addActionListener(e -> {
            birthDateSpinner.setValue(new Date());
            resultLabel.setText(" ");
        });
    }

    private void calculateAgeAndShow() {
        // Grab the Date from the spinner and convert to LocalDate
        Date d = (Date) birthDateSpinner.getValue();
        LocalDate birth = Instant.ofEpochMilli(d.getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate today = LocalDate.now();

        if (birth.isAfter(today)) {
            JOptionPane.showMessageDialog(this,
                    "Birth date cannot be in the future.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        Period p = Period.between(birth, today);
        // You can show just years, but this gives a nice breakdown:
        String msg = String.format("You are %d years, %d months, and %d days old.",
                p.getYears(), p.getMonths(), p.getDays());
        resultLabel.setText(msg);
    }
}
