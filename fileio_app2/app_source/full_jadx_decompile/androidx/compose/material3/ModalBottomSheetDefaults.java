package androidx.compose.material3;
/* compiled from: ModalBottomSheet.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Landroidx/compose/material3/ModalBottomSheetDefaults;", "", "()V", "properties", "Landroidx/compose/material3/ModalBottomSheetProperties;", "getProperties", "()Landroidx/compose/material3/ModalBottomSheetProperties;", "securePolicy", "Landroidx/compose/ui/window/SecureFlagPolicy;", "isFocusable", "", "shouldDismissOnBackPress", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ModalBottomSheetDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.ModalBottomSheetDefaults INSTANCE = null;
    private static final androidx.compose.material3.ModalBottomSheetProperties properties = null;

    static {
            androidx.compose.material3.ModalBottomSheetDefaults r0 = new androidx.compose.material3.ModalBottomSheetDefaults
            r0.<init>()
            androidx.compose.material3.ModalBottomSheetDefaults.INSTANCE = r0
            androidx.compose.material3.ModalBottomSheetProperties r0 = new androidx.compose.material3.ModalBottomSheetProperties
            r1 = 1
            r2 = 0
            r3 = 0
            r0.<init>(r3, r1, r2)
            androidx.compose.material3.ModalBottomSheetDefaults.properties = r0
            return
    }

    private ModalBottomSheetDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ androidx.compose.material3.ModalBottomSheetProperties properties$default(androidx.compose.material3.ModalBottomSheetDefaults r1, androidx.compose.ui.window.SecureFlagPolicy r2, boolean r3, boolean r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            androidx.compose.ui.window.SecureFlagPolicy r2 = androidx.compose.ui.window.SecureFlagPolicy.Inherit
        L6:
            r6 = r5 & 2
            r0 = 1
            if (r6 == 0) goto Lc
            r3 = r0
        Lc:
            r5 = r5 & 4
            if (r5 == 0) goto L11
            r4 = r0
        L11:
            androidx.compose.material3.ModalBottomSheetProperties r1 = r1.properties(r2, r3, r4)
            return r1
    }

    public final androidx.compose.material3.ModalBottomSheetProperties getProperties() {
            r1 = this;
            androidx.compose.material3.ModalBottomSheetProperties r0 = androidx.compose.material3.ModalBottomSheetDefaults.properties
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "'isFocusable' param is no longer used. Use value without this parameter.", replaceWith = @kotlin.ReplaceWith(expression = "properties", imports = {}))
    public final androidx.compose.material3.ModalBottomSheetProperties properties(androidx.compose.ui.window.SecureFlagPolicy r1, boolean r2, boolean r3) {
            r0 = this;
            androidx.compose.material3.ModalBottomSheetProperties r2 = new androidx.compose.material3.ModalBottomSheetProperties
            r2.<init>(r1, r3)
            return r2
    }
}
