---
name: "RampUp Design System"
description: "Crisp alabaster and deep plum workspace for AI-powered RAG onboarding, grounded document citations, and skill verification."
---

## Overview

RampUp is an AI-powered RAG Onboarding & Training Assistant built for new hires who need fast, verifiable answers from company knowledge bases. The interface balances editorial clarity with technical precision: a crisp Alabaster canvas and pure White cards keep reading and Q&A effortless, while a Deep Plum navigation rail anchors the workspace with authority. Electric Violet drives primary actions and active learning states, and Teal signals verified RAG citations, grounded similarity scores, and completed onboarding milestones.

## Colors

The palette pairs high-key neutral surfaces (`#FAFAFA` Alabaster canvas, `#FFFFFF` White cards) with a Deep Plum (`#2E1065`) sidebar, Electric Violet (`#7C3AED`) primary CTAs, and Teal (`#0D9488`) for verified citations and completed milestones. Hairline neutral borders (`#E4E4E7`) define structure without heavy shadows.

- **Alabaster & White Surfaces:** Keep long-form RAG answers, document tables, and quiz prompts crisp and glare-free.
- **Deep Plum (`#2E1065`):** Grounds the persistent left navigation rail with high contrast and clear separation from the main workspace.
- **Electric Violet (`#7C3AED`):** Reserved for primary calls to action, active focus states, and primary progress indicators.
- **Verified Teal (`#0D9488`):** Reserved for grounded RAG citations, verified source badges, and completed onboarding milestones.

```yaml
colors:
  alabaster: "#FAFAFA"
  deep-plum: "#2E1065"
  on-deep-plum: "#FFFFFF"
  deep-plum-hover: "#3F1D7A"
  electric-violet: "#7C3AED"
  on-electric-violet: "#FFFFFF"
  electric-violet-soft: "#F5F3FF"
  on-electric-violet-soft: "#4C1D95"
  verified-teal: "#0D9488"
  verified-teal-dark: "#005049"
  verified-teal-soft: "#F0FDFA"
  on-verified-teal-soft: "#0F766E"
  hairline-border: "#E4E4E7"
  primary: "#7C3AED"
  on-primary: "#FFFFFF"
  primary-container: "#F5F3FF"
  on-primary-container: "#4C1D95"
  secondary: "#0F766E"
  on-secondary: "#FFFFFF"
  secondary-container: "#F0FDFA"
  on-secondary-container: "#0F766E"
  surface: "#FAFAFA"
  on-surface: "#18181B"
  surface-container-lowest: "#FFFFFF"
  surface-container-low: "#F4F4F5"
  surface-container: "#F4F4F5"
  surface-container-high: "#E4E4E7"
  on-surface-variant: "#52525B"
  outline: "#A1A1AA"
  outline-variant: "#E4E4E7"
  success: "#0F766E"
  on-success: "#FFFFFF"
  warning: "#B45309"
  on-warning: "#FFFFFF"
  warning-container: "#FEF3C7"
  on-warning-container: "#92400E"
  error: "#DC2626"
  on-error: "#FFFFFF"
  error-container: "#FEE2E2"
  on-error-container: "#991B1B"
```

## Typography

RampUp uses **Plus Jakarta Sans** for all headings, navigation, and body copy, paired with **JetBrains Mono** for technical metadata—document IDs, chunk counts, cosine similarity scores, and timestamps. Monospace figures use tabular numerals for clean vertical alignment in tables and citation panels.

