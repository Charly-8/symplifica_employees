package com.symplifica.employee_api.service.api;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class OpenStreetMapClient {
    private final RestClient restClient;

    public OpenStreetMapClient() {
        this.restClient = RestClient.builder()
                .baseUrl("https://nominatim.openstreetmap.org")
                .defaultHeaders(headers -> {
                    headers.set(HttpHeaders.USER_AGENT, "EmployeeManagementApp/1.0 (carlosalbertoguzmancenteno@gmail.com)");
                    headers.setAccept(List.of(MediaType.APPLICATION_JSON));
                })
                .build();
    }

    public List<OpenStreetMapResponse> requestOpenStreetMap(String city) {
        return restClient.get()
                .uri("/search?q={city}&format=json&limit=1", city)
                .retrieve()
                .body(new ParameterizedTypeReference<List<OpenStreetMapResponse>>() {});
    }
}
