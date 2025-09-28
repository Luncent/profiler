package by.javaguru.profiler.usecasses.impl;

import by.javaguru.profiler.persistence.repository.CourseRepository;
import by.javaguru.profiler.usecasses.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseServiceImp implements CourseService {

    private final CourseRepository courseRepository;
}
