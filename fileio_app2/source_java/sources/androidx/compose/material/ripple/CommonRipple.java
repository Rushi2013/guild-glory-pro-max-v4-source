package androidx.compose.material.ripple;
/* compiled from: CommonRipple.kt */
@kotlin.Deprecated(message = "Replaced by the new RippleNode implementation")
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJF\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, d2 = {"Landroidx/compose/material/ripple/CommonRipple;", "Landroidx/compose/material/ripple/Ripple;", "bounded", "", "radius", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "(ZFLandroidx/compose/runtime/State;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "rememberUpdatedRippleInstance", "Landroidx/compose/material/ripple/RippleIndicationInstance;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "rippleAlpha", "Landroidx/compose/material/ripple/RippleAlpha;", "rememberUpdatedRippleInstance-942rkJo", "(Landroidx/compose/foundation/interaction/InteractionSource;ZFLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material/ripple/RippleIndicationInstance;", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CommonRipple extends androidx.compose.material.ripple.Ripple {
    public static final int $stable = 0;

    static {
            return
    }

    private CommonRipple(boolean r2, float r3, androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            return
    }

    public /* synthetic */ CommonRipple(boolean r1, float r2, androidx.compose.runtime.State r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    @Override // androidx.compose.material.ripple.Ripple
    /* renamed from: rememberUpdatedRippleInstance-942rkJo  reason: not valid java name */
    public androidx.compose.material.ripple.RippleIndicationInstance mo1414rememberUpdatedRippleInstance942rkJo(androidx.compose.foundation.interaction.InteractionSource r7, boolean r8, float r9, androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r10, androidx.compose.runtime.State<androidx.compose.material.ripple.RippleAlpha> r11, androidx.compose.runtime.Composer r12, int r13) {
            r6 = this;
            r0 = -1768051227(0xffffffff969dade5, float:-2.547446E-25)
            r12.startReplaceGroup(r0)
            java.lang.String r1 = "C(rememberUpdatedRippleInstance)P(2!1,3:c#ui.unit.Dp)60@2195L125:CommonRipple.kt#vhb33q"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material.ripple.CommonRipple.rememberUpdatedRippleInstance (CommonRipple.kt:59)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r13, r1, r2)
        L17:
            r0 = -1865672267(0xffffffff90cc19b5, float:-8.050342E-29)
            java.lang.String r1 = "CC(remember):CommonRipple.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            r0 = r13 & 14
            r0 = r0 ^ 6
            r1 = 0
            r2 = 1
            r3 = 4
            if (r0 <= r3) goto L2e
            boolean r7 = r12.changed(r7)
            if (r7 != 0) goto L32
        L2e:
            r7 = r13 & 6
            if (r7 != r3) goto L34
        L32:
            r7 = r2
            goto L35
        L34:
            r7 = r1
        L35:
            r0 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r13
            r3 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 ^ r3
            r4 = 131072(0x20000, float:1.83671E-40)
            if (r0 <= r4) goto L45
            boolean r0 = r12.changed(r6)
            if (r0 != 0) goto L48
        L45:
            r13 = r13 & r3
            if (r13 != r4) goto L49
        L48:
            r1 = r2
        L49:
            r7 = r7 | r1
            java.lang.Object r13 = r12.rememberedValue()
            if (r7 != 0) goto L58
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r13 != r7) goto L66
        L58:
            androidx.compose.material.ripple.CommonRippleIndicationInstance r13 = new androidx.compose.material.ripple.CommonRippleIndicationInstance
            r5 = 0
            r0 = r13
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r12.updateRememberedValue(r13)
        L66:
            androidx.compose.material.ripple.CommonRippleIndicationInstance r13 = (androidx.compose.material.ripple.CommonRippleIndicationInstance) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L74
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L74:
            r12.endReplaceGroup()
            androidx.compose.material.ripple.RippleIndicationInstance r13 = (androidx.compose.material.ripple.RippleIndicationInstance) r13
            return r13
    }
}
