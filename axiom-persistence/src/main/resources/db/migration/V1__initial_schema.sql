-- AXIOM Persistence Layer - Initial Schema
-- Supports validation history, projects, users, and roadmap configurations

-- Projects table
CREATE TABLE projects (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    repository_url VARCHAR(500),
    roadmap_id VARCHAR(255),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_projects_name UNIQUE (name)
);

CREATE INDEX idx_projects_roadmap_id ON projects(roadmap_id);
CREATE INDEX idx_projects_created_at ON projects(created_at);

-- Users table (for future authentication)
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_users_username UNIQUE (username),
    CONSTRAINT uk_users_email UNIQUE (email)
);

CREATE INDEX idx_users_email ON users(email);

-- Project members (many-to-many relationship)
CREATE TABLE IF NOT EXISTS project_members (
    id BIGSERIAL PRIMARY KEY,
    project_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    role VARCHAR(50) NOT NULL DEFAULT 'MEMBER',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_project_members_project FOREIGN KEY (project_id) 
        REFERENCES projects(id) ON DELETE CASCADE,
    CONSTRAINT fk_project_members_user FOREIGN KEY (user_id) 
        REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT uk_project_members_project_user UNIQUE (project_id, user_id)
);

CREATE INDEX idx_project_members_project_id ON project_members(project_id);
CREATE INDEX idx_project_members_user_id ON project_members(user_id);

-- Roadmaps table (stored configurations)
CREATE TABLE IF NOT EXISTS roadmaps (
    id VARCHAR(255) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    version VARCHAR(50) NOT NULL,
    description TEXT,
    content TEXT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_roadmaps_name ON roadmaps(name);
CREATE INDEX idx_roadmaps_version ON roadmaps(version);

-- Validation runs table
CREATE TABLE IF NOT EXISTS validation_runs (
    id BIGSERIAL PRIMARY KEY,
    project_id BIGINT NOT NULL,
    user_id BIGINT,
    roadmap_id VARCHAR(255),
    status VARCHAR(50) NOT NULL DEFAULT 'COMPLETED',
    total_violations INTEGER NOT NULL DEFAULT 0,
    blocking_violations INTEGER NOT NULL DEFAULT 0,
    started_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    completed_at TIMESTAMP,
    repository_branch VARCHAR(255),
    repository_commit VARCHAR(255),
    CONSTRAINT fk_validation_runs_project FOREIGN KEY (project_id) 
        REFERENCES projects(id) ON DELETE CASCADE,
    CONSTRAINT fk_validation_runs_user FOREIGN KEY (user_id) 
        REFERENCES users(id) ON DELETE SET NULL,
    CONSTRAINT fk_validation_runs_roadmap FOREIGN KEY (roadmap_id) 
        REFERENCES roadmaps(id) ON DELETE SET NULL
);

CREATE INDEX idx_validation_runs_project_id ON validation_runs(project_id);
CREATE INDEX idx_validation_runs_user_id ON validation_runs(user_id);
CREATE INDEX idx_validation_runs_started_at ON validation_runs(started_at);
CREATE INDEX idx_validation_runs_status ON validation_runs(status);

-- Violations table
CREATE TABLE IF NOT EXISTS violations (
    id BIGSERIAL PRIMARY KEY,
    validation_run_id BIGINT NOT NULL,
    rule_name VARCHAR(255) NOT NULL,
    module_name VARCHAR(255) NOT NULL,
    message TEXT NOT NULL,
    file_path VARCHAR(500),
    line_number INTEGER,
    severity VARCHAR(50) NOT NULL DEFAULT 'WARNING',
    blocking BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT fk_violations_validation_run FOREIGN KEY (validation_run_id) 
        REFERENCES validation_runs(id) ON DELETE CASCADE
);

CREATE INDEX idx_violations_validation_run_id ON violations(validation_run_id);
CREATE INDEX idx_violations_rule_name ON violations(rule_name);
CREATE INDEX idx_violations_severity ON violations(severity);
CREATE INDEX idx_violations_blocking ON violations(blocking);

-- Module statuses table
CREATE TABLE IF NOT EXISTS module_statuses (
    id BIGSERIAL PRIMARY KEY,
    validation_run_id BIGINT NOT NULL,
    module_name VARCHAR(255) NOT NULL,
    status VARCHAR(50) NOT NULL,
    violations_count INTEGER NOT NULL DEFAULT 0,
    CONSTRAINT fk_module_statuses_validation_run FOREIGN KEY (validation_run_id) 
        REFERENCES validation_runs(id) ON DELETE CASCADE,
    CONSTRAINT uk_module_statuses_run_module UNIQUE (validation_run_id, module_name)
);

CREATE INDEX idx_module_statuses_validation_run_id ON module_statuses(validation_run_id);
CREATE INDEX idx_module_statuses_module_name ON module_statuses(module_name);
