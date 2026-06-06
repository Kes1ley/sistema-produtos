# Sistema de Produtos
 
Projeto desenvolvido para a faculdade com o objetivo de praticar o desenvolvimento web com Java.
A aplicacao permite cadastrar e listar produtos usando Spring Boot no back-end e Thymeleaf para as paginas.

# Tecnologias usadas
 
- Java 17
- Spring Boot 4.0.6
- Spring MVC
- Thymeleaf
- Bootstrap 5.3.3
- Maven
 
 
# Estrutura do projeto
 
```
src/
└── main/
    ├── java/br/com/sistema/produtos/
    │   ├── controller/
    │   │   └── ProdutoController.java
    │   ├── model/
    │   │   └── Produto.java
    │   ├── repository/
    │   │   └── ProdutoRepository.java
    │   ├── service/
    │   │   └── ProdutosService.java
    │   └── ProdutosApplication.java
    └── resources/
        └── templates/
            ├── index.html
            └── formulario.html
```
 
 
## Como rodar
 
Precisa ter o Java 17 instalado na maquina.
 
Clone o repositorio:
```bash
git clone https://github.com/Kes1ley/sistema-produtos.git
cd sistema-produtos
```
 
Rode a aplicacao:
 
No Linux/Mac:
```bash
./mvnw spring-boot:run
```
 
No Windows:
```powershell
.\mvnw spring-boot:run
```
 
Depois acessa no navegador: http://localhost:8080
 
---
 
# O que o sistema faz
 
| Rota | Metodo | O que faz |
|------|--------|-----------|
| `/` | GET | Lista todos os produtos cadastrados |
| `/novo` | GET | Abre o formulario de cadastro |
| `/salvar` | POST | Salva o produto |
 
---
 
# Observacao
 
Os produtos ficam salvos em memoria enquanto a aplicacao esta rodando. Se reiniciar, os dados sao perdidos. A ideia e evoluir o projeto futuramente integrando com um banco de dados.
 
---
 
# Autor
 
 [github.com/Kes1ley](https://github.com/Kes1ley)
