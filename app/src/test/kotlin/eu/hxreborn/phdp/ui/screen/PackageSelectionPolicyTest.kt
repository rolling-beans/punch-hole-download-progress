package eu.hxreborn.phdp.ui.screen

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PackageSelectionPolicyTest {
    @Test
    fun `manual package entry trims whitespace and preserves exact spelling`() {
        assertEquals("org.lineageos.updater", normalizeManualPackageName("  org.lineageos.updater  "))
        assertEquals("com.Example_app.v2", normalizeManualPackageName("com.Example_app.v2"))
        assertEquals("android", normalizeManualPackageName("android"))
    }

    @Test
    fun `invalid names are not accepted as package identifiers`() {
        listOf("", " ", "com", "com..example", ".com.example", "com.example.", "com.2app", "com.ex ample", "com/example", "com.app*")
            .forEach { assertNull(it, normalizeManualPackageName(it)) }
        assertNull(normalizeManualPackageName("com." + "a".repeat(252)))
    }

    @Test
    fun `selected packages absent from enumeration remain searchable and removable`() {
        val installed = setOf("com.android.chrome", "com.android.settings")
        val selected = setOf("com.android.chrome", "org.lineageos.updater", "com.example.missing")

        assertEquals(
            listOf("com.example.missing", "org.lineageos.updater"),
            selectedUnlistedPackages(selected, installed, ""),
        )
        assertEquals(
            listOf("org.lineageos.updater"),
            selectedUnlistedPackages(selected, installed, "UPDATER"),
        )
        assertEquals(
            emptyList<String>(),
            selectedUnlistedPackages(selected - "org.lineageos.updater", installed, "updater"),
        )
    }

    @Test
    fun `a newly visible selected package is not duplicated in the unlisted group`() {
        val selected = setOf("org.lineageos.updater")
        assertEquals(selected.toList(), selectedUnlistedPackages(selected, emptySet(), ""))
        assertEquals(emptyList<String>(), selectedUnlistedPackages(selected, selected, ""))
    }
}
