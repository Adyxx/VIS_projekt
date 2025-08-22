package com.example.zoo.service;

import com.example.zoo.identityMap.IdentityMap;
import com.example.zoo.mapper.VisitorMapper;
import com.example.zoo.model.Visitor;
import com.example.zoo.unitofwork.UnitOfWork;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class VisitorService {

    private final VisitorMapper visitorMapper;
    private final UnitOfWork unitOfWork;
    private final IdentityMap<Visitor> visitorIdentityMap;

    @Autowired
    public VisitorService(VisitorMapper visitorMapper, UnitOfWork unitOfWork, IdentityMap<Visitor> visitorIdentityMap) {
        this.visitorMapper = visitorMapper;
        this.unitOfWork = unitOfWork;
        this.visitorIdentityMap = visitorIdentityMap;
    }

    public List<Visitor> findAll() {
        return visitorMapper.findAll();
    }

    public Visitor findById(Long id) {
        if (visitorIdentityMap.contains(id)) {
            return visitorIdentityMap.get(id);
        }

        Visitor visitor = visitorMapper.findById(id);
        if (visitor != null) {
            visitorIdentityMap.add(id, visitor);
        }
        return visitor;
    }

    public Visitor save(Visitor visitor) {
        unitOfWork.registerNew(visitor);
        unitOfWork.commit();
        visitorIdentityMap.add(visitor.getId(), visitor);
        return visitor;
    }

    public void deleteById(Long id) {
        Visitor visitor = findById(id);
        if (visitor != null) {
            unitOfWork.registerDeleted(visitor);
            unitOfWork.commit();
            visitorIdentityMap.remove(id);
        }
    }

    public List<Object[]> getVisitorStatistics() {
        return visitorMapper.countVisitorsByDate();
    }
}

