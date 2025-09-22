package com.dtm.dtmweb.repository;

import com.dtm.dtmweb.entity.Attempt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AttemptRepository extends JpaRepository<Attempt,Long> {
}
