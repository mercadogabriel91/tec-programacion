package casoPractico;

import java.util.Collection;
import java.util.Optional;

public class Buscador<T extends Identificable<K>, K> {

    // busca un elemento por ID usando comodín <? extends T>
    public Optional<T> buscar(Collection<? extends T> coleccion, K id) {
        for (T elemento : coleccion) {
            if (elemento.getID().equals(id)) {
                return Optional.of(elemento);
            }
        }
        return Optional.empty();
    }

    // método genérico estático: demuestra genéricos a nivel de método + comodines
    public static <E extends Identificable<I>, I> Optional<E> buscarPorId(
            Collection<? extends E> coleccion, I id) {
        for (E elemento : coleccion) {
            if (elemento.getID().equals(id)) {
                return Optional.of(elemento);
            }
        }
        return Optional.empty();
    }
}
