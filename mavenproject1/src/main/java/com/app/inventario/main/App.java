package com.app.inventario.main;

import com.app.inventario.modelo.Equipo;
import com.app.inventario.servicio.Inventarios;
import java.util.List;

public class App {

    public static void main(String[] args) {
        Inventarios dao = new Inventarios();

        System.out.println("--- Iniciando Proceso CRUD con ORM ---");

        // 1. CREAR
        Equipo nuevo = new Equipo();
        nuevo.setNombre("Servidor PowerEdge");
        nuevo.setMarca("Dell");
        nuevo.setSerial("DELL-998877");
        nuevo.setEstado("Operativo");
        dao.crear(nuevo);
        System.out.println("1. Equipo creado exitosamente.");

        // 2. LEER Y LISTAR
        List<Equipo> lista = dao.listarTodo();
        System.out.println("2. Equipos en Inventario:");
        for (Equipo e : lista) {
            System.out.println(e);
        }

        // 3. ACTUALIZAR
        if (!lista.isEmpty()) {
            Equipo aEditar = lista.get(0);
            aEditar.setEstado("En Reparación");
            dao.actualizar(aEditar);
            System.out.println("3. Estado actualizado a 'En Reparación'.");
        }

        System.out.println("--- Proceso Finalizado ---");
    }
}