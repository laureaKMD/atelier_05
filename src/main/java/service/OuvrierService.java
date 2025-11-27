package service;

import model.Ouvrier;
import persistence.OuvrierRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OuvrierService {
    private final OuvrierRepository repository;
    private final List<Ouvrier> ouvriers;

    public OuvrierService(OuvrierRepository repository) {
        this.repository = repository;
        this.ouvriers = new ArrayList<>(repository.loadAll());
    }

    public List<Ouvrier> getAll() {
        return ouvriers;
    }

    public Optional<Ouvrier> findByMatricule(String matricule) {
        return ouvriers.stream().filter(o -> o.getMatricule().equalsIgnoreCase(matricule)).findFirst();
    }

    public boolean create(Ouvrier ouvrier) {
        if (findByMatricule(ouvrier.getMatricule()).isPresent()) {
            return false; // matricule déjà existant
        }
        ouvriers.add(ouvrier);
        return repository.saveAll(ouvriers);
    }

    public boolean update(String matricule, Ouvrier updated) {
        Optional<Ouvrier> opt = findByMatricule(matricule);
        if (opt.isEmpty()) return false;
        Ouvrier existing = opt.get();
        int idx = ouvriers.indexOf(existing);
        ouvriers.set(idx, updated);
        return repository.saveAll(ouvriers);
    }

    public boolean delete(String matricule) {
        Optional<Ouvrier> opt = findByMatricule(matricule);
        if (opt.isEmpty()) return false;
        ouvriers.remove(opt.get());
        return repository.saveAll(ouvriers);
    }

    public boolean save() {
        return repository.saveAll(ouvriers);
    }
}
