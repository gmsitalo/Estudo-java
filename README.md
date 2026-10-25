# Estudo-java ☕

Repositório de estudos da linguagem **Java**, com exercícios, implementações de estruturas de dados e anotações do meu aprendizado.

> 🚧 Projeto em constante evolução — o conteúdo cresce conforme avanço nos estudos.

---

## 📚 Sobre

Este repositório reúne o código que escrevo enquanto estudo Java, a partir de diferentes cursos, livros e materiais. O objetivo é praticar os conceitos da linguagem, consolidar o aprendizado e manter um histórico organizado da minha evolução, seguindo boas práticas de estrutura de projeto, branches e commits.

## 🧠 Tópicos estudados

- [x] Fundamentos da linguagem (sintaxe, variáveis, tipos de dados)
- [x] Estruturas de controle (condicionais e laços)
- [x] Exercícios práticos
- [x] Lista encadeada (estrutura de dados)
- [x] Orientação a Objetos (classes, herança, polimorfismo, encapsulamento)
- [ ] Coleções (`List`, `Set`, `Map`)
- [ ] Tratamento de exceções
- [ ] Streams e expressões lambda
- [ ] Testes unitários com JUnit

## 🛠️ Tecnologias e ferramentas

- **Java** (JDK 17 ou superior recomendado)
- **IntelliJ IDEA** — IDE principal
- **Git** e **GitHub** — controle de versão
- **GitHub CLI (`gh`)** — autenticação e fluxo com o GitHub

## ▶️ Como executar

1. **Clone o repositório**

   ```bash
   git clone https://github.com/gmsitalo/Estudo-java.git
   cd Estudo-java
   ```

2. **Abra no IntelliJ IDEA** e deixe a IDE indexar o projeto.

3. **Execute uma classe** com método `main` clicando no ícone ▶️ ao lado dele, ou via terminal:

   ```bash
   # Compilar
   javac -d out $(find src -name "*.java")

   # Executar (exemplo)
   java -cp out com.github.gmsitalo.estudo.NomeDoPacote.NomeDaClasse
   ```

## 🌿 Fluxo de trabalho com Git

Estou praticando um fluxo de trabalho próximo ao usado em empresas:

- `main` → versão estável do repositório
- `feature/<nome>` → novos exercícios ou tópicos de estudo
- Commits pequenos e descritivos, seguindo o padrão [Conventional Commits](https://www.conventionalcommits.org/pt-br/):

  ```
  feat: adiciona nova funcionalidade ou exercício
  fix: corrige um erro no código
  docs: atualiza a documentação
  ```

## 🎯 Objetivos

- Construir uma base sólida em Java
- Praticar lógica de programação e estruturas de dados
- Adquirir o hábito de versionar e documentar o código
- Evoluir para projetos maiores usando boas práticas de mercado

## 👤 Autor

**Italo** — estudante de Sistemas de Informação no IFF.

- GitHub: [@gmsitalo](https://github.com/gmsitalo)

---

⭐ Se este repositório foi útil de alguma forma, deixe uma estrela!
