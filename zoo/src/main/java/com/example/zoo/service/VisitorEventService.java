package com.example.zoo.service;

import com.example.zoo.identityMap.IdentityMap;
import com.example.zoo.mapper.VisitorEventMapper;
import com.example.zoo.model.VisitorEvent;
import com.example.zoo.unitofwork.UnitOfWork;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VisitorEventService {

    private final VisitorEventMapper visitorEventMapper;
    private final UnitOfWork unitOfWork;
    private final IdentityMap<VisitorEvent> visitorEventIdentityMap;

    @Autowired
    public VisitorEventService(VisitorEventMapper visitorEventMapper, UnitOfWork unitOfWork, IdentityMap<VisitorEvent> visitorEventIdentityMap) {
        this.visitorEventMapper = visitorEventMapper;
        this.unitOfWork = unitOfWork;
        this.visitorEventIdentityMap = visitorEventIdentityMap;
    }

    public List<VisitorEvent> findAll() {
        return visitorEventMapper.findAll();
    }

    public VisitorEvent findById(Long id) {
        if (visitorEventIdentityMap.contains(id)) {
            return visitorEventIdentityMap.get(id);
        }

        VisitorEvent visitorEvent = visitorEventMapper.findById(id);
        if (visitorEvent != null) {
            visitorEventIdentityMap.add(id, visitorEvent);
        }
        return visitorEvent;
    }

    public VisitorEvent save(VisitorEvent visitorEvent) {
        unitOfWork.registerNew(visitorEvent);
        unitOfWork.commit();
        visitorEventIdentityMap.add(visitorEvent.getId(), visitorEvent);
        return visitorEvent;
    }

    public void deleteById(Long id) {
        VisitorEvent visitorEvent = findById(id);
        if (visitorEvent != null) {
            unitOfWork.registerDeleted(visitorEvent);
            unitOfWork.commit();
            visitorEventIdentityMap.remove(id);
        }
    }
}
