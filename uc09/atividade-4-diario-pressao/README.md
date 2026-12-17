# Diário de Pressão Arterial — UC09 / Atividade 4

Aplicação desktop acadêmica desenvolvida em Java Swing para registrar medições, com histórico local em CSV. O foco deste projeto é a acessibilidade e a usabilidade, especialmente para pessoas idosas.

![Interface do Diário de Pressão Arterial com dados fictícios](evidencias/tela-diario.png)

## Funcionalidades

- Registro de data, hora, pressão sistólica e diastólica (em mmHg) e situação de estresse.
- Gravação em CSV UTF-8 e carregamento automático do histórico.
- Validação de entradas e tratamento de exceções de leitura e gravação.
- Fonte ampliada, associação de rótulos, descrições acessíveis, tooltips e ordem explícita de foco.
- Atalhos de teclado e histórico somente para leitura.

## Executar

1. Instale ou utilize o JDK 21 e o Apache NetBeans com suporte Java SE/Ant.
2. Clone o repositório, abra esta pasta em **File > Open Project** e pressione **F6**.
3. O histórico é armazenado em `DiarioPressao/medicoes.csv` dentro do diretório pessoal do usuário.

Para executar os testes, utilize `ant test` nesta pasta. Os 77 testes automatizados constam em [RESULTADO_TESTES.txt](RESULTADO_TESTES.txt). Veja [LEIA-ME.txt](LEIA-ME.txt) para o roteiro completo.

## Privacidade e finalidade

O sistema é uma implementação acadêmica de registro, sem diagnóstico ou interpretação clínica. O CSV permanece local e não deve ser enviado ao GitHub quando contiver medições pessoais. A imagem e os testes utilizam dados fictícios.

**Autor:** Pedro Henrique Nascimento — SENAC, UC09.
