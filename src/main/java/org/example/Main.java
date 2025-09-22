package org.example;

import org.example.modulos.*;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Clientes objetoCliente = new Clientes(1,"Juan Esteban Suarez","1000539593","Juan@gmail.com","3002944464","carrera 54 #3-10","001625","3017218839","Interrestellar");
        Clientes objetoClienteDos = new Clientes();
        objetoClienteDos.setId(2);
        objetoClienteDos.setNombre("Pedro Gomez");
        objetoClienteDos.setDocumento("1000343543");
        objetoClienteDos.setCorreo("Pedro@gmail.com");
        objetoClienteDos.setTelefono("3025436789");
        objetoClienteDos.setDireccion("calle 13#20-20");
        objetoClienteDos.setPostal("002055");
        objetoClienteDos.setNumeroEmergencia("3229837637");
        objetoClienteDos.setPeliculaFavorita("El conjuro");


        Pelicula objetoPelicula = new Pelicula(1,"Formula 1", "Drama","90 min","+12","Joseph Kosinski","Estados unidos","Ingles",2025);
        Pelicula objetoPeliculaDos = new Pelicula();
        objetoPeliculaDos.setId(2);
        objetoPeliculaDos.setTitulo("El perfume");
        objetoPeliculaDos.setGenero("Suspenso");
        objetoPeliculaDos.setDuracion("120 min");
        objetoPeliculaDos.setClasificacion("+18");
        objetoPeliculaDos.setDirector("Tom Tykwer");
        objetoPeliculaDos.setPais("Francia, España, Alemania");
        objetoPeliculaDos.setIdioma("Frances");
        objetoPeliculaDos.setAño(2006);

        Sala objetoSala = new Sala(1,6,150,"2D","Al lado de la zona de crispetas","Dolby","Abierto",10000.0,true);
        Sala objetoSalaDos = new Sala();
        objetoSalaDos.setId(2);
        objetoSalaDos.setNumero(2);
        objetoSalaDos.setCapacidad(200);
        objetoSalaDos.setTipo("2D");
        objetoSalaDos.setUbicacion("Frente a la Zona de ventas de boletas");
        objetoSalaDos.setSistemaSonido("IMAX DDP");
        objetoSalaDos.setEstado("Ocupado");
        objetoSalaDos.setPrecio(12000.0);
        objetoSalaDos.setAccesibilidad(false);



        Asiento objetoAsiento = new Asiento(1,"F",13,false,"Ocupado","Zona media de la sala","Microfibra",true,0.0);
        Asiento objetoAsientoDos = new Asiento();
        objetoAsientoDos.setId(2);
        objetoAsientoDos.setFila("D");
        objetoAsientoDos.setNumero(14);
        objetoAsientoDos.setEsVip(false);
        objetoAsientoDos.setEstado("Libre");
        objetoAsientoDos.setUbicacion("Zona inferior de la sala");
        objetoAsientoDos.setMaterial("Microfibra");
        objetoAsientoDos.setPrecioExtra(0.0);
        objetoAsientoDos.setAccesibilidad(true);


        Reserva objetoReserva = new Reserva(1,"Juan Esteban","Formula 1","F13", LocalDate.now());
        Reserva objetoReservaDos = new Reserva();
        objetoReservaDos.setIdReserva(2);
        objetoReservaDos.setCliente("Pedro Gomez");
        objetoReservaDos.setAsiento("H12");
        objetoReservaDos.setPelicula("El perfume");
        objetoReservaDos.setFecha(LocalDate.now());

    }



}
