package ru.netology.loginpassword;

import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class MemoryConsumer {
    private final List<byte[]> memoryHog = new ArrayList<>();

    public void consumeMemory() {
        memoryHog.add(new byte[1024 * 1024]);
    }

    public int getCurrentHogSize() {
        return memoryHog.size();
    }
}
