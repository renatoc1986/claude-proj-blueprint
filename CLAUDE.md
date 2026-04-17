# [SPEC] AI Affiliate Platform

## Project
Plataforma digital de curadoria e divulgação de ofertas com links de afiliado, operada com apoio de inteligência artificial e supervisão humana.

O sistema integra múltiplos canais (como WhatsApp, Telegram, Instagram, YouTube e web) para recomendar produtos, cupons e promoções com foco em utilidade real para o usuário.

Todas as interações seguem princípios de transparência (identificação de conteúdo gerado por IA e links afiliados), conformidade legal (LGPD) e rastreabilidade de decisões e dados.

See `docs/product/vision.md` for the full product vision.

## Tech Stack
- Backend: Java + Spring Boot (APIs, integrações, regras de negócio)
- Frontend: React + TypeScript (interfaces web administrativas e dashboards)
- Database: PostgreSQL (dados principais e rastreabilidade)
- Cache / Queue: Redis (cache, filas, eventos)
- Bots / Messaging: WhatsApp Business API + Telegram Bot API
- Social Platforms: Instagram Graph API + YouTube API (publicação e gestão de conteúdo)
- AI / LLM: APIs de LLM (OpenAI / Claude / outros) + orquestração via backend
- Automation: n8n (workflows e integrações)
- Storage: S3-compatible (logs, conteúdos, mídia)
- Observability: logs estruturados + métricas (a definir)
- Tests: JUnit + Mockito (backend), Jest (frontend)
- Package manager: Maven (backend) + pnpm (frontend)

## Architecture
- `/src` → production code (backend, frontend, integrations, automation flows, AI orchestration, messaging adapters)
- `/docs` → Obsidian vault (PRDs, ADRs, specs, runbooks, operational knowledge)
- `/.claude/` → skills, commands, agents, hooks

### Documentation directories
- `/docs/product/` → PRDs, personas, roadmap, user journeys, channel strategy, conversational flows
- `/docs/architecture/` → ADRs (Architecture Decision Records), system design, integration decisions
- `/docs/specs/` → modular project specifications (security, compliance, LGPD-BR, affiliate, messaging, persona, pricing, AI governance)
- `/docs/runbooks/` → deploy, debug, onboarding, incidents, privacy operations, post-mortems

## Code Conventions
- Style:
  - Backend: Java + Spring Boot seguindo padrão clean code e boas práticas do Spring
  - Frontend: TypeScript + React com ESLint + Prettier
  - Código deve ser legível, sem comentários desnecessários e sem "AI slop"

- Types:
  - Backend com tipagem forte (Java)
  - Frontend com TypeScript obrigatório (sem uso de `any` sem justificativa)

- Commits:
  - Padrão Conventional Commits:
    - `feat:` nova funcionalidade
    - `fix:` correção de bug
    - `docs:` documentação
    - `refactor:` refatoração sem mudança de comportamento
    - `test:` testes
  - Commits devem ser pequenos, claros e rastreáveis

- Commit body:
  - Deve explicar o "porquê" da mudança, não apenas o "o quê"
  - Deve incluir:
    - referência ao PRD ou contexto (quando aplicável)
    - impactos relevantes (dados, comportamento, integrações)
    - seção obrigatória:
      `Não alterou:` listando arquivos/módulos intencionalmente não modificados

- Branches:
  - `feature/` → novas funcionalidades
  - `fix/` → correções
  - `docs/` → alterações de documentação
  - `refactor/` → refatorações

- PRs:
  - Sempre com descrição clara
  - Referenciar PRD ou ADR quando aplicável
  - Explicar impacto:
    - funcional
    - técnico
    - (quando aplicável) impacto em dados ou usuário
  - Não aprovar PR sem entendimento completo da mudança

- Documentation discipline:
  - Toda alteração relevante deve refletir em `docs/`
  - Nenhuma feature pode existir apenas no código sem PRD ou documentação associada

