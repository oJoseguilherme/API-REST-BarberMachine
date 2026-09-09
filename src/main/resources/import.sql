-- This file allow to write SQL commands that will be emitted in test and dev.
-- The commands are commented as their support depends of the database
-- insert into myentity (id, field) values(1, 'field-1');
-- insert into myentity (id, field) values(2, 'field-2');
-- ===== USUARIOS (Autenticação) =====
-- Migrados para Keycloak (Removido do BD local)

-- ===== CLIENTES =====
INSERT INTO cliente (nome, email) VALUES ('Joao Silva', 'joao.silva@email.com');
INSERT INTO cliente (nome, email) VALUES ('Maria Souza', 'maria.souza@email.com');

-- ===== MARCAS =====
INSERT INTO marca (nome, paisOrigem) VALUES ('Wahl', 'Estados Unidos');
INSERT INTO marca (nome, paisOrigem) VALUES ('BaBylissPRO', 'Estados Unidos');
INSERT INTO marca (nome, paisOrigem) VALUES ('WMARK', 'China');
INSERT INTO marca (nome, paisOrigem) VALUES ('Kemei', 'China');
INSERT INTO marca (nome, paisOrigem) VALUES ('Andis', 'Estados Unidos');
INSERT INTO marca (nome, paisOrigem) VALUES ('Oster', 'Estados Unidos');
INSERT INTO marca (nome, paisOrigem) VALUES ('Taiff', 'Brasil');
INSERT INTO marca (nome, paisOrigem) VALUES ('Philco', 'Brasil');

-- ===== LÂMINAS =====
-- Lâminas existentes (marcas 1-4)
INSERT INTO lamina (marca_id, tipoLamina, tipoMaquina) VALUES (1, 1, 1);
INSERT INTO lamina (marca_id, tipoLamina, tipoMaquina) VALUES (1, 2, 2);
INSERT INTO lamina (marca_id, tipoLamina, tipoMaquina) VALUES (2, 1, 3);
INSERT INTO lamina (marca_id, tipoLamina, tipoMaquina) VALUES (2, 3, 4);
INSERT INTO lamina (marca_id, tipoLamina, tipoMaquina) VALUES (3, 4, 5);
INSERT INTO lamina (marca_id, tipoLamina, tipoMaquina) VALUES (4, 2, 2);
-- Novas lâminas (marcas 5-8)
INSERT INTO lamina (marca_id, tipoLamina, tipoMaquina) VALUES (5, 1, 1);
INSERT INTO lamina (marca_id, tipoLamina, tipoMaquina) VALUES (5, 3, 2);
INSERT INTO lamina (marca_id, tipoLamina, tipoMaquina) VALUES (6, 1, 1);
INSERT INTO lamina (marca_id, tipoLamina, tipoMaquina) VALUES (6, 4, 3);
INSERT INTO lamina (marca_id, tipoLamina, tipoMaquina) VALUES (7, 2, 1);
INSERT INTO lamina (marca_id, tipoLamina, tipoMaquina) VALUES (8, 2, 2);

-- ===== CARREGADORES =====
-- Carregadores existentes (marcas 1-4)
INSERT INTO carregador (DTYPE, marca_id, potenciaWatts, comprimentoCabo, possuiDock, indicadorLED) VALUES ('BASE', 1, 10.0, 1.5, true, true);
INSERT INTO carregador (DTYPE, marca_id, potenciaWatts, comprimentoCabo, tipoEntrada, compativelPowerBank) VALUES ('USB', 2, 12.0, 1.8, 'USB-C', true);
INSERT INTO carregador (DTYPE, marca_id, potenciaWatts, comprimentoCabo, possuiDock, indicadorLED) VALUES ('BASE', 3, 8.5, 1.2, false, true);
INSERT INTO carregador (DTYPE, marca_id, potenciaWatts, comprimentoCabo, tipoEntrada, compativelPowerBank) VALUES ('USB', 4, 15.0, 2.0, 'USB-A', false);
-- Novos carregadores (marcas 5-8)
INSERT INTO carregador (DTYPE, marca_id, potenciaWatts, comprimentoCabo, possuiDock, indicadorLED) VALUES ('BASE', 5, 12.0, 1.6, true, true);
INSERT INTO carregador (DTYPE, marca_id, potenciaWatts, comprimentoCabo, tipoEntrada, compativelPowerBank) VALUES ('USB', 6, 18.0, 2.5, 'USB-C', true);
INSERT INTO carregador (DTYPE, marca_id, potenciaWatts, comprimentoCabo, possuiDock, indicadorLED) VALUES ('BASE', 7, 9.0, 1.3, true, false);
INSERT INTO carregador (DTYPE, marca_id, potenciaWatts, comprimentoCabo, tipoEntrada, compativelPowerBank) VALUES ('USB', 8, 10.0, 1.5, 'USB-A', true);

