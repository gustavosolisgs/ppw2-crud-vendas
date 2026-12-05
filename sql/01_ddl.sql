-- =============================================================
-- Sistema de Vendas - Módulo de Catálogo (PPW2)
-- Script de criação das tabelas (PostgreSQL)
--
-- Antes de rodar: CREATE DATABASE vendas_ppw2;
-- =============================================================

DROP TABLE IF EXISTS tb_produto;
DROP TABLE IF EXISTS tb_categoria;
DROP TABLE IF EXISTS tb_marca;

CREATE TABLE tb_marca (
    id        BIGSERIAL    PRIMARY KEY,
    nome      VARCHAR(100) NOT NULL,
    descricao VARCHAR(255),
    ativo     BOOLEAN      NOT NULL DEFAULT TRUE,
    CONSTRAINT uk_marca_nome UNIQUE (nome)
);

-- categoria_id aponta para a própria tabela (categoria pai). Nulo = categoria raiz
CREATE TABLE tb_categoria (
    id           BIGSERIAL    PRIMARY KEY,
    nome         VARCHAR(100) NOT NULL,
    categoria_id BIGINT,
    CONSTRAINT fk_categoria_pai FOREIGN KEY (categoria_id) REFERENCES tb_categoria (id),
    CONSTRAINT ck_categoria_pai CHECK (categoria_id IS NULL OR categoria_id <> id)
);

CREATE TABLE tb_produto (
    id                 BIGSERIAL      PRIMARY KEY,
    nome               VARCHAR(150)   NOT NULL,
    descricao          TEXT,
    preco              NUMERIC(10, 2) NOT NULL,
    quantidade_estoque INTEGER        NOT NULL DEFAULT 0,
    marca_id           BIGINT         NOT NULL,
    categoria_id       BIGINT         NOT NULL,
    caminho_imagem     VARCHAR(255),
    CONSTRAINT fk_produto_marca FOREIGN KEY (marca_id) REFERENCES tb_marca (id),
    CONSTRAINT fk_produto_categoria FOREIGN KEY (categoria_id) REFERENCES tb_categoria (id),
    CONSTRAINT ck_produto_preco CHECK (preco > 0),
    CONSTRAINT ck_produto_estoque CHECK (quantidade_estoque >= 0)
);
