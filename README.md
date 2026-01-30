# LocadoraLocaFlix

1️⃣ Visão geral do sistema

O sistema normalmente resolve:

Cadastro de filmes

Cadastro de clientes

Controle de locações

Controle de devoluções

Multas por atraso

Relatórios

Pode ser:

Desktop, Web ou API + Front-end

Com banco de dados relacional

2️⃣ Principais módulos do sistema
📦 Cadastro

Filmes

Título

Gênero

Classificação indicativa

Ano

Diretor

Quantidade disponível

Valor da locação

Clientes

Nome

CPF

Endereço

Telefone

E-mail

Funcionários (opcional)

Nome

Login

Perfil (admin / atendente)

🎞️ Locação

Responsável pelo coração do sistema.

Registrar locação

Definir:

Cliente

Filme(s)

Data de locação

Data prevista de devolução

Diminuir estoque automaticamente

🔄 Devolução

Registrar devolução

Calcular atraso

Calcular multa (ex: valor por dia)

Atualizar estoque

💰 Financeiro (opcional, mas muito comum)

Valor total das locações

Multas pagas

Formas de pagamento

📊 Relatórios

Filmes mais alugados

Clientes inadimplentes

Locações em atraso

Faturamento por período

3️⃣ Estrutura de banco de dados (exemplo)
🗄️ Tabelas principais

Cliente

id_cliente
nome
cpf
telefone
email


Filme

id_filme
titulo
genero
ano
quantidade
valor_locacao


Locacao

id_locacao
id_cliente
data_locacao
data_prevista
data_devolucao
valor_multa


Locacao_Filme

id_locacao
id_filme
quantidade


(Essa tabela permite alugar vários filmes numa única locação)

4️⃣ Regras de negócio importantes

❌ Não alugar filme sem estoque

⏰ Multa automática por atraso

📅 Data de devolução baseada no tipo de filme

🔒 CPF único por cliente

🚫 Cliente com pendência não pode alugar

5️⃣ Arquitetura de software (exemplo simples)
🔹 Camadas

Apresentação (UI)

Serviço / Regras de negócio

Persistência (DAO / Repository)

Banco de dados

Ou, se for web:

Frontend (React, Vue, etc.)

Backend (Java, C#, Node, Python)

Banco (MySQL, PostgreSQL)

6️⃣ Extras que deixam o sistema “profissional” 😎

Login e permissões

Histórico de locações do cliente

Reserva de filmes

Notificação de atraso

Integração com pagamento