-- ===== BATERIAS =====
-- Baterias existentes
INSERT INTO bateria (nome, capacidadeMAh, voltagem) VALUES ('Bateria Completa 1', 1500.0, 12.0);
INSERT INTO bateria (nome, capacidadeMAh, voltagem) VALUES ('Bateria Completa 2', 1800.0, 12.0);
INSERT INTO bateria (nome, capacidadeMAh, voltagem) VALUES ('Bateria Completa 3', 2000.0, 11.1);
INSERT INTO bateria (nome, capacidadeMAh, voltagem) VALUES ('Bateria Completa 4', 2200.0, 14.4);
-- Novas baterias
INSERT INTO bateria (nome, capacidadeMAh, voltagem) VALUES ('Lithium Ion Pro 5', 2500.0, 7.4);
INSERT INTO bateria (nome, capacidadeMAh, voltagem) VALUES ('NiMH Standard 6', 1200.0, 3.6);
INSERT INTO bateria (nome, capacidadeMAh, voltagem) VALUES ('LiFePO4 Turbo 7', 3000.0, 14.8);
INSERT INTO bateria (nome, capacidadeMAh, voltagem) VALUES ('Lithium Slim 8', 1600.0, 7.2);

-- ===== CORPOS DE MÁQUINA =====
-- Corpos existentes (baterias 1-4)
INSERT INTO corpomaquina (bateria_id, peso, potenciaMotor) VALUES (1, 0.35, 5.0);
INSERT INTO corpomaquina (bateria_id, peso, potenciaMotor) VALUES (2, 0.42, 6.5);
INSERT INTO corpomaquina (bateria_id, peso, potenciaMotor) VALUES (3, 0.38, 5.8);
INSERT INTO corpomaquina (bateria_id, peso, potenciaMotor) VALUES (4, 0.50, 7.0);
-- Novos corpos (baterias 5-8)
INSERT INTO corpomaquina (bateria_id, peso, potenciaMotor) VALUES (5, 0.28, 8.0);
INSERT INTO corpomaquina (bateria_id, peso, potenciaMotor) VALUES (6, 0.55, 9.5);
INSERT INTO corpomaquina (bateria_id, peso, potenciaMotor) VALUES (7, 0.40, 6.0);
INSERT INTO corpomaquina (bateria_id, peso, potenciaMotor) VALUES (8, 0.32, 5.5);

