package androidx.compose.runtime;
/* compiled from: Effects.kt */
@kotlin.Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010\u0005\u001a\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u000b\u001a0\u0010\u0005\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u000e\u001a:\u0010\u0005\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u0010\u001aD\u0010\u0005\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u0012\u001a>\u0010\u0005\u001a\u00020\u00062\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0\u0014\"\u0004\u0018\u00010\r2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u0015\u001aT\u0010\u0016\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\r2'\u0010\u0017\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0018¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u001b\u001aJ\u0010\u0016\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2'\u0010\u0017\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0018¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u001c\u001a@\u0010\u0016\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\r2'\u0010\u0017\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0018¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u001d\u001aN\u0010\u0016\u001a\u00020\u00062\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0\u0014\"\u0004\u0018\u00010\r2'\u0010\u0017\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0018¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u001e\u001a6\u0010\u0016\u001a\u00020\u00062'\u0010\u0017\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001a\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0018¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u001f\u001a\u001b\u0010 \u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060!H\u0007¢\u0006\u0002\u0010\"\u001a\u0018\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001\u001a#\u0010(\u001a\u00020\u00192\u0013\b\u0006\u0010)\u001a\r\u0012\u0004\u0012\u00020%0!¢\u0006\u0002\b*H\u0087\b¢\u0006\u0002\u0010+\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"DisposableEffectNoParamError", "", "InternalDisposableEffectScope", "Landroidx/compose/runtime/DisposableEffectScope;", "LaunchedEffectNoParamError", "DisposableEffect", "", "effect", "Lkotlin/Function1;", "Landroidx/compose/runtime/DisposableEffectResult;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "key1", "", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "key2", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "key3", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "keys", "", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "LaunchedEffect", "block", "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "SideEffect", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "createCompositionCoroutineScope", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "composer", "Landroidx/compose/runtime/Composer;", "rememberCoroutineScope", "getContext", "Landroidx/compose/runtime/DisallowComposableCalls;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Lkotlinx/coroutines/CoroutineScope;", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class EffectsKt {
    private static final java.lang.String DisposableEffectNoParamError = "DisposableEffect must provide one or more 'key' parameters that define the identity of the DisposableEffect and determine when its previous effect should be disposed and a new effect started for the new key.";
    private static final androidx.compose.runtime.DisposableEffectScope InternalDisposableEffectScope = null;
    private static final java.lang.String LaunchedEffectNoParamError = "LaunchedEffect must provide one or more 'key' parameters that define the identity of the LaunchedEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";

    static {
            androidx.compose.runtime.DisposableEffectScope r0 = new androidx.compose.runtime.DisposableEffectScope
            r0.<init>()
            androidx.compose.runtime.EffectsKt.InternalDisposableEffectScope = r0
            return
    }

    public static final void DisposableEffect(java.lang.Object r3, java.lang.Object r4, java.lang.Object r5, kotlin.jvm.functions.Function1<? super androidx.compose.runtime.DisposableEffectScope, ? extends androidx.compose.runtime.DisposableEffectResult> r6, androidx.compose.runtime.Composer r7, int r8) {
            java.lang.String r0 = "C(DisposableEffect)P(1,2,3)237@10087L59:Effects.kt#9igjgp"
            r1 = -1239538271(0xffffffffb61e25a1, float:-2.3565738E-6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.DisposableEffect (Effects.kt:236)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r0, r2)
        L14:
            r8 = 1176328163(0x461d57e3, float:10069.972)
            java.lang.String r0 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r8, r0)
            boolean r3 = r7.changed(r3)
            boolean r4 = r7.changed(r4)
            r3 = r3 | r4
            boolean r4 = r7.changed(r5)
            r3 = r3 | r4
            java.lang.Object r4 = r7.rememberedValue()
            if (r3 != 0) goto L38
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L40
        L38:
            androidx.compose.runtime.DisposableEffectImpl r4 = new androidx.compose.runtime.DisposableEffectImpl
            r4.<init>(r6)
            r7.updateRememberedValue(r4)
        L40:
            androidx.compose.runtime.DisposableEffectImpl r4 = (androidx.compose.runtime.DisposableEffectImpl) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L4e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4e:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            return
    }

    public static final void DisposableEffect(java.lang.Object r3, java.lang.Object r4, kotlin.jvm.functions.Function1<? super androidx.compose.runtime.DisposableEffectScope, ? extends androidx.compose.runtime.DisposableEffectResult> r5, androidx.compose.runtime.Composer r6, int r7) {
            java.lang.String r0 = "C(DisposableEffect)P(1,2)196@8163L53:Effects.kt#9igjgp"
            r1 = 1429097729(0x552e4d01, float:1.197786E13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.DisposableEffect (Effects.kt:195)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r7, r0, r2)
        L14:
            r7 = 1176266589(0x461c675d, float:10009.841)
            java.lang.String r0 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r7, r0)
            boolean r3 = r6.changed(r3)
            boolean r4 = r6.changed(r4)
            r3 = r3 | r4
            java.lang.Object r4 = r6.rememberedValue()
            if (r3 != 0) goto L33
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L3b
        L33:
            androidx.compose.runtime.DisposableEffectImpl r4 = new androidx.compose.runtime.DisposableEffectImpl
            r4.<init>(r5)
            r6.updateRememberedValue(r4)
        L3b:
            androidx.compose.runtime.DisposableEffectImpl r4 = (androidx.compose.runtime.DisposableEffectImpl) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L49
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L49:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            return
    }

    public static final void DisposableEffect(java.lang.Object r3, kotlin.jvm.functions.Function1<? super androidx.compose.runtime.DisposableEffectScope, ? extends androidx.compose.runtime.DisposableEffectResult> r4, androidx.compose.runtime.Composer r5, int r6) {
            java.lang.String r0 = "C(DisposableEffect)P(1)156@6277L47:Effects.kt#9igjgp"
            r1 = -1371986847(0xffffffffae392461, float:-4.209644E-11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.DisposableEffect (Effects.kt:155)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r6, r0, r2)
        L14:
            r6 = 1176206231(0x461b7b97, float:9950.897)
            java.lang.String r0 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r6, r0)
            boolean r3 = r5.changed(r3)
            java.lang.Object r6 = r5.rememberedValue()
            if (r3 != 0) goto L2e
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r6 != r3) goto L36
        L2e:
            androidx.compose.runtime.DisposableEffectImpl r6 = new androidx.compose.runtime.DisposableEffectImpl
            r6.<init>(r4)
            r5.updateRememberedValue(r6)
        L36:
            androidx.compose.runtime.DisposableEffectImpl r6 = (androidx.compose.runtime.DisposableEffectImpl) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L44
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L44:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "DisposableEffect must provide one or more 'key' parameters that define the identity of the DisposableEffect and determine when its previous effect should be disposed and a new effect started for the new key.")
    public static final void DisposableEffect(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.DisposableEffectScope, ? extends androidx.compose.runtime.DisposableEffectResult> r1, androidx.compose.runtime.Composer r2, int r3) {
            java.lang.String r1 = "C(DisposableEffect):Effects.kt#9igjgp"
            r0 = -904483903(0xffffffffca16abc1, float:-2468592.2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L14
            r1 = -1
            java.lang.String r2 = "androidx.compose.runtime.DisposableEffect (Effects.kt:119)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r1, r2)
        L14:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "DisposableEffect must provide one or more 'key' parameters that define the identity of the DisposableEffect and determine when its previous effect should be disposed and a new effect started for the new key."
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public static final void DisposableEffect(java.lang.Object[] r3, kotlin.jvm.functions.Function1<? super androidx.compose.runtime.DisposableEffectScope, ? extends androidx.compose.runtime.DisposableEffectResult> r4, androidx.compose.runtime.Composer r5, int r6) {
            java.lang.String r0 = "C(DisposableEffect)P(1)277@11983L48:Effects.kt#9igjgp"
            r1 = -1307627122(0xffffffffb20f318e, float:-8.334963E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.DisposableEffect (Effects.kt:276)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r6, r0, r2)
        L14:
            int r6 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r6)
            r6 = -568225417(0xffffffffde219177, float:-2.9105543E18)
            java.lang.String r0 = "CC(remember)P(1):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r6, r0)
            int r6 = r3.length
            r0 = 0
            r1 = r0
        L24:
            if (r0 >= r6) goto L30
            r2 = r3[r0]
            boolean r2 = r5.changed(r2)
            r1 = r1 | r2
            int r0 = r0 + 1
            goto L24
        L30:
            java.lang.Object r3 = r5.rememberedValue()
            if (r1 != 0) goto L3e
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r3 != r6) goto L46
        L3e:
            androidx.compose.runtime.DisposableEffectImpl r3 = new androidx.compose.runtime.DisposableEffectImpl
            r3.<init>(r4)
            r5.updateRememberedValue(r3)
        L46:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L52
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L52:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            return
    }

    public static final void LaunchedEffect(java.lang.Object r3, java.lang.Object r4, java.lang.Object r5, kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r6, androidx.compose.runtime.Composer r7, int r8) {
            java.lang.String r0 = "C(LaunchedEffect)P(1,2,3)386@16393L70:Effects.kt#9igjgp"
            r1 = -54093371(0xfffffffffcc699c5, float:-8.249549E36)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.LaunchedEffect (Effects.kt:384)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r0, r2)
        L14:
            kotlin.coroutines.CoroutineContext r8 = r7.getApplyCoroutineContext()
            r0 = 2065030688(0x7b15de20, float:7.781575E35)
            java.lang.String r1 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            boolean r3 = r7.changed(r3)
            boolean r4 = r7.changed(r4)
            r3 = r3 | r4
            boolean r4 = r7.changed(r5)
            r3 = r3 | r4
            java.lang.Object r4 = r7.rememberedValue()
            if (r3 != 0) goto L3c
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L44
        L3c:
            androidx.compose.runtime.LaunchedEffectImpl r4 = new androidx.compose.runtime.LaunchedEffectImpl
            r4.<init>(r8, r6)
            r7.updateRememberedValue(r4)
        L44:
            androidx.compose.runtime.LaunchedEffectImpl r4 = (androidx.compose.runtime.LaunchedEffectImpl) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L52
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L52:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            return
    }

    public static final void LaunchedEffect(java.lang.Object r3, java.lang.Object r4, kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r5, androidx.compose.runtime.Composer r6, int r7) {
            java.lang.String r0 = "C(LaunchedEffect)P(1,2)362@15355L64:Effects.kt#9igjgp"
            r1 = 590241125(0x232e5d65, float:9.452336E-18)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.LaunchedEffect (Effects.kt:360)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r7, r0, r2)
        L14:
            kotlin.coroutines.CoroutineContext r7 = r6.getApplyCoroutineContext()
            r0 = 2064997466(0x7b155c5a, float:7.7552534E35)
            java.lang.String r1 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r0, r1)
            boolean r3 = r6.changed(r3)
            boolean r4 = r6.changed(r4)
            r3 = r3 | r4
            java.lang.Object r4 = r6.rememberedValue()
            if (r3 != 0) goto L37
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L3f
        L37:
            androidx.compose.runtime.LaunchedEffectImpl r4 = new androidx.compose.runtime.LaunchedEffectImpl
            r4.<init>(r7, r5)
            r6.updateRememberedValue(r4)
        L3f:
            androidx.compose.runtime.LaunchedEffectImpl r4 = (androidx.compose.runtime.LaunchedEffectImpl) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L4d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4d:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            return
    }

    public static final void LaunchedEffect(java.lang.Object r3, kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4, androidx.compose.runtime.Composer r5, int r6) {
            java.lang.String r0 = "C(LaunchedEffect)P(1)339@14347L58:Effects.kt#9igjgp"
            r1 = 1179185413(0x4648f105, float:12860.255)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.LaunchedEffect (Effects.kt:337)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r6, r0, r2)
        L14:
            kotlin.coroutines.CoroutineContext r6 = r5.getApplyCoroutineContext()
            r0 = 2064965204(0x7b14de54, float:7.729693E35)
            java.lang.String r1 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r1)
            boolean r3 = r5.changed(r3)
            java.lang.Object r0 = r5.rememberedValue()
            if (r3 != 0) goto L32
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r0 != r3) goto L3a
        L32:
            androidx.compose.runtime.LaunchedEffectImpl r0 = new androidx.compose.runtime.LaunchedEffectImpl
            r0.<init>(r6, r4)
            r5.updateRememberedValue(r0)
        L3a:
            androidx.compose.runtime.LaunchedEffectImpl r0 = (androidx.compose.runtime.LaunchedEffectImpl) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L48
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L48:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "LaunchedEffect must provide one or more 'key' parameters that define the identity of the LaunchedEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.")
    public static final void LaunchedEffect(kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, androidx.compose.runtime.Composer r3, int r4) {
            r0 = -805415771(0xffffffffcffe54a5, float:-8.5339203E9)
            androidx.compose.runtime.Composer r3 = r3.startRestartGroup(r0)
            java.lang.String r1 = "C(LaunchedEffect):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r1)
            r1 = r4 & 1
            if (r1 != 0) goto L2b
            boolean r1 = r3.getSkipping()
            if (r1 != 0) goto L17
            goto L2b
        L17:
            r3.skipToGroupEnd()
            androidx.compose.runtime.ScopeUpdateScope r3 = r3.endRestartGroup()
            if (r3 == 0) goto L2a
            androidx.compose.runtime.EffectsKt$LaunchedEffect$1 r0 = new androidx.compose.runtime.EffectsKt$LaunchedEffect$1
            r0.<init>(r2, r4)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r3.updateScope(r0)
        L2a:
            return
        L2b:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L37
            r2 = -1
            java.lang.String r3 = "androidx.compose.runtime.LaunchedEffect (Effects.kt:318)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r3)
        L37:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "LaunchedEffect must provide one or more 'key' parameters that define the identity of the LaunchedEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key."
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    public static final void LaunchedEffect(java.lang.Object[] r4, kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r5, androidx.compose.runtime.Composer r6, int r7) {
            java.lang.String r0 = "C(LaunchedEffect)P(1)412@17562L59:Effects.kt#9igjgp"
            r1 = -139560008(0xfffffffff7ae7bb8, float:-7.0778826E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.LaunchedEffect (Effects.kt:410)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r7, r0, r2)
        L14:
            kotlin.coroutines.CoroutineContext r7 = r6.getApplyCoroutineContext()
            int r0 = r4.length
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r0)
            r0 = -568225417(0xffffffffde219177, float:-2.9105543E18)
            java.lang.String r1 = "CC(remember)P(1):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r0, r1)
            int r0 = r4.length
            r1 = 0
            r2 = r1
        L28:
            if (r1 >= r0) goto L34
            r3 = r4[r1]
            boolean r3 = r6.changed(r3)
            r2 = r2 | r3
            int r1 = r1 + 1
            goto L28
        L34:
            java.lang.Object r4 = r6.rememberedValue()
            if (r2 != 0) goto L42
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r4 != r0) goto L4a
        L42:
            androidx.compose.runtime.LaunchedEffectImpl r4 = new androidx.compose.runtime.LaunchedEffectImpl
            r4.<init>(r7, r5)
            r6.updateRememberedValue(r4)
        L4a:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L56
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L56:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            return
    }

    public static final void SideEffect(kotlin.jvm.functions.Function0<kotlin.Unit> r3, androidx.compose.runtime.Composer r4, int r5) {
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "androidx.compose.runtime.SideEffect (Effects.kt:48)"
            r2 = -1288466761(0xffffffffb3338eb7, float:-4.1806484E-8)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r5, r0, r1)
        Lf:
            r4.recordSideEffect(r3)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L1b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1b:
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.DisposableEffectScope access$getInternalDisposableEffectScope$p() {
            androidx.compose.runtime.DisposableEffectScope r0 = androidx.compose.runtime.EffectsKt.InternalDisposableEffectScope
            return r0
    }

    public static final kotlinx.coroutines.CoroutineScope createCompositionCoroutineScope(kotlin.coroutines.CoroutineContext r1, androidx.compose.runtime.Composer r2) {
            kotlinx.coroutines.Job$Key r0 = kotlinx.coroutines.Job.Key
            kotlin.coroutines.CoroutineContext$Key r0 = (kotlin.coroutines.CoroutineContext.Key) r0
            kotlin.coroutines.CoroutineContext$Element r0 = r1.get(r0)
            if (r0 == 0) goto L23
            r1 = 1
            r2 = 0
            kotlinx.coroutines.CompletableJob r1 = kotlinx.coroutines.JobKt.Job$default(r2, r1, r2)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "CoroutineContext supplied to rememberCoroutineScope may not include a parent job"
            r2.<init>(r0)
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r1.completeExceptionally(r2)
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            kotlinx.coroutines.CoroutineScope r1 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r1)
            goto L43
        L23:
            kotlin.coroutines.CoroutineContext r2 = r2.getApplyCoroutineContext()
            kotlinx.coroutines.Job$Key r0 = kotlinx.coroutines.Job.Key
            kotlin.coroutines.CoroutineContext$Key r0 = (kotlin.coroutines.CoroutineContext.Key) r0
            kotlin.coroutines.CoroutineContext$Element r0 = r2.get(r0)
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            kotlinx.coroutines.CompletableJob r0 = kotlinx.coroutines.JobKt.Job(r0)
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            kotlin.coroutines.CoroutineContext r2 = r2.plus(r0)
            kotlin.coroutines.CoroutineContext r1 = r2.plus(r1)
            kotlinx.coroutines.CoroutineScope r1 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r1)
        L43:
            return r1
    }

    public static final kotlinx.coroutines.CoroutineScope rememberCoroutineScope(kotlin.jvm.functions.Function0<? extends kotlin.coroutines.CoroutineContext> r1, androidx.compose.runtime.Composer r2, int r3, int r4) {
            r3 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r0 = "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r3, r0)
            r3 = r4 & 1
            if (r3 == 0) goto L10
            androidx.compose.runtime.EffectsKt$rememberCoroutineScope$1 r1 = androidx.compose.runtime.EffectsKt$rememberCoroutineScope$1.INSTANCE
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
        L10:
            r3 = -954367824(0xffffffffc71d80b0, float:-40320.688)
            java.lang.String r4 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r3, r4)
            java.lang.Object r3 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r3 != r4) goto L36
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r3 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            java.lang.Object r1 = r1.invoke()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            kotlinx.coroutines.CoroutineScope r1 = createCompositionCoroutineScope(r1, r2)
            r3.<init>(r1)
            r2.updateRememberedValue(r3)
        L36:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r3 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            kotlinx.coroutines.CoroutineScope r1 = r3.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            return r1
    }
}
