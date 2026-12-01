package com.pinelabs.instore.configMigration.config;

import com.pinelabs.instore.configMigration.repository.auxi.AuxiParameterTblRepository;
import com.pinelabs.instore.configMigration.repository.auxi.entity.AuxiParameterTbl;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@Component
public class ConfigLoader {

    @Autowired
    AuxiParameterTblRepository auxiParameterTblRepository;

    private Map<String, String> auxiParamMap;

    public void loadInitialConfig() {
        loadAuxiParamDetailsInCache();
    }

    private void loadAuxiParamDetailsInCache() {

        List<AuxiParameterTbl> auxiParameterTblList = auxiParameterTblRepository.findAllByParameterNameNotNullAndParameterValueNotNull();

        auxiParamMap = new HashMap<>();
        for (AuxiParameterTbl auxiParameterTbl : auxiParameterTblList) {
            auxiParamMap.put(auxiParameterTbl.getParameterName(), auxiParameterTbl.getParameterValue());
        }
    }

}
