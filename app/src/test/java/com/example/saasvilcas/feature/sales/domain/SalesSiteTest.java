package com.example.saasvilcas.feature.sales.domain;

import org.junit.Test;
import java.util.Arrays;
import java.util.Collections;
import static org.junit.Assert.*;

/** Sin local asignado el vendedor no tiene caja: la app debe avisarle antes de que arme un carrito. */
public class SalesSiteTest {
    @Test public void sinSedesNoHayCaja() {
        assertFalse(SalesSite.anyRegister(Collections.emptyList()));
    }
    @Test public void soloAlmacenesNoCobran() {
        // mis-sedes devuelve todos los almacenes activos aunque el vendedor no tenga local
        assertFalse(SalesSite.anyRegister(Arrays.asList(
                new SalesSite("a1","Almacén Central","almacen"),new SalesSite("a2","Depósito","almacen"))));
    }
    @Test public void conUnLocalHayCaja() {
        assertTrue(SalesSite.anyRegister(Arrays.asList(
                new SalesSite("a1","Almacén Central","almacen"),new SalesSite("l1","Tienda Centro","local"))));
    }
    @Test public void soloLosLocalesSonCajas() {
        assertTrue(new SalesSite("l1","Tienda","local").isRegister());
        assertFalse(new SalesSite("a1","Almacén","almacen").isRegister());
    }
}
