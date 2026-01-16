package codesavanna;


import java.io.FileNotFoundException;

import static codesavanna.FileUtils.*;
import static codesavanna.Menus.*;

public class Zoo {
    public static void main(String[] args) throws FileNotFoundException {
        String[][] animalMatrix = fileToMatrix(getFilePath("animais"));
        String[][] clientMatrix =  fileToMatrix(getFilePath("clientes"));
        String[][] interactionMatrix =   fileToMatrix(getFilePath("interacoes"));

        loginMenu(animalMatrix, clientMatrix, interactionMatrix);
    }
}
