/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Especie;
import clases.ZonaPesquera;
import dao.ZonaPesqueraDAO;
import utilidades.Utilidades;
import java.util.ArrayList;
import java.util.List;
import static utilidades.Utilidades.leer;

/**
 *
 * @author jimiv
 */
public class AdministracionZonaPesquera {

    private final ZonaPesqueraDAO zonaPesqueraDAO = new ZonaPesqueraDAO();

    public void mostrarMenu() {
        Integer opcion;
        do {
            String menu = """
                            ---- Administración de la Zona Pesquera ---
                            1.- Registrar Zona Pesquera
                            2.- Editar Zona Pesquera
                            3.- Eliminar Zona Pesquera
                            4.- Consultar Zona Pesquera
                            5.- Salir 
                            > """;

            System.out.println(menu);
            opcion = Utilidades.validaicionIntTry(leer);

            switch (opcion) {
                case 1 ->
                    registrarZona();
                case 2 ->
                    edicionZona();
                case 3 ->
                    eliminarZona();
                case 4 ->
                    consultarZona();
                case 5 ->
                    System.out.println("Saliendo...");
                default ->
                    System.out.println("Error. opción elegida erronea.");
            }
        } while (opcion != 5);
    }// Se cierra función mostrarMenú

    public void mostrarMenuGeneral() {
        Integer opcion;
        do {
            String menu = """
                      ---- Administración de la Zona Pesquera ---
                      1.- Consultar Zona Pesquera
                      2.- Salir 
                      > """;

            System.out.println(menu);
            opcion = Utilidades.validaicionIntTry(leer);

            switch (opcion) {
                case 1 ->
                    consultarZona();
                case 2 ->
                    System.out.println("Saliendo...");
                default ->
                    System.out.println("Error. opción elegida erronea.");
            }
        } while (opcion != 5);
    }// Se cierra función mostrarMenú

    public boolean hayRegistros() {
        List zonasPesqueras = zonaPesqueraDAO.zonaPesquera();

        return zonasPesqueras != null && !zonasPesqueras.isEmpty();
    }//Se cierra función hayRegistros

    public void mostrarRegistrosZonas() {

        if (!hayRegistros()) {
            System.out.println("No hay registros de zonas en el sistema");
            return;
        }

        System.out.println("Zonas registradas: ");

        int identificador = 1;
        for (ZonaPesquera c : zonaPesqueraDAO.zonaPesquera()) {
            System.out.println(String.format("""
                                            %d.- 
                                            Clave de geolocalizaci\u00f3n: %s
                                            Latitud: %.2f 
                                            Longitud: %.2f 
                                            Radio: %.2f
                                            Especies: %s """,
                                            identificador,
                                            c.getClaveGeolocalizacion(),
                                            c.getLatitud(),
                                            c.getLongitud(),
                                            c.getRadioKm(),
                                            c.getEspecies()));
            identificador++;
        }
        System.out.println("...");
    }

