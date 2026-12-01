package Main;

import Telas.TelaLogin;
import com.formdev.flatlaf.FlatDarkLaf;

public class AcademiaSistema {

    public static void main(String[] args) {

        FlatDarkLaf.setup();

        java.awt.EventQueue.invokeLater(() -> {
            TelaLogin telaLogin = new TelaLogin();
            telaLogin.setVisible(true);
        });
    }
}
