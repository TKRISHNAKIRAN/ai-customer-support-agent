# AI Customer Support Agent

A full-stack AI customer support agent project designed with Java, Microsoft Semantic Kernel concepts, and an Azure-ready architecture.

## Problem
Customers wait for basic answers about orders, delivery, refunds, products, and complaints. This agent gives instant first-level support and escalates complex issues to a human.

## Features
- Chat-based customer support
- Order, delivery, refund, and product-help answers
- Complaint ticket creation
- Human support escalation
- Conversation history
- Knowledge-base based responses
- Free local demo mode without paid AI usage

## Tech Stack
- Java
- Microsoft Semantic Kernel (agent orchestration design)
- Azure-ready deployment architecture
- HTML, CSS, JavaScript
- MySQL-ready data model

## Free Demo Note
The public demo uses a local knowledge-base fallback so it can run without Azure charges. Azure OpenAI / Azure App Service can be connected later using environment variables. This repository does not claim a paid Azure deployment.

## Architecture
```text
Customer -> Web Chat UI -> Java Agent Service -> Semantic Kernel Plugins
                                      |-> Knowledge Base
                                      |-> Ticket Service
                                      |-> Human Escalation
                                      -> Azure-ready deployment
```

## Author
T Krishna Kiran  
GitHub: https://github.com/TKRISHNAKIRAN
