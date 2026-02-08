package jobportal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/freelancers")
public class FreelancerController {

    private final FreelancerService service;

    public FreelancerController(FreelancerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Freelancer> list(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String skill,
            @RequestParam(required = false) String sort
    ) {
        return service.list(q, skill, sort);
    }

    @PostMapping
    public Freelancer create(@RequestBody Freelancer freelancer) {
        return service.create(freelancer);
    }

    // ✅ DELETE /api/freelancers/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean ok = service.deleteById(id);
        return ok ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    // ✅ PUT /api/freelancers/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Freelancer> update(@PathVariable Long id, @RequestBody Freelancer body) {
        return service.update(id, body)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
