package androidx.compose.material.ripple;
/* compiled from: RippleTheme.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"DarkThemeRippleAlpha", "Landroidx/compose/material/ripple/RippleAlpha;", "LightThemeHighContrastRippleAlpha", "LightThemeLowContrastRippleAlpha", "LocalRippleTheme", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material/ripple/RippleTheme;", "getLocalRippleTheme$annotations", "()V", "getLocalRippleTheme", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "RippleThemeDeprecationMessage", "", "material-ripple_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RippleThemeKt {
    private static final androidx.compose.material.ripple.RippleAlpha DarkThemeRippleAlpha = null;
    private static final androidx.compose.material.ripple.RippleAlpha LightThemeHighContrastRippleAlpha = null;
    private static final androidx.compose.material.ripple.RippleAlpha LightThemeLowContrastRippleAlpha = null;
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material.ripple.RippleTheme> LocalRippleTheme = null;
    private static final java.lang.String RippleThemeDeprecationMessage = "RippleTheme and LocalRippleTheme have been deprecated - they are not compatible with the new ripple implementation using the new Indication APIs that provide notable performance improvements. For a migration guide and background information, please visit developer.android.com";

    static {
            androidx.compose.material.ripple.RippleThemeKt$LocalRippleTheme$1 r0 = androidx.compose.material.ripple.RippleThemeKt$LocalRippleTheme$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(r0)
            androidx.compose.material.ripple.RippleThemeKt.LocalRippleTheme = r0
            androidx.compose.material.ripple.RippleAlpha r0 = new androidx.compose.material.ripple.RippleAlpha
            r1 = 1042536202(0x3e23d70a, float:0.16)
            r2 = 1047904911(0x3e75c28f, float:0.24)
            r3 = 1034147594(0x3da3d70a, float:0.08)
            r0.<init>(r1, r2, r3, r2)
            androidx.compose.material.ripple.RippleThemeKt.LightThemeHighContrastRippleAlpha = r0
            androidx.compose.material.ripple.RippleAlpha r0 = new androidx.compose.material.ripple.RippleAlpha
            r1 = 1039516303(0x3df5c28f, float:0.12)
            r2 = 1025758986(0x3d23d70a, float:0.04)
            r0.<init>(r3, r1, r2, r1)
            androidx.compose.material.ripple.RippleThemeKt.LightThemeLowContrastRippleAlpha = r0
            androidx.compose.material.ripple.RippleAlpha r0 = new androidx.compose.material.ripple.RippleAlpha
            r4 = 1036831949(0x3dcccccd, float:0.1)
            r0.<init>(r3, r1, r2, r4)
            androidx.compose.material.ripple.RippleThemeKt.DarkThemeRippleAlpha = r0
            return
    }

    public static final /* synthetic */ androidx.compose.material.ripple.RippleAlpha access$getDarkThemeRippleAlpha$p() {
            androidx.compose.material.ripple.RippleAlpha r0 = androidx.compose.material.ripple.RippleThemeKt.DarkThemeRippleAlpha
            return r0
    }

    public static final /* synthetic */ androidx.compose.material.ripple.RippleAlpha access$getLightThemeHighContrastRippleAlpha$p() {
            androidx.compose.material.ripple.RippleAlpha r0 = androidx.compose.material.ripple.RippleThemeKt.LightThemeHighContrastRippleAlpha
            return r0
    }

    public static final /* synthetic */ androidx.compose.material.ripple.RippleAlpha access$getLightThemeLowContrastRippleAlpha$p() {
            androidx.compose.material.ripple.RippleAlpha r0 = androidx.compose.material.ripple.RippleThemeKt.LightThemeLowContrastRippleAlpha
            return r0
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material.ripple.RippleTheme> getLocalRippleTheme() {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material.ripple.RippleTheme> r0 = androidx.compose.material.ripple.RippleThemeKt.LocalRippleTheme
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "RippleTheme and LocalRippleTheme have been deprecated - they are not compatible with the new ripple implementation using the new Indication APIs that provide notable performance improvements. For a migration guide and background information, please visit developer.android.com")
    public static /* synthetic */ void getLocalRippleTheme$annotations() {
            return
    }
}
