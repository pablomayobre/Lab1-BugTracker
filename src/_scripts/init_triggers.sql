-- Trigger to set issue number before inserting issues
CREATE OR REPLACE FUNCTION assign_issue_number() RETURNS TRIGGER AS
$$
DECLARE
    next_number int;

BEGIN
    IF new.issue_number IS NULL THEN
        SELECT coalesce(max(issue_number), 0) + 1
        INTO next_number
        FROM issues
        WHERE project_id = new.project_id;

        new.issue_number := next_number;

    END IF;

    RETURN new;

END;

$$ language plpgsql;

CREATE TRIGGER set_issue_number
    before
        INSERT
    ON issues
    FOR each ROW
EXECUTE FUNCTION assign_issue_number();

-- Triggers for issue_activities
CREATE OR REPLACE FUNCTION add_comment_activity() RETURNS TRIGGER AS
$$
BEGIN
    INSERT INTO issue_activities (issue_id, author_id, activity_type, activity_id)
    VALUES (new.issue_id,
            new.author_id,
            'comment',
            new.id);

    RETURN new;
END;
$$ language plpgsql;

CREATE OR REPLACE FUNCTION add_status_change_activity() RETURNS TRIGGER AS
$$
BEGIN
    INSERT INTO issue_activities (issue_id, author_id, activity_type, activity_id)
    VALUES (new.issue_id,
            new.author_id,
            'status_change',
            new.id);

    RETURN new;
END;
$$ language plpgsql;

CREATE OR REPLACE FUNCTION add_assignment_change_activity() RETURNS TRIGGER AS
$$
BEGIN
    INSERT INTO issue_activities (issue_id, author_id, activity_type, activity_id)
    VALUES (new.issue_id,
            new.author_id,
            'assignment_change',
            new.id);

    RETURN new;
END;
$$ language plpgsql;

CREATE OR REPLACE FUNCTION add_priority_change_activity() RETURNS TRIGGER AS
$$
BEGIN
    INSERT INTO issue_activities (issue_id, author_id, activity_type, activity_id)
    VALUES (new.issue_id,
            new.author_id,
            'priority_change',
            new.id);

    RETURN new;
END;
$$ language plpgsql;

CREATE OR REPLACE FUNCTION add_severity_change_activity() RETURNS TRIGGER AS
$$
BEGIN
    INSERT INTO issue_activities (issue_id, author_id, activity_type, activity_id)
    VALUES (new.issue_id,
            new.author_id,
            'severity_change',
            new.id);

    RETURN new;
END;
$$ language plpgsql;

CREATE TRIGGER add_comment_activity_trigger
    AFTER INSERT
    ON comments
    FOR EACH ROW
EXECUTE FUNCTION add_comment_activity();

CREATE TRIGGER add_status_change_activity_trigger
    AFTER INSERT
    ON status_changes
    FOR EACH ROW
EXECUTE FUNCTION add_status_change_activity();

CREATE TRIGGER add_assignment_change_activity_trigger
    AFTER INSERT
    ON assignment_changes
    FOR EACH ROW
EXECUTE FUNCTION add_assignment_change_activity();

CREATE TRIGGER add_priority_change_activity_trigger
    AFTER INSERT
    ON priority_changes
    FOR EACH ROW
EXECUTE FUNCTION add_priority_change_activity();

CREATE TRIGGER add_severity_change_activity_trigger
    AFTER INSERT
    ON severity_changes
    FOR EACH ROW
EXECUTE FUNCTION add_severity_change_activity();