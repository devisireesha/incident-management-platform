CREATE TABLE incidents (
                           id UUID PRIMARY KEY,

                           title VARCHAR(150) NOT NULL,

                           description TEXT NOT NULL,

                           status VARCHAR(20) NOT NULL,

                           priority VARCHAR(20) NOT NULL,

                           reported_by UUID NOT NULL,

                           assigned_to UUID,

                           active BOOLEAN NOT NULL DEFAULT TRUE,

                           created_at TIMESTAMP WITH TIME ZONE NOT NULL,

                           updated_at TIMESTAMP WITH TIME ZONE NOT NULL,

                           CONSTRAINT fk_incident_reported_by
                               FOREIGN KEY (reported_by)
                                   REFERENCES users(id),

                           CONSTRAINT fk_incident_assigned_to
                               FOREIGN KEY (assigned_to)
                                   REFERENCES users(id)
);