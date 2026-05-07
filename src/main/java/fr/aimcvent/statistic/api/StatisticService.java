package fr.aimcvent.statistic.api;

import fr.aimcvent.kernel.api.service.Service;
import fr.aimcvent.player.api.Player;

import java.util.List;

public interface StatisticService extends Service {
    List<Statistic<?>> all(Service service, Player player);

    List<Statistic<?>> all(Service service, Player player, boolean fetch);

    <T extends Number> Statistic<T> of(Service service, Player player, String name, Class<T> type);

    <T extends Number> Statistic<T> of(Service service, Player player, String name, Class<T> type, T def);

    <T extends Number> void set(Statistic<T> statistic, T value);

    <T extends Number> void add(Statistic<T> statistic, T value);

    <T extends Number> void remove(Statistic<T> statistic, T value);
}
