package com.github.frostycityman.inlinesqlcommentor.alias

import com.intellij.util.xmlb.annotations.XMap

/**
 * State object used by AliasService to persist file aliases.
 * The keys are project‑relative file paths and the values are the alias strings.
 */
data class AliasState(
    var version: Int = 1,

    @XMap(propertyElementName = "aliases",
         keyAttributeName = "path",
         valueAttributeName = "alias")
    var aliases: MutableMap<String, String> = mutableMapOf()
)