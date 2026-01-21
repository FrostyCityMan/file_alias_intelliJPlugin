package com.github.frostycityman.inlinesqlcommentor.alias.action

import com.github.frostycityman.inlinesqlcommentor.alias.AliasService
import com.github.frostycityman.inlinesqlcommentor.alias.ui.AliasDialog
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.ui.Messages

class SetAliasAction : AnAction() {

    override fun update(e: AnActionEvent) {
        val project = e.project
        val vf = ActionUtil.selectedFile(e)
        e.presentation.isEnabledAndVisible = project != null && vf != null
    }

    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        val vf = ActionUtil.selectedFile(e) ?: return

        val dialog = AliasDialog("Set Alias", initial = null)
        if (!dialog.showAndGet()) return

        if (!dialog.isValidAlias()) {
            Messages.showErrorDialog(
                project,
                "Alias는 1~40자이며 개행/탭을 포함할 수 없습니다.",
                "Invalid Alias"
            )
            return
        }

        AliasService.getInstance(project).setAlias(vf, dialog.value())
        RefreshUtil.refreshProjectView(project)
    }
}
