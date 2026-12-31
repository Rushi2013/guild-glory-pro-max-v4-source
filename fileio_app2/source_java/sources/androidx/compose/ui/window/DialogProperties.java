package androidx.compose.ui.window;
/* compiled from: AndroidDialog.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006B%\b\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/window/DialogProperties;", "", "dismissOnBackPress", "", "dismissOnClickOutside", "usePlatformDefaultWidth", "(ZZZ)V", "securePolicy", "Landroidx/compose/ui/window/SecureFlagPolicy;", "(ZZLandroidx/compose/ui/window/SecureFlagPolicy;)V", "decorFitsSystemWindows", "(ZZLandroidx/compose/ui/window/SecureFlagPolicy;ZZ)V", "getDecorFitsSystemWindows", "()Z", "getDismissOnBackPress", "getDismissOnClickOutside", "getSecurePolicy", "()Landroidx/compose/ui/window/SecureFlagPolicy;", "getUsePlatformDefaultWidth", "equals", "other", "hashCode", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DialogProperties {
    public static final int $stable = 0;
    private final boolean decorFitsSystemWindows;
    private final boolean dismissOnBackPress;
    private final boolean dismissOnClickOutside;
    private final androidx.compose.ui.window.SecureFlagPolicy securePolicy;
    private final boolean usePlatformDefaultWidth;

    static {
            return
    }

    public DialogProperties() {
            r8 = this;
            r6 = 31
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public /* synthetic */ DialogProperties(boolean r7, boolean r8, androidx.compose.ui.window.SecureFlagPolicy r9) {
            r6 = this;
            r4 = 1
            r5 = 1
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public /* synthetic */ DialogProperties(boolean r2, boolean r3, androidx.compose.ui.window.SecureFlagPolicy r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r1 = this;
            r6 = r5 & 1
            r0 = 1
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lb
            r3 = r0
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L11
            androidx.compose.ui.window.SecureFlagPolicy r4 = androidx.compose.ui.window.SecureFlagPolicy.Inherit
        L11:
            r1.<init>(r2, r3, r4)
            return
    }

    public DialogProperties(boolean r1, boolean r2, androidx.compose.ui.window.SecureFlagPolicy r3, boolean r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.dismissOnBackPress = r1
            r0.dismissOnClickOutside = r2
            r0.securePolicy = r3
            r0.usePlatformDefaultWidth = r4
            r0.decorFitsSystemWindows = r5
            return
    }

    public /* synthetic */ DialogProperties(boolean r5, boolean r6, androidx.compose.ui.window.SecureFlagPolicy r7, boolean r8, boolean r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
            r4 = this;
            r11 = r10 & 1
            r0 = 1
            if (r11 == 0) goto L7
            r11 = r0
            goto L8
        L7:
            r11 = r5
        L8:
            r5 = r10 & 2
            if (r5 == 0) goto Le
            r1 = r0
            goto Lf
        Le:
            r1 = r6
        Lf:
            r5 = r10 & 4
            if (r5 == 0) goto L15
            androidx.compose.ui.window.SecureFlagPolicy r7 = androidx.compose.ui.window.SecureFlagPolicy.Inherit
        L15:
            r2 = r7
            r5 = r10 & 8
            if (r5 == 0) goto L1c
            r3 = r0
            goto L1d
        L1c:
            r3 = r8
        L1d:
            r5 = r10 & 16
            if (r5 == 0) goto L23
            r10 = r0
            goto L24
        L23:
            r10 = r9
        L24:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
    }

    public DialogProperties(boolean r7, boolean r8, boolean r9) {
            r6 = this;
            androidx.compose.ui.window.SecureFlagPolicy r3 = androidx.compose.ui.window.SecureFlagPolicy.Inherit
            r5 = 1
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public /* synthetic */ DialogProperties(boolean r2, boolean r3, boolean r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r1 = this;
            r6 = r5 & 1
            r0 = 1
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lb
            r3 = r0
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L10
            r4 = r0
        L10:
            r1.<init>(r2, r3, r4)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.window.DialogProperties
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            boolean r1 = r4.dismissOnBackPress
            androidx.compose.ui.window.DialogProperties r5 = (androidx.compose.ui.window.DialogProperties) r5
            boolean r3 = r5.dismissOnBackPress
            if (r1 == r3) goto L13
            return r2
        L13:
            boolean r1 = r4.dismissOnClickOutside
            boolean r3 = r5.dismissOnClickOutside
            if (r1 == r3) goto L1a
            return r2
        L1a:
            androidx.compose.ui.window.SecureFlagPolicy r1 = r4.securePolicy
            androidx.compose.ui.window.SecureFlagPolicy r3 = r5.securePolicy
            if (r1 == r3) goto L21
            return r2
        L21:
            boolean r1 = r4.usePlatformDefaultWidth
            boolean r3 = r5.usePlatformDefaultWidth
            if (r1 == r3) goto L28
            return r2
        L28:
            boolean r1 = r4.decorFitsSystemWindows
            boolean r5 = r5.decorFitsSystemWindows
            if (r1 == r5) goto L2f
            return r2
        L2f:
            return r0
    }

    public final boolean getDecorFitsSystemWindows() {
            r1 = this;
            boolean r0 = r1.decorFitsSystemWindows
            return r0
    }

    public final boolean getDismissOnBackPress() {
            r1 = this;
            boolean r0 = r1.dismissOnBackPress
            return r0
    }

    public final boolean getDismissOnClickOutside() {
            r1 = this;
            boolean r0 = r1.dismissOnClickOutside
            return r0
    }

    public final androidx.compose.ui.window.SecureFlagPolicy getSecurePolicy() {
            r1 = this;
            androidx.compose.ui.window.SecureFlagPolicy r0 = r1.securePolicy
            return r0
    }

    public final boolean getUsePlatformDefaultWidth() {
            r1 = this;
            boolean r0 = r1.usePlatformDefaultWidth
            return r0
    }

    public int hashCode() {
            r2 = this;
            boolean r0 = r2.dismissOnBackPress
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            boolean r1 = r2.dismissOnClickOutside
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.window.SecureFlagPolicy r1 = r2.securePolicy
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.usePlatformDefaultWidth
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.decorFitsSystemWindows
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }
}
