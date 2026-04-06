INSERT INTO role_master (id, name) VALUES (1, 'ADMIN');
INSERT INTO role_master (id, name) VALUES (2, 'ANALYST');
INSERT INTO role_master (id, name) VALUES (3, 'VIEWER');

INSERT INTO USER_MASTER (id, username, password, role)
VALUES (1, 'admin', '$2a$10$OmUcQl1gJjV6q7HjnX4AzefEdjKllofdctYtmnEpM1DLOU5xAO3p.', 1);

INSERT INTO USER_MASTER (id, username, password, role)
VALUES (2, 'analyst', '$2a$10$TD7uF1ayLClnBvNazowMyeuwC0i9oYhjygxJuZlZ.dGul095gZfKe', 2);

INSERT INTO USER_MASTER (id, username, password, role)
VALUES (3, 'viewer', '$2a$10$/otG.OdIFq5.AL8wKbQ4/eeWlvdUCXeG2CePWMYdW9Sdz4co/lY2a', 3);
