package eu.hxreborn.phdp.ui.screen

private val packageNamePattern = Regex("""[A-Za-z][A-Za-z0-9_]*(\.[A-Za-z][A-Za-z0-9_]*)+""")

/** Validate syntax only: a selected notification source need not be visible to PackageManager. */
internal fun normalizeManualPackageName(input: String): String? {
    val name = input.trim()
    return name.takeIf { it == "android" || (it.length <= 255 && packageNamePattern.matches(it)) }
}

internal fun selectedUnlistedPackages(
    selectedPackages: Set<String>,
    installedPackageNames: Set<String>,
    query: String,
): List<String> =
    (selectedPackages - installedPackageNames)
        .filter { it.contains(query, ignoreCase = true) }
        .sorted()
