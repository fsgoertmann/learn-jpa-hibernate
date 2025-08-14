package com.course.springboot.learn_jpa_hibernate.commands;

import com.course.springboot.learn_jpa_hibernate.model.Course;
import com.course.springboot.learn_jpa_hibernate.repositories.CourseJdbcRepository;
import com.course.springboot.learn_jpa_hibernate.repositories.CourseJpaRepository;
import com.course.springboot.learn_jpa_hibernate.repositories.CourseSpringDataJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CourseCommandLineRunner implements CommandLineRunner {

   /* @Autowired
    private CourseJdbcRepository repository;

    @Autowired
    private CourseJpaRepository repository;*/

    @Autowired
    private CourseSpringDataJpaRepository repository;

    @Override
    public void run(String... args) throws Exception {
        repository.save(new Course(1L, "Felipe", "Learn AWS"));
        repository.save(new Course(2L, "Felipe", "Learn Azure"));
        repository.save(new Course(3L, "Helena", "Learn DevOps"));

        repository.save(new Course(4L, "Felipe", "Learn Japanese"));

        repository.deleteById(1L);

        System.out.println(repository.findById(4L));
        System.out.println(repository.findById(3L));

        repository.findAll().forEach(System.out::println);
        repository.findByAuthor("Felipe").forEach(System.out::println);
        repository.findByName("Learn DevOps").forEach(System.out::println);

    }
}
