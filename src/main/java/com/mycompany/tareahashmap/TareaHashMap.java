/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareahashmap;

/**
 *
 * @author Mery Luje
 */
import java.util.HashMap;
import java.util.Map;

public class TareaHashMap {

    public static void main(String[] args) {
        HashMap<String,Object>informacionPersonal = new HashMap<>();
        informacionPersonal.put("nombre","Alejandra");
        informacionPersonal.put("edad",41);
        informacionPersonal.put("ciudad","Cuenca");
        informacionPersonal.put("profesion","AuditorIso");
        
        if (!informacionPersonal.containsKey("telefono")){
            informacionPersonal.putIfAbsent("telefono","0913454829");
        }
        informacionPersonal.remove("edad");
        
        System.out.println("Contenido final:");
        
        for (Map.Entry<String, Object> entry : informacionPersonal.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    
    }
}
        
       
