package com.example.zoo.service;

import com.example.zoo.identityMap.IdentityMap;
import com.example.zoo.mapper.ZooAreaMapper;
import com.example.zoo.model.ZooArea;
import com.example.zoo.unitofwork.UnitOfWork;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZooAreaService {

    private final ZooAreaMapper zooAreaMapper;
    private final UnitOfWork unitOfWork;
    private final IdentityMap<ZooArea> zooAreaIdentityMap;

    @Autowired
    public ZooAreaService(ZooAreaMapper zooAreaMapper, UnitOfWork unitOfWork, IdentityMap<ZooArea> zooAreaIdentityMap) {
        this.zooAreaMapper = zooAreaMapper;
        this.unitOfWork = unitOfWork;
        this.zooAreaIdentityMap = zooAreaIdentityMap;
    }

    public List<ZooArea> getAllZooAreas() {
        return zooAreaMapper.findAll();
    }

    public ZooArea getZooAreaById(Long id) {
        if (zooAreaIdentityMap.contains(id)) {
           //return zooAreaIdentityMap.get(id);
        }

        ZooArea zooArea = zooAreaMapper.findById(id);
        if (zooArea != null) {
            zooAreaIdentityMap.add(id, zooArea);
        }
        return zooArea;
    }

    public ZooArea saveZooArea(ZooArea zooArea) {
        unitOfWork.registerNew(zooArea);
        unitOfWork.commit();
        zooAreaIdentityMap.add(zooArea.getId(), zooArea);
        return zooArea;
    }

    public void deleteZooAreaById(Long id) {
        ZooArea zooArea = getZooAreaById(id);
        if (zooArea != null) {
            unitOfWork.registerDeleted(zooArea);
            unitOfWork.commit();
            zooAreaIdentityMap.remove(id);
        }
    }
}
