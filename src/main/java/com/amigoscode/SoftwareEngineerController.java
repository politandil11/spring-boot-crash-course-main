package com.amigoscode;

import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@RequestMapping("api/v1/software-engineers")
/**
 * REST controller that exposes endpoints to manage SoftwareEngineer resources.
 * <p>
 * Provides CRUD operations for software engineers, delegating business logic
 * to a SoftwareEngineerService instance.
 */
public class SoftwareEngineerController {

    private final SoftwareEngineerService softwareEngineerService;

    /**
     * Constructs a new SoftwareEngineerController with the given service.
     *
     * @param softwareEngineerService the service used to perform operations on software engineers
     */
    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService) {
        this.softwareEngineerService = softwareEngineerService;
    }

    @Operation(summary = "Get all software engineers")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "List of software engineers retrieved successfully"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping
    /**
     * Retrieves a list of all software engineers.
     *
     * @return a List of SoftwareEngineer objects representing all engineers
     */
    public List<SoftwareEngineer> getEngineers() {
        return softwareEngineerService.getAllSoftwareEngineers();
    }

    @Operation(summary = "Get a software engineer by id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Software engineer retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Software engineer not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("{id}")
    /**
     * Retrieves a software engineer by its identifier.
     *
     * @param id the identifier of the software engineer to retrieve
     * @return the SoftwareEngineer corresponding to the provided id
     */
    public SoftwareEngineer getEngineerById(
            @PathVariable Integer id
    ) {
        return softwareEngineerService.getSoftwareEngineerById(id);
    }


    @Operation(summary = "Add a new software engineer")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Software engineer created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping
    /**
     * Creates a new software engineer record.
     *
     * @param softwareEngineer the SoftwareEngineer object to be created
     */
    public void addNewSoftwareEngineer(
            @RequestBody SoftwareEngineer softwareEngineer
    ) {
        softwareEngineerService.insertSoftwareEngineer(softwareEngineer);
    }

    @Operation(summary = "Delete a software engineer by id")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Software engineer deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Software engineer not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @DeleteMapping("{id}")
    /**
     * Deletes an existing software engineer by its identifier.
     *
     * @param id the identifier of the software engineer to delete
     */
    public void deleteSoftwareEngineer(@PathVariable Integer id) {
        softwareEngineerService.deleteSoftwareEngineer(id);
    }

    @Operation(summary = "Update a software engineer by id")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Software engineer updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input"),
            @ApiResponse(responseCode = "404", description = "Software engineer not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PutMapping("{id}")
    /**
     * Updates an existing software engineer identified by id with new data.
     *
     * @param id               the identifier of the software engineer to update
     * @param softwareEngineer the SoftwareEngineer object containing updated fields
     */
    public void updateSoftwareEngineer(@PathVariable Integer id,
                                       @RequestBody SoftwareEngineer softwareEngineer) {
        softwareEngineerService.updateSoftwareEngineer(id, softwareEngineer);
    }
}