import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class KonwersjaTemperatury {
    public static void main(String[] args) {
        JFrame ramka = new JFrame("Konwersja temperatury - wyjątki");
        ramka.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        JLabel opis = new JLabel("Temperatura w stopniach C");
        JTextField celsjusz = new JTextField(3);
        JButton konwertuj = new JButton("Zamień na stopnie K");
        JLabel kelvin = new JLabel("Temperatura w stopniach K");
        panel.add(opis);
        panel.add(celsjusz);
        panel.add(konwertuj);
        panel.add(kelvin);
        ramka.add(panel);
        ramka.pack();
        ramka.setLocationRelativeTo(null);
        ramka.setVisible(true);

        konwertuj.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                try{
                String celsjuszStr = celsjusz.getText();
                double celsjuszDbl = Double.parseDouble(celsjuszStr);
                double kelvinDbl = celsjuszDbl + 273.15;
                //kelvin.setText("Temperatura: " + kelvinDbl + "K");
                kelvin.setText(String.format("Temperatura: %.2f K", kelvinDbl));
//                }catch (NumberFormatException ex){
//                    kelvin.setText("Temperatura to liczba rzeczywista");
//                    celsjusz.setText("");
//                    celsjusz.requestFocus();
//                }
            }
        });
    }
}