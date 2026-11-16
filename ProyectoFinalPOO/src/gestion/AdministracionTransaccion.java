/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Atraco;
import clases.Puerto;
import clases.Transaccion;
import dao.AtracoDAO;
import dao.BarcoDAO;
import dao.PuertoDAO;
import dao.TransaccionDAO;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import utilidades.Utilidades;
import static utilidades.Utilidades.leer;

/**
 *
 * @author Lía
 */
public class AdministracionTransaccion {

    public TransaccionDAO transaccionDAO = new TransaccionDAO();

    public void menuAdministrativo() {

        Integer opcion;
        do {
            System.out.println("""
                                1.- Registrar transacción 
                                2.- Editar transaccion
                                3.- Eliminar transacción 
                                4.- Consultar transacción
                                5.- salir
                                """);
            System.out.println("Ingresa tu opcion: ");
            opcion = Utilidades.leerInteger(leer);

            switch (opcion) {

                case 1 ->
                    registrarTransaccion();
                case 2 ->
                    editarTransaccion();
                case 3 ->
                    eliminarTransaccion();
                case 4 ->
                    consultarTransaccion();
                case 5 ->
                    System.out.println("Saliendo...");
                default ->
                    System.out.println("Opcion incorrecta...");
            }

        } while (opcion != 5);

    }

    public void menuGeneral() {

        Integer opcion;
        do {

            System.out.println("""
                                1.- Consultar transacción
                                2.- Salir
                                """);

            System.out.println("Ingresa tu opcion: ");
            opcion = Utilidades.leerInteger(leer);

            switch (opcion) {

                case 1 ->
                    consultarTransaccion();
                case 2 ->
                    System.out.println("Saliendo...");
                default ->
                    System.out.println("Opcion incorrecta...");
            }

        } while (opcion != 2);
    }

    public void mostrarTransacciones() {

        TransaccionDAO transaccionDAO = new TransaccionDAO();
        AtracoDAO atracoDAO = new AtracoDAO();
        if (transaccionDAO.Listar().isEmpty()) {
            System.out.println("No hay transacciones registradas: ");
        }
        Integer cont = 1;
        for (Transaccion t : transaccionDAO.Listar()) {
            System.out.println(String.format("""
                                             
                                            %d.- Clave de transaccion: %s
                                            Fecha y hora de transaccion:%s
                                            Tipo de transaccion:%s
                                            Cantidad de elementos de Carga:%s
                                            Cantidad de elementos de Descarga:%s
                                            Atraco al que pertenece:%s
                                            """,
                                            cont++,
                                            t.getClaveTransaccion(),
                                            t.getFecha(),
                                            t.getTipoTransaccion(),
                                            t.getCantidadElementosCarga(),
                                            t.getCantidadElementosDescarga(),
                                            t.getIdAtraco_FK()));
            
            for (Atraco a : atracoDAO.listar()){
                if (a.getIdAtraco() == t.getIdAtraco_FK())
                System.out.println(String.format("""
                                                 Matricula del barco: %s
                                                 Código del puerto: %s
                                                 """, 
                                                a.getMatricula_FK(),
                                                a.getCodigo_FK()));
            }
        }
    }

