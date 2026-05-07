package fr.aimcvent.statistic.api;

import fr.aimcvent.kernel.api.service.Service;
import fr.aimcvent.player.api.Player;

import java.sql.Date;
import java.util.UUID;

public interface Statistic<T extends Number> {
    UUID id();

    Player player();

    Service service();

    String name();

    T value();

    Date updatedAt();

    Date createdAt();
}
