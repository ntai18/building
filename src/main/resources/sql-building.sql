CREATE TABLE account (
    id BIGSERIAL PRIMARY KEY ,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(20) UNIQUE,
    role VARCHAR(20) NOT NULL DEFAULT 'TENANT' CHECK (role IN ('ADMIN', 'MANAGER', 'TENANT')),
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE' CHECK (status IN ('ACTIVE', 'LOCKED', 'INACTIVE')),
    create_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_login_at TIMESTAMPTZ
);

CREATE TABLE audit_logs (
    id BIGSERIAL PRIMARY KEY,
    actor_id BIGINT,
    actor_username VARCHAR(50),
    actor_role VARCHAR(20),
    action VARCHAR(50) NOT NULL,
    entity_name VARCHAR(50) NOT NULL,
    entity_id VARCHAR(64),
    old_values JSONB,
    new_values JSONB,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- ============================================================================
-- NHÓM 2: TÒA NHÀ, PHÒNG & TÀI SẢN
-- ============================================================================
CREATE TABLE buildings (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    address TEXT NOT NULL,
    rules_note TEXT,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE building_managers (
    id BIGSERIAL PRIMARY KEY,
    building_id BIGINT NOT NULL REFERENCES buildings(id) ON DELETE CASCADE,
    user_id BIGINT NOT NULL REFERENCES account(id) ON DELETE CASCADE,
    is_primary BOOLEAN NOT NULL DEFAULT FALSE,
    assigned_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_building_managers_building_user UNIQUE (building_id, user_id) 
);

CREATE TABLE rooms (
    id BIGSERIAL PRIMARY KEY,
    building_id BIGINT NOT NULL REFERENCES buildings(id) ON DELETE RESTRICT,
    room_name VARCHAR(30) NOT NULL,
    floor_number INT NOT NULL,
    room_type VARCHAR(30) NOT NULL CHECK (room_type IN ('STUDIO', 'ONE_BEDROOM', 'TWO_BEDROOM', 'COMMERCIAL')),
    area_m2 NUMERIC(8,2),
    max_occupants INT NOT NULL DEFAULT 1 CHECK (max_occupants > 0),
    price NUMERIC(15,2) NOT NULL CHECK (price >= 0),
    current_electric NUMERIC(12,2) NOT NULL DEFAULT 0,
    current_water NUMERIC(12,2) NOT NULL DEFAULT 0,
    status VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE' CHECK (status IN ('AVAILABLE', 'RESERVED', 'OCCUPIED', 'MAINTENANCE')),
    description TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_rooms_building_code UNIQUE (building_id, room_name)
);



CREATE TABLE room_assets (
    id BIGSERIAL PRIMARY KEY,
    room_id BIGINT NOT NULL REFERENCES rooms(id) ON DELETE CASCADE,
    asset_code VARCHAR(50),
    asset_name VARCHAR(150) NOT NULL,
    category VARCHAR(50),
    quantity INT NOT NULL DEFAULT 1 CHECK (quantity > 0),
    unit_value NUMERIC(15,2) DEFAULT 0,
    condition_status VARCHAR(20) NOT NULL DEFAULT 'GOOD' CHECK (condition_status IN ('NEW', 'GOOD', 'WORN', 'DAMAGED', 'UNDER_REPAIR')),
    serial_number VARCHAR(100),
    notes TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- ============================================================================
-- NHÓM 3: KHÁCH THUÊ, HỢP ĐỒNG, THÀNH VIÊN, BÀN GIAO & PHƯƠNG TIỆN
-- ============================================================================
CREATE TABLE tenants (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT UNIQUE REFERENCES account(id) ON DELETE SET NULL,
    full_name VARCHAR(120) NOT NULL,
    phone VARCHAR(20) NOT NULL UNIQUE,
    email VARCHAR(120),
    cccd_number VARCHAR(20) NOT NULL UNIQUE,
    cccd_front_url TEXT,
    cccd_back_url TEXT,
    address TEXT,
    temp_residence_status VARCHAR(30) NOT NULL DEFAULT 'NOT_REGISTERED' CHECK (temp_residence_status IN ('NOT_REGISTERED', 'PENDING_DOCS', 'REGISTERED', 'EXPIRED')),
    temp_residence_expiry DATE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE contracts (
    id BIGSERIAL PRIMARY KEY,
    contract_code VARCHAR(40) NOT NULL UNIQUE,
    building_id BIGINT NOT NULL REFERENCES buildings(id) ON DELETE RESTRICT,
    room_id BIGINT NOT NULL REFERENCES rooms(id) ON DELETE RESTRICT,
    tenant_id BIGINT NOT NULL REFERENCES tenants(id) ON DELETE RESTRICT,
    status VARCHAR(20) NOT NULL CHECK (status IN ('RESERVED', 'ACTIVE', 'TERMINATED', 'CANCELLED')),
    deposit_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    start_date DATE,
    end_date DATE,
    actual_move_in_date DATE,
    actual_termination_date DATE,
    rent_price NUMERIC(15,2) NOT NULL CHECK (rent_price >= 0),
    security_deposit_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    payment_cycle_months INT NOT NULL DEFAULT 1 CHECK (payment_cycle_months > 0),
    electric_index NUMERIC(12,2),
    water_index NUMERIC(12,2),
    handover_note TEXT,
    cancellation_reason TEXT,
    created_by BIGINT REFERENCES account(id) ON DELETE SET NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE contract_members (
    id BIGSERIAL PRIMARY KEY,
    contract_id BIGINT NOT NULL REFERENCES contracts(id) ON DELETE CASCADE,
    tenant_id BIGINT NOT NULL REFERENCES tenants(id) ON DELETE RESTRICT,
    is_representative BOOLEAN NOT NULL DEFAULT FALSE,
    join_date DATE NOT NULL,
    leave_date DATE,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT uk_contract_members_contract_tenant UNIQUE (contract_id, tenant_id)
);


CREATE TABLE contract_handover_assets (
    id BIGSERIAL PRIMARY KEY,
    contract_id BIGINT NOT NULL REFERENCES contracts(id) ON DELETE CASCADE,
    room_asset_id BIGINT NOT NULL REFERENCES room_assets(id) ON DELETE RESTRICT,
    asset_name_snapshot VARCHAR(150) NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    checkin_condition VARCHAR(20) NOT NULL,
    checkout_condition VARCHAR(20),
    damage_compensation_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    note TEXT
);


CREATE TABLE contract_vehicles (
    id BIGSERIAL PRIMARY KEY,
    contract_id BIGINT NOT NULL REFERENCES contracts(id) ON DELETE CASCADE,
    owner_tenant_id BIGINT REFERENCES tenants(id) ON DELETE SET NULL,
    vehicle_type VARCHAR(30) NOT NULL CHECK (vehicle_type IN ('MOTORBIKE', 'ELECTRIC_VEHICLE', 'CAR', 'BICYCLE')),
    license_plate VARCHAR(30) NOT NULL,
    vehicle_name_color VARCHAR(150),
    image_url TEXT,
    is_free_parking BOOLEAN NOT NULL DEFAULT FALSE,
    monthly_fee_override NUMERIC(15,2),
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE' CHECK (status IN ('ACTIVE', 'INACTIVE')),
    registered_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deactivated_at TIMESTAMPTZ
);


-- ============================================================================
-- NHÓM 4: QUẢN LÝ DỊCH VỤ & CẤU HÌNH ĐƠN GIÁ 3 CẤP
-- ============================================================================
CREATE TABLE service_catalogs (
    id BIGSERIAL PRIMARY KEY,
    service_code VARCHAR(30) NOT NULL UNIQUE,
    name VARCHAR(120) NOT NULL,
    category VARCHAR(30) NOT NULL,
    charge_basis VARCHAR(30) NOT NULL CHECK (charge_basis IN ('METERED_ELECTRIC', 'METERED_WATER', 'PER_PERSON', 'PER_VEHICLE_TYPE', 'FIXED_PER_ROOM', 'ON_DEMAND')),
    default_unit_price NUMERIC(15,2) NOT NULL CHECK (default_unit_price >= 0),
    unit_label VARCHAR(30) NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE building_services (
    id BIGSERIAL PRIMARY KEY,
    building_id BIGINT NOT NULL REFERENCES buildings(id) ON DELETE CASCADE,
    service_catalog_id BIGINT NOT NULL REFERENCES service_catalogs(id) ON DELETE RESTRICT,
    unit_price NUMERIC(15,2) NOT NULL CHECK (unit_price >= 0),
    is_mandatory BOOLEAN NOT NULL DEFAULT FALSE,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_building_services_building_catalog UNIQUE (building_id, service_catalog_id)
);

CREATE TABLE contract_services (
    id BIGSERIAL PRIMARY KEY,
    contract_id BIGINT NOT NULL REFERENCES contracts(id) ON DELETE CASCADE,
    service_catalog_id BIGINT NOT NULL REFERENCES service_catalogs(id) ON DELETE RESTRICT,
    custom_unit_price NUMERIC(15,2) CHECK (custom_unit_price IS NULL OR custom_unit_price >= 0),
    free_quantity_quota INT NOT NULL DEFAULT 0 CHECK (free_quantity_quota >= 0),
    registered_quantity INT NOT NULL DEFAULT 1 CHECK (registered_quantity >= 0),
    start_date DATE NOT NULL,
    end_date DATE,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE' CHECK (status IN ('ACTIVE', 'INACTIVE'))
);


-- ============================================================================
-- NHÓM 5: CHỐT CHỈ SỐ, HÓA ĐƠN SNAPSHOT, THANH TOÁN & QUYẾT TOÁN
-- ============================================================================
CREATE TABLE meter_readings (
    id BIGSERIAL PRIMARY KEY,
    building_id BIGINT NOT NULL REFERENCES buildings(id) ON DELETE RESTRICT,
    room_id BIGINT NOT NULL REFERENCES rooms(id) ON DELETE RESTRICT,
    contract_id BIGINT NOT NULL REFERENCES contracts(id) ON DELETE RESTRICT,
    billing_month VARCHAR(7) NOT NULL,
    meter_type VARCHAR(20) NOT NULL CHECK (meter_type IN ('ELECTRIC', 'WATER')),
    old_index NUMERIC(12,2) NOT NULL CHECK (old_index >= 0),
    new_index NUMERIC(12,2) NOT NULL,
    consumption NUMERIC(12,2) NOT NULL CHECK (consumption >= 0),
    proof_image_url TEXT,
    is_locked BOOLEAN NOT NULL DEFAULT FALSE,
    recorded_by BIGINT REFERENCES account(id) ON DELETE SET NULL,
    recorded_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_meter_readings_contract_month_type UNIQUE (contract_id, billing_month, meter_type),
    CONSTRAINT chk_meter_readings_index CHECK (new_index >= old_index)
);


CREATE TABLE invoices (
    id BIGSERIAL PRIMARY KEY,
    invoice_code VARCHAR(40) NOT NULL UNIQUE, 
    building_id BIGINT NOT NULL REFERENCES buildings(id) ON DELETE RESTRICT,
    room_id BIGINT NOT NULL REFERENCES rooms(id) ON DELETE RESTRICT,
    contract_id BIGINT NOT NULL REFERENCES contracts(id) ON DELETE RESTRICT,
    billing_month VARCHAR(7) NOT NULL,
    issue_date DATE NOT NULL,
    due_date DATE NOT NULL,
    is_prorated BOOLEAN NOT NULL DEFAULT FALSE,
    room_rent_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    metered_service_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    fixed_service_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    vehicle_service_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    repair_surcharge_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    previous_debt_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    discount_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    total_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    paid_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    remaining_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    status VARCHAR(20) NOT NULL DEFAULT 'DRAFT' CHECK (status IN ('DRAFT', 'UNPAID', 'PARTIALLY_PAID', 'PAID', 'OVERDUE', 'CANCELLED', 'VOID')),
    note TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_invoices_contract_month UNIQUE (contract_id, billing_month)
);

CREATE TABLE invoice_items (
    id BIGSERIAL PRIMARY KEY,
    invoice_id BIGINT NOT NULL REFERENCES invoices(id) ON DELETE CASCADE,
    service_catalog_id BIGINT REFERENCES service_catalogs(id) ON DELETE SET NULL,
    item_type VARCHAR(30) NOT NULL,
    item_name_snapshot VARCHAR(150) NOT NULL,
    old_index_snapshot NUMERIC(12,2),
    new_index_snapshot NUMERIC(12,2),
    quantity_snapshot NUMERIC(12,2) NOT NULL,
    unit_label_snapshot VARCHAR(30),
    unit_price_snapshot NUMERIC(15,2) NOT NULL,
    price_source_snapshot VARCHAR(30) NOT NULL CHECK (price_source_snapshot IN ('CONTRACT_AGREED', 'CONTRACT_OVERRIDE', 'BUILDING_CONFIG', 'SYSTEM_DEFAULT', 'PRORATED_MANUAL')),
    amount NUMERIC(15,2) NOT NULL,
    calculation_note TEXT
);

CREATE TABLE payment_transactions (
    id BIGSERIAL PRIMARY KEY,
    invoice_id BIGINT NOT NULL REFERENCES invoices(id) ON DELETE RESTRICT,
    contract_id BIGINT NOT NULL REFERENCES contracts(id) ON DELETE RESTRICT,
    amount NUMERIC(15,2) NOT NULL CHECK (amount > 0),
    payment_method VARCHAR(30) NOT NULL,
    paid_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    proof_image_url TEXT,
    note TEXT
);


CREATE TABLE contract_settlements (
    id BIGSERIAL PRIMARY KEY,
    settlement_code VARCHAR(40) NOT NULL UNIQUE,
    contract_id BIGINT NOT NULL UNIQUE REFERENCES contracts(id) ON DELETE RESTRICT,
    termination_date DATE NOT NULL,
    final_electric_index NUMERIC(12,2),
    final_water_index NUMERIC(12,2),
    security_deposit_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    unpaid_invoices_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    final_month_utility_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    asset_damage_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    early_termination_penalty NUMERIC(15,2) NOT NULL DEFAULT 0,
    refund_to_tenant_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    additional_collect_amount NUMERIC(15,2) NOT NULL DEFAULT 0,
    status VARCHAR(20) NOT NULL DEFAULT 'COMPLETED',
    settled_by BIGINT REFERENCES account(id) ON DELETE SET NULL,
    settled_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- ============================================================================
-- NHÓM 6: BẢO TRÌ SỬA CHỮA & CHI PHÍ VẬN HÀNH
-- ============================================================================
CREATE TABLE maintenance_tickets (
    id BIGSERIAL PRIMARY KEY,
    ticket_code VARCHAR(30) NOT NULL UNIQUE,
    building_id BIGINT NOT NULL REFERENCES buildings(id) ON DELETE RESTRICT,
    room_id BIGINT NOT NULL REFERENCES rooms(id) ON DELETE RESTRICT,
    contract_id BIGINT REFERENCES contracts(id) ON DELETE SET NULL,
    tenant_id BIGINT REFERENCES tenants(id) ON DELETE SET NULL,
    title VARCHAR(200) NOT NULL,
    description TEXT NOT NULL,
    issue_images JSONB,
    priority VARCHAR(20) NOT NULL DEFAULT 'MEDIUM' CHECK (priority IN ('LOW', 'MEDIUM', 'HIGH', 'URGENT')),
    status VARCHAR(20) NOT NULL DEFAULT 'OPEN' CHECK (status IN ('OPEN', 'IN_PROGRESS', 'COMPLETED', 'CANCELLED')),
    repair_cost NUMERIC(15,2) NOT NULL DEFAULT 0,
    cost_bearer VARCHAR(30) CHECK (cost_bearer IN ('BUILDING', 'TENANT')),
    billed_in_invoice_id BIGINT REFERENCES invoices(id) ON DELETE SET NULL,
    assigned_staff_name VARCHAR(100),
    resolution_note TEXT,
    resolved_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE operating_expenses (
    id BIGSERIAL PRIMARY KEY,
    expense_code VARCHAR(40) NOT NULL UNIQUE,
    building_id BIGINT NOT NULL REFERENCES buildings(id) ON DELETE RESTRICT,
    room_id BIGINT REFERENCES rooms(id) ON DELETE SET NULL,
    maintenance_ticket_id BIGINT REFERENCES maintenance_tickets(id) ON DELETE SET NULL,
    category VARCHAR(40) NOT NULL CHECK (category IN ('ELECTRIC_PROVIDER', 'WATER_PROVIDER', 'MAINTENANCE_REPAIR', 'CLEANING_SECURITY', 'MARKETING_COMMISSION', 'OTHER')),
    amount NUMERIC(15,2) NOT NULL CHECK (amount >= 0),
    expense_date DATE NOT NULL,
    vendor_name VARCHAR(150),
    description TEXT NOT NULL,
    receipt_image_url TEXT,
    recorded_by BIGINT REFERENCES account(id) ON DELETE SET NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE other_revenues (
    id BIGSERIAL PRIMARY KEY,
    revenue_code VARCHAR(40) NOT NULL UNIQUE,
    building_id BIGINT NOT NULL REFERENCES buildings(id) ON DELETE RESTRICT,
    room_id BIGINT REFERENCES rooms(id) ON DELETE SET NULL,
    contract_id BIGINT REFERENCES contracts(id) ON DELETE SET NULL,
    source_type VARCHAR(40) NOT NULL,
    amount NUMERIC(15,2) NOT NULL CHECK (amount >= 0),
    revenue_date DATE NOT NULL,
    description TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE INDEX idx_other_revenues_building_date ON other_revenues(building_id, revenue_date);