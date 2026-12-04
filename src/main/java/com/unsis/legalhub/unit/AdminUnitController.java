package com.unsis.legalhub.unit;

import com.unsis.legalhub.unit.dto.UnitRequest;
import com.unsis.legalhub.unit.dto.UnitResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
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
@RequestMapping("/api/v1/admin/units")
@SecurityRequirement(name = "bearerAuth")
public class AdminUnitController {

    private final UnitService unitService;

    public AdminUnitController(UnitService unitService) {
        this.unitService = unitService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UnitResponse create(@Valid @RequestBody UnitRequest request) {
        return unitService.create(request);
    }

    @PutMapping("/{unitId}")
    public UnitResponse update(
            @PathVariable Long unitId,
            @Valid @RequestBody UnitRequest request) {
        return unitService.update(unitId, request);
    }

    @DeleteMapping("/{unitId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long unitId) {
        unitService.delete(unitId);
    }
}
