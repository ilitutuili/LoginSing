import java.util.Scanner;
import java.util.Random;

public class Sistema {
    private static Sistema instance;
    private String username = "admin";
    private String password = "123";

    // Construtor privado
    private Sistema() {}

    // Método para obter a única instância
    public static Sistema  getInstance() {
        if (instance == null) {
            instance = new Sistema ();
        }
        return instance;
    }

    public void realizarLogin() {
        try (Scanner sc = new Scanner(System.in)) {
            // Gerador de código anti-bot (Símbolos e Números)
            String captchaGerado = gerarCaptcha(5);
            
            System.out.println("--- Sistema de Login Singleton ---");
            System.out.print("Usuário: ");
            String userEntry = sc.nextLine();
            
            System.out.print("Senha: ");
            String passEntry = sc.nextLine();
            
            System.out.println("Verificação Anti-Bot: " + captchaGerado);
            System.out.print("Digite o código acima: ");
            String captchaEntry = sc.nextLine();

            if (userEntry.equals(username) && passEntry.equals(password) && captchaEntry.equals(captchaGerado)) {
                System.out.println("Acesso Permitido! Bem-vindo.");
            } else {
                System.out.println("Falha no login. Credenciais ou Captcha inválidos.");
            }
        }
    }

    private String gerarCaptcha(int tamanho) {
        String caracteres = "0123456789!@#$%&*";
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tamanho; i++) {
            sb.append(caracteres.charAt(random.nextInt(caracteres.length())));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Sistema  sistema = Sistema.getInstance();
        sistema.realizarLogin();
    }
}