import views.ShowConsole;
import controllers.PersonaController;
import models.Persona;


public class App {
    public static void main(String[] args) throws Exception {
  

        Persona[] personas = {
            new Persona("Pablo", 4),
            new Persona("Maria", 5),
            new Persona("Juan", 18),
            new Persona("David", 60),
            new Persona("Mateo", 25),
            new Persona("Diego", 12),
            new Persona("Ana", 8),
            new Persona("Alicia", 9),
            new Persona("Jaime", 40)

        };

        PersonaController personaController = new PersonaController();
        ShowConsole showConsole = new ShowConsole();

        personaController.sortByAge(personas);


        Persona personaResult = personaController.findByAge(personas, 18);
        showConsole.showPersonResult(personaResult, 18);
    }
}
