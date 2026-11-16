/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Usuario;
import dao.UsuarioDAO;
import java.util.List;
import utilidades.Utilidades;
import static utilidades.Utilidades.leer;

/**
 *
 * @author jimiv
 */
public class AdministracionUsuario {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public void mostrarMenuGeneral() {
        Integer opcion;
        do {
            String menu = """
                            ---- Administración de Usuarios ---
                            1.- Consultar usuario
                            3.- Salir 
                            > """;

            System.out.println(menu);
            opcion = Utilidades.validaicionIntTry(leer);

            switch (opcion) {
                case 1 ->
                    consultarUsuario();
                case 2 ->
                    System.out.println("Saliendo...");
                default ->
                    System.out.println("Error. opción elegida "
                            + "erronea.");
            }
        } while (opcion != 3);
    }// se cierra la función mostrarMenu

    public void menuUsuarioAdministrativo() {
        Integer opcion;
        do {
            String menu = """
                            ---- Tipos de usuario ---
                            1.- Eliminar Usuario
                            2.- Editar Usuario
                            3.- Consultar usuarios
                            4.- Salir 
                            > """;

            System.out.println(menu);
            opcion = Utilidades.validaicionIntTry(leer);

            switch (opcion) {
                case 1 ->
                    eliminarUsuario();
                case 2 ->
                    editarUsuario();
                case 3 ->
                    consultarUsuario();
                case 4 ->
                    System.out.println("Saliendo...");
                default ->
                    System.out.println("Error. opción elegida "
                            + "erronea.");
            }
        } while (opcion != 4);
    }

    public boolean hayUsuarios() {
        List<Usuario> usuarios = usuarioDAO.usuario();
        return usuarios != null && !usuarios.isEmpty();
    }//Se cierra la funcion hayUsuarios.

    public void mostrarUsuarios() {
        List<Usuario> usuarios = usuarioDAO.usuario();

        if (!hayUsuarios()) {
            System.out.println("No hay usuarios registrados...");
            return;
        }

        Integer identificador = 1;
        for (Usuario u : usuarios) {
            System.out.println(String.format("""
                                             %d.-ID del Usuario:%s
                                             nombre de Usuario:%s
                                             Contraseña:%s
                                             Tipo de usuario:%s
                                             """,
                    identificador,
                    u.getIdUsuario(),
                    u.getUsername(),
                    u.getPassword(),
                    u.getTipoUsuario()));
            identificador++;
        }
    }//Se cierra funcion mostrarPuertos();

    public void menuTipo() {
        String menu = """
                        ---- Tipos de usuario ---
                        1.- Usuario administrativo
                        2.- Usuario general
                        > """;

        System.out.println(menu);
    }//Se cierra la función menuTipo();

    public void menuConsulta() {
        String menu = """
                         ---- Tipos de usuario ---
                        1.- Consulta por ID de Usuario
                        2.- Consulta por Nombre de Usuario
                        > """;

        System.out.println(menu);
    }//Se cierra la función menuConsulta();

    public void registrarUsuario() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        // Ingreso de los datos del usuario
        System.out.println("Ingresa el nombre del usuario: ");
        String usuario;

        do {
            usuario = Utilidades.leer.nextLine().trim();
            if(Utilidades.salir(usuario)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }

            if (usuario.isBlank()) {
                System.out.println("Ingresa un nombre de usuario, el espacio no puede quedar vacio...");
            }
        } while (usuario.isBlank());

        System.out.println("Ingrese contraseña: ");
        String contrasena;
        
