| Teste | Nome        | Email                                   | Idade | Senha              | Esperado   | Técnica(s) Aplicada(s)          |
| ----- | ----------- | --------------------------------------- | ----- | ------------------ | ---------- | ------------------------------- |
| T1    | Maria Silva | [maria@site.com](mailto:maria@site.com) | 25    | Senha123           | ✅ Válido   | Equivalência (válidos)          |
| T2    | M           | [maria@site.com](mailto:maria@site.com) | 25    | Senha123           | ❌ Inválido | Equivalência + Limite (nome)    |
| T3    | João        | joaosite.com                            | 30    | Senha123           | ❌ Inválido | Equivalência (email)            |
| T4    | Ana         | [ana@site.com](mailto:ana@site.com)     | 17    | Senha123           | ❌ Inválido | Valor Limite (idade)            |
| T5    | Pedro       | [pedro@site.com](mailto:pedro@site.com) | 40    | senha              | ❌ Inválido | Equivalência (senha)            |
| T6    | 1Carlos     | carlos.com                              | 35    | Senha123           | ❌ Inválido | Equivalência (nome + email)     |
| T7    | Laura       | laura.com                               | 15    | Senha123           | ❌ Inválido | Equivalência (email + idade)    |
| T8    | Léo         | [leo@site.com](mailto:leo@site.com)     | 150   | senha              | ❌ Inválido | Equivalência (idade + senha)    |
| T9    | 1           | [leo@site.com](mailto:leo@site.com)     | 10    | 123456             | ❌ Inválido | Valor Limite (vários inválidos) |
| T10   | *           | email                                   | -5    | abc                | ❌ Inválido | Equivalência (todos inválidos)  |
| T11   | Ab          | [ab@cd.com](mailto:ab@cd.com)           | 18    | A1bcdefg           | ✅ Válido   | Limite Inferior (todos válidos) |
| T12   | A×50        | [z@z.com](mailto:z@z.com)               | 120   | Abcdefghij12345678 | ✅ Válido   | Limite Superior (todos válidos) |
