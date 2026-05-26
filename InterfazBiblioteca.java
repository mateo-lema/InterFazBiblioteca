/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ec.edu.ups.interfazbiblioteca;

import ec.edu.ups.interfazbiblioteca.Clases.CambioVentana;
import ec.edu.ups.interfazbiblioteca.Clases.CerrarVentana;
import ec.edu.ups.interfazbiblioteca.Clases.FinalDevolucion;
import ec.edu.ups.interfazbiblioteca.Clases.FinalPrestamo;
import ec.edu.ups.interfazbiblioteca.Clases.Principal;
import ec.edu.ups.interfazbiblioteca.Clases.RegistrarDevolucion;
import ec.edu.ups.interfazbiblioteca.Clases.RegistrarLibro;
import ec.edu.ups.interfazbiblioteca.Clases.RegistrarPrestamo;
import ec.edu.ups.interfazbiblioteca.Clases.RegistrarUsuario;

/**
 *
 * @author mateo
 */
public class InterfazBiblioteca {

    public static void main(String[] args) {
        Principal principal = new Principal();

        RegistrarUsuario ventanaUsuario = new RegistrarUsuario();
        RegistrarLibro ventanaLibro = new RegistrarLibro();
        RegistrarPrestamo ventanaPrestamo = new RegistrarPrestamo();
        RegistrarDevolucion ventanaDevolucion = new RegistrarDevolucion();

        FinalPrestamo finalPrestamo = new FinalPrestamo();
        FinalDevolucion finalDevolucion = new FinalDevolucion();

        principal.setVisible(true);

        principal.getRegistrar().addActionListener(new CambioVentana(principal, ventanaUsuario));

        principal.getDevolver().addActionListener(new CambioVentana(principal, ventanaDevolucion));

        principal.getCerrar().addActionListener(new CerrarVentana(principal));

        ventanaUsuario.getRegistrar().addActionListener(new CambioVentana(ventanaUsuario, ventanaLibro));

        ventanaLibro.getBtnLibro().addActionListener(new CambioVentana(ventanaLibro, ventanaPrestamo));

        ventanaPrestamo.getRegistrarPrestamo().addActionListener(new CambioVentana(ventanaPrestamo, finalPrestamo));

        ventanaDevolucion.getRegistrarDevolucion().addActionListener(new CambioVentana(ventanaDevolucion, finalDevolucion));

        finalPrestamo.getVolver().addActionListener(new CambioVentana(finalPrestamo, principal));

        finalDevolucion.getVolver().addActionListener(new CambioVentana(finalDevolucion, principal));
    }
}
