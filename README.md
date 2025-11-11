# RMI_Paralela
Aqui está **TODO o conteúdo anterior formatado em Markdown**, pronto para ser colado diretamente no seu `README.md` **sem alterar nada**.

---

# **README.md — Projeto RMI Paralelo (Windows 11)**

## **Projeto RMI — Benchmark de Operações Remotas em Java**

Este projeto implementa um sistema simples de **computação distribuída via RMI (Remote Method Invocation)** em Java.
Ele registra um objeto remoto, conecta um cliente, executa 1000 operações remotas e salva os resultados em CSV + gráfico.

---

# 🗂 **1. Estrutura do Projeto**

```
RMI_Paralela/
│   README.md
│
├── data/
│       dados_exemplo.txt
│
├── logs/
│       server.log
│       resultado.csv
│
├── out/
│   ├── cliente/
│   │       Benchmark.class
│   │       Cliente.class
│   └── servidor/
│           Operacoes.class
│           OperacoesImpl.class
│           Servidor.class
│
├── scripts/
│       config.env
│       plot.py
│       run.bat
│
└── src/
    ├── cliente/
    │       Benchmark.java
    │       Cliente.java
    └── servidor/
            Operacoes.java
            OperacoesImpl.java
            Servidor.java
```

---

# 🔍 **2. Testar se o RMI funciona no Windows**

O Windows 11 **não inclui rmiregistry na PATH por padrão**.

## ✔ Testar se rmiregistry está acessível

No CMD execute:

```
where rmiregistry
```

### ✔ Se aparecer um caminho → OK

```
C:\Program Files\Java\jdk-17\bin\rmiregistry.exe
```

### ❌ Se aparecer:

```
INFO: Não foi possível localizar arquivos...
```

O RMI **não está na PATH**.

---

## 🛠 Como resolver

### 1️⃣ Descobrir onde o JDK está instalado

```
where java
```

Exemplo típico:

```
C:\Program Files\Java\jdk-17\bin\java.exe
```

Acesse:

```
cd "C:\Program Files\Java\jdk-17\bin"
```

Verifique:

```
dir rmiregistry.exe
```

Se existir → adicione à PATH.

---

## ➕ Adicionar `rmiregistry` na PATH

1. `Win + R` → `sysdm.cpl`
2. Aba **Avançado**
3. "Variáveis de Ambiente"
4. Em *Variáveis do Sistema*, escolha **PATH**
5. Clique **Editar**
6. Adicione:

```
C:\Program Files\Java\jdk-17\bin
```

7. Salve tudo

Agora teste:

```
where rmiregistry
```

Se aparecer → **RMI OK**

---

# 🔧 **3. Explicação dos Códigos**

## **Servidor (`Servidor.java`)**

* Cria o objeto remoto `OperacoesImpl`
* Conecta ao registry
* Faz `registry.rebind("Operacoes", obj)`
* Mantém o servidor bloqueado e ativo

## **Interface (`Operacoes.java`)**

Define os métodos remotos:

```java
public int soma(int a, int b) throws RemoteException;
```

## **Implementação (`OperacoesImpl.java`)**

Implementa o método remoto.

## **Cliente (`Cliente.java`)**

* Tenta conectar ao registry por até 10 tentativas
* Executa `lookup("Operacoes")`
* Retorna o objeto remoto

## **Benchmark (`Benchmark.java`)**

* Executa 1000 chamadas remotas
* Mede o tempo em nanos
* Salva CSV em `logs/resultado.csv`

## **plot.py**

Lê o CSV e gera o gráfico de benchmark.

## **run.bat**

Automatiza tudo:

1. Mata processos Java antigos
2. Limpa pastas
3. Compila
4. Inicia a `rmiregistry`
5. Inicia o servidor
6. Roda o benchmark
7. Finaliza o servidor
8. Gera gráfico

---

# ▶️ **4. Como Rodar **

Dentro do diretório do projeto:

```
scripts\run.bat
```

Saída esperada:

```
======= Compilando =======
======= Iniciando RMI Registry =======
======= Iniciando Servidor =======
Servidor iniciado.
======= Executando Benchmark =======
Benchmark finalizado.
======= Gerando gráfico =======
======= Finalizado =======
```

---

# 🧪 **5. Problemas Comuns e Soluções**

### ❌ **1. java.rmi.NotBoundException: Operacoes**

Significa que o servidor não registrou o objeto.

Solução:

* Aumentar tempo entre iniciar registry e servidor:

Em `run.bat` trocar:

```
timeout /t 3
```

para:

```
timeout /t 5
```

---

### ❌ **2. rmiregistry not found**

Voltar à seção 2 e adicionar o JDK na PATH.

---

### ❌ **3. object already exported**

Servidor antigo não foi encerrado.

Solução:

```
taskkill /F /IM java.exe
taskkill /F /IM javaw.exe
```

---

# 🎯 **6. O Que Este Projeto Demonstra**

Este projeto mostra:

* Comunicação distribuída com Java RMI
* Uso de interfaces remotas
* Registry e lookup
* Criação e exportação de objetos remotos
* Benchmark de chamadas remotas
* Geração automática de gráfico

É ideal para **trabalhos acadêmicos pequenos e objetivos**.

---


# 📚 **8. Requisitos (Windows)**

* JDK 17+
* Python 3 (com matplotlib)
* `rmiregistry` configurado na PATH


