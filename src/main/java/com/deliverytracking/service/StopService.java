package com.deliverytracking.service;

import com.deliverytracking.entity.Stop;
import com.deliverytracking.enums.StopStatus;
import com.deliverytracking.repository.StopRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.deliverytracking.enums.FailureReason;
import com.deliverytracking.exception.ResourceNotFoundException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StopService {

    private final StopRepository stopRepository;

    public Stop createStop(Stop stop) {

        stop.setStatus(StopStatus.PENDING);

        return stopRepository.save(stop);
    }

    public List<Stop> getStopsByRoute(Long routeId) {

        return stopRepository.findByRouteId(routeId);
    }
    public Stop markDelivered(Long stopId) {

        Stop stop = stopRepository.findById(stopId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Stop not found"));

        stop.setStatus(StopStatus.DELIVERED);

        return stopRepository.save(stop);
    }
    public Stop markFailed(
            Long stopId,
            FailureReason reason) {

        Stop stop = stopRepository.findById(stopId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Stop not found"));

        stop.setStatus(StopStatus.FAILED);

        stop.setFailureReason(reason);

        return stopRepository.save(stop);
    }
}