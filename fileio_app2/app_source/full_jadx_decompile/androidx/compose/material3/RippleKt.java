package androidx.compose.material3;
/* compiled from: Ripple.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a.\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a0\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0010\u001a\u00020\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a0\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0010\u001a\u00020\u0017H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"$\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048GX\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048GX\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, d2 = {"DefaultBoundedRipple", "Landroidx/compose/material3/RippleNodeFactory;", "DefaultUnboundedRipple", "LocalRippleConfiguration", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material3/RippleConfiguration;", "getLocalRippleConfiguration$annotations", "()V", "getLocalRippleConfiguration", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalUseFallbackRippleImplementation", "", "getLocalUseFallbackRippleImplementation$annotations", "getLocalUseFallbackRippleImplementation", "ripple", "Landroidx/compose/foundation/IndicationNodeFactory;", "color", "Landroidx/compose/ui/graphics/ColorProducer;", "bounded", "radius", "Landroidx/compose/ui/unit/Dp;", "ripple-wH6b6FI", "(Landroidx/compose/ui/graphics/ColorProducer;ZF)Landroidx/compose/foundation/IndicationNodeFactory;", "Landroidx/compose/ui/graphics/Color;", "ripple-H2RKhps", "(ZFJ)Landroidx/compose/foundation/IndicationNodeFactory;", "rippleOrFallbackImplementation", "Landroidx/compose/foundation/Indication;", "rippleOrFallbackImplementation-9IZ8Weo", "(ZFJLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/Indication;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RippleKt {
    private static final androidx.compose.material3.RippleNodeFactory DefaultBoundedRipple = null;
    private static final androidx.compose.material3.RippleNodeFactory DefaultUnboundedRipple = null;
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material3.RippleConfiguration> LocalRippleConfiguration = null;
    private static final androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> LocalUseFallbackRippleImplementation = null;

    static {
            androidx.compose.material3.RippleKt$LocalUseFallbackRippleImplementation$1 r0 = androidx.compose.material3.RippleKt$LocalUseFallbackRippleImplementation$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(r0)
            androidx.compose.material3.RippleKt.LocalUseFallbackRippleImplementation = r0
            androidx.compose.material3.RippleKt$LocalRippleConfiguration$1 r0 = androidx.compose.material3.RippleKt$LocalRippleConfiguration$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r1 = 1
            r2 = 0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.compositionLocalOf$default(r2, r0, r1, r2)
            androidx.compose.material3.RippleKt.LocalRippleConfiguration = r0
            androidx.compose.material3.RippleNodeFactory r0 = new androidx.compose.material3.RippleNodeFactory
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r3 = r1.m6319getUnspecifiedD9Ej5fM()
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r1.m3876getUnspecified0d7_KjU()
            r6 = 0
            r2 = 1
            r1 = r0
            r1.<init>(r2, r3, r4, r6)
            androidx.compose.material3.RippleKt.DefaultBoundedRipple = r0
            androidx.compose.material3.RippleNodeFactory r0 = new androidx.compose.material3.RippleNodeFactory
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r9 = r1.m6319getUnspecifiedD9Ej5fM()
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r10 = r1.m3876getUnspecified0d7_KjU()
            r12 = 0
            r8 = 0
            r7 = r0
            r7.<init>(r8, r9, r10, r12)
            androidx.compose.material3.RippleKt.DefaultUnboundedRipple = r0
            return
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material3.RippleConfiguration> getLocalRippleConfiguration() {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material3.RippleConfiguration> r0 = androidx.compose.material3.RippleKt.LocalRippleConfiguration
            return r0
    }

    public static /* synthetic */ void getLocalRippleConfiguration$annotations() {
            return
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> getLocalUseFallbackRippleImplementation() {
            androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> r0 = androidx.compose.material3.RippleKt.LocalUseFallbackRippleImplementation
            return r0
    }

    public static /* synthetic */ void getLocalUseFallbackRippleImplementation$annotations() {
            return
    }

    /* renamed from: ripple-H2RKhps  reason: not valid java name */
    public static final androidx.compose.foundation.IndicationNodeFactory m2083rippleH2RKhps(boolean r7, float r8, long r9) {
            androidx.compose.ui.unit.Dp$Companion r0 = androidx.compose.ui.unit.Dp.Companion
            float r0 = r0.m6319getUnspecifiedD9Ej5fM()
            boolean r0 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r8, r0)
            if (r0 == 0) goto L24
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r0.m3876getUnspecified0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r9, r0)
            if (r0 == 0) goto L24
            if (r7 == 0) goto L1f
            androidx.compose.material3.RippleNodeFactory r7 = androidx.compose.material3.RippleKt.DefaultBoundedRipple
            androidx.compose.foundation.IndicationNodeFactory r7 = (androidx.compose.foundation.IndicationNodeFactory) r7
            return r7
        L1f:
            androidx.compose.material3.RippleNodeFactory r7 = androidx.compose.material3.RippleKt.DefaultUnboundedRipple
            androidx.compose.foundation.IndicationNodeFactory r7 = (androidx.compose.foundation.IndicationNodeFactory) r7
            goto L31
        L24:
            androidx.compose.material3.RippleNodeFactory r6 = new androidx.compose.material3.RippleNodeFactory
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r5)
            r7 = r6
            androidx.compose.foundation.IndicationNodeFactory r7 = (androidx.compose.foundation.IndicationNodeFactory) r7
        L31:
            return r7
    }

    /* renamed from: ripple-H2RKhps$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.IndicationNodeFactory m2084rippleH2RKhps$default(boolean r0, float r1, long r2, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L5
            r0 = 1
        L5:
            r5 = r4 & 2
            if (r5 == 0) goto Lf
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
        Lf:
            r4 = r4 & 4
            if (r4 == 0) goto L19
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r2 = r2.m3876getUnspecified0d7_KjU()
        L19:
            androidx.compose.foundation.IndicationNodeFactory r0 = m2083rippleH2RKhps(r0, r1, r2)
            return r0
    }

    /* renamed from: ripple-wH6b6FI  reason: not valid java name */
    public static final androidx.compose.foundation.IndicationNodeFactory m2085ripplewH6b6FI(androidx.compose.ui.graphics.ColorProducer r2, boolean r3, float r4) {
            androidx.compose.material3.RippleNodeFactory r0 = new androidx.compose.material3.RippleNodeFactory
            r1 = 0
            r0.<init>(r3, r4, r2, r1)
            androidx.compose.foundation.IndicationNodeFactory r0 = (androidx.compose.foundation.IndicationNodeFactory) r0
            return r0
    }

    /* renamed from: ripple-wH6b6FI$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.IndicationNodeFactory m2086ripplewH6b6FI$default(androidx.compose.ui.graphics.ColorProducer r0, boolean r1, float r2, int r3, java.lang.Object r4) {
            r4 = r3 & 2
            if (r4 == 0) goto L5
            r1 = 1
        L5:
            r3 = r3 & 4
            if (r3 == 0) goto Lf
            androidx.compose.ui.unit.Dp$Companion r2 = androidx.compose.ui.unit.Dp.Companion
            float r2 = r2.m6319getUnspecifiedD9Ej5fM()
        Lf:
            androidx.compose.foundation.IndicationNodeFactory r0 = m2085ripplewH6b6FI(r0, r1, r2)
            return r0
    }

    /* renamed from: rippleOrFallbackImplementation-9IZ8Weo  reason: not valid java name */
    public static final androidx.compose.foundation.Indication m2087rippleOrFallbackImplementation9IZ8Weo(boolean r9, float r10, long r11, androidx.compose.runtime.Composer r13, int r14, int r15) {
            java.lang.String r0 = "C(rippleOrFallbackImplementation)P(!1,2:c#ui.unit.Dp,1:c#ui.graphics.Color):Ripple.kt#uh7d8r"
            r1 = -1315814667(0xffffffffb19242f5, float:-4.2567714E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            r0 = r15 & 1
            if (r0 == 0) goto Ld
            r9 = 1
        Ld:
            r2 = r9
            r9 = r15 & 2
            if (r9 == 0) goto L18
            androidx.compose.ui.unit.Dp$Companion r9 = androidx.compose.ui.unit.Dp.Companion
            float r10 = r9.m6319getUnspecifiedD9Ej5fM()
        L18:
            r3 = r10
            r9 = r15 & 4
            if (r9 == 0) goto L23
            androidx.compose.ui.graphics.Color$Companion r9 = androidx.compose.ui.graphics.Color.Companion
            long r11 = r9.m3876getUnspecified0d7_KjU()
        L23:
            r4 = r11
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L30
            r9 = -1
            java.lang.String r10 = "androidx.compose.material3.rippleOrFallbackImplementation (Ripple.kt:230)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r9, r10)
        L30:
            r9 = -1280632857(0xffffffffb3ab17e7, float:-7.967156E-8)
            r13.startReplaceGroup(r9)
            java.lang.String r9 = "231@10696L7,232@10748L38"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r9)
            androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> r9 = androidx.compose.material3.RippleKt.LocalUseFallbackRippleImplementation
            androidx.compose.runtime.CompositionLocal r9 = (androidx.compose.runtime.CompositionLocal) r9
            r10 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r11 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r10, r11)
            java.lang.Object r9 = r13.consume(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L5f
            r7 = r14 & 1022(0x3fe, float:1.432E-42)
            r8 = 0
            r6 = r13
            androidx.compose.foundation.Indication r9 = androidx.compose.material.ripple.RippleKt.m1425rememberRipple9IZ8Weo(r2, r3, r4, r6, r7, r8)
            goto L65
        L5f:
            androidx.compose.foundation.IndicationNodeFactory r9 = m2083rippleH2RKhps(r2, r3, r4)
            androidx.compose.foundation.Indication r9 = (androidx.compose.foundation.Indication) r9
        L65:
            r13.endReplaceGroup()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L71
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L71:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            return r9
    }
}
