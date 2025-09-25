-- Dados de exemplo para teste
INSERT INTO shipments (tracking_code, description, sender, recipient, origin_address, destination_address, status, created_at, updated_at)
VALUES
('TR12345678', 'Notebook Dell Inspiron', 'João Silva', 'Maria Santos', 'São Paulo, SP', 'Rio de Janeiro, RJ', 'CREATED', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('TR87654321', 'Smartphone Samsung', 'Pedro Costa', 'Ana Oliveira', 'Belo Horizonte, MG', 'Salvador, BA', 'IN_TRANSIT', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('TR11223344', 'Tablet iPad', 'Carlos Lima', 'Paula Silva', 'Brasília, DF', 'Fortaleza, CE', 'DELIVERED', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Eventos de rastreamento de exemplo
INSERT INTO tracking_events (shipment_id, status, description, location, event_date)
VALUES
(1, 'CREATED', 'Encomenda criada no sistema', 'São Paulo, SP', CURRENT_TIMESTAMP),
(2, 'CREATED', 'Encomenda criada no sistema', 'Belo Horizonte, MG', CURRENT_TIMESTAMP),
(2, 'COLLECTED', 'Encomenda coletada', 'Centro de Distribuição BH', CURRENT_TIMESTAMP),
(2, 'IN_TRANSIT', 'Encomenda em trânsito', 'Rodovia BR-101', CURRENT_TIMESTAMP),
(3, 'CREATED', 'Encomenda criada no sistema', 'Brasília, DF', CURRENT_TIMESTAMP),
(3, 'COLLECTED', 'Encomenda coletada', 'Centro de Distribuição Brasília', CURRENT_TIMESTAMP),
(3, 'IN_TRANSIT', 'Encomenda em trânsito', 'Centro de Distribuição Fortaleza', CURRENT_TIMESTAMP),
(3, 'OUT_FOR_DELIVERY', 'Saiu para entrega', 'Fortaleza, CE', CURRENT_TIMESTAMP),
(3, 'DELIVERED', 'Encomenda entregue', 'Fortaleza, CE', CURRENT_TIMESTAMP);