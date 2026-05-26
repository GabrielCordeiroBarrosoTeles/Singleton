# Singleton Logger

Implementação do padrão **Singleton** em Java com thread safety via **Double-Checked Locking**.

## O que faz

Um Logger que garante **uma única instância na JVM**, registrando mensagens com timestamp, nível e contexto no console.

## Estrutura

```
src/main/java/com/example/
├── Logger.java   → Singleton com Double-Checked Locking
└── Main.java     → Exemplo de uso
```

## Como rodar

**Compilar:**
```bash
javac src/main/java/com/example/*.java -d out
```

**Executar:**
```bash
java -cp out com.example.Main
```

**Saída esperada:**
```
[2026-05-26 19:43:41] [INFO] [Modulo1] Mensagem do logger1
[2026-05-26 19:43:41] [WARN] [Modulo1] Mensagem do logger2
[2026-05-26 19:43:41] [ERROR] [Modulo1] Erro do logger2

logger1 == logger2? true
hashCode logger1: 1166726978
hashCode logger2: 1166726978
```

## Conceitos aplicados

- **Singleton** — garante uma única instância na JVM
- **Double-Checked Locking** — thread safety sem travar desnecessariamente
- **volatile** — visibilidade da instância entre threads
- **LocalDateTime** — timestamp no formato `yyyy-MM-dd HH:mm:ss`
