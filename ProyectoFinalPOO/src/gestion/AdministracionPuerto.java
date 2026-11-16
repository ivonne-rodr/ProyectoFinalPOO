/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Atraco;
import clases.Barco;
import clases.Puerto;
import dao.AtracoDAO;
import dao.BarcoDAO;
import dao.PuertoDAO;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import utilidades.Utilidades;
import static utilidades.Utilidades.leer;

/**
 *
 * @author Lía
 */

/* =================================================================
 * DESCRIPCIÓN DEL BLOQUE:
 * La clase administración puerto se encarga de trabajar directamente con los  
 * usuarios, mostrando en consola las opciones para trabajar con los puertos 
 * actividades como registrar, editar, eliminar y consultar. dependiendo de 
 * tipo de usuario, se tiene acceso a todas las opciones o solo a consulta
 * ya está conectada a la base de datos mediante la clase PuertoDAO
 * ================================================================= */
public class AdministracionPuerto {

    private PuertoDAO puertoDAO = new PuertoDAO();

    public void mostrarMenu() {
        Integer opcion;
        do {
            String menu = """
                            ---- Administración del Puerto ---
                            1.- Registrar Puerto
                            2.- Editar Puerto
                            3.- Eliminar Puerto
                            4.- Consultar Puerto
                            5.- Atracar barco
                            6.- Salir 
                            > """;

            System.out.println(menu);
            opcion = Utilidades.validaicionIntTry(leer);

            switch (opcion) {
                case 1 ->
                    registrarPuerto();
                case 2 ->
                    edicionPuerto();
                case 3 ->
                    eliminarPuerto();
                case 4 ->
                    consultarPuerto();
                case 5 ->
                    atracarBarcoEnPuerto();
                case 6 ->
                    System.out.println("Saliendo...");
                default ->
                    System.out.println("Error. opción elegida erronea.");
            }
        } while (opcion != 6);
    }

    public void mostrarMenuGeneral() {
        Integer opcion;
        do {
            String menu = """
                            ---- Administración del Puerto ---
                            1.- Consultar Puerto
                            2.- Salir 
                            > """;

            System.out.println(menu);
            opcion = Utilidades.validaicionIntTry(leer);

            switch (opcion) {
                case 1 ->
                    consultarPuerto();
                case 2 ->
                    System.out.println("Saliendo...");
                default ->
                    System.out.println("Error. opción elegida erronea.");
            }
        } while (opcion != 2);
    }

    //Funciones auxiliares
    public boolean hayPuertos() {
        List<Puerto> puertos = puertoDAO.listar();
        return puertos != null && !puertos.isEmpty();
    }

