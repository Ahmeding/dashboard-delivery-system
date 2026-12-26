package com.hitecart.deliverysystem.services;

import java.util.Map;
import java.util.Set;

public interface AuditService {
    String getCreatorName(Integer createdBy);
    Map<Integer, String> getCreatorNames(Set<Integer> ids);
}
