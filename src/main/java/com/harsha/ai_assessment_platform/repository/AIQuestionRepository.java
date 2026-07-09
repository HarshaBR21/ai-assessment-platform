package com.harsha.ai_assessment_platform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harsha.ai_assessment_platform.entity.AIQuestion;

public interface AIQuestionRepository extends JpaRepository<AIQuestion, Long> {

}