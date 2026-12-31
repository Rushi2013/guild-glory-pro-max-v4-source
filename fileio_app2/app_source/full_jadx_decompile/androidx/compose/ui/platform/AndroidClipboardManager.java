package androidx.compose.ui.platform;
/* compiled from: AndroidClipboardManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\u00060\u0006j\u0002`\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/platform/AndroidClipboardManager;", "Landroidx/compose/ui/platform/ClipboardManager;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "clipboardManager", "Landroid/content/ClipboardManager;", "(Landroid/content/ClipboardManager;)V", "nativeClipboard", "Landroidx/compose/ui/platform/NativeClipboard;", "getNativeClipboard", "()Landroid/content/ClipboardManager;", "getClip", "Landroidx/compose/ui/platform/ClipEntry;", "getText", "Landroidx/compose/ui/text/AnnotatedString;", "hasText", "", "setClip", "", "clipEntry", "setText", "annotatedString", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidClipboardManager implements androidx.compose.ui.platform.ClipboardManager {
    public static final int $stable = 8;
    private final android.content.ClipboardManager clipboardManager;

    static {
            return
    }

    public AndroidClipboardManager(android.content.ClipboardManager r1) {
            r0 = this;
            r0.<init>()
            r0.clipboardManager = r1
            return
    }

    public AndroidClipboardManager(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "clipboard"
            java.lang.Object r2 = r2.getSystemService(r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.content.ClipboardManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            android.content.ClipboardManager r2 = (android.content.ClipboardManager) r2
            r1.<init>(r2)
            return
    }

    @Override // androidx.compose.ui.platform.ClipboardManager
    public androidx.compose.ui.platform.ClipEntry getClip() {
            r2 = this;
            android.content.ClipboardManager r0 = r2.clipboardManager
            android.content.ClipData r0 = r0.getPrimaryClip()
            if (r0 == 0) goto Le
            androidx.compose.ui.platform.ClipEntry r1 = new androidx.compose.ui.platform.ClipEntry
            r1.<init>(r0)
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
    }

    @Override // androidx.compose.ui.platform.ClipboardManager
    public android.content.ClipboardManager getNativeClipboard() {
            r1 = this;
            android.content.ClipboardManager r0 = r1.clipboardManager
            return r0
    }

    @Override // androidx.compose.ui.platform.ClipboardManager
    public androidx.compose.ui.text.AnnotatedString getText() {
            r3 = this;
            android.content.ClipboardManager r0 = r3.clipboardManager
            android.content.ClipData r0 = r0.getPrimaryClip()
            r1 = 0
            if (r0 == 0) goto L1f
            int r2 = r0.getItemCount()
            if (r2 <= 0) goto L1f
            r2 = 0
            android.content.ClipData$Item r0 = r0.getItemAt(r2)
            if (r0 == 0) goto L1a
            java.lang.CharSequence r1 = r0.getText()
        L1a:
            androidx.compose.ui.text.AnnotatedString r0 = androidx.compose.ui.platform.AndroidClipboardManager_androidKt.convertToAnnotatedString(r1)
            r1 = r0
        L1f:
            return r1
    }

    @Override // androidx.compose.ui.platform.ClipboardManager
    public boolean hasText() {
            r2 = this;
            android.content.ClipboardManager r0 = r2.clipboardManager
            android.content.ClipDescription r0 = r0.getPrimaryClipDescription()
            if (r0 == 0) goto L10
            java.lang.String r1 = "text/*"
            boolean r0 = r0.hasMimeType(r1)
            goto L11
        L10:
            r0 = 0
        L11:
            return r0
    }

    @Override // androidx.compose.ui.platform.ClipboardManager
    public void setClip(androidx.compose.ui.platform.ClipEntry r3) {
            r2 = this;
            if (r3 != 0) goto L1f
            int r3 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r3 < r0) goto Le
            android.content.ClipboardManager r3 = r2.clipboardManager
            androidx.compose.ui.platform.Api28ClipboardManagerClipClear.clearPrimaryClip(r3)
            goto L28
        Le:
            android.content.ClipboardManager r3 = r2.clipboardManager
            java.lang.String r0 = ""
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            android.content.ClipData r0 = android.content.ClipData.newPlainText(r1, r0)
            r3.setPrimaryClip(r0)
            goto L28
        L1f:
            android.content.ClipboardManager r0 = r2.clipboardManager
            android.content.ClipData r3 = r3.getClipData()
            r0.setPrimaryClip(r3)
        L28:
            return
    }

    @Override // androidx.compose.ui.platform.ClipboardManager
    public void setText(androidx.compose.ui.text.AnnotatedString r3) {
            r2 = this;
            android.content.ClipboardManager r0 = r2.clipboardManager
            java.lang.String r1 = "plain text"
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.CharSequence r3 = androidx.compose.ui.platform.AndroidClipboardManager_androidKt.convertToCharSequence(r3)
            android.content.ClipData r3 = android.content.ClipData.newPlainText(r1, r3)
            r0.setPrimaryClip(r3)
            return
    }
}
