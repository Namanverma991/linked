package com.example.linked

import org.junit.Assert.assertEquals
import org.junit.Test

class LinkTaskTest {
    @Test
    fun demoTaskHasStableId() {
        assertEquals("demo", LinkTask.Demo.id)
    }
}
