# CRUD Vendas - PPW2

Atividade de Programação para Web 2 (IFTM): CRUD de **Marcas**, **Categorias** (com subcategorias) e **Produtos** (com upload de imagem) usando JSF + PrimeFaces + Hibernate + PostgreSQL.

Disciplina: Programação para Web 2 - Prof. Danilo Souza Almeida.

Feito a partir do projeto base `ppw2-java-web-maven` passado em aula (template, `GenericCrud`, componente `toolbarCrud` e `JSFUtil`).

## Integrantes

- Gustavo Solis Gonçalves Santana

## Tecnologias

- Java 17+ / Jakarta EE 11
- Tomcat 11 (Weld para o CDI)
- JSF (Mojarra 4.1) + PrimeFaces 15
- Hibernate 7 + Hibernate Validator
- PostgreSQL
- Lombok

## Funcionalidades

**Marca**
- cadastro, edição, exclusão e listagem com paginação, ordenação e filtro
- nome obrigatório e único (não deixa cadastrar "samsung" se já existe "Samsung")
- não deixa excluir marca que tem produto, nesse caso é só desativar
- marcas inativas não aparecem no cadastro de produto

**Categoria**
- autorrelacionamento (`categoria_id` aponta para a própria tabela), com quantos níveis quiser
- select da categoria pai com indentação (`-- Subcategoria`)
- na edição não aparece a própria categoria nem as filhas dela como opção de pai, assim não tem como criar ciclo (o service também verifica)
- listagem na ordem da árvore e coluna com o caminho completo (Eletrônicos > Informática > Notebooks)
- não deixa excluir categoria que tem subcategorias ou produtos

**Produto**
- preço maior que zero, estoque maior ou igual a zero, marca e categoria obrigatórias
- upload de imagem (JPG, PNG ou WEBP de até 2MB) com prévia, e miniatura na tabela
- a imagem é salva com nome aleatório (UUID) numa pasta fora do projeto e é servida pelo `ImagemServlet` (`/imagens/*`)
- quando troca a imagem ou exclui o produto o arquivo antigo é apagado
- filtro por nome, marca e categoria, preço formatado em R$ e estoque colorido

**Geral**
- mensagens com `p:growl` e confirmação de exclusão com `p:confirmDialog`
- dashboard com totais e produtos com estoque baixo

## Estrutura

```
src/main/java/br/edu/vendas
├── model       Marca, Categoria, Produto
├── dao         GenericDAO e os DAOs de cada entidade
├── service     regras de negócio (nome único, ciclo de categoria, etc.)
├── controller  GenericCrud, MarcaBean, CategoriaBean, ProdutoBean, IndexBean
├── converter   MarcaConverter, CategoriaConverter
└── util        JPAUtil, JSFUtil, ArquivoUtil, ImagemServlet
sql/
├── 01_ddl.sql  criação das tabelas
└── 02_dml.sql  dados de exemplo
```

## Como rodar

1. Criar o banco no PostgreSQL:

   ```sql
   CREATE DATABASE vendas_ppw2;
   ```

2. Rodar os scripts da pasta `sql` nessa ordem (pelo pgAdmin ou psql):

   ```
   psql -U postgres -d vendas_ppw2 -f sql/01_ddl.sql
   psql -U postgres -d vendas_ppw2 -f sql/02_dml.sql
   ```

3. Conferir usuário e senha do banco em `src/main/resources/META-INF/persistence.xml` (está `postgres` / `123456`).

4. Gerar o war e colocar no Tomcat 11:

   ```
   mvn clean package
   ```

   Copiar `target/ppw2-crud-vendas.war` para a pasta `webapps` do Tomcat (ou rodar direto pelo NetBeans).

5. Abrir http://localhost:8080/ppw2-crud-vendas/

As imagens dos produtos ficam na pasta `vendas-uploads` dentro da pasta do usuário. Para usar outra pasta é só preencher o parâmetro `diretorio.uploads` no `web.xml`.

Obs: o Hibernate está com `hbm2ddl.auto=validate`, então as tabelas precisam ser criadas pelo script antes.

## Prints

Dashboard

![Dashboard](docs/prints/dashboard.jpg)

Marcas

![Marcas](docs/prints/marcas.jpg)

Categorias (árvore e caminho)

![Categorias](docs/prints/categorias.jpg)

Tentando excluir categoria com subcategorias

![Exclusão de categoria](docs/prints/categoria-exclusao.jpg)

Produtos

![Produtos](docs/prints/produtos.jpg)

Cadastro de produto

![Cadastro de produto](docs/prints/produto-form.jpg)

Upload com formato inválido

![Upload inválido](docs/prints/upload-invalido.jpg)
