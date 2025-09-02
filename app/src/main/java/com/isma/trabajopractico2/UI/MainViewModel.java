package com.isma.trabajopractico2.UI;

import android.app.Application;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.isma.trabajopractico2.Model.Libro;
import com.isma.trabajopractico2.R;

import java.util.ArrayList;
import java.util.List;

public class MainViewModel extends AndroidViewModel {
    private final List<Libro> libros;

    private MutableLiveData<String> vacio = new MutableLiveData<>();
    private MutableLiveData<Libro> libroSeleccionado = new MutableLiveData<>();

    public MainViewModel(@NonNull Application application) {
        super(application);
        libros = new ArrayList<>();

        // 📚 Precargamos algunos libros
        libros.add(new Libro("Harry Potter", "J.K. Rowling", 1997, "Fantasía", "Una saga de fantasía que sigue las aventuras de Harry Potter, un joven mago que descubre su destino en el Colegio Hogwarts de Magia y Hechicería. A lo largo de siete libros, Harry enfrenta al malvado Lord Voldemort, mientras explora la amistad, el amor, la pérdida y el poder de la elección. La serie mezcla magia, mitología y crecimiento personal, convirtiéndose en un fenómeno cultural global", R.drawable.harrypotter));
        libros.add(new Libro("El Señor de los Anillos", "J.R.R. Tolkien", 1954, "Fantasía", "Una epopeya de fantasía ambientada en la Tierra Media, donde el hobbit Frodo Bolsón debe destruir el Anillo Único, creado por el Señor Oscuro Sauron para dominar el mundo. Acompañado por una comunidad diversa, Frodo emprende un viaje que explora el heroísmo, la corrupción del poder y la lucha entre el bien y el mal. Es una obra monumental que dio forma al género de fantasía moderna",R.drawable.senioranillos));
        libros.add(new Libro("1984", "George Orwell", 1949, "Ciencia Ficción","Una novela distópica que retrata un futuro totalitario donde el Estado controla cada aspecto de la vida, incluso los pensamientos. Winston Smith, el protagonista, trabaja manipulando la historia en el Ministerio de la Verdad, pero empieza a cuestionar el sistema. La obra introduce conceptos como el Gran Hermano, la neolengua y la policía del pensamiento, y es una crítica feroz a la manipulación ideológica y la pérdida de libertad",R.drawable.mil));
        libros.add(new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "Realismo Mágico","Una obra maestra del realismo mágico que narra la historia de la familia Buendía a lo largo de siete generaciones en el mítico pueblo de Macondo. La novela explora la soledad, el tiempo cíclico, el destino y la historia latinoamericana, con elementos fantásticos que se entrelazan con lo cotidiano. Es considerada una de las cumbres de la literatura hispanoamericana",R.drawable.cienanios));
    }

    // 🔹 Getter para que la Activity observe este LiveData
    public LiveData<Libro> getLibroSeleccionado() {
        return libroSeleccionado;
    }

    public LiveData<String>  getVacio(){
        return vacio;
    }

    // 🔹 Buscar libro en la lista
    public void buscarLibro(String titulo) {
        for (Libro libro : libros) {
            if (libro.getTitulo().equalsIgnoreCase(titulo.trim())) {
                libroSeleccionado.setValue(libro);// ✅ seteamos el objeto completo
            }
        }
        if (libroSeleccionado.getValue() == null){
            vacio.setValue("El libro buscado no se encuentra en la lista");
        }
    }
}