## Separação de Responsabilidades e Validações

É importante separar as responsabilidades seguindo os princípios do **SOLID**.  
Uma boa prática é manter a camada de **serviço** independente da camada de **validação** da entidade do sistema.

Dessa forma, caso a entidade sofra alterações, não será necessário modificar a **regra de negócio**, apenas sua camada de **validação**.

### Problemas de validação na camada de serviço
Quando a validação é feita diretamente na camada de serviço, é comum que essas regras acabem se **perdendo com o tempo**.  
Isso pode gerar **inconsistências** em outros pontos do sistema que também precisam de validação, mas não aplicam os mesmos critérios.

### Boas práticas recomendadas
- **Passar a entidade inteira**, em vez de vários parâmetros.
    - Isso evita mudanças desnecessárias na assinatura das funções conforme a entidade cresce.
- **Isolar a validação da lógica de negócio**.
    - Cada camada do sistema passa a respeitar sua responsabilidade.

### Benefícios
Seguindo esse padrão:
- O sistema ganha **base sólida para crescimento**.
- As regras ficam **bem definidas** e organizadas.
- A lógica se mantém **consistente** durante todo o projeto.
