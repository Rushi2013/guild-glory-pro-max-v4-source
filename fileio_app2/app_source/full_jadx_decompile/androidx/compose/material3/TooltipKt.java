package androidx.compose.material3;
/* compiled from: Tooltip.kt */
@kotlin.Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\u001al\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u001c\u0010$\u001a\u0018\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020!0%¢\u0006\u0002\b'¢\u0006\u0002\b(2\u0006\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020.2\b\b\u0002\u0010/\u001a\u00020.2\u0011\u00100\u001a\r\u0012\u0004\u0012\u00020!01¢\u0006\u0002\b'H\u0007¢\u0006\u0002\u00102\u001a&\u00103\u001a\u00020*2\b\b\u0002\u00104\u001a\u00020.2\b\b\u0002\u00105\u001a\u00020.2\b\b\u0002\u00106\u001a\u000207H\u0007\u001a+\u00108\u001a\u00020*2\b\b\u0002\u00104\u001a\u00020.2\b\b\u0002\u00105\u001a\u00020.2\b\b\u0002\u00106\u001a\u000207H\u0007¢\u0006\u0002\u00109\u001a\u001a\u0010:\u001a\u00020,*\u00020,2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020.0<H\u0000\u001a\u001c\u0010=\u001a\u00020,*\u00020,2\u0006\u0010>\u001a\u00020.2\u0006\u0010?\u001a\u00020.H\u0001\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0005\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0010\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0016\u0010\b\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\t\u0010\u0003\"\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\"\u0010\u0010\u000e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0016\u0010\u000f\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0010\u0010\u0003\"\u0010\u0010\u0011\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0016\u0010\u0012\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0013\u0010\u0003\"\u0016\u0010\u0014\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0015\u0010\u0003\"\u0016\u0010\u0016\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0017\u0010\u0003\"\u0010\u0010\u0018\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u000e\u0010\u0019\u001a\u00020\u001aX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u001aX\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010\u001c\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u001d\u0010\u0003\"\u0016\u0010\u001e\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u001f\u0010\u0003¨\u0006@²\u0006\n\u0010A\u001a\u00020BX\u008a\u0084\u0002²\u0006\n\u0010C\u001a\u00020BX\u008a\u0084\u0002"}, d2 = {"ActionLabelBottomPadding", "Landroidx/compose/ui/unit/Dp;", "getActionLabelBottomPadding", "()F", "F", "ActionLabelMinHeight", "getActionLabelMinHeight", "HeightFromSubheadToTextFirstLine", "HeightToSubheadFirstLine", "getHeightToSubheadFirstLine", "PlainTooltipContentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getPlainTooltipContentPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "PlainTooltipHorizontalPadding", "PlainTooltipMaxWidth", "getPlainTooltipMaxWidth", "PlainTooltipVerticalPadding", "RichTooltipHorizontalPadding", "getRichTooltipHorizontalPadding", "RichTooltipMaxWidth", "getRichTooltipMaxWidth", "SpacingBetweenTooltipAndAnchor", "getSpacingBetweenTooltipAndAnchor", "TextBottomPadding", "TooltipFadeInDuration", "", "TooltipFadeOutDuration", "TooltipMinHeight", "getTooltipMinHeight", "TooltipMinWidth", "getTooltipMinWidth", "TooltipBox", "", "positionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "tooltip", "Lkotlin/Function1;", "Landroidx/compose/material3/TooltipScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "state", "Landroidx/compose/material3/TooltipState;", "modifier", "Landroidx/compose/ui/Modifier;", "focusable", "", "enableUserInput", "content", "Lkotlin/Function0;", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/TooltipState;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "TooltipState", "initialIsVisible", "isPersistent", "mutatorMutex", "Landroidx/compose/foundation/MutatorMutex;", "rememberTooltipState", "(ZZLandroidx/compose/foundation/MutatorMutex;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/TooltipState;", "animateTooltip", "transition", "Landroidx/compose/animation/core/Transition;", "textVerticalPadding", "subheadExists", "actionExists", "material3_release", "scale", "", "alpha"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TooltipKt {
    private static final float ActionLabelBottomPadding = 0.0f;
    private static final float ActionLabelMinHeight = 0.0f;
    private static final float HeightFromSubheadToTextFirstLine = 0.0f;
    private static final float HeightToSubheadFirstLine = 0.0f;
    private static final androidx.compose.foundation.layout.PaddingValues PlainTooltipContentPadding = null;
    private static final float PlainTooltipHorizontalPadding = 0.0f;
    private static final float PlainTooltipMaxWidth = 0.0f;
    private static final float PlainTooltipVerticalPadding = 0.0f;
    private static final float RichTooltipHorizontalPadding = 0.0f;
    private static final float RichTooltipMaxWidth = 0.0f;
    private static final float SpacingBetweenTooltipAndAnchor = 0.0f;
    private static final float TextBottomPadding = 0.0f;
    public static final int TooltipFadeInDuration = 150;
    public static final int TooltipFadeOutDuration = 75;
    private static final float TooltipMinHeight = 0.0f;
    private static final float TooltipMinWidth = 0.0f;

    static {
            r0 = 4
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TooltipKt.SpacingBetweenTooltipAndAnchor = r1
            r1 = 24
            float r1 = (float) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.TooltipKt.TooltipMinHeight = r2
            r2 = 40
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.material3.TooltipKt.TooltipMinWidth = r2
            r2 = 200(0xc8, float:2.8E-43)
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.material3.TooltipKt.PlainTooltipMaxWidth = r2
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TooltipKt.PlainTooltipVerticalPadding = r0
            r2 = 8
            float r2 = (float) r2
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.material3.TooltipKt.PlainTooltipHorizontalPadding = r3
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.foundation.layout.PaddingKt.m675PaddingValuesYgX7TsA(r3, r0)
            androidx.compose.material3.TooltipKt.PlainTooltipContentPadding = r0
            r0 = 320(0x140, float:4.48E-43)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TooltipKt.RichTooltipMaxWidth = r0
            r0 = 16
            float r0 = (float) r0
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TooltipKt.RichTooltipHorizontalPadding = r3
            r3 = 28
            float r3 = (float) r3
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine = r3
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.TooltipKt.HeightFromSubheadToTextFirstLine = r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TooltipKt.TextBottomPadding = r0
            r0 = 36
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TooltipKt.ActionLabelMinHeight = r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.material3.TooltipKt.ActionLabelBottomPadding = r0
            return
    }

    public static final void TooltipBox(androidx.compose.ui.window.PopupPositionProvider r19, kotlin.jvm.functions.Function3<? super androidx.compose.material3.TooltipScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r20, androidx.compose.material3.TooltipState r21, androidx.compose.ui.Modifier r22, boolean r23, boolean r24, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
            r2 = r20
            r13 = r21
            r14 = r25
            r15 = r27
            r0 = 1836749106(0x6d7a9132, float:4.846674E27)
            r1 = r26
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(TooltipBox)P(4,6,5,3,2,1)133@5704L64,134@5826L33,135@5876L52,137@5979L103,143@6168L64,141@6088L310:Tooltip.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r28 & 1
            if (r3 == 0) goto L1f
            r3 = r15 | 6
            r12 = r19
            goto L31
        L1f:
            r3 = r15 & 6
            r12 = r19
            if (r3 != 0) goto L30
            boolean r3 = r1.changed(r12)
            if (r3 == 0) goto L2d
            r3 = 4
            goto L2e
        L2d:
            r3 = 2
        L2e:
            r3 = r3 | r15
            goto L31
        L30:
            r3 = r15
        L31:
            r5 = r28 & 2
            if (r5 == 0) goto L38
            r3 = r3 | 48
            goto L48
        L38:
            r5 = r15 & 48
            if (r5 != 0) goto L48
            boolean r5 = r1.changedInstance(r2)
            if (r5 == 0) goto L45
            r5 = 32
            goto L47
        L45:
            r5 = 16
        L47:
            r3 = r3 | r5
        L48:
            r5 = r28 & 4
            if (r5 == 0) goto L4f
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L68
        L4f:
            r5 = r15 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L68
            r5 = r15 & 512(0x200, float:7.17E-43)
            if (r5 != 0) goto L5c
            boolean r5 = r1.changed(r13)
            goto L60
        L5c:
            boolean r5 = r1.changedInstance(r13)
        L60:
            if (r5 == 0) goto L65
            r5 = 256(0x100, float:3.59E-43)
            goto L67
        L65:
            r5 = 128(0x80, float:1.8E-43)
        L67:
            r3 = r3 | r5
        L68:
            r5 = r28 & 8
            if (r5 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r6 = r15 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L82
            r6 = r22
            boolean r7 = r1.changed(r6)
            if (r7 == 0) goto L7e
            r7 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r7 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r7
            goto L84
        L82:
            r6 = r22
        L84:
            r7 = r28 & 16
            if (r7 == 0) goto L8b
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r8 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L9e
            r8 = r23
            boolean r9 = r1.changed(r8)
            if (r9 == 0) goto L9a
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r9 = 8192(0x2000, float:1.148E-41)
        L9c:
            r3 = r3 | r9
            goto La0
        L9e:
            r8 = r23
        La0:
            r9 = r28 & 32
            r10 = 196608(0x30000, float:2.75506E-40)
            if (r9 == 0) goto La8
            r3 = r3 | r10
            goto Lba
        La8:
            r10 = r10 & r15
            if (r10 != 0) goto Lba
            r10 = r24
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto Lb6
            r11 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r11 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r3 = r3 | r11
            goto Lbc
        Lba:
            r10 = r24
        Lbc:
            r11 = r28 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r11 == 0) goto Lc5
            r3 = r3 | r16
            goto Ld5
        Lc5:
            r11 = r15 & r16
            if (r11 != 0) goto Ld5
            boolean r11 = r1.changedInstance(r14)
            if (r11 == 0) goto Ld2
            r11 = 1048576(0x100000, float:1.469368E-39)
            goto Ld4
        Ld2:
            r11 = 524288(0x80000, float:7.34684E-40)
        Ld4:
            r3 = r3 | r11
        Ld5:
            r11 = 599187(0x92493, float:8.3964E-40)
            r11 = r11 & r3
            r4 = 599186(0x92492, float:8.39638E-40)
            if (r11 != r4) goto Led
            boolean r4 = r1.getSkipping()
            if (r4 != 0) goto Le5
            goto Led
        Le5:
            r1.skipToGroupEnd()
            r4 = r6
            r5 = r8
            r6 = r10
            goto L1c0
        Led:
            if (r5 == 0) goto Lf6
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            r16 = r4
            goto Lf8
        Lf6:
            r16 = r6
        Lf8:
            r4 = 1
            if (r7 == 0) goto Lfe
            r17 = r4
            goto L100
        Lfe:
            r17 = r8
        L100:
            if (r9 == 0) goto L105
            r18 = r4
            goto L107
        L105:
            r18 = r10
        L107:
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L113
            r5 = -1
            java.lang.String r6 = "androidx.compose.material3.TooltipBox (Tooltip.kt:131)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r5, r6)
        L113:
            androidx.compose.animation.core.MutableTransitionState r0 = r21.getTransition()
            int r5 = androidx.compose.animation.core.MutableTransitionState.$stable
            r5 = r5 | 48
            r6 = 0
            java.lang.String r7 = "tooltip transition"
            androidx.compose.animation.core.Transition r0 = androidx.compose.animation.core.TransitionKt.updateTransition(r0, r7, r1, r5, r6)
            r5 = -1495108980(0xffffffffa6e2728c, float:-1.5712948E-15)
            java.lang.String r6 = "CC(remember):Tooltip.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r5, r6)
            java.lang.Object r5 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r5 != r7) goto L140
            r5 = 0
            r7 = 2
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r5, r7, r5)
            r1.updateRememberedValue(r5)
        L140:
            androidx.compose.runtime.MutableState r5 = (androidx.compose.runtime.MutableState) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r7 = -1495107361(0xffffffffa6e278df, float:-1.5714662E-15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r7, r6)
            java.lang.Object r6 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r6 != r7) goto L166
            androidx.compose.material3.TooltipScopeImpl r6 = new androidx.compose.material3.TooltipScopeImpl
            androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 r7 = new androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
            r7.<init>(r5)
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            r6.<init>(r7)
            r1.updateRememberedValue(r6)
        L166:
            androidx.compose.material3.TooltipScopeImpl r6 = (androidx.compose.material3.TooltipScopeImpl) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1 r7 = new androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
            r7.<init>(r5, r14)
            r5 = -1130808188(0xffffffffbc993c84, float:-0.018705614)
            r8 = 54
            androidx.compose.runtime.internal.ComposableLambda r5 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r4, r7, r1, r8)
            r9 = r5
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            androidx.compose.material3.TooltipKt$TooltipBox$1 r5 = new androidx.compose.material3.TooltipKt$TooltipBox$1
            r5.<init>(r0, r2, r6)
            r0 = -149611544(0xfffffffff7151be8, float:-3.02429E33)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r4, r5, r1, r8)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r0 = r3 & 14
            r5 = 1572912(0x180030, float:2.204119E-39)
            r0 = r0 | r5
            r5 = r3 & 896(0x380, float:1.256E-42)
            r0 = r0 | r5
            r5 = r3 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r5
            r5 = 57344(0xe000, float:8.0356E-41)
            r5 = r5 & r3
            r0 = r0 | r5
            r5 = 458752(0x70000, float:6.42848E-40)
            r3 = r3 & r5
            r11 = r0 | r3
            r0 = 0
            r3 = r19
            r5 = r21
            r6 = r16
            r7 = r17
            r8 = r18
            r10 = r1
            r12 = r0
            androidx.compose.material3.internal.BasicTooltip_androidKt.BasicTooltipBox(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1ba
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1ba:
            r4 = r16
            r5 = r17
            r6 = r18
        L1c0:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L1dd
            androidx.compose.material3.TooltipKt$TooltipBox$2 r11 = new androidx.compose.material3.TooltipKt$TooltipBox$2
            r0 = r11
            r1 = r19
            r2 = r20
            r3 = r21
            r7 = r25
            r8 = r27
            r9 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L1dd:
            return
    }

    public static final androidx.compose.material3.TooltipState TooltipState(boolean r1, boolean r2, androidx.compose.foundation.MutatorMutex r3) {
            androidx.compose.material3.TooltipStateImpl r0 = new androidx.compose.material3.TooltipStateImpl
            r0.<init>(r1, r2, r3)
            androidx.compose.material3.TooltipState r0 = (androidx.compose.material3.TooltipState) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.material3.TooltipState TooltipState$default(boolean r0, boolean r1, androidx.compose.foundation.MutatorMutex r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L5
            r0 = 0
        L5:
            r4 = r3 & 2
            if (r4 == 0) goto La
            r1 = 1
        La:
            r3 = r3 & 4
            if (r3 == 0) goto L14
            androidx.compose.material3.internal.BasicTooltipDefaults r2 = androidx.compose.material3.internal.BasicTooltipDefaults.INSTANCE
            androidx.compose.foundation.MutatorMutex r2 = r2.getGlobalMutatorMutex()
        L14:
            androidx.compose.material3.TooltipState r0 = TooltipState(r0, r1, r2)
            return r0
    }

    public static final androidx.compose.ui.Modifier animateTooltip(androidx.compose.ui.Modifier r2, androidx.compose.animation.core.Transition<java.lang.Boolean> r3) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.material3.TooltipKt$animateTooltip$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.material3.TooltipKt$animateTooltip$$inlined$debugInspectorInfo$1
            r0.<init>(r3)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            androidx.compose.material3.TooltipKt$animateTooltip$2 r1 = new androidx.compose.material3.TooltipKt$animateTooltip$2
            r1.<init>(r3)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.composed(r2, r0, r1)
            return r2
    }

    public static final float getActionLabelBottomPadding() {
            float r0 = androidx.compose.material3.TooltipKt.ActionLabelBottomPadding
            return r0
    }

    public static final float getActionLabelMinHeight() {
            float r0 = androidx.compose.material3.TooltipKt.ActionLabelMinHeight
            return r0
    }

    public static final float getHeightToSubheadFirstLine() {
            float r0 = androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine
            return r0
    }

    public static final androidx.compose.foundation.layout.PaddingValues getPlainTooltipContentPadding() {
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.material3.TooltipKt.PlainTooltipContentPadding
            return r0
    }

    public static final float getPlainTooltipMaxWidth() {
            float r0 = androidx.compose.material3.TooltipKt.PlainTooltipMaxWidth
            return r0
    }

    public static final float getRichTooltipHorizontalPadding() {
            float r0 = androidx.compose.material3.TooltipKt.RichTooltipHorizontalPadding
            return r0
    }

    public static final float getRichTooltipMaxWidth() {
            float r0 = androidx.compose.material3.TooltipKt.RichTooltipMaxWidth
            return r0
    }

    public static final float getSpacingBetweenTooltipAndAnchor() {
            float r0 = androidx.compose.material3.TooltipKt.SpacingBetweenTooltipAndAnchor
            return r0
    }

    public static final float getTooltipMinHeight() {
            float r0 = androidx.compose.material3.TooltipKt.TooltipMinHeight
            return r0
    }

    public static final float getTooltipMinWidth() {
            float r0 = androidx.compose.material3.TooltipKt.TooltipMinWidth
            return r0
    }

    public static final androidx.compose.material3.TooltipState rememberTooltipState(boolean r4, boolean r5, androidx.compose.foundation.MutatorMutex r6, androidx.compose.runtime.Composer r7, int r8, int r9) {
            java.lang.String r0 = "C(rememberTooltipState)436@18949L210:Tooltip.kt#uh7d8r"
            r1 = -1413230530(0xffffffffabc3d03e, float:-1.3913382E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            r0 = r9 & 1
            r2 = 0
            if (r0 == 0) goto Le
            r4 = r2
        Le:
            r0 = r9 & 2
            if (r0 == 0) goto L13
            r5 = r2
        L13:
            r9 = r9 & 4
            if (r9 == 0) goto L1d
            androidx.compose.material3.internal.BasicTooltipDefaults r6 = androidx.compose.material3.internal.BasicTooltipDefaults.INSTANCE
            androidx.compose.foundation.MutatorMutex r6 = r6.getGlobalMutatorMutex()
        L1d:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L29
            r9 = -1
            java.lang.String r0 = "androidx.compose.material3.rememberTooltipState (Tooltip.kt:436)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r9, r0)
        L29:
            r9 = -1281295952(0xffffffffb3a0f9b0, float:-7.4959985E-8)
            java.lang.String r0 = "CC(remember):Tooltip.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r9, r0)
            r9 = r8 & 112(0x70, float:1.57E-43)
            r9 = r9 ^ 48
            r0 = 32
            r1 = 1
            if (r9 <= r0) goto L40
            boolean r9 = r7.changed(r5)
            if (r9 != 0) goto L44
        L40:
            r9 = r8 & 48
            if (r9 != r0) goto L46
        L44:
            r9 = r1
            goto L47
        L46:
            r9 = r2
        L47:
            r0 = r8 & 896(0x380, float:1.256E-42)
            r0 = r0 ^ 384(0x180, float:5.38E-43)
            r3 = 256(0x100, float:3.59E-43)
            if (r0 <= r3) goto L55
            boolean r0 = r7.changed(r6)
            if (r0 != 0) goto L59
        L55:
            r8 = r8 & 384(0x180, float:5.38E-43)
            if (r8 != r3) goto L5a
        L59:
            r2 = r1
        L5a:
            r8 = r9 | r2
            java.lang.Object r9 = r7.rememberedValue()
            if (r8 != 0) goto L6a
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r9 != r8) goto L72
        L6a:
            androidx.compose.material3.TooltipStateImpl r9 = new androidx.compose.material3.TooltipStateImpl
            r9.<init>(r4, r5, r6)
            r7.updateRememberedValue(r9)
        L72:
            androidx.compose.material3.TooltipStateImpl r9 = (androidx.compose.material3.TooltipStateImpl) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L80
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L80:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.material3.TooltipState r9 = (androidx.compose.material3.TooltipState) r9
            return r9
    }

    public static final androidx.compose.ui.Modifier textVerticalPadding(androidx.compose.ui.Modifier r9, boolean r10, boolean r11) {
            r0 = 0
            r1 = 0
            if (r10 != 0) goto Le
            if (r11 != 0) goto Le
            float r10 = androidx.compose.material3.TooltipKt.PlainTooltipVerticalPadding
            r11 = 1
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.PaddingKt.m683paddingVpY3zN4$default(r9, r1, r10, r11, r0)
            goto L20
        Le:
            float r10 = androidx.compose.material3.TooltipKt.HeightFromSubheadToTextFirstLine
            r11 = 2
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.AlignmentLineKt.m536paddingFromBaselineVpY3zN4$default(r9, r10, r1, r11, r0)
            float r6 = androidx.compose.material3.TooltipKt.TextBottomPadding
            r7 = 7
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r2, r3, r4, r5, r6, r7, r8)
        L20:
            return r9
    }
}
