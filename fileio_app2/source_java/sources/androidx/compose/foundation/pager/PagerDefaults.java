package androidx.compose.foundation.pager;
/* compiled from: Pager.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JI\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\b\b\u0003\u0010\u0010\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/pager/PagerDefaults;", "", "()V", "BeyondViewportPageCount", "", "flingBehavior", "Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "state", "Landroidx/compose/foundation/pager/PagerState;", "pagerSnapDistance", "Landroidx/compose/foundation/pager/PagerSnapDistance;", "decayAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "", "snapAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "snapPositionalThreshold", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/pager/PagerSnapDistance;Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/AnimationSpec;FLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "pageNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PagerDefaults {
    public static final int $stable = 0;
    public static final int BeyondViewportPageCount = 0;
    public static final androidx.compose.foundation.pager.PagerDefaults INSTANCE = null;

    static {
            androidx.compose.foundation.pager.PagerDefaults r0 = new androidx.compose.foundation.pager.PagerDefaults
            r0.<init>()
            androidx.compose.foundation.pager.PagerDefaults.INSTANCE = r0
            return
    }

    private PagerDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.foundation.gestures.TargetedFlingBehavior flingBehavior(androidx.compose.foundation.pager.PagerState r7, androidx.compose.foundation.pager.PagerSnapDistance r8, androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r9, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r10, float r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r6 = this;
            java.lang.String r0 = "C(flingBehavior)P(4,1)295@16853L26,306@17415L7,307@17474L7,308@17497L1053:Pager.kt#g6yjnt"
            r1 = 1559769181(0x5cf8305d, float:5.5887176E17)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r0)
            r0 = r14 & 2
            r2 = 1
            if (r0 == 0) goto L13
            androidx.compose.foundation.pager.PagerSnapDistance$Companion r8 = androidx.compose.foundation.pager.PagerSnapDistance.Companion
            androidx.compose.foundation.pager.PagerSnapDistance r8 = r8.atMost(r2)
        L13:
            r0 = r14 & 4
            r3 = 0
            if (r0 == 0) goto L1c
            androidx.compose.animation.core.DecayAnimationSpec r9 = androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(r12, r3)
        L1c:
            r0 = r14 & 8
            r4 = 0
            if (r0 == 0) goto L35
            kotlin.jvm.internal.IntCompanionObject r10 = kotlin.jvm.internal.IntCompanionObject.INSTANCE
            int r10 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r10)
            float r10 = (float) r10
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            r0 = 0
            r5 = 1137180672(0x43c80000, float:400.0)
            androidx.compose.animation.core.SpringSpec r10 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r4, r5, r10, r2, r0)
            androidx.compose.animation.core.AnimationSpec r10 = (androidx.compose.animation.core.AnimationSpec) r10
        L35:
            r14 = r14 & 16
            if (r14 == 0) goto L3b
            r11 = 1056964608(0x3f000000, float:0.5)
        L3b:
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L47
            r14 = -1
            java.lang.String r0 = "androidx.compose.foundation.pager.PagerDefaults.flingBehavior (Pager.kt:301)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r13, r14, r0)
        L47:
            int r14 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r14 > 0) goto Lf2
            r14 = 1065353216(0x3f800000, float:1.0)
            int r14 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r14 > 0) goto Lf2
            androidx.compose.runtime.ProvidableCompositionLocal r14 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r14 = (androidx.compose.runtime.CompositionLocal) r14
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            java.lang.Object r14 = r12.consume(r14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.unit.Density r14 = (androidx.compose.ui.unit.Density) r14
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            java.lang.Object r0 = r12.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.unit.LayoutDirection r0 = (androidx.compose.ui.unit.LayoutDirection) r0
            r1 = -1107496563(0xffffffffbdfcf18d, float:-0.1235076)
            java.lang.String r4 = "CC(remember):Pager.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r4)
            r1 = r13 & 14
            r1 = r1 ^ 6
            r4 = 4
            if (r1 <= r4) goto L8f
            boolean r1 = r12.changed(r7)
            if (r1 != 0) goto L93
        L8f:
            r1 = r13 & 6
            if (r1 != r4) goto L95
        L93:
            r1 = r2
            goto L96
        L95:
            r1 = r3
        L96:
            boolean r4 = r12.changed(r9)
            r1 = r1 | r4
            boolean r4 = r12.changed(r10)
            r1 = r1 | r4
            r4 = r13 & 112(0x70, float:1.57E-43)
            r4 = r4 ^ 48
            r5 = 32
            if (r4 <= r5) goto Lae
            boolean r4 = r12.changed(r8)
            if (r4 != 0) goto Lb4
        Lae:
            r13 = r13 & 48
            if (r13 != r5) goto Lb3
            goto Lb4
        Lb3:
            r2 = r3
        Lb4:
            r13 = r1 | r2
            boolean r14 = r12.changed(r14)
            r13 = r13 | r14
            boolean r14 = r12.changed(r0)
            r13 = r13 | r14
            java.lang.Object r14 = r12.rememberedValue()
            if (r13 != 0) goto Lce
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r14 != r13) goto Le0
        Lce:
            androidx.compose.foundation.pager.PagerDefaults$flingBehavior$2$snapLayoutInfoProvider$1 r13 = new androidx.compose.foundation.pager.PagerDefaults$flingBehavior$2$snapLayoutInfoProvider$1
            r13.<init>(r7, r0, r11)
            kotlin.jvm.functions.Function3 r13 = (kotlin.jvm.functions.Function3) r13
            androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider r7 = androidx.compose.foundation.gestures.snapping.PagerSnapLayoutInfoProviderKt.SnapLayoutInfoProvider(r7, r8, r13)
            androidx.compose.foundation.gestures.TargetedFlingBehavior r14 = androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt.snapFlingBehavior(r7, r9, r10)
            r12.updateRememberedValue(r14)
        Le0:
            androidx.compose.foundation.gestures.TargetedFlingBehavior r14 = (androidx.compose.foundation.gestures.TargetedFlingBehavior) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Lee
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lee:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r14
        Lf2:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "snapPositionalThreshold should be a number between 0 and 1. You've specified "
            r7.<init>(r8)
            java.lang.StringBuilder r7 = r7.append(r11)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
    }

    public final androidx.compose.ui.input.nestedscroll.NestedScrollConnection pageNestedScrollConnection(androidx.compose.foundation.pager.PagerState r6, androidx.compose.foundation.gestures.Orientation r7, androidx.compose.runtime.Composer r8, int r9) {
            r5 = this;
            java.lang.String r0 = "C(pageNestedScrollConnection)P(1)351@19018L107:Pager.kt#g6yjnt"
            r1 = 877583120(0x344edb10, float:1.926494E-7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.pager.PagerDefaults.pageNestedScrollConnection (Pager.kt:350)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r0, r2)
        L14:
            r0 = -1511248710(0xffffffffa5ec2cba, float:-4.0969782E-16)
            java.lang.String r1 = "CC(remember):Pager.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r1)
            r0 = r9 & 14
            r0 = r0 ^ 6
            r1 = 0
            r2 = 1
            r3 = 4
            if (r0 <= r3) goto L2b
            boolean r0 = r8.changed(r6)
            if (r0 != 0) goto L2f
        L2b:
            r0 = r9 & 6
            if (r0 != r3) goto L31
        L2f:
            r0 = r2
            goto L32
        L31:
            r0 = r1
        L32:
            r3 = r9 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r4 = 32
            if (r3 <= r4) goto L40
            boolean r3 = r8.changed(r7)
            if (r3 != 0) goto L44
        L40:
            r9 = r9 & 48
            if (r9 != r4) goto L45
        L44:
            r1 = r2
        L45:
            r9 = r0 | r1
            java.lang.Object r0 = r8.rememberedValue()
            if (r9 != 0) goto L55
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r0 != r9) goto L5d
        L55:
            androidx.compose.foundation.pager.DefaultPagerNestedScrollConnection r0 = new androidx.compose.foundation.pager.DefaultPagerNestedScrollConnection
            r0.<init>(r6, r7)
            r8.updateRememberedValue(r0)
        L5d:
            androidx.compose.foundation.pager.DefaultPagerNestedScrollConnection r0 = (androidx.compose.foundation.pager.DefaultPagerNestedScrollConnection) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L6b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6b:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) r0
            return r0
    }
}