    public void registrarTransaccion() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
        }

        BarcoDAO barcos = new BarcoDAO();
        PuertoDAO puertos = new PuertoDAO();
        AtracoDAO atracos = new AtracoDAO();

        if (barcos.listar().isEmpty() && puertos.listar().isEmpty()) {
            System.out.println("No hay ningun barco registrado para registrar"
                    + " alguna transaccion...");

            return;
        }
        boolean exito;
        Transaccion agregada;

        do {

            System.out.println("Ingresa la fecha y la hora de la transaccion ");
            LocalDateTime fechaHr = Utilidades.validarConvertirfechaHora();
            
            if(fechaHr == null){
                return;
            }

            System.out.println("Ingresa el tipo de transaccion"
                                + " que se realizó:");
            String tipoT = Utilidades.leer.nextLine();
            
            if(Utilidades.salir(tipoT)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }

            System.out.println("Ingresa la cantidad de elementos de carga: ");
            Float elemCarga = Utilidades.leerFloat(leer);
            
            if(Utilidades.salirNumero(elemCarga)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }

            System.out.println("Ingrese la cantidad de elementos "
                                + "de descarga: ");
            Float elemDescarga = Utilidades.leerFloat(leer);
            
            if(Utilidades.salirNumero(elemDescarga)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }

            agregada = new Transaccion(fechaHr, tipoT, elemCarga, elemDescarga);

            Integer atraco;
            do {
                List<Atraco> atraco1 = atracos.listar();
                for (Atraco a : atraco1) {
                    System.out.println(String.format("Codigo de atraco:%s",
                            a.getIdAtraco()));
                }

                System.out.println("Ingresa el codigo del atraco:  ");
                atraco = Utilidades.leerInteger(leer);

                if(Utilidades.salirNumero(atraco)){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }
                
                if (atracos.buscarPorId(atraco) != null) {
                    agregada.setIdAtraco_FK(atraco);
                    break;
                } else {
                    System.out.println("Ingresa un codigo válido...");
                }

            } while (atracos.buscarPorId(atraco) == null);

            exito = transaccionDAO.insertar(agregada);

            if (exito) {
                System.out.println("Asi queda registrada la transaccion: ");
                System.out.println(String.format("""
                           Clave de transaccion:%s,
                           Fecha y hora de transaccion:%s
                           Tipo de transaccion:%s
                           Cantidad de elementos de Carga:%s
                           Cantidad de elementos de Descarga:%s
                           Atraco al que pertenece:%s
                           
                           """,
                        agregada.getClaveTransaccion(),
                        agregada.getFecha(),
                        agregada.getTipoTransaccion(),
                        agregada.getCantidadElementosCarga(),
                        agregada.getCantidadElementosDescarga(),
                        agregada.getIdAtraco_FK()));

                if (Utilidades.editarDatos()) {
                    editarTransaccion();
                }

                System.out.println("Transaccion ingresada con exito...");

            } else {
                System.out.println("Error en el ingreso de la Transaccion...");
            }

        } while (!exito);

    }

    public void editarTransaccion() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        BarcoDAO barcos = new BarcoDAO();
        PuertoDAO puertos = new PuertoDAO();
        TransaccionDAO transaccionDAO = new TransaccionDAO();

        if (barcos.listar().isEmpty() || puertos.listar().isEmpty()
                || transaccionDAO.Listar().isEmpty()) {
            System.out.println("No hay ningun barco, puerto o transaccion"
                                + " registrado para registrar");

            return;
        }

        AtracoDAO atracos = new AtracoDAO();
        Transaccion editable;
        boolean actualizado;
        Integer id;
        do {

            mostrarTransacciones();

            boolean bandera;
            List<Transaccion> transacciones = transaccionDAO.Listar();
            do {
                bandera = false;
                System.out.println("Ingresa el indice de la transaccion "
                                    + "a editar: ");
                id = Utilidades.validaicionIntTry(leer);
                
                if (id == null){
                    return;
                }
                
                id--;

                if (id < 0 || id >= transacciones.size()) {
                    System.out.println("Identificador no valido...");
                    System.out.println("Intente de nuevo...");
                    bandera = true;
                }
            } while (bandera);

            editable = transacciones.get(id);
            String valor;
            LocalDateTime valorFecha;
            boolean bandera1;
            Float valorfloat;
            Integer valorint;

            System.out.println(String.format(" Fecha y Hora de transaccion:%s"
                                            + " Cambiar por: ",
                    editable.getFecha()
            ));
            do {
                bandera1 = false;
                valor = Utilidades.leer.nextLine();
                
                if(Utilidades.salir(valor)){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }
                
                if (!valor.isBlank() && !valor.isEmpty()) {
                    try {
                        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                        valorFecha = LocalDateTime.parse(valor, formato);
                        editable.setFecha(valorFecha);

                    } catch (DateTimeException ex) {
                        System.out.println("Ingresa una fecha y hora valida "
                                            + "(yyyy-MM-dd HH:mm)");
                        bandera1 = true;
                    }
                }

            } while (bandera1);

            System.out.println(String.format("Tipo de transaccion:%s "
                                                + "Cambiar por:  ",
                    editable.getTipoTransaccion()));
            valor = Utilidades.leer.nextLine();
            
            if(Utilidades.salir(valor)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            
            if (!valor.isBlank() && !valor.isEmpty()) {
                editable.setTipoTransaccion(valor);
            }

            System.out.println(String.format("Cantidad de elementos de"
                                                + " carga:%s, Cambiar por:",
                    editable.getCantidadElementosCarga()));
            valorfloat = Utilidades.leerFloat(leer);
            
            if (Utilidades.salirNumero(valorfloat)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            
            if (valorfloat >= 0) {
                editable.setCantidadElementosCarga(valorfloat);
            }

            System.out.println(String.format("Cantidad de elementos de"
                                            + " descarga:%s, Cambiar por: ",
                    editable.getCantidadElementosDescarga()));
            valorfloat = Utilidades.leerFloat(leer);
            
            if (Utilidades.salirNumero(valorfloat)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            
            if (valorfloat >= 0) {
                editable.setCantidadElementosDescarga(valorfloat);
            }

            List<Atraco> atraco1 = atracos.listar();

            for (Atraco a : atraco1) {
                System.out.println(String.format("Codigo de atraco:%s",
                        a.getIdAtraco()));
            }

            System.out.println(String.format("Atraco al que pertenece:%s,"
                                            + " Cambiar por: ",
                    editable.getIdAtraco_FK()));
            valorint = Utilidades.leerInteger(leer);
            
            if(Utilidades.salirNumero(valorint)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            
            boolean bd;
            Integer cont = 1;
            if (valorint >= 0) {
                do {
                    bd = false;

                    if (atracos.buscarPorId(valorint) != null) {

                        editable.setIdAtraco_FK(valorint);

                    } else {
                        System.out.println("Ese atraco no se encuentra...");
                        valorint = Utilidades.leerInteger(leer);
                        
                        if(valorint == null){
                            System.out.println("Operación cancelada por el usuario.");
                            return;
                        }
                        
                        bd = true;
                    }
                    cont++;
                } while (bd);
            }

            actualizado = transaccionDAO.actualizar(editable);
            if (actualizado) {
                System.out.println("La transaccion se editó correctamente");

            } else {
                System.out.println("Hubo un error al editar la transaccion..."
                        + " intentalo de nuevo...");

            }

        } while (!actualizado);
    }

    public void eliminarTransaccion() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
        }

        BarcoDAO barcos = new BarcoDAO();
        PuertoDAO puertos = new PuertoDAO();
        TransaccionDAO transaccionDAO = new TransaccionDAO();

        if (barcos.listar().isEmpty() || puertos.listar().isEmpty()
                || transaccionDAO.Listar().isEmpty()) {
            System.out.println("No hay ningun barco, puerto o transaccion"
                    + " registrado para registrar");

            return;
        }

        boolean eliminado;

        Integer id;
        do {

            mostrarTransacciones();

            boolean bandera;
            List<Transaccion> transacciones = transaccionDAO.Listar();
            do {
                bandera = false;
                System.out.println("Ingresa el indice de la transaccion"
                                    + " a eliminar: ");
                id = Utilidades.validaicionIntTry(leer);
                
                if(id == null){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }
                id--;

                if (id < 0 || id >= transacciones.size()) {
                    System.out.println("Identificador no valido...");
                    System.out.println("Intente de nuevo...");
                    bandera = true;
                }
            } while (bandera);

            Transaccion aeliminar = transaccionDAO.Listar().get(id);
            eliminado = transaccionDAO.eliminar(aeliminar.getClaveTransaccion());

            if (eliminado) {
                System.out.println("Transaccion eliminada correctamente.");

            } else {
                System.out.println("Hubo un error al eliminar intentelo"
                        + " de nuevo...");
            }

        } while (!eliminado);
    }

    public void consultarTransaccion() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
        }

        BarcoDAO barcos = new BarcoDAO();
        PuertoDAO puertos = new PuertoDAO();
        TransaccionDAO transaccionDAO = new TransaccionDAO();

        if (barcos.listar().isEmpty() || puertos.listar().isEmpty()
                || transaccionDAO.Listar().isEmpty()) {
            System.out.println("No hay ningun barco, puerto o transaccion"
                    + " registrado para registrar");

            return;
        }

        String clave;
        boolean bandera;
        Transaccion transaccion = null;
        List<Transaccion> transacciones = transaccionDAO.Listar();
        do {
            bandera = false;
            System.out.println("Ingresa la clave de la transaccion"
                                + " a consultar: ");
            clave = Utilidades.leer.nextLine();
            if(Utilidades.salir(clave)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            
            for (Transaccion t : transacciones) {
                if (t.getClaveTransaccion().equalsIgnoreCase(clave)) {
                    transaccion = t;

                    break;
                }
            }
            if (transaccion == null) {
                System.out.println("La clave no se encuentra"
                        + " ingresala de nuevo ...");
                bandera = true;
            }

        } while (bandera);

        System.out.println("Esta es la transaccion que buscas: ");
        System.out.println(String.format("""
                                            Fecha y hora de transaccion:%s
                                            Tipo de transaccion:%s
                                            Cantidad de elementos de Carga:%s
                                            Cantidad de elementos de Descarga:%s
                                            Atraco al que pertenece:%s
                                            """,
                                    transaccion.getFecha(),
                                    transaccion.getTipoTransaccion(),
                                    transaccion.getCantidadElementosCarga(),
                                    transaccion.getCantidadElementosDescarga(),
                                    transaccion.getIdAtraco_FK()
        ));
    }
}
