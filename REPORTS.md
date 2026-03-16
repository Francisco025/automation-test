# Test Reports

## Como executar os testes e gerar relatórios

```bash
.\mvnw.cmd test
```

## Relatórios HTML gerados

Após executar os testes, os seguintes relatórios são gerados automaticamente:

### 1. Relatório HTML Avançado (Recomendado)
**Localização:** `target/cucumber-html-reports/overview-features.html`

Este é o relatório mais completo e visual, gerado pela biblioteca `cucumber-reporting`. Inclui:
- ✅ Dashboard com estatísticas gerais
- 📊 Gráficos de sucesso/falha
- 📸 Screenshots de falhas anexados
- 📝 Detalhes de cada step
- ⏱️ Tempos de execução
- 🔍 Stack traces de erros

**Como abrir:**
```bash
start target/cucumber-html-reports/overview-features.html
```

### 2. Relatório HTML Simples do Cucumber
**Localização:** `target/cucumber-reports/cucumber.html`

Relatório HTML padrão do Cucumber (mais simples).

**Como abrir:**
```bash
start target/cucumber-reports/cucumber.html
```

### 3. Relatório JSON
**Localização:** `target/cucumber-reports/cucumber.json`

Formato JSON para integração com ferramentas CI/CD.

### 4. Relatório XML (JUnit)
**Localização:** `target/cucumber-reports/cucumber.xml`

Formato XML compatível com JUnit para integração com Jenkins, etc.

## Failure Handling

### Screenshots em Falhas
- ✅ Automaticamente capturados quando um teste falha
- ✅ Anexados ao relatório HTML
- ✅ Nomeados como "Error_Screenshot"

### Logging
- ✅ Logs detalhados em console com SLF4J
- ✅ Logs incluem:
  - Início de cada cenário
  - URL navegada
  - Status final (PASSED/FAILED)
  - Erros de screenshot
  - Fechamento do browser

### Exemplo de saída de log:
```
[INFO] Starting scenario: Successful Purchase Flow
[INFO] Navigating to URL: https://www.saucedemo.com/
[ERROR] Scenario FAILED: Successful Purchase Flow
[INFO] Screenshot captured for failed scenario
[INFO] Browser closed
```

## Estrutura de diretórios de relatórios

```
target/
├── cucumber-reports/              # Relatórios básicos
│   ├── cucumber.html             # HTML simples
│   ├── cucumber.json             # JSON
│   └── cucumber.xml              # XML (JUnit)
└── cucumber-html-reports/         # Relatórios avançados
    ├── overview-features.html    # ⭐ ABRA ESTE
    ├── overview-steps.html
    ├── overview-tags.html
    └── [outros arquivos de report]
```

## Tips

- Para ver logs mais detalhados durante a execução, use: `.\mvnw.cmd test -X`
- Para executar em modo headless (sem abrir o browser): `.\mvnw.cmd test -Dheadless=true`
