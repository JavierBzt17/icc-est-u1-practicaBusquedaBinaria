package controllers;
import models.Persona;

public class PersonaController {

    public Persona findByAge(Persona[] personas, int age){
        int izquierda = 0;
        int derecha = personas.length - 1;

        while (izquierda <= derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;

            printSubArray(personas, izquierda, derecha);

            System.out.print("bajo=" + izquierda + "    alto=" + derecha + "    centro=" + medio + "    valorCentro=" + personas[medio].getAge());

            if (personas[medio].getAge() == age) {
                System.out.println("  --> ENCONTRADO");
                return personas[medio];
            }

            if (personas[medio].getAge() < age) {
                System.out.println("    --> DERECHA");
                izquierda = medio + 1;
            } else {
                System.out.println("    --> IZQUIERDA");
                derecha = medio - 1;
            }
            System.out.println();
        }
        return null;
    }

    private void printSubArray(Persona[] personas, int inicio, int fin) {
        for (int i = inicio; i <= fin; i++) {
            System.out.print(personas[i].getAge());
            if (i < fin || inicio == fin) {
                System.out.print(" | ");
            }
        }
        System.out.println();
    }

    public void sortByAge(Persona[] personas) {
        for (int i = 0; i < personas.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < personas.length - 1 - i; j++) {
                if (personas[j].getAge() > personas[j + 1].getAge()) {
                    Persona temp = personas[j];
                    personas[j] = personas[j + 1];
                    personas[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }
    
}
