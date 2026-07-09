package com.harsha.ai_assessment_platform.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.harsha.ai_assessment_platform.entity.CandidateAnswer;
import com.harsha.ai_assessment_platform.entity.Question;
import com.harsha.ai_assessment_platform.entity.Result;
import com.harsha.ai_assessment_platform.repository.CandidateAnswerRepository;
import com.harsha.ai_assessment_platform.repository.QuestionRepository;
import com.harsha.ai_assessment_platform.repository.ResultRepository;

@Service
public class ResultService {

    @Autowired
    private ResultRepository resultRepository;

    @Autowired
    private CandidateAnswerRepository candidateAnswerRepository;

    @Autowired
    private QuestionRepository questionRepository;

    public Result calculateResult(Long userId, Long assessmentId) {

        List<CandidateAnswer> answers = candidateAnswerRepository.findAll();

        List<Question> questions = questionRepository.findAll();

        int correct = 0;
        int wrong = 0;

        for (CandidateAnswer answer : answers) {

            for (Question question : questions) {

                if (answer.getQuestionId().equals(question.getId())) {

                    if (answer.getSelectedAnswer()
                            .equalsIgnoreCase(question.getCorrectAnswer())) {

                        correct++;

                    } else {

                        wrong++;

                    }
                }
            }
        }

        int total = correct + wrong;

        double percentage = total == 0 ? 0 : ((double) correct / total) * 100;

        String status = percentage >= 50 ? "PASS" : "FAIL";

        Result result = new Result();

        result.setUserId(userId);
        result.setAssessmentId(assessmentId);
        result.setTotalQuestions(total);
        result.setCorrectAnswers(correct);
        result.setWrongAnswers(wrong);
        result.setScore(correct);
        result.setPercentage(percentage);
        result.setStatus(status);

        return resultRepository.save(result);
    }

    public List<Result> getAllResults() {
        return resultRepository.findAll();
    }

}