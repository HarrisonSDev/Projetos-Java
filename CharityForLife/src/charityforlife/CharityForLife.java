package charityforlife;

import javax.swing.UIManager;


public class CharityForLife {

    public static void main(String[] args) {
        try {
            // Define o Look and Feel Nimbus para uma aparência mais moderna
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // Se o Nimbus não estiver disponível, usa o padrão
        }

        // Cria e exibe a tela de login
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GUILogin().setVisible(true);
            }
        });
    }


    public static boolean checkLogin(String usuario, String senha) {
        // Login simples e hardcoded
        return usuario.equals("admin") && senha.equals("123");
    }
}