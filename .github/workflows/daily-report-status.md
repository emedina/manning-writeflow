---
name: Daily Report Status
description: Generate a daily repository activity report as a GitHub issue.
intent: Keep repository collaborators informed about recent issue and commit activity.
engine: copilot
strict: true
on:
  schedule: daily
  workflow_dispatch:
permissions:
  contents: read
  issues: read
  copilot-requests: write
network:
  allowed: []
tools:
  github:
    mode: gh-proxy
    toolsets: [repos, issues]
safe-outputs:
  create-issue:
    max: 1
    title-prefix: "[Daily Report Status] "
    deduplicate-by-title: true
---

# Daily Report Status

Generate a repository activity report for the previous full UTC calendar day.
Include issue activity and commits to the repository's default branch. Group
findings by activity type, summarize the most significant changes, and link to
the relevant issues or commits. Do not infer activity that is not supported by
the available GitHub data.

Create one issue titled `[Daily Report Status] YYYY-MM-DD`, using the date of the
reporting window. Include the UTC window in the report. Before creating it,
check whether an issue with that title already exists; if so, call `noop` with
the existing issue reference. Also call `noop` with a brief reason if the
window has no qualifying activity or the available evidence is insufficient
for a reliable report. Use only the configured `create-issue` safe output for
issue creation.
