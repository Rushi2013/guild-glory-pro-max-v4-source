package androidx.compose.foundation.text.input.internal;
/* compiled from: StatelessInputConnection.android.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/text/input/internal/Api25CommitContentImpl;", "", "()V", "commitContent", "", "inputConnection", "Landroid/view/inputmethod/InputConnection;", "inputContentInfo", "Landroid/view/inputmethod/InputContentInfo;", "flags", "", "opts", "Landroid/os/Bundle;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class Api25CommitContentImpl {
    public static final androidx.compose.foundation.text.input.internal.Api25CommitContentImpl INSTANCE = null;

    static {
            androidx.compose.foundation.text.input.internal.Api25CommitContentImpl r0 = new androidx.compose.foundation.text.input.internal.Api25CommitContentImpl
            r0.<init>()
            androidx.compose.foundation.text.input.internal.Api25CommitContentImpl.INSTANCE = r0
            return
    }

    private Api25CommitContentImpl() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean commitContent(android.view.inputmethod.InputConnection r1, android.view.inputmethod.InputContentInfo r2, int r3, android.os.Bundle r4) {
            r0 = this;
            boolean r1 = r1.commitContent(r2, r3, r4)
            return r1
    }
}
