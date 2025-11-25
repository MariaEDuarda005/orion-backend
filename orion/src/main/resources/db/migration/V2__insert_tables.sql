-- INSERIR CLIENTE
INSERT INTO cliente (nome_cliente, telefone_cliente, cpf) VALUES
('João Silva', '11988887777', '123.456.789-00'),
('Maria Oliveira', '11977776666', '987.654.321-00');

-- INSERIR PRODUTOS
INSERT INTO produto (imagem, descricao, nome, estoque, preco, categoria)
VALUES
('creatina.jpg', 'Creatina monohidratada 300g', 'Creatina Max', 50, 119.90, 'SUPLEMENTO'),
('camisa_fitness.jpg', 'Camiseta dry-fit preta', 'Camisa Fitness Pro', 100, 89.90, 'LIFESTYLE_FITNESS'),
('garrafinha.jpg', 'Garrafa térmica 1L', 'Garrafa Fit 1L', 80, 59.90, 'ACESSORIOS_FITNESS'),
('img1.png', 'Whey protein concentrado 1kg', 'Whey Protein', 50, 129.90, 'SUPLEMENTO'),
('img2.png', 'Garrafa térmica de 2 litros', 'Garrafa Térmica', 80, 89.90, 'ACESSORIOS_FITNESS'),
('img3.png', 'Camiseta Dry Fit preta', 'Camiseta Dry Fit', 100, 59.90, 'LIFESTYLE_FITNESS');

-- INSERIR CUPOM
INSERT INTO cupom (codigo, percentual_desconto, validade_inicio, validade_fim, ativo) VALUES
('FIT10', 10, '2025-01-01', '2025-12-31', TRUE),
('PREMIUM20', 20, '2025-02-01', '2025-12-31', FALSE);