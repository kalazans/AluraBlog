package com.alura_blog.api.blog.enums;

public enum Estado {
    ATIVO("ativo"),
    INATIVO("inativo");

    Estado(String estado){
        this.estado = estado;
    }
    private String estado;

    public String getEstado() {
        return estado;
    }

}
