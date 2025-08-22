package com.example.zoo.service;

import com.example.zoo.identityMap.IdentityMap;
import com.example.zoo.mapper.FeedingEventMapper;
import com.example.zoo.model.FeedingEvent;
import com.example.zoo.model.Animal;
import com.example.zoo.unitofwork.UnitOfWork;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class FeedingEventService {

    private final FeedingEventMapper feedingEventMapper;
    private final UnitOfWork unitOfWork;
    private final IdentityMap<FeedingEvent> feedingEventIdentityMap;

    @Autowired
    public FeedingEventService(FeedingEventMapper feedingEventMapper, UnitOfWork unitOfWork, IdentityMap<FeedingEvent> feedingEventIdentityMap) {
        this.feedingEventMapper = feedingEventMapper;
        this.unitOfWork = unitOfWork;
        this.feedingEventIdentityMap = feedingEventIdentityMap;
    }
    @Transactional
    public FeedingEvent createFeedingEvent(Long animalId, String dietType, LocalDateTime feedingTime) {

        FeedingEvent feedingEvent = new FeedingEvent();
        feedingEvent.setDietType(dietType);
        feedingEvent.setEventTimeFrom(feedingTime);
        feedingEvent.setEventTimeTo(feedingTime.plusHours(1));
        feedingEvent.setDescription("Feeding event for animal ID " + animalId);
        feedingEvent.setPassed(false);

        unitOfWork.registerNew(feedingEvent);
        unitOfWork.commit();

        feedingEventIdentityMap.add(feedingEvent.getEventId(), feedingEvent);
        return feedingEvent;
    }

    public FeedingEvent findById(Long id) {
        if (feedingEventIdentityMap.contains(id)) {
            return feedingEventIdentityMap.get(id);
        }

        FeedingEvent feedingEvent = feedingEventMapper.findById(id);
        if (feedingEvent != null) {
            feedingEventIdentityMap.add(id, feedingEvent);
        }
        return feedingEvent;
    }

    public void deleteById(Long id) {
        FeedingEvent feedingEvent = findById(id);
        if (feedingEvent != null) {
            unitOfWork.registerDeleted(feedingEvent);
            unitOfWork.commit();
            feedingEventIdentityMap.remove(id);
        }
    }
}
