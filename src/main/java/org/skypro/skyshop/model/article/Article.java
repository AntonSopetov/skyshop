package org.skypro.skyshop.model.article;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;
import java.util.UUID;

public class Article implements Searchable {
    private final UUID id;     // Шаг 2
    private final String title;
    private final String text;

    public Article(UUID id, String title, String text) {
        this.id = id;
        this.title = title;
        this.text = text;
    }

    @Override public UUID getId() { return id; }
    @Override @JsonIgnore public String getSearchTerm() { return title + "\n" + text; }
    @Override public String getType() { return "ARTICLE"; }
    @Override public String getName() { return title; }
}
