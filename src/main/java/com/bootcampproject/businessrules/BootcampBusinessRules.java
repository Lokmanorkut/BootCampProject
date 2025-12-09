package com.bootcampproject.businessrules;

import com.bootcampproject.core.exception.BusinessException;
import com.bootcampproject.entity.Bootcamp;
import com.bootcampproject.entity.BootcampState;
import com.bootcampproject.repository.BootcampRepository;
import com.bootcampproject.repository.InstructorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class BootcampBusinessRules {

    private final BootcampRepository bootcampRepository;
    private final InstructorRepository instructorRepository;

    public void checkIfStartDateIsBeforeEndDate(LocalDate startDate, LocalDate endDate) {
        if (!startDate.isBefore(endDate)) {
            throw new BusinessException("Start date must be before end date");
        }
    }

    public void checkIfBootcampNameIsUnique(String name) {
        if (bootcampRepository.existsByName(name)) {
            throw new BusinessException("A bootcamp with this name already exists");
        }
    }

    public void checkIfBootcampNameIsUniqueForUpdate(String name, Long bootcampId) {
        bootcampRepository.findAll().stream()
                .filter(b -> b.getName().equals(name) && !b.getId().equals(bootcampId))
                .findAny()
                .ifPresent(b -> {
                    throw new BusinessException("A bootcamp with this name already exists");
                });
    }

    public void checkIfInstructorExists(Long instructorId) {
        if (!instructorRepository.existsById(instructorId)) {
            throw new BusinessException("Instructor not found with ID: " + instructorId);
        }
    }

    public void checkIfBootcampIsOpenForApplication(Bootcamp bootcamp) {
        if (bootcamp.getBootcampState() != BootcampState.OPEN_FOR_APPLICATION) {
            throw new BusinessException("This bootcamp is not open for applications");
        }
    }

    public void checkIfBootcampExists(Long bootcampId) {
        if (!bootcampRepository.existsById(bootcampId)) {
            throw new BusinessException("Bootcamp not found with ID: " + bootcampId);
        }
    }
}