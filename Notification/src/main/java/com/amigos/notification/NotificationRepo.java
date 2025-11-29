package com.amigos.notification;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @author pc
 **/
@Repository
public interface NotificationRepo extends JpaRepository<Notification, Long> {
}
