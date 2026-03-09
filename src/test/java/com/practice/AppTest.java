package com.practice;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {
    @Test
    public void testAppRuns() {
        assertDoesNotThrow(() -> App.main(new String[]{}));
    }
}
