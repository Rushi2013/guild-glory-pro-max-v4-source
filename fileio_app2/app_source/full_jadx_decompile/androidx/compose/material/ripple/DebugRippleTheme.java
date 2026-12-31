package androidx.compose.material.ripple;
/* compiled from: RippleTheme.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u0004H\u0017ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\bH\u0017¢\u0006\u0002\u0010\t\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\n"}, d2 = {"Landroidx/compose/material/ripple/DebugRippleTheme;", "Landroidx/compose/material/ripple/RippleTheme;", "()V", "defaultColor", "Landroidx/compose/ui/graphics/Color;", "defaultColor-WaAFU9c", "(Landroidx/compose/runtime/Composer;I)J", "rippleAlpha", "Landroidx/compose/material/ripple/RippleAlpha;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material/ripple/RippleAlpha;", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DebugRippleTheme implements androidx.compose.material.ripple.RippleTheme {
    public static final androidx.compose.material.ripple.DebugRippleTheme INSTANCE = null;

    static {
            androidx.compose.material.ripple.DebugRippleTheme r0 = new androidx.compose.material.ripple.DebugRippleTheme
            r0.<init>()
            androidx.compose.material.ripple.DebugRippleTheme.INSTANCE = r0
            return
    }

    private DebugRippleTheme() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.material.ripple.RippleTheme
    @kotlin.Deprecated(message = "Super method is deprecated")
    /* renamed from: defaultColor-WaAFU9c  reason: not valid java name */
    public long mo1416defaultColorWaAFU9c(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            r0 = 2042140174(0x79b8960e, float:1.1980326E35)
            r4.startReplaceGroup(r0)
            java.lang.String r1 = "C(defaultColor):RippleTheme.kt#vhb33q"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material.ripple.DebugRippleTheme.defaultColor (RippleTheme.kt:239)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r1, r2)
        L17:
            androidx.compose.material.ripple.RippleTheme$Companion r5 = androidx.compose.material.ripple.RippleTheme.Companion
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r0.m3866getBlack0d7_KjU()
            r2 = 1
            long r0 = r5.m1429defaultRippleColor5vOe2sY(r0, r2)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L2d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2d:
            r4.endReplaceGroup()
            return r0
    }

    @Override // androidx.compose.material.ripple.RippleTheme
    @kotlin.Deprecated(message = "Super method is deprecated")
    public androidx.compose.material.ripple.RippleAlpha rippleAlpha(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            r0 = -1629816343(0xffffffff9edaf9e9, float:-2.3185008E-20)
            r4.startReplaceGroup(r0)
            java.lang.String r1 = "C(rippleAlpha):RippleTheme.kt#vhb33q"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material.ripple.DebugRippleTheme.rippleAlpha (RippleTheme.kt:243)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r1, r2)
        L17:
            androidx.compose.material.ripple.RippleTheme$Companion r5 = androidx.compose.material.ripple.RippleTheme.Companion
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r0.m3866getBlack0d7_KjU()
            r2 = 1
            androidx.compose.material.ripple.RippleAlpha r5 = r5.m1428defaultRippleAlphaDxMtmZc(r0, r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L2d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2d:
            r4.endReplaceGroup()
            return r5
    }
}
