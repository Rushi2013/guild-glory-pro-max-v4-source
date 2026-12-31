package androidx.lifecycle.compose;
/* compiled from: LifecycleEffect.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\nH\u0007¢\u0006\u0002\u0010\u000b\u001a0\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u0012\u001a:\u0010\f\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u0015\u001aD\u0010\f\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u0017\u001aN\u0010\f\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u0019\u001aH\u0010\f\u001a\u00020\u00042\u0016\u0010\u001a\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u001b\"\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u001c\u001a6\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u000f2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0003¢\u0006\u0002\u0010\u001f\u001a0\u0010 \u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000e¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u0012\u001a:\u0010 \u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000e¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u0015\u001aD\u0010 \u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000e¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u0017\u001aN\u0010 \u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000e¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u0019\u001aH\u0010 \u001a\u00020\u00042\u0016\u0010\u001a\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00140\u001b\"\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000e¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u001c\u001a6\u0010#\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020!2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000e¢\u0006\u0002\b\u0011H\u0003¢\u0006\u0002\u0010$\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006%²\u0006\u0010\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\nX\u008a\u0084\u0002"}, d2 = {"LifecycleResumeEffectNoParamError", "", "LifecycleStartEffectNoParamError", "LifecycleEventEffect", "", "event", "Landroidx/lifecycle/Lifecycle$Event;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "onEvent", "Lkotlin/Function0;", "(Landroidx/lifecycle/Lifecycle$Event;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "LifecycleResumeEffect", "effects", "Lkotlin/Function1;", "Landroidx/lifecycle/compose/LifecycleResumePauseEffectScope;", "Landroidx/lifecycle/compose/LifecyclePauseOrDisposeEffectResult;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "key1", "", "(Ljava/lang/Object;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "key2", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "key3", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "keys", "", "([Ljava/lang/Object;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "LifecycleResumeEffectImpl", "scope", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/compose/LifecycleResumePauseEffectScope;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "LifecycleStartEffect", "Landroidx/lifecycle/compose/LifecycleStartStopEffectScope;", "Landroidx/lifecycle/compose/LifecycleStopOrDisposeEffectResult;", "LifecycleStartEffectImpl", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/compose/LifecycleStartStopEffectScope;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "lifecycle-runtime-compose_release", "currentOnEvent"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class LifecycleEffectKt {
    private static final java.lang.String LifecycleResumeEffectNoParamError = "LifecycleResumeEffect must provide one or more 'key' parameters that define the identity of the LifecycleResumeEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";
    private static final java.lang.String LifecycleStartEffectNoParamError = "LifecycleStartEffect must provide one or more 'key' parameters that define the identity of the LifecycleStartEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";

    public static final void LifecycleEventEffect(androidx.lifecycle.Lifecycle.Event r7, androidx.lifecycle.LifecycleOwner r8, kotlin.jvm.functions.Function0<kotlin.Unit> r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            r0 = -709389590(0xffffffffd5b792ea, float:-2.5230202E13)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            java.lang.String r1 = "C(LifecycleEventEffect)55@2410L7,65@2841L29,66@2908L299,66@2875L332:LifecycleEffect.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r12 & 1
            r2 = 4
            if (r1 == 0) goto L14
            r1 = r11 | 6
            goto L24
        L14:
            r1 = r11 & 6
            if (r1 != 0) goto L23
            boolean r1 = r10.changed(r7)
            if (r1 == 0) goto L20
            r1 = r2
            goto L21
        L20:
            r1 = 2
        L21:
            r1 = r1 | r11
            goto L24
        L23:
            r1 = r11
        L24:
            r3 = r11 & 48
            if (r3 != 0) goto L38
            r3 = r12 & 2
            if (r3 != 0) goto L35
            boolean r3 = r10.changedInstance(r8)
            if (r3 == 0) goto L35
            r3 = 32
            goto L37
        L35:
            r3 = 16
        L37:
            r1 = r1 | r3
        L38:
            r3 = r12 & 4
            if (r3 == 0) goto L3f
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L4f
        L3f:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L4f
            boolean r3 = r10.changedInstance(r9)
            if (r3 == 0) goto L4c
            r3 = 256(0x100, float:3.59E-43)
            goto L4e
        L4c:
            r3 = 128(0x80, float:1.8E-43)
        L4e:
            r1 = r1 | r3
        L4f:
            r3 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r3 != r4) goto L62
            boolean r3 = r10.getSkipping()
            if (r3 != 0) goto L5c
            goto L62
        L5c:
            r10.skipToGroupEnd()
        L5f:
            r3 = r8
            goto Lfc
        L62:
            r10.startDefaults()
            r3 = r11 & 1
            if (r3 == 0) goto L78
            boolean r3 = r10.getDefaultsInvalid()
            if (r3 == 0) goto L70
            goto L78
        L70:
            r10.skipToGroupEnd()
            r3 = r12 & 2
            if (r3 == 0) goto L95
            goto L93
        L78:
            r3 = r12 & 2
            if (r3 == 0) goto L95
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r8 = (androidx.compose.runtime.CompositionLocal) r8
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r3, r4)
            java.lang.Object r8 = r10.consume(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.lifecycle.LifecycleOwner r8 = (androidx.lifecycle.LifecycleOwner) r8
        L93:
            r1 = r1 & (-113(0xffffffffffffff8f, float:NaN))
        L95:
            r10.endDefaults()
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto La4
            r3 = -1
            java.lang.String r4 = "androidx.lifecycle.compose.LifecycleEventEffect (LifecycleEffect.kt:57)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r4)
        La4:
            androidx.lifecycle.Lifecycle$Event r0 = androidx.lifecycle.Lifecycle.Event.ON_DESTROY
            if (r7 == r0) goto L112
            int r0 = r1 >> 6
            r0 = r0 & 14
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r9, r10, r0)
            r3 = 380955345(0x16b4ead1, float:2.9228758E-25)
            r10.startReplaceableGroup(r3)
            java.lang.String r3 = "CC(remember):LifecycleEffect.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r3)
            r3 = r1 & 14
            if (r3 != r2) goto Lc1
            r2 = 1
            goto Lc2
        Lc1:
            r2 = 0
        Lc2:
            boolean r3 = r10.changed(r0)
            r2 = r2 | r3
            boolean r3 = r10.changedInstance(r8)
            r2 = r2 | r3
            java.lang.Object r3 = r10.rememberedValue()
            if (r2 != 0) goto Lda
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto Le5
        Lda:
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleEventEffect$1$1 r2 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleEventEffect$1$1
            r2.<init>(r8, r7, r0)
            r3 = r2
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r10.updateRememberedValue(r3)
        Le5:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r10.endReplaceableGroup()
            int r0 = r1 >> 3
            r0 = r0 & 14
            androidx.compose.runtime.EffectsKt.DisposableEffect(r8, r3, r10, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L5f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L5f
        Lfc:
            androidx.compose.runtime.ScopeUpdateScope r8 = r10.endRestartGroup()
            if (r8 == 0) goto L111
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleEventEffect$2 r10 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleEventEffect$2
            r1 = r10
            r2 = r7
            r4 = r9
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r8.updateScope(r10)
        L111:
            return
        L112:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "LifecycleEventEffect cannot be used to listen for Lifecycle.Event.ON_DESTROY, since Compose disposes of the composition before ON_DESTROY observers are invoked."
            r7.<init>(r8)
            throw r7
    }

    private static final kotlin.jvm.functions.Function0<kotlin.Unit> LifecycleEventEffect$lambda$0(androidx.compose.runtime.State<? extends kotlin.jvm.functions.Function0<kotlin.Unit>> r0) {
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "LifecycleResumeEffect must provide one or more 'key' parameters that define the identity of the LifecycleResumeEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.")
    public static final void LifecycleResumeEffect(androidx.lifecycle.LifecycleOwner r3, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleResumePauseEffectScope, ? extends androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult> r4, androidx.compose.runtime.Composer r5, int r6, int r7) {
            r0 = -747476210(0xffffffffd3726b0e, float:-1.04117817E12)
            androidx.compose.runtime.Composer r5 = r5.startRestartGroup(r0)
            java.lang.String r1 = "C(LifecycleResumeEffect)P(1)680@31558L7:LifecycleEffect.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            r1 = r6 & 1
            if (r1 != 0) goto L2b
            boolean r2 = r5.getSkipping()
            if (r2 != 0) goto L17
            goto L2b
        L17:
            r5.skipToGroupEnd()
            androidx.compose.runtime.ScopeUpdateScope r5 = r5.endRestartGroup()
            if (r5 == 0) goto L2a
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$5 r0 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$5
            r0.<init>(r3, r4, r6, r7)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r5.updateScope(r0)
        L2a:
            return
        L2b:
            r5.startDefaults()
            if (r1 == 0) goto L3f
            boolean r3 = r5.getDefaultsInvalid()
            if (r3 == 0) goto L37
            goto L3f
        L37:
            r5.skipToGroupEnd()
            r3 = r7 & 1
            if (r3 == 0) goto L5c
            goto L5a
        L3f:
            r3 = r7 & 1
            if (r3 == 0) goto L5c
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r7 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r4, r7)
            java.lang.Object r3 = r5.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.lifecycle.LifecycleOwner r3 = (androidx.lifecycle.LifecycleOwner) r3
        L5a:
            r6 = r6 & (-15)
        L5c:
            r5.endDefaults()
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L6b
            r3 = -1
            java.lang.String r4 = "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:682)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r6, r3, r4)
        L6b:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "LifecycleResumeEffect must provide one or more 'key' parameters that define the identity of the LifecycleResumeEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key."
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public static final void LifecycleResumeEffect(java.lang.Object r7, androidx.lifecycle.LifecycleOwner r8, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleResumePauseEffectScope, ? extends androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult> r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            r0 = 1220373486(0x48bd6bee, float:387935.44)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            java.lang.String r1 = "C(LifecycleResumeEffect)P(1,2)465@21161L7,468@21303L104,471@21412L83:LifecycleEffect.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L13
            r1 = r11 | 6
            goto L23
        L13:
            r1 = r11 & 6
            if (r1 != 0) goto L22
            boolean r1 = r10.changedInstance(r7)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r11
            goto L23
        L22:
            r1 = r11
        L23:
            r2 = r11 & 48
            if (r2 != 0) goto L37
            r2 = r12 & 2
            if (r2 != 0) goto L34
            boolean r2 = r10.changedInstance(r8)
            if (r2 == 0) goto L34
            r2 = 32
            goto L36
        L34:
            r2 = 16
        L36:
            r1 = r1 | r2
        L37:
            r2 = r12 & 4
            if (r2 == 0) goto L3e
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L4e
        L3e:
            r2 = r11 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L4e
            boolean r2 = r10.changedInstance(r9)
            if (r2 == 0) goto L4b
            r2 = 256(0x100, float:3.59E-43)
            goto L4d
        L4b:
            r2 = 128(0x80, float:1.8E-43)
        L4d:
            r1 = r1 | r2
        L4e:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L61
            boolean r2 = r10.getSkipping()
            if (r2 != 0) goto L5b
            goto L61
        L5b:
            r10.skipToGroupEnd()
        L5e:
            r3 = r8
            goto Leb
        L61:
            r10.startDefaults()
            r2 = r11 & 1
            if (r2 == 0) goto L77
            boolean r2 = r10.getDefaultsInvalid()
            if (r2 == 0) goto L6f
            goto L77
        L6f:
            r10.skipToGroupEnd()
            r2 = r12 & 2
            if (r2 == 0) goto L94
            goto L92
        L77:
            r2 = r12 & 2
            if (r2 == 0) goto L94
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r8 = (androidx.compose.runtime.CompositionLocal) r8
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r2, r3)
            java.lang.Object r8 = r10.consume(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.lifecycle.LifecycleOwner r8 = (androidx.lifecycle.LifecycleOwner) r8
        L92:
            r1 = r1 & (-113(0xffffffffffffff8f, float:NaN))
        L94:
            r10.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto La3
            r2 = -1
            java.lang.String r3 = "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:467)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        La3:
            r0 = 1469999915(0x579e6b2b, float:3.4836624E14)
            r10.startReplaceableGroup(r0)
            java.lang.String r0 = "CC(remember):LifecycleEffect.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
            boolean r0 = r10.changed(r7)
            boolean r2 = r10.changed(r8)
            r0 = r0 | r2
            java.lang.Object r2 = r10.rememberedValue()
            if (r0 != 0) goto Lc5
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto Ld1
        Lc5:
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r2 = new androidx.lifecycle.compose.LifecycleResumePauseEffectScope
            androidx.lifecycle.Lifecycle r0 = r8.getLifecycle()
            r2.<init>(r0)
            r10.updateRememberedValue(r2)
        Ld1:
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r2 = (androidx.lifecycle.compose.LifecycleResumePauseEffectScope) r2
            r10.endReplaceableGroup()
            int r0 = r1 >> 3
            r0 = r0 & 14
            r1 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            LifecycleResumeEffectImpl(r8, r2, r9, r10, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L5e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L5e
        Leb:
            androidx.compose.runtime.ScopeUpdateScope r8 = r10.endRestartGroup()
            if (r8 == 0) goto L100
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$1 r10 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$1
            r1 = r10
            r2 = r7
            r4 = r9
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r8.updateScope(r10)
        L100:
            return
    }

    public static final void LifecycleResumeEffect(java.lang.Object r8, java.lang.Object r9, androidx.lifecycle.LifecycleOwner r10, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleResumePauseEffectScope, ? extends androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 752680142(0x2cdcfcce, float:6.280843E-12)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(LifecycleResumeEffect)P(1,2,3)528@24243L7,531@24385L110,534@24500L83:LifecycleEffect.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r14 & 1
            if (r1 == 0) goto L13
            r1 = r13 | 6
            goto L23
        L13:
            r1 = r13 & 6
            if (r1 != 0) goto L22
            boolean r1 = r12.changedInstance(r8)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r13
            goto L23
        L22:
            r1 = r13
        L23:
            r2 = r14 & 2
            if (r2 == 0) goto L2a
            r1 = r1 | 48
            goto L3a
        L2a:
            r2 = r13 & 48
            if (r2 != 0) goto L3a
            boolean r2 = r12.changedInstance(r9)
            if (r2 == 0) goto L37
            r2 = 32
            goto L39
        L37:
            r2 = 16
        L39:
            r1 = r1 | r2
        L3a:
            r2 = r13 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L4e
            r2 = r14 & 4
            if (r2 != 0) goto L4b
            boolean r2 = r12.changedInstance(r10)
            if (r2 == 0) goto L4b
            r2 = 256(0x100, float:3.59E-43)
            goto L4d
        L4b:
            r2 = 128(0x80, float:1.8E-43)
        L4d:
            r1 = r1 | r2
        L4e:
            r2 = r14 & 8
            if (r2 == 0) goto L55
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L65
        L55:
            r2 = r13 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L65
            boolean r2 = r12.changedInstance(r11)
            if (r2 == 0) goto L62
            r2 = 2048(0x800, float:2.87E-42)
            goto L64
        L62:
            r2 = 1024(0x400, float:1.435E-42)
        L64:
            r1 = r1 | r2
        L65:
            r2 = r1 & 1171(0x493, float:1.641E-42)
            r3 = 1170(0x492, float:1.64E-42)
            if (r2 != r3) goto L78
            boolean r2 = r12.getSkipping()
            if (r2 != 0) goto L72
            goto L78
        L72:
            r12.skipToGroupEnd()
        L75:
            r4 = r10
            goto L109
        L78:
            r12.startDefaults()
            r2 = r13 & 1
            if (r2 == 0) goto L8e
            boolean r2 = r12.getDefaultsInvalid()
            if (r2 == 0) goto L86
            goto L8e
        L86:
            r12.skipToGroupEnd()
            r2 = r14 & 4
            if (r2 == 0) goto Lab
            goto La9
        L8e:
            r2 = r14 & 4
            if (r2 == 0) goto Lab
            androidx.compose.runtime.ProvidableCompositionLocal r10 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r10 = (androidx.compose.runtime.CompositionLocal) r10
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r3)
            java.lang.Object r10 = r12.consume(r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.lifecycle.LifecycleOwner r10 = (androidx.lifecycle.LifecycleOwner) r10
        La9:
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        Lab:
            r12.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto Lba
            r2 = -1
            java.lang.String r3 = "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:530)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        Lba:
            r0 = 1470098545(0x579fec71, float:3.516757E14)
            r12.startReplaceableGroup(r0)
            java.lang.String r0 = "CC(remember):LifecycleEffect.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r0)
            boolean r0 = r12.changed(r8)
            boolean r2 = r12.changed(r9)
            r0 = r0 | r2
            boolean r2 = r12.changed(r10)
            r0 = r0 | r2
            java.lang.Object r2 = r12.rememberedValue()
            if (r0 != 0) goto Le1
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto Led
        Le1:
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r2 = new androidx.lifecycle.compose.LifecycleResumePauseEffectScope
            androidx.lifecycle.Lifecycle r0 = r10.getLifecycle()
            r2.<init>(r0)
            r12.updateRememberedValue(r2)
        Led:
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r2 = (androidx.lifecycle.compose.LifecycleResumePauseEffectScope) r2
            r12.endReplaceableGroup()
            int r0 = r1 >> 6
            r0 = r0 & 14
            int r1 = r1 >> 3
            r1 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            LifecycleResumeEffectImpl(r10, r2, r11, r12, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L75
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L75
        L109:
            androidx.compose.runtime.ScopeUpdateScope r10 = r12.endRestartGroup()
            if (r10 == 0) goto L11f
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$2 r12 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$2
            r1 = r12
            r2 = r8
            r3 = r9
            r5 = r11
            r6 = r13
            r7 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r10.updateScope(r12)
        L11f:
            return
    }

    public static final void LifecycleResumeEffect(java.lang.Object r11, java.lang.Object r12, java.lang.Object r13, androidx.lifecycle.LifecycleOwner r14, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleResumePauseEffectScope, ? extends androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult> r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
            r1 = r11
            r2 = r12
            r3 = r13
            r5 = r15
            r6 = r17
            r0 = -485941842(0xffffffffe3091dae, float:-2.5293426E21)
            r4 = r16
            androidx.compose.runtime.Composer r4 = r4.startRestartGroup(r0)
            java.lang.String r7 = "C(LifecycleResumeEffect)P(1,2,3,4)593@27424L7,596@27566L116,599@27687L83:LifecycleEffect.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r7)
            r7 = r18 & 1
            if (r7 == 0) goto L1b
            r7 = r6 | 6
            goto L2b
        L1b:
            r7 = r6 & 6
            if (r7 != 0) goto L2a
            boolean r7 = r4.changedInstance(r11)
            if (r7 == 0) goto L27
            r7 = 4
            goto L28
        L27:
            r7 = 2
        L28:
            r7 = r7 | r6
            goto L2b
        L2a:
            r7 = r6
        L2b:
            r8 = r18 & 2
            if (r8 == 0) goto L32
            r7 = r7 | 48
            goto L42
        L32:
            r8 = r6 & 48
            if (r8 != 0) goto L42
            boolean r8 = r4.changedInstance(r12)
            if (r8 == 0) goto L3f
            r8 = 32
            goto L41
        L3f:
            r8 = 16
        L41:
            r7 = r7 | r8
        L42:
            r8 = r18 & 4
            if (r8 == 0) goto L49
            r7 = r7 | 384(0x180, float:5.38E-43)
            goto L59
        L49:
            r8 = r6 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L59
            boolean r8 = r4.changedInstance(r13)
            if (r8 == 0) goto L56
            r8 = 256(0x100, float:3.59E-43)
            goto L58
        L56:
            r8 = 128(0x80, float:1.8E-43)
        L58:
            r7 = r7 | r8
        L59:
            r8 = r6 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L70
            r8 = r18 & 8
            if (r8 != 0) goto L6b
            r8 = r14
            boolean r9 = r4.changedInstance(r14)
            if (r9 == 0) goto L6c
            r9 = 2048(0x800, float:2.87E-42)
            goto L6e
        L6b:
            r8 = r14
        L6c:
            r9 = 1024(0x400, float:1.435E-42)
        L6e:
            r7 = r7 | r9
            goto L71
        L70:
            r8 = r14
        L71:
            r9 = r18 & 16
            if (r9 == 0) goto L78
            r7 = r7 | 24576(0x6000, float:3.4438E-41)
            goto L88
        L78:
            r9 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L88
            boolean r9 = r4.changedInstance(r15)
            if (r9 == 0) goto L85
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L87
        L85:
            r9 = 8192(0x2000, float:1.148E-41)
        L87:
            r7 = r7 | r9
        L88:
            r9 = r7 & 9363(0x2493, float:1.312E-41)
            r10 = 9362(0x2492, float:1.3119E-41)
            if (r9 != r10) goto L9a
            boolean r9 = r4.getSkipping()
            if (r9 != 0) goto L95
            goto L9a
        L95:
            r4.skipToGroupEnd()
            goto L12e
        L9a:
            r4.startDefaults()
            r9 = r6 & 1
            if (r9 == 0) goto Lb0
            boolean r9 = r4.getDefaultsInvalid()
            if (r9 == 0) goto La8
            goto Lb0
        La8:
            r4.skipToGroupEnd()
            r9 = r18 & 8
            if (r9 == 0) goto Lcd
            goto Lcb
        Lb0:
            r9 = r18 & 8
            if (r9 == 0) goto Lcd
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r8 = (androidx.compose.runtime.CompositionLocal) r8
            r9 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r10 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r9, r10)
            java.lang.Object r8 = r4.consume(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.lifecycle.LifecycleOwner r8 = (androidx.lifecycle.LifecycleOwner) r8
        Lcb:
            r7 = r7 & (-7169(0xffffffffffffe3ff, float:NaN))
        Lcd:
            r4.endDefaults()
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto Ldc
            r9 = -1
            java.lang.String r10 = "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:595)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r7, r9, r10)
        Ldc:
            r0 = 1470200343(0x57a17a17, float:3.550915E14)
            r4.startReplaceableGroup(r0)
            java.lang.String r0 = "CC(remember):LifecycleEffect.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r0)
            boolean r0 = r4.changed(r11)
            boolean r9 = r4.changed(r12)
            r0 = r0 | r9
            boolean r9 = r4.changed(r13)
            r0 = r0 | r9
            boolean r9 = r4.changed(r8)
            r0 = r0 | r9
            java.lang.Object r9 = r4.rememberedValue()
            if (r0 != 0) goto L108
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r9 != r0) goto L114
        L108:
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r9 = new androidx.lifecycle.compose.LifecycleResumePauseEffectScope
            androidx.lifecycle.Lifecycle r0 = r8.getLifecycle()
            r9.<init>(r0)
            r4.updateRememberedValue(r9)
        L114:
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r9 = (androidx.lifecycle.compose.LifecycleResumePauseEffectScope) r9
            r4.endReplaceableGroup()
            int r0 = r7 >> 9
            r0 = r0 & 14
            int r7 = r7 >> 6
            r7 = r7 & 896(0x380, float:1.256E-42)
            r0 = r0 | r7
            LifecycleResumeEffectImpl(r8, r9, r15, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L12e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L12e:
            androidx.compose.runtime.ScopeUpdateScope r9 = r4.endRestartGroup()
            if (r9 == 0) goto L148
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$3 r10 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$3
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r8
            r5 = r15
            r6 = r17
            r7 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        L148:
            return
    }

    public static final void LifecycleResumeEffect(java.lang.Object[] r7, androidx.lifecycle.LifecycleOwner r8, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleResumePauseEffectScope, ? extends androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult> r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            r0 = -781756895(0xffffffffd1675621, float:-6.2098903E10)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            java.lang.String r1 = "C(LifecycleResumeEffect)P(1,2)657@30578L105,660@30688L83:LifecycleEffect.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r11 & 48
            if (r1 != 0) goto L21
            r1 = r12 & 2
            if (r1 != 0) goto L1d
            boolean r1 = r10.changedInstance(r8)
            if (r1 == 0) goto L1d
            r1 = 32
            goto L1f
        L1d:
            r1 = 16
        L1f:
            r1 = r1 | r11
            goto L22
        L21:
            r1 = r11
        L22:
            r2 = r12 & 4
            if (r2 == 0) goto L29
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L39
        L29:
            r2 = r11 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L39
            boolean r2 = r10.changedInstance(r9)
            if (r2 == 0) goto L36
            r2 = 256(0x100, float:3.59E-43)
            goto L38
        L36:
            r2 = 128(0x80, float:1.8E-43)
        L38:
            r1 = r1 | r2
        L39:
            int r2 = r7.length
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 1470289652(0x57a2d6f4, float:3.580882E14)
            r10.startMovableGroup(r3, r2)
            java.lang.String r2 = "654@30436L7"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r2)
            int r2 = r7.length
            r3 = 0
            r4 = r3
        L4c:
            if (r4 >= r2) goto L5d
            r5 = r7[r4]
            boolean r5 = r10.changedInstance(r5)
            if (r5 == 0) goto L58
            r5 = 4
            goto L59
        L58:
            r5 = r3
        L59:
            r1 = r1 | r5
            int r4 = r4 + 1
            goto L4c
        L5d:
            r10.endMovableGroup()
            r2 = r1 & 14
            if (r2 != 0) goto L66
            r1 = r1 | 2
        L66:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r2 != r4) goto L79
            boolean r2 = r10.getSkipping()
            if (r2 != 0) goto L73
            goto L79
        L73:
            r10.skipToGroupEnd()
        L76:
            r3 = r8
            goto L11e
        L79:
            r10.startDefaults()
            r2 = r11 & 1
            if (r2 == 0) goto L8f
            boolean r2 = r10.getDefaultsInvalid()
            if (r2 == 0) goto L87
            goto L8f
        L87:
            r10.skipToGroupEnd()
            r2 = r12 & 2
            if (r2 == 0) goto Lac
            goto Laa
        L8f:
            r2 = r12 & 2
            if (r2 == 0) goto Lac
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r8 = (androidx.compose.runtime.CompositionLocal) r8
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r2, r4)
            java.lang.Object r8 = r10.consume(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.lifecycle.LifecycleOwner r8 = (androidx.lifecycle.LifecycleOwner) r8
        Laa:
            r1 = r1 & (-113(0xffffffffffffff8f, float:NaN))
        Lac:
            r10.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto Lbb
            r2 = -1
            java.lang.String r4 = "androidx.lifecycle.compose.LifecycleResumeEffect (LifecycleEffect.kt:656)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r4)
        Lbb:
            kotlin.jvm.internal.SpreadBuilder r0 = new kotlin.jvm.internal.SpreadBuilder
            r2 = 2
            r0.<init>(r2)
            r0.addSpread(r7)
            r0.add(r8)
            int r2 = r0.size()
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Object[] r0 = r0.toArray(r2)
            r2 = -568225417(0xffffffffde219177, float:-2.9105543E18)
            r10.startReplaceableGroup(r2)
            java.lang.String r2 = "CC(remember)P(1):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r2)
            int r2 = r0.length
            r4 = r3
        Lde:
            if (r3 >= r2) goto Lea
            r5 = r0[r3]
            boolean r5 = r10.changed(r5)
            r4 = r4 | r5
            int r3 = r3 + 1
            goto Lde
        Lea:
            java.lang.Object r0 = r10.rememberedValue()
            if (r4 != 0) goto Lf8
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto L104
        Lf8:
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r0 = new androidx.lifecycle.compose.LifecycleResumePauseEffectScope
            androidx.lifecycle.Lifecycle r2 = r8.getLifecycle()
            r0.<init>(r2)
            r10.updateRememberedValue(r0)
        L104:
            r10.endReplaceableGroup()
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r0 = (androidx.lifecycle.compose.LifecycleResumePauseEffectScope) r0
            int r2 = r1 >> 3
            r2 = r2 & 14
            r1 = r1 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            LifecycleResumeEffectImpl(r8, r0, r9, r10, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L76
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L76
        L11e:
            androidx.compose.runtime.ScopeUpdateScope r8 = r10.endRestartGroup()
            if (r8 == 0) goto L133
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$4 r10 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$4
            r1 = r10
            r2 = r7
            r4 = r9
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r8.updateScope(r10)
        L133:
            return
    }

    private static final void LifecycleResumeEffectImpl(androidx.lifecycle.LifecycleOwner r5, androidx.lifecycle.compose.LifecycleResumePauseEffectScope r6, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleResumePauseEffectScope, ? extends androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult> r7, androidx.compose.runtime.Composer r8, int r9) {
            r0 = 912823238(0x366893c6, float:3.465671E-6)
            androidx.compose.runtime.Composer r8 = r8.startRestartGroup(r0)
            java.lang.String r1 = "C(LifecycleResumeEffectImpl)P(1,2)690@31972L670,690@31932L710:LifecycleEffect.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r1)
            r1 = r9 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r8.changedInstance(r5)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r9
            goto L1c
        L1b:
            r1 = r9
        L1c:
            r2 = r9 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r8.changedInstance(r6)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r9 & 384(0x180, float:5.38E-43)
            r3 = 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L3d
            boolean r2 = r8.changedInstance(r7)
            if (r2 == 0) goto L3a
            r2 = r3
            goto L3c
        L3a:
            r2 = 128(0x80, float:1.8E-43)
        L3c:
            r1 = r1 | r2
        L3d:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r2 != r4) goto L4e
            boolean r2 = r8.getSkipping()
            if (r2 != 0) goto L4a
            goto L4e
        L4a:
            r8.skipToGroupEnd()
            goto La2
        L4e:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L5a
            r2 = -1
            java.lang.String r4 = "androidx.lifecycle.compose.LifecycleResumeEffectImpl (LifecycleEffect.kt:689)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r4)
        L5a:
            r0 = 657407937(0x272f3fc1, float:2.432069E-15)
            r8.startReplaceableGroup(r0)
            java.lang.String r0 = "CC(remember):LifecycleEffect.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r0)
            boolean r0 = r8.changedInstance(r6)
            r2 = r1 & 896(0x380, float:1.256E-42)
            if (r2 != r3) goto L6f
            r2 = 1
            goto L70
        L6f:
            r2 = 0
        L70:
            r0 = r0 | r2
            boolean r2 = r8.changedInstance(r5)
            r0 = r0 | r2
            java.lang.Object r2 = r8.rememberedValue()
            if (r0 != 0) goto L84
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto L8f
        L84:
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffectImpl$1$1 r0 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffectImpl$1$1
            r0.<init>(r5, r6, r7)
            r2 = r0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r8.updateRememberedValue(r2)
        L8f:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r8.endReplaceableGroup()
            r0 = r1 & 126(0x7e, float:1.77E-43)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r5, r6, r2, r8, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto La2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La2:
            androidx.compose.runtime.ScopeUpdateScope r8 = r8.endRestartGroup()
            if (r8 == 0) goto Lb2
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffectImpl$2 r0 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffectImpl$2
            r0.<init>(r5, r6, r7, r9)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r8.updateScope(r0)
        Lb2:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "LifecycleStartEffect must provide one or more 'key' parameters that define the identity of the LifecycleStartEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.")
    public static final void LifecycleStartEffect(androidx.lifecycle.LifecycleOwner r3, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleStartStopEffectScope, ? extends androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult> r4, androidx.compose.runtime.Composer r5, int r6, int r7) {
            r0 = -50807951(0xfffffffffcf8bb71, float:-1.0331931E37)
            androidx.compose.runtime.Composer r5 = r5.startRestartGroup(r0)
            java.lang.String r1 = "C(LifecycleStartEffect)P(1)348@16079L7:LifecycleEffect.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            r1 = r6 & 1
            if (r1 != 0) goto L2b
            boolean r2 = r5.getSkipping()
            if (r2 != 0) goto L17
            goto L2b
        L17:
            r5.skipToGroupEnd()
            androidx.compose.runtime.ScopeUpdateScope r5 = r5.endRestartGroup()
            if (r5 == 0) goto L2a
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$5 r0 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$5
            r0.<init>(r3, r4, r6, r7)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r5.updateScope(r0)
        L2a:
            return
        L2b:
            r5.startDefaults()
            if (r1 == 0) goto L3f
            boolean r3 = r5.getDefaultsInvalid()
            if (r3 == 0) goto L37
            goto L3f
        L37:
            r5.skipToGroupEnd()
            r3 = r7 & 1
            if (r3 == 0) goto L5c
            goto L5a
        L3f:
            r3 = r7 & 1
            if (r3 == 0) goto L5c
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r7 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r4, r7)
            java.lang.Object r3 = r5.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.lifecycle.LifecycleOwner r3 = (androidx.lifecycle.LifecycleOwner) r3
        L5a:
            r6 = r6 & (-15)
        L5c:
            r5.endDefaults()
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L6b
            r3 = -1
            java.lang.String r4 = "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:350)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r6, r3, r4)
        L6b:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "LifecycleStartEffect must provide one or more 'key' parameters that define the identity of the LifecycleStartEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key."
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public static final void LifecycleStartEffect(java.lang.Object r7, androidx.lifecycle.LifecycleOwner r8, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleStartStopEffectScope, ? extends androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult> r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            r0 = -1408314671(0xffffffffac0ed2d1, float:-2.029644E-12)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            java.lang.String r1 = "C(LifecycleStartEffect)P(1,2)133@5830L7,136@5967L102,139@6074L80:LifecycleEffect.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L13
            r1 = r11 | 6
            goto L23
        L13:
            r1 = r11 & 6
            if (r1 != 0) goto L22
            boolean r1 = r10.changedInstance(r7)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r11
            goto L23
        L22:
            r1 = r11
        L23:
            r2 = r11 & 48
            if (r2 != 0) goto L37
            r2 = r12 & 2
            if (r2 != 0) goto L34
            boolean r2 = r10.changedInstance(r8)
            if (r2 == 0) goto L34
            r2 = 32
            goto L36
        L34:
            r2 = 16
        L36:
            r1 = r1 | r2
        L37:
            r2 = r12 & 4
            if (r2 == 0) goto L3e
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L4e
        L3e:
            r2 = r11 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L4e
            boolean r2 = r10.changedInstance(r9)
            if (r2 == 0) goto L4b
            r2 = 256(0x100, float:3.59E-43)
            goto L4d
        L4b:
            r2 = 128(0x80, float:1.8E-43)
        L4d:
            r1 = r1 | r2
        L4e:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L61
            boolean r2 = r10.getSkipping()
            if (r2 != 0) goto L5b
            goto L61
        L5b:
            r10.skipToGroupEnd()
        L5e:
            r3 = r8
            goto Leb
        L61:
            r10.startDefaults()
            r2 = r11 & 1
            if (r2 == 0) goto L77
            boolean r2 = r10.getDefaultsInvalid()
            if (r2 == 0) goto L6f
            goto L77
        L6f:
            r10.skipToGroupEnd()
            r2 = r12 & 2
            if (r2 == 0) goto L94
            goto L92
        L77:
            r2 = r12 & 2
            if (r2 == 0) goto L94
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r8 = (androidx.compose.runtime.CompositionLocal) r8
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r2, r3)
            java.lang.Object r8 = r10.consume(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.lifecycle.LifecycleOwner r8 = (androidx.lifecycle.LifecycleOwner) r8
        L92:
            r1 = r1 & (-113(0xffffffffffffff8f, float:NaN))
        L94:
            r10.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto La3
            r2 = -1
            java.lang.String r3 = "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:135)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        La3:
            r0 = -1877970380(0xffffffff90107234, float:-2.848697E-29)
            r10.startReplaceableGroup(r0)
            java.lang.String r0 = "CC(remember):LifecycleEffect.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
            boolean r0 = r10.changed(r7)
            boolean r2 = r10.changed(r8)
            r0 = r0 | r2
            java.lang.Object r2 = r10.rememberedValue()
            if (r0 != 0) goto Lc5
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto Ld1
        Lc5:
            androidx.lifecycle.compose.LifecycleStartStopEffectScope r2 = new androidx.lifecycle.compose.LifecycleStartStopEffectScope
            androidx.lifecycle.Lifecycle r0 = r8.getLifecycle()
            r2.<init>(r0)
            r10.updateRememberedValue(r2)
        Ld1:
            androidx.lifecycle.compose.LifecycleStartStopEffectScope r2 = (androidx.lifecycle.compose.LifecycleStartStopEffectScope) r2
            r10.endReplaceableGroup()
            int r0 = r1 >> 3
            r0 = r0 & 14
            r1 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            LifecycleStartEffectImpl(r8, r2, r9, r10, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L5e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L5e
        Leb:
            androidx.compose.runtime.ScopeUpdateScope r8 = r10.endRestartGroup()
            if (r8 == 0) goto L100
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$1 r10 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$1
            r1 = r10
            r2 = r7
            r4 = r9
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r8.updateScope(r10)
        L100:
            return
    }

    public static final void LifecycleStartEffect(java.lang.Object r8, java.lang.Object r9, androidx.lifecycle.LifecycleOwner r10, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleStartStopEffectScope, ? extends androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 696924721(0x298a3a31, float:6.138526E-14)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(LifecycleStartEffect)P(1,2,3)196@8866L7,199@9003L108,202@9116L80:LifecycleEffect.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r14 & 1
            if (r1 == 0) goto L13
            r1 = r13 | 6
            goto L23
        L13:
            r1 = r13 & 6
            if (r1 != 0) goto L22
            boolean r1 = r12.changedInstance(r8)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r13
            goto L23
        L22:
            r1 = r13
        L23:
            r2 = r14 & 2
            if (r2 == 0) goto L2a
            r1 = r1 | 48
            goto L3a
        L2a:
            r2 = r13 & 48
            if (r2 != 0) goto L3a
            boolean r2 = r12.changedInstance(r9)
            if (r2 == 0) goto L37
            r2 = 32
            goto L39
        L37:
            r2 = 16
        L39:
            r1 = r1 | r2
        L3a:
            r2 = r13 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L4e
            r2 = r14 & 4
            if (r2 != 0) goto L4b
            boolean r2 = r12.changedInstance(r10)
            if (r2 == 0) goto L4b
            r2 = 256(0x100, float:3.59E-43)
            goto L4d
        L4b:
            r2 = 128(0x80, float:1.8E-43)
        L4d:
            r1 = r1 | r2
        L4e:
            r2 = r14 & 8
            if (r2 == 0) goto L55
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L65
        L55:
            r2 = r13 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L65
            boolean r2 = r12.changedInstance(r11)
            if (r2 == 0) goto L62
            r2 = 2048(0x800, float:2.87E-42)
            goto L64
        L62:
            r2 = 1024(0x400, float:1.435E-42)
        L64:
            r1 = r1 | r2
        L65:
            r2 = r1 & 1171(0x493, float:1.641E-42)
            r3 = 1170(0x492, float:1.64E-42)
            if (r2 != r3) goto L78
            boolean r2 = r12.getSkipping()
            if (r2 != 0) goto L72
            goto L78
        L72:
            r12.skipToGroupEnd()
        L75:
            r4 = r10
            goto L109
        L78:
            r12.startDefaults()
            r2 = r13 & 1
            if (r2 == 0) goto L8e
            boolean r2 = r12.getDefaultsInvalid()
            if (r2 == 0) goto L86
            goto L8e
        L86:
            r12.skipToGroupEnd()
            r2 = r14 & 4
            if (r2 == 0) goto Lab
            goto La9
        L8e:
            r2 = r14 & 4
            if (r2 == 0) goto Lab
            androidx.compose.runtime.ProvidableCompositionLocal r10 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r10 = (androidx.compose.runtime.CompositionLocal) r10
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r3)
            java.lang.Object r10 = r12.consume(r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.lifecycle.LifecycleOwner r10 = (androidx.lifecycle.LifecycleOwner) r10
        La9:
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        Lab:
            r12.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto Lba
            r2 = -1
            java.lang.String r3 = "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:198)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        Lba:
            r0 = -1877873222(0xffffffff9011edba, float:-2.8779346E-29)
            r12.startReplaceableGroup(r0)
            java.lang.String r0 = "CC(remember):LifecycleEffect.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r0)
            boolean r0 = r12.changed(r8)
            boolean r2 = r12.changed(r9)
            r0 = r0 | r2
            boolean r2 = r12.changed(r10)
            r0 = r0 | r2
            java.lang.Object r2 = r12.rememberedValue()
            if (r0 != 0) goto Le1
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto Led
        Le1:
            androidx.lifecycle.compose.LifecycleStartStopEffectScope r2 = new androidx.lifecycle.compose.LifecycleStartStopEffectScope
            androidx.lifecycle.Lifecycle r0 = r10.getLifecycle()
            r2.<init>(r0)
            r12.updateRememberedValue(r2)
        Led:
            androidx.lifecycle.compose.LifecycleStartStopEffectScope r2 = (androidx.lifecycle.compose.LifecycleStartStopEffectScope) r2
            r12.endReplaceableGroup()
            int r0 = r1 >> 6
            r0 = r0 & 14
            int r1 = r1 >> 3
            r1 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            LifecycleStartEffectImpl(r10, r2, r11, r12, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L75
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L75
        L109:
            androidx.compose.runtime.ScopeUpdateScope r10 = r12.endRestartGroup()
            if (r10 == 0) goto L11f
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$2 r12 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$2
            r1 = r12
            r2 = r8
            r3 = r9
            r5 = r11
            r6 = r13
            r7 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r10.updateScope(r12)
        L11f:
            return
    }

    public static final void LifecycleStartEffect(java.lang.Object r11, java.lang.Object r12, java.lang.Object r13, androidx.lifecycle.LifecycleOwner r14, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleStartStopEffectScope, ? extends androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult> r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
            r1 = r11
            r2 = r12
            r3 = r13
            r5 = r15
            r6 = r17
            r0 = 574812561(0x2242f191, float:2.6419787E-18)
            r4 = r16
            androidx.compose.runtime.Composer r4 = r4.startRestartGroup(r0)
            java.lang.String r7 = "C(LifecycleStartEffect)P(1,2,3,4)261@12007L7,264@12144L114,267@12263L80:LifecycleEffect.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r7)
            r7 = r18 & 1
            if (r7 == 0) goto L1b
            r7 = r6 | 6
            goto L2b
        L1b:
            r7 = r6 & 6
            if (r7 != 0) goto L2a
            boolean r7 = r4.changedInstance(r11)
            if (r7 == 0) goto L27
            r7 = 4
            goto L28
        L27:
            r7 = 2
        L28:
            r7 = r7 | r6
            goto L2b
        L2a:
            r7 = r6
        L2b:
            r8 = r18 & 2
            if (r8 == 0) goto L32
            r7 = r7 | 48
            goto L42
        L32:
            r8 = r6 & 48
            if (r8 != 0) goto L42
            boolean r8 = r4.changedInstance(r12)
            if (r8 == 0) goto L3f
            r8 = 32
            goto L41
        L3f:
            r8 = 16
        L41:
            r7 = r7 | r8
        L42:
            r8 = r18 & 4
            if (r8 == 0) goto L49
            r7 = r7 | 384(0x180, float:5.38E-43)
            goto L59
        L49:
            r8 = r6 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L59
            boolean r8 = r4.changedInstance(r13)
            if (r8 == 0) goto L56
            r8 = 256(0x100, float:3.59E-43)
            goto L58
        L56:
            r8 = 128(0x80, float:1.8E-43)
        L58:
            r7 = r7 | r8
        L59:
            r8 = r6 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L70
            r8 = r18 & 8
            if (r8 != 0) goto L6b
            r8 = r14
            boolean r9 = r4.changedInstance(r14)
            if (r9 == 0) goto L6c
            r9 = 2048(0x800, float:2.87E-42)
            goto L6e
        L6b:
            r8 = r14
        L6c:
            r9 = 1024(0x400, float:1.435E-42)
        L6e:
            r7 = r7 | r9
            goto L71
        L70:
            r8 = r14
        L71:
            r9 = r18 & 16
            if (r9 == 0) goto L78
            r7 = r7 | 24576(0x6000, float:3.4438E-41)
            goto L88
        L78:
            r9 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L88
            boolean r9 = r4.changedInstance(r15)
            if (r9 == 0) goto L85
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L87
        L85:
            r9 = 8192(0x2000, float:1.148E-41)
        L87:
            r7 = r7 | r9
        L88:
            r9 = r7 & 9363(0x2493, float:1.312E-41)
            r10 = 9362(0x2492, float:1.3119E-41)
            if (r9 != r10) goto L9a
            boolean r9 = r4.getSkipping()
            if (r9 != 0) goto L95
            goto L9a
        L95:
            r4.skipToGroupEnd()
            goto L12e
        L9a:
            r4.startDefaults()
            r9 = r6 & 1
            if (r9 == 0) goto Lb0
            boolean r9 = r4.getDefaultsInvalid()
            if (r9 == 0) goto La8
            goto Lb0
        La8:
            r4.skipToGroupEnd()
            r9 = r18 & 8
            if (r9 == 0) goto Lcd
            goto Lcb
        Lb0:
            r9 = r18 & 8
            if (r9 == 0) goto Lcd
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r8 = (androidx.compose.runtime.CompositionLocal) r8
            r9 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r10 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r9, r10)
            java.lang.Object r8 = r4.consume(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.lifecycle.LifecycleOwner r8 = (androidx.lifecycle.LifecycleOwner) r8
        Lcb:
            r7 = r7 & (-7169(0xffffffffffffe3ff, float:NaN))
        Lcd:
            r4.endDefaults()
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto Ldc
            r9 = -1
            java.lang.String r10 = "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:263)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r7, r9, r10)
        Ldc:
            r0 = -1877772704(0xffffffff90137660, float:-2.908183E-29)
            r4.startReplaceableGroup(r0)
            java.lang.String r0 = "CC(remember):LifecycleEffect.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r0)
            boolean r0 = r4.changed(r11)
            boolean r9 = r4.changed(r12)
            r0 = r0 | r9
            boolean r9 = r4.changed(r13)
            r0 = r0 | r9
            boolean r9 = r4.changed(r8)
            r0 = r0 | r9
            java.lang.Object r9 = r4.rememberedValue()
            if (r0 != 0) goto L108
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r9 != r0) goto L114
        L108:
            androidx.lifecycle.compose.LifecycleStartStopEffectScope r9 = new androidx.lifecycle.compose.LifecycleStartStopEffectScope
            androidx.lifecycle.Lifecycle r0 = r8.getLifecycle()
            r9.<init>(r0)
            r4.updateRememberedValue(r9)
        L114:
            androidx.lifecycle.compose.LifecycleStartStopEffectScope r9 = (androidx.lifecycle.compose.LifecycleStartStopEffectScope) r9
            r4.endReplaceableGroup()
            int r0 = r7 >> 9
            r0 = r0 & 14
            int r7 = r7 >> 6
            r7 = r7 & 896(0x380, float:1.256E-42)
            r0 = r0 | r7
            LifecycleStartEffectImpl(r8, r9, r15, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L12e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L12e:
            androidx.compose.runtime.ScopeUpdateScope r9 = r4.endRestartGroup()
            if (r9 == 0) goto L148
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$3 r10 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$3
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r8
            r5 = r15
            r6 = r17
            r7 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        L148:
            return
    }

    public static final void LifecycleStartEffect(java.lang.Object[] r7, androidx.lifecycle.LifecycleOwner r8, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleStartStopEffectScope, ? extends androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult> r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            r0 = -1510305724(0xffffffffa5fa9044, float:-4.3465845E-16)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            java.lang.String r1 = "C(LifecycleStartEffect)P(1,2)325@15110L103,328@15218L80:LifecycleEffect.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r11 & 48
            if (r1 != 0) goto L21
            r1 = r12 & 2
            if (r1 != 0) goto L1d
            boolean r1 = r10.changedInstance(r8)
            if (r1 == 0) goto L1d
            r1 = 32
            goto L1f
        L1d:
            r1 = 16
        L1f:
            r1 = r1 | r11
            goto L22
        L21:
            r1 = r11
        L22:
            r2 = r12 & 4
            if (r2 == 0) goto L29
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L39
        L29:
            r2 = r11 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L39
            boolean r2 = r10.changedInstance(r9)
            if (r2 == 0) goto L36
            r2 = 256(0x100, float:3.59E-43)
            goto L38
        L36:
            r2 = 128(0x80, float:1.8E-43)
        L38:
            r1 = r1 | r2
        L39:
            int r2 = r7.length
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = -1877684705(0xffffffff9014ce1f, float:-2.9346643E-29)
            r10.startMovableGroup(r3, r2)
            java.lang.String r2 = "322@14973L7"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r2)
            int r2 = r7.length
            r3 = 0
            r4 = r3
        L4c:
            if (r4 >= r2) goto L5d
            r5 = r7[r4]
            boolean r5 = r10.changedInstance(r5)
            if (r5 == 0) goto L58
            r5 = 4
            goto L59
        L58:
            r5 = r3
        L59:
            r1 = r1 | r5
            int r4 = r4 + 1
            goto L4c
        L5d:
            r10.endMovableGroup()
            r2 = r1 & 14
            if (r2 != 0) goto L66
            r1 = r1 | 2
        L66:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r2 != r4) goto L79
            boolean r2 = r10.getSkipping()
            if (r2 != 0) goto L73
            goto L79
        L73:
            r10.skipToGroupEnd()
        L76:
            r3 = r8
            goto L11e
        L79:
            r10.startDefaults()
            r2 = r11 & 1
            if (r2 == 0) goto L8f
            boolean r2 = r10.getDefaultsInvalid()
            if (r2 == 0) goto L87
            goto L8f
        L87:
            r10.skipToGroupEnd()
            r2 = r12 & 2
            if (r2 == 0) goto Lac
            goto Laa
        L8f:
            r2 = r12 & 2
            if (r2 == 0) goto Lac
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r8 = (androidx.compose.runtime.CompositionLocal) r8
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r2, r4)
            java.lang.Object r8 = r10.consume(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.lifecycle.LifecycleOwner r8 = (androidx.lifecycle.LifecycleOwner) r8
        Laa:
            r1 = r1 & (-113(0xffffffffffffff8f, float:NaN))
        Lac:
            r10.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto Lbb
            r2 = -1
            java.lang.String r4 = "androidx.lifecycle.compose.LifecycleStartEffect (LifecycleEffect.kt:324)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r4)
        Lbb:
            kotlin.jvm.internal.SpreadBuilder r0 = new kotlin.jvm.internal.SpreadBuilder
            r2 = 2
            r0.<init>(r2)
            r0.addSpread(r7)
            r0.add(r8)
            int r2 = r0.size()
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Object[] r0 = r0.toArray(r2)
            r2 = -568225417(0xffffffffde219177, float:-2.9105543E18)
            r10.startReplaceableGroup(r2)
            java.lang.String r2 = "CC(remember)P(1):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r2)
            int r2 = r0.length
            r4 = r3
        Lde:
            if (r3 >= r2) goto Lea
            r5 = r0[r3]
            boolean r5 = r10.changed(r5)
            r4 = r4 | r5
            int r3 = r3 + 1
            goto Lde
        Lea:
            java.lang.Object r0 = r10.rememberedValue()
            if (r4 != 0) goto Lf8
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto L104
        Lf8:
            androidx.lifecycle.compose.LifecycleStartStopEffectScope r0 = new androidx.lifecycle.compose.LifecycleStartStopEffectScope
            androidx.lifecycle.Lifecycle r2 = r8.getLifecycle()
            r0.<init>(r2)
            r10.updateRememberedValue(r0)
        L104:
            r10.endReplaceableGroup()
            androidx.lifecycle.compose.LifecycleStartStopEffectScope r0 = (androidx.lifecycle.compose.LifecycleStartStopEffectScope) r0
            int r2 = r1 >> 3
            r2 = r2 & 14
            r1 = r1 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            LifecycleStartEffectImpl(r8, r0, r9, r10, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L76
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L76
        L11e:
            androidx.compose.runtime.ScopeUpdateScope r8 = r10.endRestartGroup()
            if (r8 == 0) goto L133
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$4 r10 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$4
            r1 = r10
            r2 = r7
            r4 = r9
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r8.updateScope(r10)
        L133:
            return
    }

    private static final void LifecycleStartEffectImpl(androidx.lifecycle.LifecycleOwner r5, androidx.lifecycle.compose.LifecycleStartStopEffectScope r6, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleStartStopEffectScope, ? extends androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult> r7, androidx.compose.runtime.Composer r8, int r9) {
            r0 = 228371534(0xd9cac4e, float:9.655723E-31)
            androidx.compose.runtime.Composer r8 = r8.startRestartGroup(r0)
            java.lang.String r1 = "C(LifecycleStartEffectImpl)P(1,2)358@16483L661,358@16443L701:LifecycleEffect.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r1)
            r1 = r9 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r8.changedInstance(r5)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r9
            goto L1c
        L1b:
            r1 = r9
        L1c:
            r2 = r9 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r8.changedInstance(r6)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r9 & 384(0x180, float:5.38E-43)
            r3 = 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L3d
            boolean r2 = r8.changedInstance(r7)
            if (r2 == 0) goto L3a
            r2 = r3
            goto L3c
        L3a:
            r2 = 128(0x80, float:1.8E-43)
        L3c:
            r1 = r1 | r2
        L3d:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r2 != r4) goto L4e
            boolean r2 = r8.getSkipping()
            if (r2 != 0) goto L4a
            goto L4e
        L4a:
            r8.skipToGroupEnd()
            goto La2
        L4e:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L5a
            r2 = -1
            java.lang.String r4 = "androidx.lifecycle.compose.LifecycleStartEffectImpl (LifecycleEffect.kt:357)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r4)
        L5a:
            r0 = -1076218333(0xffffffffbfda3623, float:-1.7047771)
            r8.startReplaceableGroup(r0)
            java.lang.String r0 = "CC(remember):LifecycleEffect.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r0)
            boolean r0 = r8.changedInstance(r6)
            r2 = r1 & 896(0x380, float:1.256E-42)
            if (r2 != r3) goto L6f
            r2 = 1
            goto L70
        L6f:
            r2 = 0
        L70:
            r0 = r0 | r2
            boolean r2 = r8.changedInstance(r5)
            r0 = r0 | r2
            java.lang.Object r2 = r8.rememberedValue()
            if (r0 != 0) goto L84
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto L8f
        L84:
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffectImpl$1$1 r0 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffectImpl$1$1
            r0.<init>(r5, r6, r7)
            r2 = r0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r8.updateRememberedValue(r2)
        L8f:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r8.endReplaceableGroup()
            r0 = r1 & 126(0x7e, float:1.77E-43)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r5, r6, r2, r8, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto La2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La2:
            androidx.compose.runtime.ScopeUpdateScope r8 = r8.endRestartGroup()
            if (r8 == 0) goto Lb2
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffectImpl$2 r0 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffectImpl$2
            r0.<init>(r5, r6, r7, r9)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r8.updateScope(r0)
        Lb2:
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$LifecycleEventEffect$lambda$0(androidx.compose.runtime.State r0) {
            kotlin.jvm.functions.Function0 r0 = LifecycleEventEffect$lambda$0(r0)
            return r0
    }

    public static final /* synthetic */ void access$LifecycleResumeEffectImpl(androidx.lifecycle.LifecycleOwner r0, androidx.lifecycle.compose.LifecycleResumePauseEffectScope r1, kotlin.jvm.functions.Function1 r2, androidx.compose.runtime.Composer r3, int r4) {
            LifecycleResumeEffectImpl(r0, r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ void access$LifecycleStartEffectImpl(androidx.lifecycle.LifecycleOwner r0, androidx.lifecycle.compose.LifecycleStartStopEffectScope r1, kotlin.jvm.functions.Function1 r2, androidx.compose.runtime.Composer r3, int r4) {
            LifecycleStartEffectImpl(r0, r1, r2, r3, r4)
            return
    }
}