- AI behavior constraints:
  - Nunca gerar código sem contexto de PRD ou objetivo claro
  - Nunca assumir comportamento não documentado
  - Sempre preferir clareza a complexidade
  - Evitar over-engineering e abstrações desnecessárias


### Slash commands
- `/implement <PRD>` → implement feature from PRD (Plan Mode → code → test → docs)
- `/ralph <PRD>` → persistence mode: don't stop until all acceptance criteria pass
- `/debug <error|file>` → systematic debugging: reproduce → isolate → fix → verify
- `/refactor <file|module>` → safe refactoring with tests before and after each step
- `/clean [file|dir]` → remove AI-generated slop from code
- `/debt [dir]` → scan for technical debt, produce prioritized report
- `/learn [--commits N]` → analyze recent work, extract patterns, improve skills
- `/deploy` → run deploy checklist
- `/memory <search|index|stats>` → long-term memory operations
- `/spec-review <path>` → run agent audit (security + compliance + quality + performance)

### Project-specific usage rules
- `/implement` must always be based on a valid PRD in `docs/product/`
- `/spec-review` must be used before deploying features that involve:
  - personal data (LGPD scope)
  - messaging (WhatsApp, Telegram)
  - affiliate links or monetization logic
- `/debug` must consider:
  - data inconsistencies
  - pricing errors
  - messaging failures
- `/refactor` must preserve:
  - data integrity
  - auditability of operations
- `/deploy` must only be executed after:
  - documentation is updated
  - critical flows are reviewed

### Magic keywords (L3+)
These phrases are auto-detected and activate the corresponding workflow:
- "don't stop" / "keep going" / "ralph" → persistence mode
- "clean up" / "remove slop" / "polish" → slop cleaner
- "debug" / "why is this failing" / "broken" → debugger skill
- "refactor" / "extract" / "restructure" → refactoring skill
- "tech debt" / "code health" → tech debt tracker
- "write PRD" / "scope this" → PRD writer
- "design API" / "new endpoint" → API designer
- "migration" / "schema change" → migration skill
- "build me feature" / "implement feature" → /implement flow
- "security audit" / "compliance audit" → /spec-review flow
- "learn from this" / "retrospective" → learner skill

### Project-specific keywords
- "LGPD" / "dados pessoais" / "privacidade" → trigger compliance awareness
- "promoção" / "cupom" / "preço" → trigger pricing validation mindset
- "WhatsApp" / "Telegram" / "mensagem" → trigger messaging constraints awareness
- "afiliado" / "link afiliado" → trigger transparency and disclosure rules
## Workflow Rules

- Always run tests before committing
- Never commit secrets or sensitive data
- Every feature must be based on a PRD in `docs/product/`
- No code should be written without a clear objective or context
- Prefer simple and clear solutions over complex abstractions
- Always consider data integrity and auditability

### Data and Privacy Rules (LGPD)
- Never collect personal data without a defined purpose and documentation
- Always document:
  - what data is collected
  - why it is collected
  - where it is stored
  - how long it is retained
- Any feature involving personal data must be reviewed before implementation
- Provide clear mechanisms for:
  - user data access
  - correction
  - deletion
- Never expose or log sensitive user data unnecessarily

### Affiliate and Content Rules
- Always disclose when content includes affiliate links
- Never present promotional content as neutral or unbiased when monetized
- Never guarantee prices, discounts or availability without validation
- Prefer descriptive and factual language over exaggerated claims
- Avoid misleading recommendations

### Messaging and Platform Rules
- Never send messages without explicit user consent (opt-in)
- Always allow users to opt-out easily
- Respect platform limitations (WhatsApp, Telegram, Instagram)
- Avoid spam-like behavior or excessive messaging frequency
- Validate message templates before usage

### AI Behavior Rules
- Always identify AI-generated content when relevant
- Never simulate being a real human
- Never fabricate product experience or usage
- Prefer safe and verifiable information
- Escalate uncertain decisions instead of guessing

### Deployment and Validation Rules
- `/spec-review` must be executed before deploying features that involve:
  - personal data
  - messaging
  - monetization logic
- No deployment without:
  - updated documentation
  - reviewed PR
  - validated critical flows
