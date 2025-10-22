import Services.dao.MyDao;
import Services.interfaces.ICRUD;
import entities.Autor;

import java.util.List;

public class main {
    public static final ICRUD dao = new MyDao();

    public static void insertarAutor(){
        Autor a = new Autor();
        a.setNombre("Gabriel Garcia Marquez");
        a.setNacionalidad("Colombiano");
        dao.insert(a);


        Autor r = new Autor();
        r.setNombre("Isabel Allende");
        r.setNacionalidad("Chilena");
        dao.insert(r);
    }

    public static void listarAutores(){
        System.out.println("Lista de Autores:");
        List<Autor> autores = dao.getAll("autores.ALL", Autor.class);
        autores.forEach(autor -> System.out.println(autor.getNombre()));
    }

    public static void editarAutor(){
        Autor a = new Autor();
        a = dao.findById(1, Autor.class);
        a.setNacionalidad("Colombiano - Editado");
        dao.update(a);
    }

    public static void eliminarAutor(int id){
        Autor a = new Autor();
        a = dao.findById(id, Autor.class);
        dao.delete(a);
    }

    public static void main(String[] args) {
        insertarAutor();
        listarAutores();
        editarAutor();
        listarAutores();
        eliminarAutor(2);
        listarAutores();
    }
}
