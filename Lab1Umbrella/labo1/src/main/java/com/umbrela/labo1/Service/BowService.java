package com.umbrela.labo1.Service;

import com.umbrela.labo1.Model.Bow;
import com.umbrela.labo1.Repository.BowDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BowService {

    private final BowDAO bowDAO;

    public BowService(BowDAO bowDAO) {
        this.bowDAO = bowDAO;
    }

    public List<Bow> bowsByVirus(String virus) {

        return bowDAO.allBows().stream().filter(b ->
                b.getVirusBase().equalsIgnoreCase(virus)
        ).collect(Collectors.toList());
    }

    public List<Bow> filtrarPorEstado(String estado) {
        return bowDAO.allBows().stream().filter(b ->
                b.getEstado().equalsIgnoreCase(estado)

        ).collect(Collectors.toList());
    }

    public List<String> filtrarLibres() {
        return bowDAO.allBows().stream().filter(b ->
                        b.getEstado().equalsIgnoreCase("En libertad"))
                .map(Bow::getVirusBase)
                .distinct()
                .collect(Collectors.toList());
    }

}
