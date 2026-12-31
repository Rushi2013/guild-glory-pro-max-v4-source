package androidx.compose.material3;
/* compiled from: Ripple.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material3/RippleDefaults;", "", "()V", "RippleAlpha", "Landroidx/compose/material/ripple/RippleAlpha;", "getRippleAlpha", "()Landroidx/compose/material/ripple/RippleAlpha;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RippleDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.RippleDefaults INSTANCE = null;
    private static final androidx.compose.material.ripple.RippleAlpha RippleAlpha = null;

    static {
            androidx.compose.material3.RippleDefaults r0 = new androidx.compose.material3.RippleDefaults
            r0.<init>()
            androidx.compose.material3.RippleDefaults.INSTANCE = r0
            androidx.compose.material.ripple.RippleAlpha r0 = new androidx.compose.material.ripple.RippleAlpha
            r1 = 1036831949(0x3dcccccd, float:0.1)
            r2 = 1034147594(0x3da3d70a, float:0.08)
            r3 = 1042536202(0x3e23d70a, float:0.16)
            r0.<init>(r3, r1, r2, r1)
            androidx.compose.material3.RippleDefaults.RippleAlpha = r0
            return
    }

    private RippleDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.material.ripple.RippleAlpha getRippleAlpha() {
            r1 = this;
            androidx.compose.material.ripple.RippleAlpha r0 = androidx.compose.material3.RippleDefaults.RippleAlpha
            return r0
    }
}
