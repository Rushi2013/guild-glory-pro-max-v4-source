package androidx.compose.material3.pulltorefresh;
/* compiled from: PullToRefresh.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JJ\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\n\u001a\u00020\u000b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\u000b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, d2 = {"Landroidx/compose/material3/pulltorefresh/PullToRefreshDefaults;", "", "()V", "Elevation", "Landroidx/compose/ui/unit/Dp;", "getElevation-D9Ej5fM", "()F", "F", "PositionalThreshold", "getPositionalThreshold-D9Ej5fM", "containerColor", "Landroidx/compose/ui/graphics/Color;", "getContainerColor", "(Landroidx/compose/runtime/Composer;I)J", "indicatorColor", "getIndicatorColor", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "Indicator", "", "state", "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "isRefreshing", "", "modifier", "Landroidx/compose/ui/Modifier;", "color", "threshold", "Indicator-2poqoh4", "(Landroidx/compose/material3/pulltorefresh/PullToRefreshState;ZLandroidx/compose/ui/Modifier;JJFLandroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PullToRefreshDefaults {
    public static final int $stable = 0;
    private static final float Elevation = 0.0f;
    public static final androidx.compose.material3.pulltorefresh.PullToRefreshDefaults INSTANCE = null;
    private static final float PositionalThreshold = 0.0f;
    private static final androidx.compose.ui.graphics.Shape shape = null;

    static {
            androidx.compose.material3.pulltorefresh.PullToRefreshDefaults r0 = new androidx.compose.material3.pulltorefresh.PullToRefreshDefaults
            r0.<init>()
            androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE = r0
            androidx.compose.foundation.shape.RoundedCornerShape r0 = androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()
            androidx.compose.ui.graphics.Shape r0 = (androidx.compose.ui.graphics.Shape) r0
            androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.shape = r0
            r0 = 80
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.PositionalThreshold = r0
            androidx.compose.material3.tokens.ElevationTokens r0 = androidx.compose.material3.tokens.ElevationTokens.INSTANCE
            float r0 = r0.m2855getLevel2D9Ej5fM()
            androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Elevation = r0
            return
    }

    private PullToRefreshDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: Indicator-2poqoh4  reason: not valid java name */
    public final void m2664Indicator2poqoh4(androidx.compose.material3.pulltorefresh.PullToRefreshState r24, boolean r25, androidx.compose.ui.Modifier r26, long r27, long r29, float r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
            r23 = this;
            r10 = r24
            r11 = r33
            r0 = -1076870256(0xffffffffbfd04390, float:-1.6270618)
            r1 = r32
            androidx.compose.runtime.Composer r12 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(Indicator)P(4,2,3,1:c#ui.graphics.Color,0:c#ui.graphics.Color,5:c#ui.unit.Dp)437@16566L14,438@16627L14,441@16704L1007:PullToRefresh.kt#djiw08"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r34 & 1
            if (r1 == 0) goto L19
            r1 = r11 | 6
            goto L29
        L19:
            r1 = r11 & 6
            if (r1 != 0) goto L28
            boolean r1 = r12.changed(r10)
            if (r1 == 0) goto L25
            r1 = 4
            goto L26
        L25:
            r1 = 2
        L26:
            r1 = r1 | r11
            goto L29
        L28:
            r1 = r11
        L29:
            r2 = r34 & 2
            if (r2 == 0) goto L32
            r1 = r1 | 48
            r13 = r25
            goto L44
        L32:
            r2 = r11 & 48
            r13 = r25
            if (r2 != 0) goto L44
            boolean r2 = r12.changed(r13)
            if (r2 == 0) goto L41
            r2 = 32
            goto L43
        L41:
            r2 = 16
        L43:
            r1 = r1 | r2
        L44:
            r2 = r34 & 4
            if (r2 == 0) goto L4b
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L5e
        L4b:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L5e
            r3 = r26
            boolean r4 = r12.changed(r3)
            if (r4 == 0) goto L5a
            r4 = 256(0x100, float:3.59E-43)
            goto L5c
        L5a:
            r4 = 128(0x80, float:1.8E-43)
        L5c:
            r1 = r1 | r4
            goto L60
        L5e:
            r3 = r26
        L60:
            r4 = r11 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L79
            r4 = r34 & 8
            if (r4 != 0) goto L73
            r4 = r27
            boolean r6 = r12.changed(r4)
            if (r6 == 0) goto L75
            r6 = 2048(0x800, float:2.87E-42)
            goto L77
        L73:
            r4 = r27
        L75:
            r6 = 1024(0x400, float:1.435E-42)
        L77:
            r1 = r1 | r6
            goto L7b
        L79:
            r4 = r27
        L7b:
            r6 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L94
            r6 = r34 & 16
            if (r6 != 0) goto L8e
            r6 = r29
            boolean r8 = r12.changed(r6)
            if (r8 == 0) goto L90
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L92
        L8e:
            r6 = r29
        L90:
            r8 = 8192(0x2000, float:1.148E-41)
        L92:
            r1 = r1 | r8
            goto L96
        L94:
            r6 = r29
        L96:
            r8 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 & r11
            if (r8 != 0) goto Lb0
            r8 = r34 & 32
            if (r8 != 0) goto Laa
            r8 = r31
            boolean r9 = r12.changed(r8)
            if (r9 == 0) goto Lac
            r9 = 131072(0x20000, float:1.83671E-40)
            goto Lae
        Laa:
            r8 = r31
        Lac:
            r9 = 65536(0x10000, float:9.1835E-41)
        Lae:
            r1 = r1 | r9
            goto Lb2
        Lb0:
            r8 = r31
        Lb2:
            r9 = r34 & 64
            r14 = 1572864(0x180000, float:2.204052E-39)
            if (r9 == 0) goto Lbc
            r1 = r1 | r14
            r14 = r23
            goto Lce
        Lbc:
            r9 = r11 & r14
            r14 = r23
            if (r9 != 0) goto Lce
            boolean r9 = r12.changed(r14)
            if (r9 == 0) goto Lcb
            r9 = 1048576(0x100000, float:1.469368E-39)
            goto Lcd
        Lcb:
            r9 = 524288(0x80000, float:7.34684E-40)
        Lcd:
            r1 = r1 | r9
        Lce:
            r9 = 599187(0x92493, float:8.3964E-40)
            r9 = r9 & r1
            r15 = 599186(0x92492, float:8.39638E-40)
            if (r9 != r15) goto Le7
            boolean r9 = r12.getSkipping()
            if (r9 != 0) goto Lde
            goto Le7
        Lde:
            r12.skipToGroupEnd()
            r9 = r8
            r7 = r6
            r5 = r4
            r4 = r3
            goto L274
        Le7:
            r12.startDefaults()
            r9 = r11 & 1
            r15 = -458753(0xfffffffffff8ffff, float:NaN)
            r16 = -57345(0xffffffffffff1fff, float:NaN)
            r8 = 6
            if (r9 == 0) goto L115
            boolean r9 = r12.getDefaultsInvalid()
            if (r9 == 0) goto Lfc
            goto L115
        Lfc:
            r12.skipToGroupEnd()
            r2 = r34 & 8
            if (r2 == 0) goto L105
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
        L105:
            r2 = r34 & 16
            if (r2 == 0) goto L10b
            r1 = r1 & r16
        L10b:
            r2 = r34 & 32
            if (r2 == 0) goto L110
            r1 = r1 & r15
        L110:
            r18 = r31
            r9 = r1
            r15 = r3
            goto L146
        L115:
            if (r2 == 0) goto L11c
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L11d
        L11c:
            r2 = r3
        L11d:
            r3 = r34 & 8
            if (r3 == 0) goto L12a
            androidx.compose.material3.pulltorefresh.PullToRefreshDefaults r3 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE
            long r3 = r3.getContainerColor(r12, r8)
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
            r4 = r3
        L12a:
            r3 = r34 & 16
            if (r3 == 0) goto L136
            androidx.compose.material3.pulltorefresh.PullToRefreshDefaults r3 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE
            long r6 = r3.getIndicatorColor(r12, r8)
            r1 = r1 & r16
        L136:
            r3 = r34 & 32
            if (r3 == 0) goto L142
            float r3 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.PositionalThreshold
            r1 = r1 & r15
            r9 = r1
            r15 = r2
            r18 = r3
            goto L146
        L142:
            r18 = r31
            r9 = r1
            r15 = r2
        L146:
            r16 = r4
            r5 = r6
            r12.endDefaults()
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L158
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator (PullToRefresh.kt:440)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r9, r1, r2)
        L158:
            r19 = 40
            r20 = 0
            r4 = 0
            r7 = 0
            r0 = r15
            r1 = r24
            r2 = r25
            r3 = r18
            r21 = r5
            r5 = r16
            r8 = r19
            r19 = r9
            r9 = r20
            androidx.compose.ui.Modifier r0 = androidx.compose.material3.pulltorefresh.PullToRefreshKt.m2680pullToRefreshIndicatorwUdLESc$default(r0, r1, r2, r3, r4, r5, r7, r8, r9)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenter()
            r2 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r3)
            r2 = 0
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r1, r2)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r3, r4)
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r12, r2)
            androidx.compose.runtime.CompositionLocalMap r4 = r12.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r12, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r7 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r6, r7)
            androidx.compose.runtime.Applier r6 = r12.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L1b3
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1b3:
            r12.startReusableNode()
            boolean r6 = r12.getInserting()
            if (r6 == 0) goto L1c0
            r12.createNode(r5)
            goto L1c3
        L1c0:
            r12.useNode()
        L1c3:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r1, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r4 = r5.getInserting()
            if (r4 != 0) goto L1f3
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L201
        L1f3:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.apply(r3, r1)
        L201:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r0, r1)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r1 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 396611011(0x17a3cdc3, float:1.058557E-24)
            java.lang.String r1 = "C454@17197L504,451@17052L649:PullToRefresh.kt#djiw08"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r25)
            r0 = 100
            r3 = 0
            r4 = 6
            androidx.compose.animation.core.TweenSpec r0 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r0, r2, r3, r4, r3)
            r3 = r0
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1$1 r0 = new androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1$1
            r8 = r21
            r0.<init>(r8, r10)
            r2 = 54
            r4 = 167807595(0xa008a6b, float:6.189009E-33)
            r5 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r4, r5, r0, r12, r2)
            r5 = r0
            kotlin.jvm.functions.Function3 r5 = (kotlin.jvm.functions.Function3) r5
            int r0 = r19 >> 3
            r0 = r0 & 14
            r7 = r0 | 24960(0x6180, float:3.4976E-41)
            r0 = 10
            r2 = 0
            r4 = 0
            r6 = r12
            r19 = r8
            r8 = r0
            androidx.compose.animation.CrossfadeKt.Crossfade(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r12.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L26d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L26d:
            r4 = r15
            r5 = r16
            r9 = r18
            r7 = r19
        L274:
            androidx.compose.runtime.ScopeUpdateScope r12 = r12.endRestartGroup()
            if (r12 == 0) goto L28f
            androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$2 r15 = new androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$2
            r0 = r15
            r1 = r23
            r2 = r24
            r3 = r25
            r10 = r33
            r11 = r34
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r10, r11)
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            r12.updateScope(r15)
        L28f:
            return
    }

    public final long getContainerColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C419@15907L11:PullToRefresh.kt#djiw08"
            r1 = 1066257972(0x3f8dce34, float:1.1078553)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.<get-containerColor> (PullToRefresh.kt:419)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            long r0 = r5.m1598getSurfaceContainerHigh0d7_KjU()
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    /* renamed from: getElevation-D9Ej5fM  reason: not valid java name */
    public final float m2665getElevationD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Elevation
            return r0
    }

    public final long getIndicatorColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C423@16068L11:PullToRefresh.kt#djiw08"
            r1 = -1441334156(0xffffffffaa16fc74, float:-1.3410264E-13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.<get-indicatorColor> (PullToRefresh.kt:423)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            long r0 = r5.m1585getOnSurfaceVariant0d7_KjU()
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    /* renamed from: getPositionalThreshold-D9Ej5fM  reason: not valid java name */
    public final float m2666getPositionalThresholdD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.PositionalThreshold
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getShape() {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.shape
            return r0
    }
}
