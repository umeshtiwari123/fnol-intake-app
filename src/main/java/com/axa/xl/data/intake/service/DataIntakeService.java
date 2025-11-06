package com.axa.xl.data.intake.service;

import com.axa.xl.data.intake.models.DataIntakeUserModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DataIntakeService {

    @Autowired
    private DataIntakeUserModel dataIntakeUserModel;
}
