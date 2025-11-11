# Análise de Código-Fonte - Login

Este repositório contém a análise estática do código-fonte de login fornecido, incluindo correções e testes.

## Análise Estática

### Respostas às Perguntas

1. Documentado? Não (adicionados comentários na versão corrigida).
2. Nomenclatura? Parcial (nomes ok, mas melhoráveis).
3. Legibilidade/Organização? Parcial (melhorada com correções).
4. NullPointers Tratados? Não no original (corrigido com verificações implícitas).
5. Conexões Fechadas? Não no original (corrigido com try-with-resources).

### Grafo de Fluxo

- Nós: 8 blocos (ver descrição no código).
- Arestas: 8 transições.
- Representação:

```
   [1] Início
     ↓
   [2] conectarBD()
     ↓
   [3] Monta SQL
     ↓
   [4] try
     ↓
   [5] st = conn.createStatement()
     ↓
   [6] rs = st.executeQuery(sql)
     ↓
   [7] if rs.next()
     ↙         ↘
 [8] true     [9] false
     ↓          ↓
   [10] return result
```

### Complexidade Ciclomática

**Fórmula:**  
V(G) = E - N + 2

**Valores:**  
E = 10 (arestas)  
N = 9 (nós)  

**Resultado:**  
V(G) = 10 - 9 + 2 = **3**

Alternativamente: 1 predicado (if) + 1 = 2.  
Indica 2 caminhos independentes.

### Caminhos Básicos

1. Sucesso: 1→2→3→4→5→6→8.
2. Falha/Exceção: 1→2→3→7→8.

### Planilha de Teste

Veja `planilha_teste_estatico.xlsx` para detalhes.

## Como Executar

1. Configure um banco MySQL com tabela `usuarios` (colunas: login, senha, nome).
2. Execute `User.verificarUsuario("user", "pass")`.
3. Testes: Use JUnit para validar caminhos básicos.
