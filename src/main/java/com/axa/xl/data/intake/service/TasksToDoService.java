package com.axa.xl.data.intake.service;

import com.axa.xl.data.intake.models.TasksToDoModel;
import com.axa.xl.data.intake.utils.TaskToDoUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class TasksToDoService {

    private static final Logger logger = LoggerFactory.getLogger(TasksToDoService.class);

    private final TaskToDoUtils utils;

    public TasksToDoService(TaskToDoUtils utils) {
        this.utils = utils;
    }

    public List<TasksToDoModel> getAllWorkflows(){
        logger.debug("Fetching all workflows from utils");
        return utils.readWorkflowsForTasksToDo();
    }

    public List<Map<String, Object>> getAllWorkflowsWithCases() {
        return utils.getMergedWorkflowsWithCases();
    }


    public Map<String, Object> getWorkflowWithCasesByName(String workflowName) {
        logger.info("Filtering workflow by name: {}", workflowName);
        return utils.getMergedWorkflowByName(workflowName);
    }

    public List<Map<String, Object>> getMergedWorkflowsWithCasesFromFile() {
        logger.info("Fetching merged workflows with cases directly from JSON file");
        return utils.readMergedWorkflowsWithCasesFromFile();
    }

    public List<Map<String, Object>> getMergedWorkflowsByIdParam(String workflowId) {
        logger.info("Getting workflows by ID param: {}", workflowId);
        return utils.getMergedWorkflowsByIdParam(workflowId);
    }

    public List<Map<String, Object>> getMergedWorkflowsByName(String workflowName) {
        logger.info("Getting workflows by name: {}", workflowName);
        return utils.getMergedWorkflowsByName(workflowName);
    }







}