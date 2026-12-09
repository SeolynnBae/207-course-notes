package gui;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Component;
import java.awt.Container;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import org.junit.jupiter.api.Test;

/** Checks the user-visible Cancel behavior without opening a window. */
class ButtonClickExampleTest {
  @Test
  void cancelClearsBothFieldsAndCanBeRepeated() throws Exception {
    SwingUtilities.invokeAndWait(() -> {
      JPanel panel = ButtonClickExample.buildPanel();
      List<JTextField> fields = new ArrayList<>();
      List<JButton> buttons = new ArrayList<>();
      collect(panel, fields, buttons);
      assertEquals(2, fields.size());
      JButton cancel = buttons.stream()
          .filter(button -> button.getText().equals("Cancel"))
          .findFirst().orElseThrow();
      fields.get(0).setText("Ada");
      fields.get(1).setText("Lovelace");
      cancel.doClick();
      assertEquals("", fields.get(0).getText());
      assertEquals("", fields.get(1).getText());
      cancel.doClick();
      assertEquals("", fields.get(0).getText());
      assertEquals("", fields.get(1).getText());
      fields.get(0).setText("Grace");
      cancel.doClick();
      assertEquals("", fields.get(0).getText());
      assertEquals("", fields.get(1).getText());
    });
  }

  private static void collect(Container container, List<JTextField> fields,
      List<JButton> buttons) {
    for (Component component : container.getComponents()) {
      if (component instanceof JTextField) {
        fields.add((JTextField) component);
      } else if (component instanceof JButton) {
        buttons.add((JButton) component);
      } else if (component instanceof Container) {
        collect((Container) component, fields, buttons);
      }
    }
  }
}
