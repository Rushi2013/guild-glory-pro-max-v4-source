package androidx.activity.compose;
/* compiled from: PredictiveBackHandler.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001aZ\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032A\u0010\u0004\u001a=\b\u0001\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\b0\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0005H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f²\u0006E\u0010\u0010\u001a=\b\u0001\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\b0\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0005X\u008a\u0084\u0002"}, d2 = {"PredictiveBackHandler", "", "enabled", "", "onBack", "Lkotlin/Function2;", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/activity/BackEventCompat;", "Lkotlin/jvm/JvmSuppressWildcards;", "Lkotlin/ParameterName;", "name", "progress", "Lkotlin/coroutines/Continuation;", "", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "activity-compose_release", "currentOnBack"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PredictiveBackHandlerKt {
    public static final void PredictiveBackHandler(boolean r7, kotlin.jvm.functions.Function2<kotlinx.coroutines.flow.Flow<androidx.activity.BackEventCompat>, ? super kotlin.coroutines.Continuation<kotlin.Unit>, ? extends java.lang.Object> r8, androidx.compose.runtime.Composer r9, int r10, int r11) {
            r0 = -642000585(0xffffffffd9bbd937, float:-6.6093314E15)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            java.lang.String r0 = "C(PredictiveBackHandler)77@3028L28,78@3079L24,81@3175L2013,128@5194L176,*136@5444L7,140@5632L7,142@5694L137,142@5645L186:PredictiveBackHandler.kt#q1dkbc"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r0)
            r0 = r11 & 1
            if (r0 == 0) goto L13
            r1 = r10 | 6
            goto L23
        L13:
            r1 = r10 & 6
            if (r1 != 0) goto L22
            boolean r1 = r9.changed(r7)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r10
            goto L23
        L22:
            r1 = r10
        L23:
            r2 = r11 & 2
            if (r2 == 0) goto L2a
            r1 = r1 | 48
            goto L3a
        L2a:
            r2 = r10 & 48
            if (r2 != 0) goto L3a
            boolean r2 = r9.changed(r8)
            if (r2 == 0) goto L37
            r2 = 32
            goto L39
        L37:
            r2 = 16
        L39:
            r1 = r1 | r2
        L3a:
            r2 = r1 & 19
            r3 = 18
            if (r2 != r3) goto L4c
            boolean r2 = r9.getSkipping()
            if (r2 != 0) goto L47
            goto L4c
        L47:
            r9.skipToGroupEnd()
            goto L12d
        L4c:
            if (r0 == 0) goto L4f
            r7 = 1
        L4f:
            int r0 = r1 >> 3
            r0 = r0 & 14
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r8, r9, r0)
            r2 = -723524056(0xffffffffd4dfe628, float:-7.6931127E12)
            r9.startReplaceableGroup(r2)
            java.lang.String r2 = "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r2)
            r2 = -3687241(0xffffffffffc7bcb7, float:NaN)
            r9.startReplaceableGroup(r2)
            java.lang.String r2 = "C(remember):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r2)
            java.lang.Object r2 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto L8a
            kotlin.coroutines.EmptyCoroutineContext r2 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            kotlinx.coroutines.CoroutineScope r2 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r2, r9)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r3 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r3.<init>(r2)
            r9.updateRememberedValue(r3)
            r2 = r3
        L8a:
            r9.endReplaceableGroup()
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r2 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r2
            kotlinx.coroutines.CoroutineScope r2 = r2.getCoroutineScope()
            r9.endReplaceableGroup()
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            r4 = -1071578855(0xffffffffc0210119, float:-2.515692)
            r9.startReplaceableGroup(r4)
            java.lang.String r4 = "CC(remember):PredictiveBackHandler.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r4)
            java.lang.Object r5 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r5 != r6) goto Lba
            androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1 r5 = new androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1
            r5.<init>(r7, r3, r2, r0)
            r9.updateRememberedValue(r5)
        Lba:
            androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1 r5 = (androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$backCallBack$1$1) r5
            r9.endReplaceableGroup()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
            androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$1 r2 = new androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$1
            r6 = 0
            r2.<init>(r5, r7, r3, r6)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r1 = r1 & 14
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r0, r2, r9, r1)
            androidx.activity.compose.LocalOnBackPressedDispatcherOwner r0 = androidx.activity.compose.LocalOnBackPressedDispatcherOwner.INSTANCE
            r1 = 6
            androidx.activity.OnBackPressedDispatcherOwner r0 = r0.getCurrent(r9, r1)
            if (r0 == 0) goto L13e
            androidx.activity.OnBackPressedDispatcher r0 = r0.getOnBackPressedDispatcher()
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            r2 = 103361330(0x6292b32, float:3.1817102E-35)
            java.lang.String r3 = "C:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r2, r3)
            java.lang.Object r1 = r9.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
            r2 = -1071576336(0xffffffffc0210af0, float:-2.5162926)
            r9.startReplaceableGroup(r2)
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r4)
            boolean r2 = r9.changed(r0)
            boolean r3 = r9.changed(r1)
            r2 = r2 | r3
            boolean r3 = r9.changed(r5)
            r2 = r2 | r3
            java.lang.Object r3 = r9.rememberedValue()
            if (r2 != 0) goto L119
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L124
        L119:
            androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$2$1 r2 = new androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$2$1
            r2.<init>(r0, r1, r5)
            r3 = r2
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r9.updateRememberedValue(r3)
        L124:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r9.endReplaceableGroup()
            r2 = 0
            androidx.compose.runtime.EffectsKt.DisposableEffect(r1, r0, r3, r9, r2)
        L12d:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto L13d
            androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$3 r0 = new androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$3
            r0.<init>(r7, r8, r10, r11)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r9.updateScope(r0)
        L13d:
            return
        L13e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner"
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
    }

    private static final kotlin.jvm.functions.Function2<kotlinx.coroutines.flow.Flow<androidx.activity.BackEventCompat>, kotlin.coroutines.Continuation<kotlin.Unit>, java.lang.Object> PredictiveBackHandler$lambda$0(androidx.compose.runtime.State<? extends kotlin.jvm.functions.Function2<kotlinx.coroutines.flow.Flow<androidx.activity.BackEventCompat>, ? super kotlin.coroutines.Continuation<kotlin.Unit>, ? extends java.lang.Object>> r0) {
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function2 access$PredictiveBackHandler$lambda$0(androidx.compose.runtime.State r0) {
            kotlin.jvm.functions.Function2 r0 = PredictiveBackHandler$lambda$0(r0)
            return r0
    }
}
