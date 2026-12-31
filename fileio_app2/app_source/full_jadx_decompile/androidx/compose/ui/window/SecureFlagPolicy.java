package androidx.compose.ui.window;
/* compiled from: SecureFlagPolicy.android.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/window/SecureFlagPolicy;", "", "(Ljava/lang/String;I)V", "Inherit", "SecureOn", "SecureOff", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum SecureFlagPolicy extends java.lang.Enum<androidx.compose.ui.window.SecureFlagPolicy> {
    private static final /* synthetic */ androidx.compose.ui.window.SecureFlagPolicy[] $VALUES = null;
    public static final androidx.compose.ui.window.SecureFlagPolicy Inherit = null;
    public static final androidx.compose.ui.window.SecureFlagPolicy SecureOff = null;
    public static final androidx.compose.ui.window.SecureFlagPolicy SecureOn = null;

    private static final /* synthetic */ androidx.compose.ui.window.SecureFlagPolicy[] $values() {
            androidx.compose.ui.window.SecureFlagPolicy r0 = androidx.compose.ui.window.SecureFlagPolicy.Inherit
            androidx.compose.ui.window.SecureFlagPolicy r1 = androidx.compose.ui.window.SecureFlagPolicy.SecureOn
            androidx.compose.ui.window.SecureFlagPolicy r2 = androidx.compose.ui.window.SecureFlagPolicy.SecureOff
            androidx.compose.ui.window.SecureFlagPolicy[] r0 = new androidx.compose.ui.window.SecureFlagPolicy[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.ui.window.SecureFlagPolicy r0 = new androidx.compose.ui.window.SecureFlagPolicy
            java.lang.String r1 = "Inherit"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.ui.window.SecureFlagPolicy.Inherit = r0
            androidx.compose.ui.window.SecureFlagPolicy r0 = new androidx.compose.ui.window.SecureFlagPolicy
            java.lang.String r1 = "SecureOn"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.ui.window.SecureFlagPolicy.SecureOn = r0
            androidx.compose.ui.window.SecureFlagPolicy r0 = new androidx.compose.ui.window.SecureFlagPolicy
            java.lang.String r1 = "SecureOff"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.ui.window.SecureFlagPolicy.SecureOff = r0
            androidx.compose.ui.window.SecureFlagPolicy[] r0 = $values()
            androidx.compose.ui.window.SecureFlagPolicy.$VALUES = r0
            return
    }

    SecureFlagPolicy(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.ui.window.SecureFlagPolicy valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.ui.window.SecureFlagPolicy> r0 = androidx.compose.ui.window.SecureFlagPolicy.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.ui.window.SecureFlagPolicy r1 = (androidx.compose.ui.window.SecureFlagPolicy) r1
            return r1
    }

    public static androidx.compose.ui.window.SecureFlagPolicy[] values() {
            androidx.compose.ui.window.SecureFlagPolicy[] r0 = androidx.compose.ui.window.SecureFlagPolicy.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.ui.window.SecureFlagPolicy[] r0 = (androidx.compose.ui.window.SecureFlagPolicy[]) r0
            return r0
    }
}
