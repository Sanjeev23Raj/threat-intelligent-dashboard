package com.threatintel.shared.repository;

import com.threatintel.shared.entity.CveRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BaseRepository extends JpaRepository<CveRecord, String> {
    // Common queries can go here
}
