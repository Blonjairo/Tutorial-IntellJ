import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MiVentana extends JFrame {
    private JPanel panel1; // El panel principal que se creó en el .form
    private JTextField txtNombre;
    private JButton btnSaludar;

    public MiVentana() {
        // Asignamos el panel diseñado en el .form como el contenido de esta ventana
        setContentPane(panel1);
        setTitle("Mi Primer GUI en IntelliJ");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centra la ventana en la pantalla

        // Agregamos la acción al hacer clic en el botón
        btnSaludar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Capturamos lo que el usuario escribió en el cuadro de texto
                String nombreUsuario = txtNombre.getText();

                // Lanzamos una pequeña ventana flotante saludando
                JOptionPane.showMessageDialog(null, "¡Hola, " + nombreUsuario + "! Mucho gusto.");
            }
        });
    }

    // El método Main para que el proyecto pueda arrancar desde aquí
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MiVentana().setVisible(true);
            }
        });
    }
}