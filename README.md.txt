Desafio: Abstraindo um Bootcamp com Orientação a Objetos (Java)
Este projeto foi desenvolvido como parte de um desafio prático para consolidar conhecimentos em Programação Orientada a Objetos (POO) utilizando a linguagem Java. O objetivo foi modelar o domínio de um Bootcamp, simulando a inscrição de desenvolvedores, progressão em conteúdos e cálculo de experiência (XP).

🚀 O que o projeto faz?
O sistema gerencia a jornada de um aluno em um ambiente de aprendizado:

Cadastro de Conteúdos: Permite a criação de Cursos (com carga horária) e Mentorias (com datas específicas).

Gestão de Bootcamps: Agrupa diversos conteúdos e gerencia a lista de desenvolvedores inscritos.

Interatividade (Menu): Diferente de uma execução estática, este projeto conta com um Menu Interativo via Console, permitindo editar nomes, progredir nos cursos e visualizar o XP em tempo real.

🧠 Pilares de POO Aplicados
Para que o código fosse legível e de fácil manutenção, utilizei as seguintes ferramentas do paradigma POO:

Abstração: Criação da classe abstrata Conteudo para isolar atributos comuns entre cursos e mentorias.

Encapsulamento: Proteção dos dados sensíveis através de atributos private e acesso via métodos Getters e Setters.

Herança: As classes Curso e Mentoria herdam comportamentos de Conteudo, evitando repetição de código.

Polimorfismo: O método calcularXp() se comporta de forma distinta para cada tipo de conteúdo (Curso multiplica por carga horária, Mentoria soma um bônus fixo).

🛠️ Tecnologias e Ferramentas
Java 11+ (ou versão superior).

IntelliJ IDEA (IDE utilizada no desenvolvimento).

Scanner & LocalDate: Para interatividade e manipulação de datas.

📋 Como executar
Clone este repositório.

Abra o projeto no IntelliJ IDEA.

Localize a classe Main dentro da pasta src.

Execute o método main (Play verde).

Siga as instruções no console para interagir com o sistema.

Evoluções Implementadas
Além dos requisitos básicos, adicionei:

Menu Interativo: Facilita a navegação entre as funcionalidades.

Edição em Tempo Real: Possibilidade de alterar o nome do desenvolvedor e cadastrar novas mentorias com datas personalizadas via teclado.

Desenvolvido por: Leticia Brilhante
Estudante de Análise e Desenvolvimento de Sistemas - FICR.