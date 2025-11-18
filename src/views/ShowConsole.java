package views;

import models.Persona;

public class ShowConsole {

    public void showPersonResult(Persona persona, int edadBuscada){
        if (persona == null){
            System.out.println("La persona con la edad: " + edadBuscada + " no fue encontrada.");  
        } else {
            System.out.println("La persona con la edad: " + edadBuscada + " fue encontrada.");
            System.out.println(persona);
        }
        
    }


}
