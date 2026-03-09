package lt.viko.eif.pmaciulevicius.pd1.model;

import java.util.List;

import jakarta.persistence.*;
import jakarta.xml.bind.annotation.*;

/**
 * Klasė apibrėžia bibliotekos objektą.
 *
 * Šis objektas naudojamas saugoti bibliotekos informaciją,
 * tokią kaip pavadinimas, įkūrimo metai, kategorija,
 * įvertinimas bei bibliotekai priklausančių knygų sąrašas.
 */
@Entity
@Table(name = "libraries")
@XmlRootElement(name = "library")
@XmlAccessorType(XmlAccessType.FIELD)
public class Library {

    /** Bibliotekos identifikatorius duomenų bazėje. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Bibliotekos pavadinimas. */
    private String name;

    /** Metai, kada biblioteka buvo įkurta. */
    private int establishedYear;

    /** Bibliotekos įvertinimas. */
    private float rating;

    /** Nurodo ar biblioteka šiuo metu veikia. */
    private boolean open;

    /** Bibliotekos kategorija. */
    private char category;

    /** Bibliotekai priklausančių knygų sąrašas. */
    @OneToMany(mappedBy = "library", cascade = CascadeType.ALL)
    @XmlElementWrapper(name = "books")
    @XmlElement(name = "book")
    private List<Book> books;

    /**
     * Sukuria naują Library objektą.
     */
    public Library() {
    }

    /**
     * Grąžina bibliotekos identifikatorių.
     *
     * @return bibliotekos identifikatorius
     */
    public Long getId() {
        return id;
    }

    /**
     * Nustato bibliotekos identifikatorių.
     *
     * @param id bibliotekos identifikatorius
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Grąžina bibliotekos pavadinimą.
     *
     * @return bibliotekos pavadinimas
     */
    public String getName() {
        return name;
    }

    /**
     * Nustato bibliotekos pavadinimą.
     *
     * @param name bibliotekos pavadinimas
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Grąžina bibliotekos įkūrimo metus.
     *
     * @return bibliotekos įkūrimo metai
     */
    public int getEstablishedYear() {
        return establishedYear;
    }

    /**
     * Nustato bibliotekos įkūrimo metus.
     *
     * @param establishedYear bibliotekos įkūrimo metai
     */
    public void setEstablishedYear(int establishedYear) {
        this.establishedYear = establishedYear;
    }

    /**
     * Grąžina bibliotekos įvertinimą.
     *
     * @return bibliotekos įvertinimas
     */
    public float getRating() {
        return rating;
    }

    /**
     * Nustato bibliotekos įvertinimą.
     *
     * @param rating bibliotekos įvertinimas
     */
    public void setRating(float rating) {
        this.rating = rating;
    }

    /**
     * Patikrina ar biblioteka yra atidaryta.
     *
     * @return true jei biblioteka veikia, false jei uždaryta
     */
    public boolean isOpen() {
        return open;
    }

    /**
     * Nustato bibliotekos veikimo būseną.
     *
     * @param open bibliotekos veikimo būsena
     */
    public void setOpen(boolean open) {
        this.open = open;
    }

    /**
     * Grąžina bibliotekos kategoriją.
     *
     * @return bibliotekos kategorija
     */
    public char getCategory() {
        return category;
    }

    /**
     * Nustato bibliotekos kategoriją.
     *
     * @param category bibliotekos kategorija
     */
    public void setCategory(char category) {
        this.category = category;
    }

    /**
     * Grąžina bibliotekai priklausančių knygų sąrašą.
     *
     * @return knygų sąrašas
     */
    public List<Book> getBooks() {
        return books;
    }

    /**
     * Nustato bibliotekai priklausančių knygų sąrašą.
     *
     * @param books knygų sąrašas
     */
    public void setBooks(List<Book> books) {
        this.books = books;
    }
}