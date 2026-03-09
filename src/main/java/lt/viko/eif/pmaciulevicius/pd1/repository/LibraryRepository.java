package lt.viko.eif.pmaciulevicius.pd1.repository;

import lt.viko.eif.pmaciulevicius.pd1.model.Library;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository sąsaja skirta darbui su Library objektais duomenų bazėje.
 *
 * Naudojant šią sąsają galima atlikti pagrindines operacijas
 * su bibliotekomis, tokias kaip saugojimas, paieška, atnaujinimas
 * ir ištrynimas iš duomenų bazės.
 */
public interface LibraryRepository extends JpaRepository<Library, Long> {
}