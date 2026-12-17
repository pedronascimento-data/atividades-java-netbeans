# Agenda Nutricional — UC09 / Atividade 3

Sistema desktop de agendamento de consultas nutricionais desenvolvido em Java Swing.

## Funcionalidades

- Cadastro de consultas com nome, CPF, telefone, idade, data e indicação de paciente existente.
- Listagem em tabela, exclusão da consulta selecionada e finalização com observações obrigatórias.
- Validação de formatos e campos obrigatórios; consultas finalizadas são protegidas contra nova finalização.
- Repositório em memória com `ArrayList`, sem banco de dados ou persistência.

## Executar

Use o JDK 21 e o Apache NetBeans com suporte Java SE e Ant. Abra esta pasta em **File > Open Project** e pressione **F6**.

Os 56 testes automatizados podem ser repetidos com `ant test`. Veja [LEIA-ME.txt](LEIA-ME.txt) e [RESULTADO-TESTES.txt](RESULTADO-TESTES.txt).

Os dados utilizados nos testes são fictícios. Não inclua dados reais de pacientes no repositório.

**Autor:** Pedro Henrique Nascimento — SENAC, UC09.
