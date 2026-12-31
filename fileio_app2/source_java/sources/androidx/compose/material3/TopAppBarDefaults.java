package androidx.compose.material3;
/* compiled from: AppBar.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u001f\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010 JD\u0010\u001f\u001a\u00020\u00152\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020\"2\b\b\u0002\u0010&\u001a\u00020\"H\u0007ø\u0001\u0000¢\u0006\u0004\b'\u0010(JK\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020,2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001012\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u000104H\u0007¢\u0006\u0002\u00105JK\u00106\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020,2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001012\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u000104H\u0007¢\u0006\u0002\u00105J\r\u00107\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010 JD\u00107\u001a\u00020\u00152\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020\"2\b\b\u0002\u0010&\u001a\u00020\"H\u0007ø\u0001\u0000¢\u0006\u0004\b8\u0010(J\r\u00109\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010 JD\u00109\u001a\u00020\u00152\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020\"2\b\b\u0002\u0010&\u001a\u00020\"H\u0007ø\u0001\u0000¢\u0006\u0004\b:\u0010(J'\u0010;\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020,2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.H\u0007¢\u0006\u0002\u0010<J\r\u0010=\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010 JD\u0010=\u001a\u00020\u00152\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020\"2\b\b\u0002\u0010&\u001a\u00020\"H\u0007ø\u0001\u0000¢\u0006\u0004\b>\u0010(R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006R\u0011\u0010\u0010\u001a\u00020\u00118G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u00020\u0015*\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u00020\u0015*\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0018\u0010\u001b\u001a\u00020\u0015*\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018R\u0018\u0010\u001d\u001a\u00020\u0015*\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006?"}, d2 = {"Landroidx/compose/material3/TopAppBarDefaults;", "", "()V", "LargeAppBarCollapsedHeight", "Landroidx/compose/ui/unit/Dp;", "getLargeAppBarCollapsedHeight-D9Ej5fM", "()F", "F", "LargeAppBarExpandedHeight", "getLargeAppBarExpandedHeight-D9Ej5fM", "MediumAppBarCollapsedHeight", "getMediumAppBarCollapsedHeight-D9Ej5fM", "MediumAppBarExpandedHeight", "getMediumAppBarExpandedHeight-D9Ej5fM", "TopAppBarExpandedHeight", "getTopAppBarExpandedHeight-D9Ej5fM", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "getWindowInsets", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "defaultCenterAlignedTopAppBarColors", "Landroidx/compose/material3/TopAppBarColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultCenterAlignedTopAppBarColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/TopAppBarColors;", "defaultLargeTopAppBarColors", "getDefaultLargeTopAppBarColors$material3_release", "defaultMediumTopAppBarColors", "getDefaultMediumTopAppBarColors$material3_release", "defaultTopAppBarColors", "getDefaultTopAppBarColors$material3_release", "centerAlignedTopAppBarColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TopAppBarColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "scrolledContainerColor", "navigationIconContentColor", "titleContentColor", "actionIconContentColor", "centerAlignedTopAppBarColors-zjMxDiM", "(JJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/TopAppBarColors;", "enterAlwaysScrollBehavior", "Landroidx/compose/material3/TopAppBarScrollBehavior;", "state", "Landroidx/compose/material3/TopAppBarState;", "canScroll", "Lkotlin/Function0;", "", "snapAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "flingAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "(Landroidx/compose/material3/TopAppBarState;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/TopAppBarScrollBehavior;", "exitUntilCollapsedScrollBehavior", "largeTopAppBarColors", "largeTopAppBarColors-zjMxDiM", "mediumTopAppBarColors", "mediumTopAppBarColors-zjMxDiM", "pinnedScrollBehavior", "(Landroidx/compose/material3/TopAppBarState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/TopAppBarScrollBehavior;", "topAppBarColors", "topAppBarColors-zjMxDiM", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TopAppBarDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.TopAppBarDefaults INSTANCE = null;
    private static final float LargeAppBarCollapsedHeight = 0.0f;
    private static final float LargeAppBarExpandedHeight = 0.0f;
    private static final float MediumAppBarCollapsedHeight = 0.0f;
    private static final float MediumAppBarExpandedHeight = 0.0f;
    private static final float TopAppBarExpandedHeight = 0.0f;

    static {
            androidx.compose.material3.TopAppBarDefaults r0 = new androidx.compose.material3.TopAppBarDefaults
            r0.<init>()
            androidx.compose.material3.TopAppBarDefaults.INSTANCE = r0
            androidx.compose.material3.tokens.TopAppBarSmallTokens r0 = androidx.compose.material3.tokens.TopAppBarSmallTokens.INSTANCE
            float r0 = r0.m3247getContainerHeightD9Ej5fM()
            androidx.compose.material3.TopAppBarDefaults.TopAppBarExpandedHeight = r0
            androidx.compose.material3.tokens.TopAppBarSmallTokens r0 = androidx.compose.material3.tokens.TopAppBarSmallTokens.INSTANCE
            float r0 = r0.m3247getContainerHeightD9Ej5fM()
            androidx.compose.material3.TopAppBarDefaults.MediumAppBarCollapsedHeight = r0
            androidx.compose.material3.tokens.TopAppBarMediumTokens r0 = androidx.compose.material3.tokens.TopAppBarMediumTokens.INSTANCE
            float r0 = r0.m3237getContainerHeightD9Ej5fM()
            androidx.compose.material3.TopAppBarDefaults.MediumAppBarExpandedHeight = r0
            androidx.compose.material3.tokens.TopAppBarSmallTokens r0 = androidx.compose.material3.tokens.TopAppBarSmallTokens.INSTANCE
            float r0 = r0.m3247getContainerHeightD9Ej5fM()
            androidx.compose.material3.TopAppBarDefaults.LargeAppBarCollapsedHeight = r0
            androidx.compose.material3.tokens.TopAppBarLargeTokens r0 = androidx.compose.material3.tokens.TopAppBarLargeTokens.INSTANCE
            float r0 = r0.m3233getContainerHeightD9Ej5fM()
            androidx.compose.material3.TopAppBarDefaults.LargeAppBarExpandedHeight = r0
            return
    }

    private TopAppBarDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.material3.TopAppBarColors centerAlignedTopAppBarColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(centerAlignedTopAppBarColors)1035@49843L11:AppBar.kt#uh7d8r"
            r1 = 513940029(0x1ea21a3d, float:1.7163269E-20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.TopAppBarDefaults.centerAlignedTopAppBarColors (AppBar.kt:1035)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.TopAppBarColors r5 = r3.getDefaultCenterAlignedTopAppBarColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: centerAlignedTopAppBarColors-zjMxDiM  reason: not valid java name */
    public final androidx.compose.material3.TopAppBarColors m2536centerAlignedTopAppBarColorszjMxDiM(long r17, long r19, long r21, long r23, long r25, androidx.compose.runtime.Composer r27, int r28, int r29) {
            r16 = this;
            r0 = r27
            java.lang.String r1 = "C(centerAlignedTopAppBarColors)P(1:c#ui.graphics.Color,3:c#ui.graphics.Color,2:c#ui.graphics.Color,4:c#ui.graphics.Color,0:c#ui.graphics.Color)1056@50929L11:AppBar.kt#uh7d8r"
            r2 = 1896017784(0x7102ef78, float:6.483608E29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r29 & 1
            if (r1 == 0) goto L16
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r6 = r3
            goto L18
        L16:
            r6 = r17
        L18:
            r1 = r29 & 2
            if (r1 == 0) goto L24
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r8 = r3
            goto L26
        L24:
            r8 = r19
        L26:
            r1 = r29 & 4
            if (r1 == 0) goto L32
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r10 = r3
            goto L34
        L32:
            r10 = r21
        L34:
            r1 = r29 & 8
            if (r1 == 0) goto L40
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r12 = r3
            goto L42
        L40:
            r12 = r23
        L42:
            r1 = r29 & 16
            if (r1 == 0) goto L4e
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r14 = r3
            goto L50
        L4e:
            r14 = r25
        L50:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L5e
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.TopAppBarDefaults.centerAlignedTopAppBarColors (AppBar.kt:1056)"
            r4 = r28
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L5e:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r16
            androidx.compose.material3.TopAppBarColors r5 = r2.getDefaultCenterAlignedTopAppBarColors$material3_release(r1)
            androidx.compose.material3.TopAppBarColors r1 = r5.m2530copyt635Npw(r6, r8, r10, r12, r14)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L78
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L78:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r27)
            return r1
    }

    public final androidx.compose.material3.TopAppBarScrollBehavior enterAlwaysScrollBehavior(androidx.compose.material3.TopAppBarState r9, kotlin.jvm.functions.Function0<java.lang.Boolean> r10, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r11, androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            r8 = this;
            java.lang.String r0 = "C(enterAlwaysScrollBehavior)P(3!1,2)1214@58881L24,1217@59107L26:AppBar.kt#uh7d8r"
            r1 = 959086674(0x392a8052, float:1.6260266E-4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            r0 = r15 & 1
            if (r0 == 0) goto L16
            r6 = 0
            r7 = 7
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = r13
            androidx.compose.material3.TopAppBarState r9 = androidx.compose.material3.AppBarKt.rememberTopAppBarState(r2, r3, r4, r5, r6, r7)
        L16:
            r0 = r15 & 2
            if (r0 == 0) goto L1e
            androidx.compose.material3.TopAppBarDefaults$enterAlwaysScrollBehavior$1 r10 = androidx.compose.material3.TopAppBarDefaults$enterAlwaysScrollBehavior$1.INSTANCE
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
            java.lang.String r0 = "androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior (AppBar.kt:1219)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r15, r0)
        L42:
            androidx.compose.material3.EnterAlwaysScrollBehavior r14 = new androidx.compose.material3.EnterAlwaysScrollBehavior
            r14.<init>(r9, r11, r12, r10)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L50
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L50:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.material3.TopAppBarScrollBehavior r14 = (androidx.compose.material3.TopAppBarScrollBehavior) r14
            return r14
    }

    public final androidx.compose.material3.TopAppBarScrollBehavior exitUntilCollapsedScrollBehavior(androidx.compose.material3.TopAppBarState r9, kotlin.jvm.functions.Function0<java.lang.Boolean> r10, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r11, androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            r8 = this;
            java.lang.String r0 = "C(exitUntilCollapsedScrollBehavior)P(3!1,2)1247@60644L24,1250@60870L26:AppBar.kt#uh7d8r"
            r1 = -1757023234(0xffffffff9745f3fe, float:-6.3962095E-25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            r0 = r15 & 1
            if (r0 == 0) goto L16
            r6 = 0
            r7 = 7
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = r13
            androidx.compose.material3.TopAppBarState r9 = androidx.compose.material3.AppBarKt.rememberTopAppBarState(r2, r3, r4, r5, r6, r7)
        L16:
            r0 = r15 & 2
            if (r0 == 0) goto L1e
            androidx.compose.material3.TopAppBarDefaults$exitUntilCollapsedScrollBehavior$1 r10 = androidx.compose.material3.TopAppBarDefaults$exitUntilCollapsedScrollBehavior$1.INSTANCE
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
            java.lang.String r0 = "androidx.compose.material3.TopAppBarDefaults.exitUntilCollapsedScrollBehavior (AppBar.kt:1252)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r15, r0)
        L42:
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r14 = new androidx.compose.material3.ExitUntilCollapsedScrollBehavior
            r14.<init>(r9, r11, r12, r10)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L50
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L50:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.material3.TopAppBarScrollBehavior r14 = (androidx.compose.material3.TopAppBarScrollBehavior) r14
            return r14
    }

    public final androidx.compose.material3.TopAppBarColors getDefaultCenterAlignedTopAppBarColors$material3_release(androidx.compose.material3.ColorScheme r14) {
            r13 = this;
            androidx.compose.material3.TopAppBarColors r0 = r14.getDefaultCenterAlignedTopAppBarColorsCached$material3_release()
            if (r0 != 0) goto L42
            androidx.compose.material3.TopAppBarColors r0 = new androidx.compose.material3.TopAppBarColors
            androidx.compose.material3.tokens.TopAppBarSmallCenteredTokens r1 = androidx.compose.material3.tokens.TopAppBarSmallCenteredTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getContainerColor()
            long r2 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            androidx.compose.material3.tokens.TopAppBarSmallCenteredTokens r1 = androidx.compose.material3.tokens.TopAppBarSmallCenteredTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getOnScrollContainerColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            androidx.compose.material3.tokens.TopAppBarSmallCenteredTokens r1 = androidx.compose.material3.tokens.TopAppBarSmallCenteredTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getLeadingIconColor()
            long r6 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            androidx.compose.material3.tokens.TopAppBarSmallCenteredTokens r1 = androidx.compose.material3.tokens.TopAppBarSmallCenteredTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getHeadlineColor()
            long r8 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            androidx.compose.material3.tokens.TopAppBarSmallCenteredTokens r1 = androidx.compose.material3.tokens.TopAppBarSmallCenteredTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getTrailingIconColor()
            long r10 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            r12 = 0
            r1 = r0
            r1.<init>(r2, r4, r6, r8, r10, r12)
            r14.setDefaultCenterAlignedTopAppBarColorsCached$material3_release(r0)
        L42:
            return r0
    }

    public final androidx.compose.material3.TopAppBarColors getDefaultLargeTopAppBarColors$material3_release(androidx.compose.material3.ColorScheme r14) {
            r13 = this;
            androidx.compose.material3.TopAppBarColors r0 = r14.getDefaultLargeTopAppBarColorsCached$material3_release()
            if (r0 != 0) goto L42
            androidx.compose.material3.TopAppBarColors r0 = new androidx.compose.material3.TopAppBarColors
            androidx.compose.material3.tokens.TopAppBarLargeTokens r1 = androidx.compose.material3.tokens.TopAppBarLargeTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getContainerColor()
            long r2 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            androidx.compose.material3.tokens.TopAppBarSmallTokens r1 = androidx.compose.material3.tokens.TopAppBarSmallTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getOnScrollContainerColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            androidx.compose.material3.tokens.TopAppBarLargeTokens r1 = androidx.compose.material3.tokens.TopAppBarLargeTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getLeadingIconColor()
            long r6 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            androidx.compose.material3.tokens.TopAppBarLargeTokens r1 = androidx.compose.material3.tokens.TopAppBarLargeTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getHeadlineColor()
            long r8 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            androidx.compose.material3.tokens.TopAppBarLargeTokens r1 = androidx.compose.material3.tokens.TopAppBarLargeTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getTrailingIconColor()
            long r10 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            r12 = 0
            r1 = r0
            r1.<init>(r2, r4, r6, r8, r10, r12)
            r14.setDefaultLargeTopAppBarColorsCached$material3_release(r0)
        L42:
            return r0
    }

    public final androidx.compose.material3.TopAppBarColors getDefaultMediumTopAppBarColors$material3_release(androidx.compose.material3.ColorScheme r14) {
            r13 = this;
            androidx.compose.material3.TopAppBarColors r0 = r14.getDefaultMediumTopAppBarColorsCached$material3_release()
            if (r0 != 0) goto L42
            androidx.compose.material3.TopAppBarColors r0 = new androidx.compose.material3.TopAppBarColors
            androidx.compose.material3.tokens.TopAppBarMediumTokens r1 = androidx.compose.material3.tokens.TopAppBarMediumTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getContainerColor()
            long r2 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            androidx.compose.material3.tokens.TopAppBarSmallTokens r1 = androidx.compose.material3.tokens.TopAppBarSmallTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getOnScrollContainerColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            androidx.compose.material3.tokens.TopAppBarMediumTokens r1 = androidx.compose.material3.tokens.TopAppBarMediumTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getLeadingIconColor()
            long r6 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            androidx.compose.material3.tokens.TopAppBarMediumTokens r1 = androidx.compose.material3.tokens.TopAppBarMediumTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getHeadlineColor()
            long r8 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            androidx.compose.material3.tokens.TopAppBarMediumTokens r1 = androidx.compose.material3.tokens.TopAppBarMediumTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getTrailingIconColor()
            long r10 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            r12 = 0
            r1 = r0
            r1.<init>(r2, r4, r6, r8, r10, r12)
            r14.setDefaultMediumTopAppBarColorsCached$material3_release(r0)
        L42:
            return r0
    }

    public final androidx.compose.material3.TopAppBarColors getDefaultTopAppBarColors$material3_release(androidx.compose.material3.ColorScheme r14) {
            r13 = this;
            androidx.compose.material3.TopAppBarColors r0 = r14.getDefaultTopAppBarColorsCached$material3_release()
            if (r0 != 0) goto L42
            androidx.compose.material3.TopAppBarColors r0 = new androidx.compose.material3.TopAppBarColors
            androidx.compose.material3.tokens.TopAppBarSmallTokens r1 = androidx.compose.material3.tokens.TopAppBarSmallTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getContainerColor()
            long r2 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            androidx.compose.material3.tokens.TopAppBarSmallTokens r1 = androidx.compose.material3.tokens.TopAppBarSmallTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getOnScrollContainerColor()
            long r4 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            androidx.compose.material3.tokens.TopAppBarSmallTokens r1 = androidx.compose.material3.tokens.TopAppBarSmallTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getLeadingIconColor()
            long r6 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            androidx.compose.material3.tokens.TopAppBarSmallTokens r1 = androidx.compose.material3.tokens.TopAppBarSmallTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getHeadlineColor()
            long r8 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            androidx.compose.material3.tokens.TopAppBarSmallTokens r1 = androidx.compose.material3.tokens.TopAppBarSmallTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getTrailingIconColor()
            long r10 = androidx.compose.material3.ColorSchemeKt.fromToken(r14, r1)
            r12 = 0
            r1 = r0
            r1.<init>(r2, r4, r6, r8, r10, r12)
            r14.setDefaultTopAppBarColorsCached$material3_release(r0)
        L42:
            return r0
    }

    /* renamed from: getLargeAppBarCollapsedHeight-D9Ej5fM  reason: not valid java name */
    public final float m2537getLargeAppBarCollapsedHeightD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.TopAppBarDefaults.LargeAppBarCollapsedHeight
            return r0
    }

    /* renamed from: getLargeAppBarExpandedHeight-D9Ej5fM  reason: not valid java name */
    public final float m2538getLargeAppBarExpandedHeightD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.TopAppBarDefaults.LargeAppBarExpandedHeight
            return r0
    }

    /* renamed from: getMediumAppBarCollapsedHeight-D9Ej5fM  reason: not valid java name */
    public final float m2539getMediumAppBarCollapsedHeightD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.TopAppBarDefaults.MediumAppBarCollapsedHeight
            return r0
    }

    /* renamed from: getMediumAppBarExpandedHeight-D9Ej5fM  reason: not valid java name */
    public final float m2540getMediumAppBarExpandedHeightD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.TopAppBarDefaults.MediumAppBarExpandedHeight
            return r0
    }

    /* renamed from: getTopAppBarExpandedHeight-D9Ej5fM  reason: not valid java name */
    public final float m2541getTopAppBarExpandedHeightD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.TopAppBarDefaults.TopAppBarExpandedHeight
            return r0
    }

    public final androidx.compose.foundation.layout.WindowInsets getWindowInsets(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C1025@49443L29:AppBar.kt#uh7d8r"
            r1 = 2143182847(0x7fbe5fff, float:NaN)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.TopAppBarDefaults.<get-windowInsets> (AppBar.kt:1025)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.foundation.layout.WindowInsets$Companion r5 = androidx.compose.foundation.layout.WindowInsets.Companion
            r0 = 6
            androidx.compose.foundation.layout.WindowInsets r5 = androidx.compose.material3.internal.SystemBarsDefaultInsets_androidKt.getSystemBarsForVisualComponents(r5, r4, r0)
            androidx.compose.foundation.layout.WindowInsetsSides$Companion r0 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
            int r0 = r0.m774getHorizontalJoeWqyM()
            androidx.compose.foundation.layout.WindowInsetsSides$Companion r1 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
            int r1 = r1.m778getTopJoeWqyM()
            int r0 = androidx.compose.foundation.layout.WindowInsetsSides.m764plusgK_yJZ4(r0, r1)
            androidx.compose.foundation.layout.WindowInsets r5 = androidx.compose.foundation.layout.WindowInsetsKt.m752onlybOOhFvg(r5, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L38
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L38:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    public final androidx.compose.material3.TopAppBarColors largeTopAppBarColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(largeTopAppBarColors)1135@54826L11:AppBar.kt#uh7d8r"
            r1 = 1744932393(0x68018e29, float:2.4472307E24)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.TopAppBarDefaults.largeTopAppBarColors (AppBar.kt:1135)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.TopAppBarColors r5 = r3.getDefaultLargeTopAppBarColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: largeTopAppBarColors-zjMxDiM  reason: not valid java name */
    public final androidx.compose.material3.TopAppBarColors m2542largeTopAppBarColorszjMxDiM(long r17, long r19, long r21, long r23, long r25, androidx.compose.runtime.Composer r27, int r28, int r29) {
            r16 = this;
            r0 = r27
            java.lang.String r1 = "C(largeTopAppBarColors)P(1:c#ui.graphics.Color,3:c#ui.graphics.Color,2:c#ui.graphics.Color,4:c#ui.graphics.Color,0:c#ui.graphics.Color)1157@55926L11:AppBar.kt#uh7d8r"
            r2 = -1471507700(0xffffffffa84a930c, float:-1.1245138E-14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r29 & 1
            if (r1 == 0) goto L16
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r6 = r3
            goto L18
        L16:
            r6 = r17
        L18:
            r1 = r29 & 2
            if (r1 == 0) goto L24
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r8 = r3
            goto L26
        L24:
            r8 = r19
        L26:
            r1 = r29 & 4
            if (r1 == 0) goto L32
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r10 = r3
            goto L34
        L32:
            r10 = r21
        L34:
            r1 = r29 & 8
            if (r1 == 0) goto L40
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r12 = r3
            goto L42
        L40:
            r12 = r23
        L42:
            r1 = r29 & 16
            if (r1 == 0) goto L4e
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r14 = r3
            goto L50
        L4e:
            r14 = r25
        L50:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L5e
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.TopAppBarDefaults.largeTopAppBarColors (AppBar.kt:1157)"
            r4 = r28
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L5e:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r16
            androidx.compose.material3.TopAppBarColors r5 = r2.getDefaultLargeTopAppBarColors$material3_release(r1)
            androidx.compose.material3.TopAppBarColors r1 = r5.m2530copyt635Npw(r6, r8, r10, r12, r14)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L78
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L78:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r27)
            return r1
    }

    public final androidx.compose.material3.TopAppBarColors mediumTopAppBarColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(mediumTopAppBarColors)1085@52373L11:AppBar.kt#uh7d8r"
            r1 = 1268886463(0x4ba1abbf, float:2.1190526E7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.TopAppBarDefaults.mediumTopAppBarColors (AppBar.kt:1085)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.TopAppBarColors r5 = r3.getDefaultMediumTopAppBarColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: mediumTopAppBarColors-zjMxDiM  reason: not valid java name */
    public final androidx.compose.material3.TopAppBarColors m2543mediumTopAppBarColorszjMxDiM(long r17, long r19, long r21, long r23, long r25, androidx.compose.runtime.Composer r27, int r28, int r29) {
            r16 = this;
            r0 = r27
            java.lang.String r1 = "C(mediumTopAppBarColors)P(1:c#ui.graphics.Color,3:c#ui.graphics.Color,2:c#ui.graphics.Color,4:c#ui.graphics.Color,0:c#ui.graphics.Color)1107@53476L11:AppBar.kt#uh7d8r"
            r2 = -582474442(0xffffffffdd482536, float:-9.0137455E17)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r29 & 1
            if (r1 == 0) goto L16
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r6 = r3
            goto L18
        L16:
            r6 = r17
        L18:
            r1 = r29 & 2
            if (r1 == 0) goto L24
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r8 = r3
            goto L26
        L24:
            r8 = r19
        L26:
            r1 = r29 & 4
            if (r1 == 0) goto L32
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r10 = r3
            goto L34
        L32:
            r10 = r21
        L34:
            r1 = r29 & 8
            if (r1 == 0) goto L40
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r12 = r3
            goto L42
        L40:
            r12 = r23
        L42:
            r1 = r29 & 16
            if (r1 == 0) goto L4e
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r14 = r3
            goto L50
        L4e:
            r14 = r25
        L50:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L5e
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.TopAppBarDefaults.mediumTopAppBarColors (AppBar.kt:1107)"
            r4 = r28
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L5e:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r16
            androidx.compose.material3.TopAppBarColors r5 = r2.getDefaultMediumTopAppBarColors$material3_release(r1)
            androidx.compose.material3.TopAppBarColors r1 = r5.m2530copyt635Npw(r6, r8, r10, r12, r14)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L78
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L78:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r27)
            return r1
    }

    public final androidx.compose.material3.TopAppBarScrollBehavior pinnedScrollBehavior(androidx.compose.material3.TopAppBarState r9, kotlin.jvm.functions.Function0<java.lang.Boolean> r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
            r8 = this;
            java.lang.String r0 = "C(pinnedScrollBehavior)P(1)1192@57597L24:AppBar.kt#uh7d8r"
            r1 = 286497075(0x11139933, float:1.1643463E-28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r0)
            r0 = r13 & 1
            if (r0 == 0) goto L16
            r6 = 0
            r7 = 7
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = r11
            androidx.compose.material3.TopAppBarState r9 = androidx.compose.material3.AppBarKt.rememberTopAppBarState(r2, r3, r4, r5, r6, r7)
        L16:
            r13 = r13 & 2
            if (r13 == 0) goto L1e
            androidx.compose.material3.TopAppBarDefaults$pinnedScrollBehavior$1 r10 = androidx.compose.material3.TopAppBarDefaults$pinnedScrollBehavior$1.INSTANCE
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
        L1e:
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L2a
            r13 = -1
            java.lang.String r0 = "androidx.compose.material3.TopAppBarDefaults.pinnedScrollBehavior (AppBar.kt:1194)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r12, r13, r0)
        L2a:
            androidx.compose.material3.PinnedScrollBehavior r12 = new androidx.compose.material3.PinnedScrollBehavior
            r12.<init>(r9, r10)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L38
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L38:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.material3.TopAppBarScrollBehavior r12 = (androidx.compose.material3.TopAppBarScrollBehavior) r12
            return r12
    }

    public final androidx.compose.material3.TopAppBarColors topAppBarColors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(topAppBarColors)977@47193L11:AppBar.kt#uh7d8r"
            r1 = -1388520854(0xffffffffad3cda6a, float:-1.073506E-11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:977)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.TopAppBarColors r5 = r3.getDefaultTopAppBarColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: topAppBarColors-zjMxDiM  reason: not valid java name */
    public final androidx.compose.material3.TopAppBarColors m2544topAppBarColorszjMxDiM(long r17, long r19, long r21, long r23, long r25, androidx.compose.runtime.Composer r27, int r28, int r29) {
            r16 = this;
            r0 = r27
            java.lang.String r1 = "C(topAppBarColors)P(1:c#ui.graphics.Color,3:c#ui.graphics.Color,2:c#ui.graphics.Color,4:c#ui.graphics.Color,0:c#ui.graphics.Color)998@48245L11:AppBar.kt#uh7d8r"
            r2 = 2142919275(0x7fba5a6b, float:NaN)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r29 & 1
            if (r1 == 0) goto L16
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r6 = r3
            goto L18
        L16:
            r6 = r17
        L18:
            r1 = r29 & 2
            if (r1 == 0) goto L24
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r8 = r3
            goto L26
        L24:
            r8 = r19
        L26:
            r1 = r29 & 4
            if (r1 == 0) goto L32
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r10 = r3
            goto L34
        L32:
            r10 = r21
        L34:
            r1 = r29 & 8
            if (r1 == 0) goto L40
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r12 = r3
            goto L42
        L40:
            r12 = r23
        L42:
            r1 = r29 & 16
            if (r1 == 0) goto L4e
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r14 = r3
            goto L50
        L4e:
            r14 = r25
        L50:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L5e
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:998)"
            r4 = r28
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r1, r3)
        L5e:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r16
            androidx.compose.material3.TopAppBarColors r5 = r2.getDefaultTopAppBarColors$material3_release(r1)
            androidx.compose.material3.TopAppBarColors r1 = r5.m2530copyt635Npw(r6, r8, r10, r12, r14)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L78
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L78:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r27)
            return r1
    }
}
