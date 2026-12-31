package androidx.compose.material3;
/* compiled from: Ripple.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u0004H\u0017ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\bH\u0017¢\u0006\u0002\u0010\t\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\n"}, d2 = {"Landroidx/compose/material3/CompatRippleTheme;", "Landroidx/compose/material/ripple/RippleTheme;", "()V", "defaultColor", "Landroidx/compose/ui/graphics/Color;", "defaultColor-WaAFU9c", "(Landroidx/compose/runtime/Composer;I)J", "rippleAlpha", "Landroidx/compose/material/ripple/RippleAlpha;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material/ripple/RippleAlpha;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CompatRippleTheme implements androidx.compose.material.ripple.RippleTheme {
    public static final int $stable = 0;
    public static final androidx.compose.material3.CompatRippleTheme INSTANCE = null;

    static {
            androidx.compose.material3.CompatRippleTheme r0 = new androidx.compose.material3.CompatRippleTheme
            r0.<init>()
            androidx.compose.material3.CompatRippleTheme.INSTANCE = r0
            return
    }

    private CompatRippleTheme() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.material.ripple.RippleTheme
    @kotlin.Deprecated(message = "Super method is deprecated")
    /* renamed from: defaultColor-WaAFU9c */
    public long mo1416defaultColorWaAFU9c(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            r0 = -1844533201(0xffffffff920ea82f, float:-4.50146E-28)
            r4.startReplaceGroup(r0)
            java.lang.String r1 = "C(defaultColor)244@11142L7:Ripple.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.CompatRippleTheme.defaultColor (Ripple.kt:244)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r1, r2)
        L17:
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r0, r1)
            java.lang.Object r5 = r4.consume(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.ui.graphics.Color r5 = (androidx.compose.ui.graphics.Color) r5
            long r0 = r5.m3850unboximpl()
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L3b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3b:
            r4.endReplaceGroup()
            return r0
    }

    @Override // androidx.compose.material.ripple.RippleTheme
    @kotlin.Deprecated(message = "Super method is deprecated")
    public androidx.compose.material.ripple.RippleAlpha rippleAlpha(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            r0 = -290975286(0xffffffffeea811ca, float:-2.6007494E28)
            r4.startReplaceGroup(r0)
            java.lang.String r1 = "C(rippleAlpha):Ripple.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.CompatRippleTheme.rippleAlpha (Ripple.kt:248)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r1, r2)
        L17:
            androidx.compose.material3.RippleDefaults r5 = androidx.compose.material3.RippleDefaults.INSTANCE
            androidx.compose.material.ripple.RippleAlpha r5 = r5.getRippleAlpha()
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L26
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L26:
            r4.endReplaceGroup()
            return r5
    }
}
