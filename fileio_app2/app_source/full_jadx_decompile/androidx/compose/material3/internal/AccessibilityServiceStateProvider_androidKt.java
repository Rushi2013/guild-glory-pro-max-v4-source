package androidx.compose.material3.internal;
/* compiled from: AccessibilityServiceStateProvider.android.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a;\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0003¢\u0006\u0002\u0010\u000b\u001a'\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0001¢\u0006\u0002\u0010\u0011\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"SwitchAccessActivityName", "", "ObserveState", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "handleEvent", "Lkotlin/Function1;", "Landroidx/lifecycle/Lifecycle$Event;", "onDispose", "Lkotlin/Function0;", "(Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "rememberAccessibilityServiceState", "Landroidx/compose/runtime/State;", "", "listenToTouchExplorationState", "listenToSwitchAccessState", "(ZZLandroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AccessibilityServiceStateProvider_androidKt {
    private static final java.lang.String SwitchAccessActivityName = "SwitchAccess";

    private static final void ObserveState(androidx.lifecycle.LifecycleOwner r8, kotlin.jvm.functions.Function1<? super androidx.lifecycle.Lifecycle.Event, kotlin.Unit> r9, kotlin.jvm.functions.Function0<kotlin.Unit> r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
            r0 = -1868327245(0xffffffff90a396b3, float:-6.452435E-29)
            androidx.compose.runtime.Composer r11 = r11.startRestartGroup(r0)
            java.lang.String r1 = "C(ObserveState)P(1)75@2842L259,75@2809L292:AccessibilityServiceStateProvider.android.kt#mqatfk"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r13 & 1
            if (r1 == 0) goto L13
            r1 = r12 | 6
            goto L23
        L13:
            r1 = r12 & 6
            if (r1 != 0) goto L22
            boolean r1 = r11.changedInstance(r8)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r12
            goto L23
        L22:
            r1 = r12
        L23:
            r2 = r13 & 2
            r3 = 32
            if (r2 == 0) goto L2c
            r1 = r1 | 48
            goto L3b
        L2c:
            r4 = r12 & 48
            if (r4 != 0) goto L3b
            boolean r4 = r11.changedInstance(r9)
            if (r4 == 0) goto L38
            r4 = r3
            goto L3a
        L38:
            r4 = 16
        L3a:
            r1 = r1 | r4
        L3b:
            r4 = r13 & 4
            r5 = 256(0x100, float:3.59E-43)
            if (r4 == 0) goto L44
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L53
        L44:
            r6 = r12 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L53
            boolean r6 = r11.changedInstance(r10)
            if (r6 == 0) goto L50
            r6 = r5
            goto L52
        L50:
            r6 = 128(0x80, float:1.8E-43)
        L52:
            r1 = r1 | r6
        L53:
            r6 = r1 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r6 != r7) goto L66
            boolean r6 = r11.getSkipping()
            if (r6 != 0) goto L60
            goto L66
        L60:
            r11.skipToGroupEnd()
        L63:
            r3 = r9
            r4 = r10
            goto Lc7
        L66:
            if (r2 == 0) goto L6c
            androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$ObserveState$1 r9 = androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$ObserveState$1.INSTANCE
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
        L6c:
            if (r4 == 0) goto L72
            androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$ObserveState$2 r10 = androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$ObserveState$2.INSTANCE
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
        L72:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L7e
            r2 = -1
            java.lang.String r4 = "androidx.compose.material3.internal.ObserveState (AccessibilityServiceStateProvider.android.kt:74)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r4)
        L7e:
            r0 = 1591666214(0x5edee626, float:8.0307835E18)
            java.lang.String r2 = "CC(remember):AccessibilityServiceStateProvider.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r2)
            r0 = r1 & 112(0x70, float:1.57E-43)
            r2 = 0
            r4 = 1
            if (r0 != r3) goto L8e
            r0 = r4
            goto L8f
        L8e:
            r0 = r2
        L8f:
            boolean r3 = r11.changedInstance(r8)
            r0 = r0 | r3
            r3 = r1 & 896(0x380, float:1.256E-42)
            if (r3 != r5) goto L99
            r2 = r4
        L99:
            r0 = r0 | r2
            java.lang.Object r2 = r11.rememberedValue()
            if (r0 != 0) goto La8
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto Lb3
        La8:
            androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$ObserveState$3$1 r0 = new androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$ObserveState$3$1
            r0.<init>(r8, r9, r10)
            r2 = r0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r11.updateRememberedValue(r2)
        Lb3:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r0 = r1 & 14
            androidx.compose.runtime.EffectsKt.DisposableEffect(r8, r2, r11, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L63
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L63
        Lc7:
            androidx.compose.runtime.ScopeUpdateScope r9 = r11.endRestartGroup()
            if (r9 == 0) goto Ldb
            androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$ObserveState$4 r10 = new androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$ObserveState$4
            r1 = r10
            r2 = r8
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        Ldb:
            return
    }

    public static final /* synthetic */ void access$ObserveState(androidx.lifecycle.LifecycleOwner r0, kotlin.jvm.functions.Function1 r1, kotlin.jvm.functions.Function0 r2, androidx.compose.runtime.Composer r3, int r4, int r5) {
            ObserveState(r0, r1, r2, r3, r4, r5)
            return
    }

    public static final androidx.compose.runtime.State<java.lang.Boolean> rememberAccessibilityServiceState(boolean r11, boolean r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            java.lang.String r0 = "C(rememberAccessibilityServiceState)P(1)47@1997L7,52@2152L157,57@2374L7,58@2405L144,63@2571L45,56@2315L307:AccessibilityServiceStateProvider.android.kt#mqatfk"
            r1 = -1771705152(0xffffffff9665ecc0, float:-1.8573178E-25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            r0 = r15 & 1
            r2 = 1
            if (r0 == 0) goto Le
            r11 = r2
        Le:
            r15 = r15 & 2
            if (r15 == 0) goto L13
            r12 = r2
        L13:
            boolean r15 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r15 == 0) goto L1f
            r15 = -1
            java.lang.String r0 = "androidx.compose.material3.internal.rememberAccessibilityServiceState (AccessibilityServiceStateProvider.android.kt:46)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r15, r0)
        L1f:
            androidx.compose.runtime.ProvidableCompositionLocal r15 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            androidx.compose.runtime.CompositionLocal r15 = (androidx.compose.runtime.CompositionLocal) r15
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r1)
            java.lang.Object r15 = r13.consume(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            android.content.Context r15 = (android.content.Context) r15
            java.lang.String r3 = "accessibility"
            java.lang.Object r15 = r15.getSystemService(r3)
            java.lang.String r3 = "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r15, r3)
            android.view.accessibility.AccessibilityManager r15 = (android.view.accessibility.AccessibilityManager) r15
            r3 = 18334252(0x117c22c, float:2.787363E-38)
            java.lang.String r4 = "CC(remember):AccessibilityServiceStateProvider.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r3, r4)
            r3 = r14 & 14
            r3 = r3 ^ 6
            r5 = 0
            r6 = 4
            if (r3 <= r6) goto L59
            boolean r3 = r13.changed(r11)
            if (r3 != 0) goto L5d
        L59:
            r3 = r14 & 6
            if (r3 != r6) goto L5f
        L5d:
            r3 = r2
            goto L60
        L5f:
            r3 = r5
        L60:
            r6 = r14 & 112(0x70, float:1.57E-43)
            r6 = r6 ^ 48
            r7 = 32
            if (r6 <= r7) goto L6e
            boolean r6 = r13.changed(r12)
            if (r6 != 0) goto L74
        L6e:
            r14 = r14 & 48
            if (r14 != r7) goto L73
            goto L74
        L73:
            r2 = r5
        L74:
            r14 = r3 | r2
            java.lang.Object r2 = r13.rememberedValue()
            if (r14 != 0) goto L84
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r2 != r14) goto L8c
        L84:
            androidx.compose.material3.internal.Listener r2 = new androidx.compose.material3.internal.Listener
            r2.<init>(r11, r12)
            r13.updateRememberedValue(r2)
        L8c:
            androidx.compose.material3.internal.Listener r2 = (androidx.compose.material3.internal.Listener) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ProvidableCompositionLocal r11 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r11 = (androidx.compose.runtime.CompositionLocal) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r1)
            java.lang.Object r11 = r13.consume(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r5 = r11
            androidx.lifecycle.LifecycleOwner r5 = (androidx.lifecycle.LifecycleOwner) r5
            r11 = 18342335(0x117e1bf, float:2.7896285E-38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r11, r4)
            boolean r11 = r13.changed(r2)
            boolean r12 = r13.changedInstance(r15)
            r11 = r11 | r12
            java.lang.Object r12 = r13.rememberedValue()
            if (r11 != 0) goto Lc1
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto Lcc
        Lc1:
            androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$rememberAccessibilityServiceState$1$1 r11 = new androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$rememberAccessibilityServiceState$1$1
            r11.<init>(r2, r15)
            r12 = r11
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            r13.updateRememberedValue(r12)
        Lcc:
            r6 = r12
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r11 = 18347548(0x117f61c, float:2.7910895E-38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r11, r4)
            boolean r11 = r13.changed(r2)
            boolean r12 = r13.changedInstance(r15)
            r11 = r11 | r12
            java.lang.Object r12 = r13.rememberedValue()
            if (r11 != 0) goto Lef
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto Lfa
        Lef:
            androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$rememberAccessibilityServiceState$2$1 r11 = new androidx.compose.material3.internal.AccessibilityServiceStateProvider_androidKt$rememberAccessibilityServiceState$2$1
            r11.<init>(r2, r15)
            r12 = r11
            kotlin.jvm.functions.Function0 r12 = (kotlin.jvm.functions.Function0) r12
            r13.updateRememberedValue(r12)
        Lfa:
            r7 = r12
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r9 = 0
            r10 = 0
            r8 = r13
            ObserveState(r5, r6, r7, r8, r9, r10)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L10f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L10f:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.State r2 = (androidx.compose.runtime.State) r2
            return r2
    }
}
