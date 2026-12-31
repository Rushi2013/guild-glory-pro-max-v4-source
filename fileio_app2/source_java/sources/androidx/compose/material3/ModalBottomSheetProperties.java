package androidx.compose.material3;
/* compiled from: ModalBottomSheet.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001f\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\bB\u0019\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Landroidx/compose/material3/ModalBottomSheetProperties;", "", "shouldDismissOnBackPress", "", "(Z)V", "securePolicy", "Landroidx/compose/ui/window/SecureFlagPolicy;", "isFocusable", "(Landroidx/compose/ui/window/SecureFlagPolicy;ZZ)V", "(Landroidx/compose/ui/window/SecureFlagPolicy;Z)V", "getSecurePolicy", "()Landroidx/compose/ui/window/SecureFlagPolicy;", "getShouldDismissOnBackPress", "()Z", "equals", "other", "hashCode", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ModalBottomSheetProperties {
    public static final int $stable = 0;
    private final androidx.compose.ui.window.SecureFlagPolicy securePolicy;
    private final boolean shouldDismissOnBackPress;

    static {
            return
    }

    public ModalBottomSheetProperties() {
            r3 = this;
            r0 = 0
            r1 = 3
            r2 = 0
            r3.<init>(r2, r0, r1, r2)
            return
    }

    public ModalBottomSheetProperties(androidx.compose.ui.window.SecureFlagPolicy r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.securePolicy = r1
            r0.shouldDismissOnBackPress = r2
            return
    }

    public /* synthetic */ ModalBottomSheetProperties(androidx.compose.ui.window.SecureFlagPolicy r1, boolean r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto L6
            androidx.compose.ui.window.SecureFlagPolicy r1 = androidx.compose.ui.window.SecureFlagPolicy.Inherit
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lb
            r2 = 1
        Lb:
            r0.<init>(r1, r2)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "'isFocusable' param is no longer used. Use constructor without this parameter.", replaceWith = @kotlin.ReplaceWith(expression = "ModalBottomSheetProperties(securePolicy, shouldDismissOnBackPress)", imports = {}))
    public ModalBottomSheetProperties(androidx.compose.ui.window.SecureFlagPolicy r1, boolean r2, boolean r3) {
            r0 = this;
            r0.<init>(r1, r3)
            return
    }

    public ModalBottomSheetProperties(boolean r2) {
            r1 = this;
            androidx.compose.ui.window.SecureFlagPolicy r0 = androidx.compose.ui.window.SecureFlagPolicy.Inherit
            r1.<init>(r0, r2)
            return
    }

    public /* synthetic */ ModalBottomSheetProperties(boolean r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L5
            r1 = r3
        L5:
            r0.<init>(r1)
            return
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.material3.ModalBottomSheetProperties
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.window.SecureFlagPolicy r1 = r3.securePolicy
            androidx.compose.material3.ModalBottomSheetProperties r4 = (androidx.compose.material3.ModalBottomSheetProperties) r4
            androidx.compose.ui.window.SecureFlagPolicy r4 = r4.securePolicy
            if (r1 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final androidx.compose.ui.window.SecureFlagPolicy getSecurePolicy() {
            r1 = this;
            androidx.compose.ui.window.SecureFlagPolicy r0 = r1.securePolicy
            return r0
    }

    public final boolean getShouldDismissOnBackPress() {
            r1 = this;
            boolean r0 = r1.shouldDismissOnBackPress
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.ui.window.SecureFlagPolicy r0 = r2.securePolicy
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r2.shouldDismissOnBackPress
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }
}
