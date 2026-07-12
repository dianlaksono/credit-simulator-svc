package com.bcadigital.credit.strategy;

import com.bcadigital.credit.exception.ValidationException;
import com.bcadigital.credit.model.InputData;

public interface InputStrategy {
    InputData getInput() throws ValidationException;
}
