package androidx.compose.runtime.saveable;
/* compiled from: RememberSaveable.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a>\u0010\u0006\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b0\u0007\"\u0004\b\u0000\u0010\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u0002H\t\u0012\u0006\b\u0001\u0012\u00020\u00050\u0007H\u0002\u001aa\u0010\u000b\u001a\u0002H\t\"\b\b\u0000\u0010\t*\u00020\u00052\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\r\"\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u0002H\t\u0012\u0006\b\u0001\u0012\u00020\u00050\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\t0\u0011H\u0007¢\u0006\u0002\u0010\u0012\u001ag\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\t0\b\"\u0004\b\u0000\u0010\t2\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\r\"\u0004\u0018\u00010\u00052\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u0002H\t\u0012\u0006\b\u0001\u0012\u00020\u00050\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\b0\u0011H\u0007¢\u0006\u0002\u0010\u0014\u001a\u0016\u0010\u0015\u001a\u00020\u0016*\u00020\u00172\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"MaxSupportedRadix", "", "generateCannotBeSavedErrorMessage", "", "value", "", "mutableStateSaver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/runtime/MutableState;", "T", "inner", "rememberSaveable", "inputs", "", "saver", "key", "init", "Lkotlin/Function0;", "([Ljava/lang/Object;Landroidx/compose/runtime/saveable/Saver;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Ljava/lang/Object;", "stateSaver", "([Ljava/lang/Object;Landroidx/compose/runtime/saveable/Saver;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/MutableState;", "requireCanBeSaved", "", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "runtime-saveable_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RememberSaveableKt {
    private static final int MaxSupportedRadix = 36;

    static {
            return
    }

    public static final /* synthetic */ void access$requireCanBeSaved(androidx.compose.runtime.saveable.SaveableStateRegistry r0, java.lang.Object r1) {
            requireCanBeSaved(r0, r1)
            return
    }

    public static final java.lang.String generateCannotBeSavedErrorMessage(java.lang.Object r1) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r0 = " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable()."
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r1 = r1.toString()
            return r1
    }

    private static final <T> androidx.compose.runtime.saveable.Saver<androidx.compose.runtime.MutableState<T>, androidx.compose.runtime.MutableState<java.lang.Object>> mutableStateSaver(androidx.compose.runtime.saveable.Saver<T, ? extends java.lang.Object> r2) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.mutableStateSaver, kotlin.Any>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.compose.runtime.saveable.RememberSaveableKt$mutableStateSaver$1$1 r0 = new androidx.compose.runtime.saveable.RememberSaveableKt$mutableStateSaver$1$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.runtime.saveable.RememberSaveableKt$mutableStateSaver$1$2 r1 = new androidx.compose.runtime.saveable.RememberSaveableKt$mutableStateSaver$1$2
            r1.<init>(r2)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r2 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            return r2
    }

    public static final <T> androidx.compose.runtime.MutableState<T> rememberSaveable(java.lang.Object[] r9, androidx.compose.runtime.saveable.Saver<T, ? extends java.lang.Object> r10, java.lang.String r11, kotlin.jvm.functions.Function0<? extends androidx.compose.runtime.MutableState<T>> r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            java.lang.String r0 = "C(rememberSaveable)P(1,3,2)127@5317L106:RememberSaveable.kt#r2ddri"
            r1 = -202053668(0xfffffffff3f4e7dc, float:-3.8806857E31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            r15 = r15 & 4
            if (r15 == 0) goto Ld
            r11 = 0
        Ld:
            r4 = r11
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L1a
            r11 = -1
            java.lang.String r15 = "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:127)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r11, r15)
        L1a:
            int r11 = r9.length
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r9, r11)
            androidx.compose.runtime.saveable.Saver r3 = mutableStateSaver(r10)
            r7 = r14 & 8064(0x1f80, float:1.13E-41)
            r8 = 0
            r5 = r12
            r6 = r13
            java.lang.Object r9 = m3426rememberSaveable(r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.runtime.MutableState r9 = (androidx.compose.runtime.MutableState) r9
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L37
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L37:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            return r9
    }

    /* renamed from: rememberSaveable  reason: collision with other method in class */
    public static final <T> T m3426rememberSaveable(java.lang.Object[] r9, androidx.compose.runtime.saveable.Saver<T, ? extends java.lang.Object> r10, java.lang.String r11, kotlin.jvm.functions.Function0<? extends T> r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            java.lang.String r0 = "C(rememberSaveable)P(1,3,2)71@3180L23,81@3526L7,83@3552L313,93@3951L71,93@3940L82:RememberSaveable.kt#r2ddri"
            r1 = 441892779(0x1a56bfab, float:4.440899E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            r0 = r15 & 2
            if (r0 == 0) goto L10
            androidx.compose.runtime.saveable.Saver r10 = androidx.compose.runtime.saveable.SaverKt.autoSaver()
        L10:
            r15 = r15 & 4
            r0 = 0
            if (r15 == 0) goto L16
            r11 = r0
        L16:
            boolean r15 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r15 == 0) goto L22
            r15 = -1
            java.lang.String r2 = "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:70)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r15, r2)
        L22:
            r15 = 0
            int r1 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r15)
            r2 = r11
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            if (r2 == 0) goto L32
            int r2 = r2.length()
            if (r2 != 0) goto L42
        L32:
            int r11 = androidx.compose.runtime.saveable.RememberSaveableKt.MaxSupportedRadix
            int r11 = kotlin.text.CharsKt.checkRadix(r11)
            java.lang.String r11 = java.lang.Integer.toString(r1, r11)
            java.lang.String r1 = "toString(this, checkRadix(radix))"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r1)
        L42:
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10, r1)
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.runtime.saveable.SaveableStateRegistryKt.getLocalSaveableStateRegistry()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r3)
            java.lang.Object r1 = r13.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.saveable.SaveableStateRegistry r1 = (androidx.compose.runtime.saveable.SaveableStateRegistry) r1
            r2 = -1519365315(0xffffffffa570533d, float:-2.0844884E-16)
            java.lang.String r8 = "CC(remember):RememberSaveable.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r8)
            java.lang.Object r2 = r13.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto L92
            if (r1 == 0) goto L7e
            java.lang.Object r2 = r1.consumeRestored(r11)
            if (r2 == 0) goto L7e
            java.lang.Object r0 = r10.restore(r2)
        L7e:
            if (r0 != 0) goto L84
            java.lang.Object r0 = r12.invoke()
        L84:
            r6 = r0
            androidx.compose.runtime.saveable.SaveableHolder r0 = new androidx.compose.runtime.saveable.SaveableHolder
            r2 = r0
            r3 = r10
            r4 = r1
            r5 = r11
            r7 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            r13.updateRememberedValue(r0)
        L92:
            r3 = r2
            androidx.compose.runtime.saveable.SaveableHolder r3 = (androidx.compose.runtime.saveable.SaveableHolder) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            java.lang.Object r0 = r3.getValueIfInputsDidntChange(r9)
            if (r0 != 0) goto La2
            java.lang.Object r0 = r12.invoke()
        La2:
            r12 = -1519352789(0xffffffffa570842b, float:-2.0861462E-16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r12, r8)
            boolean r12 = r13.changedInstance(r3)
            r2 = r14 & 112(0x70, float:1.57E-43)
            r2 = r2 ^ 48
            r4 = 32
            if (r2 <= r4) goto Lba
            boolean r2 = r13.changedInstance(r10)
            if (r2 != 0) goto Lbe
        Lba:
            r14 = r14 & 48
            if (r14 != r4) goto Lc0
        Lbe:
            r14 = 1
            goto Lc1
        Lc0:
            r14 = r15
        Lc1:
            r12 = r12 | r14
            boolean r14 = r13.changedInstance(r1)
            r12 = r12 | r14
            boolean r14 = r13.changed(r11)
            r12 = r12 | r14
            boolean r14 = r13.changedInstance(r0)
            r12 = r12 | r14
            boolean r14 = r13.changedInstance(r9)
            r12 = r12 | r14
            java.lang.Object r14 = r13.rememberedValue()
            if (r12 != 0) goto Le4
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r14 != r12) goto Lf5
        Le4:
            androidx.compose.runtime.saveable.RememberSaveableKt$rememberSaveable$1$1 r12 = new androidx.compose.runtime.saveable.RememberSaveableKt$rememberSaveable$1$1
            r2 = r12
            r4 = r10
            r5 = r1
            r6 = r11
            r7 = r0
            r8 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r14 = r12
            kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
            r13.updateRememberedValue(r14)
        Lf5:
            kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.EffectsKt.SideEffect(r14, r13, r15)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L106
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L106:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            return r0
    }

    private static final void requireCanBeSaved(androidx.compose.runtime.saveable.SaveableStateRegistry r2, java.lang.Object r3) {
            if (r3 == 0) goto L53
            boolean r2 = r2.canBeSaved(r3)
            if (r2 != 0) goto L53
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            boolean r0 = r3 instanceof androidx.compose.runtime.snapshots.SnapshotMutableState
            if (r0 == 0) goto L4b
            androidx.compose.runtime.snapshots.SnapshotMutableState r3 = (androidx.compose.runtime.snapshots.SnapshotMutableState) r3
            androidx.compose.runtime.SnapshotMutationPolicy r0 = r3.getPolicy()
            androidx.compose.runtime.SnapshotMutationPolicy r1 = androidx.compose.runtime.SnapshotStateKt.neverEqualPolicy()
            if (r0 == r1) goto L31
            androidx.compose.runtime.SnapshotMutationPolicy r0 = r3.getPolicy()
            androidx.compose.runtime.SnapshotMutationPolicy r1 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            if (r0 == r1) goto L31
            androidx.compose.runtime.SnapshotMutationPolicy r0 = r3.getPolicy()
            androidx.compose.runtime.SnapshotMutationPolicy r1 = androidx.compose.runtime.SnapshotStateKt.referentialEqualityPolicy()
            if (r0 == r1) goto L31
            java.lang.String r3 = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver"
            goto L4f
        L31:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MutableState containing "
            r0.<init>(r1)
            java.lang.Object r3 = r3.getValue()
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable()."
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            goto L4f
        L4b:
            java.lang.String r3 = generateCannotBeSavedErrorMessage(r3)
        L4f:
            r2.<init>(r3)
            throw r2
        L53:
            return
    }
}
