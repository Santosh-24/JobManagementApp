package com.example.job_app.service;

import com.example.job_app.model.JobPost;
import com.example.job_app.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class JobService {

    @Autowired
    public JobRepo repo;

    public void addJob(JobPost jobPost) {
        repo.save(jobPost);
    }

    public List<JobPost> getAllJobs() {
        return repo.findAll();
    }

    public JobPost getJob(int postId){
        return repo.findById(postId).orElse(new JobPost());
    }

    public List<JobPost> search(String keyword){
        return repo.findByPostProfileContainingOrPostDescContaining(keyword,keyword);
    }
    public void updateJob(JobPost jobPost){
        repo.save(jobPost);
    }

    public void deleteJobPost(int postId){
        repo.deleteById(postId);
    }

    public void load() {
        List<JobPost> jobs = new ArrayList<>(Arrays.asList(
                new JobPost(1, "Java Developer", "Backend development using Java & Spring Boot", 2,
                        Arrays.asList("Java", "Spring Boot", "Hibernate", "MySQL")),
                new JobPost(2, "Frontend Developer", "Building UI using React", 1,
                        Arrays.asList("JavaScript", "React", "CSS", "HTML")),
                new JobPost(3, "Full Stack Developer", "Develop full-stack web apps", 3,
                        Arrays.asList("Java", "Spring Boot", "React", "PostgreSQL")),
                new JobPost(4, "DevOps Engineer", "Maintain CI/CD pipelines", 4,
                        Arrays.asList("AWS", "Docker", "Kubernetes", "Jenkins")),
                new JobPost(5, "Data Engineer", "Work with big data pipelines", 5,
                        Arrays.asList("Python", "Spark", "Hadoop", "Kafka"))
        ));
        repo.saveAll(jobs);
    }
}