-- ===== MÁQUINAS =====
-- Máquinas existentes
INSERT INTO maquina (nome, marca_id, corpo_maquina_id, carregador_id, tipoMaquina, precoCusto, preco, estoque) VALUES ('Magic Clip Completa', 1, 1, 1, 1, 200.00, 450.00, 15);
INSERT INTO maquina (nome, marca_id, corpo_maquina_id, carregador_id, tipoMaquina, precoCusto, preco, estoque) VALUES ('FX One Trimmer', 2, 2, 2, 2, 300.00, 600.00, 10);
INSERT INTO maquina (nome, marca_id, corpo_maquina_id, carregador_id, tipoMaquina, precoCusto, preco, estoque) VALUES ('Shaver Pro', 3, 3, 3, 3, 150.00, 300.00, 8);
INSERT INTO maquina (nome, marca_id, corpo_maquina_id, carregador_id, tipoMaquina, precoCusto, preco, estoque) VALUES ('Nose Trim Plus', 4, 4, 4, 4, 70.00, 150.00, 20);
-- Novas máquinas (marcas reais)
INSERT INTO maquina (nome, marca_id, corpo_maquina_id, carregador_id, tipoMaquina, precoCusto, preco, estoque) VALUES ('Andis Master Fade', 5, 5, 5, 1, 400.00, 850.00, 12);
INSERT INTO maquina (nome, marca_id, corpo_maquina_id, carregador_id, tipoMaquina, precoCusto, preco, estoque) VALUES ('Oster Classic 76', 6, 6, 6, 1, 600.00, 1200.00, 5);
INSERT INTO maquina (nome, marca_id, corpo_maquina_id, carregador_id, tipoMaquina, precoCusto, preco, estoque) VALUES ('Taiff Barber Style', 7, 7, 7, 2, 180.00, 380.00, 18);
INSERT INTO maquina (nome, marca_id, corpo_maquina_id, carregador_id, tipoMaquina, precoCusto, preco, estoque) VALUES ('Philco Multi Groom', 8, 8, 8, 5, 90.00, 199.00, 25);
-- Adicionadas para teste dos Combos
INSERT INTO maquina (nome, marca_id, corpo_maquina_id, carregador_id, tipoMaquina, precoCusto, preco, estoque) VALUES ('Super Taper (Para Combo)', 1, 1, 1, 1, 150.00, 350.00, 20);
INSERT INTO maquina (nome, marca_id, corpo_maquina_id, carregador_id, tipoMaquina, precoCusto, preco, estoque) VALUES ('Detailer (Para Combo)', 1, 2, 1, 2, 180.00, 400.00, 15);

-- ===== RELAÇÃO MÁQUINA x LÂMINA =====
-- Relações existentes
INSERT INTO maquina_lamina (maquina_id, lamina_id) VALUES (1, 1);
INSERT INTO maquina_lamina (maquina_id, lamina_id) VALUES (1, 2);
INSERT INTO maquina_lamina (maquina_id, lamina_id) VALUES (2, 2);
INSERT INTO maquina_lamina (maquina_id, lamina_id) VALUES (3, 3);
INSERT INTO maquina_lamina (maquina_id, lamina_id) VALUES (4, 4);
-- Novas relações
INSERT INTO maquina_lamina (maquina_id, lamina_id) VALUES (5, 7);
INSERT INTO maquina_lamina (maquina_id, lamina_id) VALUES (5, 8);
INSERT INTO maquina_lamina (maquina_id, lamina_id) VALUES (6, 9);
INSERT INTO maquina_lamina (maquina_id, lamina_id) VALUES (6, 10);
INSERT INTO maquina_lamina (maquina_id, lamina_id) VALUES (7, 11);
INSERT INTO maquina_lamina (maquina_id, lamina_id) VALUES (8, 12);


-- ===== DADOS FICTÍCIOS PARA DEPURAÇÃO/EXEMPLO (Cliente Keycloak: robson) =====
-- Cliente integrado com Keycloak (email coincidente com o token do usuário 'robson')
-- Deixamos o ID ser gerado pelo banco para manter a sequence em sincronia perfeita
INSERT INTO cliente (nome, email, data_cadastro) VALUES ('Robson Aguiar', 'aguiarrobson677@gmail.com', CURRENT_TIMESTAMP);

-- Endereços do cliente Robson (buscando o id do cliente dinamicamente via subquery)
INSERT INTO endereco (endereco, cep, cidade, complemento, cliente_id, data_cadastro) VALUES ('Avenida JK, 150', '77000-000', 'Palmas', 'Apto 301', (SELECT id FROM cliente WHERE email = 'aguiarrobson677@gmail.com'), CURRENT_TIMESTAMP);
INSERT INTO endereco (endereco, cep, cidade, complemento, cliente_id, data_cadastro) VALUES ('Rua 10, Quadra 12', '77020-100', 'Palmas', 'Casa', (SELECT id FROM cliente WHERE email = 'aguiarrobson677@gmail.com'), CURRENT_TIMESTAMP);

