package com.github.frostycityman.inlinesqlcommentor.alias.ui

import com.intellij.openapi.ui.DialogWrapper
import com.intellij.ui.components.JBTextField
import java.awt.BorderLayout
import javax.swing.JComponent
import javax.swing.JLabel
import javax.swing.JPanel

/**
 * Dialog for entering or editing a file alias.
 */
class AliasDialog(
    title: String,
    initial: String? = null
) : DialogWrapper(true) {

    private val field = JBTextField(initial ?: "", 40)

    init {
        this.title = title
        init()
    }

    override fun createCenterPanel(): JComponent {
        val panel = JPanel(BorderLayout(0, 8))
        panel.add(JLabel("Alias (1–40 characters):"), BorderLayout.NORTH)
        panel.add(field, BorderLayout.CENTER)
        return panel
    }

    fun value(): String = field.text.trim()

    fun isValidAlias(): Boolean {
        val v = value()
        if (v.isBlank()) return false
        if (v.length > 40) return false
        if (v.contains('\n') || v.contains('\r') || v.contains('\t')) return false
        return true
    }
}