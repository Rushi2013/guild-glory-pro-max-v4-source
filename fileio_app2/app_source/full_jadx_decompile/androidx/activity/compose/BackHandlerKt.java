package androidx.activity.compose;
/* compiled from: BackHandler.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\u0010\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005X\u008a\u0084\u0002"}, d2 = {"BackHandler", "", "enabled", "", "onBack", "Lkotlin/Function0;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "activity-compose_release", "currentOnBack"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BackHandlerKt {
    public static final void BackHandler(boolean r7, kotlin.jvm.functions.Function0<kotlin.Unit> r8, androidx.compose.runtime.Composer r9, int r10, int r11) {
            r0 = -361453782(0xffffffffea74a72a, float:-7.3941827E25)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            java.lang.String r0 = "C(BackHandler)83@3458L28,85@3588L171,93@3860L48,93@3849L59,*96@3981L7,99@4160L7,100@4221L253,100@4172L302:BackHandler.kt#q1dkbc"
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
            goto L10b
        L4c:
            if (r0 == 0) goto L4f
            r7 = 1
        L4f:
            int r0 = r1 >> 3
            r0 = r0 & 14
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r8, r9, r0)
            r1 = -971159753(0xffffffffc61d4737, float:-10065.804)
            r9.startReplaceableGroup(r1)
            java.lang.String r1 = "CC(remember):BackHandler.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            java.lang.Object r2 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto L76
            androidx.activity.compose.BackHandlerKt$BackHandler$backCallback$1$1 r2 = new androidx.activity.compose.BackHandlerKt$BackHandler$backCallback$1$1
            r2.<init>(r7, r0)
            r9.updateRememberedValue(r2)
        L76:
            androidx.activity.compose.BackHandlerKt$BackHandler$backCallback$1$1 r2 = (androidx.activity.compose.BackHandlerKt$BackHandler$backCallback$1$1) r2
            r9.endReplaceableGroup()
            r0 = -971159481(0xffffffffc61d4847, float:-10066.069)
            r9.startReplaceableGroup(r0)
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            boolean r0 = r9.changed(r2)
            boolean r3 = r9.changed(r7)
            r0 = r0 | r3
            java.lang.Object r3 = r9.rememberedValue()
            if (r0 != 0) goto L9b
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r3 != r0) goto La6
        L9b:
            androidx.activity.compose.BackHandlerKt$BackHandler$1$1 r0 = new androidx.activity.compose.BackHandlerKt$BackHandler$1$1
            r0.<init>(r2, r7)
            r3 = r0
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r9.updateRememberedValue(r3)
        La6:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r9.endReplaceableGroup()
            r0 = 0
            androidx.compose.runtime.EffectsKt.SideEffect(r3, r9, r0)
            androidx.activity.compose.LocalOnBackPressedDispatcherOwner r3 = androidx.activity.compose.LocalOnBackPressedDispatcherOwner.INSTANCE
            r4 = 6
            androidx.activity.OnBackPressedDispatcherOwner r3 = r3.getCurrent(r9, r4)
            if (r3 == 0) goto L11c
            androidx.activity.OnBackPressedDispatcher r3 = r3.getOnBackPressedDispatcher()
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            r5 = 103361330(0x6292b32, float:3.1817102E-35)
            java.lang.String r6 = "C:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r5, r6)
            java.lang.Object r4 = r9.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.lifecycle.LifecycleOwner r4 = (androidx.lifecycle.LifecycleOwner) r4
            r5 = -971159120(0xffffffffc61d49b0, float:-10066.422)
            r9.startReplaceableGroup(r5)
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            boolean r1 = r9.changed(r3)
            boolean r5 = r9.changed(r4)
            r1 = r1 | r5
            boolean r5 = r9.changed(r2)
            r1 = r1 | r5
            java.lang.Object r5 = r9.rememberedValue()
            if (r1 != 0) goto Lf8
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r5 != r1) goto L103
        Lf8:
            androidx.activity.compose.BackHandlerKt$BackHandler$2$1 r1 = new androidx.activity.compose.BackHandlerKt$BackHandler$2$1
            r1.<init>(r3, r4, r2)
            r5 = r1
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r9.updateRememberedValue(r5)
        L103:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r9.endReplaceableGroup()
            androidx.compose.runtime.EffectsKt.DisposableEffect(r4, r3, r5, r9, r0)
        L10b:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto L11b
            androidx.activity.compose.BackHandlerKt$BackHandler$3 r0 = new androidx.activity.compose.BackHandlerKt$BackHandler$3
            r0.<init>(r7, r8, r10, r11)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r9.updateScope(r0)
        L11b:
            return
        L11c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner"
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
    }

    private static final kotlin.jvm.functions.Function0<kotlin.Unit> BackHandler$lambda$0(androidx.compose.runtime.State<? extends kotlin.jvm.functions.Function0<kotlin.Unit>> r0) {
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$BackHandler$lambda$0(androidx.compose.runtime.State r0) {
            kotlin.jvm.functions.Function0 r0 = BackHandler$lambda$0(r0)
            return r0
    }
}
