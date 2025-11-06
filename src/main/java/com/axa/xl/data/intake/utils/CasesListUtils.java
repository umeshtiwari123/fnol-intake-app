package com.axa.xl.data.intake.utils;

import com.axa.xl.data.intake.models.CasesListModel;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
public class CasesListUtils {

    public static final Logger logger = LoggerFactory.getLogger(CasesListUtils.class);

    private static final String JSON_PATH = "/casesList.json";

    public List<CasesListModel> readWorkflowsForTasksToDo(){
        try{
            logger.info("Reading workflows from {} ", JSON_PATH);
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = getClass().getResourceAsStream(JSON_PATH);


            if(is==null){
                logger.error("File Not Found : {}", JSON_PATH);
                throw new RuntimeException("Data Not Found at "+JSON_PATH);
            }

            List<CasesListModel> workflows = mapper.readValue(is, new TypeReference<List<CasesListModel>>() {});
            logger.info("Loaded {} workflows", workflows.size());
            return workflows;
        }catch (Exception e) {
            logger.error("Error reading workflows from JSON file: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to read workflows: " + e.getMessage(), e);
        }
    }
}
