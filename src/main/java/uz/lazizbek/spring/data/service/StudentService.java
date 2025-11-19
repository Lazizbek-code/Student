package uz.lazizbek.spring.data.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uz.lazizbek.spring.data.dto.StudentDTO;
import uz.lazizbek.spring.data.entity.StudentEntity;
import uz.lazizbek.spring.data.repository.StudentRepository;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public StudentDTO create(StudentDTO dto) {
        StudentEntity entity = new StudentEntity();
        entity.setName(dto.getName());
        entity.setSurname(dto.getSurname());
        studentRepository.save(entity);
        dto.setId(entity.getId());
        return dto;
    }

    public List<StudentDTO> getAll() {
        Iterable<StudentEntity> iterable = studentRepository.findAll();
        List<StudentDTO> list = new LinkedList<>();
        for (StudentEntity entity : iterable) {
            StudentDTO dto = toDTO(entity);
            list.add(dto);
        }
        return list;
    }

    public StudentDTO getById(Integer id) {
        Optional<StudentEntity> optional = studentRepository.findById(id);
        if (optional.isEmpty()) {
            return null;
        }

        StudentEntity entity = optional.get();
        return toDTO(entity);
    }

    public StudentDTO update(Integer id, StudentDTO dto) {
        Optional<StudentEntity> optional = studentRepository.findById(id);
        if (optional.isEmpty()) {
            return null;
        }
        StudentEntity entity = optional.get();
        entity.setName(dto.getName());
        entity.setSurname(dto.getSurname());
        studentRepository.save(entity);
        return dto;
    }

    public void delete(Integer id) {
        studentRepository.deleteById(id);
    }

    public StudentDTO toDTO(StudentEntity entity) {
        StudentDTO dto = new StudentDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setSurname(entity.getSurname());
        return dto;
    }

    public List<StudentDTO> getByName(String name) {
        List<StudentEntity> entityList = studentRepository.findByName(name);
        List<StudentDTO> list = new LinkedList<>();
        for (StudentEntity entity : entityList) {
            StudentDTO dto = toDTO(entity);
            list.add(dto);
        }
        return list;
    }

    public List<StudentDTO> getByNameAndSurname(String name, String surname) {
        List<StudentEntity> entityList = studentRepository.findByNameAndSurname(name, surname);
        List<StudentDTO> list = new LinkedList<>();
        for (StudentEntity entity : entityList) {
            StudentDTO dto = toDTO(entity);
            list.add(dto);
        }
        return list;
    }

    public List<StudentDTO> getByNameOrSurname(String name, String surname) {
        List<StudentEntity> entityList = studentRepository.findByNameOrSurname(name, surname);
        List<StudentDTO> list = new LinkedList<>();
        for (StudentEntity entity : entityList) {
            StudentDTO dto = toDTO(entity);
            list.add(dto);
        }
        return list;
    }
}
