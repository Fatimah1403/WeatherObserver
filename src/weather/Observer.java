package weather;

public interface Observer {
    void update(Subject subject);
    default void doActions() {

    }
}
