package main;

import service.AuthService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        AuthService authService = new AuthService();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== LOGIN ===");

        System.out.print("Usuario: ");
        String username = scanner.nextLine();

        System.out.print("Contraseña: ");
        String password = scanner.nextLine();

        if (authService.login(username, password)) {
            System.out.println("Login correcto");
        } else {
            System.out.println("Login incorrecto");
        }

        scanner.close();
    }
}