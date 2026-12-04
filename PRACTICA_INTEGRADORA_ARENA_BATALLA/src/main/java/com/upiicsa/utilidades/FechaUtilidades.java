/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.upiicsa.utilidades;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FechaUtilidades {
    
    public String fechaSqlAfechaNormal(LocalDateTime fecha) {

        DateTimeFormatter formato = DateTimeFormatter.ofPattern(
                "dd/MM/yyyy HH:mm"
        );

        return fecha.format(formato);
    }
}
