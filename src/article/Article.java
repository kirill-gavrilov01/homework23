package article;

import searchable.Searchable;

public class Article implements Searchable, engine.Searchable {
    private final String title;

    public Article(String title) {
        this.title = title;
    }

    @Override
    public String getName() {
        return title;
    }

    @Override
    public boolean matches(String keyword) {
        return Searchable.super.matches(keyword);
    }

    @Override
    public int getNameLength() {
        return engine.Searchable.super.getNameLength();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Article)) return false;
        Article that = (Article) obj;
        return title.equals(that.title);
    }

    @Override
    public int hashCode() {
        return title.hashCode();
    }
}
