package jobportal;

import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class FreelancerService {

    private final FreelancerRepository repo;

    public FreelancerService(FreelancerRepository repo) {
        this.repo = repo;
    }

    public Freelancer create(Freelancer freelancer) {
        return repo.save(freelancer);
    }

    public List<Freelancer> list(String q, String skill, String sort) {
        List<Freelancer> list = repo.findAll();

        if (q != null && !q.isBlank()) {
            String query = q.toLowerCase();
            list = list.stream()
                    .filter(f -> f.getFullName() != null && f.getFullName().toLowerCase().contains(query))
                    .toList();
        }

        if (skill != null && !skill.isBlank()) {
            String s = skill.toLowerCase();
            list = list.stream()
                    .filter(f -> f.getSkill() != null && f.getSkill().toLowerCase().contains(s))
                    .toList();
        }

        if ("rateAsc".equalsIgnoreCase(sort)) {
            list = list.stream().sorted(Comparator.comparingDouble(Freelancer::getHourlyRate)).toList();
        } else if ("rateDesc".equalsIgnoreCase(sort)) {
            list = list.stream().sorted(Comparator.comparingDouble(Freelancer::getHourlyRate).reversed()).toList();
        }

        return list;
    }

    public boolean deleteById(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }

    public Optional<Freelancer> update(Long id, Freelancer body) {
        return repo.findById(id).map(existing -> {
            // email уникальный — лучше не менять (или менять осторожно)
            if (body.getFullName() != null) existing.setFullName(body.getFullName());
            if (body.getSkill() != null) existing.setSkill(body.getSkill());
            existing.setHourlyRate(body.getHourlyRate());
            return repo.save(existing);
        });
    }
}

