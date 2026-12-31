package androidx.compose.material.ripple;
/* compiled from: Ripple.kt */
@kotlin.Deprecated(message = "Replaced by the new RippleNode implementation")
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007¢\u0006\u0002\u0010\u0014JF\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0007H'ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\u00020\u0005X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001b"}, d2 = {"Landroidx/compose/material/ripple/Ripple;", "Landroidx/compose/foundation/Indication;", "bounded", "", "radius", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "(ZFLandroidx/compose/runtime/State;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "equals", "other", "", "hashCode", "", "rememberUpdatedInstance", "Landroidx/compose/foundation/IndicationInstance;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/IndicationInstance;", "rememberUpdatedRippleInstance", "Landroidx/compose/material/ripple/RippleIndicationInstance;", "rippleAlpha", "Landroidx/compose/material/ripple/RippleAlpha;", "rememberUpdatedRippleInstance-942rkJo", "(Landroidx/compose/foundation/interaction/InteractionSource;ZFLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material/ripple/RippleIndicationInstance;", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class Ripple implements androidx.compose.foundation.Indication {
    public static final int $stable = 0;
    private final boolean bounded;
    private final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> color;
    private final float radius;

    static {
            return
    }

    private Ripple(boolean r1, float r2, androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r3) {
            r0 = this;
            r0.<init>()
            r0.bounded = r1
            r0.radius = r2
            r0.color = r3
            return
    }

    public /* synthetic */ Ripple(boolean r1, float r2, androidx.compose.runtime.State r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.material.ripple.Ripple
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            boolean r1 = r4.bounded
            androidx.compose.material.ripple.Ripple r5 = (androidx.compose.material.ripple.Ripple) r5
            boolean r3 = r5.bounded
            if (r1 == r3) goto L13
            return r2
        L13:
            float r1 = r4.radius
            float r3 = r5.radius
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r1 = r4.color
            androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r5 = r5.color
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L29
            return r2
        L29:
            return r0
    }

    public int hashCode() {
            r2 = this;
            boolean r0 = r2.bounded
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.radius
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r1 = r2.color
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.foundation.Indication
    @kotlin.Deprecated(message = "Super method is deprecated")
    public final androidx.compose.foundation.IndicationInstance rememberUpdatedInstance(androidx.compose.foundation.interaction.InteractionSource r12, androidx.compose.runtime.Composer r13, int r14) {
            r11 = this;
            r0 = 988743187(0x3aef0613, float:0.0018236063)
            r13.startReplaceGroup(r0)
            java.lang.String r1 = "C(rememberUpdatedInstance)197@9514L7,198@9542L221,207@9856L13,207@9829L41,209@9895L155,217@10104L491,217@10060L535:Ripple.kt#vhb33q"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material.ripple.Ripple.rememberUpdatedInstance (Ripple.kt:196)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r14, r1, r2)
        L17:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.material.ripple.RippleThemeKt.getLocalRippleTheme()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r2)
            java.lang.Object r0 = r13.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.material.ripple.RippleTheme r0 = (androidx.compose.material.ripple.RippleTheme) r0
            androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r1 = r11.color
            java.lang.Object r1 = r1.getValue()
            androidx.compose.ui.graphics.Color r1 = (androidx.compose.ui.graphics.Color) r1
            long r1 = r1.m3850unboximpl()
            r3 = 16
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 0
            if (r1 == 0) goto L57
            r1 = -303571590(0xffffffffede7dd7a, float:-8.969848E27)
            r13.startReplaceGroup(r1)
            r13.endReplaceGroup()
            androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r1 = r11.color
            java.lang.Object r1 = r1.getValue()
            androidx.compose.ui.graphics.Color r1 = (androidx.compose.ui.graphics.Color) r1
            long r3 = r1.m3850unboximpl()
            goto L69
        L57:
            r1 = -303521246(0xffffffffede8a222, float:-8.999566E27)
            r13.startReplaceGroup(r1)
            java.lang.String r1 = "203@9725L14"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r1)
            long r3 = r0.mo1416defaultColorWaAFU9c(r13, r2)
            r13.endReplaceGroup()
        L69:
            androidx.compose.ui.graphics.Color r1 = androidx.compose.ui.graphics.Color.m3830boximpl(r3)
            androidx.compose.runtime.State r7 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r1, r13, r2)
            androidx.compose.material.ripple.RippleAlpha r0 = r0.rippleAlpha(r13, r2)
            androidx.compose.runtime.State r8 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r0, r13, r2)
            boolean r5 = r11.bounded
            float r6 = r11.radius
            r0 = r14 & 14
            int r1 = r14 << 12
            r3 = 458752(0x70000, float:6.42848E-40)
            r1 = r1 & r3
            r10 = r0 | r1
            r3 = r11
            r4 = r12
            r9 = r13
            androidx.compose.material.ripple.RippleIndicationInstance r1 = r3.mo1414rememberUpdatedRippleInstance942rkJo(r4, r5, r6, r7, r8, r9, r10)
            r3 = -9776216(0xffffffffff6ad3a8, float:-3.1213833E38)
            java.lang.String r4 = "CC(remember):Ripple.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r3, r4)
            r0 = r0 ^ 6
            r3 = 4
            if (r0 <= r3) goto La0
            boolean r0 = r13.changed(r12)
            if (r0 != 0) goto La4
        La0:
            r0 = r14 & 6
            if (r0 != r3) goto La5
        La4:
            r2 = 1
        La5:
            boolean r0 = r13.changedInstance(r1)
            r0 = r0 | r2
            java.lang.Object r2 = r13.rememberedValue()
            if (r0 != 0) goto Lb8
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto Lc4
        Lb8:
            androidx.compose.material.ripple.Ripple$rememberUpdatedInstance$1$1 r0 = new androidx.compose.material.ripple.Ripple$rememberUpdatedInstance$1$1
            r2 = 0
            r0.<init>(r12, r1, r2)
            r2 = r0
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r13.updateRememberedValue(r2)
        Lc4:
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            int r14 = r14 << 3
            r14 = r14 & 112(0x70, float:1.57E-43)
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r1, r12, r2, r13, r14)
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto Ld9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ld9:
            r13.endReplaceGroup()
            androidx.compose.foundation.IndicationInstance r1 = (androidx.compose.foundation.IndicationInstance) r1
            return r1
    }

    /* renamed from: rememberUpdatedRippleInstance-942rkJo */
    public abstract androidx.compose.material.ripple.RippleIndicationInstance mo1414rememberUpdatedRippleInstance942rkJo(androidx.compose.foundation.interaction.InteractionSource r1, boolean r2, float r3, androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r4, androidx.compose.runtime.State<androidx.compose.material.ripple.RippleAlpha> r5, androidx.compose.runtime.Composer r6, int r7);
}
