package com.github.frostycityman.inlinesqlcommentor.alias.action

import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.actionSystem.CommonDataKeys
import com.intellij.openapi.vfs.VirtualFile

/**
 * Utility functions for actions.
 */
object ActionUtil {
    /**
     * Retrieve the selected VirtualFile from an action event, if any.
     */
    fun selectedFile(e: AnActionEvent): VirtualFile? = e.getData(CommonDataKeys.VIRTUAL_FILE)
}