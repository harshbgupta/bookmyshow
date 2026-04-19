package com.kritsn.bookmyshow.api;

import com.kritsn.bookmyshow.service.ShowManagementService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/shows")
public class ShowManagementController {

    private final ShowManagementService showManagementService;

    public ShowManagementController(ShowManagementService showManagementService) {
        this.showManagementService = showManagementService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateShowResponse createShow(@RequestBody @Valid CreateShowRequest request) {
        return showManagementService.createShow(request);
    }

    @PutMapping("/{showId}")
    public String updateShow(@PathVariable Long showId, @RequestBody @Valid CreateShowRequest request) {
        showManagementService.updateShow(showId, request);
        return "Show updated successfully";
    }

    @DeleteMapping("/{showId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteShow(@PathVariable Long showId) {
        showManagementService.deleteShow(showId);
    }
}

