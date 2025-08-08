package com.alura_blog.api.blog.enums;

public enum Categoria {
    EXATAS("exatas"),
    HUMANAS("humanas");
    Categoria(String categoria){
        this.categoria = categoria;
    }
    private String categoria;

    public String getCategoria() {
        return categoria;
    }

}
