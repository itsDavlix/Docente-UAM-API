package ni.edu.uam.docenteuam.controller;

import ni.edu.uam.docenteuam.models.Carrera;
import ni.edu.uam.docenteuam.service.CarreraService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class CarreraController {

    private final CarreraService service;
    public CarreraController(CarreraService service) {
        this.service = service;
    }

    @GetMapping
    public List<Carrera> findAll(){
        return service.findAll();
    }

    @GetMapping
    public Carrera findById(Long id){
        return service.findById(id);
    }

    @GetMapping
    public Carrera save(Carrera carrera){
        return service.save(carrera);
    }

    @PutMapping
    public Carrera update(Long id, Carrera carrera){
        return service.save(carrera);
    }

    @DeleteMapping
    public void deleteById(Long id){
        service.delete(id);
    }
}