        do {
            contrasena = Utilidades.leer.nextLine().trim();
            
            if (Utilidades.salir(contrasena)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            if (contrasena.isBlank()) {
                System.out.println("Ingresa una contraseña, el espacio no puede quedar vacio...");
            }
            
        } while (contrasena.isBlank());
        
        contrasena = Utilidades.largoContrasena(contrasena);
        if (contrasena == null){
            return;
        }
        
        System.out.println("Verifique contraseña: ");
        String contrasenaVerificacion;
        do {
            contrasenaVerificacion = Utilidades.leer.nextLine().trim();
            
            if(Utilidades.salir(contrasenaVerificacion)){
                System.out.println("Operación cancelada por el usuario.");
                return;
            }
            if (contrasenaVerificacion.isBlank()) {
                System.out.println("Ingresa una contraseña, el espacio no puede quedar vacio...");
            }
            if (!contrasenaVerificacion.equals(contrasena)) {
                System.out.println("La contraseña ingresada no coincide, intente de nuevo...");
            }
        } while (contrasenaVerificacion.isBlank() || !contrasenaVerificacion.equals(contrasena));

        System.out.println("Seleccione el tipo de usuario: ");
        String tipoUsuario = null;
        Integer opcionUsuario;
        do {
            menuTipo();
            opcionUsuario = Utilidades.validaicionIntTry(leer);
            
            if(opcionUsuario == null){
                return;
            }
            
            switch (opcionUsuario) {
                case 1 ->
                    tipoUsuario = "ADMINISTRATIVO";
                case 2 ->
                    tipoUsuario = "GENERAL";
                default ->
                    System.out.println("Error. Opción elegida errónea ");
            }
        } while (opcionUsuario != 1 && opcionUsuario != 2);

        var usuarionuevo = new Usuario(usuario, contrasena, tipoUsuario);
        boolean exito = usuarioDAO.insertar(usuarionuevo);
        
        if (exito) {
            System.out.println("Registro exitoso...");
        } else {
            System.out.println("Error en el registro...");
        }

        System.out.println("Tu Usuario queda registrado asi: ");
        System.out.println(String.format("""
                                        -ID Usuario:%s
                                        -Nombre de Usuario:%s
                                        -Contraseña:%s
                                        -Tipo de Usuario:%s
                                        """,
                                        usuarionuevo.getIdUsuario(),
                                        usuarionuevo.getUsername(),
                                        usuarionuevo.getPassword(),
                                        usuarionuevo.getTipoUsuario()));

        // Preguntar si desea editar justo después de registrar
        if (Utilidades.editarDatos()) {
            editarUsuario();
        }
    }
//Se cierra en metodo registrarUsuario

    public String iniciarSesion() {
        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return null;
        }
        System.out.println("Ingrese Usuario:");
        String usuario;
        do {
            usuario = Utilidades.leer.nextLine().trim();
            
            if (Utilidades.salir(usuario)){
                System.out.println("Operación cancelada por el usuario.");
                return null;
            }
            if (usuario.isBlank()) {
                System.out.println("Ingrese un usuario, el espacio"
                        + " no puede quedar vacio...");
            }
        } while (usuario.isBlank());
        System.out.println("Ingrese Contraseña:");
        String contrasena;
        do {
            contrasena = Utilidades.leer.nextLine().trim();
            
            if(Utilidades.salir(contrasena)){
                System.out.println("Operación cancelada por el usuario.");
                return null;
            }
            if (contrasena.isBlank()) {
                System.out.println("Ingresa una contraseña, el espacio"
                        + " no puede quedar vacio...");
            }
        } while (contrasena.isBlank());
        List<Usuario> usuarios = usuarioDAO.usuario();

        for (Usuario u : usuarios) {
            if (u.getUsername().equals(usuario)
                    && u.getPassword().equals(contrasena)) {

                System.out.println("Bienvenido " + u.getUsername());
                if (u.getTipoUsuario().equals("ADMINISTRATIVO")) {
                    return "ADMINISTRATIVO";
                } else {
                    return "GENERAL";
                }
            }
        }

