package com.recmode.controllers;

import java.util.Scanner;
import com.recmode.services.CliService;


public class CliController {
    private final Scanner scanner;
    private final CliService cliService;

    public CliController(Scanner s, CliService cS) {
        scanner=s;
        cliService=cS;
    }

    public void start() {
        while (true) {
            System.out.print("> ");
            
            String input = scanner.nextLine();
            
            cliService.handleInput(input);
            
            try {
                while (System.in.available() > 0) {
                    System.in.read();
                }
            } catch (Exception e) {
                
            }
        }
    }
}