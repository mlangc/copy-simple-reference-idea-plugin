package com.github.mlangc.copy.simple.reference.idea.plugin;

import com.intellij.openapi.actionSystem.ActionManager;
import com.intellij.openapi.actionSystem.ActionUpdateThread;
import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.actionSystem.CommonDataKeys;
import com.intellij.openapi.actionSystem.IdeActions;
import com.intellij.openapi.actionSystem.Presentation;
import com.intellij.openapi.ide.CopyPasteManager;
import com.intellij.openapi.project.DumbAwareAction;
import com.intellij.psi.PsiClass;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiField;
import com.intellij.psi.PsiFile;
import com.intellij.psi.PsiJavaFile;
import com.intellij.psi.PsiMethod;
import com.intellij.psi.util.PsiTreeUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;

public class CopySimpleReferenceAction extends DumbAwareAction {

    @Override
    public void actionPerformed(@NotNull AnActionEvent event) {
        PsiElement psiElement = event.getData(CommonDataKeys.PSI_ELEMENT);
        PsiJavaFile javaFile = findJavaFile(psiElement, event.getData(CommonDataKeys.PSI_FILE));
        if (!isSupportedJavaEntity(psiElement, javaFile)) {
            return;
        }

        AnAction copyReferenceAction = ActionManager.getInstance().getAction(IdeActions.ACTION_COPY_REFERENCE);
        if (copyReferenceAction == null) {
            return;
        }

        Presentation presentation = copyReferenceAction.getTemplatePresentation().clone();
        AnActionEvent delegatedEvent = AnActionEvent.createEvent(
                copyReferenceAction,
                event.getDataContext(),
                presentation,
                event.getPlace(),
                event.getUiKind(),
                event.getInputEvent()
        );
        copyReferenceAction.actionPerformed(delegatedEvent);

        String copiedText = CopyPasteManager.getInstance().getContents(DataFlavor.stringFlavor);
        if (copiedText == null) {
            return;
        }

        String simplified = ReferenceSimplifier.simplifyReferences(copiedText, javaFile.getPackageName());
        if (!copiedText.equals(simplified)) {
            CopyPasteManager.getInstance().setContents(new StringSelection(simplified));
        }
    }

    @Override
    public void update(@NotNull AnActionEvent event) {
        PsiElement psiElement = event.getData(CommonDataKeys.PSI_ELEMENT);
        PsiJavaFile javaFile = findJavaFile(psiElement, event.getData(CommonDataKeys.PSI_FILE));
        event.getPresentation().setEnabledAndVisible(isSupportedJavaEntity(psiElement, javaFile));
    }

    @Override
    public @NotNull ActionUpdateThread getActionUpdateThread() {
        return ActionUpdateThread.BGT;
    }

    private static boolean isSupportedJavaEntity(@Nullable PsiElement psiElement, @Nullable PsiJavaFile javaFile) {
        if (psiElement == null || javaFile == null) {
            return false;
        }
        return PsiTreeUtil.getParentOfType(psiElement, PsiClass.class, false) != null
                || PsiTreeUtil.getParentOfType(psiElement, PsiMethod.class, false) != null
                || PsiTreeUtil.getParentOfType(psiElement, PsiField.class, false) != null;
    }

    private static @Nullable PsiJavaFile findJavaFile(@Nullable PsiElement psiElement, @Nullable PsiFile psiFile) {
        if (psiFile instanceof PsiJavaFile javaFile) {
            return javaFile;
        }
        PsiFile containingFile = psiElement == null ? null : psiElement.getContainingFile();
        return containingFile instanceof PsiJavaFile javaFile ? javaFile : null;
    }
}
