package com.upiicsa.modelo;

import com.upiicsa.modelo.clases.PersonajeBase;
import com.upiicsa.utilidades.FabricaPersonajes;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DanoPolimorficoTest {

    private final FabricaPersonajes fabrica = new FabricaPersonajes();

    private PersonajeBase crear(String clase, Object... claveValor) {
        return fabrica.crear(clase, "PER-001", clase, 500, 100, 100, 40,
                "Espada", "avatar.png", mapa(claveValor));
    }

    private PersonajeBase rival() {
        return crear("Golem", "resistencia", 0, "elemento", "Roca");
    }

    private Map<String, Object> mapa(Object... claveValor) {
        Map<String, Object> m = new LinkedHashMap<>();
        for (int i = 0; i < claveValor.length; i += 2) {
            m.put((String) claveValor[i], claveValor[i + 1]);
        }
        return m;
    }

    private List<PersonajeBase> lasDiezClases() {
        return List.of(
                crear("Arquero", "rango", 5, "municion", "Flecha de fuego", "cantidadMunicion", 5),
                crear("Barbaro", "estamina", 50, "resistencia", 60, "armaAdicional", "Hacha"),
                crear("Bardo", "inspiracion", 40, "velocidadAtaque", 3),
                crear("Caballero", "armadura", 90, "resistencia", 60, "criaturaApoyo", "Grifo", "escudo", true),
                crear("Golem", "resistencia", 80, "elemento", "Roca"),
                crear("Ninfa", "elemento", "Agua", "nivelSeduccion", 40, "experiencia", 50),
                crear("Orco", "colmillos", 10, "tamano", "Grande", "color", "Verde", "aditamento", "Casco"),
                crear("Polinene", "cantidadPolimonedas", 500, "inteligencia", 60, "nivelAura", 10, "tamear", true),
                crear("Saiyan", "celulasZ", 3, "zenkai", 20, "ki", 400, "cola", true),
                crear("Stand", "rango", 5, "tipo", "Cercano", "frase", "Ora ora", "usuario", "Jotaro")
        );
    }
    
    @Test
    void recibirDanoDescuentaLaCuartaParteDeLaDefensa() {
        PersonajeBase objetivo = rival();

        objetivo.recibirDano(100);

        assertEquals(410, objetivo.getVida());
    }

    @Test
    void recibirDanoHaceComoMinimoUnPunto() {
        PersonajeBase objetivo = rival();

        objetivo.recibirDano(5);

        assertEquals(499, objetivo.getVida());
    }

    @Test
    void laVidaNuncaQuedaNegativa() {
        PersonajeBase objetivo = rival();

        objetivo.recibirDano(100000);

        assertEquals(0, objetivo.getVida());
    }


    @Test
    void lasDiezClasesAtacanConElMismoMetodo() {
        for (PersonajeBase atacante : lasDiezClases()) {
            PersonajeBase objetivo = rival();

            String resultado = atacante.ejecutarAtaque(objetivo);

            assertTrue(objetivo.getVida() < 500, atacante.getTipoClase() + " no hizo daño");
            assertTrue(resultado.startsWith(atacante.getNombre()), "Narracion de " + atacante.getTipoClase());
        }
    }

    @Test
    void elMismoMetodoHaceDanoDistintoSegunLaClase() {
        PersonajeBase orco = crear("Orco", "colmillos", 10, "tamano", "Grande", "color", "Verde", "aditamento", "Casco");
        PersonajeBase golem = crear("Golem", "resistencia", 100, "elemento", "Roca");
        PersonajeBase objetivoOrco = rival();
        PersonajeBase objetivoGolem = rival();

        orco.ejecutarAtaque(objetivoOrco);   
        golem.ejecutarAtaque(objetivoGolem);

        assertEquals(340, objetivoOrco.getVida());
        assertEquals(310, objetivoGolem.getVida());
    }

    @Test
    void lasDiezClasesTienenHabilidadEspecialConNarracion() {
        for (PersonajeBase atacante : lasDiezClases()) {
            String resultado = atacante.ejecutarHabilidadEspecial(rival());

            assertNotNull(resultado);
            assertFalse(resultado.contains("\n"), "La narracion de " + atacante.getTipoClase() + " tiene saltos de linea");
        }
    }


    @Test
    void orcoWaghAumentaLaFuerzaSoloDuranteElGolpe() {
        PersonajeBase orco = crear("Orco", "colmillos", 10, "tamano", "Grande", "color", "Verde", "aditamento", "Casco");
        PersonajeBase objetivo = rival();

        orco.ejecutarHabilidadEspecial(objetivo);

        assertEquals(290, objetivo.getVida());
        assertEquals(100, orco.getFuerza());
    }

    @Test
    void ninfaReduceLaDefensaDelRivalSoloDuranteElGolpe() {
        PersonajeBase ninfa = crear("Ninfa", "elemento", "Agua", "nivelSeduccion", 40, "experiencia", 50);
        PersonajeBase objetivo = rival();

        ninfa.ejecutarHabilidadEspecial(objetivo);

        assertTrue(objetivo.getVida() < 500);
        assertEquals(40, objetivo.getDefensa());
    }

    @Test
    void arqueroGastaMunicionYSinMunicionNoDispara() {
        PersonajeBase arquero = crear("Arquero", "rango", 5, "municion", "Flecha de fuego", "cantidadMunicion", 1);
        PersonajeBase objetivo = rival();

        arquero.ejecutarHabilidadEspecial(objetivo);
        int vidaDespuesDelDisparo = objetivo.getVida();
        String sinMunicion = arquero.ejecutarHabilidadEspecial(objetivo);

        assertEquals(0, arquero.getAtributosClase().get("cantidadMunicion"));
        assertTrue(sinMunicion.contains("no tiene municion"));
        assertEquals(vidaDespuesDelDisparo, objetivo.getVida());
    }

    @Test
    void bardoCuraYSubeVelocidadHastaElMaximo() {
        PersonajeBase bardo = crear("Bardo", "inspiracion", 40, "velocidadAtaque", 9);
        bardo.recibirDano(200);
        int vidaHerido = bardo.getVida();

        bardo.ejecutarHabilidadEspecial(rival());
        bardo.ejecutarHabilidadEspecial(rival());

        assertTrue(bardo.getVida() > vidaHerido);
        assertEquals(10, bardo.getAtributosClase().get("velocidadAtaque"));
    }

    @Test
    void golemDuplicaDefensaConTopeDe150() {
        PersonajeBase golem = crear("Golem", "resistencia", 100, "elemento", "Roca");

        golem.ejecutarHabilidadEspecial(rival()); 
        golem.ejecutarHabilidadEspecial(rival()); 
        golem.ejecutarHabilidadEspecial(rival()); 

        assertEquals(150, golem.getDefensa());
        assertEquals(150, golem.getAtributosClase().get("resistencia"));
    }

    @Test
    void polineneCargaUnTurnoYDespuesAtacaGastandoPolimonedas() {
        PersonajeBase polinene = crear("Polinene", "cantidadPolimonedas", 150, "inteligencia", 60,
                "nivelAura", 10, "tamear", false);
        PersonajeBase objetivo = rival();

        polinene.ejecutarHabilidadEspecial(objetivo);
        assertEquals(500, objetivo.getVida());
        assertEquals(true, polinene.getAtributosClase().get("tamear"));

        polinene.ejecutarHabilidadEspecial(objetivo); 
        Map<String, Object> atributos = polinene.getAtributosClase();
        assertTrue(objetivo.getVida() < 500);
        assertEquals(50, atributos.get("cantidadPolimonedas"));
        assertEquals(70, atributos.get("inteligencia"));
        assertEquals(20, atributos.get("nivelAura"));
        assertEquals(false, atributos.get("tamear"));

        String sinDinero = polinene.ejecutarHabilidadEspecial(objetivo);
        assertTrue(sinDinero.contains("no tiene suficientes Polimonedas"));
    }

    @Test
    void saiyanSubeKiYSuTransformacionEsTemporal() {
        PersonajeBase saiyan = crear("Saiyan", "celulasZ", 3, "zenkai", 20, "ki", 400, "cola", true);

        saiyan.ejecutarHabilidadEspecial(rival());

        assertEquals(430, saiyan.getAtributosClase().get("ki"));
        assertEquals(100, saiyan.getFuerza());
        assertEquals(100, saiyan.getPoder());
    }

    @Test
    void caballeroSoloSubeDefensaSiTieneEscudo() {
        PersonajeBase conEscudo = crear("Caballero", "armadura", 90, "resistencia", 60,
                "criaturaApoyo", "Grifo", "escudo", true);
        PersonajeBase sinEscudo = crear("Caballero", "armadura", 90, "resistencia", 60,
                "criaturaApoyo", "Grifo", "escudo", false);
        PersonajeBase objetivo = rival();

        conEscudo.ejecutarHabilidadEspecial(rival());
        sinEscudo.ejecutarHabilidadEspecial(objetivo);

        assertEquals(70, conEscudo.getDefensa()); 
        assertEquals(40, sinEscudo.getDefensa());
        assertTrue(objetivo.getVida() < 500);     
    }

    @Test
    void barbaroGastaEstaminaYPierdeDefensa() {
        PersonajeBase barbaro = crear("Barbaro", "estamina", 15, "resistencia", 60, "armaAdicional", "Hacha");

        barbaro.ejecutarHabilidadEspecial(rival());
        String agotado = barbaro.ejecutarHabilidadEspecial(rival());

        assertEquals(5, barbaro.getAtributosClase().get("estamina"));
        assertEquals(30, barbaro.getDefensa());
        assertTrue(agotado.contains("agotado"));
    }

    @Test
    void standGolpeaTresVecesYLaDefensaCuentaEnCadaGolpe() {
        PersonajeBase stand = crear("Stand", "rango", 5, 
                "tipo", "Cercano", "frase", "Ora ora", "usuario", "Jotaro");
        PersonajeBase objetivo = rival();

        stand.ejecutarHabilidadEspecial(objetivo); 

        assertEquals(500 - 77 * 3, objetivo.getVida());
    }

    @Test
    void laCopiaDeCombateNoModificaAlOriginal() {
        PersonajeBase original = crear("Arquero", "rango", 5, "municion", "Flecha de fuego", "cantidadMunicion", 3);
        PersonajeBase copia = original.crearCopia();

        copia.ejecutarHabilidadEspecial(rival());
        copia.recibirDano(200);

        assertEquals(500, original.getVida());
        assertEquals(3, original.getAtributosClase().get("cantidadMunicion"));
        assertEquals(2, copia.getAtributosClase().get("cantidadMunicion"));
    }
}