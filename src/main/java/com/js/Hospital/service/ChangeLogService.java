package com.js.Hospital.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.js.Hospital.model.ChangeLog;
import com.js.Hospital.repository.ChangeLogRepository;

@Service
public class ChangeLogService {
    @Autowired
    private ChangeLogRepository changeLogRepository;

    public void logChange(String entityName, Long entityId, String action, String changedBy, String changeDetails) {
        ChangeLog log = new ChangeLog();
        log.setEntityName(entityName);
        log.setEntityId(entityId);
        log.setAction(action);
        log.setChangedBy(changedBy);
        log.setTimestamp(LocalDateTime.now());
        log.setChangeDetails(changeDetails);
        changeLogRepository.save(log);
    }
}
