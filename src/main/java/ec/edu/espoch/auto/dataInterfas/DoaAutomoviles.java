/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ec.edu.espoch.auto.dataInterfas;

/**
 *
 * @author JHORCY
 */
public interface DoaAutomoviles {
    public void acelerate(float speedIncrease);
    public void decelerate (float speedDecrease);
    public void brake();
    public double calculateArrivalTime(double distance);
    public void print();
}
