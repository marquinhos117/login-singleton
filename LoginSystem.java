import java.util.Random;

public class LoginSystem {
    private static LoginSystem instance;
    private String captcha;
    private boolean logado;

    private LoginSystem() {
        this.logado = false;
    }

    public static synchronized LoginSystem getInstance() {
        if (instance == null) {
            instance = new LoginSystem();
        }
        return instance;
    }

    public String gerarCaptcha() {
        String chars = "0123456789!@#$%^&*()";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 6; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        this.captcha = sb.toString();
        return this.captcha;
    }

    public boolean fazerLogin(String usuario, String senha, String captchaDigitado) {
        // mock do banco de dados (todo: implementar db depois)
        if (usuario.equals("admin") && senha.equals("1234") && captchaDigitado.equals(this.captcha)) {
            this.logado = true;
            return true;
        }
        return false;
    }

    public boolean taLogado() {
        return logado;
    }

    public void deslogar() {
        this.logado = false;
    }
}