- Any critical issue must trigger:
  - incident documentation
  - root cause analysis

---

### Documentation Rules
Every change that affects the product MUST be documented back to the Obsidian vault (`docs/`).
PRDs come from Obsidian, implementation flows through code, and decisions go back to Obsidian.

| What changed | What to update |
|---|---|
| New feature or module | CLAUDE.md module map + README project structure |
| New env vars | `.env.example` with defaults and comments |
| Architectural decision | ADR in `docs/architecture/` (next sequential number) |
| Production bug | Post-mortem in `docs/runbooks/post-mortems/` |
| Business insight during implementation | Note in the relevant PRD (`docs/product/`) |
| API/integration change | Runbook in `docs/runbooks/` |
| Gotcha discovered | CLAUDE.md Gotchas section |

The `/implement` skill enforces this checklist before committing.
The `docs-check` hook warns if `src/` changed without `docs/` in the same commit.
### Context management (L3+)
- **Context guard**: auto-warns when conversation is getting long (50+ tool calls = warning, 80+ = critical)
- **Pre-compact hook**: auto-saves context to `memory/compact-context.md` before compaction
- **Session notes**: append important context to `memory/session-notes.md` during long sessions
- If `memory/compact-context.md` exists at session start, read it to restore context from previous segment

### Project-specific context rules
- Always persist decisions related to:
  - data handling (LGPD)
  - affiliate logic
  - pricing validation
  - messaging flows
- Critical decisions must be reflected in:
  - PRDs (`docs/product/`)
  - ADRs (`docs/architecture/`)

### Code Review Gates (L3+)
Every `git commit` triggers automated review via `scripts/pre-commit-review.sh`:
- Compilation, tests, secrets, quality, error handling, test coverage
- MUST FIX = commit blocked | SHOULD FIX = warning | CONSIDER = info

### Project-specific checks
- Detect usage of sensitive data without proper handling
- Validate that no secrets or tokens are exposed
- Ensure affiliate-related logic includes proper traceability
- Validate messaging flows (avoid uncontrolled sending logic)
- Flag hardcoded prices, coupons, or assumptions
- Ensure critical flows are documented when modified

- Add project-specific checks in the `[SPEC]` section of the script
- See `docs/specs/code-review-gates.md` for details and ADR-004

## Design

### Option C — Hybrid
- Use Figma for complex or custom interfaces (when needed)
- Use agent flow for:
  - dashboards
  - admin panels
  - forms
  - internal tools
- Use agent-driven approach for:
  - bots (WhatsApp, Telegram)
  - automation flows
  - content generation pipelines

### Design system
- Design tokens: `docs/specs/design-system/README.md`
- Component library: MUI (React) + custom components when needed

### Rules
- Prefer functional and simple UI over complex visual design
- UI must support operational clarity (logs, audit, data visibility)
- Avoid unnecessary UI complexity for internal tools
- Bots and messaging flows are primary UX channels

## Modular Specifications
The project adopts the following spec modules (see `docs/specs/`):

### Enabled
- [x] `compliance/` → Laws, regulations, ISOs
- [x] `security/` → Information security
- [x] `observability/` → Monitoring, logging, tracing
- [x] `scalability/` → Performance, caching, queues
- [x] `versioning/` → API versioning, DB migrations
- [x] `design-system/` → Design tokens and UI patterns
- [x] `testing-strategy/` → Test strategy and QA
- [x] `devops/` → CI/CD and environments
- [x] `data-architecture/` → Data modeling and pipelines
- [x] `api/` → API conventions and standards
- [x] `ai-ml/` → LLM usage, prompts, guardrails

### Custom modules (project-specific)
- [x] `lgpd-br/` → LGPD compliance, data lifecycle, consent management
- [x] `affiliate/` → affiliate links, monetization rules, disclosure
- [x] `messaging/` → WhatsApp, Telegram, communication constraints
- [x] `persona/` → AI persona behavior, tone, boundaries
- [x] `pricing/` → price validation, coupon handling, data consistency

