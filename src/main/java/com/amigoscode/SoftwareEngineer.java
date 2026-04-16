package com.amigoscode;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
/**
 * Represents a software engineer entity for persistence.
 *
 * This class maps to a database entity and contains identifying and descriptive
 * information about a software engineer including id, name, technology stack,
 * and a textual recommendation for a learning path.
 */
public class SoftwareEngineer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String techStack;
    @Column(columnDefinition = "TEXT")
    private String learningPathRecommendation;

    /**
     * Default no-argument constructor required by JPA.
     */
    public SoftwareEngineer() {
    }

    /**
     * Constructs a SoftwareEngineer with all properties.
     *
     * @param id                          the unique identifier of the software engineer, may be null for new entities
     * @param name                        the name of the software engineer
     * @param techStack                   the technology stack the software engineer uses or specializes in
     * @param learningPathRecommendation  a textual recommendation for the software engineer's learning path
     */
    public SoftwareEngineer(Integer id,
                            String name,
                            String techStack, String learningPathRecommendation) {
        this.id = id;
        this.name = name;
        this.techStack = techStack;
        this.learningPathRecommendation = learningPathRecommendation;
    }

    /**
     * Returns the identifier of this software engineer.
     *
     * @return the id, or null if not yet assigned
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the identifier of this software engineer.
     *
     * @param id the id to set
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * Returns the name of the software engineer.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the software engineer.
     *
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the technology stack associated with the software engineer.
     *
     * @return the tech stack
     */
    public String getTechStack() {
        return techStack;
    }

    /**
     * Sets the technology stack for the software engineer.
     *
     * @param techStack the tech stack to set
     */
    public void setTechStack(String techStack) {
        this.techStack = techStack;
    }

    /**
     * Returns the learning path recommendation for the software engineer.
     *
     * @return the learning path recommendation as text
     */
    public String getLearningPathRecommendation() {
        return learningPathRecommendation;
    }

    /**
     * Sets the learning path recommendation for the software engineer.
     *
     * @param learningPathRecommendation the recommendation text to set
     */
    public void setLearningPathRecommendation(String learningPathRecommendation) {
        this.learningPathRecommendation = learningPathRecommendation;
    }

    /**
     * Compares this SoftwareEngineer to another object for equality.
     *
     * Two SoftwareEngineer instances are considered equal if they are of the same class
     * and all their properties (id, name, techStack, learningPathRecommendation) are equal.
     *
     * @param o the object to compare with
     * @return true if the given object is equal to this instance, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SoftwareEngineer that = (SoftwareEngineer) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(techStack, that.techStack) && Objects.equals(learningPathRecommendation, that.learningPathRecommendation);
    }

    /**
     * Computes the hash code for this SoftwareEngineer.
     *
     * The hash code is computed based on the id, name, techStack, and learningPathRecommendation fields.
     *
     * @return the computed hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(id, name, techStack, learningPathRecommendation);
    }
}