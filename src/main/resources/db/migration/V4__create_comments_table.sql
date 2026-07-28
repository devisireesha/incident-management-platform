CREATE TABLE comments (
                          id UUID PRIMARY KEY,
                          message VARCHAR(1000) NOT NULL,

                          incident_id UUID NOT NULL,
                          author_id UUID NOT NULL,

                          created_at TIMESTAMP WITH TIME ZONE NOT NULL,
                          updated_at TIMESTAMP WITH TIME ZONE NOT NULL,

                          CONSTRAINT fk_comment_incident
                              FOREIGN KEY (incident_id)
                                  REFERENCES incidents(id),

                          CONSTRAINT fk_comment_author
                              FOREIGN KEY (author_id)
                                  REFERENCES users(id)
);