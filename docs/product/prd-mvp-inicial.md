# PRD: MVP Inicial — Bot de Ofertas (Telegram)

## Context
Usuários têm dificuldade em encontrar promoções confiáveis e relevantes, além de não saberem se os preços realmente valem a pena.

Grande parte dos conteúdos de ofertas não é transparente sobre monetização (links de afiliado) e muitas vezes não respeita a privacidade do usuário.

Este MVP tem como objetivo validar um modelo de distribuição de ofertas via bot, com suporte de IA, priorizando utilidade, transparência e conformidade com LGPD.

---

## Objective
Criar um bot no Telegram que permita:

- publicar ofertas manualmente com apoio de IA
- enviar mensagens para usuários inscritos
- validar o formato de comunicação e engajamento
- estabelecer base para automação futura

---

## Scope

### Includes
- [x] Criação de bot no Telegram
- [x] Envio manual de ofertas via backend
- [x] Estrutura de mensagem com:
  - título
  - descrição
  - link afiliado
- [x] Identificação de conteúdo como promocional
- [x] Base inicial de usuários (opt-in)
- [x] Logs básicos de envio

### Excludes
- [ ] Integração com WhatsApp
- [ ] Automação de captura de preços
- [ ] Personalização avançada por usuário
- [ ] Múltiplas personas
- [ ] IA totalmente autônoma

---

## User Stories

- As a user, I want to receive relevant offers, so that I can save money
- As a user, I want to know when a link is affiliated, so that I can trust the platform
- As an admin, I want to send offers easily, so that I can distribute promotions quickly
- As an admin, I want AI assistance, so that I can improve descriptions

---

## Design
- Figma: N/A (bot-based interaction)
- Tokens: not applicable for MVP

---

## Acceptance Criteria

- [ ] Bot criado e funcional no Telegram
- [ ] Usuário consegue iniciar interação (/start)
- [ ] Usuário é registrado com consentimento básico
- [ ] Admin consegue enviar mensagem de oferta
- [ ] Mensagem contém:
  - título
  - descrição
  - link
  - indicação de conteúdo promocional
- [ ] Sistema registra logs de envio
- [ ] Usuário pode parar de receber mensagens

---

## Technical Decisions

- Bot via Telegram Bot API
- Backend responsável por envio de mensagens
- Banco de dados para armazenar usuários e logs
- Estrutura simples de mensagens (sem formatação avançada inicialmente)

---

## Impact on Specs

- Compliance:
  - Dados pessoais: ID do Telegram
  - Base legal: consentimento via interação (/start)
- Security:
  - Proteção de token do bot
- Scalability:
  - Baixo impacto inicial
- Observability:
  - Logs de envio e erro
- Accessibility:
  - N/A
- i18n:
  - N/A

---

## Rollout

- [ ] Feature flag: não necessário
- [ ] Data migration: não necessário
- [ ] Rollback plan:
  - parar envio de mensagens
  - desativar bot temporariamente