    public void mostrarPuertos() {

        if (!hayPuertos()) {
            System.out.println("No hay puertos registrados...");
            return;
        }
        List<Puerto> puertos = puertoDAO.listar();
        AtracoDAO atracoDAO = new AtracoDAO();
        BarcoDAO barcoDAO = new BarcoDAO();
        Integer identificador = 1;
        for (Puerto p : puertos) {
            System.out.println(String.format("""
                                                %d.-Codigo del Puerto:%s
                                                Nombre del Puerto:%s
                                                Ciudad de Origen:%s
                                                Pais de Origen:%s
                                                Cantidad de Barcos:%s
                                                """,
                                                identificador,
                                                p.getCodigo(),
                                                p.getNombre(),
                                                p.getCiudad(),
                                                p.getPais(),
                                                p.getCantidadBarcos()));
            
            for (Atraco a : atracoDAO.listar()){
                if(a.getCodigo_FK().equals(p.getCodigo())){
                    Date fechaOriginal = a.getFecha();
                    SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd"
                            + " HH:mm");
                    String fechaString = formato.format(fechaOriginal);
                    System.out.println(String.format("""
                                                     
                                                     Código del atraco: %s
                                                     Fecha: %
                                                     Código del puerto: %s
                                                     Matrícula del Barco: %s
                                                     """, 
                                                    a.getIdAtraco(),
                                                    fechaString,
                                                    a.getCodigo_FK(),
                                                    a.getMatricula_FK()));
                    for(Barco b : barcoDAO.listar()){
                        if(b.getMatricula().equals(a.getMatricula_FK())){
                            Date fechaBotadura = b.getBotadura();
                            String fechaBotString = formato.format(fechaBotadura);
                            System.out.println(String.format("""
                                                             
                                                             Matrícula: %s
                                                             Bandera: %s
                                                             Nombre: %s
                                                             Peso: %.2f
                                                             Botadura: %s
                                                             """, 
                                                            b.getMatricula(),
                                                            b.getBandera(),
                                                            b.getNombre(),
                                                            b.getPeso(),
                                                            fechaBotString));
                        }
                    }
                }
            }
            
            
        }

    }

    // [MODIFICACIÓN - 07/11/2026]: Se agregó el ciclo do - while en caso de 
    // error en el guardado en la base de datos
    public void registrarPuerto() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        //Ingreso de los datos del puerto
        boolean exito;
        Puerto puertonuevo;
        do {

            System.out.println("Ingresa el nombre del puerto: ");
            String nombre;
            
            do {

                nombre = Utilidades.leer.nextLine();
                if(Utilidades.salir(nombre)){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }
                if (nombre.isBlank()) {
                    System.out.println("Ingresa un nombre, el espacio no puede "
                            + "quedar vacio...");
                }

            } while (nombre.isBlank());

            System.out.println("Ingrese la cantidad de barcos del puerto: ");
            Integer cantidadbarcos = Utilidades.validaicionIntTry(leer);
            
            if( cantidadbarcos == null){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }

            System.out.println("Ingrese la ciudad del puerto: ");
            String ciudad;

            do {
                ciudad = Utilidades.leer.nextLine();

                if(Utilidades.salir(ciudad)){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }
                
                if (ciudad.isBlank()) {
                    System.out.println("Ingresa una ciudad, el espacio no puede"
                            + " quedar vacio...");
                }
            } while (ciudad.isBlank());

            System.out.println("Ingrese el país del barco: ");
            String pais;

            do {
                pais = Utilidades.leer.nextLine();

                if (Utilidades.salir(pais)){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }
                
                if (pais.isBlank()) {
                    System.out.println("Ingresa un pais, el espacio no puede "
                            + "quedar vacio...");
                }
            } while (pais.isBlank());

            puertonuevo = new Puerto(nombre, cantidadbarcos, ciudad,
                    pais);

            exito = puertoDAO.insertar(puertonuevo);

            if (exito) {
                System.out.println("Tu puerto queda registrado asi: ");
                System.out.println(String.format("""
                                                    -Codigo del Puerto:%s
                                                    -Nombre del Puerto:%s
                                                    -Ciudad de Origen:%s
                                                    -Pais de Origen:%s
                                                    -Cantidad de Barcos:%s
                                                """,
                                                puertonuevo.getCodigo(),
                                                puertonuevo.getNombre(),
                                                puertonuevo.getCiudad(),
                                                puertonuevo.getPais(),
                                            puertonuevo.getCantidadBarcos()));

                if (Utilidades.editarDatos()) {
                    edicionPuerto();
                }

                System.out.println("Puerto ingresado con exito...");

            } else {

                System.out.println("Error en el ingreso del puerto...");
            }

        } while (!exito);

    }

    // [MODIFICACIÓN - 07/11/2026]: Se agregó el ciclo do - while en caso de 
    // error en la edición en la base de datos
    public void edicionPuerto() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        if (!hayPuertos()) {
            System.out.println("No hay puertos registrados...");
            return;
        }

        boolean actualizado;

        do {
            mostrarPuertos();
            List<Puerto> puertos = puertoDAO.listar();
            Integer id;
            boolean bandera;
            do {
                bandera = false;
                System.out.println("Ingresa el indice del puerto a editar: ");
                id = Utilidades.validaicionIntTry(leer);
                if (Utilidades.salirNumero(id)){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }
                id--;

                if (id < 0 || id >= puertos.size()) {
                    System.out.println("Identificador no valido...");
                    System.out.println("Intente de nuevo...");
                    bandera = true;
                }
            } while (bandera);

            Puerto editable = puertos.get(id);
            String valor;
            Integer valorInt;
            System.out.println("Introduce los nuevos datos de la zona"
                                + " pesquera: ");
            System.out.println("Si no deseas cambiar alguno de los datos, "
                                + "solo da Enter...");

            System.out.print(String.format("Nombre: %s, cambiar por: ",
                     editable.getNombre()));
            valor = Utilidades.leer.nextLine();
            
            if(Utilidades.salir(valor)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            if (valor != null && !valor.isEmpty()) {
                editable.setNombre(valor);
            }

            System.out.print(String.format("Ciudad: %s, cambiar por: ",
                     editable.getCiudad()));
            valor = Utilidades.leer.nextLine();
            
            if(Utilidades.salir(valor)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            if (valor != null && !valor.isEmpty()) {
                editable.setCiudad(valor);
            }

            System.out.print(String.format("Pais: %s, cambiar por: ",
                     editable.getPais()));
            valor = Utilidades.leer.nextLine();
            
            if(Utilidades.salir(valor)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            if (valor != null && !valor.isEmpty()) {
                editable.setPais(valor);
            }

            System.out.print(String.format("Cantidad Barcos: %s, cambiar por: ",
                     editable.getCantidadBarcos()));
            valorInt = Utilidades.leerInteger(leer);
            
            if(Utilidades.salirNumero(valorInt)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }

            if (valorInt >= 0) {
                editable.setCantidadBarcos(valorInt);
            }

            actualizado = puertoDAO.actualizar(editable);
            if (actualizado) {
                System.out.println("Puerto actualizado con exito...");
            } else {
                System.out.println("Error al editar puerto...");
            }

        } while (!actualizado);

    }

    // [MODIFICACIÓN - 07/11/2026]: Se agregó el ciclo do - while en caso de 
    // error en la eliminacion de la base de datos
    public void eliminarPuerto() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        if (!hayPuertos()) {
            System.out.println("No hay puertos registrados...");
            return;
        }

        boolean borrado;
        do {
            List<Puerto> puertos = puertoDAO.listar();
            mostrarPuertos();
            Integer id;
            boolean bandera;
            do {
                bandera = false;
                System.out.println("Ingresa el indice del puerto a eliminar ");
                id = Utilidades.validaicionIntTry(leer);
                
                if ( id == null){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }
                
                id--;

                if (id < 0 || id >= puertos.size()) {
                    System.out.println("Identificador no valido...");
                    System.out.println("Intente de nuevo...");
                    bandera = true;
                }

            } while (bandera);

            Puerto aeliminar = puertos.get(id);
            borrado = puertoDAO.eliminar(aeliminar.getCodigo());
            if (borrado) {
                System.out.println("Puerto eliminado correctamente...");
            } else {
                System.out.println("Error en la eliminacion del puerto...");
            }
        } while (!borrado);

    }

    public void consultarPuerto() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        if (!hayPuertos()) {
            System.out.println("No hay puertos registrados...");
            return;
        }

        String codigoAbuscar;
        System.out.println("Ingresa el codigo del puerto a consultar: ");
        codigoAbuscar = Utilidades.leer.nextLine();
        
        if(Utilidades.salir(codigoAbuscar)){
            System.out.println("Operación cancelada por el usuario.");
            return;
        }
        
        Puerto imprimible = puertoDAO.buscarPorCodigo(codigoAbuscar);

        if (imprimible == null) {
            System.out.println("El codigo no se encuentra ingresalo"
                    + " de nuevo...");
        }

        if (imprimible != null) {
            System.out.println(String.format("""
                                            -Codigo del Puerto:%s
                                            -Nombre del Puerto:%s
                                            -Ciudad de Origen:%s
                                            -Pais de Origen:%s
                                            -Cantidad de Barcos:%s
                                            """,
                                            imprimible.getCodigo(),
                                            imprimible.getNombre(),
                                            imprimible.getCiudad(),
                                            imprimible.getPais(),
                                            imprimible.getCantidadBarcos()));
        } else {
            System.out.println("¡ADVERTENCIA NO HAY PUERTO!!!");
        }

    }

    public void atracarBarcoEnPuerto() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
        }

        BarcoDAO barcos = new BarcoDAO();
        PuertoDAO puertos = new PuertoDAO();

        if (barcos.listar().isEmpty() || puertos.listar().isEmpty()) {
            System.out.println("No hay ningun barco o puerto registrado... ");

            return;
        }

        AtracoDAO atraco = new AtracoDAO();
        Atraco atracoregistrado = new Atraco();
        boolean exito;
        do {

            mostrarPuertos();
            List<Barco> barquitos = barcos.listar();
            for (Barco b : barquitos) {
                System.out.println(String.format("""
                                                 Matricula del barco: %s,
                                                 Nombre del barco:%s
                                                 """,
                                                b.getMatricula(),
                                                b.getNombre()));
            }

            System.out.println("introduce el codigo del barco que va"
                                + " a atracar: ");
            String matricula = Utilidades.leer.nextLine();
            
            if(Utilidades.salir(matricula)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            
            atracoregistrado.setMatricula_FK(matricula);

            System.out.println("Introduce el codigo del puerto que va "
                                + "a ser atracado: ");
            String codigo = Utilidades.leer.nextLine();
            
            if(Utilidades.salir(codigo)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            
            atracoregistrado.setCodigo_FK(codigo);

            System.out.println("Ingresa la fecha del atraco: (MM/DD/AA) ");
            Date fecha = Utilidades.verificarConvertirFecha();
            
            if(fecha == null){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            
            atracoregistrado.setFecha(fecha);
            exito = atraco.insertar(atracoregistrado);

            if (exito) {
                System.out.println("El atraco se registro con exito");
            } else {
                System.out.println("El atraco no se registro correctamente..."
                                    + "Intenta de nuevo (revisa la matricula "
                                    + "o el codigo)...");
            }

        } while (!exito);

    }
}
