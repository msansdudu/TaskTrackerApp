INSERT INTO users (username, password) VALUES ('intern', '$2a$10$oL2TkJzHcav3QttM2hdnpufE.Fov8UFVd03AC/yPsnR9yO96ilI6i') ON CONFLICT DO NOTHING;

INSERT INTO tasks (title, description, status) VALUES ('Create test task API', 'Implement the CRUD API for tasks', 'IN_PROGRESS') ON CONFLICT DO NOTHING;
INSERT INTO tasks (title, description, status) VALUES ('Write unit tests', 'Use JUnit 5 and Mockito', 'NEW') ON CONFLICT DO NOTHING;
