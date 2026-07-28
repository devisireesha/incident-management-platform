CREATE TABLE incident_audit (
                                id UUID PRIMARY KEY,

                                incident_id UUID NOT NULL,
                                changed_by UUID NOT NULL,

                                action VARCHAR(100) NOT NULL,
                                old_value TEXT,
                                new_value TEXT,

                                created_at TIMESTAMP WITH TIME ZONE NOT NULL,

                                CONSTRAINT fk_audit_incident
                                    FOREIGN KEY (incident_id)
                                        REFERENCES incidents(id),

                                CONSTRAINT fk_audit_user
                                    FOREIGN KEY (changed_by)
                                        REFERENCES users(id)
);