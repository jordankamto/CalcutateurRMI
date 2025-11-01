/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import interfaces.CalculatorInterface;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author steve
 */
public class CalculatorImpl extends UnicastRemoteObject implements CalculatorInterface {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public CalculatorImpl() throws RemoteException {
        super();
    }

    private void log(String message) {
        System.out.println("[" + LocalDateTime.now().format(formatter) + "] " + message);
    }

    @Override
    public double add(double a, double b) throws RemoteException {
        log("🧮Addition demandée : " + a + " + " + b);
        double result = a + b;
        log("Résultat : " + result);
        return result;
    }

    @Override
    public double subtract(double a, double b) throws RemoteException {
        log("Soustraction demandée : " + a + " - " + b);
        double result = a - b;
        log("Résultat : " + result);
        return result;
    }

    @Override
    public double multiply(double a, double b) throws RemoteException {
        log("Multiplication demandée : " + a + " * " + b);
        double result = a * b;
        log("Résultat : " + result);
        return result;
    }

    @Override
    public double divide(double a, double b) throws RemoteException {
        log("Division demandée : " + a + " / " + b);
        if (b == 0) {
            log("Erreur : division par zéro !");
            throw new RemoteException("Division par zéro interdite !");
        }
        double result = a / b;
        log("Résultat : " + result);
        return result;
    }

}
