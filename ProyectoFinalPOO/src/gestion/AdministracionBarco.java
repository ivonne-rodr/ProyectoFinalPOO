/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Barco;
import clases.BarcoCarga;
import clases.BarcoPasajero;
import clases.BarcoPesca;
import clases.BarcoZonaPesquera;
import clases.ZonaPesquera;
import dao.BarcoCargaDAO;
import dao.BarcoDAO;
import dao.BarcoPasajeroDAO;
import dao.BarcoPescaDAO;
import dao.BarcoZonaDAO;
import dao.ZonaPesqueraDAO;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import utilidades.Utilidades;
import static utilidades.Utilidades.leer;
import static utilidades.Utilidades.sdf;

/**
 *
 * @author Lía
 */
public class AdministracionBarco {

    public BarcoDAO barcosDAO = new BarcoDAO();
    public BarcoPescaDAO barcospescaDAO = new BarcoPescaDAO();
    public BarcoCargaDAO barcoscargaDAO = new BarcoCargaDAO();
    public BarcoPasajeroDAO barcospasajerosDAO = new BarcoPasajeroDAO();
    public ZonaPesqueraDAO zonapescaDAO = new ZonaPesqueraDAO();
    public BarcoZonaDAO barcozonaDAO = new BarcoZonaDAO();

    public void mostrarMenuGeneral() {
        Integer opcion;
        do {
            System.out.println("""
                                1.-Mostrar todos los Barcos
                                2.-Consultar un barco en especifico
                                4.-salir
                                """);
            opcion = Utilidades.leerInteger(leer);

            switch (opcion) {
                case 1 ->
                    mostrarBarcos();
                case 2 ->
                    consultarBarco();
                case 4 ->
                    System.out.println("Saliendo...");
                default ->
                    System.out.println("Opcion incorrecta...");
            }

        } while (opcion != 4);
    }

    public void menuTipoBarco() {

        Integer opc;
        do {

            System.out.println("""
                                1.-Barco Pesca
                                2.-Barco Carga
                                3.-Barco Pasajeros
                                4.-Salir
                                """);

            System.out.println("Ingresa tu opcion: ");
            opc = Utilidades.leerInteger(leer);

            switch (opc) {
                case 1 ->
                    menuPesca();
                case 2 ->
                    menuCarga();
                case 3 ->
                    menuPasajeros();
                case 4 ->
                    System.out.println("Saliendo...");
                default ->
                    System.out.println("Opcion incorrecta...");
            }
        } while (opc != 4);
    }

    public void menuPesca() {
        Integer opc;
        Integer opcionTipoBarco = 1;
        do {
            System.out.println("""
                                1.-Registrar barco;
                                2.-Editar Barco
                                3.-Consultar Barco
                                4.-Eliminar Barco
                                5.-Registrar Zona de pesca
                                6.-Salir
                                """);

            System.out.println("Ingresa tu opcion: ");
            opc = Utilidades.leerInteger(leer);

            switch (opc) {
                case 1 ->
                    registrarBarcos(opcionTipoBarco);
                case 2 ->
                    edicionBarco();
                case 3 ->
                    consultarBarco();
                case 4 ->
                    eliminarBarco();
                case 5 ->
                    registrarZnBarco();
                case 6 ->
                    System.out.println("Saliendo....");
                default ->
                    System.out.println("Opcion incorrecta...");
            }
        } while (opc != 6);
    }

    public void menuCarga() {
        Integer opc;
        Integer opcionTipoBarco = 2;
        do {
            System.out.println("""
                                1.-Registrar barco
                                2.-Editar Barco
                                3.-Consultar Barco
                                4.-Eliminar Barco
                                5.-Salir
                                """);

            System.out.println("Ingresa tu opcion: ");
            opc = Utilidades.leerInteger(leer);

            switch (opc) {
                case 1 ->
                    registrarBarcos(opcionTipoBarco);
                case 2 ->
                    edicionBarco();
                case 3 ->
                    consultarBarco();
                case 4 ->
                    eliminarBarco();
                case 5 ->
                    System.out.println("Saliendo....");
                default ->
                    System.out.println("Opcion incorrecta...");
            }
        } while (opc != 5);
    }

    public void menuPasajeros() {
        Integer opc;
        Integer opcionTipoBarco = 3;
        do {
            System.out.println("""
                                1.-Registrar barco;
                                2.-Editar Barco
                                3.-Consultar Barco
                                4.-Eliminar Barco
                                5.-Salir
                                """);

            System.out.println("Ingresa tu opcion: ");
            opc = Utilidades.leerInteger(leer);

            switch (opc) {
                case 1 ->
                    registrarBarcos(opcionTipoBarco);
                case 2 ->
                    edicionBarco();
                case 3 ->
                    consultarBarco();
                case 4 ->
                    eliminarBarco();
                case 5 ->
                    System.out.println("Saliendo....");
                default ->
                    System.out.println("Opcion incorrecta...");
            }
        } while (opc != 5);

    }

