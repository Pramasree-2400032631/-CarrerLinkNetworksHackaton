package soa.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "jobservice")
public interface JobClient {

    @GetMapping("/jobs/{id}")
    Object getJobById(@PathVariable Long id);
}