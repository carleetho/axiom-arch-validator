package io.axiom.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * JPA entity representing a validation run.
 */
@Entity
@Table(name = "validation_runs")
public class ValidationRun {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "roadmap_id")
    private Roadmap roadmap;

    @Column(nullable = false, length = 50)
    private String status;

    @Column(name = "total_violations", nullable = false)
    private Integer totalViolations;

    @Column(name = "blocking_violations", nullable = false)
    private Integer blockingViolations;

    @Column(name = "started_at", nullable = false)
    private LocalDateTime startedAt;

    @Column(name = "completed_at")
    private LocalDateTime completedAt;

    @Column(name = "repository_branch", length = 255)
    private String repositoryBranch;

    @Column(name = "repository_commit", length = 255)
    private String repositoryCommit;

    /**
     * Default constructor for JPA.
     */
    public ValidationRun() {
        // JPA requires default constructor
        this.status = "COMPLETED";
        this.totalViolations = 0;
        this.blockingViolations = 0;
        this.startedAt = LocalDateTime.now();
    }

    /**
     * Creates a new ValidationRun.
     *
     * @param project project
     * @param user user who ran validation
     * @param roadmap roadmap used
     * @param status validation status
     * @param totalViolations total violations count
     * @param blockingViolations blocking violations count
     */
    public ValidationRun(
            final Project project,
            final User user,
            final Roadmap roadmap,
            final String status,
            final Integer totalViolations,
            final Integer blockingViolations) {
        this.project = project;
        this.user = user;
        this.roadmap = roadmap;
        this.status = status;
        this.totalViolations = totalViolations;
        this.blockingViolations = blockingViolations;
        this.startedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(final Project project) {
        this.project = project;
    }

    public User getUser() {
        return user;
    }

    public void setUser(final User user) {
        this.user = user;
    }

    public Roadmap getRoadmap() {
        return roadmap;
    }

    public void setRoadmap(final Roadmap roadmap) {
        this.roadmap = roadmap;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(final String status) {
        this.status = status;
    }

    public Integer getTotalViolations() {
        return totalViolations;
    }

    public void setTotalViolations(final Integer totalViolations) {
        this.totalViolations = totalViolations;
    }

    public Integer getBlockingViolations() {
        return blockingViolations;
    }

    public void setBlockingViolations(final Integer blockingViolations) {
        this.blockingViolations = blockingViolations;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(final LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(final LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    public String getRepositoryBranch() {
        return repositoryBranch;
    }

    public void setRepositoryBranch(final String repositoryBranch) {
        this.repositoryBranch = repositoryBranch;
    }

    public String getRepositoryCommit() {
        return repositoryCommit;
    }

    public void setRepositoryCommit(final String repositoryCommit) {
        this.repositoryCommit = repositoryCommit;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        final ValidationRun that = (ValidationRun) obj;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
