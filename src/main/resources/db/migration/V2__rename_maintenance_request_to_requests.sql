--переименовать таблицу
ALTER TABLE maintenance_request RENAME TO requests;

-- удалить временное поле с названием оборудования
ALTER TABLE requests DROP COLUMN equipment_name;

-- поменять тип описания на TEXT
ALTER TABLE requests
ALTER COLUMN description TYPE TEXT;

-- добавить поля из ER-диаграммы
ALTER TABLE requests
    ADD COLUMN client_id BIGINT,
    ADD COLUMN created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    ADD COLUMN desired_date TIMESTAMP,
    ADD COLUMN deadline TIMESTAMP,
    ADD COLUMN contact_phone VARCHAR(50),
    ADD COLUMN communication_channel VARCHAR(100),
    ADD COLUMN address TEXT;