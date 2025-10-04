package com.simulation.banking.configurations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.simulation.banking.auth.models.entities.Roles;
import com.simulation.banking.auth.repositories.RoleRepository;
import com.simulation.banking.consts.AppConsts;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class DatabaseInitializer {

    @Autowired
    private RoleRepository roleRepository;

    @PostConstruct
    public void init(){
        initRoles();
    }

    private void initRoles(){
        if(roleRepository.count() == 0){
            log.info("INITIALIZING ROLE");

            Roles userRoles = new Roles();
            userRoles.setName(AppConsts.ADMIN_ROLES);
            roleRepository.save(userRoles);

            userRoles = new Roles();
            userRoles.setName(AppConsts.STAFF_ROLES);
            roleRepository.save(userRoles);

            userRoles = new Roles();
            userRoles.setName(AppConsts.USER_ROLES);
            roleRepository.save(userRoles);

            log.info("INITIALIZE COMPLETE!");
        }
    }
}
