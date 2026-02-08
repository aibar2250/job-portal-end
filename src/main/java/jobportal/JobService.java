package jobportal;

import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    private final JobRepository repo;

    public JobService(JobRepository repo) {
        this.repo = repo;
    }

    public Job create(Job job) {
        return repo.save(job);
    }

    public List<Job> list(String q, Double minBudget, String sort) {
        List<Job> jobs = repo.findAll();

        if (q != null && !q.isBlank()) {
            String query = q.toLowerCase();
            jobs = jobs.stream()
                    .filter(j -> j.getTitle() != null && j.getTitle().toLowerCase().contains(query))
                    .toList();
        }

        if (minBudget != null) {
            jobs = jobs.stream()
                    .filter(j -> j.getBudget() >= minBudget)
                    .toList();
        }

        if ("budgetAsc".equalsIgnoreCase(sort)) {
            jobs = jobs.stream().sorted(Comparator.comparingDouble(Job::getBudget)).toList();
        } else if ("budgetDesc".equalsIgnoreCase(sort)) {
            jobs = jobs.stream().sorted(Comparator.comparingDouble(Job::getBudget).reversed()).toList();
        }

        return jobs;
    }

    // ✅ DELETE
    public boolean deleteById(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }

    // ✅ UPDATE
    public Optional<Job> update(Long id, Job body) {
        return repo.findById(id).map(existing -> {
            if (body.getTitle() != null) existing.setTitle(body.getTitle());
            existing.setBudget(body.getBudget());
            return repo.save(existing);
        });
    }
}
