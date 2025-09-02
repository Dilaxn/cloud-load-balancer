-- Insert initial users
INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'admin');
INSERT INTO users (username, password, role) VALUES ('user1', 'password1', 'user');
INSERT INTO users (username, password, role) VALUES ('user2', 'password2', 'user');

-- Insert initial files
INSERT INTO files (file_name, file_data, user_id) VALUES ('example1.txt', X'48656C6C6F20776F726C64', 2);
INSERT INTO files (file_name, file_data, user_id) VALUES ('example2.pdf', X'255044462D312E350A25E2E3CFD30A0A312030206F626A', 3);
