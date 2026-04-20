package com.app.inventario.servicio;

import com.app.inventario.modelo.Equipo;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Inventarios {

    // Creamos la fábrica de conexiones usando el nombre exacto que pusimos en el persistence.xml
    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("InventarioPU");

    /**
     * CREATE: Guarda un nuevo equipo en la base de datos.
     */
    public void crear(Equipo equipo) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(equipo); // Hibernate genera el INSERT automáticamente
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    /**
     * READ: Busca un equipo por su ID.
     */
    public Equipo leer(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Equipo.class, id); // Hibernate genera el SELECT
        } finally {
            em.close();
        }
    }

    /**
     * READ: Obtiene todos los equipos registrados.
     */
    public List<Equipo> listarTodo() {
        EntityManager em = emf.createEntityManager();
        try {
            // Usamos JPQL (Consultas sobre objetos, no sobre tablas)
            return em.createQuery("SELECT e FROM Equipo e", Equipo.class).getResultList();
        } finally {
            em.close();
        }
    }

    /**
     * UPDATE: Actualiza la información de un equipo existente.
     */
    public void actualizar(Equipo equipo) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(equipo); // Hibernate genera el UPDATE
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    /**
     * DELETE: Elimina un equipo por su ID.
     */
    public void eliminar(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Equipo e = em.find(Equipo.class, id);
            if (e != null) {
                em.remove(e); // Hibernate genera el DELETE
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}