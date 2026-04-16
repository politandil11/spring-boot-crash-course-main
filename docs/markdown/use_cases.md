## Use case: GET

**Objective**: Hello World endpoint - Returns a Hello World string

**Actors**: System user

**Preconditions**: The Spring Boot application is running and the Application controller is available.

**Main flow**:
1. System user sends an HTTP GET request to the root path.
2. The helloWorld() controller method executes and returns the plain text "Hello World Spring Boot".

**Postconditions**: A plain text greeting "Hello World Spring Boot" is returned to the caller.

**Possible errors**: 500: Internal server error

**Related endpoint**:
### GET /
Traceability: Controller=Application.java | Method=helloWorld | Mapping=@GetMapping

**Request (Contract)**:
```json
{
  "bodyType": "null",
  "bodySchema": null,
  "parametros": {}
}
```

**Response (Contract)**:
```json
{
  "responseType": "String",
  "responseSchema": null
}
```

## Use case: GET /api/v1/software-engineers

**Objective**: Get all software engineers

**Actors**: System user

**Preconditions**: SoftwareEngineerController is constructed with a SoftwareEngineerService instance available.

**Main flow**:
1. System user sends an HTTP GET request to /api/v1/software-engineers; the getEngineers() method calls softwareEngineerService.getAllSoftwareEngineers() and returns the result.

**Postconditions**: A List of SoftwareEngineer objects is returned to the caller.

**Possible errors**: 200: List of software engineers retrieved successfully; 500: Internal server error

**Related endpoint**:
### GET /api/v1/software-engineers
Traceability: Controller=SoftwareEngineerController.java | Method=getEngineers | Mapping=@GetMapping

**Request (Contract)**:
```json
{
  "bodyType": "null",
  "bodySchema": null,
  "parametros": {}
}
```

**Response (Contract)**:
```json
{
  "responseType": "List(SoftwareEngineer)",
  "responseSchema": null
}
```

## Use case: GET /api/v1/software-engineers/{id}

**Objective**: Get a software engineer by id

**Actors**: System user

**Preconditions**: SoftwareEngineerController is constructed with a SoftwareEngineerService instance available.

**Main flow**:
1. System user sends an HTTP GET request to /api/v1/software-engineers/{id} with an Integer id; the getEngineerById(Integer id) method calls softwareEngineerService.getSoftwareEngineerById(id) and returns the SoftwareEngineer.

**Postconditions**: The SoftwareEngineer corresponding to the provided id is returned.

**Possible errors**: 200: Software engineer retrieved successfully; 404: Software engineer not found; 500: Internal server error

**Related endpoint**:
### GET /api/v1/software-engineers/{id}
Traceability: Controller=SoftwareEngineerController.java | Method=getEngineerById | Mapping=@GetMapping("{id}")

**Request (Contract)**:
```json
{
  "bodyType": "null",
  "bodySchema": null,
  "parametros": {
    "id": "Integer"
  }
}
```

**Response (Contract)**:
```json
{
  "responseType": "SoftwareEngineer",
  "responseSchema": null
}
```

## Use case: POST /api/v1/software-engineers

**Objective**: Add a new software engineer

**Actors**: System user

**Preconditions**: SoftwareEngineerController is constructed with a SoftwareEngineerService instance available.

**Main flow**:
1. System user sends an HTTP POST request to /api/v1/software-engineers with a SoftwareEngineer in the request body; addNewSoftwareEngineer(SoftwareEngineer softwareEngineer) calls softwareEngineerService.insertSoftwareEngineer(softwareEngineer).

**Postconditions**: The SoftwareEngineer is passed to the service for insertion; the controller responds indicating creation.

**Possible errors**: 201: Software engineer created successfully; 400: Invalid input; 500: Internal server error

**Related endpoint**:
### POST /api/v1/software-engineers
Traceability: Controller=SoftwareEngineerController.java | Method=addNewSoftwareEngineer | Mapping=@PostMapping

**Request (Contract)**:
```json
{
  "bodyType": "SoftwareEngineer",
  "bodySchema": null,
  "parametros": {}
}
```

**Response (Contract)**:
```json
{
  "responseType": "void",
  "responseSchema": null
}
```

## Use case: DELETE /api/v1/software-engineers/{id}

**Objective**: Delete a software engineer by id

**Actors**: System user

**Preconditions**: SoftwareEngineerController is constructed with a SoftwareEngineerService instance available.

**Main flow**:
1. System user sends an HTTP DELETE request to /api/v1/software-engineers/{id} with an Integer id; deleteSoftwareEngineer(Integer id) calls softwareEngineerService.deleteSoftwareEngineer(id).

**Postconditions**: The specified SoftwareEngineer is deleted via the service; the controller responds indicating no content.

**Possible errors**: 204: Software engineer deleted successfully; 404: Software engineer not found; 500: Internal server error

**Related endpoint**:
### DELETE /api/v1/software-engineers/{id}
Traceability: Controller=SoftwareEngineerController.java | Method=deleteSoftwareEngineer | Mapping=@DeleteMapping("{id}")

**Request (Contract)**:
```json
{
  "bodyType": "null",
  "bodySchema": null,
  "parametros": {
    "id": "Integer"
  }
}
```

**Response (Contract)**:
```json
{
  "responseType": "void",
  "responseSchema": null
}
```

## Use case: PUT /api/v1/software-engineers/{id}

**Objective**: Update a software engineer by id

**Actors**: System user

**Preconditions**: SoftwareEngineerController is constructed with a SoftwareEngineerService instance available.

**Main flow**:
1. System user sends an HTTP PUT request to /api/v1/software-engineers/{id} with an Integer id and a SoftwareEngineer in the body; updateSoftwareEngineer(Integer id, SoftwareEngineer softwareEngineer) calls softwareEngineerService.updateSoftwareEngineer(id, softwareEngineer).

**Postconditions**: The specified SoftwareEngineer is updated via the service; the controller responds indicating no content.

**Possible errors**: 204: Software engineer updated successfully; 400: Invalid input; 404: Software engineer not found; 500: Internal server error

**Related endpoint**:
### PUT /api/v1/software-engineers/{id}
Traceability: Controller=SoftwareEngineerController.java | Method=updateSoftwareEngineer | Mapping=@PutMapping("{id}")

**Request (Contract)**:
```json
{
  "bodyType": "SoftwareEngineer",
  "bodySchema": null,
  "parametros": {
    "id": "Integer"
  }
}
```

**Response (Contract)**:
```json
{
  "responseType": "void",
  "responseSchema": null
}
```

Coverage: 6 use cases were generated for 6 endpoints (1:1).