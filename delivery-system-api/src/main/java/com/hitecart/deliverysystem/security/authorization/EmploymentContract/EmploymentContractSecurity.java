package com.hitecart.deliverysystem.security.authorization.EmploymentContract;

import com.hitecart.deliverysystem.dao.EmploymentContractRepository;
import com.hitecart.deliverysystem.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component("employmentContractRepository")
@RequiredArgsConstructor
public class EmploymentContractSecurity {
    private final EmploymentContractRepository employmentContractRepository;

    public boolean isOwner(
            Integer contractId,
            Authentication authentication
    ) {

        if (contractId == null ||
                authentication == null ||
                !authentication.isAuthenticated()) {
            return false;
        }

        if (!(authentication.getPrincipal() instanceof User user)) {
            return false;
        }

        return employmentContractRepository.existsByIdAndDriver_Id(
                contractId,
                user.getId()
        );
    }
}