-- Lista de Desejos do Robson contendo 2 itens (Magic Clip Completa e FX One Trimmer)
INSERT INTO listadesejo (cliente_id, data_cadastro) VALUES ((SELECT id FROM cliente WHERE email = 'aguiarrobson677@gmail.com'), CURRENT_TIMESTAMP);
INSERT INTO lista_desejo_maquina (lista_desejo_id, maquina_id) VALUES ((SELECT id FROM listadesejo WHERE cliente_id = (SELECT id FROM cliente WHERE email = 'aguiarrobson677@gmail.com')), 1);
INSERT INTO lista_desejo_maquina (lista_desejo_id, maquina_id) VALUES ((SELECT id FROM listadesejo WHERE cliente_id = (SELECT id FROM cliente WHERE email = 'aguiarrobson677@gmail.com')), 2);

-- Pedidos do Robson (buscando cliente e endereço dinamicamente)
-- Pedido 1: CONFIRMADO (ordinal = 1)
INSERT INTO pedido (cliente_id, dataPedido, status, total, endereco_id, data_cadastro) VALUES ((SELECT id FROM cliente WHERE email = 'aguiarrobson677@gmail.com'), CURRENT_TIMESTAMP, 1, 1050.00, (SELECT id FROM endereco WHERE cep = '77000-000' LIMIT 1), CURRENT_TIMESTAMP);
-- Pedido 2: ENTREGUE (ordinal = 3)
INSERT INTO pedido (cliente_id, dataPedido, status, total, endereco_id, data_cadastro) VALUES ((SELECT id FROM cliente WHERE email = 'aguiarrobson677@gmail.com'), CURRENT_TIMESTAMP, 3, 300.00, (SELECT id FROM endereco WHERE cep = '77020-100' LIMIT 1), CURRENT_TIMESTAMP);

-- Itens do Pedido 1 (1x Magic Clip e 1x FX One)
INSERT INTO itempedido (pedido_id, tipoProduto, idProduto, nomeProduto, quantidade, precoUnitario, subtotal, data_cadastro) VALUES ((SELECT id FROM pedido WHERE total = 1050.00 LIMIT 1), 'MAQUINA', 1, 'Magic Clip Completa', 1, 450.00, 450.00, CURRENT_TIMESTAMP);
INSERT INTO itempedido (pedido_id, tipoProduto, idProduto, nomeProduto, quantidade, precoUnitario, subtotal, data_cadastro) VALUES ((SELECT id FROM pedido WHERE total = 1050.00 LIMIT 1), 'MAQUINA', 2, 'FX One Trimmer', 1, 600.00, 600.00, CURRENT_TIMESTAMP);

-- Itens do Pedido 2 (1x Shaver Pro) e mais vendas para o relatório de mais vendidos
INSERT INTO itempedido (pedido_id, tipoProduto, idProduto, nomeProduto, quantidade, precoUnitario, subtotal, data_cadastro) VALUES ((SELECT id FROM pedido WHERE total = 300.00 LIMIT 1), 'MAQUINA', 3, 'Shaver Pro', 1, 300.00, 300.00, CURRENT_TIMESTAMP);
-- Adiciona quantidades maiores vendidas para demonstrar o ranking dos mais vendidos no relatório
INSERT INTO itempedido (pedido_id, tipoProduto, idProduto, nomeProduto, quantidade, precoUnitario, subtotal, data_cadastro) VALUES ((SELECT id FROM pedido WHERE total = 300.00 LIMIT 1), 'MAQUINA', 1, 'Magic Clip Completa', 14, 450.00, 6300.00, CURRENT_TIMESTAMP);
INSERT INTO itempedido (pedido_id, tipoProduto, idProduto, nomeProduto, quantidade, precoUnitario, subtotal, data_cadastro) VALUES ((SELECT id FROM pedido WHERE total = 300.00 LIMIT 1), 'MAQUINA', 2, 'FX One Trimmer', 7, 600.00, 4200.00, CURRENT_TIMESTAMP);