    public void mostrarBarcos() {

        Integer identificador = 1;
        List<Barco> barcos = barcosDAO.listar();
        for (Barco b : barcos) {
            System.out.println(String.format("""
                                                %d.- Matricula del Barco: %s
                                                Bandera del Barco: %s
                                                Nombre del barco: %s
                                                Peso del Barco: %.2f 
                                                Botadura del Barco: %tD
                                             """,
                                            identificador,
                                            b.getMatricula(),
                                            b.getBandera(),
                                            b.getNombre(),
                                            b.getPeso(),
                                            b.getBotadura()));
            b.mostrarAtributosUnicos();

        }
    }

    //recibe la opcion que se lee en ProyectoFinalPOO
    public void registrarBarcos(Integer opc) {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        boolean exito;
        do {
            exito = true;
            System.out.println("Ingresa la bandera del barco (Pais): ");
            String bandera = Utilidades.leer.nextLine();
            
            if(Utilidades.salir(bandera)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }

            System.out.println("Ingresa el nombre del barco: ");
            String nombre = Utilidades.leer.nextLine();

            if(Utilidades.salir(nombre)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            
            System.out.println("Ingresa el peso del barco: ");
            Double peso = Utilidades.leerDouble(leer);

            if(Utilidades.salirNumero(peso)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            
            System.out.println("Ingresa la botadura del barco: ");
            Date botadura = Utilidades.verificarConvertirFecha();
            
            if(botadura == null){
                System.out.println("Operación cancelada por el usuario.");
                    return;
            }
            
            switch (opc) {

                case 1 -> {

                    BarcoPesca barcoPesca = new BarcoPesca(bandera, nombre,
                            peso, botadura);
                    barcoPesca.registrarAtributosUnicos();
                    System.out.println("Así quedó registrado tu barco: ");

                    exito = barcospescaDAO.insertar(barcoPesca);

                    System.out.println(String.format("""
                                                 
                            - Matricula del Barco: %s
                            Bandera del Barco: %s
                            Nombre del barco: %s
                            Peso del Barco: %.2f 
                            Botadura del Barco: %tD
                            Cantidad de Toneladas: %s
                            """,
                            barcoPesca.getMatricula(),
                            barcoPesca.getBandera(),
                            barcoPesca.getNombre(),
                            barcoPesca.getPeso(),
                            barcoPesca.getBotadura(),
                            barcoPesca.getCantidadToneladas()));
                    barcoPesca.mostrarAtributosUnicos();

                    if (Utilidades.editarDatos()) {
                        edicionBarco();
                    }

                }

                case 2 -> {

                    BarcoCarga barcoCarga = new BarcoCarga(bandera, nombre,
                            peso, botadura);
                    barcoCarga.registrarAtributosUnicos();

                    exito = barcoscargaDAO.insertar(barcoCarga);

                    System.out.println("Así quedó registrado tu barco: ");
                    System.out.println(String.format("""
                                                 
                            - Matricula del Barco: %s
                            Bandera del Barco: %s
                            Nombre del barco: %s
                            Peso del Barco: %.2f 
                            Botadura del Barco: %tD
                            """,
                            barcoCarga.getMatricula(),
                            barcoCarga.getBandera(),
                            barcoCarga.getNombre(),
                            barcoCarga.getPeso(),
                            barcoCarga.getBotadura()));
                    barcoCarga.mostrarAtributosUnicos();

                    if (Utilidades.editarDatos()) {
                        edicionBarco();
                    }

                }

                case 3 -> {

                    BarcoPasajero barcoPasajero = new BarcoPasajero(bandera,
                            nombre, peso,
                            botadura);
                    barcoPasajero.registrarAtributosUnicos();

                    exito = barcospasajerosDAO.insertar(barcoPasajero);

                    System.out.println("Así quedó registrado tu barco: ");
                    System.out.println(String.format("""

                            - Matricula del Barco: %s
                            Bandera del Barco: %s
                            Nombre del barco: %s
                            Peso del Barco: %.2f 
                            Botadura del Barco: %tD
                            """,
                            barcoPasajero.getMatricula(),
                            barcoPasajero.getBandera(),
                            barcoPasajero.getNombre(),
                            barcoPasajero.getPeso(),
                            barcoPasajero.getBotadura()));
                    barcoPasajero.mostrarAtributosUnicos();

                    if (Utilidades.editarDatos()) {
                        edicionBarco();
                    }

                }
            }

            if (exito) {
                System.out.println("El barco fue registrado correctamente.");
            } else {
                System.out.println("El barco no se pudo registrar,"
                                    + " intenta de nuevo...");
            }
        } while (!exito);
    }

    public void edicionBarco() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        List<Barco> barcos = barcosDAO.listar();
        if (barcos.isEmpty()) {
            System.out.println("No hay barcos regitrados...");
            return;
        }

        boolean exito;
        do {
            mostrarBarcos();
            Integer id;
            boolean bandera;
            do {
                bandera = false;
                System.out.println("Ingresa el indice del barco a editar: ");
                id = Utilidades.validaicionIntTry(leer);
                if( id == null){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }
                id--;
                if (id < 0 || id >= barcos.size()) {
                    System.out.println("Identificador no valido...");
                    System.out.println("Intente de nuevo...");
                    bandera = true;
                }

            } while (bandera);

            Barco barcoSeleccionado = barcos.get(id);
            Barco editable = barcoSeleccionado;

            if (barcoSeleccionado instanceof BarcoPesca) {
                editable = barcospescaDAO.buscarPorId(barcoSeleccionado.getMatricula());
            }

            if (barcoSeleccionado instanceof BarcoCarga) {
                editable = barcoscargaDAO.buscarPorId(barcoSeleccionado.getMatricula());
            }

            if (barcoSeleccionado instanceof BarcoPasajero) {
                editable = barcospasajerosDAO.buscarPorId(barcoSeleccionado.getMatricula());
            }

            String valor;
            Double valor1;
            System.out.println("Introduce los nuevos datos del barco: ");
            System.out.println("Si no deseas cambiar alguno de los datos, "
                    + "solo da Enter...");

            System.out.println(String.format("Bandera del barco:%s ,"
                                            + " Cambiar por: ",
                    editable.getBandera()));
            valor = Utilidades.leer.nextLine();
            if (!valor.isBlank() && !valor.isEmpty()) {
                editable.setBandera(valor);
            }
            
            if(Utilidades.salir(valor)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            
            System.out.println(String.format("Nombre del barco:%s,"
                    + " Cambiar por: ", editable.getNombre()));
            valor = Utilidades.leer.nextLine();
            if (!valor.isBlank() && !valor.isEmpty()) {
                editable.setNombre(valor);
            }

            if(Utilidades.salir(valor)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            
            System.out.println(String.format("Peso del barco:%s, Cambiar por: ",
                    editable.getPeso()));
            valor1 = Utilidades.leerDouble(leer);
            if(Utilidades.salirNumero(valor1)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            if (valor1 >= 0) {
                editable.setPeso(valor1);
            }

            System.out.println(String.format("Botadura del barco: %s, "
                    + "Cambiar por:", editable.getBotadura()));
            valor = Utilidades.leer.nextLine();

            if(Utilidades.salir(valor)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            
            if (!valor.isBlank() && !valor.isEmpty()) {
                boolean band;
                Integer cont = 1;
                do {
                    band = false;
                    Date fecha;

                    try {

                        fecha = sdf.parse(valor);
                        editable.setBotadura(fecha);
                    } catch (ParseException ex) {
                        System.out.println("Ingresa una fecha valida "
                                            + "(MM/DD/AA): ");
                        valor = Utilidades.leer.nextLine();
                        
                        if(Utilidades.salir(valor)){
                            System.out.println("Operación cancelada por el "
                                                + "usuario.");
                            return;
                        }
                        
                        band = true;
                    }
                    cont++;

                } while (band);
            }

            editable.editarAtributosUnicos();

            switch (editable) {
                case BarcoPesca barcoPesca ->
                    exito = barcospescaDAO.actualizar(barcoPesca);
                case BarcoCarga barcoCarga ->
                    exito = barcoscargaDAO.actualizar(barcoCarga);
                case BarcoPasajero barcoPasajero ->
                    exito = barcospasajerosDAO.actualizar(barcoPasajero); // o como se llame tu DAO de pasajeros
                default ->
                    exito = barcosDAO.actualizar(editable);
            }

            if (exito) {
                System.out.println("El barco se actualizo correctamente... ");
            } else {
                System.out.println("El barco no se pudo actualizar, "
                                    + "intenta de nuevo...");
            }

        } while (!exito);

    }

    public void eliminarBarco() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        List<Barco> barcos = barcosDAO.listar();
        if (barcos.isEmpty()) {
            System.out.println("No hay barcos registrados...");
            return;
        }
        boolean exito;
        do {
            Integer id;
            mostrarBarcos();

            boolean bandera;
            do {
                bandera = false;
                System.out.println("Ingrese identificador del barco"
                                    + " a eliminar: ");
                id = Utilidades.validaicionIntTry(leer);
                
                if(id == null){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }
                id--;

                if (id < 0 || id >= barcos.size()) {
                    System.out.println("Identificador no valido...");
                    System.out.println("Intente de nuevo...");
                    bandera = true;
                }

            } while (bandera);

            Barco aeliminar = barcos.get(id);
            exito = barcospescaDAO.eliminar(aeliminar.getMatricula());
            if (exito) {
                barcosDAO.eliminar(aeliminar.getMatricula());
            }

            if (exito) {
                System.out.println("Elemento eliminado de manera correcta...");
            } else {
                System.out.println("Elemento no se pudo eliminar..."
                        + "Intenta de nuevo");
            }
        } while (!exito);

    }

    public void consultarBarco() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        List<Barco> barcos = barcosDAO.listar();
        if (barcos.isEmpty()) {
            System.out.println("No hay barcos regitrados...");
            return;
        }

        boolean band;
        String matricula;
        Barco imprimible;

        do {
            band = false;
            imprimible = null;
            System.out.println("Ingresa la matricula a buscar: ");
            matricula = Utilidades.leer.nextLine();
            
            if(Utilidades.salir(matricula)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }

            for (Barco b : barcos) {
                if (b.getMatricula().equalsIgnoreCase(matricula)) {
                    imprimible = b;
                    break;
                }
            }

            if (imprimible == null) {
                System.out.println("La matricula no se encuentra"
                        + " ingresala de nuevo ...");
                band = true;
            }
        } while (band);

        System.out.println(String.format("""
                                                 
                Matricula del Barco: %s
                Bandera del Barco: %s
                Nombre del barco: %s
                Peso del Barco: %.2f 
                Botadura del Barco: %tD
                """,
                imprimible.getMatricula(),
                imprimible.getBandera(),
                imprimible.getNombre(),
                imprimible.getPeso(),
                imprimible.getBotadura()));

        imprimible.mostrarAtributosUnicos();

    }

    public void registrarZnBarco() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        List<BarcoPesca> barcos = barcospescaDAO.listar();
        if (barcos.isEmpty()) {
            System.out.println("No hay barcos registrados...");
            return;
        }

        System.out.println("Ingresa la fecha y hora de entrada del barco a "
                            + "la zona de pesca: ");
        LocalDateTime fechaentrada = Utilidades.validarConvertirfechaHora();
        
        if (fechaentrada == null){
            System.out.println("Operación cancelada por el usuario.");
            return;
        }

        System.out.println("Ingresa la fecha y hora de salida del barco "
                            + "de la zona de pesca: ");
        LocalDateTime fechasalida = Utilidades.validarConvertirfechaHora();
        
        if(fechasalida == null){
            System.out.println("Operación cancelada por el usuario.");
            return;
        }

        System.out.println("Ingresa la matricula del barco de pesca: ");
        String matricula = Utilidades.leer.nextLine();
        
        if(Utilidades.salir(matricula)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
        
        BarcoPesca bp;
        boolean estamatricula;
        do {
            estamatricula = true;
            bp = barcospescaDAO.buscarPorId(matricula);

            if (bp == null) {
                System.out.println("La matricula no se encuentra,"
                                    + " intente de nuevo:");
                matricula = Utilidades.leer.nextLine();
                
                if(Utilidades.salir(matricula)){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }
                estamatricula = false;
            }

        } while (!estamatricula);

        System.out.println("Ingresa la clave de la zona de pesca: ");
        String clave = Utilidades.leer.nextLine();
        
        if(Utilidades.salir(clave)){
                System.out.println("Operación cancelada por el usuario.");
                return;
        }
        
        ZonaPesquera znPesca;
        boolean estaclave;
        do {

            estaclave = true;
            znPesca = zonapescaDAO.buscarPorClave(clave);

            if (znPesca == null) {
                System.out.println("La clave no se encuentra,"
                                    + " intente de nuevo:");
                clave = Utilidades.leer.nextLine();
                
                if(Utilidades.salir(clave)){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }
                estaclave = false;
            }

        } while (!estaclave);

        BarcoZonaPesquera barcoZnPesca = new BarcoZonaPesquera(fechaentrada,
                fechasalida, matricula, clave);
        barcozonaDAO.insertar(barcoZnPesca);

    }

}
