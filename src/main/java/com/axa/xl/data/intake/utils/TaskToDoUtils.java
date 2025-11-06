package com.axa.xl.data.intake.utils;

import com.axa.xl.data.intake.models.CasesListModel;
import com.axa.xl.data.intake.models.TasksToDoModel;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;


@Component
public class TaskToDoUtils {

    private static  final Logger logger = LoggerFactory.getLogger(TaskToDoUtils.class);

    private static final String JSON_PATH = "/tasksToDo.json";

    private static final String TASKS_JSON_PATH = "/tasksToDo.json";
    private static final String CASES_JSON_PATH = "/casesList.json";

    private static final String MERGED_JSON_PATH = "/mergedWorkflowsWithCases.json";

    public List<TasksToDoModel> readWorkflowsForTasksToDo(){
        try{
            logger.info("Reading workflows from {}", JSON_PATH);
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = getClass().getResourceAsStream(JSON_PATH);

            if(is==null){
                logger.error("File Not Found : {}", JSON_PATH);
//                throw new RuntimeException("Data not found at "+JSON_PATH);
            }

            List<TasksToDoModel> workflows = mapper.readValue(is, new TypeReference<List<TasksToDoModel>>() {});
            logger.info("Loaded {} workflows", workflows.size());
            return workflows;
        } catch(Exception e){
            logger.error("Error Reading workflows from JSON",e);
            throw new RuntimeException(e);
        }
    }

    public List<Map<String, Object>> getMergedWorkflowsWithCases() {
        try {
            ObjectMapper mapper = new ObjectMapper();

            InputStream taskStream = getClass().getResourceAsStream(TASKS_JSON_PATH);
            InputStream caseStream = getClass().getResourceAsStream(CASES_JSON_PATH);

            if (taskStream == null || caseStream == null) {
                throw new RuntimeException("Missing JSON files in resources folder");
            }

            List<TasksToDoModel> tasks = mapper.readValue(taskStream, new TypeReference<List<TasksToDoModel>>() {});
            List<CasesListModel> cases = mapper.readValue(caseStream, new TypeReference<List<CasesListModel>>() {});

            Random random = new Random();
            List<Map<String, Object>> mergedList = new ArrayList<>();

            for (TasksToDoModel task : tasks) {
                Map<String, Object> workflowData = new LinkedHashMap<>();
                workflowData.put("workflowId", task.getWorkflowId());
                workflowData.put("workflowName", task.getWorkflowName());
                workflowData.put("totalCases", task.getTotalCases());
                workflowData.put("casesToReview", task.getCasesToReview());
                workflowData.put("createdDate", task.getCreatedDate());
                workflowData.put("lastUpdatedDate", task.getLastUpdatedDate());


                Collections.shuffle(cases);
                List<CasesListModel> selectedCases = cases.stream()
                        .limit(2 + random.nextInt(2)) // 2–3 cases
                        .collect(Collectors.toList());

                workflowData.put("cases", selectedCases);
                mergedList.add(workflowData);
            }

            logger.info("Merged {} workflows with random case data", mergedList.size());
            return mergedList;

        } catch (Exception e) {
            logger.error("Error merging workflows with cases", e);
            throw new RuntimeException("Failed to merge workflows with cases", e);
        }
    }

    public Map<String, Object> getMergedWorkflowByName(String workflowName) {
        return getMergedWorkflowsWithCases().stream()
                .filter(w -> w.get("workflowName") != null &&
                        w.get("workflowName").toString().equalsIgnoreCase(workflowName))
                .findFirst()
                .orElse(Collections.emptyMap());
    }


    public List<Map<String, Object>> readMergedWorkflowsWithCasesFromFile() {
        try {
            logger.info("Reading merged workflows from {}", MERGED_JSON_PATH);
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = getClass().getResourceAsStream(MERGED_JSON_PATH);

            if (is == null) {
                logger.error("File not found at {}", MERGED_JSON_PATH);
                throw new RuntimeException("File not found: " + MERGED_JSON_PATH);
            }

            List<Map<String, Object>> workflows = mapper.readValue(is, new TypeReference<List<Map<String, Object>>>() {});
            logger.info("Loaded {} merged workflows with cases", workflows.size());
            return workflows;
        } catch (Exception e) {
            logger.error("Error reading merged workflows from JSON", e);
            throw new RuntimeException("Failed to read merged workflows from JSON", e);
        }
    }


    public List<Map<String, Object>> getMergedWorkflowsByIdParam(String workflowId) {
        try {
            logger.info("Fetching workflows by ID: {}", workflowId);

            ObjectMapper mapper = new ObjectMapper();
            InputStream is = getClass().getResourceAsStream(MERGED_JSON_PATH);

            if (is == null) {
                logger.error("File not found at {}", MERGED_JSON_PATH);
                throw new RuntimeException("File not found: " + MERGED_JSON_PATH);
            }

            List<Map<String, Object>> workflows = mapper.readValue(is, new TypeReference<List<Map<String, Object>>>() {});
            return workflows.stream()
                    .filter(w -> w.get("workflowId") != null &&
                            w.get("workflowId").toString().equalsIgnoreCase(workflowId))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            logger.error("Error fetching workflows by ID from JSON", e);
            throw new RuntimeException("Failed to fetch workflows by ID from JSON", e);
        }
    }

    public List<Map<String, Object>> getMergedWorkflowsByName(String workflowName) {
        try {
            logger.info("Fetching workflows by name: {}", workflowName);

            ObjectMapper mapper = new ObjectMapper();
            InputStream is = getClass().getResourceAsStream(MERGED_JSON_PATH);

            if (is == null) {
                logger.error("File not found at {}", MERGED_JSON_PATH);
                throw new RuntimeException("File not found: " + MERGED_JSON_PATH);
            }

            List<Map<String, Object>> workflows = mapper.readValue(is, new TypeReference<List<Map<String, Object>>>() {});
            return workflows.stream()
                    .filter(w -> w.get("workflowName") != null &&
                            w.get("workflowName").toString().equalsIgnoreCase(workflowName))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            logger.error("Error fetching workflows by name from JSON", e);
            throw new RuntimeException("Failed to fetch workflows by name from JSON", e);
        }
    }



}
