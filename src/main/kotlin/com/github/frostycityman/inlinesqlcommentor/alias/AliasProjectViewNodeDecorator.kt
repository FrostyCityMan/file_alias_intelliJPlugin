package com.github.frostycityman.inlinesqlcommentor.alias

import com.intellij.ide.projectView.ProjectViewNode
import com.intellij.ide.projectView.ProjectViewNodeDecorator
import com.intellij.ide.projectView.PresentationData
import com.intellij.ide.projectView.impl.nodes.PsiFileNode
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.ui.ColoredTreeCellRenderer

/**
 * Decorates project view nodes by appending an alias string in brackets if one exists.
 */
class AliasProjectViewNodeDecorator : ProjectViewNodeDecorator {

    override fun decorate(node: ProjectViewNode<*>, data: PresentationData) {
        val project: Project = node.project ?: return
        val vf: VirtualFile = when (node) {
            is PsiFileNode -> node.virtualFile ?: return
            else -> node.virtualFile ?: return
        }

        val aliasService = AliasService.getInstance(project)
        val alias = aliasService.getAlias(vf) ?: return

        // Use the location string to render the alias next to the filename.
        data.locationString = "[$alias]"
    }

    override fun decorate(node: ProjectViewNode<*>, renderer: ColoredTreeCellRenderer) {
        // PresentationData handles the alias for modern IDEs; extend if needed.
    }
}
