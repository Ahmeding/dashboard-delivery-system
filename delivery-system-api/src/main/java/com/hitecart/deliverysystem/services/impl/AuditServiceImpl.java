package com.hitecart.deliverysystem.services.impl;

import com.hitecart.deliverysystem.dao.UserRepository;
import com.hitecart.deliverysystem.model.User;
import com.hitecart.deliverysystem.services.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {
    private final UserRepository userRepository;

    @Override
    public String getCreatorName(Integer createdBy) {

        if (createdBy == null) {
            return "Unknown";
        }

        return userRepository.findById(createdBy)
                .map(user -> user.getFirstname()
                        + " " + user.getLastname())
                .orElse("Unknown");
    }

    @Override
    public Map<Integer, String> getCreatorNames(Set<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyMap();
        }

        return userRepository.findAllById(ids)
                .stream()
                .collect(Collectors.toMap(
                        User::getId,
                        user -> user.getFirstname()
                                + " " + user.getLastname()
                ));
    }
}
