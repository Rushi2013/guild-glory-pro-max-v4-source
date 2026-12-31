package androidx.compose.foundation.layout;
/* compiled from: WindowInsetsConnection.android.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\f\u0010\u0014\u001a\u00020\u0015*\u00020\u0015H\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, d2 = {"DecelMinusOne", "", "DecelerationRate", "EndTension", "", "GravityEarth", "InchesPerMeter", "Inflection", "P1", "P2", "PlatformFlingScrollFriction", "StartTension", "rememberWindowInsetsConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "windowInsets", "Landroidx/compose/foundation/layout/AndroidWindowInsets;", "side", "Landroidx/compose/foundation/layout/WindowInsetsSides;", "rememberWindowInsetsConnection-VRgvIgI", "(Landroidx/compose/foundation/layout/AndroidWindowInsets;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "imeNestedScroll", "Landroidx/compose/ui/Modifier;", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WindowInsetsConnection_androidKt {
    private static final double DecelMinusOne = 0.0d;
    private static final double DecelerationRate = 0.0d;
    private static final float EndTension = 1.0f;
    private static final float GravityEarth = 9.80665f;
    private static final float InchesPerMeter = 39.37f;
    private static final float Inflection = 0.35f;
    private static final float P1 = 0.175f;
    private static final float P2 = 0.35000002f;
    private static final float PlatformFlingScrollFriction = 0.0f;
    private static final float StartTension = 0.5f;

    static {
            float r0 = android.view.ViewConfiguration.getScrollFriction()
            androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.PlatformFlingScrollFriction = r0
            r0 = 4605200834963974390(0x3fe8f5c28f5c28f6, double:0.78)
            double r0 = java.lang.Math.log(r0)
            r2 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r2 = java.lang.Math.log(r2)
            double r0 = r0 / r2
            androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.DecelerationRate = r0
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = r0 - r2
            androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.DecelMinusOne = r0
            return
    }

    public static final /* synthetic */ double access$getDecelMinusOne$p() {
            double r0 = androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.DecelMinusOne
            return r0
    }

    public static final /* synthetic */ double access$getDecelerationRate$p() {
            double r0 = androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.DecelerationRate
            return r0
    }

    public static final /* synthetic */ float access$getPlatformFlingScrollFriction$p() {
            float r0 = androidx.compose.foundation.layout.WindowInsetsConnection_androidKt.PlatformFlingScrollFriction
            return r0
    }

    public static final androidx.compose.ui.Modifier imeNestedScroll(androidx.compose.ui.Modifier r2) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 >= r1) goto L7
            return r2
        L7:
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L15
            androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$imeNestedScroll$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$imeNestedScroll$$inlined$debugInspectorInfo$1
            r0.<init>()
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L19
        L15:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L19:
            androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$imeNestedScroll$2 r1 = androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$imeNestedScroll$2.INSTANCE
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.composed(r2, r0, r1)
            return r2
    }

    /* renamed from: rememberWindowInsetsConnection-VRgvIgI  reason: not valid java name */
    public static final androidx.compose.ui.input.nestedscroll.NestedScrollConnection m749rememberWindowInsetsConnectionVRgvIgI(androidx.compose.foundation.layout.AndroidWindowInsets r6, int r7, androidx.compose.runtime.Composer r8, int r9) {
            r0 = -1011341039(0xffffffffc3b82911, float:-368.32083)
            r8.startReplaceGroup(r0)
            java.lang.String r1 = "C(rememberWindowInsetsConnection)P(1,0:c#foundation.layout.WindowInsetsSides)112@4564L7,114@4677L7,115@4716L7,116@4745L149,119@4928L70,119@4899L99:WindowInsetsConnection.android.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.foundation.layout.rememberWindowInsetsConnection (WindowInsetsConnection.android.kt:108)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r9, r1, r2)
        L17:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 >= r1) goto L2e
            androidx.compose.foundation.layout.DoNothingNestedScrollConnection r6 = androidx.compose.foundation.layout.DoNothingNestedScrollConnection.INSTANCE
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            r8.endReplaceGroup()
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r6 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) r6
            return r6
        L2e:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r2)
            java.lang.Object r0 = r8.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.ui.unit.LayoutDirection r0 = (androidx.compose.ui.unit.LayoutDirection) r0
            androidx.compose.foundation.layout.SideCalculator$Companion r3 = androidx.compose.foundation.layout.SideCalculator.Companion
            androidx.compose.foundation.layout.SideCalculator r7 = r3.m709chooseCalculatorni1skBw(r7, r0)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r2)
            java.lang.Object r0 = r8.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            android.view.View r0 = (android.view.View) r0
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r2)
            java.lang.Object r1 = r8.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.ui.unit.Density r1 = (androidx.compose.ui.unit.Density) r1
            r2 = 786091504(0x2edacdf0, float:9.950074E-11)
            java.lang.String r3 = "CC(remember):WindowInsetsConnection.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r2, r3)
            r2 = r9 & 14
            r2 = r2 ^ 6
            r4 = 0
            r5 = 4
            if (r2 <= r5) goto L85
            boolean r2 = r8.changed(r6)
            if (r2 != 0) goto L89
        L85:
            r9 = r9 & 6
            if (r9 != r5) goto L8b
        L89:
            r9 = 1
            goto L8c
        L8b:
            r9 = r4
        L8c:
            boolean r2 = r8.changed(r0)
            r9 = r9 | r2
            boolean r2 = r8.changed(r7)
            r9 = r9 | r2
            boolean r2 = r8.changed(r1)
            r9 = r9 | r2
            java.lang.Object r2 = r8.rememberedValue()
            if (r9 != 0) goto La9
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r2 != r9) goto Lb1
        La9:
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r2 = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection
            r2.<init>(r6, r0, r7, r1)
            r8.updateRememberedValue(r2)
        Lb1:
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r2 = (androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r6 = 786097281(0x2edae481, float:9.954083E-11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r6, r3)
            boolean r6 = r8.changedInstance(r2)
            java.lang.Object r7 = r8.rememberedValue()
            if (r6 != 0) goto Lce
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r7 != r6) goto Ld9
        Lce:
            androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$rememberWindowInsetsConnection$1$1 r6 = new androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$rememberWindowInsetsConnection$1$1
            r6.<init>(r2)
            r7 = r6
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r8.updateRememberedValue(r7)
        Ld9:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r2, r7, r8, r4)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto Lea
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lea:
            r8.endReplaceGroup()
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r2 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) r2
            return r2
    }
}
