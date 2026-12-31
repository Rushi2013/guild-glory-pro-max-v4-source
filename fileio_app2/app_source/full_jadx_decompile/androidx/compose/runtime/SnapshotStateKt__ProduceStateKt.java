package androidx.compose.runtime;
/* compiled from: ProduceState.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\u001an\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052-\u0010\b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010\u000e\u001ad\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052-\u0010\b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010\u000f\u001aZ\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052-\u0010\b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010\u0010\u001ah\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\u0016\u0010\u0011\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0012\"\u0004\u0018\u00010\u00052-\u0010\b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010\u0013\u001aP\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022-\u0010\b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"produceState", "Landroidx/compose/runtime/State;", "T", "initialValue", "key1", "", "key2", "key3", "producer", "Lkotlin/Function2;", "Landroidx/compose/runtime/ProduceStateScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "keys", "", "(Ljava/lang/Object;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "runtime_release"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "androidx/compose/runtime/SnapshotStateKt")
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final /* synthetic */ class SnapshotStateKt__ProduceStateKt {
    public static final <T> androidx.compose.runtime.State<T> produceState(T r8, java.lang.Object r9, java.lang.Object r10, java.lang.Object r11, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.ProduceStateScope<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r12, androidx.compose.runtime.Composer r13, int r14) {
            java.lang.String r0 = "C(produceState)182@6956L41,183@7035L74,183@7002L107:ProduceState.kt#9igjgp"
            r1 = 1807205155(0x6bb7c323, float:4.4430986E26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.produceState (ProduceState.kt:181)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r0, r2)
        L14:
            r0 = 2143129681(0x7fbd9051, float:NaN)
            java.lang.String r1 = "CC(remember):ProduceState.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r1)
            java.lang.Object r0 = r13.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            r3 = 0
            if (r0 != r2) goto L31
            r0 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r8, r3, r0, r3)
            r13.updateRememberedValue(r0)
        L31:
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r8 = 2143132242(0x7fbd9a52, float:NaN)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r8, r1)
            boolean r8 = r13.changedInstance(r12)
            java.lang.Object r1 = r13.rememberedValue()
            if (r8 != 0) goto L4e
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r1 != r8) goto L59
        L4e:
            androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$4$1 r8 = new androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$4$1
            r8.<init>(r12, r0, r3)
            r1 = r8
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r13.updateRememberedValue(r1)
        L59:
            r5 = r1
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            int r8 = r14 >> 3
            r7 = r8 & 1022(0x3fe, float:1.432E-42)
            r2 = r9
            r3 = r10
            r4 = r11
            r6 = r13
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r2, r3, r4, r5, r6, r7)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L73
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L73:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            return r0
    }

    public static final <T> androidx.compose.runtime.State<T> produceState(T r4, java.lang.Object r5, java.lang.Object r6, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.ProduceStateScope<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, androidx.compose.runtime.Composer r8, int r9) {
            java.lang.String r0 = "C(produceState)147@5571L41,148@5644L74,148@5617L101:ProduceState.kt#9igjgp"
            r1 = -1703169085(0xffffffff9a7bb3c3, float:-5.2050794E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.produceState (ProduceState.kt:146)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r0, r2)
        L14:
            r0 = 2143085361(0x7fbce331, float:NaN)
            java.lang.String r1 = "CC(remember):ProduceState.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r1)
            java.lang.Object r0 = r8.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            r3 = 0
            if (r0 != r2) goto L31
            r0 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r3, r0, r3)
            r8.updateRememberedValue(r0)
        L31:
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r4 = 2143087730(0x7fbcec72, float:NaN)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r4, r1)
            boolean r4 = r8.changedInstance(r7)
            java.lang.Object r1 = r8.rememberedValue()
            if (r4 != 0) goto L4e
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r1 != r4) goto L59
        L4e:
            androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$3$1 r4 = new androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$3$1
            r4.<init>(r7, r0, r3)
            r1 = r4
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r8.updateRememberedValue(r1)
        L59:
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            int r4 = r9 >> 3
            r4 = r4 & 126(0x7e, float:1.77E-43)
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r5, r6, r1, r8, r4)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L6e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6e:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            return r0
    }

    public static final <T> androidx.compose.runtime.State<T> produceState(T r4, java.lang.Object r5, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.ProduceStateScope<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r6, androidx.compose.runtime.Composer r7, int r8) {
            java.lang.String r0 = "C(produceState)113@4223L41,114@4290L74,114@4269L95:ProduceState.kt#9igjgp"
            r1 = -1928268701(0xffffffff8d10f463, float:-4.4667596E-31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.produceState (ProduceState.kt:112)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r0, r2)
        L14:
            r0 = 2143042225(0x7fbc3ab1, float:NaN)
            java.lang.String r1 = "CC(remember):ProduceState.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            java.lang.Object r0 = r7.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            r3 = 0
            if (r0 != r2) goto L31
            r0 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r3, r0, r3)
            r7.updateRememberedValue(r0)
        L31:
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            r4 = 2143044402(0x7fbc4332, float:NaN)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r4, r1)
            boolean r4 = r7.changedInstance(r6)
            java.lang.Object r1 = r7.rememberedValue()
            if (r4 != 0) goto L4e
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r1 != r4) goto L59
        L4e:
            androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$2$1 r4 = new androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$2$1
            r4.<init>(r6, r0, r3)
            r1 = r4
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r7.updateRememberedValue(r1)
        L59:
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            int r4 = r8 >> 3
            r4 = r4 & 14
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r5, r1, r7, r4)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L6e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6e:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            return r0
    }

    public static final <T> androidx.compose.runtime.State<T> produceState(T r3, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.ProduceStateScope<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4, androidx.compose.runtime.Composer r5, int r6) {
            java.lang.String r0 = "C(produceState)80@2911L41,81@2978L74,81@2957L95:ProduceState.kt#9igjgp"
            r1 = 10454275(0x9f8503, float:1.464956E-38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.produceState (ProduceState.kt:79)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r6, r0, r2)
        L14:
            r6 = 2143000241(0x7fbb96b1, float:NaN)
            java.lang.String r0 = "CC(remember):ProduceState.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r6, r0)
            java.lang.Object r6 = r5.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            r2 = 0
            if (r6 != r1) goto L31
            r6 = 2
            androidx.compose.runtime.MutableState r6 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r2, r6, r2)
            r5.updateRememberedValue(r6)
        L31:
            androidx.compose.runtime.MutableState r6 = (androidx.compose.runtime.MutableState) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r1 = 2143002418(0x7fbb9f32, float:NaN)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            boolean r0 = r5.changedInstance(r4)
            java.lang.Object r1 = r5.rememberedValue()
            if (r0 != 0) goto L50
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L5b
        L50:
            androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$1$1 r0 = new androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$1$1
            r0.<init>(r4, r6, r2)
            r1 = r0
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r5.updateRememberedValue(r1)
        L5b:
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r4 = 6
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r3, r1, r5, r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L6d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6d:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.State r6 = (androidx.compose.runtime.State) r6
            return r6
    }

    public static final <T> androidx.compose.runtime.State<T> produceState(T r3, java.lang.Object[] r4, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.ProduceStateScope<T>, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r5, androidx.compose.runtime.Composer r6, int r7) {
            java.lang.String r0 = "C(produceState)215@8286L41,217@8430L74,217@8402L102:ProduceState.kt#9igjgp"
            r1 = 490154582(0x1d372a56, float:2.4241736E-21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.produceState (ProduceState.kt:214)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r7, r0, r2)
        L14:
            r7 = 2143172241(0x7fbe3691, float:NaN)
            java.lang.String r0 = "CC(remember):ProduceState.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r7, r0)
            java.lang.Object r7 = r6.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            r2 = 0
            if (r7 != r1) goto L31
            r7 = 2
            androidx.compose.runtime.MutableState r7 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r2, r7, r2)
            r6.updateRememberedValue(r7)
        L31:
            androidx.compose.runtime.MutableState r7 = (androidx.compose.runtime.MutableState) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            int r3 = r4.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r4, r3)
            r4 = 2143176882(0x7fbe48b2, float:NaN)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r4, r0)
            boolean r4 = r6.changedInstance(r5)
            java.lang.Object r0 = r6.rememberedValue()
            if (r4 != 0) goto L53
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r0 != r4) goto L5e
        L53:
            androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$5$1 r4 = new androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$5$1
            r4.<init>(r5, r7, r2)
            r0 = r4
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r6.updateRememberedValue(r0)
        L5e:
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            r4 = 0
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r3, r0, r6, r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L70
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L70:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.runtime.State r7 = (androidx.compose.runtime.State) r7
            return r7
    }
}
