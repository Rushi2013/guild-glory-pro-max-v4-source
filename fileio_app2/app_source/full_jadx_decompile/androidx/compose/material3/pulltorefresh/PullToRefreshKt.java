package androidx.compose.material3.pulltorefresh;
/* compiled from: PullToRefresh.kt */
@kotlin.Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0002H\u0002\u001a(\u0010\u0017\u001a\u00020\u00182\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u007f\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u00192\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'2\u001e\b\u0002\u0010(\u001a\u0018\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00180)¢\u0006\u0002\b+¢\u0006\u0002\b,2\u001c\u0010-\u001a\u0018\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00180)¢\u0006\u0002\b+¢\u0006\u0002\b,H\u0007¢\u0006\u0002\u0010.\u001a\b\u0010/\u001a\u00020%H\u0007\u001a\r\u00100\u001a\u00020%H\u0007¢\u0006\u0002\u00101\u001aF\u00102\u001a\u00020\u0018*\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u00152\u0006\u0010:\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b;\u0010<\u001a>\u0010=\u001a\u00020\u0018*\u0002032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u00152\u0006\u0010>\u001a\u0002072\u0006\u0010:\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010@\u001aH\u0010A\u001a\u00020#*\u00020#2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010B\u001a\u00020 2\b\b\u0002\u0010C\u001a\u00020\u00042\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\bD\u0010E\u001aN\u0010F\u001a\u00020#*\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010C\u001a\u00020\u00042\b\b\u0002\u0010G\u001a\u00020H2\b\b\u0002\u0010I\u001a\u00020\u001b2\b\b\u0002\u0010J\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\bK\u0010L\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u000e\u001a\u00020\u0004X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u000f\u0010\u0010\"\u0016\u0010\u0011\u001a\u00020\u0004X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0012\u0010\u0010\"\u0010\u0010\u0013\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006M²\u0006\n\u0010N\u001a\u00020\u0002X\u008a\u0084\u0002"}, d2 = {"AlphaTween", "Landroidx/compose/animation/core/TweenSpec;", "", "ArcRadius", "Landroidx/compose/ui/unit/Dp;", "F", "ArrowHeight", "ArrowWidth", "CrossfadeDurationMs", "", "DragMultiplier", "MaxAlpha", "MaxProgressArc", "MinAlpha", "SpinnerContainerSize", "getSpinnerContainerSize", "()F", "SpinnerSize", "getSpinnerSize", "StrokeWidth", "ArrowValues", "Landroidx/compose/material3/pulltorefresh/ArrowValues;", "progress", "CircularArrowProgressIndicator", "", "Lkotlin/Function0;", "color", "Landroidx/compose/ui/graphics/Color;", "CircularArrowProgressIndicator-RPmYEkk", "(Lkotlin/jvm/functions/Function0;JLandroidx/compose/runtime/Composer;I)V", "PullToRefreshBox", "isRefreshing", "", "onRefresh", "modifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "contentAlignment", "Landroidx/compose/ui/Alignment;", "indicator", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/pulltorefresh/PullToRefreshState;Landroidx/compose/ui/Alignment;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "PullToRefreshState", "rememberPullToRefreshState", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "drawArrow", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "arrow", "Landroidx/compose/ui/graphics/Path;", "bounds", "Landroidx/compose/ui/geometry/Rect;", "alpha", "values", "strokeWidth", "drawArrow-uDrxG_w", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/geometry/Rect;JFLandroidx/compose/material3/pulltorefresh/ArrowValues;F)V", "drawCircularIndicator", "arcBounds", "drawCircularIndicator-KzyDr3Q", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFLandroidx/compose/material3/pulltorefresh/ArrowValues;Landroidx/compose/ui/geometry/Rect;F)V", "pullToRefresh", "enabled", "threshold", "pullToRefresh-Z4HSEVQ", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/pulltorefresh/PullToRefreshState;ZFLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "pullToRefreshIndicator", "shape", "Landroidx/compose/ui/graphics/Shape;", "containerColor", "elevation", "pullToRefreshIndicator-wUdLESc", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/pulltorefresh/PullToRefreshState;ZFLandroidx/compose/ui/graphics/Shape;JF)Landroidx/compose/ui/Modifier;", "material3_release", "targetAlpha"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PullToRefreshKt {
    private static final androidx.compose.animation.core.TweenSpec<java.lang.Float> AlphaTween = null;
    private static final float ArcRadius = 0.0f;
    private static final float ArrowHeight = 0.0f;
    private static final float ArrowWidth = 0.0f;
    private static final int CrossfadeDurationMs = 100;
    private static final float DragMultiplier = 0.5f;
    private static final float MaxAlpha = 1.0f;
    private static final float MaxProgressArc = 0.8f;
    private static final float MinAlpha = 0.3f;
    private static final float SpinnerContainerSize = 0.0f;
    private static final float SpinnerSize = 0.0f;
    private static final float StrokeWidth = 0.0f;

    static {
            r0 = 4612811918334230528(0x4004000000000000, double:2.5)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.pulltorefresh.PullToRefreshKt.StrokeWidth = r0
            r0 = 4617878467915022336(0x4016000000000000, double:5.5)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.pulltorefresh.PullToRefreshKt.ArcRadius = r0
            r0 = 16
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.pulltorefresh.PullToRefreshKt.SpinnerSize = r0
            r0 = 40
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.pulltorefresh.PullToRefreshKt.SpinnerContainerSize = r0
            r0 = 10
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.pulltorefresh.PullToRefreshKt.ArrowWidth = r0
            r0 = 5
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.pulltorefresh.PullToRefreshKt.ArrowHeight = r0
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingKt.getLinearEasing()
            r1 = 2
            r2 = 0
            r3 = 300(0x12c, float:4.2E-43)
            r4 = 0
            androidx.compose.animation.core.TweenSpec r0 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r3, r4, r0, r1, r2)
            androidx.compose.material3.pulltorefresh.PullToRefreshKt.AlphaTween = r0
            return
    }

    private static final androidx.compose.material3.pulltorefresh.ArrowValues ArrowValues(float r7) {
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = java.lang.Math.min(r0, r7)
            r2 = 1053609165(0x3ecccccd, float:0.4)
            float r1 = r1 - r2
            r3 = 0
            float r1 = java.lang.Math.max(r1, r3)
            r4 = 5
            float r4 = (float) r4
            float r1 = r1 * r4
            r4 = 3
            float r4 = (float) r4
            float r1 = r1 / r4
            float r7 = java.lang.Math.abs(r7)
            float r7 = r7 - r0
            r4 = 1073741824(0x40000000, float:2.0)
            float r7 = kotlin.ranges.RangesKt.coerceIn(r7, r3, r4)
            double r3 = (double) r7
            r5 = 2
            double r5 = (double) r5
            double r3 = java.lang.Math.pow(r3, r5)
            float r3 = (float) r3
            r4 = 4
            float r4 = (float) r4
            float r3 = r3 / r4
            float r7 = r7 - r3
            r3 = 1061997773(0x3f4ccccd, float:0.8)
            float r3 = r3 * r1
            r4 = -1098907648(0xffffffffbe800000, float:-0.25)
            float r2 = r2 * r1
            float r2 = r2 + r4
            float r2 = r2 + r7
            r7 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 * r7
            r7 = 360(0x168, float:5.04E-43)
            float r7 = (float) r7
            float r4 = r2 * r7
            float r3 = r3 + r2
            float r3 = r3 * r7
            float r7 = java.lang.Math.min(r0, r1)
            androidx.compose.material3.pulltorefresh.ArrowValues r0 = new androidx.compose.material3.pulltorefresh.ArrowValues
            r0.<init>(r2, r4, r3, r7)
            return r0
    }

    /* renamed from: CircularArrowProgressIndicator-RPmYEkk  reason: not valid java name */
    private static final void m2671CircularArrowProgressIndicatorRPmYEkk(kotlin.jvm.functions.Function0<java.lang.Float> r18, long r19, androidx.compose.runtime.Composer r21, int r22) {
            r6 = r18
            r7 = r19
            r9 = r22
            r0 = -569718810(0xffffffffde0ac7e6, float:-2.5000536E18)
            r1 = r21
            androidx.compose.runtime.Composer r5 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(CircularArrowProgressIndicator)P(1,0:c#ui.graphics.Color)562@20583L61,564@20745L76,565@20843L74,567@20982L98,571@21118L443,566@20922L639:PullToRefresh.kt#djiw08"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            r1 = r9 & 6
            r2 = 4
            if (r1 != 0) goto L24
            boolean r1 = r5.changedInstance(r6)
            if (r1 == 0) goto L21
            r1 = r2
            goto L22
        L21:
            r1 = 2
        L22:
            r1 = r1 | r9
            goto L25
        L24:
            r1 = r9
        L25:
            r3 = r9 & 48
            r4 = 32
            if (r3 != 0) goto L36
            boolean r3 = r5.changed(r7)
            if (r3 == 0) goto L33
            r3 = r4
            goto L35
        L33:
            r3 = 16
        L35:
            r1 = r1 | r3
        L36:
            r3 = r1 & 19
            r10 = 18
            if (r3 != r10) goto L49
            boolean r3 = r5.getSkipping()
            if (r3 != 0) goto L43
            goto L49
        L43:
            r5.skipToGroupEnd()
            r10 = r5
            goto L144
        L49:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L55
            r3 = -1
            java.lang.String r10 = "androidx.compose.material3.pulltorefresh.CircularArrowProgressIndicator (PullToRefresh.kt:561)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r10)
        L55:
            r0 = 1136642763(0x43bfcacb, float:383.58432)
            java.lang.String r3 = "CC(remember):PullToRefresh.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r3)
            java.lang.Object r0 = r5.rememberedValue()
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r0 != r10) goto L79
            androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            androidx.compose.ui.graphics.PathFillType$Companion r10 = androidx.compose.ui.graphics.PathFillType.Companion
            int r10 = r10.m4122getEvenOddRgk1Os()
            r0.mo3733setFillTypeoQ8Xj4U(r10)
            r5.updateRememberedValue(r0)
        L79:
            androidx.compose.ui.graphics.Path r0 = (androidx.compose.ui.graphics.Path) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r10 = 1136647962(0x43bfdf1a, float:383.74298)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r10, r3)
            java.lang.Object r10 = r5.rememberedValue()
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r10 != r11) goto L9e
            androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$targetAlpha$2$1 r10 = new androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$targetAlpha$2$1
            r10.<init>(r6)
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            androidx.compose.runtime.State r10 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r10)
            r5.updateRememberedValue(r10)
        L9e:
            androidx.compose.runtime.State r10 = (androidx.compose.runtime.State) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            float r10 = CircularArrowProgressIndicator_RPmYEkk$lambda$4(r10)
            androidx.compose.animation.core.TweenSpec<java.lang.Float> r11 = androidx.compose.material3.pulltorefresh.PullToRefreshKt.AlphaTween
            androidx.compose.animation.core.AnimationSpec r11 = (androidx.compose.animation.core.AnimationSpec) r11
            r16 = 48
            r17 = 28
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = r5
            androidx.compose.runtime.State r10 = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(r10, r11, r12, r13, r14, r15, r16, r17)
            androidx.compose.ui.Modifier$Companion r11 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
            r12 = 1136655568(0x43bffcd0, float:383.9751)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r12, r3)
            r12 = r1 & 14
            r14 = 1
            if (r12 != r2) goto Lc8
            r15 = r14
            goto Lc9
        Lc8:
            r15 = 0
        Lc9:
            java.lang.Object r13 = r5.rememberedValue()
            if (r15 != 0) goto Ld7
            androidx.compose.runtime.Composer$Companion r15 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r15 = r15.getEmpty()
            if (r13 != r15) goto Le1
        Ld7:
            androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$1$1 r13 = new androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$1$1
            r13.<init>(r6)
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r5.updateRememberedValue(r13)
        Le1:
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.ui.Modifier r11 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r11, r14, r13)
            float r13 = androidx.compose.material3.pulltorefresh.PullToRefreshKt.SpinnerSize
            androidx.compose.ui.Modifier r11 = androidx.compose.foundation.layout.SizeKt.m726size3ABfNKs(r11, r13)
            r13 = 1136660265(0x43c00f29, float:384.11844)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r13, r3)
            if (r12 != r2) goto Lfa
            r2 = r14
            goto Lfb
        Lfa:
            r2 = 0
        Lfb:
            boolean r3 = r5.changed(r10)
            r2 = r2 | r3
            r1 = r1 & 112(0x70, float:1.57E-43)
            if (r1 != r4) goto L105
            goto L106
        L105:
            r14 = 0
        L106:
            r1 = r2 | r14
            boolean r2 = r5.changedInstance(r0)
            r1 = r1 | r2
            java.lang.Object r2 = r5.rememberedValue()
            if (r1 != 0) goto L11e
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L11c
            goto L11e
        L11c:
            r10 = r5
            goto L132
        L11e:
            androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$2$1 r12 = new androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$2$1
            r13 = r0
            r0 = r12
            r1 = r18
            r2 = r10
            r3 = r19
            r10 = r5
            r5 = r13
            r0.<init>(r1, r2, r3, r5)
            r2 = r12
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r10.updateRememberedValue(r2)
        L132:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            r0 = 0
            androidx.compose.foundation.CanvasKt.Canvas(r11, r2, r10, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L144
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L144:
            androidx.compose.runtime.ScopeUpdateScope r0 = r10.endRestartGroup()
            if (r0 == 0) goto L154
            androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$3 r1 = new androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$3
            r1.<init>(r6, r7, r9)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r0.updateScope(r1)
        L154:
            return
    }

    private static final float CircularArrowProgressIndicator_RPmYEkk$lambda$4(androidx.compose.runtime.State<java.lang.Float> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    public static final void PullToRefreshBox(boolean r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.ui.Modifier r22, androidx.compose.material3.pulltorefresh.PullToRefreshState r23, androidx.compose.ui.Alignment r24, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.BoxScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.BoxScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.Composer r27, int r28, int r29) {
            r8 = r20
            r9 = r26
            r10 = r28
            r0 = 1902956467(0x716ccfb3, float:1.1726329E30)
            r1 = r27
            androidx.compose.runtime.Composer r11 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(PullToRefreshBox)P(3,5,4,6,1,2)124@5580L28,126@5713L163,135@5931L199:PullToRefresh.kt#djiw08"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r29 & 1
            if (r1 == 0) goto L1b
            r1 = r10 | 6
            goto L2b
        L1b:
            r1 = r10 & 6
            if (r1 != 0) goto L2a
            boolean r1 = r11.changed(r8)
            if (r1 == 0) goto L27
            r1 = 4
            goto L28
        L27:
            r1 = 2
        L28:
            r1 = r1 | r10
            goto L2b
        L2a:
            r1 = r10
        L2b:
            r2 = r29 & 2
            if (r2 == 0) goto L34
            r1 = r1 | 48
            r12 = r21
            goto L46
        L34:
            r2 = r10 & 48
            r12 = r21
            if (r2 != 0) goto L46
            boolean r2 = r11.changedInstance(r12)
            if (r2 == 0) goto L43
            r2 = 32
            goto L45
        L43:
            r2 = 16
        L45:
            r1 = r1 | r2
        L46:
            r2 = r29 & 4
            if (r2 == 0) goto L4d
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L60
        L4d:
            r3 = r10 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L60
            r3 = r22
            boolean r4 = r11.changed(r3)
            if (r4 == 0) goto L5c
            r4 = 256(0x100, float:3.59E-43)
            goto L5e
        L5c:
            r4 = 128(0x80, float:1.8E-43)
        L5e:
            r1 = r1 | r4
            goto L62
        L60:
            r3 = r22
        L62:
            r4 = r10 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L7b
            r4 = r29 & 8
            if (r4 != 0) goto L75
            r4 = r23
            boolean r5 = r11.changed(r4)
            if (r5 == 0) goto L77
            r5 = 2048(0x800, float:2.87E-42)
            goto L79
        L75:
            r4 = r23
        L77:
            r5 = 1024(0x400, float:1.435E-42)
        L79:
            r1 = r1 | r5
            goto L7d
        L7b:
            r4 = r23
        L7d:
            r5 = r29 & 16
            if (r5 == 0) goto L84
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L97
        L84:
            r6 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L97
            r6 = r24
            boolean r7 = r11.changed(r6)
            if (r7 == 0) goto L93
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L95
        L93:
            r7 = 8192(0x2000, float:1.148E-41)
        L95:
            r1 = r1 | r7
            goto L99
        L97:
            r6 = r24
        L99:
            r7 = r29 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r7 == 0) goto La1
            r1 = r1 | r13
            goto Lb3
        La1:
            r13 = r13 & r10
            if (r13 != 0) goto Lb3
            r13 = r25
            boolean r14 = r11.changedInstance(r13)
            if (r14 == 0) goto Laf
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb1
        Laf:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb1:
            r1 = r1 | r14
            goto Lb5
        Lb3:
            r13 = r25
        Lb5:
            r14 = r29 & 64
            r15 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Lbd
            r1 = r1 | r15
            goto Lcd
        Lbd:
            r14 = r10 & r15
            if (r14 != 0) goto Lcd
            boolean r14 = r11.changedInstance(r9)
            if (r14 == 0) goto Lca
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto Lcc
        Lca:
            r14 = 524288(0x80000, float:7.34684E-40)
        Lcc:
            r1 = r1 | r14
        Lcd:
            r14 = 599187(0x92493, float:8.3964E-40)
            r14 = r14 & r1
            r15 = 599186(0x92492, float:8.39638E-40)
            if (r14 != r15) goto Le4
            boolean r14 = r11.getSkipping()
            if (r14 != 0) goto Ldd
            goto Le4
        Ldd:
            r11.skipToGroupEnd()
            r5 = r6
            r6 = r13
            goto L243
        Le4:
            r11.startDefaults()
            r14 = r10 & 1
            r15 = 0
            if (r14 == 0) goto L102
            boolean r14 = r11.getDefaultsInvalid()
            if (r14 == 0) goto Lf3
            goto L102
        Lf3:
            r11.skipToGroupEnd()
            r2 = r29 & 8
            if (r2 == 0) goto Lfc
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
        Lfc:
            r5 = r1
            r14 = r4
            r7 = r6
            r6 = r13
            r13 = r3
            goto L13d
        L102:
            if (r2 == 0) goto L109
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L10a
        L109:
            r2 = r3
        L10a:
            r3 = r29 & 8
            if (r3 == 0) goto L115
            androidx.compose.material3.pulltorefresh.PullToRefreshState r3 = rememberPullToRefreshState(r11, r15)
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
            goto L116
        L115:
            r3 = r4
        L116:
            if (r5 == 0) goto L11f
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r4 = r4.getTopStart()
            r6 = r4
        L11f:
            if (r7 == 0) goto L138
            androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1 r4 = new androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$1
            r4.<init>(r3, r8)
            r5 = 54
            r7 = 1989171225(0x76905819, float:1.4638234E33)
            r13 = 1
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r7, r13, r4, r11, r5)
            kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
            r5 = r1
            r13 = r2
            r14 = r3
            r7 = r6
            r6 = r4
            goto L13d
        L138:
            r5 = r1
            r14 = r3
            r7 = r6
            r6 = r13
            r13 = r2
        L13d:
            r11.endDefaults()
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L14c
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:134)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r1, r2)
        L14c:
            r16 = 12
            r17 = 0
            r3 = 0
            r4 = 0
            r0 = r13
            r1 = r20
            r2 = r14
            r18 = r5
            r5 = r21
            r19 = r6
            r6 = r16
            r8 = r7
            r7 = r17
            androidx.compose.ui.Modifier r0 = m2678pullToRefreshZ4HSEVQ$default(r0, r1, r2, r3, r4, r5, r6, r7)
            r1 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r2 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r2)
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r8, r15)
            r2 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r3 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r2, r3)
            int r2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r11, r15)
            androidx.compose.runtime.CompositionLocalMap r3 = r11.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r11, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r4 = r4.getConstructor()
            r5 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r6 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r5, r6)
            androidx.compose.runtime.Applier r5 = r11.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto L19e
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L19e:
            r11.startReusableNode()
            boolean r5 = r11.getInserting()
            if (r5 == 0) goto L1ab
            r11.createNode(r4)
            goto L1ae
        L1ab:
            r11.useNode()
        L1ae:
            androidx.compose.runtime.Composer r4 = androidx.compose.runtime.Updater.m3333constructorimpl(r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r1, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r3, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r3 = r4.getInserting()
            if (r3 != 0) goto L1de
            java.lang.Object r3 = r4.rememberedValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r3 != 0) goto L1ec
        L1de:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r4.updateRememberedValue(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.apply(r2, r1)
        L1ec:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r0, r1)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r1 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r1 = 1101976897(0x41aed541, float:21.854128)
            java.lang.String r2 = "C139@6095L9,140@6113L11:PullToRefresh.kt#djiw08"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r2)
            int r1 = r18 >> 15
            r1 = r1 & 112(0x70, float:1.57E-43)
            r2 = 6
            r1 = r1 | r2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r9.invoke(r0, r11, r1)
            int r1 = r18 >> 12
            r1 = r1 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r4 = r19
            r4.invoke(r0, r11, r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r11.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L23f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L23f:
            r6 = r4
            r5 = r8
            r3 = r13
            r4 = r14
        L243:
            androidx.compose.runtime.ScopeUpdateScope r11 = r11.endRestartGroup()
            if (r11 == 0) goto L25e
            androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$3 r13 = new androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshBox$3
            r0 = r13
            r1 = r20
            r2 = r21
            r7 = r26
            r8 = r28
            r9 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r11.updateScope(r13)
        L25e:
            return
    }

    public static final androidx.compose.material3.pulltorefresh.PullToRefreshState PullToRefreshState() {
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl r0 = new androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl
            r0.<init>()
            androidx.compose.material3.pulltorefresh.PullToRefreshState r0 = (androidx.compose.material3.pulltorefresh.PullToRefreshState) r0
            return r0
    }

    public static final /* synthetic */ androidx.compose.material3.pulltorefresh.ArrowValues access$ArrowValues(float r0) {
            androidx.compose.material3.pulltorefresh.ArrowValues r0 = ArrowValues(r0)
            return r0
    }

    /* renamed from: access$CircularArrowProgressIndicator-RPmYEkk  reason: not valid java name */
    public static final /* synthetic */ void m2672access$CircularArrowProgressIndicatorRPmYEkk(kotlin.jvm.functions.Function0 r0, long r1, androidx.compose.runtime.Composer r3, int r4) {
            m2671CircularArrowProgressIndicatorRPmYEkk(r0, r1, r3, r4)
            return
    }

    /* renamed from: access$drawArrow-uDrxG_w  reason: not valid java name */
    public static final /* synthetic */ void m2673access$drawArrowuDrxG_w(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.Path r1, androidx.compose.ui.geometry.Rect r2, long r3, float r5, androidx.compose.material3.pulltorefresh.ArrowValues r6, float r7) {
            m2675drawArrowuDrxG_w(r0, r1, r2, r3, r5, r6, r7)
            return
    }

    /* renamed from: access$drawCircularIndicator-KzyDr3Q  reason: not valid java name */
    public static final /* synthetic */ void m2674access$drawCircularIndicatorKzyDr3Q(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1, float r3, androidx.compose.material3.pulltorefresh.ArrowValues r4, androidx.compose.ui.geometry.Rect r5, float r6) {
            m2676drawCircularIndicatorKzyDr3Q(r0, r1, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ float access$getArcRadius$p() {
            float r0 = androidx.compose.material3.pulltorefresh.PullToRefreshKt.ArcRadius
            return r0
    }

    public static final /* synthetic */ float access$getStrokeWidth$p() {
            float r0 = androidx.compose.material3.pulltorefresh.PullToRefreshKt.StrokeWidth
            return r0
    }

    /* renamed from: drawArrow-uDrxG_w  reason: not valid java name */
    private static final void m2675drawArrowuDrxG_w(androidx.compose.ui.graphics.drawscope.DrawScope r22, androidx.compose.ui.graphics.Path r23, androidx.compose.ui.geometry.Rect r24, long r25, float r27, androidx.compose.material3.pulltorefresh.ArrowValues r28, float r29) {
            r0 = r22
            r2 = r23
            r1 = r29
            r23.reset()
            r3 = 0
            r2.moveTo(r3, r3)
            float r4 = androidx.compose.material3.pulltorefresh.PullToRefreshKt.ArrowWidth
            float r5 = r0.mo373toPx0680j_4(r4)
            float r6 = r28.getScale()
            float r5 = r5 * r6
            r6 = 2
            float r6 = (float) r6
            float r5 = r5 / r6
            float r6 = androidx.compose.material3.pulltorefresh.PullToRefreshKt.ArrowHeight
            float r6 = r0.mo373toPx0680j_4(r6)
            float r7 = r28.getScale()
            float r6 = r6 * r7
            r2.lineTo(r5, r6)
            float r5 = r0.mo373toPx0680j_4(r4)
            float r6 = r28.getScale()
            float r5 = r5 * r6
            r2.lineTo(r5, r3)
            float r3 = r24.getWidth()
            float r5 = r24.getHeight()
            float r3 = java.lang.Math.min(r3, r5)
            r5 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r5
            float r4 = r0.mo373toPx0680j_4(r4)
            float r6 = r28.getScale()
            float r4 = r4 * r6
            float r4 = r4 / r5
            long r5 = r24.m3629getCenterF1C5BW0()
            float r5 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r5)
            float r3 = r3 + r5
            float r3 = r3 - r4
            long r4 = r24.m3629getCenterF1C5BW0()
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            float r5 = r0.mo373toPx0680j_4(r1)
            float r4 = r4 - r5
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r3, r4)
            r2.mo3735translatek4lQ0M(r3)
            float r3 = r28.getEndAngle()
            float r4 = r0.mo373toPx0680j_4(r1)
            float r3 = r3 - r4
            long r4 = r22.mo4395getCenterF1C5BW0()
            androidx.compose.ui.graphics.drawscope.DrawContext r11 = r22.getDrawContext()
            long r12 = r11.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r6 = r11.getCanvas()
            r6.save()
            androidx.compose.ui.graphics.drawscope.DrawTransform r6 = r11.getTransform()     // Catch: java.lang.Throwable -> Lc3
            r6.mo4323rotateUv8p0NA(r3, r4)     // Catch: java.lang.Throwable -> Lc3
            androidx.compose.ui.graphics.drawscope.Stroke r3 = new androidx.compose.ui.graphics.drawscope.Stroke     // Catch: java.lang.Throwable -> Lc3
            float r15 = r0.mo373toPx0680j_4(r1)     // Catch: java.lang.Throwable -> Lc3
            r20 = 30
            r21 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r14 = r3
            r14.<init>(r15, r16, r17, r18, r19, r20, r21)     // Catch: java.lang.Throwable -> Lc3
            r6 = r3
            androidx.compose.ui.graphics.drawscope.DrawStyle r6 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r6     // Catch: java.lang.Throwable -> Lc3
            r9 = 48
            r10 = 0
            r7 = 0
            r8 = 0
            r1 = r22
            r2 = r23
            r3 = r25
            r5 = r27
            androidx.compose.ui.graphics.drawscope.DrawScope.m4386drawPathLG529CI$default(r1, r2, r3, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Lc3
            androidx.compose.ui.graphics.Canvas r0 = r11.getCanvas()
            r0.restore()
            r11.mo4318setSizeuvyYCjk(r12)
            return
        Lc3:
            r0 = move-exception
            androidx.compose.ui.graphics.Canvas r1 = r11.getCanvas()
            r1.restore()
            r11.mo4318setSizeuvyYCjk(r12)
            throw r0
    }

    /* renamed from: drawCircularIndicator-KzyDr3Q  reason: not valid java name */
    private static final void m2676drawCircularIndicatorKzyDr3Q(androidx.compose.ui.graphics.drawscope.DrawScope r18, long r19, float r21, androidx.compose.material3.pulltorefresh.ArrowValues r22, androidx.compose.ui.geometry.Rect r23, float r24) {
            float r3 = r22.getStartAngle()
            float r0 = r22.getEndAngle()
            float r1 = r22.getStartAngle()
            float r4 = r0 - r1
            long r6 = r23.m3634getTopLeftF1C5BW0()
            long r8 = r23.m3632getSizeNHjbRc()
            androidx.compose.ui.graphics.drawscope.Stroke r0 = new androidx.compose.ui.graphics.drawscope.Stroke
            r1 = r18
            r2 = r24
            float r11 = r1.mo373toPx0680j_4(r2)
            androidx.compose.ui.graphics.StrokeCap$Companion r2 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r13 = r2.m4193getButtKaPHkGw()
            r16 = 26
            r17 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r10 = r0
            r10.<init>(r11, r12, r13, r14, r15, r16, r17)
            r11 = r0
            androidx.compose.ui.graphics.drawscope.DrawStyle r11 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r11
            r14 = 768(0x300, float:1.076E-42)
            r5 = 0
            r12 = 0
            r13 = 0
            r0 = r18
            r1 = r19
            r10 = r21
            androidx.compose.ui.graphics.drawscope.DrawScope.m4375drawArcyD3GUKo$default(r0, r1, r3, r4, r5, r6, r8, r10, r11, r12, r13, r14, r15)
            return
    }

    public static final float getSpinnerContainerSize() {
            float r0 = androidx.compose.material3.pulltorefresh.PullToRefreshKt.SpinnerContainerSize
            return r0
    }

    public static final float getSpinnerSize() {
            float r0 = androidx.compose.material3.pulltorefresh.PullToRefreshKt.SpinnerSize
            return r0
    }

    /* renamed from: pullToRefresh-Z4HSEVQ  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m2677pullToRefreshZ4HSEVQ(androidx.compose.ui.Modifier r8, boolean r9, androidx.compose.material3.pulltorefresh.PullToRefreshState r10, boolean r11, float r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13) {
            androidx.compose.material3.pulltorefresh.PullToRefreshElement r7 = new androidx.compose.material3.pulltorefresh.PullToRefreshElement
            r6 = 0
            r0 = r7
            r1 = r9
            r2 = r13
            r3 = r11
            r4 = r10
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            androidx.compose.ui.Modifier r8 = r8.then(r7)
            return r8
    }

    /* renamed from: pullToRefresh-Z4HSEVQ$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m2678pullToRefreshZ4HSEVQ$default(androidx.compose.ui.Modifier r6, boolean r7, androidx.compose.material3.pulltorefresh.PullToRefreshState r8, boolean r9, float r10, kotlin.jvm.functions.Function0 r11, int r12, java.lang.Object r13) {
            r13 = r12 & 4
            if (r13 == 0) goto L5
            r9 = 1
        L5:
            r3 = r9
            r9 = r12 & 8
            if (r9 == 0) goto L10
            androidx.compose.material3.pulltorefresh.PullToRefreshDefaults r9 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE
            float r10 = r9.m2666getPositionalThresholdD9Ej5fM()
        L10:
            r4 = r10
            r0 = r6
            r1 = r7
            r2 = r8
            r5 = r11
            androidx.compose.ui.Modifier r6 = m2677pullToRefreshZ4HSEVQ(r0, r1, r2, r3, r4, r5)
            return r6
    }

    /* renamed from: pullToRefreshIndicator-wUdLESc  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m2679pullToRefreshIndicatorwUdLESc(androidx.compose.ui.Modifier r7, androidx.compose.material3.pulltorefresh.PullToRefreshState r8, boolean r9, float r10, androidx.compose.ui.graphics.Shape r11, long r12, float r14) {
            float r0 = androidx.compose.material3.pulltorefresh.PullToRefreshKt.SpinnerContainerSize
            androidx.compose.ui.Modifier r7 = androidx.compose.foundation.layout.SizeKt.m726size3ABfNKs(r7, r0)
            androidx.compose.material3.pulltorefresh.PullToRefreshKt$pullToRefreshIndicator$1 r0 = androidx.compose.material3.pulltorefresh.PullToRefreshKt$pullToRefreshIndicator$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.draw.DrawModifierKt.drawWithContent(r7, r0)
            androidx.compose.material3.pulltorefresh.PullToRefreshKt$pullToRefreshIndicator$2 r6 = new androidx.compose.material3.pulltorefresh.PullToRefreshKt$pullToRefreshIndicator$2
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r14
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r7, r6)
            androidx.compose.ui.Modifier r7 = androidx.compose.foundation.BackgroundKt.m235backgroundbw27NRU(r7, r12, r11)
            return r7
    }

    /* renamed from: pullToRefreshIndicator-wUdLESc$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m2680pullToRefreshIndicatorwUdLESc$default(androidx.compose.ui.Modifier r9, androidx.compose.material3.pulltorefresh.PullToRefreshState r10, boolean r11, float r12, androidx.compose.ui.graphics.Shape r13, long r14, float r16, int r17, java.lang.Object r18) {
            r0 = r17 & 4
            if (r0 == 0) goto Lc
            androidx.compose.material3.pulltorefresh.PullToRefreshDefaults r0 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE
            float r0 = r0.m2666getPositionalThresholdD9Ej5fM()
            r4 = r0
            goto Ld
        Lc:
            r4 = r12
        Ld:
            r0 = r17 & 8
            if (r0 == 0) goto L19
            androidx.compose.material3.pulltorefresh.PullToRefreshDefaults r0 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r0 = r0.getShape()
            r5 = r0
            goto L1a
        L19:
            r5 = r13
        L1a:
            r0 = r17 & 16
            if (r0 == 0) goto L26
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r0.m3876getUnspecified0d7_KjU()
            r6 = r0
            goto L27
        L26:
            r6 = r14
        L27:
            r0 = r17 & 32
            if (r0 == 0) goto L33
            androidx.compose.material3.pulltorefresh.PullToRefreshDefaults r0 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE
            float r0 = r0.m2665getElevationD9Ej5fM()
            r8 = r0
            goto L35
        L33:
            r8 = r16
        L35:
            r1 = r9
            r2 = r10
            r3 = r11
            androidx.compose.ui.Modifier r0 = m2679pullToRefreshIndicatorwUdLESc(r1, r2, r3, r4, r5, r6, r8)
            return r0
    }

    public static final androidx.compose.material3.pulltorefresh.PullToRefreshState rememberPullToRefreshState(androidx.compose.runtime.Composer r7, int r8) {
            java.lang.String r0 = "C(rememberPullToRefreshState)513@19156L83:PullToRefresh.kt#djiw08"
            r1 = 318623070(0x12fdcd5e, float:1.6017172E-27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.pulltorefresh.rememberPullToRefreshState (PullToRefresh.kt:512)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r0, r2)
        L14:
            r8 = 0
            java.lang.Object[] r0 = new java.lang.Object[r8]
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$Companion r8 = androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.Companion
            androidx.compose.runtime.saveable.Saver r1 = r8.getSaver()
            androidx.compose.material3.pulltorefresh.PullToRefreshKt$rememberPullToRefreshState$1 r8 = androidx.compose.material3.pulltorefresh.PullToRefreshKt$rememberPullToRefreshState$1.INSTANCE
            r3 = r8
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r5 = 3072(0xc00, float:4.305E-42)
            r6 = 4
            r2 = 0
            r4 = r7
            java.lang.Object r8 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r0, r1, r2, r3, r4, r5, r6)
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl r8 = (androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl) r8
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L36
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L36:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.material3.pulltorefresh.PullToRefreshState r8 = (androidx.compose.material3.pulltorefresh.PullToRefreshState) r8
            return r8
    }
}