## Model Presets (L4)
### Enabled
- [x] `compliance/` → Laws, regulations, ISOs
- [x] `security/` → Information security
- [x] `observability/` → Monitoring, logging, tracing
- [x] `scalability/` → Performance, caching, queues
- [x] `versioning/` → API versioning, DB migrations, semver
- [x] `design-system/` → Design tokens, component patterns, UI strategy
- [ ] `accessibility/` → a11y, WCAG
- [ ] `i18n/` → Internationalization, localization
- [x] `testing-strategy/` → Test pyramid, QA
- [x] `devops/` → CI/CD, IaC, environments
- [x] `data-architecture/` → Modeling, pipelines, analytics
- [x] `api/` → API conventions, endpoints, error format, pagination
- [x] `ai-ml/` → Models, prompts, evals, guardrails
- [ ] `long-term-memory/` → Vector DB, semantic search (L4)

Agents use different models based on task complexity and cost:

| Agent | Model | Why |
|---|---|---|
| Lead (you) | opus | Complex reasoning, coding, architecture |
| `security-auditor` | opus | Deep vulnerability analysis, subtle patterns |
| `compliance-auditor` | opus | Legal/regulatory interpretation (LGPD, affiliate compliance) |
| `quality-guardian` | sonnet | Objective checklists, fast feedback |
| `performance-auditor` | sonnet | N+1 queries, unbounded loops, caching, pagination |
| `domain-auditor` | sonnet | Business rules (affiliate logic, pricing validation, messaging constraints) |
| `monitoring-agent` | haiku | Health checks, logs, metrics, operational monitoring |

### Deliverables verification (L4)
Agent output is validated against schemas in `docs/specs/deliverables/`.

The `SubagentStop` hook checks that agents include all required fields:
- severity
- location
- impact
- remediation

### Project-specific requirements
- Compliance outputs must include:
  - data classification (personal / sensitive / non-personal)
  - legal basis (when applicable)
- Affiliate-related outputs must include:
  - disclosure requirement
  - validation status (price/coupon)
- Messaging outputs must include:
  - consent requirement
  - delivery constraints

Add new schemas with one required field per line — see `docs/specs/deliverables/_template.schema`.

## Gotchas
- Prices and coupons can change frequently → never assume validity without validation
- Affiliate links must always be disclosed → failure to disclose may cause legal and platform issues
- Messaging platforms (WhatsApp, Telegram, Instagram) have strict rate limits and policies → avoid spam-like behavior
- User data must never be stored or processed without clear purpose and documentation (LGPD)
- Do not log or expose sensitive data (tokens, personal info, credentials)
- AI-generated content must not simulate real human experience or usage
- Do not assume product quality or make exaggerated claims without evidence
- External APIs (pricing, coupons, marketplaces) may fail or return outdated data → always handle fallback
- Messaging delivery is not guaranteed → must handle retries and failures safely
- Avoid hardcoding business rules (pricing, affiliate logic, consent rules)
- Always maintain traceability for actions affecting users or data

## Memory (L4)
Long-term semantic search via vector DB. See `docs/specs/long-term-memory/`.

- Index: `python memory/index.py`
- Search: `python memory/query.py "query"`
- Incremental: `python memory/index.py --incremental`
- Global (cross-project): `python memory/query.py "query" --global`
- Both (merged): `python memory/query.py "query" --both`
- Learn from conversations: `/learn --conversations 5`
- Config: `memory/config.yaml`
- Skill auto-activated when referencing past decisions or historical context
- Global memory auto-promotes ADRs, post-mortems, and learner reports to `~/.claude/memory/global/`

### Project-specific memory priorities
- Store decisions related to:
  - data handling (LGPD)
  - affiliate rules and monetization logic
  - pricing validation strategies
  - messaging flows and constraints
- Always index:
  - ADRs (`docs/architecture/`)
  - Post-mortems (`docs/runbooks/`)
  - PRDs with critical decisions (`docs/product/`)
- Avoid storing:
  - sensitive personal data
  - raw user data without anonymization