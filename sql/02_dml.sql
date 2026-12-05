-- Dados de exemplo para testar o sistema
-- Rodar depois do 01_ddl.sql

INSERT INTO tb_marca (nome, descricao, ativo) VALUES
('Samsung', 'Eletrônicos e celulares', true),
('Apple', 'iPhone, Mac e acessórios', true),
('Nike', 'Roupas e calçados esportivos', true),
('Tramontina', 'Utensílios de cozinha', true),
('Positivo', 'Marca que não vendemos mais', false);

-- categorias raiz
INSERT INTO tb_categoria (nome, categoria_id) VALUES
('Eletrônicos', NULL),   -- 1
('Vestuário', NULL),     -- 2
('Casa', NULL);          -- 3

-- subcategorias
INSERT INTO tb_categoria (nome, categoria_id) VALUES
('Celulares', 1),        -- 4
('Informática', 1),      -- 5
('Notebooks', 5),        -- 6 (3º nível)
('Calçados', 2),         -- 7
('Tênis de corrida', 7), -- 8 (3º nível)
('Cozinha', 3);          -- 9

INSERT INTO tb_produto (nome, descricao, preco, quantidade_estoque, marca_id, categoria_id) VALUES
('Galaxy S24', 'Smartphone Samsung 256GB', 4299.90, 12, 1, 4),
('iPhone 15', 'Apple iPhone 15 128GB', 5499.00, 3, 2, 4),
('MacBook Air M3', 'Notebook Apple 13 polegadas', 9999.00, 2, 2, 6),
('Galaxy Book4', 'Notebook Samsung i5 16GB', 4599.00, 7, 1, 6),
('Nike Pegasus 41', 'Tênis de corrida masculino', 799.99, 20, 3, 8),
('Jogo de Panelas 5 peças', 'Aço inox com fundo triplo', 459.90, 0, 4, 9);
