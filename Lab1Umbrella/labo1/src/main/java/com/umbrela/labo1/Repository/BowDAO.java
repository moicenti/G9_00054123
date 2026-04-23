package com.umbrela.labo1.Repository;


import com.umbrela.labo1.Model.Bow;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


//00002522

@Repository
public class BowDAO {

    private List<Bow> bows = new ArrayList<Bow>();

    public void saveBow(Bow bow){
        bows.add(bow);
    }
    public List<Bow> allBows(){
        return Arrays.asList(
                new Bow("Licker", "T-Virus", 4, "Cabeza", "En libertad", "Comisaría", "Lab Redes"),
                new Bow("Hunter", "T-Virus", 3, "Cuello", "Contenido", "Mansión", "Lab Física"),
                new Bow("Tyrant", "T-Virus", 5, "Corazón expuesto", "En libertad", "Laboratorio", "Lab IA"),
                new Bow("Regenerador", "Las Plagas", 5, "Parásitos internos", "Contenido", "Pueblo", "Lab Biología"),
                new Bow("Lady Dimitrescu", "Cadou", 4, "Torso", "Eliminado", "Castillo", "Lab Química")
        );

    }

}
