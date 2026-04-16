package com.amigoscode;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SoftwareEngineerService {

    private final SoftwareEngineerRepository softwareEngineerRepository;
    private final AiService aiService;

    /**
     * Service responsible for operations related to SoftwareEngineer entities,
     * including retrieval, insertion, update, and deletion. This service also
     * integrates with an AI service to generate learning path recommendations
     * based on a software engineer's tech stack.
     */
    public SoftwareEngineerService(
            SoftwareEngineerRepository softwareEngineerRepository,
            AiService aiService
    ) {
        this.softwareEngineerRepository = softwareEngineerRepository;
        this.aiService = aiService;
    }

    /**
     * Retrieve all software engineers from the repository.
     *
     * @return a list containing all SoftwareEngineer instances stored in the repository
     */
    public List<SoftwareEngineer> getAllSoftwareEngineers() {
        return softwareEngineerRepository.findAll();
    }

    /**
     * Insert a new SoftwareEngineer into the repository. Before saving, this method
     * builds a prompt based on the engineer's tech stack and name, sends it to the AI
     * service to obtain a learning path recommendation, and sets the recommendation
     * on the SoftwareEngineer object.
     *
     * @param softwareEngineer the SoftwareEngineer instance to insert and enrich with recommendations
     */
    public void insertSoftwareEngineer(
            SoftwareEngineer softwareEngineer) {
        String prompt = """
                Based on the programming tech stack %s that %s has given
                Provide a full learning path and recommendations for this person.
                """.formatted(
                softwareEngineer.getTechStack(),
                softwareEngineer.getName()
        );
        String chatRes = aiService.chat(prompt);
        softwareEngineer.setLearningPathRecommendation(chatRes);
        softwareEngineerRepository.save(softwareEngineer);
    }

    /**
     * Retrieve a SoftwareEngineer by its identifier.
     *
     * @param id the identifier of the SoftwareEngineer to retrieve
     * @return the SoftwareEngineer with the provided id
     * @throws IllegalStateException if no SoftwareEngineer with the given id is found
     */
    public SoftwareEngineer getSoftwareEngineerById(
            Integer id) {
        return softwareEngineerRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException(
                        id + " not found"));
    }

    /**
     * Delete a SoftwareEngineer by its identifier. Verifies existence before attempting deletion.
     *
     * @param id the identifier of the SoftwareEngineer to delete
     * @throws IllegalStateException if no SoftwareEngineer with the given id is found
     */
    public void deleteSoftwareEngineer(Integer id) {
        boolean exists = softwareEngineerRepository.existsById(id);
        if (!exists) {
            throw new IllegalStateException(
                    id + " not found"
            );
        }
        softwareEngineerRepository.deleteById(id);
    }

    /**
     * Update an existing SoftwareEngineer with new values for name and tech stack.
     * The method looks up the existing entity by id, applies the updates, and saves it.
     *
     * @param id     the identifier of the SoftwareEngineer to update
     * @param update a SoftwareEngineer instance containing the new values for name and tech stack
     * @throws IllegalStateException if no SoftwareEngineer with the given id is found
     */
    public void updateSoftwareEngineer(Integer id,
                                       SoftwareEngineer update) {
        SoftwareEngineer softwareEngineer = softwareEngineerRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException(
                        id + " not found"));
        softwareEngineer.setName(update.getName());
        softwareEngineer.setTechStack(update.getTechStack());
        softwareEngineerRepository.save(softwareEngineer);
    }
}