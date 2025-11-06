package com.axa.xl.data.intake.utils;

import com.axa.xl.data.intake.exception.ResourceNotFoundException;
import com.axa.xl.data.intake.exception.ResourceNotFoundExceptionConstructor;
import com.axa.xl.data.intake.models.AccountInformationModel;
import com.axa.xl.data.intake.models.TasksToDoModel;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@Component
public class AccountInformationUtils {

    private static final Logger logger = LoggerFactory.getLogger(AccountInformationUtils.class);
    private static final String JSON_PATH = "/accountInformation.json";

    public AccountInformationModel readAccountInformation() {
        try {
            logger.info("Reading account info from {}", JSON_PATH);
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = getClass().getResourceAsStream(JSON_PATH);

            if (is == null) {
                logger.error("File Not Found: {}", JSON_PATH);
                throw new RuntimeException("Data not found at " + JSON_PATH);
            }

            AccountInformationModel model = mapper.readValue(is, AccountInformationModel.class);
            logger.info("Loaded account info for: {}", model.getEmail());
            return model;
        } catch (Exception e) {
            logger.error("Error reading account information from JSON", e);
            throw new RuntimeException(e);
        }
    }
}
