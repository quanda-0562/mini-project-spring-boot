INSERT INTO department (name)
VALUES ('Engineering'), ('Human Resources'), ('Finance')
ON CONFLICT (name) DO NOTHING;
