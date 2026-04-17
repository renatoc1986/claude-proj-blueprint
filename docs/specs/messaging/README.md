# Messaging Specification

## Purpose
Define rules and constraints for sending messages through channels like Telegram, WhatsApp and Instagram.

---

## Consent Rules
- Messages can only be sent after explicit user interaction (opt-in)
- Example: `/start` command in Telegram
- Users must be able to opt-out easily
- No implicit or forced subscription

---

## Allowed Messages
- Product offers
- Promotions
- Informational messages related to user interest

---

## Forbidden Behavior
- Sending messages without user consent
- High-frequency messaging (spam-like behavior)
- Sending irrelevant content
- Re-subscribing users automatically after opt-out

---

## Message Structure
Every promotional message must include:

- Title (clear and objective)
- Description (short and useful)
- Affiliate link (when applicable)
- Disclosure:
  - Must indicate promotional/affiliate nature

Example:
---

## Rate Limits
- Respect platform limits (Telegram, WhatsApp, Instagram)
- Avoid bursts of messages
- Prefer controlled and spaced sending

---

## Error Handling
- Retry failed messages safely
- Avoid duplicate sends
- Log failures for analysis

---

## Observability
- Log:
  - message sent
  - timestamp
  - user id (non-sensitive)
  - success/failure
- Never log sensitive user data

---

## LGPD Considerations
- Store only necessary user identifiers
- Do not store message content unnecessarily
- Allow user data removal upon request