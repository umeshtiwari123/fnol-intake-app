package com.axa.xl.data.intake.controller;

import com.axa.xl.data.intake.exception.DataNotFoundException;
import com.axa.xl.data.intake.models.AccountInformationModel;
import com.axa.xl.data.intake.models.CasesListModel;
import com.axa.xl.data.intake.models.TasksToDoModel;
import com.axa.xl.data.intake.service.AccountInformationService;
import com.axa.xl.data.intake.service.CasesListService;
import com.axa.xl.data.intake.service.DataIntakeService;
import com.axa.xl.data.intake.service.TasksToDoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/v1/users")
public class DataIntakeController {

    private static final Logger logger = LoggerFactory.getLogger(DataIntakeController.class);

    @Autowired
    private DataIntakeService dataIntakeService;

    @Autowired
    private TasksToDoService tasksToDoService;

    @Autowired
    private CasesListService casesListService;

    @Autowired
    private AccountInformationService accountInformationService;

    @GetMapping("userid/reviewer/workflow")
    public String DataIntake(){
        return "***Welcomne to Data Intake HITL Application by Dev team...!!";
    }

    @GetMapping("/accountInfo")
    public AccountInformationModel accountInformationModel() {
        logger.info("Received info for : /accountInfo");
        AccountInformationModel response = accountInformationService.getUserLoginInfo();
        logger.info("Responding with user data for {}", response.getEmail());
        return response;
    }

    @GetMapping("/casesList")
    public List<CasesListModel> getAllCasesList(){
        logger.info("Received request for : /casesList");
        List<CasesListModel> workflows = casesListService.getAllWorkflows();

        if(workflows.isEmpty()){
            throw new DataNotFoundException("No Workflows Found!");
        }
        return workflows;
    }


    @GetMapping("/userid/tasksToDo")
    public List<TasksToDoModel> getAllTasksToDo(){
        logger.info("Received Request for : /tasksToDo");
        List<TasksToDoModel> workflows = tasksToDoService.getAllWorkflows();

        if(workflows.isEmpty()){
            throw  new DataNotFoundException("No Workflows Found!");
        }
        return workflows;
    }


    @GetMapping("/userid/tasksToDoWithCases")
    public List<Map<String, Object>> getAllTasksToDoWithCases() {
        logger.info("Received request for /tasksToDoWithCases");
        List<Map<String, Object>> workflows = tasksToDoService.getAllWorkflowsWithCases();
        if (workflows.isEmpty()) {
            throw new DataNotFoundException("No workflows found!");
        }
        return workflows;
    }

    @GetMapping("/userid/tasksToDo/filterByWorkflow")
    public Map<String, Object> getWorkflowWithCasesByParam(@RequestParam String workflowName) {
        logger.info("Filtering workflow with cases by param: {}", workflowName);
        return tasksToDoService.getWorkflowWithCasesByName(workflowName);
    }

    @GetMapping("/mergedWorkflowsWithCases")
    public List<Map<String, Object>> getMergedWorkflowsWithCasesFromFile() {
        logger.info("Received request for /mergedWorkflowsWithCases");
        List<Map<String, Object>> workflows = tasksToDoService.getMergedWorkflowsWithCasesFromFile();

        if (workflows.isEmpty()) {
            throw new DataNotFoundException("No workflows found in mergedWorkflowsWithCases.json");
        }


        workflows.forEach(wf -> logger.info("Workflow: {}", wf.get("workflowName")));

        return workflows;
    }


    @GetMapping("/mergedWorkflowsWithCases/filterByWorkflowId")
    public List<Map<String, Object>> getMergedWorkflowsByIdParam(@RequestParam String workflowId) {
        logger.info("Received request for /mergedWorkflowsWithCases/filterByWorkflowId?workflowId={}", workflowId);

        List<Map<String, Object>> workflows = tasksToDoService.getMergedWorkflowsByIdParam(workflowId);

        if (workflows.isEmpty()) {
            throw new DataNotFoundException("No workflows found with ID: " + workflowId);
        }

        workflows.forEach(w -> logger.info("Found workflow: {}", w.get("workflowId")));

        return workflows;
    }


    @GetMapping("/mergedWorkflowsWithCases/filterByWorkflowName")
    public List<Map<String, Object>> getMergedWorkflowsByName(@RequestParam String workflowName) {
        logger.info("Received request for /mergedWorkflowsWithCases/filterByWorkflowName?workflowName={}", workflowName);

        List<Map<String, Object>> workflows = tasksToDoService.getMergedWorkflowsByName(workflowName);

        if (workflows.isEmpty()) {
            throw new DataNotFoundException("No workflows found with name: " + workflowName);
        }

        workflows.forEach(w -> logger.info("Found workflow: {}", w.get("workflowName")));

        return workflows;
    }



}
