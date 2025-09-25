package br.com.engjaconi.tech_store_api.model.entities;

import java.io.Serial;
import java.io.Serializable;
import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "BOOKS")
public class Book implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer id;
    @Column(name = "GOOGLE_BOOK_ID", nullable = false, length = 255, unique = true)
    private String googleBookId;
    @Column(name = "TITLE", nullable = false, length = 500)
    private String title;
    @Column(name = "AUTHORS", nullable = false, length = 500)
    private String authors;
    @Column(name = "PUBLISHER", nullable = false, length = 255)
    private String publisher;
    @Column(name = "PUBLISHED_DATE", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date publishedDate;
    @Column(name = "DESCRIPTION", nullable = false, length = 4000)
    private String description;
    @Column(name = "PAGE_COUNT", nullable = false)
    private Integer pageCount;
    @Column(name = "THUMBNAIL", nullable = false, length = 1000)
    private String thumbnail;
    @Column(name = "SMALL_THUMBNAIL", nullable = false, length = 1000)
    private String smallThumbnail;

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getGoogleBookId() {
        return googleBookId;
    }
    public void setGoogleBookId(String googleBookId) {
        this.googleBookId = googleBookId;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthors() {
        return authors;
    }
    public void setAuthors(String authors) {
        this.authors = authors;
    }
    public String getPublisher() {
        return publisher;
    }
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
    public Date getPublishedDate() {
        return publishedDate;
    }
    public void setPublishedDate(Date publishedDate) {
        this.publishedDate = publishedDate;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public Integer getPageCount() {
        return pageCount;
    }
    public void setPageCount(Integer pageCount) {
        this.pageCount = pageCount;
    }
    public String getThumbnail() {
        return thumbnail;
    }
    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }
    public String getSmallThumbnail() {
        return smallThumbnail;
    }
    public void setSmallThumbnail(String smallThumbnail) {
        this.smallThumbnail = smallThumbnail;
    }
}
    