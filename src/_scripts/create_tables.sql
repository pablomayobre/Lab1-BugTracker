CREATE TABLE users
(
    id            bigint PRIMARY KEY generated always AS identity,
    username      text NOT NULL,
    email         text NOT NULL UNIQUE,
    password_hash text NOT NULL,
    first_name    text,
    last_name     text,
    is_admin      boolean                  DEFAULT false,
    is_active     boolean                  DEFAULT TRUE,
    created_at    timestamp WITH time zone DEFAULT NOW()
);

CREATE TABLE roles
(
    id                    bigint PRIMARY KEY generated always AS identity,
    name                  text NOT NULL UNIQUE,
    can_create_issue      boolean DEFAULT false,
    can_edit_issue        boolean DEFAULT false,
    can_change_status     boolean DEFAULT false,
    can_change_assignee   boolean DEFAULT false,
    can_change_estimate   boolean DEFAULT false,
    can_change_final_time boolean DEFAULT false,
    can_change_priority   boolean DEFAULT false,
    can_write_comment     boolean DEFAULT false,
    can_edit_comment      boolean DEFAULT false,
    can_be_assigned       boolean DEFAULT false
);

CREATE TABLE projects
(
    id          bigint PRIMARY KEY generated always AS identity,
    name        text NOT NULL,
    description text,
    created_at  timestamp WITH time zone DEFAULT NOW(),
    updated_at  timestamp WITH time zone DEFAULT NOW()
);

CREATE TABLE project_members
(
    id         bigint PRIMARY KEY generated always AS identity,
    user_id    bigint REFERENCES users (id),
    project_id bigint REFERENCES projects (id),
    role_id    bigint REFERENCES roles (id),
    is_active  boolean                  DEFAULT TRUE,
    joined_at  timestamp WITH time zone DEFAULT NOW()
);

CREATE TABLE issues
(
    id             bigint PRIMARY KEY generated always AS identity,
    title          text NOT NULL,
    description    text,
    STATUS         text,
    priority       text,
    severity       text,
    reporter_id    bigint REFERENCES project_members (id),
    assignee_id    bigint REFERENCES project_members (id),
    project_id     bigint REFERENCES projects (id),
    issue_number   int  NOT NULL,
    estimated_time int,
    execution_time int,
    created_at     timestamp WITH time zone DEFAULT NOW(),
    updated_at     timestamp WITH time zone DEFAULT NOW(),
    UNIQUE (project_id, issue_number)
);

CREATE TABLE comments
(
    id         bigint PRIMARY KEY generated always AS identity,
    content    text NOT NULL,
    author_id  bigint REFERENCES project_members (id),
    issue_id   bigint REFERENCES issues (id),
    created_at timestamp WITH time zone DEFAULT NOW(),
    updated_at timestamp WITH time zone DEFAULT NOW()
);

CREATE TABLE status_changes
(
    id         bigint PRIMARY KEY generated always AS identity,
    issue_id   bigint REFERENCES issues (id),
    author_id  bigint REFERENCES project_members (id),
    old_status text,
    new_status text,
    created_at timestamp WITH time zone DEFAULT NOW(),
    updated_at timestamp WITH time zone DEFAULT NOW()
);

CREATE TABLE assignment_changes
(
    id              bigint PRIMARY KEY generated always AS identity,
    issue_id        bigint REFERENCES issues (id),
    author_id       bigint REFERENCES project_members (id),
    old_assignee_id bigint REFERENCES project_members (id),
    new_assignee_id bigint REFERENCES project_members (id),
    created_at      timestamp WITH time zone DEFAULT NOW(),
    updated_at      timestamp WITH time zone DEFAULT NOW()
);

CREATE TABLE priority_changes
(
    id           bigint PRIMARY KEY generated always AS identity,
    issue_id     bigint REFERENCES issues (id),
    author_id    bigint REFERENCES project_members (id),
    old_priority text,
    new_priority text,
    created_at   timestamp WITH time zone DEFAULT NOW(),
    updated_at   timestamp WITH time zone DEFAULT NOW()
);

CREATE TABLE severity_changes
(
    id           bigint PRIMARY KEY generated always AS identity,
    issue_id     bigint REFERENCES issues (id),
    author_id    bigint REFERENCES project_members (id),
    old_severity text,
    new_severity text,
    created_at   timestamp WITH time zone DEFAULT NOW(),
    updated_at   timestamp WITH time zone DEFAULT NOW()
);

CREATE TABLE issue_activities
(
    id            bigint PRIMARY KEY generated always AS identity,
    issue_id      bigint REFERENCES issues (id),
    author_id     bigint REFERENCES project_members (id),
    activity_type text   NOT NULL,
    activity_id   bigint NOT NULL,
    created_at    timestamp WITH time zone DEFAULT NOW()
);

CREATE INDEX idx_issue_activities_issue_id ON issue_activities (issue_id, created_at DESC);

-- Unified activity feed view
CREATE VIEW issue_activity_feed AS
SELECT ba.id,
       ba.issue_id,
       ba.activity_type,
       ba.created_at,
       ba.author_id,
       u.username   AS author_username,
       u.first_name AS author_first_name,
       u.last_name  AS author_last_name,
       -- Status changes
       sc.old_status,
       sc.new_status,
       -- Assignment changes
       ac.old_assignee_id,
       ac.new_assignee_id,
       -- Priority changes
       pc.old_priority,
       pc.new_priority,
       -- Severity changes
       svc.old_severity,
       svc.new_severity,
       -- Comments
       c.content    AS comment_content
FROM issue_activities ba
         JOIN project_members pm ON ba.author_id = pm.id
         JOIN users u ON pm.user_id = u.id
         LEFT JOIN status_changes sc ON ba.activity_type = 'status_change'
    AND ba.activity_id = sc.id
         LEFT JOIN assignment_changes ac ON ba.activity_type = 'assignment_change'
    AND ba.activity_id = ac.id
         LEFT JOIN priority_changes pc ON ba.activity_type = 'priority_change'
    AND ba.activity_id = pc.id
         LEFT JOIN severity_changes svc ON ba.activity_type = 'severity_change'
    AND ba.activity_id = svc.id
         LEFT JOIN comments c ON ba.activity_type = 'comment'
    AND ba.activity_id = c.id;