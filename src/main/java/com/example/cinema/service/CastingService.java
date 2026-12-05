package com.example.cinema.service;

import com.example.cinema.model.Casting;
import com.example.cinema.repository.CastingRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CastingService {

    private final CastingRepository castingRepository;

    public CastingService(CastingRepository castingRepository) {
        this.castingRepository = castingRepository;
    }

    public List<Casting> findAll() {
        return castingRepository.findAll();
    }

    public List<Casting> findAllByFilmId(Long filmId) {
       return castingRepository.findByFilmId(filmId);
    }

    public Casting getCastingById(Long id){
       return castingRepository.findById(id)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Casting non trouvé"));

    }

    public Casting create(Casting casting) {
        casting.setId(null);
        return castingRepository.save(casting);
    }
    public Casting update(Long id, Casting casting) {
        Casting existant = castingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Casting non trouvé"));

        existant.setFilm(casting.getFilm());

        return castingRepository.save(existant);
    }

    public void delete(Long id) {
        if (!castingRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Casting non trouvé");
        }
        castingRepository.deleteById(id);
    }


}
