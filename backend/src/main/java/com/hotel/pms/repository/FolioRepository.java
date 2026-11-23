package com.hotel.pms.repository;

import com.hotel.pms.model.Folio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FolioRepository extends JpaRepository<Folio, Long> {
}
