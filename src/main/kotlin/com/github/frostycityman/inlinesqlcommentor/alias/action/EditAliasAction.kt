package com.github.frostycityman.inlinesqlcommentor.alias.action

import com.github.frostycityman.inlinesqlcommentor.alias.AliasService
import com.github.frostycityman.inlinesqlcommentor.alias.ui.AliasDialog
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.ui.Messages

/**
 * Action to edit the alias of the selected file.
 */
class EditAliasAction : AnAction() {

    override fun update(e: AnActionEvent) {
        val project = e.project
        val vf = ActionUtil.selectedFile(e)
        val enabled = project != null && vf != null && AliasService.getInstance(project!!).hasAlias(vf)
        e.presentation.isEnabledAndVisible = enabled
    }

    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        val vf = ActionUtil.selectedFile(e) ?: return

        val service = AliasService.getInstance(project)
        val current = service.getAlias(vf)

        val dialog = AliasDialog("Edit Alias", initial = current)
        if (!dialog.showAndGet()) return

        if (!dialog.isValidAlias()) {
            Messages.showErrorDialog(project, "Alias must be 1–40 characters and cannot contain whitespace characters.", "Invalid Alias")
            return
        }

        service.setAlias(vf, dialog.value())
        RefreshUtil.refreshProjectView(project)
    }
}