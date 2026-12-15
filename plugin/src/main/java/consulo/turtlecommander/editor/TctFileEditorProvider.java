package consulo.turtlecommander.editor;

import org.jspecify.annotations.Nullable;
import consulo.util.concurrent.coroutine.Coroutine;
import consulo.fileEditor.FileEditorRequest;
import consulo.annotation.component.ExtensionImpl;
import consulo.application.dumb.DumbAware;
import consulo.fileEditor.FileEditor;
import consulo.fileEditor.FileEditorPolicy;
import consulo.fileEditor.FileEditorProvider;
import consulo.project.Project;
import consulo.ui.annotation.RequiredUIAccess;
import consulo.virtualFileSystem.VirtualFile;

/**
 * Dumb aware: the explorer reads no index, and a provider which is not is skipped while the project indexes - which
 * is exactly when the editors open at startup, so the explorer tab was never restored.
 *
 * @author VISTALL
 * @since 2026-08-30
 */
@ExtensionImpl
public class TctFileEditorProvider implements FileEditorProvider<FileEditorRequest<VirtualFile>>, DumbAware {
    @Override
    public Coroutine<FileEditorRequest<VirtualFile>, @Nullable FileEditorRequest<VirtualFile>> acceptAsync() {
        return FileEditorProvider.acceptIf(request -> request.file() instanceof TctVirtualFile ? request : null);
    }

    @RequiredUIAccess
    @Override
    public FileEditor create(FileEditorRequest<VirtualFile> request) {
        return new TctFileEditor(request.project(), request.file());
    }

    @Override
    public String getEditorTypeId() {
        return "tct-file-editor";
    }

    @Override
    public FileEditorPolicy getPolicy() {
        return FileEditorPolicy.HIDE_DEFAULT_EDITOR;
    }
}