-- ===== DADOS FICTÍCIOS PARA DEPURAÇÃO/EXEMPLO (Cliente Keycloak: jose) =====
INSERT INTO cliente (nome, email, data_cadastro) VALUES ('José Guilherme', 'joseguilhermesilvalira133@gmail.com', CURRENT_TIMESTAMP);

-- Endereços do cliente José
INSERT INTO endereco (endereco, cep, cidade, complemento, cliente_id, data_cadastro) VALUES ('Rua Central, 500', '77010-000', 'Palmas', 'Casa 2', (SELECT id FROM cliente WHERE email = 'joseguilhermesilvalira133@gmail.com'), CURRENT_TIMESTAMP);
INSERT INTO endereco (endereco, cep, cidade, complemento, cliente_id, data_cadastro) VALUES ('Avenida Norte, 300', '77030-200', 'Palmas', 'Apto 10', (SELECT id FROM cliente WHERE email = 'joseguilhermesilvalira133@gmail.com'), CURRENT_TIMESTAMP);

-- Lista de Desejos do José (Oster Classic 76 e Taiff Barber Style)
INSERT INTO listadesejo (cliente_id, data_cadastro) VALUES ((SELECT id FROM cliente WHERE email = 'joseguilhermesilvalira133@gmail.com'), CURRENT_TIMESTAMP);
INSERT INTO lista_desejo_maquina (lista_desejo_id, maquina_id) VALUES ((SELECT id FROM listadesejo WHERE cliente_id = (SELECT id FROM cliente WHERE email = 'joseguilhermesilvalira133@gmail.com')), 6);
INSERT INTO lista_desejo_maquina (lista_desejo_id, maquina_id) VALUES ((SELECT id FROM listadesejo WHERE cliente_id = (SELECT id FROM cliente WHERE email = 'joseguilhermesilvalira133@gmail.com')), 7);

-- Pedidos do José
-- Pedido 3: PAGO (ordinal = 2) - 1200.00
INSERT INTO pedido (cliente_id, dataPedido, status, total, endereco_id, data_cadastro) VALUES ((SELECT id FROM cliente WHERE email = 'joseguilhermesilvalira133@gmail.com'), CURRENT_TIMESTAMP, 2, 1200.00, (SELECT id FROM endereco WHERE cep = '77010-000' LIMIT 1), CURRENT_TIMESTAMP);
-- Pedido 4: EM TRANSPORTE (ordinal = 4) - 380.00
INSERT INTO pedido (cliente_id, dataPedido, status, total, endereco_id, data_cadastro) VALUES ((SELECT id FROM cliente WHERE email = 'joseguilhermesilvalira133@gmail.com'), CURRENT_TIMESTAMP, 4, 380.00, (SELECT id FROM endereco WHERE cep = '77030-200' LIMIT 1), CURRENT_TIMESTAMP);

-- Itens do Pedido 3 (1x Oster Classic 76)
INSERT INTO itempedido (pedido_id, tipoProduto, idProduto, nomeProduto, quantidade, precoUnitario, subtotal, data_cadastro) VALUES ((SELECT id FROM pedido WHERE total = 1200.00 LIMIT 1), 'MAQUINA', 6, 'Oster Classic 76', 1, 1200.00, 1200.00, CURRENT_TIMESTAMP);

-- Itens do Pedido 4 (1x Taiff Barber Style)
INSERT INTO itempedido (pedido_id, tipoProduto, idProduto, nomeProduto, quantidade, precoUnitario, subtotal, data_cadastro) VALUES ((SELECT id FROM pedido WHERE total = 380.00 LIMIT 1), 'MAQUINA', 7, 'Taiff Barber Style', 1, 380.00, 380.00, CURRENT_TIMESTAMP);