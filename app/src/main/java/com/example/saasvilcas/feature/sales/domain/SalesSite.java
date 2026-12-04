package com.example.saasvilcas.feature.sales.domain;

import java.util.List;

public final class SalesSite {
    public final String id,name,type;
    public SalesSite(String id,String name,String type) { this.id=id; this.name=name; this.type=type; }
    public boolean isRegister() { return "local".equals(type); }
    /**
     * Si el usuario tiene al menos un local (caja de cobro). Sin ninguno no puede vender:
     * GET /ventas/pos/mis-sedes solo le devuelve los locales que el administrador le asignó
     * (más los almacenes, que no cobran).
     */
    public static boolean anyRegister(List<SalesSite> sites) {
        for(SalesSite site:sites) if(site.isRegister()) return true;
        return false;
    }
    @Override public String toString() { return name; }
}
