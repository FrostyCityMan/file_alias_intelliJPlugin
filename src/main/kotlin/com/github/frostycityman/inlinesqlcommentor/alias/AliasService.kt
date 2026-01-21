package com.github.frostycityman.inlinesqlcommentor.alias

import com.intellij.openapi.components.PersistentStateComponent
import com.intellij.openapi.components.State
import com.intellij.openapi.components.Storage
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.VirtualFile
import java.util.concurrent.ConcurrentHashMap

/**
 * Project‑level service that stores and retrieves file aliases.
 */
@State(
    name = "FileAliasState",
    storages = [Storage("file-alias.xml")]
)
class AliasService(private val project: Project) : PersistentStateComponent<AliasState> {

    private var state: AliasState = AliasState()

    // In‑memory cache for fast lookups
    private val cache: MutableMap<String, String> = ConcurrentHashMap()

    override fun getState(): AliasState {
        // flush cache back into the persistent state before saving
        state.aliases = cache.toMutableMap()
        return state
    }

    override fun loadState(state: AliasState) {
        this.state = state
        cache.clear()
        cache.putAll(state.aliases)
    }

    fun getAlias(vf: VirtualFile): String? {
        val key = toProjectRelativeKey(vf) ?: return null
        return cache[key]
    }

    fun setAlias(vf: VirtualFile, alias: String) {
        val key = toProjectRelativeKey(vf) ?: return
        cache[key] = alias
    }

    fun removeAlias(vf: VirtualFile) {
        val key = toProjectRelativeKey(vf) ?: return
        cache.remove(key)
    }

    fun hasAlias(vf: VirtualFile): Boolean {
        val key = toProjectRelativeKey(vf) ?: return false
        return cache.containsKey(key)
    }

    /**
     * Convert an absolute VirtualFile path to a project‑relative key.
     * This makes alias mappings portable across machines.
     */
    private fun toProjectRelativeKey(vf: VirtualFile): String? {
        val basePath = project.basePath ?: return vf.path
        val abs = vf.path
        val base = basePath.replace('\\', '/').trimEnd('/')
        val path = abs.replace('\\', '/')
        return if (path.startsWith("$base/")) path.removePrefix("$base/") else path
    }

    companion object {
        fun getInstance(project: Project): AliasService =
            project.getService(AliasService::class.java)
    }
}