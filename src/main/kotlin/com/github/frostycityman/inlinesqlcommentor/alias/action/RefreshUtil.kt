package com.github.frostycityman.inlinesqlcommentor.alias.action

import com.intellij.ide.projectView.ProjectView
import com.intellij.openapi.project.Project

/**
 * Helper to refresh the Project view after alias changes.
 */
object RefreshUtil {
    fun refreshProjectView(project: Project) {
        ProjectView.getInstance(project).refresh()
    }
}