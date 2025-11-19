package uz.lazizbek.spring.data.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import uz.lazizbek.spring.data.entity.StudentEntity;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends CrudRepository<StudentEntity, Integer> {

    List<StudentEntity> findByName(String name);

    List<StudentEntity> findByNameAndSurname(String name, String surname);

    List<StudentEntity> findByNameOrSurname(String name, String surname);

    List<StudentEntity> findByNameAndSurnameOrAge(String name, String surname, Integer age);

    List<StudentEntity> findDistinctByName(String name);
}
