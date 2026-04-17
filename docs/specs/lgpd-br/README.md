# LGPD-BR Specification

## Purpose
Define rules for collection, processing, storage and protection of personal data in compliance with Brazilian LGPD (Lei Geral de Proteção de Dados).

---

## Data Minimization
- Only collect data that is strictly necessary
- Avoid storing unnecessary personal information
- Prefer anonymous or pseudonymous identifiers when possible

---

## Data Collected (MVP)
- Telegram user ID (identifier)
- Interaction events (opt-in, opt-out, message received)

---

## Legal Basis
- Primary legal basis: Consent (user-initiated interaction)

Examples:
- User starts bot (`/start`)
- User subscribes to receive offers

---

## Consent Rules
- Consent must be:
  - explicit
  - informed
  - voluntary

- Must allow:
  - opt-in (start receiving messages)
  - opt-out (stop receiving messages)

- No pre-checked or implicit consent

---

## User Rights
Users must be able to:

- Access their data
- Request correction
- Request deletion
- Revoke consent

---

## Data Retention
- Store data only for as long as necessary
- Define retention policy per data type
- Delete data when:
  - user requests
  - no longer needed

---

## Data Storage
- Store only:
  - user ID
  - minimal interaction data
- Avoid storing:
  - sensitive personal data
  - unnecessary metadata

---

## Logging Rules
- Logs must:
  - avoid personal data exposure
  - use anonymized identifiers when possible
- Never log:
  - tokens
  - credentials
  - sensitive user information

---

## Security Rules
- Protect all tokens (Telegram, APIs, etc.)
- Use environment variables for secrets
- Restrict access to data
- Prevent unauthorized data exposure

---

## Messaging and Consent
- Only send messages to users who:
  - explicitly opted in
- Stop sending immediately after opt-out
- Never re-subscribe users automatically

---

## Data Deletion
- Provide a way to delete user data
- Ensure full removal from:
  - database
  - logs (where possible)
- Document deletion process in runbooks

---

## Observability
- Track:
  - opt-in events
  - opt-out events
  - data deletion requests
- Maintain audit logs (without exposing personal data)

---

## AI Usage Constraints
- AI must not:
  - infer sensitive data
  - create profiles without consent
- AI must respect data minimization

---

## Compliance Notes
- Align with LGPD principles:
  - purpose
  - adequacy
  - necessity
  - free access
  - data quality
  - transparency
  - security
- Ensure auditability of all data-related decisions