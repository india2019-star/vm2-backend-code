package com.ppm.vmdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ppm.vmdemo.entity.TestTable;

public interface TestTableRepository extends JpaRepository<TestTable, Long> {

}