    public void registrarZona() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        boolean exito;
        do {
            ArrayList<Especie> especies = new ArrayList();
            boolean bandLatitud = false;
            boolean bandLongitud = false;

            System.out.println("Introduce los datos de la Zona Pesquera: ");

            //lectura de latitud
            Double latitud;
            do {
                System.out.println("Ingrese latitud (90° - -90°) "
                        + "utilice unicamente números: ");

                latitud = Utilidades.validacionDoubleLatitudLongitud(leer);
                
                if (latitud == -91.0){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }

                if ((latitud > 90) || (latitud < -90)) {
                    System.out.println("Error. Valor invalido intente"
                                        + " de nuevo");
                } else {
                    bandLatitud = true;

                }
            } while (!bandLatitud);

            //lectura de longitud
            Double longitud;
            do {
                System.out.println("Ingrese longitud (180° - -180°) utilice "
                        + "unicamente números: ");
                longitud = Utilidades.validacionDoubleLatitudLongitud(leer);
                
                if (longitud == -181.0){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }

                if ((longitud > 180) || (longitud < -180)) {
                    System.out.println("Error. Valor invalido intente de"
                                        + " nuevo");
                } else {
                    bandLongitud = true;
                }

            } while (!bandLongitud);

            //lectura del radio 
            System.out.println("Ingrese el radio de la zona en Kilometros: ");
            Double radioKm = Utilidades.validacionDoubleTry(leer);
            
            if( radioKm == null){
                return;
            }

            Integer contador = 1;
            System.out.println("Ingrese especies que habitan la zona pesquera "
                    + "(Deje un salto de linea para terminar): ");
            String especimen;

            do {
                System.out.print(contador++ + ".-");
                especimen = Utilidades.leer.nextLine();
                
                if(Utilidades.salir(especimen)){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }
                if (!especimen.isBlank()) {
                    especies.add(new Especie(especimen));

                }
            } while (!especimen.isBlank());

            ZonaPesquera zona = new ZonaPesquera(latitud, longitud, radioKm,
                                                especies);
            exito = zonaPesqueraDAO.insertar(zona);

            if (exito) {
                System.out.println("Tu zona pesquera queda registrado asi: ");
                System.out.println(String.format("""
                                        -Clave de geolocalizacion de la zona:%s
                                        -Latitud de la zona: %s
                                        -longitud de la zona: %s
                                        -Radio (Km) de la zona: %s                                         
                                        """,
                                        zona.getClaveGeolocalizacion(),
                                        zona.getLatitud(),
                                        zona.getLongitud(),
                                        zona.getRadioKm()
                ));

                System.out.println("Especies de la zona: ");
                for (Especie e : zona.getEspecies()) {
                    System.out.println(String.format("""
                                                  Nombre de especie:%s
                                                  """,
                            e.getNombreEspeciePez()));
                }

                if (Utilidades.editarDatos()) {
                    edicionZona();
                }
                System.out.println("Zona ingresada con exito...");

            } else {
                System.out.println("Error en el ingreso de la zona..");
            }

        } while (!exito);

    }//Se cierra funcion registrarZona

    public void edicionZona() {

        if (!hayRegistros()) {
            System.out.println("No hay zonas pesqueras registradas en el "
                                + "sistema");
            return;
        }

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        boolean actualizado;//?
        do {
            Integer id;
            mostrarRegistrosZonas();
            List<ZonaPesquera> zonas = zonaPesqueraDAO.zonaPesquera();
            boolean bandera;
            //aqui habia un return pero no debe terminar, debe volver a pedir no?
            do {
                bandera = false;
                System.out.println("Ingrese identificador de la zona a "
                                    + "modificar: ");
                id = Utilidades.validaicionIntTry(leer);
                
                if (id == null){
                    return;
                }
                    
                id--;

                if (id < 0 || id >= zonaPesqueraDAO.zonaPesquera().size()) {
                    System.out.println("Identificador no valido...");
                    System.out.println("Intenta de nuevo...");
                    bandera = true;
                }
            } while (bandera);

            //PORQUE NO SE VE LA INDENTACION
            ZonaPesquera editar = zonas.get(id);
            String entrada;
            boolean bandLatitud;
            boolean bandLongitud;

            System.out.println("Introduce los nuevos datos de la zona "
                                + "pesquera: ");
            System.out.println("Si no deseas cambiar alguno de los datos, "
                                + "solo da Enter...");

            System.out.println(editar.getClaveGeolocalizacion());

            do {
                bandLatitud = false;
                System.out.println(String.format("Latitud: %.2f, Cambiar por "
                        + "(90 a -90): ",
                        editar.getLatitud()));
                Double valor = Utilidades.validacionDoubleLatitudLongitud(leer);
                
                if(valor == -91.0){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }

                if (valor != -1.0) {

                    if (valor >= -90 && valor <= 90) {
                        editar.setLatitud(valor);
                        bandLatitud = false;
                    } else {
                        System.out.println("Latitud inválida, intenta de "
                                            + "nuevo...");
                        bandLatitud = true;
                    }
                }

            } while (bandLatitud);

            do {
                bandLongitud = false;
                System.out.println(String.format("Longitud: %.2f, Cambiar por"
                        + " (180 a -180): ",
                        editar.getLongitud()));
                Double valor = Utilidades.validacionDoubleLatitudLongitud(leer);
                
                if(valor == -181.0){ 
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }

                if (valor != -1.0) {

                    if (valor >= -180 && valor <= 180) {
                        editar.setLongitud(valor);
                        bandLongitud = false;
                    } else {
                        System.out.println("Longitud inválida");
                        bandLongitud = true;
                    }
                }

            } while (bandLongitud);

            boolean band = false;
            do {
                System.out.println(String.format("Radio: %.2f, Cambiar por "
                                                + "(Km): ",
                        editar.getRadioKm()));
                entrada = Utilidades.leer.nextLine();
                
                if(Utilidades.salir(entrada)){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }
                
                if (entrada.isBlank()) {
                    break;
                }
                Double valor = Double.valueOf(entrada);
                if (valor > 0) {
                    editar.setRadioKm(valor);
                    band = true;
                } else {
                    System.out.println("Valor de radio invalido");
                }
            } while (!band);

            ArrayList<Especie> especies = new ArrayList();
            System.out.println(String.format("Especies: %s, Cambiar por: ",
                    editar.getEspecies()));

            do {
                entrada = Utilidades.leer.nextLine();
                
                if(Utilidades.salir(entrada)){
                    System.out.println("Operación cancelada por el usuario.");
                    return;
                }
                
                if (!entrada.isBlank()) {
                    especies.add(new Especie(entrada));
                    editar.setEspecies(especies);
                }

            } while (!entrada.isBlank());

            actualizado = zonaPesqueraDAO.actualizar(editar);
            if (actualizado) {
                System.out.println("Zona actualizada con exito...");
            } else {
                System.out.println("Error al actualizar la zona..."
                        + "Intenta de nuevo...");
            }
        } while (!actualizado);
    }

    //aqui agregué que si mete una incorrecta o no existe le diga y no
    //solo lo saque con un "no se encontró"
    public void consultarZona() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        if (!hayRegistros()) {
            System.out.println("No hay zonas pesqueras registradas en el "
                    + "sistema");
            return;
        }

        String idAbuscar;
        ZonaPesquera imprimible;
        boolean bandera;

        do {
            imprimible = null;
            bandera = false;
            System.out.println("Ingrese la clave de geolocalización de la zona "
                    + "pesquera a buscar: ");
            idAbuscar = Utilidades.leer.nextLine();
            
            if(Utilidades.salir(idAbuscar)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }

            for (ZonaPesquera zona : zonaPesqueraDAO.zonaPesquera()) {

                if (zona.getClaveGeolocalizacion().equalsIgnoreCase(idAbuscar)) {
                    imprimible = zona;
                    break;
                }
            }

            if (imprimible == null) {
                bandera = true;
                System.out.println("La clave de geolocalizacion no se "
                        + " encuentra / es invalida  ingresala de nuevo...");
            }

        } while (bandera);

        if (imprimible != null) {
            System.out.println(String.format("""
                                        -Clave de geolocalizacion de la zona:%s
                                        -Latitud de la zona: %s
                                        -longitud de la zona: %s
                                        -Radio (Km) de la zona: %s                                         
                                        """,
                                        imprimible.getClaveGeolocalizacion(),
                                        imprimible.getLatitud(),
                                        imprimible.getLongitud(),
                                        imprimible.getRadioKm()
            ));

            System.out.println("Especies de la zona: ");
            for (Especie e : imprimible.getEspecies()) {
                System.out.println(String.format("""
                                                 Nombre de especie:%s
                                                 """,
                        e.getNombreEspeciePez()));
            }

        }

    }//Se cierra la función consultarZona()

    //aqui tambien si mete un id que no esté que no lo saque
    //solo que se lo vuelva a pedir porque ps no esta bien que lo saque nada mas
    //pero también necesita que si se metió a la opcion por accidente lo regrese
    public void eliminarZona() {

        if (!hayRegistros()) {
            System.out.println("No hay zonas pesqueras registradas en el "
                    + "sistema");
            return;
        }

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        Integer id = 0;
        mostrarRegistrosZonas();
        boolean bandera;
        boolean borrado;
        do {
            List<ZonaPesquera> zonasPesqueras = zonaPesqueraDAO.zonaPesquera();
            mostrarRegistrosZonas();
            do {
                bandera = false;
                System.out.println("Ingrese identificador de la zona a "
                                    + "eliminar: ");
                id = Utilidades.validaicionIntTry(leer);
                
                if (id == null){
                    return;
                }
                 
                id--;

                if (id < 0 || id >= zonasPesqueras.size()) {
                    System.out.println("Identificador no valido...");
                    System.out.println("Intente de nuevo...");
                    bandera = true;
                }
            } while (bandera);

            ZonaPesquera aeliminar = zonasPesqueras.get(id);
            borrado = zonaPesqueraDAO.eliminar(aeliminar.getClaveGeolocalizacion());
            if (borrado) {
                System.out.println("La zona se eliminó exitosamente");
            } else {
                System.out.println("La zona no se pudo eliminar..."
                        + "Intenta de nuevo...");
            }

        } while (!borrado);

        System.out.println("Elemento eliminado de manera correcta...");
    }
}
