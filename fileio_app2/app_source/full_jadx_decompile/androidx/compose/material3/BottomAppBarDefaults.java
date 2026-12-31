package androidx.compose.material3;
/* compiled from: AppBar.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JK\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010!H\u0007¢\u0006\u0002\u0010\"R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\r8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\r8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00138G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, d2 = {"Landroidx/compose/material3/BottomAppBarDefaults;", "", "()V", "ContainerElevation", "Landroidx/compose/ui/unit/Dp;", "getContainerElevation-D9Ej5fM", "()F", "F", "ContentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getContentPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "bottomAppBarFabColor", "Landroidx/compose/ui/graphics/Color;", "getBottomAppBarFabColor", "(Landroidx/compose/runtime/Composer;I)J", "containerColor", "getContainerColor", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "getWindowInsets", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "exitAlwaysScrollBehavior", "Landroidx/compose/material3/BottomAppBarScrollBehavior;", "state", "Landroidx/compose/material3/BottomAppBarState;", "canScroll", "Lkotlin/Function0;", "", "snapAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "flingAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "(Landroidx/compose/material3/BottomAppBarState;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/BottomAppBarScrollBehavior;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BottomAppBarDefaults {
    public static final int $stable = 0;
    private static final float ContainerElevation = 0.0f;
    private static final androidx.compose.foundation.layout.PaddingValues ContentPadding = null;
    public static final androidx.compose.material3.BottomAppBarDefaults INSTANCE = null;

    static {
            androidx.compose.material3.BottomAppBarDefaults r0 = new androidx.compose.material3.BottomAppBarDefaults
            r0.<init>()
            androidx.compose.material3.BottomAppBarDefaults.INSTANCE = r0
            r0 = 0
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.BottomAppBarDefaults.ContainerElevation = r0
            float r1 = androidx.compose.material3.AppBarKt.access$getBottomAppBarHorizontalPadding$p()
            float r2 = androidx.compose.material3.AppBarKt.getBottomAppBarVerticalPadding()
            float r3 = androidx.compose.material3.AppBarKt.access$getBottomAppBarHorizontalPadding$p()
            r5 = 8
            r6 = 0
            r4 = 0
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.foundation.layout.PaddingKt.m678PaddingValuesa9UjIt4$default(r1, r2, r3, r4, r5, r6)
            androidx.compose.material3.BottomAppBarDefaults.ContentPadding = r0
            return
    }

    private BottomAppBarDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.material3.BottomAppBarScrollBehavior exitAlwaysScrollBehavior(androidx.compose.material3.BottomAppBarState r9, kotlin.jvm.functions.Function0<java.lang.Boolean> r10, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r11, androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            r8 = this;
            java.lang.String r0 = "C(exitAlwaysScrollBehavior)P(3!1,2)1581@74185L27,1584@74414L26:AppBar.kt#uh7d8r"
            r1 = 457144034(0x1b3f76e2, float:1.5837563E-22)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            r0 = r15 & 1
            if (r0 == 0) goto L16
            r6 = 0
            r7 = 7
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = r13
            androidx.compose.material3.BottomAppBarState r9 = androidx.compose.material3.AppBarKt.rememberBottomAppBarState(r2, r3, r4, r5, r6, r7)
        L16:
            r0 = r15 & 2
            if (r0 == 0) goto L1e
            androidx.compose.material3.BottomAppBarDefaults$exitAlwaysScrollBehavior$1 r10 = androidx.compose.material3.BottomAppBarDefaults$exitAlwaysScrollBehavior$1.INSTANCE
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
        L1e:
            r0 = r15 & 4
            if (r0 == 0) goto L2d
            r11 = 1137180672(0x43c80000, float:400.0)
            r0 = 5
            r2 = 0
            r3 = 0
            androidx.compose.animation.core.SpringSpec r11 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r2, r11, r3, r0, r3)
            androidx.compose.animation.core.AnimationSpec r11 = (androidx.compose.animation.core.AnimationSpec) r11
        L2d:
            r15 = r15 & 8
            if (r15 == 0) goto L36
            r12 = 0
            androidx.compose.animation.core.DecayAnimationSpec r12 = androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(r13, r12)
        L36:
            boolean r15 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r15 == 0) goto L42
            r15 = -1
            java.lang.String r0 = "androidx.compose.material3.BottomAppBarDefaults.exitAlwaysScrollBehavior (AppBar.kt:1586)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r15, r0)
        L42:
            androidx.compose.material3.ExitAlwaysScrollBehavior r14 = new androidx.compose.material3.ExitAlwaysScrollBehavior
            r14.<init>(r9, r11, r12, r10)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L50
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L50:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.material3.BottomAppBarScrollBehavior r14 = (androidx.compose.material3.BottomAppBarScrollBehavior) r14
            return r14
    }

    public final long getBottomAppBarFabColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C1561@73035L5:AppBar.kt#uh7d8r"
            r1 = -1464561486(0xffffffffa8b490b2, float:-2.0046766E-14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.BottomAppBarDefaults.<get-bottomAppBarFabColor> (AppBar.kt:1561)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.FabSecondaryTokens r5 = androidx.compose.material3.tokens.FabSecondaryTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getContainerColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    public final long getContainerColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C1534@72082L5:AppBar.kt#uh7d8r"
            r1 = -368340078(0xffffffffea0b9392, float:-4.2184393E25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.BottomAppBarDefaults.<get-containerColor> (AppBar.kt:1534)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.BottomAppBarTokens r5 = androidx.compose.material3.tokens.BottomAppBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getContainerColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    /* renamed from: getContainerElevation-D9Ej5fM  reason: not valid java name */
    public final float m1469getContainerElevationD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.BottomAppBarDefaults.ContainerElevation
            return r0
    }

    public final androidx.compose.foundation.layout.PaddingValues getContentPadding() {
            r1 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.material3.BottomAppBarDefaults.ContentPadding
            return r0
    }

    public final androidx.compose.foundation.layout.WindowInsets getWindowInsets(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C1554@72738L29:AppBar.kt#uh7d8r"
            r1 = 688896409(0x290fb999, float:3.191336E-14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.BottomAppBarDefaults.<get-windowInsets> (AppBar.kt:1553)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.foundation.layout.WindowInsets$Companion r5 = androidx.compose.foundation.layout.WindowInsets.Companion
            r0 = 6
            androidx.compose.foundation.layout.WindowInsets r5 = androidx.compose.material3.internal.SystemBarsDefaultInsets_androidKt.getSystemBarsForVisualComponents(r5, r4, r0)
            androidx.compose.foundation.layout.WindowInsetsSides$Companion r0 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
            int r0 = r0.m774getHorizontalJoeWqyM()
            androidx.compose.foundation.layout.WindowInsetsSides$Companion r1 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
            int r1 = r1.m772getBottomJoeWqyM()
            int r0 = androidx.compose.foundation.layout.WindowInsetsSides.m764plusgK_yJZ4(r0, r1)
            androidx.compose.foundation.layout.WindowInsets r5 = androidx.compose.foundation.layout.WindowInsetsKt.m752onlybOOhFvg(r5, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L38
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L38:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }
}
