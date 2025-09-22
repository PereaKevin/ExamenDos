package org.example;


import org.example.moldes.*;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Cliente
        Cliente Cliente = new Cliente("Kevin", 123456789, 310200155, "Kevingmail.com", "cll 92 #53-37", LocalDate.of(2003,10,12), "Accion", "Ingles");

        Cliente objetoClienteDos = new Cliente();
        objetoClienteDos.setNombre("Ana");
        objetoClienteDos.setDocumento(789456123);
        objetoClienteDos.setTelefono(322102455);
        objetoClienteDos.setCorreo("Anita@hotmail.com");
        objetoClienteDos.setDireccion("cra 80 #43-43");
        objetoClienteDos.setFechadeCumpleaños(LocalDate.of(2001,5,23));
        objetoClienteDos.setGeneroPreferido("Suspenso");
        objetoClienteDos.setIdiomaPreferido("ingles");

        //Pelicula
        Pelicula Pelicula = new Pelicula("DEMON SLAYER: KIMETSU NO YAIBA CASTILLO INFINITO", "Accion", 150, LocalDate.of(2025,9,11), "¡Vive el increíble inicio de un final épico! ??", "12+", "Japon", "2D");

        Pelicula objetoPeliculaDos = new Pelicula();
        objetoPeliculaDos.setTituo("EL CONJURO 4: ÚLTIMOS RITOS");
        objetoPeliculaDos.setGenero("terror");
        objetoPeliculaDos.setDuracion(136);
        objetoPeliculaDos.setFechaEstreno(LocalDate.of(2025,9,4));
        objetoPeliculaDos.setSipnosis("Cuando los investigadores paranormales Ed y Lorraine Warren se ven envueltos en otro aterrador caso relacionado con misteriosas criaturas, se ven obligados a resolverlo todo por última vez.");
        objetoPeliculaDos.setClasificacion("B15");
        objetoPeliculaDos.setIdiomaOriginal("Ingles");
        objetoPeliculaDos.setFormato("3D");

        //Sala
        Sala Sala = new Sala(1, 55, "2D", "7:20 pm", "Dolby Atmos", false, false, true);

        Sala objetoSalaDos = new Sala();
        objetoSalaDos.setNumero(2);
        objetoSalaDos.setCapacidad(55);
        objetoSalaDos.setTipo("IMAX");
        objetoSalaDos.setHoraFuncion("9:20 pm");
        objetoSalaDos.setTipoSonido("Dolby Atmos");
        objetoSalaDos.setProyeccionTresD(true);
        objetoSalaDos.setWifi(false);
        objetoSalaDos.setAireAcondicionado(true);

        //Asiento
        Asiento Asiento = new Asiento("H", 7, false, 18500.0, true, false, true, false);

        Asiento objetoAsientoDos = new Asiento();
        objetoAsientoDos.setFila("K");
        objetoAsientoDos.setNumero(12);
        objetoAsientoDos.setEsVIP(true);
        objetoAsientoDos.setPrecio(35000.0);
        objetoAsientoDos.setDisponible(true);
        objetoAsientoDos.setEspacioExtra(true);
        objetoAsientoDos.setReclinable(true);
        objetoAsientoDos.setCalefaccion(true);

        //Reserva
        Reserva Reserva = new Reserva(1, "Kevin", "DEMON SLAYER: KIMETSU NO YAIBA CASTILLO INFINITO", "J 17", LocalDate.of(2025,9,15));

        Reserva objetoReservaDos = new Reserva();
        objetoReservaDos.setIdReserva(4);
        objetoReservaDos.setCliente("Ana");
        objetoReservaDos.setPelicula("EL CONJURO 4: ÚLTIMOS RITOS");
        objetoReservaDos.setAsiento("F 12");
        objetoReservaDos.setFecha(LocalDate.of(2025,9,10));


        System.out.println(Cliente);
        System.out.println(objetoClienteDos);

        System.out.println(Pelicula);
        System.out.println(objetoPeliculaDos);

        System.out.println(Sala);
        System.out.println(objetoSalaDos);

        System.out.println(Asiento);
        System.out.println(objetoAsientoDos);

        System.out.println(Reserva);
        System.out.println(objetoReservaDos);
    }
}