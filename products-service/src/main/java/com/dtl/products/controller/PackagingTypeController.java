package com.dtl.products.controller;


import com.dtl.products.dtos.PackagingRequest;
import com.dtl.products.dtos.PackagingResponse;
import com.dtl.products.service.PackagingTypeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/packagings")
@RequiredArgsConstructor
public class PackagingTypeController {

    private final PackagingTypeService packagingTypeService;

    @GetMapping
    public ResponseEntity<List<PackagingResponse>> getAll() {
        return ResponseEntity.ok(packagingTypeService.findAll());
    }

    @PostMapping
    public ResponseEntity<PackagingResponse> create(@Valid @RequestBody PackagingRequest request) {
        PackagingResponse response = packagingTypeService.create(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping("/{d}")
    public ResponseEntity<PackagingResponse> getById(@PathVariable Long d) {
        return ResponseEntity.ok(packagingTypeService.findById(d));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        packagingTypeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
