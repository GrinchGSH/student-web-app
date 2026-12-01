package com.example.studentweb.config;

import com.example.studentweb.dao.StudentRepository;
import com.example.studentweb.dao.StudyGroupRepository;
import com.example.studentweb.entity.Student;
import com.example.studentweb.entity.StudyGroup;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Начальное наполнение базы данных.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final StudyGroupRepository groupRepository;

    public DataInitializer(StudentRepository studentRepository, StudyGroupRepository groupRepository) {
        this.studentRepository = studentRepository;
        this.groupRepository = groupRepository;
    }

    @Override
    public void run(String... args) {
        if (studentRepository.count() == 0) {
            studentRepository.save(new Student(null, "Иван", "Иванов", "ИРИТ-РТФ", 20));
            studentRepository.save(new Student(null, "Пётр", "Петров", "ИРИТ-РТФ", 21));
        }
        if (groupRepository.count() == 0) {
            groupRepository.save(new StudyGroup(null, "РИЗ-250938у", "ИРИТ-РТФ", 1));
            groupRepository.save(new StudyGroup(null, "РИЗ-250901у", "ИРИТ-РТФ", 2));
        }
    }
}
