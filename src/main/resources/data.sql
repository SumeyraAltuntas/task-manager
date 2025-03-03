-- Create "tasks" table based on the Task class
CREATE TABLE tasks (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,          -- Primary key, auto-incremented
    title VARCHAR(100) NOT NULL,                   -- Title, cannot be null, max 100 characters
    description VARCHAR(500),                      -- Description, optional, max 500 characters
    completed BOOLEAN NOT NULL DEFAULT FALSE,      -- Completed status, defaults to false
    due_date DATE                                  -- Due date, optional, must be today or in the future (app-level validation)
);

-- Insert tasks into the "tasks" table
INSERT INTO tasks (title, description, completed, due_date) VALUES
('Complete project documentation', 'Write all required documentation for the project', false, '2023-10-20'),
('Fix bug in login form', 'Investigate and fix issues with login form validation', true, '2023-10-15'),
('Review team pull requests', 'Check and review recent merge requests from the development team', false, '2023-11-01'),
('Prepare meeting slides', NULL, false, '2023-10-25');