        System.out.println("Usuario o contraseña incorrectos");
        return null;

    } //Se cierra el método iniciarSesión

    public void editarUsuario() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        if (!hayUsuarios()) {
            System.out.println("No hay usuarios registrados...");
            return;
        }

        mostrarUsuarios();
        List<Usuario> usuarios = usuarioDAO.usuario();
        Integer id;
        boolean bandera;
        do {
            bandera = false;
            System.out.println("Ingresa el indice del usuario a editar: ");
            id = Utilidades.validaicionIntTry(leer);
            
            if (id == null){
                return;
            }
            id--;

            if (id < 0 || id >= usuarios.size()) {
                System.out.println("Identificador no valido...");
                System.out.println("Intente de nuevo...");
                bandera = true;
            }

        } while (bandera);

        Usuario editable = usuarios.get(id);
        String valor;
        System.out.println("Introduce los nuevos datos del usuario: ");
        System.out.println("Si no deseas cambiar alguno de los datos, "
                + "solo da Enter...");

        System.out.print(String.format("Nombre de Usuario: %s, cambiar por: ",
                editable.getUsername()));
        valor = Utilidades.leer.nextLine().trim();
        
        if (Utilidades.salir(valor)){
            System.out.println("Operación cancelada por el usuario.");
                return;
        }
        
        if (valor != null && !valor.isEmpty()) {
            editable.setUsername(valor);
        }

        System.out.print(String.format("Contraseña: %s, cambiar por: ",
                editable.getPassword()));
        valor = Utilidades.leer.nextLine().trim();
        
        if(Utilidades.salir(valor)){
            System.out.println("Operación cancelada por el usuario.");
            return;
        }
        if (valor != null && !valor.isEmpty()) {
            valor = Utilidades.largoContrasena(valor);
            if(valor == null){
                return;
            }
            editable.setPassword(valor);
        }

        Integer opc;
        do {

            System.out.print(String.format("Tipo de Usuario: %s, cambiar por: ",
                    editable.getTipoUsuario()));
            menuTipo();
            opc = Utilidades.validaicionIntTry(leer);
            
            if(opc == null){
                return;
            }

            switch (opc) {
                case 1 ->
                    editable.setTipoUsuario("ADMINISTRATIVO");
                case 2 ->
                    editable.setTipoUsuario("GENERAL");
                default ->
                    System.out.println("Error. Opción elegida erronea ");
            }
        } while (opc != 1 && opc != 2);
        
        boolean actualizado = usuarioDAO.actualizar(editable);
        
        if (actualizado) {
            System.out.println("Usuario actualizado con exito...");
        } else {
            System.out.println("Error al editar usuario...");
        }
    } //Se cierra la funcion editar Usuario     

    public void eliminarUsuario() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        if (!hayUsuarios()) {
            System.out.println("No hay usuarios registrados...");
            return;
        }

        mostrarUsuarios();
        List<Usuario> usuarios = usuarioDAO.usuario();
        Integer id;
        boolean bandera;
        do {
            bandera = false;
            System.out.println("Ingresa el indice del usuario a eliminar ");
            id = Utilidades.validaicionIntTry(leer);
            if (id == null){
                return;
            }
            
            id--;

            if (id < 0 || id >= usuarios.size()) {
                System.out.println("Identificador no valido...");
                System.out.println("Intente de nuevo...");
                bandera = true;
            }

        } while (bandera);
        Usuario aeliminar = usuarios.get(id);
        boolean borrado = usuarioDAO.eliminar(aeliminar.getIdUsuario());
        if (borrado) {
            System.out.println("Usuario eliminado con exito...");
        } else {
            System.out.println("Error en la eliminacion...");
        }

        System.out.println("El usuario se ha eliminado correctamente...");
    }//Se cierra la funcion eliminarUsuario();

    public void consultarUsuario() {

        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }

        if (!hayUsuarios()) {
            System.out.println("No hay usuarios registrados...");
            return;
        }
        Integer opcion;
        do {
            menuConsulta();
            opcion = Utilidades.validaicionIntTry(leer);
            
            if(opcion == null){
                return;
            }

            switch (opcion) {
                case 1 ->
                    busquedaPorId();
                case 2 ->
                    busquedaPorUsuario();
                default ->
                    System.out.println("Error. Opción elegida erronea ");
            }
        } while (opcion != 1 && opcion != 2);
    }//Se cierra funcion consultarUsuario

    public void busquedaPorId() {
        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }
        String id;
        System.out.println("Ingresa el ID del usuario a consultar: ");
        id = Utilidades.leer.nextLine();
        
        if(Utilidades.salir(id)){
            System.out.println("Operación cancelada por el usuario.");
            return;
        }
        
        Usuario imprimible = usuarioDAO.buscarPorId(id);

        if (imprimible == null) {
            System.out.println("El id no se encuentra, ingresalo"
                    + " de nuevo...");
        }

        if (imprimible != null) {
            System.out.println(String.format("""
                                                -ID de usario:%s
                                                -Nombre de Usuario:%s
                                                -Contraseña:%s
                                                -Tipo de Usuario:%s
                                         
                                                """,
                    imprimible.getIdUsuario(),
                    imprimible.getUsername(),
                    imprimible.getPassword(),
                    imprimible.getTipoUsuario()));
        } else {
            System.out.println("¡ADVERTENCIA NO EXISTE EL USUARIO "
                    + "SOLICITADO!!!");
        }

    }//Se cierra la funcion busquedaPorId();

    public void busquedaPorUsuario() {
        if (Utilidades.abortarFuncion(leer)) {
            System.out.println("Saliendo...");
            return;
        }
        String usuario;

        System.out.println("Ingresa el nombre de usuario a consultar: ");
        usuario = Utilidades.leer.nextLine();
        
        if(Utilidades.salir(usuario)){
            System.out.println("Operación cancelada por el usuario.");
            return;
        }
        Usuario imprimible = usuarioDAO.buscarPorUsuario(usuario);

        if (imprimible == null) {
            System.out.println("El usuario no se encuentra, ingresalo"
                    + " de nuevo...");
        }

        if (imprimible != null) {
            System.out.println(String.format("""
                                                -ID de usario:%s
                                                -Nombre de Usuario:%s
                                                -Contraseña:%s
                                                -Tipo de Usuario:%s
                                         
                                                """,
                    imprimible.getIdUsuario(),
                    imprimible.getUsername(),
                    imprimible.getPassword(),
                    imprimible.getTipoUsuario()));
        } else {
            System.out.println("¡ADVERTENCIA NO EXISTE EL USUARIO "
                    + "SOLICITADO!!!");
        }

    }//Se cierra la funcion buscarPorUsuario();

}
