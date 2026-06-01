import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LoginSystem loginSystem = LoginSystem.getInstance();

        System.out.println("--- Tela de Login ---");
        
        System.out.print("Login: ");
        String user = scanner.nextLine();
        
        System.out.print("Senha: ");
        String pass = scanner.nextLine();

        String captcha = loginSystem.gerarCaptcha();
        System.out.println("Copia isso: " + captcha);
        System.out.print("> ");
        String captchaInput = scanner.nextLine();

        if (loginSystem.fazerLogin(user, pass, captchaInput)) {
            System.out.println("Deu certo! logado como " + user);
        } else {
            System.out.println("Falhou. senha ou captcha errado.");
        }

        scanner.close();
    }
}
