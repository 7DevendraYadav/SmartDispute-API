package com.cg.smartdispute.repo;

import com.cg.smartdispute.model.DisputeQuestionnaire;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DisputeQuestionnaireRepo extends JpaRepository<DisputeQuestionnaire, Long> {

  Optional<DisputeQuestionnaire> findById(Long id);
}
