package com.example.zoo.listener;

import com.example.zoo.model.Visitor;
import com.example.zoo.service.VisitorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class LoginListener {

    private final VisitorService visitorService;

    @Autowired
    public LoginListener(VisitorService visitorService) {
        this.visitorService = visitorService;
    }

    @EventListener
    public void onLogin(AuthenticationSuccessEvent event) {
        String username = event.getAuthentication().getName();
        LocalDate currentDate = LocalDate.now();

        Visitor newVisitor = new Visitor();
        newVisitor.setDateOfVisit(currentDate);

        visitorService.save(newVisitor);
    }
}
