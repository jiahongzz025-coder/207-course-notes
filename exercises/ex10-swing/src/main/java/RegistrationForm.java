import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/** Displays the registration form from Chapter 4.4. */
public class RegistrationForm {

  /**
   * Builds the registration form.
   *
   * @return the form's root panel
   */
  public static JPanel buildForm() {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));

    for (String label : new String[] {"First name:", "Last name:"}) {
      JPanel row = new JPanel();
      row.add(new JLabel(label));
      row.add(new JTextField(12));
      panel.add(row);
    }

    JPanel buttons = new JPanel();
    buttons.add(new JButton("Submit"));
    buttons.add(new JButton("Cancel"));
    panel.add(buttons);
    return panel;
  }

  /** Shows the form in a window so you can compare it with the target picture. */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          JFrame frame = new JFrame("Registration");
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setContentPane(buildForm());
          frame.pack();
          frame.setVisible(true);
        });
  }
}
