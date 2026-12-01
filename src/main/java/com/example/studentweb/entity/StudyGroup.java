package com.example.studentweb.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Сущность «Учебная группа».
 */
@Entity
@Table(name = "STUDY_GROUPS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudyGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Номер/название группы. */
    @Column(length = 20)
    private String name;

    /** Факультет/институт. */
    @Column(length = 20)
    private String faculty;

    /** Курс обучения. */
    private int course;
}
