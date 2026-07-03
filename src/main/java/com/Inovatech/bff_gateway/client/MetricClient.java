package com.Inovatech.bff_gateway.client;

import com.Inovatech.bff_gateway.dto.metric.MetricResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(
        name = "metrics-service",
        url = "http://localhost:9095"
)
public interface MetricClient {

    @GetMapping("/api/metrics")
    List<MetricResponse> getMetrics();

}