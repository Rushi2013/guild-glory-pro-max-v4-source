package androidx.compose.material.ripple;
/* compiled from: Ripple.android.kt */
@kotlin.Deprecated(message = "Replaced by the new RippleNode implementation")
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJF\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, d2 = {"Landroidx/compose/material/ripple/PlatformRipple;", "Landroidx/compose/material/ripple/Ripple;", "bounded", "", "radius", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "(ZFLandroidx/compose/runtime/State;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "rememberUpdatedRippleInstance", "Landroidx/compose/material/ripple/RippleIndicationInstance;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "rippleAlpha", "Landroidx/compose/material/ripple/RippleAlpha;", "rememberUpdatedRippleInstance-942rkJo", "(Landroidx/compose/foundation/interaction/InteractionSource;ZFLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material/ripple/RippleIndicationInstance;", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PlatformRipple extends androidx.compose.material.ripple.Ripple {
    public static final int $stable = 0;

    static {
            return
    }

    private PlatformRipple(boolean r2, float r3, androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            return
    }

    public /* synthetic */ PlatformRipple(boolean r1, float r2, androidx.compose.runtime.State r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    @Override // androidx.compose.material.ripple.Ripple
    /* renamed from: rememberUpdatedRippleInstance-942rkJo */
    public androidx.compose.material.ripple.RippleIndicationInstance mo1414rememberUpdatedRippleInstance942rkJo(androidx.compose.foundation.interaction.InteractionSource r9, boolean r10, float r11, androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r12, androidx.compose.runtime.State<androidx.compose.material.ripple.RippleAlpha> r13, androidx.compose.runtime.Composer r14, int r15) {
            r8 = this;
            r0 = 331259447(0x13be9e37, float:4.8118755E-27)
            r14.startReplaceGroup(r0)
            java.lang.String r1 = "C(rememberUpdatedRippleInstance)P(2!1,3:c#ui.unit.Dp)93@3647L7,94@3671L138:Ripple.android.kt#vhb33q"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material.ripple.PlatformRipple.rememberUpdatedRippleInstance (Ripple.android.kt:92)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r15, r1, r2)
        L17:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r2)
            java.lang.Object r0 = r14.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            android.view.View r0 = (android.view.View) r0
            android.view.ViewGroup r6 = androidx.compose.material.ripple.Ripple_androidKt.access$findNearestViewGroup(r0)
            r0 = -598285110(0xffffffffdc56e4ca, float:-2.419488E17)
            java.lang.String r1 = "CC(remember):Ripple.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r0, r1)
            r0 = r15 & 14
            r0 = r0 ^ 6
            r1 = 0
            r2 = 1
            r3 = 4
            if (r0 <= r3) goto L49
            boolean r9 = r14.changed(r9)
            if (r9 != 0) goto L4d
        L49:
            r9 = r15 & 6
            if (r9 != r3) goto L4f
        L4d:
            r9 = r2
            goto L50
        L4f:
            r9 = r1
        L50:
            r0 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r15
            r3 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 ^ r3
            r4 = 131072(0x20000, float:1.83671E-40)
            if (r0 <= r4) goto L60
            boolean r0 = r14.changed(r8)
            if (r0 != 0) goto L63
        L60:
            r15 = r15 & r3
            if (r15 != r4) goto L64
        L63:
            r1 = r2
        L64:
            r9 = r9 | r1
            boolean r15 = r14.changed(r6)
            r9 = r9 | r15
            java.lang.Object r15 = r14.rememberedValue()
            if (r9 != 0) goto L78
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r15 != r9) goto L86
        L78:
            androidx.compose.material.ripple.AndroidRippleIndicationInstance r15 = new androidx.compose.material.ripple.AndroidRippleIndicationInstance
            r7 = 0
            r1 = r15
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r14.updateRememberedValue(r15)
        L86:
            androidx.compose.material.ripple.AndroidRippleIndicationInstance r15 = (androidx.compose.material.ripple.AndroidRippleIndicationInstance) r15
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L94
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L94:
            r14.endReplaceGroup()
            androidx.compose.material.ripple.RippleIndicationInstance r15 = (androidx.compose.material.ripple.RippleIndicationInstance) r15
            return r15
    }
}
