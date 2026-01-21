package com.github.frostycityman.inlinesqlcommentor.alias.action

import com.github.frostycityman.inlinesqlcommentor.alias.AliasService
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent

/**
 * Action to remove the alias from the selected file.
 */
class RemoveAliasAction : AnAction() {

    override fun update(e: AnActionEvent) {
        val project = e.project
        val vf = ActionUtil.selectedFile(e)
        val enabled = project != null && vf != null && AliasService.getInstance(project!!).hasAlias(vf)
        e.presentation.isEnabledAndVisible = enabled
    }

    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        val vf = ActionUtil.selectedFile(e) ?: return

        AliasService.getInstance(project).removeAlias(vf)
        RefreshUtil.refreshProjectView(project)
    }
}