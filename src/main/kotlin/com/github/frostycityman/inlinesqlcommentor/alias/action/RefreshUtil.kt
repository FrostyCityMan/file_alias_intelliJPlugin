package com.github.frostycityman.inlinesqlcommentor.alias.action

import com.intellij.ide.projectView.ProjectView
import com.intellij.openapi.project.Project

object RefreshUtil {
    fun refreshProjectView(project: Project) {
        ProjectView.getInstance(project).refresh()
    }
}
