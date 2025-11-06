package com.axa.xl.data.intake.service;

import com.axa.xl.data.intake.models.AccountInformationModel;
import com.axa.xl.data.intake.utils.AccountInformationUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AccountInformationService {

    private static final Logger logger = LoggerFactory.getLogger(AccountInformationService.class);
    private final AccountInformationUtils utils;

    public AccountInformationService(AccountInformationUtils utils) {
        this.utils = utils;
    }

    public AccountInformationModel getUserLoginInfo() {
        logger.debug("Fetching account information from utils");
        return utils.readAccountInformation();
    }
}
