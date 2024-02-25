package server.database;

import commons.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    Boolean existsById(long id);
    Boolean existsByInviteCode(String inviteCode);

    Event findById(long id);
    Event findByInviteCode(String inviteCode);
}
