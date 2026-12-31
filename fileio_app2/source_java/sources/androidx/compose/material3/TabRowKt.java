package androidx.compose.material3;
/* compiled from: TabRow.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u001a\u0094\u0001\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00012\u001e\b\u0002\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u00172\u0013\b\u0002\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u00162\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0080\u0001\u0010\u001d\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u001e\b\u0002\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u00172\u0013\b\u0002\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u00162\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u009a\u0001\u0010 \u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00012.\b\u0002\u0010\u0013\u001a(\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\"0!¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0002\b\u00162\u0013\b\u0002\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u00162\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a\u0086\u0001\u0010(\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u00172\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u00162\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u0016H\u0003ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a \u0001\u0010+\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2,\u0010\u0013\u001a(\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\"0!¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0002\b\u00162\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00012\u0013\b\u0002\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u00162\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u00162\u0006\u0010\r\u001a\u00020\u000eH\u0003ø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001a\u0094\u0001\u0010.\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00012\u001e\b\u0002\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u00172\u0013\b\u0002\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u00162\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b/\u0010\u001c\u001a\u0080\u0001\u00100\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u001e\b\u0002\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u00172\u0013\b\u0002\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u00162\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b1\u0010\u001f\u001a\u0090\u0001\u00102\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102.\b\u0002\u0010\u0013\u001a(\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\"0!¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0002\b\u00162\u0013\b\u0002\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u00162\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b3\u0010\u001f\u001an\u00104\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u00172\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u00162\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u0016H\u0003ø\u0001\u0000¢\u0006\u0004\b5\u00106\u001a~\u00107\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102,\u0010\u0013\u001a(\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\"0!¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\b0\u0014¢\u0006\u0002\b\u00162\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u00162\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\b0\u0019¢\u0006\u0002\b\u0016H\u0003ø\u0001\u0000¢\u0006\u0004\b8\u00106\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00069"}, d2 = {"ScrollableTabRowMinimumTabWidth", "Landroidx/compose/ui/unit/Dp;", "F", "ScrollableTabRowScrollSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "TabRowIndicatorSpec", "PrimaryScrollableTabRow", "", "selectedTabIndex", "", "modifier", "Landroidx/compose/ui/Modifier;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "edgePadding", "indicator", "Lkotlin/Function1;", "Landroidx/compose/material3/TabIndicatorScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "divider", "Lkotlin/Function0;", "tabs", "PrimaryScrollableTabRow-qhFBPw4", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "PrimaryTabRow", "PrimaryTabRow-pAZo6Ak", "(ILandroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ScrollableTabRow", "", "Landroidx/compose/material3/TabPosition;", "Lkotlin/ParameterName;", "name", "tabPositions", "ScrollableTabRow-sKfQg0A", "(ILandroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ScrollableTabRowImpl", "ScrollableTabRowImpl-sKfQg0A", "(ILandroidx/compose/ui/Modifier;JJFLandroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "ScrollableTabRowWithSubcomposeImpl", "ScrollableTabRowWithSubcomposeImpl-qhFBPw4", "(ILkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/Composer;II)V", "SecondaryScrollableTabRow", "SecondaryScrollableTabRow-qhFBPw4", "SecondaryTabRow", "SecondaryTabRow-pAZo6Ak", "TabRow", "TabRow-pAZo6Ak", "TabRowImpl", "TabRowImpl-DTcfvLk", "(Landroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "TabRowWithSubcomposeImpl", "TabRowWithSubcomposeImpl-DTcfvLk", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TabRowKt {
    private static final float ScrollableTabRowMinimumTabWidth = 0.0f;
    private static final androidx.compose.animation.core.AnimationSpec<java.lang.Float> ScrollableTabRowScrollSpec = null;
    private static final androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.unit.Dp> TabRowIndicatorSpec = null;

    static {
            r0 = 90
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TabRowKt.ScrollableTabRowMinimumTabWidth = r0
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingKt.getFastOutSlowInEasing()
            r1 = 250(0xfa, float:3.5E-43)
            r2 = 0
            r3 = 2
            r4 = 0
            androidx.compose.animation.core.TweenSpec r0 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r1, r2, r0, r3, r4)
            androidx.compose.animation.core.AnimationSpec r0 = (androidx.compose.animation.core.AnimationSpec) r0
            androidx.compose.material3.TabRowKt.ScrollableTabRowScrollSpec = r0
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingKt.getFastOutSlowInEasing()
            androidx.compose.animation.core.TweenSpec r0 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r1, r2, r0, r3, r4)
            androidx.compose.animation.core.AnimationSpec r0 = (androidx.compose.animation.core.AnimationSpec) r0
            androidx.compose.material3.TabRowKt.TabRowIndicatorSpec = r0
            return
    }

    /* renamed from: PrimaryScrollableTabRow-qhFBPw4  reason: not valid java name */
    public static final void m2271PrimaryScrollableTabRowqhFBPw4(int r27, androidx.compose.ui.Modifier r28, androidx.compose.foundation.ScrollState r29, long r30, long r32, float r34, kotlin.jvm.functions.Function3<? super androidx.compose.material3.TabIndicatorScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r35, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r36, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r37, androidx.compose.runtime.Composer r38, int r39, int r40) {
            r13 = r27
            r14 = r39
            r15 = r40
            r0 = -1763241113(0xffffffff96e71367, float:-3.7332307E-25)
            r1 = r38
            androidx.compose.runtime.Composer r12 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(PrimaryScrollableTabRow)P(7,5,6,0:c#ui.graphics.Color,1:c#ui.graphics.Color,3:c#ui.unit.Dp,4)357@18289L21,358@18355L21,359@18419L19,362@18589L198,371@18905L328:TabRow.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r15 & 1
            if (r1 == 0) goto L1b
            r1 = r14 | 6
            goto L2b
        L1b:
            r1 = r14 & 6
            if (r1 != 0) goto L2a
            boolean r1 = r12.changed(r13)
            if (r1 == 0) goto L27
            r1 = 4
            goto L28
        L27:
            r1 = 2
        L28:
            r1 = r1 | r14
            goto L2b
        L2a:
            r1 = r14
        L2b:
            r2 = r15 & 2
            if (r2 == 0) goto L32
            r1 = r1 | 48
            goto L45
        L32:
            r3 = r14 & 48
            if (r3 != 0) goto L45
            r3 = r28
            boolean r4 = r12.changed(r3)
            if (r4 == 0) goto L41
            r4 = 32
            goto L43
        L41:
            r4 = 16
        L43:
            r1 = r1 | r4
            goto L47
        L45:
            r3 = r28
        L47:
            r4 = r14 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L60
            r4 = r15 & 4
            if (r4 != 0) goto L5a
            r4 = r29
            boolean r5 = r12.changed(r4)
            if (r5 == 0) goto L5c
            r5 = 256(0x100, float:3.59E-43)
            goto L5e
        L5a:
            r4 = r29
        L5c:
            r5 = 128(0x80, float:1.8E-43)
        L5e:
            r1 = r1 | r5
            goto L62
        L60:
            r4 = r29
        L62:
            r5 = r14 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L7b
            r5 = r15 & 8
            if (r5 != 0) goto L75
            r5 = r30
            boolean r7 = r12.changed(r5)
            if (r7 == 0) goto L77
            r7 = 2048(0x800, float:2.87E-42)
            goto L79
        L75:
            r5 = r30
        L77:
            r7 = 1024(0x400, float:1.435E-42)
        L79:
            r1 = r1 | r7
            goto L7d
        L7b:
            r5 = r30
        L7d:
            r7 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L96
            r7 = r15 & 16
            if (r7 != 0) goto L90
            r7 = r32
            boolean r9 = r12.changed(r7)
            if (r9 == 0) goto L92
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L94
        L90:
            r7 = r32
        L92:
            r9 = 8192(0x2000, float:1.148E-41)
        L94:
            r1 = r1 | r9
            goto L98
        L96:
            r7 = r32
        L98:
            r9 = r15 & 32
            r10 = 196608(0x30000, float:2.75506E-40)
            if (r9 == 0) goto La0
            r1 = r1 | r10
            goto Lb2
        La0:
            r10 = r10 & r14
            if (r10 != 0) goto Lb2
            r10 = r34
            boolean r11 = r12.changed(r10)
            if (r11 == 0) goto Lae
            r11 = 131072(0x20000, float:1.83671E-40)
            goto Lb0
        Lae:
            r11 = 65536(0x10000, float:9.1835E-41)
        Lb0:
            r1 = r1 | r11
            goto Lb4
        Lb2:
            r10 = r34
        Lb4:
            r11 = r15 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r11 == 0) goto Lbf
            r1 = r1 | r16
            r0 = r35
            goto Ld2
        Lbf:
            r16 = r14 & r16
            r0 = r35
            if (r16 != 0) goto Ld2
            boolean r17 = r12.changedInstance(r0)
            if (r17 == 0) goto Lce
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld0
        Lce:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld0:
            r1 = r1 | r17
        Ld2:
            r0 = r15 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Ldd
            r1 = r1 | r17
            r3 = r36
            goto Lf0
        Ldd:
            r17 = r14 & r17
            r3 = r36
            if (r17 != 0) goto Lf0
            boolean r17 = r12.changedInstance(r3)
            if (r17 == 0) goto Lec
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lee
        Lec:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lee:
            r1 = r1 | r17
        Lf0:
            r3 = r15 & 256(0x100, float:3.59E-43)
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            if (r3 == 0) goto Lf9
            r1 = r1 | r17
            goto L10d
        Lf9:
            r3 = r14 & r17
            if (r3 != 0) goto L10d
            r3 = r37
            boolean r17 = r12.changedInstance(r3)
            if (r17 == 0) goto L108
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10a
        L108:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        L10a:
            r1 = r1 | r17
            goto L10f
        L10d:
            r3 = r37
        L10f:
            r17 = 38347923(0x2492493, float:1.4777644E-37)
            r3 = r1 & r17
            r4 = 38347922(0x2492492, float:1.4777643E-37)
            if (r3 != r4) goto L132
            boolean r3 = r12.getSkipping()
            if (r3 != 0) goto L120
            goto L132
        L120:
            r12.skipToGroupEnd()
            r2 = r28
            r3 = r29
            r9 = r35
            r4 = r5
            r6 = r7
            r8 = r10
            r26 = r12
            r10 = r36
            goto L23e
        L132:
            r12.startDefaults()
            r3 = r14 & 1
            r4 = -57345(0xffffffffffff1fff, float:NaN)
            if (r3 == 0) goto L167
            boolean r3 = r12.getDefaultsInvalid()
            if (r3 == 0) goto L143
            goto L167
        L143:
            r12.skipToGroupEnd()
            r0 = r15 & 4
            if (r0 == 0) goto L14c
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        L14c:
            r0 = r15 & 8
            if (r0 == 0) goto L152
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
        L152:
            r0 = r15 & 16
            if (r0 == 0) goto L157
            r1 = r1 & r4
        L157:
            r17 = r28
            r18 = r29
            r24 = r35
            r25 = r36
            r19 = r5
            r21 = r7
            r23 = r10
            goto L1d9
        L167:
            if (r2 == 0) goto L16e
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L170
        L16e:
            r2 = r28
        L170:
            r3 = r15 & 4
            r4 = 1
            if (r3 == 0) goto L17d
            r3 = 0
            androidx.compose.foundation.ScrollState r3 = androidx.compose.foundation.ScrollKt.rememberScrollState(r3, r12, r3, r4)
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L17f
        L17d:
            r3 = r29
        L17f:
            r17 = r15 & 8
            r4 = 6
            if (r17 == 0) goto L18c
            androidx.compose.material3.TabRowDefaults r5 = androidx.compose.material3.TabRowDefaults.INSTANCE
            long r5 = r5.getPrimaryContainerColor(r12, r4)
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
        L18c:
            r17 = r15 & 16
            if (r17 == 0) goto L19a
            androidx.compose.material3.TabRowDefaults r7 = androidx.compose.material3.TabRowDefaults.INSTANCE
            long r7 = r7.getPrimaryContentColor(r12, r4)
            r4 = -57345(0xffffffffffff1fff, float:NaN)
            r1 = r1 & r4
        L19a:
            if (r9 == 0) goto L1a3
            androidx.compose.material3.TabRowDefaults r4 = androidx.compose.material3.TabRowDefaults.INSTANCE
            float r4 = r4.m2269getScrollableTabRowEdgeStartPaddingD9Ej5fM()
            goto L1a4
        L1a3:
            r4 = r10
        L1a4:
            if (r11 == 0) goto L1ba
            androidx.compose.material3.TabRowKt$PrimaryScrollableTabRow$1 r9 = new androidx.compose.material3.TabRowKt$PrimaryScrollableTabRow$1
            r9.<init>(r13)
            r10 = 54
            r11 = 1601820568(0x5f79d798, float:1.8003025E19)
            r29 = r1
            r1 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r1, r9, r12, r10)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            goto L1be
        L1ba:
            r29 = r1
            r1 = r35
        L1be:
            if (r0 == 0) goto L1c9
            androidx.compose.material3.ComposableSingletons$TabRowKt r0 = androidx.compose.material3.ComposableSingletons$TabRowKt.INSTANCE
            kotlin.jvm.functions.Function2 r0 = r0.m1665getLambda4$material3_release()
            r25 = r0
            goto L1cb
        L1c9:
            r25 = r36
        L1cb:
            r24 = r1
            r17 = r2
            r18 = r3
            r23 = r4
            r19 = r5
            r21 = r7
            r1 = r29
        L1d9:
            r12.endDefaults()
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1eb
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.PrimaryScrollableTabRow (TabRow.kt:370)"
            r3 = -1763241113(0xffffffff96e71367, float:-3.7332307E-25)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r0, r2)
        L1eb:
            r0 = r1 & 126(0x7e, float:1.77E-43)
            int r2 = r1 >> 3
            r3 = r2 & 896(0x380, float:1.256E-42)
            r0 = r0 | r3
            r3 = r2 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r3
            r3 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r3
            r0 = r0 | r2
            int r2 = r1 << 9
            r3 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r3
            r0 = r0 | r2
            r2 = 3670016(0x380000, float:5.142788E-39)
            r2 = r2 & r1
            r0 = r0 | r2
            r2 = 29360128(0x1c00000, float:7.052966E-38)
            r2 = r2 & r1
            r0 = r0 | r2
            r2 = 234881024(0xe000000, float:1.5777218E-30)
            r1 = r1 & r2
            r16 = r0 | r1
            r0 = r27
            r1 = r17
            r2 = r19
            r4 = r21
            r6 = r23
            r7 = r18
            r8 = r24
            r9 = r25
            r10 = r37
            r11 = r12
            r26 = r12
            r12 = r16
            m2274ScrollableTabRowImplsKfQg0A(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L230
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L230:
            r2 = r17
            r3 = r18
            r4 = r19
            r6 = r21
            r8 = r23
            r9 = r24
            r10 = r25
        L23e:
            androidx.compose.runtime.ScopeUpdateScope r12 = r26.endRestartGroup()
            if (r12 == 0) goto L25c
            androidx.compose.material3.TabRowKt$PrimaryScrollableTabRow$2 r16 = new androidx.compose.material3.TabRowKt$PrimaryScrollableTabRow$2
            r0 = r16
            r1 = r27
            r11 = r37
            r13 = r12
            r12 = r39
            r14 = r13
            r13 = r40
            r0.<init>(r1, r2, r3, r4, r6, r8, r9, r10, r11, r12, r13)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r14.updateScope(r0)
        L25c:
            return
    }

    /* renamed from: PrimaryTabRow-pAZo6Ak  reason: not valid java name */
    public static final void m2272PrimaryTabRowpAZo6Ak(int r21, androidx.compose.ui.Modifier r22, long r23, long r25, kotlin.jvm.functions.Function3<? super androidx.compose.material3.TabIndicatorScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.Composer r30, int r31, int r32) {
            r1 = r21
            r10 = r31
            r0 = -1884787284(0xffffffff8fa86dac, float:-1.6608323E-29)
            r2 = r30
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(PrimaryTabRow)P(5,4,0:c#ui.graphics.Color,1:c#ui.graphics.Color,3)154@7555L21,155@7619L19,156@7698L189,165@8005L76:TabRow.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r32 & 1
            if (r3 == 0) goto L19
            r3 = r10 | 6
            goto L29
        L19:
            r3 = r10 & 6
            if (r3 != 0) goto L28
            boolean r3 = r2.changed(r1)
            if (r3 == 0) goto L25
            r3 = 4
            goto L26
        L25:
            r3 = 2
        L26:
            r3 = r3 | r10
            goto L29
        L28:
            r3 = r10
        L29:
            r4 = r32 & 2
            if (r4 == 0) goto L30
            r3 = r3 | 48
            goto L43
        L30:
            r5 = r10 & 48
            if (r5 != 0) goto L43
            r5 = r22
            boolean r6 = r2.changed(r5)
            if (r6 == 0) goto L3f
            r6 = 32
            goto L41
        L3f:
            r6 = 16
        L41:
            r3 = r3 | r6
            goto L45
        L43:
            r5 = r22
        L45:
            r6 = r10 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L5e
            r6 = r32 & 4
            if (r6 != 0) goto L58
            r6 = r23
            boolean r8 = r2.changed(r6)
            if (r8 == 0) goto L5a
            r8 = 256(0x100, float:3.59E-43)
            goto L5c
        L58:
            r6 = r23
        L5a:
            r8 = 128(0x80, float:1.8E-43)
        L5c:
            r3 = r3 | r8
            goto L60
        L5e:
            r6 = r23
        L60:
            r8 = r10 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L79
            r8 = r32 & 8
            if (r8 != 0) goto L73
            r8 = r25
            boolean r11 = r2.changed(r8)
            if (r11 == 0) goto L75
            r11 = 2048(0x800, float:2.87E-42)
            goto L77
        L73:
            r8 = r25
        L75:
            r11 = 1024(0x400, float:1.435E-42)
        L77:
            r3 = r3 | r11
            goto L7b
        L79:
            r8 = r25
        L7b:
            r11 = r32 & 16
            if (r11 == 0) goto L82
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L95
        L82:
            r12 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L95
            r12 = r27
            boolean r13 = r2.changedInstance(r12)
            if (r13 == 0) goto L91
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L93
        L91:
            r13 = 8192(0x2000, float:1.148E-41)
        L93:
            r3 = r3 | r13
            goto L97
        L95:
            r12 = r27
        L97:
            r13 = r32 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto L9f
            r3 = r3 | r14
            goto Lb1
        L9f:
            r14 = r14 & r10
            if (r14 != 0) goto Lb1
            r14 = r28
            boolean r15 = r2.changedInstance(r14)
            if (r15 == 0) goto Lad
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Laf
        Lad:
            r15 = 65536(0x10000, float:9.1835E-41)
        Laf:
            r3 = r3 | r15
            goto Lb3
        Lb1:
            r14 = r28
        Lb3:
            r15 = r32 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r15 == 0) goto Lbc
            r3 = r3 | r16
            goto Ld0
        Lbc:
            r15 = r10 & r16
            if (r15 != 0) goto Ld0
            r15 = r29
            boolean r16 = r2.changedInstance(r15)
            if (r16 == 0) goto Lcb
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lcd
        Lcb:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lcd:
            r3 = r3 | r16
            goto Ld2
        Ld0:
            r15 = r29
        Ld2:
            r16 = 599187(0x92493, float:8.3964E-40)
            r0 = r3 & r16
            r5 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r5) goto Lea
            boolean r0 = r2.getSkipping()
            if (r0 != 0) goto Le3
            goto Lea
        Le3:
            r2.skipToGroupEnd()
            r3 = r22
            goto L182
        Lea:
            r2.startDefaults()
            r0 = r10 & 1
            if (r0 == 0) goto L10d
            boolean r0 = r2.getDefaultsInvalid()
            if (r0 == 0) goto Lf8
            goto L10d
        Lf8:
            r2.skipToGroupEnd()
            r0 = r32 & 4
            if (r0 == 0) goto L101
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L101:
            r0 = r32 & 8
            if (r0 == 0) goto L107
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L107:
            r0 = r22
            r4 = r8
            r8 = r12
        L10b:
            r9 = r14
            goto L14e
        L10d:
            if (r4 == 0) goto L114
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L116
        L114:
            r0 = r22
        L116:
            r4 = r32 & 4
            r5 = 6
            if (r4 == 0) goto L123
            androidx.compose.material3.TabRowDefaults r4 = androidx.compose.material3.TabRowDefaults.INSTANCE
            long r6 = r4.getPrimaryContainerColor(r2, r5)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L123:
            r4 = r32 & 8
            if (r4 == 0) goto L130
            androidx.compose.material3.TabRowDefaults r4 = androidx.compose.material3.TabRowDefaults.INSTANCE
            long r4 = r4.getPrimaryContentColor(r2, r5)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            goto L131
        L130:
            r4 = r8
        L131:
            if (r11 == 0) goto L145
            androidx.compose.material3.TabRowKt$PrimaryTabRow$1 r8 = new androidx.compose.material3.TabRowKt$PrimaryTabRow$1
            r8.<init>(r1)
            r9 = 54
            r11 = -2021049253(0xffffffff87893c5b, float:-2.0648943E-34)
            r12 = 1
            androidx.compose.runtime.internal.ComposableLambda r8 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r12, r8, r2, r9)
            kotlin.jvm.functions.Function3 r8 = (kotlin.jvm.functions.Function3) r8
            goto L146
        L145:
            r8 = r12
        L146:
            if (r13 == 0) goto L10b
            androidx.compose.material3.ComposableSingletons$TabRowKt r9 = androidx.compose.material3.ComposableSingletons$TabRowKt.INSTANCE
            kotlin.jvm.functions.Function2 r9 = r9.m1662getLambda1$material3_release()
        L14e:
            r2.endDefaults()
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L160
            r11 = -1
            java.lang.String r12 = "androidx.compose.material3.PrimaryTabRow (TabRow.kt:164)"
            r13 = -1884787284(0xffffffff8fa86dac, float:-1.6608323E-29)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r3, r11, r12)
        L160:
            int r3 = r3 >> 3
            r11 = 524286(0x7fffe, float:7.34681E-40)
            r20 = r3 & r11
            r11 = r0
            r12 = r6
            r14 = r4
            r16 = r8
            r17 = r9
            r18 = r29
            r19 = r2
            m2279TabRowImplDTcfvLk(r11, r12, r14, r16, r17, r18, r19, r20)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L17e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L17e:
            r3 = r0
            r12 = r8
            r14 = r9
            r8 = r4
        L182:
            androidx.compose.runtime.ScopeUpdateScope r13 = r2.endRestartGroup()
            if (r13 == 0) goto L1a0
            androidx.compose.material3.TabRowKt$PrimaryTabRow$2 r15 = new androidx.compose.material3.TabRowKt$PrimaryTabRow$2
            r0 = r15
            r1 = r21
            r2 = r3
            r3 = r6
            r5 = r8
            r7 = r12
            r8 = r14
            r9 = r29
            r10 = r31
            r11 = r32
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            r13.updateScope(r15)
        L1a0:
            return
    }

    /* renamed from: ScrollableTabRow-sKfQg0A  reason: not valid java name */
    public static final void m2273ScrollableTabRowsKfQg0A(int r27, androidx.compose.ui.Modifier r28, long r29, long r31, float r33, kotlin.jvm.functions.Function3<? super java.util.List<androidx.compose.material3.TabPosition>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r34, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r35, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.runtime.Composer r37, int r38, int r39) {
            r14 = r27
            r15 = r38
            r13 = r39
            r0 = -497821003(0xffffffffe253dab5, float:-9.770056E20)
            r1 = r37
            androidx.compose.runtime.Composer r12 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(ScrollableTabRow)P(6,5,0:c#ui.graphics.Color,1:c#ui.graphics.Color,3:c#ui.unit.Dp,4)495@25349L21,496@25413L19,499@25596L164,516@26202L21,507@25878L351:TabRow.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r13 & 1
            if (r1 == 0) goto L1b
            r1 = r15 | 6
            goto L2b
        L1b:
            r1 = r15 & 6
            if (r1 != 0) goto L2a
            boolean r1 = r12.changed(r14)
            if (r1 == 0) goto L27
            r1 = 4
            goto L28
        L27:
            r1 = 2
        L28:
            r1 = r1 | r15
            goto L2b
        L2a:
            r1 = r15
        L2b:
            r2 = r13 & 2
            if (r2 == 0) goto L32
            r1 = r1 | 48
            goto L45
        L32:
            r3 = r15 & 48
            if (r3 != 0) goto L45
            r3 = r28
            boolean r4 = r12.changed(r3)
            if (r4 == 0) goto L41
            r4 = 32
            goto L43
        L41:
            r4 = 16
        L43:
            r1 = r1 | r4
            goto L47
        L45:
            r3 = r28
        L47:
            r4 = r15 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L60
            r4 = r13 & 4
            if (r4 != 0) goto L5a
            r4 = r29
            boolean r6 = r12.changed(r4)
            if (r6 == 0) goto L5c
            r6 = 256(0x100, float:3.59E-43)
            goto L5e
        L5a:
            r4 = r29
        L5c:
            r6 = 128(0x80, float:1.8E-43)
        L5e:
            r1 = r1 | r6
            goto L62
        L60:
            r4 = r29
        L62:
            r6 = r15 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L7b
            r6 = r13 & 8
            if (r6 != 0) goto L75
            r6 = r31
            boolean r8 = r12.changed(r6)
            if (r8 == 0) goto L77
            r8 = 2048(0x800, float:2.87E-42)
            goto L79
        L75:
            r6 = r31
        L77:
            r8 = 1024(0x400, float:1.435E-42)
        L79:
            r1 = r1 | r8
            goto L7d
        L7b:
            r6 = r31
        L7d:
            r8 = r13 & 16
            if (r8 == 0) goto L84
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L97
        L84:
            r9 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L97
            r9 = r33
            boolean r10 = r12.changed(r9)
            if (r10 == 0) goto L93
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L95
        L93:
            r10 = 8192(0x2000, float:1.148E-41)
        L95:
            r1 = r1 | r10
            goto L99
        L97:
            r9 = r33
        L99:
            r10 = r13 & 32
            r11 = 196608(0x30000, float:2.75506E-40)
            if (r10 == 0) goto La1
            r1 = r1 | r11
            goto Lb4
        La1:
            r11 = r11 & r15
            if (r11 != 0) goto Lb4
            r11 = r34
            boolean r16 = r12.changedInstance(r11)
            if (r16 == 0) goto Laf
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb1
        Laf:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb1:
            r1 = r1 | r16
            goto Lb6
        Lb4:
            r11 = r34
        Lb6:
            r16 = r13 & 64
            r17 = 1572864(0x180000, float:2.204052E-39)
            if (r16 == 0) goto Lc1
            r1 = r1 | r17
            r0 = r35
            goto Ld4
        Lc1:
            r17 = r15 & r17
            r0 = r35
            if (r17 != 0) goto Ld4
            boolean r18 = r12.changedInstance(r0)
            if (r18 == 0) goto Ld0
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto Ld2
        Ld0:
            r18 = 524288(0x80000, float:7.34684E-40)
        Ld2:
            r1 = r1 | r18
        Ld4:
            r0 = r13 & 128(0x80, float:1.8E-43)
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Ldd
            r1 = r1 | r18
            goto Lf1
        Ldd:
            r0 = r15 & r18
            if (r0 != 0) goto Lf1
            r0 = r36
            boolean r18 = r12.changedInstance(r0)
            if (r18 == 0) goto Lec
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lee
        Lec:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lee:
            r1 = r1 | r18
            goto Lf3
        Lf1:
            r0 = r36
        Lf3:
            r18 = 4793491(0x492493, float:6.717112E-39)
            r0 = r1 & r18
            r3 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r3) goto L113
            boolean r0 = r12.getSkipping()
            if (r0 != 0) goto L104
            goto L113
        L104:
            r12.skipToGroupEnd()
            r2 = r28
            r3 = r4
            r5 = r6
            r7 = r9
            r8 = r11
            r26 = r12
            r9 = r35
            goto L1f9
        L113:
            r12.startDefaults()
            r0 = r15 & 1
            if (r0 == 0) goto L13d
            boolean r0 = r12.getDefaultsInvalid()
            if (r0 == 0) goto L121
            goto L13d
        L121:
            r12.skipToGroupEnd()
            r0 = r13 & 4
            if (r0 == 0) goto L12a
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        L12a:
            r0 = r13 & 8
            if (r0 == 0) goto L130
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
        L130:
            r16 = r28
            r24 = r35
        L134:
            r18 = r4
            r20 = r6
            r22 = r9
            r23 = r11
            goto L18f
        L13d:
            if (r2 == 0) goto L144
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L146
        L144:
            r0 = r28
        L146:
            r2 = r13 & 4
            r3 = 6
            if (r2 == 0) goto L153
            androidx.compose.material3.TabRowDefaults r2 = androidx.compose.material3.TabRowDefaults.INSTANCE
            long r4 = r2.getPrimaryContainerColor(r12, r3)
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        L153:
            r2 = r13 & 8
            if (r2 == 0) goto L160
            androidx.compose.material3.TabRowDefaults r2 = androidx.compose.material3.TabRowDefaults.INSTANCE
            long r2 = r2.getPrimaryContentColor(r12, r3)
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
            r6 = r2
        L160:
            if (r8 == 0) goto L169
            androidx.compose.material3.TabRowDefaults r2 = androidx.compose.material3.TabRowDefaults.INSTANCE
            float r2 = r2.m2269getScrollableTabRowEdgeStartPaddingD9Ej5fM()
            r9 = r2
        L169:
            if (r10 == 0) goto L17d
            androidx.compose.material3.TabRowKt$ScrollableTabRow$1 r2 = new androidx.compose.material3.TabRowKt$ScrollableTabRow$1
            r2.<init>(r14)
            r3 = 54
            r8 = -913748678(0xffffffffc9894d3a, float:-1124775.2)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r8, r10, r2, r12, r3)
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            r11 = r2
        L17d:
            if (r16 == 0) goto L18a
            androidx.compose.material3.ComposableSingletons$TabRowKt r2 = androidx.compose.material3.ComposableSingletons$TabRowKt.INSTANCE
            kotlin.jvm.functions.Function2 r2 = r2.m1667getLambda6$material3_release()
            r16 = r0
            r24 = r2
            goto L134
        L18a:
            r24 = r35
            r16 = r0
            goto L134
        L18f:
            r12.endDefaults()
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1a1
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ScrollableTabRow (TabRow.kt:506)"
            r3 = -497821003(0xffffffffe253dab5, float:-9.770056E20)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r0, r2)
        L1a1:
            r0 = 0
            r2 = 1
            androidx.compose.foundation.ScrollState r10 = androidx.compose.foundation.ScrollKt.rememberScrollState(r0, r12, r0, r2)
            r0 = r1 & 14
            int r2 = r1 >> 12
            r2 = r2 & 112(0x70, float:1.57E-43)
            r0 = r0 | r2
            int r2 = r1 << 3
            r3 = r2 & 896(0x380, float:1.256E-42)
            r0 = r0 | r3
            r3 = r2 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r3
            r3 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r2
            r0 = r0 | r3
            r3 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r3
            r0 = r0 | r2
            r2 = 3670016(0x380000, float:5.142788E-39)
            r2 = r2 & r1
            r0 = r0 | r2
            r2 = 29360128(0x1c00000, float:7.052966E-38)
            r1 = r1 & r2
            r17 = r0 | r1
            r25 = 0
            r0 = r27
            r1 = r23
            r2 = r16
            r3 = r18
            r5 = r20
            r7 = r22
            r8 = r24
            r9 = r36
            r11 = r12
            r26 = r12
            r12 = r17
            r13 = r25
            m2275ScrollableTabRowWithSubcomposeImplqhFBPw4(r0, r1, r2, r3, r5, r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1ed
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1ed:
            r2 = r16
            r3 = r18
            r5 = r20
            r7 = r22
            r8 = r23
            r9 = r24
        L1f9:
            androidx.compose.runtime.ScopeUpdateScope r13 = r26.endRestartGroup()
            if (r13 == 0) goto L215
            androidx.compose.material3.TabRowKt$ScrollableTabRow$2 r16 = new androidx.compose.material3.TabRowKt$ScrollableTabRow$2
            r0 = r16
            r1 = r27
            r10 = r36
            r11 = r38
            r12 = r39
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11, r12)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r13.updateScope(r0)
        L215:
            return
    }

    /* renamed from: ScrollableTabRowImpl-sKfQg0A  reason: not valid java name */
    private static final void m2274ScrollableTabRowImplsKfQg0A(int r26, androidx.compose.ui.Modifier r27, long r28, long r30, float r32, androidx.compose.foundation.ScrollState r33, kotlin.jvm.functions.Function3<? super androidx.compose.material3.TabIndicatorScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r34, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r35, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.runtime.Composer r37, int r38) {
            r2 = r27
            r12 = r38
            r0 = -1594140035(0xffffffffa0fb5a7d, float:-4.2580934E-19)
            r1 = r37
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(ScrollableTabRowImpl)P(7,5,0:c#ui.graphics.Color,1:c#ui.graphics.Color,3:c#ui.unit.Dp,6,4)709@32727L5081,699@32393L5415:TabRow.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r12 & 6
            if (r3 != 0) goto L23
            r3 = r26
            boolean r5 = r1.changed(r3)
            if (r5 == 0) goto L20
            r5 = 4
            goto L21
        L20:
            r5 = 2
        L21:
            r5 = r5 | r12
            goto L26
        L23:
            r3 = r26
            r5 = r12
        L26:
            r6 = r12 & 48
            if (r6 != 0) goto L36
            boolean r6 = r1.changed(r2)
            if (r6 == 0) goto L33
            r6 = 32
            goto L35
        L33:
            r6 = 16
        L35:
            r5 = r5 | r6
        L36:
            r6 = r12 & 384(0x180, float:5.38E-43)
            r14 = r28
            if (r6 != 0) goto L48
            boolean r6 = r1.changed(r14)
            if (r6 == 0) goto L45
            r6 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r6 = 128(0x80, float:1.8E-43)
        L47:
            r5 = r5 | r6
        L48:
            r6 = r12 & 3072(0xc00, float:4.305E-42)
            r10 = r30
            if (r6 != 0) goto L5a
            boolean r6 = r1.changed(r10)
            if (r6 == 0) goto L57
            r6 = 2048(0x800, float:2.87E-42)
            goto L59
        L57:
            r6 = 1024(0x400, float:1.435E-42)
        L59:
            r5 = r5 | r6
        L5a:
            r6 = r12 & 24576(0x6000, float:3.4438E-41)
            r13 = r32
            if (r6 != 0) goto L6c
            boolean r6 = r1.changed(r13)
            if (r6 == 0) goto L69
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r6 = 8192(0x2000, float:1.148E-41)
        L6b:
            r5 = r5 | r6
        L6c:
            r6 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 & r12
            r9 = r33
            if (r6 != 0) goto L7f
            boolean r6 = r1.changed(r9)
            if (r6 == 0) goto L7c
            r6 = 131072(0x20000, float:1.83671E-40)
            goto L7e
        L7c:
            r6 = 65536(0x10000, float:9.1835E-41)
        L7e:
            r5 = r5 | r6
        L7f:
            r6 = 1572864(0x180000, float:2.204052E-39)
            r6 = r6 & r12
            r8 = r34
            if (r6 != 0) goto L92
            boolean r6 = r1.changedInstance(r8)
            if (r6 == 0) goto L8f
            r6 = 1048576(0x100000, float:1.469368E-39)
            goto L91
        L8f:
            r6 = 524288(0x80000, float:7.34684E-40)
        L91:
            r5 = r5 | r6
        L92:
            r23 = 12582912(0xc00000, float:1.7632415E-38)
            r6 = r12 & r23
            r7 = r35
            if (r6 != 0) goto La6
            boolean r6 = r1.changedInstance(r7)
            if (r6 == 0) goto La3
            r6 = 8388608(0x800000, float:1.1754944E-38)
            goto La5
        La3:
            r6 = 4194304(0x400000, float:5.877472E-39)
        La5:
            r5 = r5 | r6
        La6:
            r6 = 100663296(0x6000000, float:2.4074124E-35)
            r6 = r6 & r12
            if (r6 != 0) goto Lbb
            r6 = r36
            boolean r16 = r1.changedInstance(r6)
            if (r16 == 0) goto Lb6
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lb8
        Lb6:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lb8:
            r5 = r5 | r16
            goto Lbd
        Lbb:
            r6 = r36
        Lbd:
            r16 = 38347923(0x2492493, float:1.4777644E-37)
            r4 = r5 & r16
            r0 = 38347922(0x2492492, float:1.4777643E-37)
            if (r4 != r0) goto Ld3
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto Lce
            goto Ld3
        Lce:
            r1.skipToGroupEnd()
            goto L156
        Ld3:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Le2
            r0 = -1
            java.lang.String r4 = "androidx.compose.material3.ScrollableTabRowImpl (TabRow.kt:698)"
            r3 = -1594140035(0xffffffffa0fb5a7d, float:-4.2580934E-19)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r5, r0, r4)
        Le2:
            r0 = 0
            r3 = 1
            r4 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r2, r0, r3, r4)
            androidx.compose.ui.Alignment$Companion r16 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r3 = r16.getCenterStart()
            r2 = 0
            r25 = r5
            r5 = 2
            androidx.compose.ui.Modifier r16 = androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(r0, r3, r2, r5, r4)
            r21 = 14
            r22 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r17 = r33
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.ScrollKt.horizontalScroll$default(r16, r17, r18, r19, r20, r21, r22)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.selection.SelectableGroupKt.selectableGroup(r0)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.draw.ClipKt.clipToBounds(r0)
            androidx.compose.material3.TabRowKt$ScrollableTabRowImpl$1 r2 = new androidx.compose.material3.TabRowKt$ScrollableTabRowImpl$1
            r3 = r25
            r5 = r2
            r6 = r33
            r7 = r36
            r8 = r35
            r9 = r32
            r10 = r26
            r11 = r34
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r4 = 54
            r5 = 1556158104(0x5cc11698, float:4.347961E17)
            r6 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r6, r2, r1, r4)
            r22 = r2
            kotlin.jvm.functions.Function2 r22 = (kotlin.jvm.functions.Function2) r22
            r2 = r3 & 896(0x380, float:1.256E-42)
            r2 = r2 | r23
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r24 = r2 | r3
            r25 = 114(0x72, float:1.6E-43)
            r2 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r13 = r0
            r14 = r2
            r15 = r28
            r17 = r30
            r23 = r1
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r13, r14, r15, r17, r19, r20, r21, r22, r23, r24, r25)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L156
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L156:
            androidx.compose.runtime.ScopeUpdateScope r13 = r1.endRestartGroup()
            if (r13 == 0) goto L17b
            androidx.compose.material3.TabRowKt$ScrollableTabRowImpl$2 r14 = new androidx.compose.material3.TabRowKt$ScrollableTabRowImpl$2
            r0 = r14
            r1 = r26
            r2 = r27
            r3 = r28
            r5 = r30
            r7 = r32
            r8 = r33
            r9 = r34
            r10 = r35
            r11 = r36
            r12 = r38
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L17b:
            return
    }

    /* renamed from: ScrollableTabRowWithSubcomposeImpl-qhFBPw4  reason: not valid java name */
    private static final void m2275ScrollableTabRowWithSubcomposeImplqhFBPw4(int r27, kotlin.jvm.functions.Function3<? super java.util.List<androidx.compose.material3.TabPosition>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.ui.Modifier r29, long r30, long r32, float r34, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r35, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.foundation.ScrollState r37, androidx.compose.runtime.Composer r38, int r39, int r40) {
            r12 = r39
            r13 = r40
            r0 = -955409947(0xffffffffc70d99e5, float:-36249.895)
            r1 = r38
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(ScrollableTabRowWithSubcomposeImpl)P(7,4,5,0:c#ui.graphics.Color,1:c#ui.graphics.Color,3:c#ui.unit.Dp!1,8)1008@43780L21,1009@43844L19,1015@44165L3880,1015@44083L3962:TabRow.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r13 & 1
            if (r2 == 0) goto L1c
            r2 = r12 | 6
            r3 = r2
            r2 = r27
            goto L30
        L1c:
            r2 = r12 & 6
            if (r2 != 0) goto L2d
            r2 = r27
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r12
            goto L30
        L2d:
            r2 = r27
            r3 = r12
        L30:
            r4 = r13 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r4 = r12 & 48
            if (r4 != 0) goto L4a
            r4 = r28
            boolean r5 = r1.changedInstance(r4)
            if (r5 == 0) goto L46
            r5 = 32
            goto L48
        L46:
            r5 = 16
        L48:
            r3 = r3 | r5
            goto L4c
        L4a:
            r4 = r28
        L4c:
            r5 = r13 & 4
            if (r5 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r6 = r12 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L66
            r6 = r29
            boolean r7 = r1.changed(r6)
            if (r7 == 0) goto L62
            r7 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r7 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r7
            goto L68
        L66:
            r6 = r29
        L68:
            r7 = r12 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L81
            r7 = r13 & 8
            if (r7 != 0) goto L7b
            r7 = r30
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto L7d
            r9 = 2048(0x800, float:2.87E-42)
            goto L7f
        L7b:
            r7 = r30
        L7d:
            r9 = 1024(0x400, float:1.435E-42)
        L7f:
            r3 = r3 | r9
            goto L83
        L81:
            r7 = r30
        L83:
            r9 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L9c
            r9 = r13 & 16
            if (r9 != 0) goto L96
            r9 = r32
            boolean r11 = r1.changed(r9)
            if (r11 == 0) goto L98
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L9a
        L96:
            r9 = r32
        L98:
            r11 = 8192(0x2000, float:1.148E-41)
        L9a:
            r3 = r3 | r11
            goto L9e
        L9c:
            r9 = r32
        L9e:
            r11 = r13 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r11 == 0) goto La6
            r3 = r3 | r14
            goto Lb8
        La6:
            r14 = r14 & r12
            if (r14 != 0) goto Lb8
            r14 = r34
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lb4
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb6
        Lb4:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb6:
            r3 = r3 | r15
            goto Lba
        Lb8:
            r14 = r34
        Lba:
            r15 = r13 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r15 == 0) goto Lc5
            r3 = r3 | r16
            r0 = r35
            goto Ld8
        Lc5:
            r16 = r12 & r16
            r0 = r35
            if (r16 != 0) goto Ld8
            boolean r17 = r1.changedInstance(r0)
            if (r17 == 0) goto Ld4
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld6
        Ld4:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld6:
            r3 = r3 | r17
        Ld8:
            r0 = r13 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le1
            r3 = r3 | r17
            goto Lf5
        Le1:
            r0 = r12 & r17
            if (r0 != 0) goto Lf5
            r0 = r36
            boolean r18 = r1.changedInstance(r0)
            if (r18 == 0) goto Lf0
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf2
        Lf0:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lf2:
            r3 = r3 | r18
            goto Lf7
        Lf5:
            r0 = r36
        Lf7:
            r0 = r13 & 256(0x100, float:3.59E-43)
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto L100
            r3 = r3 | r18
            goto L114
        L100:
            r0 = r12 & r18
            if (r0 != 0) goto L114
            r0 = r37
            boolean r18 = r1.changed(r0)
            if (r18 == 0) goto L10f
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L111
        L10f:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L111:
            r3 = r3 | r18
            goto L116
        L114:
            r0 = r37
        L116:
            r18 = 38347923(0x2492493, float:1.4777644E-37)
            r0 = r3 & r18
            r2 = 38347922(0x2492492, float:1.4777643E-37)
            if (r0 != r2) goto L12f
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto L127
            goto L12f
        L127:
            r1.skipToGroupEnd()
            r11 = r35
        L12c:
            r3 = r6
            goto L1e8
        L12f:
            r1.startDefaults()
            r0 = r12 & 1
            r2 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L152
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L140
            goto L152
        L140:
            r1.skipToGroupEnd()
            r0 = r13 & 8
            if (r0 == 0) goto L149
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L149:
            r0 = r13 & 16
            if (r0 == 0) goto L14e
            r3 = r3 & r2
        L14e:
            r2 = r35
        L150:
            r0 = r14
            goto L186
        L152:
            if (r5 == 0) goto L159
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r6 = r0
        L159:
            r0 = r13 & 8
            r5 = 6
            if (r0 == 0) goto L166
            androidx.compose.material3.TabRowDefaults r0 = androidx.compose.material3.TabRowDefaults.INSTANCE
            long r7 = r0.getPrimaryContainerColor(r1, r5)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L166:
            r0 = r13 & 16
            if (r0 == 0) goto L173
            androidx.compose.material3.TabRowDefaults r0 = androidx.compose.material3.TabRowDefaults.INSTANCE
            long r9 = r0.getPrimaryContentColor(r1, r5)
            r0 = r3 & r2
            r3 = r0
        L173:
            if (r11 == 0) goto L17c
            androidx.compose.material3.TabRowDefaults r0 = androidx.compose.material3.TabRowDefaults.INSTANCE
            float r0 = r0.m2269getScrollableTabRowEdgeStartPaddingD9Ej5fM()
            r14 = r0
        L17c:
            if (r15 == 0) goto L14e
            androidx.compose.material3.ComposableSingletons$TabRowKt r0 = androidx.compose.material3.ComposableSingletons$TabRowKt.INSTANCE
            kotlin.jvm.functions.Function2 r0 = r0.m1668getLambda7$material3_release()
            r2 = r0
            goto L150
        L186:
            r1.endDefaults()
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L198
            r5 = -1
            java.lang.String r11 = "androidx.compose.material3.ScrollableTabRowWithSubcomposeImpl (TabRow.kt:1014)"
            r14 = -955409947(0xffffffffc70d99e5, float:-36249.895)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r3, r5, r11)
        L198:
            androidx.compose.material3.TabRowKt$ScrollableTabRowWithSubcomposeImpl$1 r5 = new androidx.compose.material3.TabRowKt$ScrollableTabRowWithSubcomposeImpl$1
            r29 = r5
            r30 = r37
            r31 = r0
            r32 = r36
            r33 = r2
            r34 = r28
            r35 = r27
            r29.<init>(r30, r31, r32, r33, r34, r35)
            r11 = 54
            r14 = -1572959552(0xffffffffa23e8ac0, float:-2.5823255E-18)
            r15 = 1
            androidx.compose.runtime.internal.ComposableLambda r5 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r14, r15, r5, r1, r11)
            r23 = r5
            kotlin.jvm.functions.Function2 r23 = (kotlin.jvm.functions.Function2) r23
            int r5 = r3 >> 6
            r5 = r5 & 14
            r5 = r5 | r17
            int r3 = r3 >> 3
            r11 = r3 & 896(0x380, float:1.256E-42)
            r5 = r5 | r11
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r25 = r5 | r3
            r26 = 114(0x72, float:1.6E-43)
            r15 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r14 = r6
            r16 = r7
            r18 = r9
            r24 = r1
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r14, r15, r16, r18, r20, r21, r22, r23, r24, r25, r26)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L1e4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1e4:
            r14 = r0
            r11 = r2
            goto L12c
        L1e8:
            androidx.compose.runtime.ScopeUpdateScope r15 = r1.endRestartGroup()
            if (r15 == 0) goto L20c
            androidx.compose.material3.TabRowKt$ScrollableTabRowWithSubcomposeImpl$2 r16 = new androidx.compose.material3.TabRowKt$ScrollableTabRowWithSubcomposeImpl$2
            r0 = r16
            r1 = r27
            r2 = r28
            r4 = r7
            r6 = r9
            r8 = r14
            r9 = r11
            r10 = r36
            r11 = r37
            r12 = r39
            r13 = r40
            r0.<init>(r1, r2, r3, r4, r6, r8, r9, r10, r11, r12, r13)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L20c:
            return
    }

    /* renamed from: SecondaryScrollableTabRow-qhFBPw4  reason: not valid java name */
    public static final void m2276SecondaryScrollableTabRowqhFBPw4(int r27, androidx.compose.ui.Modifier r28, androidx.compose.foundation.ScrollState r29, long r30, long r32, float r34, kotlin.jvm.functions.Function3<? super androidx.compose.material3.TabIndicatorScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r35, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r36, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r37, androidx.compose.runtime.Composer r38, int r39, int r40) {
            r13 = r27
            r14 = r39
            r15 = r40
            r0 = 1821940917(0x6c989cb5, float:1.475974E27)
            r1 = r38
            androidx.compose.runtime.Composer r12 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(SecondaryScrollableTabRow)P(7,5,6,0:c#ui.graphics.Color,1:c#ui.graphics.Color,3:c#ui.unit.Dp,4)427@21884L21,428@21950L23,429@22016L21,432@22188L160,440@22466L327:TabRow.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r15 & 1
            if (r1 == 0) goto L1b
            r1 = r14 | 6
            goto L2b
        L1b:
            r1 = r14 & 6
            if (r1 != 0) goto L2a
            boolean r1 = r12.changed(r13)
            if (r1 == 0) goto L27
            r1 = 4
            goto L28
        L27:
            r1 = 2
        L28:
            r1 = r1 | r14
            goto L2b
        L2a:
            r1 = r14
        L2b:
            r2 = r15 & 2
            if (r2 == 0) goto L32
            r1 = r1 | 48
            goto L45
        L32:
            r3 = r14 & 48
            if (r3 != 0) goto L45
            r3 = r28
            boolean r4 = r12.changed(r3)
            if (r4 == 0) goto L41
            r4 = 32
            goto L43
        L41:
            r4 = 16
        L43:
            r1 = r1 | r4
            goto L47
        L45:
            r3 = r28
        L47:
            r4 = r14 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L60
            r4 = r15 & 4
            if (r4 != 0) goto L5a
            r4 = r29
            boolean r5 = r12.changed(r4)
            if (r5 == 0) goto L5c
            r5 = 256(0x100, float:3.59E-43)
            goto L5e
        L5a:
            r4 = r29
        L5c:
            r5 = 128(0x80, float:1.8E-43)
        L5e:
            r1 = r1 | r5
            goto L62
        L60:
            r4 = r29
        L62:
            r5 = r14 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L7b
            r5 = r15 & 8
            if (r5 != 0) goto L75
            r5 = r30
            boolean r7 = r12.changed(r5)
            if (r7 == 0) goto L77
            r7 = 2048(0x800, float:2.87E-42)
            goto L79
        L75:
            r5 = r30
        L77:
            r7 = 1024(0x400, float:1.435E-42)
        L79:
            r1 = r1 | r7
            goto L7d
        L7b:
            r5 = r30
        L7d:
            r7 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L96
            r7 = r15 & 16
            if (r7 != 0) goto L90
            r7 = r32
            boolean r9 = r12.changed(r7)
            if (r9 == 0) goto L92
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L94
        L90:
            r7 = r32
        L92:
            r9 = 8192(0x2000, float:1.148E-41)
        L94:
            r1 = r1 | r9
            goto L98
        L96:
            r7 = r32
        L98:
            r9 = r15 & 32
            r10 = 196608(0x30000, float:2.75506E-40)
            if (r9 == 0) goto La0
            r1 = r1 | r10
            goto Lb2
        La0:
            r10 = r10 & r14
            if (r10 != 0) goto Lb2
            r10 = r34
            boolean r11 = r12.changed(r10)
            if (r11 == 0) goto Lae
            r11 = 131072(0x20000, float:1.83671E-40)
            goto Lb0
        Lae:
            r11 = 65536(0x10000, float:9.1835E-41)
        Lb0:
            r1 = r1 | r11
            goto Lb4
        Lb2:
            r10 = r34
        Lb4:
            r11 = r15 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r11 == 0) goto Lbf
            r1 = r1 | r16
            r0 = r35
            goto Ld2
        Lbf:
            r16 = r14 & r16
            r0 = r35
            if (r16 != 0) goto Ld2
            boolean r17 = r12.changedInstance(r0)
            if (r17 == 0) goto Lce
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld0
        Lce:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld0:
            r1 = r1 | r17
        Ld2:
            r0 = r15 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Ldd
            r1 = r1 | r17
            r3 = r36
            goto Lf0
        Ldd:
            r17 = r14 & r17
            r3 = r36
            if (r17 != 0) goto Lf0
            boolean r17 = r12.changedInstance(r3)
            if (r17 == 0) goto Lec
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lee
        Lec:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lee:
            r1 = r1 | r17
        Lf0:
            r3 = r15 & 256(0x100, float:3.59E-43)
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            if (r3 == 0) goto Lf9
            r1 = r1 | r17
            goto L10d
        Lf9:
            r3 = r14 & r17
            if (r3 != 0) goto L10d
            r3 = r37
            boolean r17 = r12.changedInstance(r3)
            if (r17 == 0) goto L108
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10a
        L108:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        L10a:
            r1 = r1 | r17
            goto L10f
        L10d:
            r3 = r37
        L10f:
            r17 = 38347923(0x2492493, float:1.4777644E-37)
            r3 = r1 & r17
            r4 = 38347922(0x2492492, float:1.4777643E-37)
            if (r3 != r4) goto L132
            boolean r3 = r12.getSkipping()
            if (r3 != 0) goto L120
            goto L132
        L120:
            r12.skipToGroupEnd()
            r2 = r28
            r3 = r29
            r9 = r35
            r4 = r5
            r6 = r7
            r8 = r10
            r26 = r12
            r10 = r36
            goto L23e
        L132:
            r12.startDefaults()
            r3 = r14 & 1
            r4 = -57345(0xffffffffffff1fff, float:NaN)
            if (r3 == 0) goto L167
            boolean r3 = r12.getDefaultsInvalid()
            if (r3 == 0) goto L143
            goto L167
        L143:
            r12.skipToGroupEnd()
            r0 = r15 & 4
            if (r0 == 0) goto L14c
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        L14c:
            r0 = r15 & 8
            if (r0 == 0) goto L152
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
        L152:
            r0 = r15 & 16
            if (r0 == 0) goto L157
            r1 = r1 & r4
        L157:
            r17 = r28
            r18 = r29
            r24 = r35
            r25 = r36
            r19 = r5
            r21 = r7
            r23 = r10
            goto L1d9
        L167:
            if (r2 == 0) goto L16e
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L170
        L16e:
            r2 = r28
        L170:
            r3 = r15 & 4
            r4 = 1
            if (r3 == 0) goto L17d
            r3 = 0
            androidx.compose.foundation.ScrollState r3 = androidx.compose.foundation.ScrollKt.rememberScrollState(r3, r12, r3, r4)
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L17f
        L17d:
            r3 = r29
        L17f:
            r17 = r15 & 8
            r4 = 6
            if (r17 == 0) goto L18c
            androidx.compose.material3.TabRowDefaults r5 = androidx.compose.material3.TabRowDefaults.INSTANCE
            long r5 = r5.getSecondaryContainerColor(r12, r4)
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
        L18c:
            r17 = r15 & 16
            if (r17 == 0) goto L19a
            androidx.compose.material3.TabRowDefaults r7 = androidx.compose.material3.TabRowDefaults.INSTANCE
            long r7 = r7.getSecondaryContentColor(r12, r4)
            r4 = -57345(0xffffffffffff1fff, float:NaN)
            r1 = r1 & r4
        L19a:
            if (r9 == 0) goto L1a3
            androidx.compose.material3.TabRowDefaults r4 = androidx.compose.material3.TabRowDefaults.INSTANCE
            float r4 = r4.m2269getScrollableTabRowEdgeStartPaddingD9Ej5fM()
            goto L1a4
        L1a3:
            r4 = r10
        L1a4:
            if (r11 == 0) goto L1ba
            androidx.compose.material3.TabRowKt$SecondaryScrollableTabRow$1 r9 = new androidx.compose.material3.TabRowKt$SecondaryScrollableTabRow$1
            r9.<init>(r13)
            r10 = 54
            r11 = 1535842470(0x5b8b18a6, float:7.830425E16)
            r29 = r1
            r1 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r1, r9, r12, r10)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            goto L1be
        L1ba:
            r29 = r1
            r1 = r35
        L1be:
            if (r0 == 0) goto L1c9
            androidx.compose.material3.ComposableSingletons$TabRowKt r0 = androidx.compose.material3.ComposableSingletons$TabRowKt.INSTANCE
            kotlin.jvm.functions.Function2 r0 = r0.m1666getLambda5$material3_release()
            r25 = r0
            goto L1cb
        L1c9:
            r25 = r36
        L1cb:
            r24 = r1
            r17 = r2
            r18 = r3
            r23 = r4
            r19 = r5
            r21 = r7
            r1 = r29
        L1d9:
            r12.endDefaults()
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1eb
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.SecondaryScrollableTabRow (TabRow.kt:439)"
            r3 = 1821940917(0x6c989cb5, float:1.475974E27)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r0, r2)
        L1eb:
            r0 = r1 & 126(0x7e, float:1.77E-43)
            int r2 = r1 >> 3
            r3 = r2 & 896(0x380, float:1.256E-42)
            r0 = r0 | r3
            r3 = r2 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r3
            r3 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r3
            r0 = r0 | r2
            int r2 = r1 << 9
            r3 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r3
            r0 = r0 | r2
            r2 = 3670016(0x380000, float:5.142788E-39)
            r2 = r2 & r1
            r0 = r0 | r2
            r2 = 29360128(0x1c00000, float:7.052966E-38)
            r2 = r2 & r1
            r0 = r0 | r2
            r2 = 234881024(0xe000000, float:1.5777218E-30)
            r1 = r1 & r2
            r16 = r0 | r1
            r0 = r27
            r1 = r17
            r2 = r19
            r4 = r21
            r6 = r23
            r7 = r18
            r8 = r24
            r9 = r25
            r10 = r37
            r11 = r12
            r26 = r12
            r12 = r16
            m2274ScrollableTabRowImplsKfQg0A(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L230
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L230:
            r2 = r17
            r3 = r18
            r4 = r19
            r6 = r21
            r8 = r23
            r9 = r24
            r10 = r25
        L23e:
            androidx.compose.runtime.ScopeUpdateScope r12 = r26.endRestartGroup()
            if (r12 == 0) goto L25c
            androidx.compose.material3.TabRowKt$SecondaryScrollableTabRow$2 r16 = new androidx.compose.material3.TabRowKt$SecondaryScrollableTabRow$2
            r0 = r16
            r1 = r27
            r11 = r37
            r13 = r12
            r12 = r39
            r14 = r13
            r13 = r40
            r0.<init>(r1, r2, r3, r4, r6, r8, r9, r10, r11, r12, r13)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r14.updateScope(r0)
        L25c:
            return
    }

    /* renamed from: SecondaryTabRow-pAZo6Ak  reason: not valid java name */
    public static final void m2277SecondaryTabRowpAZo6Ak(int r21, androidx.compose.ui.Modifier r22, long r23, long r25, kotlin.jvm.functions.Function3<? super androidx.compose.material3.TabIndicatorScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.Composer r30, int r31, int r32) {
            r1 = r21
            r10 = r31
            r0 = -1909540706(0xffffffff8e2eb89e, float:-2.1536046E-30)
            r2 = r30
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(SecondaryTabRow)P(5,4,0:c#ui.graphics.Color,1:c#ui.graphics.Color,3)208@10501L23,209@10567L21,211@10668L160,219@10946L76:TabRow.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r32 & 1
            if (r3 == 0) goto L19
            r3 = r10 | 6
            goto L29
        L19:
            r3 = r10 & 6
            if (r3 != 0) goto L28
            boolean r3 = r2.changed(r1)
            if (r3 == 0) goto L25
            r3 = 4
            goto L26
        L25:
            r3 = 2
        L26:
            r3 = r3 | r10
            goto L29
        L28:
            r3 = r10
        L29:
            r4 = r32 & 2
            if (r4 == 0) goto L30
            r3 = r3 | 48
            goto L43
        L30:
            r5 = r10 & 48
            if (r5 != 0) goto L43
            r5 = r22
            boolean r6 = r2.changed(r5)
            if (r6 == 0) goto L3f
            r6 = 32
            goto L41
        L3f:
            r6 = 16
        L41:
            r3 = r3 | r6
            goto L45
        L43:
            r5 = r22
        L45:
            r6 = r10 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L5e
            r6 = r32 & 4
            if (r6 != 0) goto L58
            r6 = r23
            boolean r8 = r2.changed(r6)
            if (r8 == 0) goto L5a
            r8 = 256(0x100, float:3.59E-43)
            goto L5c
        L58:
            r6 = r23
        L5a:
            r8 = 128(0x80, float:1.8E-43)
        L5c:
            r3 = r3 | r8
            goto L60
        L5e:
            r6 = r23
        L60:
            r8 = r10 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L79
            r8 = r32 & 8
            if (r8 != 0) goto L73
            r8 = r25
            boolean r11 = r2.changed(r8)
            if (r11 == 0) goto L75
            r11 = 2048(0x800, float:2.87E-42)
            goto L77
        L73:
            r8 = r25
        L75:
            r11 = 1024(0x400, float:1.435E-42)
        L77:
            r3 = r3 | r11
            goto L7b
        L79:
            r8 = r25
        L7b:
            r11 = r32 & 16
            if (r11 == 0) goto L82
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L95
        L82:
            r12 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L95
            r12 = r27
            boolean r13 = r2.changedInstance(r12)
            if (r13 == 0) goto L91
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L93
        L91:
            r13 = 8192(0x2000, float:1.148E-41)
        L93:
            r3 = r3 | r13
            goto L97
        L95:
            r12 = r27
        L97:
            r13 = r32 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto L9f
            r3 = r3 | r14
            goto Lb1
        L9f:
            r14 = r14 & r10
            if (r14 != 0) goto Lb1
            r14 = r28
            boolean r15 = r2.changedInstance(r14)
            if (r15 == 0) goto Lad
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Laf
        Lad:
            r15 = 65536(0x10000, float:9.1835E-41)
        Laf:
            r3 = r3 | r15
            goto Lb3
        Lb1:
            r14 = r28
        Lb3:
            r15 = r32 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r15 == 0) goto Lbc
            r3 = r3 | r16
            goto Ld0
        Lbc:
            r15 = r10 & r16
            if (r15 != 0) goto Ld0
            r15 = r29
            boolean r16 = r2.changedInstance(r15)
            if (r16 == 0) goto Lcb
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lcd
        Lcb:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lcd:
            r3 = r3 | r16
            goto Ld2
        Ld0:
            r15 = r29
        Ld2:
            r16 = 599187(0x92493, float:8.3964E-40)
            r0 = r3 & r16
            r5 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r5) goto Lea
            boolean r0 = r2.getSkipping()
            if (r0 != 0) goto Le3
            goto Lea
        Le3:
            r2.skipToGroupEnd()
            r3 = r22
            goto L182
        Lea:
            r2.startDefaults()
            r0 = r10 & 1
            if (r0 == 0) goto L10d
            boolean r0 = r2.getDefaultsInvalid()
            if (r0 == 0) goto Lf8
            goto L10d
        Lf8:
            r2.skipToGroupEnd()
            r0 = r32 & 4
            if (r0 == 0) goto L101
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L101:
            r0 = r32 & 8
            if (r0 == 0) goto L107
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L107:
            r0 = r22
            r4 = r8
            r8 = r12
        L10b:
            r9 = r14
            goto L14e
        L10d:
            if (r4 == 0) goto L114
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L116
        L114:
            r0 = r22
        L116:
            r4 = r32 & 4
            r5 = 6
            if (r4 == 0) goto L123
            androidx.compose.material3.TabRowDefaults r4 = androidx.compose.material3.TabRowDefaults.INSTANCE
            long r6 = r4.getSecondaryContainerColor(r2, r5)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L123:
            r4 = r32 & 8
            if (r4 == 0) goto L130
            androidx.compose.material3.TabRowDefaults r4 = androidx.compose.material3.TabRowDefaults.INSTANCE
            long r4 = r4.getSecondaryContentColor(r2, r5)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            goto L131
        L130:
            r4 = r8
        L131:
            if (r11 == 0) goto L145
            androidx.compose.material3.TabRowKt$SecondaryTabRow$1 r8 = new androidx.compose.material3.TabRowKt$SecondaryTabRow$1
            r8.<init>(r1)
            r9 = 54
            r11 = 286693261(0x1116978d, float:1.1879614E-28)
            r12 = 1
            androidx.compose.runtime.internal.ComposableLambda r8 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r12, r8, r2, r9)
            kotlin.jvm.functions.Function3 r8 = (kotlin.jvm.functions.Function3) r8
            goto L146
        L145:
            r8 = r12
        L146:
            if (r13 == 0) goto L10b
            androidx.compose.material3.ComposableSingletons$TabRowKt r9 = androidx.compose.material3.ComposableSingletons$TabRowKt.INSTANCE
            kotlin.jvm.functions.Function2 r9 = r9.m1663getLambda2$material3_release()
        L14e:
            r2.endDefaults()
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L160
            r11 = -1
            java.lang.String r12 = "androidx.compose.material3.SecondaryTabRow (TabRow.kt:218)"
            r13 = -1909540706(0xffffffff8e2eb89e, float:-2.1536046E-30)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r3, r11, r12)
        L160:
            int r3 = r3 >> 3
            r11 = 524286(0x7fffe, float:7.34681E-40)
            r20 = r3 & r11
            r11 = r0
            r12 = r6
            r14 = r4
            r16 = r8
            r17 = r9
            r18 = r29
            r19 = r2
            m2279TabRowImplDTcfvLk(r11, r12, r14, r16, r17, r18, r19, r20)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L17e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L17e:
            r3 = r0
            r12 = r8
            r14 = r9
            r8 = r4
        L182:
            androidx.compose.runtime.ScopeUpdateScope r13 = r2.endRestartGroup()
            if (r13 == 0) goto L1a0
            androidx.compose.material3.TabRowKt$SecondaryTabRow$2 r15 = new androidx.compose.material3.TabRowKt$SecondaryTabRow$2
            r0 = r15
            r1 = r21
            r2 = r3
            r3 = r6
            r5 = r8
            r7 = r12
            r8 = r14
            r9 = r29
            r10 = r31
            r11 = r32
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            r13.updateScope(r15)
        L1a0:
            return
    }

    /* renamed from: TabRow-pAZo6Ak  reason: not valid java name */
    public static final void m2278TabRowpAZo6Ak(int r21, androidx.compose.ui.Modifier r22, long r23, long r25, kotlin.jvm.functions.Function3<? super java.util.List<androidx.compose.material3.TabPosition>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.Composer r30, int r31, int r32) {
            r1 = r21
            r10 = r31
            r0 = -1199178586(0xffffffffb885fca6, float:-6.388994E-5)
            r2 = r30
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(TabRow)P(5,4,0:c#ui.graphics.Color,1:c#ui.graphics.Color,3)302@15283L21,303@15347L19,305@15459L246,315@15823L90:TabRow.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r32 & 1
            if (r3 == 0) goto L19
            r3 = r10 | 6
            goto L29
        L19:
            r3 = r10 & 6
            if (r3 != 0) goto L28
            boolean r3 = r2.changed(r1)
            if (r3 == 0) goto L25
            r3 = 4
            goto L26
        L25:
            r3 = 2
        L26:
            r3 = r3 | r10
            goto L29
        L28:
            r3 = r10
        L29:
            r4 = r32 & 2
            if (r4 == 0) goto L30
            r3 = r3 | 48
            goto L43
        L30:
            r5 = r10 & 48
            if (r5 != 0) goto L43
            r5 = r22
            boolean r6 = r2.changed(r5)
            if (r6 == 0) goto L3f
            r6 = 32
            goto L41
        L3f:
            r6 = 16
        L41:
            r3 = r3 | r6
            goto L45
        L43:
            r5 = r22
        L45:
            r6 = r10 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L5e
            r6 = r32 & 4
            if (r6 != 0) goto L58
            r6 = r23
            boolean r8 = r2.changed(r6)
            if (r8 == 0) goto L5a
            r8 = 256(0x100, float:3.59E-43)
            goto L5c
        L58:
            r6 = r23
        L5a:
            r8 = 128(0x80, float:1.8E-43)
        L5c:
            r3 = r3 | r8
            goto L60
        L5e:
            r6 = r23
        L60:
            r8 = r10 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L79
            r8 = r32 & 8
            if (r8 != 0) goto L73
            r8 = r25
            boolean r11 = r2.changed(r8)
            if (r11 == 0) goto L75
            r11 = 2048(0x800, float:2.87E-42)
            goto L77
        L73:
            r8 = r25
        L75:
            r11 = 1024(0x400, float:1.435E-42)
        L77:
            r3 = r3 | r11
            goto L7b
        L79:
            r8 = r25
        L7b:
            r11 = r32 & 16
            if (r11 == 0) goto L82
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L95
        L82:
            r12 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L95
            r12 = r27
            boolean r13 = r2.changedInstance(r12)
            if (r13 == 0) goto L91
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L93
        L91:
            r13 = 8192(0x2000, float:1.148E-41)
        L93:
            r3 = r3 | r13
            goto L97
        L95:
            r12 = r27
        L97:
            r13 = r32 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto L9f
            r3 = r3 | r14
            goto Lb1
        L9f:
            r14 = r14 & r10
            if (r14 != 0) goto Lb1
            r14 = r28
            boolean r15 = r2.changedInstance(r14)
            if (r15 == 0) goto Lad
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Laf
        Lad:
            r15 = 65536(0x10000, float:9.1835E-41)
        Laf:
            r3 = r3 | r15
            goto Lb3
        Lb1:
            r14 = r28
        Lb3:
            r15 = r32 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r15 == 0) goto Lbc
            r3 = r3 | r16
            goto Ld0
        Lbc:
            r15 = r10 & r16
            if (r15 != 0) goto Ld0
            r15 = r29
            boolean r16 = r2.changedInstance(r15)
            if (r16 == 0) goto Lcb
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lcd
        Lcb:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lcd:
            r3 = r3 | r16
            goto Ld2
        Ld0:
            r15 = r29
        Ld2:
            r16 = 599187(0x92493, float:8.3964E-40)
            r0 = r3 & r16
            r5 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r5) goto Lea
            boolean r0 = r2.getSkipping()
            if (r0 != 0) goto Le3
            goto Lea
        Le3:
            r2.skipToGroupEnd()
            r3 = r22
            goto L182
        Lea:
            r2.startDefaults()
            r0 = r10 & 1
            if (r0 == 0) goto L10d
            boolean r0 = r2.getDefaultsInvalid()
            if (r0 == 0) goto Lf8
            goto L10d
        Lf8:
            r2.skipToGroupEnd()
            r0 = r32 & 4
            if (r0 == 0) goto L101
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L101:
            r0 = r32 & 8
            if (r0 == 0) goto L107
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L107:
            r0 = r22
            r4 = r8
            r8 = r12
        L10b:
            r9 = r14
            goto L14e
        L10d:
            if (r4 == 0) goto L114
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L116
        L114:
            r0 = r22
        L116:
            r4 = r32 & 4
            r5 = 6
            if (r4 == 0) goto L123
            androidx.compose.material3.TabRowDefaults r4 = androidx.compose.material3.TabRowDefaults.INSTANCE
            long r6 = r4.getPrimaryContainerColor(r2, r5)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L123:
            r4 = r32 & 8
            if (r4 == 0) goto L130
            androidx.compose.material3.TabRowDefaults r4 = androidx.compose.material3.TabRowDefaults.INSTANCE
            long r4 = r4.getPrimaryContentColor(r2, r5)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            goto L131
        L130:
            r4 = r8
        L131:
            if (r11 == 0) goto L145
            androidx.compose.material3.TabRowKt$TabRow$1 r8 = new androidx.compose.material3.TabRowKt$TabRow$1
            r8.<init>(r1)
            r9 = 54
            r11 = -2052073983(0xffffffff85afd601, float:-1.6535534E-35)
            r12 = 1
            androidx.compose.runtime.internal.ComposableLambda r8 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r12, r8, r2, r9)
            kotlin.jvm.functions.Function3 r8 = (kotlin.jvm.functions.Function3) r8
            goto L146
        L145:
            r8 = r12
        L146:
            if (r13 == 0) goto L10b
            androidx.compose.material3.ComposableSingletons$TabRowKt r9 = androidx.compose.material3.ComposableSingletons$TabRowKt.INSTANCE
            kotlin.jvm.functions.Function2 r9 = r9.m1664getLambda3$material3_release()
        L14e:
            r2.endDefaults()
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L160
            r11 = -1
            java.lang.String r12 = "androidx.compose.material3.TabRow (TabRow.kt:314)"
            r13 = -1199178586(0xffffffffb885fca6, float:-6.388994E-5)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r3, r11, r12)
        L160:
            int r3 = r3 >> 3
            r11 = 524286(0x7fffe, float:7.34681E-40)
            r20 = r3 & r11
            r11 = r0
            r12 = r6
            r14 = r4
            r16 = r8
            r17 = r9
            r18 = r29
            r19 = r2
            m2280TabRowWithSubcomposeImplDTcfvLk(r11, r12, r14, r16, r17, r18, r19, r20)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L17e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L17e:
            r3 = r0
            r12 = r8
            r14 = r9
            r8 = r4
        L182:
            androidx.compose.runtime.ScopeUpdateScope r13 = r2.endRestartGroup()
            if (r13 == 0) goto L1a0
            androidx.compose.material3.TabRowKt$TabRow$2 r15 = new androidx.compose.material3.TabRowKt$TabRow$2
            r0 = r15
            r1 = r21
            r2 = r3
            r3 = r6
            r5 = r8
            r7 = r12
            r8 = r14
            r9 = r29
            r10 = r31
            r11 = r32
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            r13.updateScope(r15)
        L1a0:
            return
    }

    /* renamed from: TabRowImpl-DTcfvLk  reason: not valid java name */
    private static final void m2279TabRowImplDTcfvLk(androidx.compose.ui.Modifier r23, long r24, long r26, kotlin.jvm.functions.Function3<? super androidx.compose.material3.TabIndicatorScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.Composer r31, int r32) {
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r32
            r0 = 1757425411(0x68c02f03, float:7.2604926E24)
            r1 = r31
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(TabRowImpl)P(4,0:c#ui.graphics.Color,1:c#ui.graphics.Color,3)575@27973L4041,571@27843L4171:TabRow.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r9 & 6
            if (r2 != 0) goto L27
            r2 = r23
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L24
            r3 = 4
            goto L25
        L24:
            r3 = 2
        L25:
            r3 = r3 | r9
            goto L2a
        L27:
            r2 = r23
            r3 = r9
        L2a:
            r4 = r9 & 48
            if (r4 != 0) goto L3d
            r4 = r24
            boolean r10 = r1.changed(r4)
            if (r10 == 0) goto L39
            r10 = 32
            goto L3b
        L39:
            r10 = 16
        L3b:
            r3 = r3 | r10
            goto L3f
        L3d:
            r4 = r24
        L3f:
            r10 = r9 & 384(0x180, float:5.38E-43)
            r14 = r26
            if (r10 != 0) goto L51
            boolean r10 = r1.changed(r14)
            if (r10 == 0) goto L4e
            r10 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r10 = 128(0x80, float:1.8E-43)
        L50:
            r3 = r3 | r10
        L51:
            r10 = r9 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L61
            boolean r10 = r1.changedInstance(r6)
            if (r10 == 0) goto L5e
            r10 = 2048(0x800, float:2.87E-42)
            goto L60
        L5e:
            r10 = 1024(0x400, float:1.435E-42)
        L60:
            r3 = r3 | r10
        L61:
            r10 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L71
            boolean r10 = r1.changedInstance(r7)
            if (r10 == 0) goto L6e
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L70
        L6e:
            r10 = 8192(0x2000, float:1.148E-41)
        L70:
            r3 = r3 | r10
        L71:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r9
            if (r10 != 0) goto L82
            boolean r10 = r1.changedInstance(r8)
            if (r10 == 0) goto L7f
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L81
        L7f:
            r10 = 65536(0x10000, float:9.1835E-41)
        L81:
            r3 = r3 | r10
        L82:
            r10 = 74899(0x12493, float:1.04956E-40)
            r10 = r10 & r3
            r11 = 74898(0x12492, float:1.04954E-40)
            if (r10 != r11) goto L96
            boolean r10 = r1.getSkipping()
            if (r10 != 0) goto L92
            goto L96
        L92:
            r1.skipToGroupEnd()
            goto Ldf
        L96:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto La2
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.TabRowImpl (TabRow.kt:570)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r10, r11)
        La2:
            androidx.compose.ui.Modifier r10 = androidx.compose.foundation.selection.SelectableGroupKt.selectableGroup(r23)
            androidx.compose.material3.TabRowKt$TabRowImpl$1 r0 = new androidx.compose.material3.TabRowKt$TabRowImpl$1
            r0.<init>(r8, r7, r6)
            r11 = 54
            r12 = -65106680(0xfffffffffc1e8d08, float:-3.2929734E36)
            r13 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r12, r13, r0, r1, r11)
            r19 = r0
            kotlin.jvm.functions.Function2 r19 = (kotlin.jvm.functions.Function2) r19
            int r0 = r3 << 3
            r3 = r0 & 896(0x380, float:1.256E-42)
            r11 = 12582912(0xc00000, float:1.7632415E-38)
            r3 = r3 | r11
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r21 = r3 | r0
            r22 = 114(0x72, float:1.6E-43)
            r11 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r12 = r24
            r14 = r26
            r20 = r1
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r10, r11, r12, r14, r16, r17, r18, r19, r20, r21, r22)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Ldf
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ldf:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto Lfe
            androidx.compose.material3.TabRowKt$TabRowImpl$2 r11 = new androidx.compose.material3.TabRowKt$TabRowImpl$2
            r0 = r11
            r1 = r23
            r2 = r24
            r4 = r26
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r32
            r0.<init>(r1, r2, r4, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        Lfe:
            return
    }

    /* renamed from: TabRowWithSubcomposeImpl-DTcfvLk  reason: not valid java name */
    private static final void m2280TabRowWithSubcomposeImplDTcfvLk(androidx.compose.ui.Modifier r23, long r24, long r26, kotlin.jvm.functions.Function3<? super java.util.List<androidx.compose.material3.TabPosition>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.Composer r31, int r32) {
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r32
            r0 = -160898917(0xfffffffff668e09b, float:-1.1808285E33)
            r1 = r31
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(TabRowWithSubcomposeImpl)P(4,0:c#ui.graphics.Color,1:c#ui.graphics.Color,3)947@41323L2218,943@41193L2348:TabRow.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r9 & 6
            if (r2 != 0) goto L27
            r2 = r23
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L24
            r3 = 4
            goto L25
        L24:
            r3 = 2
        L25:
            r3 = r3 | r9
            goto L2a
        L27:
            r2 = r23
            r3 = r9
        L2a:
            r4 = r9 & 48
            if (r4 != 0) goto L3d
            r4 = r24
            boolean r10 = r1.changed(r4)
            if (r10 == 0) goto L39
            r10 = 32
            goto L3b
        L39:
            r10 = 16
        L3b:
            r3 = r3 | r10
            goto L3f
        L3d:
            r4 = r24
        L3f:
            r10 = r9 & 384(0x180, float:5.38E-43)
            r14 = r26
            if (r10 != 0) goto L51
            boolean r10 = r1.changed(r14)
            if (r10 == 0) goto L4e
            r10 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r10 = 128(0x80, float:1.8E-43)
        L50:
            r3 = r3 | r10
        L51:
            r10 = r9 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L61
            boolean r10 = r1.changedInstance(r6)
            if (r10 == 0) goto L5e
            r10 = 2048(0x800, float:2.87E-42)
            goto L60
        L5e:
            r10 = 1024(0x400, float:1.435E-42)
        L60:
            r3 = r3 | r10
        L61:
            r10 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L71
            boolean r10 = r1.changedInstance(r7)
            if (r10 == 0) goto L6e
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L70
        L6e:
            r10 = 8192(0x2000, float:1.148E-41)
        L70:
            r3 = r3 | r10
        L71:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r9
            if (r10 != 0) goto L82
            boolean r10 = r1.changedInstance(r8)
            if (r10 == 0) goto L7f
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L81
        L7f:
            r10 = 65536(0x10000, float:9.1835E-41)
        L81:
            r3 = r3 | r10
        L82:
            r10 = 74899(0x12493, float:1.04956E-40)
            r10 = r10 & r3
            r11 = 74898(0x12492, float:1.04954E-40)
            if (r10 != r11) goto L96
            boolean r10 = r1.getSkipping()
            if (r10 != 0) goto L92
            goto L96
        L92:
            r1.skipToGroupEnd()
            goto Ldf
        L96:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto La2
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.TabRowWithSubcomposeImpl (TabRow.kt:942)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r10, r11)
        La2:
            androidx.compose.ui.Modifier r10 = androidx.compose.foundation.selection.SelectableGroupKt.selectableGroup(r23)
            androidx.compose.material3.TabRowKt$TabRowWithSubcomposeImpl$1 r0 = new androidx.compose.material3.TabRowKt$TabRowWithSubcomposeImpl$1
            r0.<init>(r8, r7, r6)
            r11 = 54
            r12 = -1617702432(0xffffffff9f93d1e0, float:-6.260413E-20)
            r13 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r12, r13, r0, r1, r11)
            r19 = r0
            kotlin.jvm.functions.Function2 r19 = (kotlin.jvm.functions.Function2) r19
            int r0 = r3 << 3
            r3 = r0 & 896(0x380, float:1.256E-42)
            r11 = 12582912(0xc00000, float:1.7632415E-38)
            r3 = r3 | r11
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r21 = r3 | r0
            r22 = 114(0x72, float:1.6E-43)
            r11 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r12 = r24
            r14 = r26
            r20 = r1
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r10, r11, r12, r14, r16, r17, r18, r19, r20, r21, r22)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Ldf
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ldf:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto Lfe
            androidx.compose.material3.TabRowKt$TabRowWithSubcomposeImpl$2 r11 = new androidx.compose.material3.TabRowKt$TabRowWithSubcomposeImpl$2
            r0 = r11
            r1 = r23
            r2 = r24
            r4 = r26
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r32
            r0.<init>(r1, r2, r4, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        Lfe:
            return
    }

    /* renamed from: access$ScrollableTabRowImpl-sKfQg0A  reason: not valid java name */
    public static final /* synthetic */ void m2281access$ScrollableTabRowImplsKfQg0A(int r0, androidx.compose.ui.Modifier r1, long r2, long r4, float r6, androidx.compose.foundation.ScrollState r7, kotlin.jvm.functions.Function3 r8, kotlin.jvm.functions.Function2 r9, kotlin.jvm.functions.Function2 r10, androidx.compose.runtime.Composer r11, int r12) {
            m2274ScrollableTabRowImplsKfQg0A(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    /* renamed from: access$ScrollableTabRowWithSubcomposeImpl-qhFBPw4  reason: not valid java name */
    public static final /* synthetic */ void m2282access$ScrollableTabRowWithSubcomposeImplqhFBPw4(int r0, kotlin.jvm.functions.Function3 r1, androidx.compose.ui.Modifier r2, long r3, long r5, float r7, kotlin.jvm.functions.Function2 r8, kotlin.jvm.functions.Function2 r9, androidx.compose.foundation.ScrollState r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
            m2275ScrollableTabRowWithSubcomposeImplqhFBPw4(r0, r1, r2, r3, r5, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    /* renamed from: access$TabRowImpl-DTcfvLk  reason: not valid java name */
    public static final /* synthetic */ void m2283access$TabRowImplDTcfvLk(androidx.compose.ui.Modifier r0, long r1, long r3, kotlin.jvm.functions.Function3 r5, kotlin.jvm.functions.Function2 r6, kotlin.jvm.functions.Function2 r7, androidx.compose.runtime.Composer r8, int r9) {
            m2279TabRowImplDTcfvLk(r0, r1, r3, r5, r6, r7, r8, r9)
            return
    }

    /* renamed from: access$TabRowWithSubcomposeImpl-DTcfvLk  reason: not valid java name */
    public static final /* synthetic */ void m2284access$TabRowWithSubcomposeImplDTcfvLk(androidx.compose.ui.Modifier r0, long r1, long r3, kotlin.jvm.functions.Function3 r5, kotlin.jvm.functions.Function2 r6, kotlin.jvm.functions.Function2 r7, androidx.compose.runtime.Composer r8, int r9) {
            m2280TabRowWithSubcomposeImplDTcfvLk(r0, r1, r3, r5, r6, r7, r8, r9)
            return
    }

    public static final /* synthetic */ float access$getScrollableTabRowMinimumTabWidth$p() {
            float r0 = androidx.compose.material3.TabRowKt.ScrollableTabRowMinimumTabWidth
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationSpec access$getScrollableTabRowScrollSpec$p() {
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r0 = androidx.compose.material3.TabRowKt.ScrollableTabRowScrollSpec
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationSpec access$getTabRowIndicatorSpec$p() {
            androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.unit.Dp> r0 = androidx.compose.material3.TabRowKt.TabRowIndicatorSpec
            return r0
    }
}
