package com.cg.smartdispute.repo;

import com.cg.smartdispute.model.GlobalTransactionDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GlobalTransactionDetailRepo extends JpaRepository<GlobalTransactionDetail, Long> {

}
