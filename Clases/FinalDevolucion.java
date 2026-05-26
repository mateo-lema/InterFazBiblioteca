/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.interfazbiblioteca.Clases;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Panel;

public class FinalDevolucion extends Frame {

    private Button volver;

    public FinalDevolucion() {

        setTitle("Página Final");
        setSize(500, 200);
        setLayout(new BorderLayout());

        Panel panelFinal = new Panel(new FlowLayout(FlowLayout.CENTER));

        Label mensaje = new Label("Devolución Registrada");
        volver = new Button("Regresar al Inicio");

        panelFinal.add(mensaje);
        panelFinal.add(volver);

        add(panelFinal, BorderLayout.CENTER);
    }

    public Button getVolver() {
        return volver;
    }
}
