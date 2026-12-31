package androidx.compose.material3;
/* compiled from: NavigationDrawer.android.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a.\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\u0002\b\u0010H\u0001¢\u0006\u0002\u0010\u0011\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0005\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0016\u0010\u0007\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\b\u0010\u0003¨\u0006\u0012"}, d2 = {"PredictiveBackDrawerMaxScaleXDistanceGrow", "Landroidx/compose/ui/unit/Dp;", "getPredictiveBackDrawerMaxScaleXDistanceGrow", "()F", "F", "PredictiveBackDrawerMaxScaleXDistanceShrink", "getPredictiveBackDrawerMaxScaleXDistanceShrink", "PredictiveBackDrawerMaxScaleYDistance", "getPredictiveBackDrawerMaxScaleYDistance", "DrawerPredictiveBackHandler", "", "drawerState", "Landroidx/compose/material3/DrawerState;", "content", "Lkotlin/Function1;", "Landroidx/compose/material3/DrawerPredictiveBackState;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/material3/DrawerState;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NavigationDrawer_androidKt {
    private static final float PredictiveBackDrawerMaxScaleXDistanceGrow = 0.0f;
    private static final float PredictiveBackDrawerMaxScaleXDistanceShrink = 0.0f;
    private static final float PredictiveBackDrawerMaxScaleYDistance = 0.0f;

    static {
            r0 = 12
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.NavigationDrawer_androidKt.PredictiveBackDrawerMaxScaleXDistanceGrow = r0
            r0 = 24
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.NavigationDrawer_androidKt.PredictiveBackDrawerMaxScaleXDistanceShrink = r0
            r0 = 48
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.NavigationDrawer_androidKt.PredictiveBackDrawerMaxScaleYDistance = r0
            return
    }

    public static final void DrawerPredictiveBackHandler(androidx.compose.material3.DrawerState r22, kotlin.jvm.functions.Function3<? super androidx.compose.material3.DrawerPredictiveBackState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.Composer r24, int r25) {
            r9 = r22
            r10 = r23
            r11 = r25
            r0 = 1444817207(0x561e2937, float:4.3474963E13)
            r1 = r24
            androidx.compose.runtime.Composer r12 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(DrawerPredictiveBackHandler)P(1)45@1743L40,46@1800L24,47@1862L7,*51@2024L7,57@2337L1264,57@2285L1316,89@3644L99,89@3607L136,95@3749L34:NavigationDrawer.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r11 & 6
            r13 = 4
            if (r1 != 0) goto L24
            boolean r1 = r12.changed(r9)
            if (r1 == 0) goto L21
            r1 = r13
            goto L22
        L21:
            r1 = 2
        L22:
            r1 = r1 | r11
            goto L25
        L24:
            r1 = r11
        L25:
            r2 = r11 & 48
            if (r2 != 0) goto L35
            boolean r2 = r12.changedInstance(r10)
            if (r2 == 0) goto L32
            r2 = 32
            goto L34
        L32:
            r2 = 16
        L34:
            r1 = r1 | r2
        L35:
            r14 = r1
            r1 = r14 & 19
            r2 = 18
            if (r1 != r2) goto L49
            boolean r1 = r12.getSkipping()
            if (r1 != 0) goto L43
            goto L49
        L43:
            r12.skipToGroupEnd()
            r1 = r10
            goto L1ca
        L49:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L55
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.DrawerPredictiveBackHandler (NavigationDrawer.android.kt:44)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r14, r1, r2)
        L55:
            r0 = 228403032(0xd9d2758, float:9.685344E-31)
            java.lang.String r15 = "CC(remember):NavigationDrawer.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r15)
            java.lang.Object r0 = r12.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L71
            androidx.compose.material3.DrawerPredictiveBackState r0 = new androidx.compose.material3.DrawerPredictiveBackState
            r0.<init>()
            r12.updateRememberedValue(r0)
        L71:
            r8 = r0
            androidx.compose.material3.DrawerPredictiveBackState r8 = (androidx.compose.material3.DrawerPredictiveBackState) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r0 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r1 = "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            r0 = -954363344(0xffffffffc71d9230, float:-40338.188)
            java.lang.String r1 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            java.lang.Object r0 = r12.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto La4
            kotlin.coroutines.EmptyCoroutineContext r0 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            kotlinx.coroutines.CoroutineScope r0 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r0, r12)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r1 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r1.<init>(r0)
            r12.updateRememberedValue(r1)
            r0 = r1
        La4:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r0 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            kotlinx.coroutines.CoroutineScope r2 = r0.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r3)
            java.lang.Object r0 = r12.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.unit.LayoutDirection r4 = androidx.compose.ui.unit.LayoutDirection.Rtl
            r16 = 1
            if (r0 != r4) goto Lce
            r4 = r16
            goto Lcf
        Lce:
            r4 = 0
        Lcf:
            kotlin.jvm.internal.Ref$FloatRef r5 = new kotlin.jvm.internal.Ref$FloatRef
            r5.<init>()
            kotlin.jvm.internal.Ref$FloatRef r6 = new kotlin.jvm.internal.Ref$FloatRef
            r6.<init>()
            kotlin.jvm.internal.Ref$FloatRef r0 = new kotlin.jvm.internal.Ref$FloatRef
            r0.<init>()
            androidx.compose.runtime.ProvidableCompositionLocal r17 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            r7 = r17
            androidx.compose.runtime.CompositionLocal r7 = (androidx.compose.runtime.CompositionLocal) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r3)
            java.lang.Object r1 = r12.consume(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.unit.Density r1 = (androidx.compose.ui.unit.Density) r1
            float r3 = androidx.compose.material3.NavigationDrawer_androidKt.PredictiveBackDrawerMaxScaleXDistanceGrow
            float r3 = r1.mo373toPx0680j_4(r3)
            r5.element = r3
            float r3 = androidx.compose.material3.NavigationDrawer_androidKt.PredictiveBackDrawerMaxScaleXDistanceShrink
            float r3 = r1.mo373toPx0680j_4(r3)
            r6.element = r3
            float r3 = androidx.compose.material3.NavigationDrawer_androidKt.PredictiveBackDrawerMaxScaleYDistance
            float r1 = r1.mo373toPx0680j_4(r3)
            r0.element = r1
            boolean r7 = r22.isOpen()
            r1 = 228423264(0xd9d7660, float:9.70437E-31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r15)
            boolean r1 = r12.changed(r4)
            float r3 = r5.element
            boolean r3 = r12.changed(r3)
            r1 = r1 | r3
            float r3 = r6.element
            boolean r3 = r12.changed(r3)
            r1 = r1 | r3
            float r3 = r0.element
            boolean r3 = r12.changed(r3)
            r1 = r1 | r3
            boolean r3 = r12.changedInstance(r2)
            r1 = r1 | r3
            r3 = r14 & 14
            if (r3 != r13) goto L139
            r17 = r16
            goto L13b
        L139:
            r17 = 0
        L13b:
            r1 = r1 | r17
            java.lang.Object r13 = r12.rememberedValue()
            if (r1 != 0) goto L153
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r13 != r1) goto L14c
            goto L153
        L14c:
            r20 = r3
            r11 = r7
            r21 = r8
            r10 = 0
            goto L16f
        L153:
            androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1 r13 = new androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1
            r18 = 0
            r19 = r0
            r0 = r13
            r1 = r8
            r20 = r3
            r3 = r22
            r11 = r7
            r10 = 0
            r7 = r19
            r21 = r8
            r8 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateRememberedValue(r13)
        L16f:
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.activity.compose.PredictiveBackHandlerKt.PredictiveBackHandler(r11, r13, r12, r10, r10)
            boolean r0 = r22.isClosed()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 228463923(0xd9e1533, float:9.742605E-31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r15)
            r1 = r20
            r2 = 4
            if (r1 != r2) goto L18b
            goto L18d
        L18b:
            r16 = r10
        L18d:
            java.lang.Object r1 = r12.rememberedValue()
            if (r16 != 0) goto L19f
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r1 != r2) goto L19c
            goto L19f
        L19c:
            r3 = r21
            goto L1ac
        L19f:
            androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$3$1 r1 = new androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$3$1
            r2 = 0
            r3 = r21
            r1.<init>(r9, r3, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r12.updateRememberedValue(r1)
        L1ac:
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r0, r1, r12, r10)
            r0 = r14 & 112(0x70, float:1.57E-43)
            r0 = r0 | 6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = r23
            r1.invoke(r3, r12, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1ca
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1ca:
            androidx.compose.runtime.ScopeUpdateScope r0 = r12.endRestartGroup()
            if (r0 == 0) goto L1dc
            androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$4 r2 = new androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$4
            r3 = r25
            r2.<init>(r9, r1, r3)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.updateScope(r2)
        L1dc:
            return
    }

    public static final float getPredictiveBackDrawerMaxScaleXDistanceGrow() {
            float r0 = androidx.compose.material3.NavigationDrawer_androidKt.PredictiveBackDrawerMaxScaleXDistanceGrow
            return r0
    }

    public static final float getPredictiveBackDrawerMaxScaleXDistanceShrink() {
            float r0 = androidx.compose.material3.NavigationDrawer_androidKt.PredictiveBackDrawerMaxScaleXDistanceShrink
            return r0
    }

    public static final float getPredictiveBackDrawerMaxScaleYDistance() {
            float r0 = androidx.compose.material3.NavigationDrawer_androidKt.PredictiveBackDrawerMaxScaleYDistance
            return r0
    }
}
