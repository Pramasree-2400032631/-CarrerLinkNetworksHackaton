package soa.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "profileservice")
public interface ProfileClient {

    @GetMapping("/profiles/{id}")
    Object getProfileById(@PathVariable Long id);
}