package com.app.testing_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.testing_app.entity.Nasabah;

@Repository
public interface NasabahRepository extends JpaRepository<Nasabah,Long>{

}
