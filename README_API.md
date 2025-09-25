# Tracking API - Documentação

## Endpoints Disponíveis

### 1. Criar Encomenda
**POST** `/api/shipments`

**Body:**
```json
{
    "description": "Notebook Dell Inspiron",
    "sender": "João Silva",
    "recipient": "Maria Santos",
    "originAddress": "São Paulo, SP",
    "destinationAddress": "Rio de Janeiro, RJ"
}