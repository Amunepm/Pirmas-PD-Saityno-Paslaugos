package lt.viko.eif.pmaciulevicius.pd1.model;

import jakarta.persistence.*;
import jakarta.xml.bind.annotation.*;

/**
 * Klasė apibrėžia knygos objektą.
 *
 * Šis objektas naudojamas saugoti informaciją apie knygą,
 * tokią kaip pavadinimas, autorius, puslapių skaičius
 * ir biblioteką, kuriai ši knyga priklauso.
 */
@Entity
@Table(name = "books")
@XmlAccessorType(XmlAccessType.FIELD)
public class Book {

    /** Knygos identifikatorius duomenų bazėje. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Knygos pavadinimas. */
    private String title;

    /** Knygos autorius. */
    private String author;

    /** Knygos puslapių skaičius. */
    private int pages;

    /** Biblioteka, kuriai priklauso ši knyga. */
    @ManyToOne
    @JoinColumn(name = "library_id")
    @XmlTransient
    private Library library;

    /**
     * Sukuria naują Book objektą.
     */
    public Book() {
    }

    /**
     * Grąžina knygos identifikatorių.
     *
     * @return knygos identifikatorius
     */
    public Long getId() {
        return id;
    }

    /**
     * Nustato knygos identifikatorių.
     *
     * @param id knygos identifikatorius
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Grąžina biblioteką, kuriai priklauso ši knyga.
     *
     * @return biblioteka
     */
    public Library getLibrary() {
        return library;
    }

    /**
     * Nustato biblioteką, kuriai priklauso ši knyga.
     *
     * @param library biblioteka
     */
    public void setLibrary(Library library) {
        this.library = library;
    }

    /**
     * Grąžina knygos autorių.
     *
     * @return knygos autorius
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Nustato knygos autorių.
     *
     * @param author knygos autorius
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Grąžina knygos pavadinimą.
     *
     * @return knygos pavadinimas
     */
    public String getTitle() {
        return title;
    }

    /**
     * Nustato knygos pavadinimą.
     *
     * @param title knygos pavadinimas
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Grąžina knygos puslapių skaičių.
     *
     * @return puslapių skaičius
     */
    public int getPages() {
        return pages;
    }

    /**
     * Nustato knygos puslapių skaičių.
     *
     * @param pages puslapių skaičius
     */
    public void setPages(int pages) {
        this.pages = pages;
    }
}