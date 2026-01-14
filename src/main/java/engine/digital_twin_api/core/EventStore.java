package engine.digital_twin_api.core;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EventStore {

    private final File file;

    public EventStore(String name) {
        this.file = new File(name);
    }

    public synchronized void append(TwinEvent event) {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(file, true))) {
            out.writeObject(event);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public synchronized List<TwinEvent> getAllEvents() {
        List<TwinEvent> events = new ArrayList<>();
        if (!file.exists()) return events;

        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(file))) {

            while (true) {
                events.add((TwinEvent) in.readObject());
            }
        } catch (EOFException ignored) {
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return events;
    }
}
