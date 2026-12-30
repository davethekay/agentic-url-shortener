
package com.example.url_shortener_agentic.orchestrator;

import com.example.url_shortener_agentic.dto.RequirementAnalysisResult;
import com.example.url_shortener_agentic.dto.RequirementReadinessResult;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RequirementReadinessGuard {


    public RequirementReadinessResult enforce(
            RequirementReadinessResult readinessResult,
            RequirementAnalysisResult analysisResult) {

        // Fail safely if the validator returned no result.
        if (readinessResult == null) {
            readinessResult = new RequirementReadinessResult(
                    false,
                    List.of("Can the essential requirements be clarified?"),
                    "The readiness validator did not return a result."
            );
        }

        if (readinessResult.getBlockingQuestions() == null) {
            readinessResult.setBlockingQuestions(new ArrayList<>());
        }

//        // Conservative policy: unresolved questions prevent planning.
//        if (analysisResult != null
//                && analysisResult.getOpenQuestions() != null
//                && !analysisResult.getOpenQuestions().isEmpty()) {
//
//            readinessResult.setReadyForPlanning(false);
//
//            for (String question : analysisResult.getOpenQuestions()) {
//                if (!readinessResult.getBlockingQuestions().contains(question)) {
//                    readinessResult.getBlockingQuestions().add(question);
//                }
//            }
//
//            readinessResult.setRationale(
//                    "Planning is deferred because unresolved questions "
//                            + "remain in the requirement analysis."
//            );
//        }
//
        // A response cannot be ready if it identifies blockers.
        if (readinessResult.isReadyForPlanning()
                && !readinessResult.getBlockingQuestions().isEmpty()) {

            readinessResult.setReadyForPlanning(false);
        }

        // A response marked not ready must identify a blocker.
        if (!readinessResult.isReadyForPlanning()
                && readinessResult.getBlockingQuestions().isEmpty()) {

            readinessResult.setBlockingQuestions(List.of(
                    "Which essential requirement decisions must be "
                            + "resolved before engineering planning can proceed?"
            ));
        }

        return readinessResult;
    }
}
