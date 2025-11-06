package com.axa.xl.data.intake.service;

import com.axa.xl.data.intake.models.CasesListModel;
import com.axa.xl.data.intake.utils.CasesListUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CasesListService {

    private static final Logger logger = LoggerFactory.getLogger(CasesListService.class);

    private final CasesListUtils caseUtils;

    public CasesListService(CasesListUtils caseUtils){
        this.caseUtils = caseUtils;
    }

    public List<CasesListModel> getAllWorkflows(){
        logger.debug("Fetching all Workflows");
        return caseUtils.readWorkflowsForTasksToDo();
    }

}
