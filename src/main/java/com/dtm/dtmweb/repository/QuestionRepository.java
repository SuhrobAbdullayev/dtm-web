package com.dtm.dtmweb.repository;

import com.dtm.dtmweb.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    @Query(value = "SELECT * FROM question WHERE subject_id = :id ORDER BY RANDOM() LIMIT :count", nativeQuery = true)
    List<Question> findRandomCountBySubjectId(@Param("id") Long id, @Param("count") Integer count);
}