```yaml
typography:
  display-lg:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 36px
    fontWeight: 700
    lineHeight: 44px
    letterSpacing: -0.5px
  display-lg-mobile:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 28px
    fontWeight: 700
    lineHeight: 36px
    letterSpacing: -0.25px
  headline-lg:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 24px
    fontWeight: 700
    lineHeight: 32px
    letterSpacing: -0.3px
  headline-md:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 20px
    fontWeight: 600
    lineHeight: 28px
    letterSpacing: -0.2px
  title-md:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 16px
    fontWeight: 600
    lineHeight: 24px
    letterSpacing: -0.1px
  body-md:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 14px
    fontWeight: 400
    lineHeight: 22px
    letterSpacing: 0px
  body-sm:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 13px
    fontWeight: 400
    lineHeight: 20px
    letterSpacing: 0px
  label-lg:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 14px
    fontWeight: 600
    lineHeight: 20px
    letterSpacing: 0px
  label-md:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 12px
    fontWeight: 600
    lineHeight: 16px
    letterSpacing: 0.2px
  label-sm:
    fontFamily: "Plus Jakarta Sans"
    fontSize: 12px
    fontWeight: 600
    lineHeight: 14px
    letterSpacing: 0.3px
  mono-md:
    fontFamily: "JetBrains Mono"
    fontSize: 13px
    fontWeight: 500
    lineHeight: 18px
    letterSpacing: 0px
  mono-sm:
    fontFamily: "JetBrains Mono"
    fontSize: 12px
    fontWeight: 500
    lineHeight: 16px
    letterSpacing: 0px
```

## Layout & Spacing

The desktop shell (1440x1024) pairs a fixed-width `260px` Deep Plum left sidebar with a fluid Alabaster main workspace (`1fr`). On smaller viewports (`< 1024px`), the sidebar collapses behind a top bar toggle and multi-column grids stack to single columns. A strict `4px` / `8px` spacing scale governs all internal card padding and grid gutters.

```yaml
spacing:
  gutter-xs: 4px
  gutter-sm: 8px
  gutter-md: 16px
  gutter-lg: 24px
  gutter-xl: 32px
  section: 32px
  page-margin: 32px
```

## Elevation & Depth

RampUp uses a crisp, flat-first hierarchy built on **surface contrast and hairline borders** (`1px solid #E4E4E7`). White cards (`#FFFFFF`) sit directly on the Alabaster canvas (`#FAFAFA`) with hairline borders and no heavy drop shadows. Interactive hover states subtly shift border contrast or background tint rather than lifting with large shadows.

## Shapes

Corners are clean, modern, and geometric: `8px` for buttons, inputs, and inline citation chips; `12px` for cards, quiz containers, and upload dropzones; and `9999px` (pill) for status badges and progress bars.

```yaml
rounded:
  sm: 6px
  DEFAULT: 8px
  md: 12px
  lg: 16px
  full: 9999px
```

## Motion & Micro-interaction

Interactions are crisp and immediate. Button hovers, checkbox toggles, and citation chip highlights settle within `120ms`. Panel transitions and quiz answer feedback land within `200ms` using an ease-out curve. Nothing loops or animates purely for decoration.

```yaml
motion:
  state-change:
    duration: 120ms
    delay: 0ms
    timingFunction: ease-out
  surface-enter:
    duration: 200ms
    delay: 0ms
    timingFunction: cubic-bezier(0.2, 0, 0, 1)
```

## Voice & Content Strategy

Copy is direct, encouraging, and grounded in verifiable facts.

- **Tone of voice:** Clear, supportive, and precise—never overly casual or filled with buzzwords.
- **Capitalisation:** Sentence case for headings, buttons, and table headers; Title Case for proper product sections (Onboarding Hub, Knowledge Base, RAG Assistant, Skill Quizzes).
- **Button and action labels:** Verb-first phrases naming the concrete outcome (`Ingest Training URL`, `Upload Documents`, `Check Answer`, `Ask Assistant`).
- **Numbers and metadata:** All document IDs (`DOC-1042`), chunk counts (`42 chunks`), cosine similarity scores (`0.94`), and timestamps (`2m ago`) render in `JetBrains Mono` with `tabular-nums`.

## Components

Component implementations live as individual HTML sticker sheet files in
`components/`. Each file contains the canonical, styled HTML components with
`<!-- COMPONENT: name -->` comment markers. Read each file before use.

- **Badge** → `@components/badge.html` — `badge-numeric`, `badge-dot`
- **Button** → `@components/button.html` — `button-primary`, `button-icon`, `button-with-icon`
- **Card** → `@components/card.html` — `card-elevated`, `card-action`, `card-interactive`, `card-interactive-2`
- **Input Field** → `@components/input-field.html` — `input-field-text`, `input-field-icon`
- **Table** → `@components/table.html` — `table-standard`, `table-interactive`, `table-selectable`
