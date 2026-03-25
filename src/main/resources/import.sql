INSERT INTO MEMBRO (nome, email, password, atribuicao) VALUES ('Maria Silva','marina.silva@hotmail.com', '$2a$10$kQzjkbwSh6t8wAslZV23meIXW1N8GcjuJBXZ2BdYOf9ClkzGLDsBa', 'GERENTE');
INSERT INTO MEMBRO (nome, email, password, atribuicao) VALUES ('Maria Santos','marina.santos@hotmail.com','$2a$10$kQzjkbwSh6t8wAslZV23meIXW1N8GcjuJBXZ2BdYOf9ClkzGLDsBa', 'FUNCIONARIO');
INSERT INTO MEMBRO (nome, email, password, atribuicao) VALUES ('Maria Victor','joao.victors@hotmail.com','$2a$10$kQzjkbwSh6t8wAslZV23meIXW1N8GcjuJBXZ2BdYOf9ClkzGLDsBa', 'FUNCIONARIO');

INSERT INTO role (authority) VALUES ('ROLE_GERENTE');
INSERT INTO role (authority) VALUES ('ROLE_FUNCIONARIO');

INSERT INTO membro_role (membro_id, role_id) VALUES (1,1);
INSERT INTO membro_role (membro_id, role_id) VALUES (2,2);