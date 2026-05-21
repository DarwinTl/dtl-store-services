package com.dtl.products.controller;


import com.dtl.products.dtos.MeasurementUnitRequest;
import com.dtl.products.dtos.MeasurementUnitResponse;
import com.dtl.products.service.MeasurementUnitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/units")
@RequiredArgsConstructor
public class MeasurementUnitController {

    private final MeasurementUnitService measurementUnitService;

    @GetMapping
    public ResponseEntity<List<MeasurementUnitResponse>> getAllMeasurementUnits() {
        return ResponseEntity.ok(measurementUnitService.findAll());
    }

    @PostMapping
    public ResponseEntity<MeasurementUnitResponse> create(@Valid @RequestBody MeasurementUnitRequest request) {
        MeasurementUnitResponse response = measurementUnitService.create(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MeasurementUnitResponse> getMeasurementUnit(@PathVariable Long id) {
        return ResponseEntity.ok(measurementUnitService.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMeasurementUnit(@PathVariable Long id) {
        measurementUnitService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
