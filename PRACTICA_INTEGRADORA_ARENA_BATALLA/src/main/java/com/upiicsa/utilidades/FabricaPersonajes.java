package com.upiicsa.utilidades;

import com.upiicsa.modelo.clases.Orco;
import com.upiicsa.modelo.clases.Ninfa;
import com.upiicsa.modelo.clases.Bardo;
import com.upiicsa.modelo.clases.Arquero;
import com.upiicsa.modelo.clases.Polinene;
import com.upiicsa.modelo.clases.Barbaro;
import com.upiicsa.modelo.clases.Stand;
import com.upiicsa.modelo.clases.Saiyan;
import com.upiicsa.modelo.clases.Golem;
import com.upiicsa.modelo.clases.PersonajeBase;
import com.upiicsa.modelo.clases.Caballero;
import com.upiicsa.modelo.*;

import java.util.Map;

public class FabricaPersonajes {

    public PersonajeBase crear(String clase,String id,String nombre,
            int vida,int fuerza,int poder,int defensa,
            String arma,String rutaImagen,Map<String, Object> atributos) {

        PersonajeBase personaje;

        switch (clase) {

            case "Arquero":
                Arquero arquero = new Arquero(
                        id, nombre, vida, fuerza, poder, defensa,
                        arma, rutaImagen
                );
                arquero.setRango(numero(atributos, "rango"));
                arquero.setMunicion(texto(atributos, "municion"));
                personaje = arquero;
                break;

            case "Barbaro":
                Barbaro barbaro = new Barbaro(
                        id, nombre, vida, fuerza, poder, defensa,
                        arma, rutaImagen
                );
                barbaro.setEstamina(numero(atributos, "estamina"));
                barbaro.setResistencia(numero(atributos, "resistencia"));
                barbaro.setArmaAdicional(texto(atributos, "armaAdicional"));
                personaje = barbaro;
                break;

            case "Bardo":
                Bardo bardo = new Bardo(
                        id, nombre, vida, fuerza, poder, defensa,
                        arma, rutaImagen
                );
                bardo.setInspiracion(numero(atributos, "inspiracion"));
                personaje = bardo;
                break;

            case "Caballero":
                Caballero caballero = new Caballero(
                        id, nombre, vida, fuerza, poder, defensa,
                        arma, rutaImagen
                );
                caballero.setArmadura(numero(atributos, "armadura"));
                caballero.setResistencia(numero(atributos, "resistencia"));
                caballero.setEscudo(booleano(atributos, "escudo"));
                caballero.setCriaturaApoyo(texto(atributos, "criaturaApoyo"));
                personaje = caballero;
                break;

            case "Golem":
                Golem golem = new Golem(
                        id, nombre, vida, fuerza, poder, defensa,
                        arma, rutaImagen
                );
                golem.setResistencia(numero(atributos, "resistencia"));
                golem.setElemento(texto(atributos, "elemento"));
                personaje = golem;
                break;

            case "Ninfa":
                Ninfa ninfa = new Ninfa(
                        id, nombre, vida, fuerza, poder, defensa,
                        arma, rutaImagen
                );
                ninfa.setElemento(texto(atributos, "elemento"));
                ninfa.setNivelSeduccion(numero(atributos, "nivelSeduccion"));
                ninfa.setExperiencia(numero(atributos, "experiencia"));
                personaje = ninfa;
                break;

            case "Orco":
                Orco orco = new Orco(
                        id, nombre, vida, fuerza, poder, defensa,
                        arma, rutaImagen
                );
                orco.setColmillos(numero(atributos, "colmillos"));
                orco.setTamano(texto(atributos, "tamano"));
                orco.setColor(texto(atributos, "color"));
                orco.setAditamento(texto(atributos, "aditamento"));
                personaje = orco;
                break;

            case "Polinene":
                Polinene polinene = new Polinene(
                        id, nombre, vida, fuerza, poder, defensa,
                        arma, rutaImagen
                );
                polinene.setCantidadPolimonedas(
                        numero(atributos, "cantidadPolimonedas")
                );
                polinene.setInteligencia(numero(atributos, "inteligencia"));
                polinene.setTamear(booleano(atributos, "tamear"));
                personaje = polinene;
                break;

            case "Saiyan":
                Saiyan saiyan = new Saiyan(
                        id, nombre, vida, fuerza, poder, defensa,
                        arma, rutaImagen
                );
                saiyan.setCola(booleano(atributos, "cola"));
                saiyan.setCelulasZ(numero(atributos, "celulasZ"));
                saiyan.setZenkai(numero(atributos, "zenkai"));
                saiyan.setKi(numero(atributos, "ki"));
                personaje = saiyan;
                break;

            case "Stand":
                Stand stand = new Stand(
                        id, nombre, vida, fuerza, poder, defensa,
                        arma, rutaImagen
                );
                stand.setRango(numero(atributos, "rango"));
                stand.setTipo(texto(atributos, "tipo"));
                stand.setFrase(texto(atributos, "frase"));
                stand.setUsuario(texto(atributos, "usuario"));
                personaje = stand;
                break;

            default:
                throw new IllegalArgumentException(
                        "Tipo de personaje desconocido: " + clase
                );
        }

        return personaje;
    }

    private static int numero(Map<String, Object> atributos, String clave) {
        Object valor = atributos.get(clave);

        if (valor == null) {
            throw new IllegalArgumentException(
                    "Falta el atributo numérico: " + clave
            );
        }
        return ((Number) valor).intValue();
    }

    private static String texto(Map<String, Object> atributos, String clave) {
        Object valor = atributos.get(clave);

        return valor == null ? null : valor.toString();
    }

    private static boolean booleano(
            Map<String, Object> atributos,
            String clave) {

        Object valor = atributos.get(clave);

        if (valor instanceof Boolean) {
            return (Boolean) valor;
        }

        if (valor instanceof String) {
            return Boolean.parseBoolean((String) valor);
        }

        throw new IllegalArgumentException(
                "Falta el atributo booleano: " + clave
        );
    }
}
