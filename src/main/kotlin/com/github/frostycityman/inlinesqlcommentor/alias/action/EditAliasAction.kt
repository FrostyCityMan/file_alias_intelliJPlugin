package com.github.frostycityman.inlinesqlcommentor.alias.action

import com.github.frostycityman.inlinesqlcommentor.alias.AliasService
import com.github.frostycityman.inlinesqlcommentor.alias.ui.AliasDialog
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.ui.Messages

class EditAliasAction : AnAction() {

    override fun update(e: AnActionEvent) {
        val project = e.project
        val vf = ActionUtil.selectedFile(e)
        val enabled = project != null && vf != null && AliasService.getInstance(project).hasAlias(vf)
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
            Messages.showErrorDialog(
                project,
                "Alias는 1~40자이며 개행/탭을 포함할 수 없습니다.",
                "Invalid Alias"
            )
            return
        }

        service.setAlias(vf, dialog.value())
        RefreshUtil.refreshProjectView(project)
    }
}
