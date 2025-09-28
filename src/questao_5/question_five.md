A implementação do `ThreadSafeCache` usa dois mapas concorrentes para guardar valores e timestamps separadamente, o que garante acesso thread-safe individualmente, mas pode gerar inconsistências e condições de corrida, especialmente durante a expiração. Por exemplo, em `put()`, o valor e o timestamp são inseridos separadamente, e em `get()`, se o item estiver expirado, ele é removido de ambos, sem sincronização atômica, o que pode causar leituras incorretas ou remoções duplicadas:

```java
cache.put(key, value);
timestamps.put(key, System.currentTimeMillis());
```

```java
Long ts = timestamps.get(key);
if (ts != null && System.currentTimeMillis() - ts < ttlMs) {
    return cache.get(key);
}
cache.remove(key);
timestamps.remove(key);
return null;
```

Para detectar esses problemas, é importante criar testes que executem múltiplas operações simultâneas, como:

```java
executor.execute(() -> cache.put("key", "val"));
executor.execute(() -> cache.get("key"));
```

Também testar casos onde o TTL está próximo do limite, com várias threads acessando e expirando o mesmo item ao mesmo tempo. Além disso, deve-se verificar a consistência forçando a remoção de timestamps ou valores isoladamente para garantir que o cache lide bem com dados inconsistentes. Por fim, testes de desempenho com alta concorrência ajudam a garantir que o cache funcione estável sob carga intensa.
