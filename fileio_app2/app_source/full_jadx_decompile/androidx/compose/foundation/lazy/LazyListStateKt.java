package androidx.compose.foundation.lazy;
/* compiled from: LazyListState.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u000b\u001a+\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u000e\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"DeltaThresholdForScrollAnimation", "Landroidx/compose/ui/unit/Dp;", "F", "EmptyLazyListMeasureResult", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "NumberOfItemsToTeleport", "", "rememberLazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "initialFirstVisibleItemIndex", "initialFirstVisibleItemScrollOffset", "(IILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/LazyListState;", "prefetchStrategy", "Landroidx/compose/foundation/lazy/LazyListPrefetchStrategy;", "(IILandroidx/compose/foundation/lazy/LazyListPrefetchStrategy;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/LazyListState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyListStateKt {
    private static final float DeltaThresholdForScrollAnimation = 0.0f;
    private static final androidx.compose.foundation.lazy.LazyListMeasureResult EmptyLazyListMeasureResult = null;
    private static final int NumberOfItemsToTeleport = 100;

    static {
            r0 = 1
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.lazy.LazyListStateKt.DeltaThresholdForScrollAnimation = r0
            androidx.compose.foundation.lazy.LazyListStateKt$EmptyLazyListMeasureResult$1 r0 = new androidx.compose.foundation.lazy.LazyListStateKt$EmptyLazyListMeasureResult$1
            r0.<init>()
            java.util.List r13 = kotlin.collections.CollectionsKt.emptyList()
            androidx.compose.foundation.gestures.Orientation r18 = androidx.compose.foundation.gestures.Orientation.Vertical
            kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            kotlinx.coroutines.CoroutineScope r9 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r1)
            r1 = 2
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            androidx.compose.ui.unit.Density r10 = androidx.compose.ui.unit.DensityKt.Density$default(r3, r4, r1, r2)
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            long r11 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r1, r2, r3, r4, r5, r6)
            androidx.compose.foundation.lazy.LazyListMeasureResult r22 = new androidx.compose.foundation.lazy.LazyListMeasureResult
            r1 = r22
            r6 = r0
            androidx.compose.ui.layout.MeasureResult r6 = (androidx.compose.ui.layout.MeasureResult) r6
            r20 = 0
            r21 = 0
            r2 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            androidx.compose.foundation.lazy.LazyListStateKt.EmptyLazyListMeasureResult = r22
            return
    }

    public static final /* synthetic */ float access$getDeltaThresholdForScrollAnimation$p() {
            float r0 = androidx.compose.foundation.lazy.LazyListStateKt.DeltaThresholdForScrollAnimation
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.lazy.LazyListMeasureResult access$getEmptyLazyListMeasureResult$p() {
            androidx.compose.foundation.lazy.LazyListMeasureResult r0 = androidx.compose.foundation.lazy.LazyListStateKt.EmptyLazyListMeasureResult
            return r0
    }

    public static final androidx.compose.foundation.lazy.LazyListState rememberLazyListState(int r12, int r13, androidx.compose.foundation.lazy.LazyListPrefetchStrategy r14, androidx.compose.runtime.Composer r15, int r16, int r17) {
            r7 = r15
            r0 = r16
            java.lang.String r1 = "C(rememberLazyListState)106@4651L39,108@4804L160,108@4722L242:LazyListState.kt#428nma"
            r2 = 1287535208(0x4cbe3a68, float:9.973434E7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r1)
            r1 = r17 & 1
            r3 = 0
            if (r1 == 0) goto L12
            r1 = r3
            goto L13
        L12:
            r1 = r12
        L13:
            r4 = r17 & 2
            if (r4 == 0) goto L19
            r4 = r3
            goto L1a
        L19:
            r4 = r13
        L1a:
            r5 = 4
            r6 = r17 & 4
            java.lang.String r8 = "CC(remember):LazyListState.kt#9igjgp"
            r9 = 1
            if (r6 == 0) goto L42
            r6 = -61869191(0xfffffffffc4ff379, float:-4.3189746E36)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r6, r8)
            java.lang.Object r6 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r6 != r10) goto L3c
            r6 = 0
            androidx.compose.foundation.lazy.LazyListPrefetchStrategy r6 = androidx.compose.foundation.lazy.LazyListPrefetchStrategyKt.LazyListPrefetchStrategy$default(r3, r9, r6)
            r15.updateRememberedValue(r6)
        L3c:
            androidx.compose.foundation.lazy.LazyListPrefetchStrategy r6 = (androidx.compose.foundation.lazy.LazyListPrefetchStrategy) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            goto L43
        L42:
            r6 = r14
        L43:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L4f
            r10 = -1
            java.lang.String r11 = "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:107)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r10, r11)
        L4f:
            java.lang.Object[] r2 = new java.lang.Object[]{r6}
            androidx.compose.foundation.lazy.LazyListState$Companion r10 = androidx.compose.foundation.lazy.LazyListState.Companion
            androidx.compose.runtime.saveable.Saver r10 = r10.saver$foundation_release(r6)
            r11 = -61864174(0xfffffffffc500712, float:-4.3205646E36)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r11, r8)
            r8 = r0 & 14
            r8 = r8 ^ 6
            if (r8 <= r5) goto L6b
            boolean r8 = r15.changed(r1)
            if (r8 != 0) goto L6f
        L6b:
            r8 = r0 & 6
            if (r8 != r5) goto L71
        L6f:
            r5 = r9
            goto L72
        L71:
            r5 = r3
        L72:
            r8 = r0 & 112(0x70, float:1.57E-43)
            r8 = r8 ^ 48
            r11 = 32
            if (r8 <= r11) goto L80
            boolean r8 = r15.changed(r4)
            if (r8 != 0) goto L84
        L80:
            r8 = r0 & 48
            if (r8 != r11) goto L86
        L84:
            r8 = r9
            goto L87
        L86:
            r8 = r3
        L87:
            r5 = r5 | r8
            r8 = r0 & 896(0x380, float:1.256E-42)
            r8 = r8 ^ 384(0x180, float:5.38E-43)
            r11 = 256(0x100, float:3.59E-43)
            if (r8 <= r11) goto L96
            boolean r8 = r15.changedInstance(r6)
            if (r8 != 0) goto L9a
        L96:
            r0 = r0 & 384(0x180, float:5.38E-43)
            if (r0 != r11) goto L9b
        L9a:
            r3 = r9
        L9b:
            r0 = r5 | r3
            java.lang.Object r3 = r15.rememberedValue()
            if (r0 != 0) goto Lab
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r3 != r0) goto Lb6
        Lab:
            androidx.compose.foundation.lazy.LazyListStateKt$rememberLazyListState$3$1 r0 = new androidx.compose.foundation.lazy.LazyListStateKt$rememberLazyListState$3$1
            r0.<init>(r1, r4, r6)
            r3 = r0
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r15.updateRememberedValue(r3)
        Lb6:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r5 = 0
            r6 = 4
            r4 = 0
            r0 = r2
            r1 = r10
            r2 = r4
            r4 = r15
            java.lang.Object r0 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r0, r1, r2, r3, r4, r5, r6)
            androidx.compose.foundation.lazy.LazyListState r0 = (androidx.compose.foundation.lazy.LazyListState) r0
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Ld1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ld1:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            return r0
    }

    public static final androidx.compose.foundation.lazy.LazyListState rememberLazyListState(int r10, int r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            java.lang.String r0 = "C(rememberLazyListState)81@3758L130,81@3712L176:LazyListState.kt#428nma"
            r1 = 1470655220(0x57a86af4, float:3.7035463E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r0)
            r0 = r14 & 1
            r2 = 0
            if (r0 == 0) goto Le
            r10 = r2
        Le:
            r14 = r14 & 2
            if (r14 == 0) goto L13
            r11 = r2
        L13:
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L1f
            r14 = -1
            java.lang.String r0 = "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:80)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r13, r14, r0)
        L1f:
            java.lang.Object[] r3 = new java.lang.Object[r2]
            androidx.compose.foundation.lazy.LazyListState$Companion r14 = androidx.compose.foundation.lazy.LazyListState.Companion
            androidx.compose.runtime.saveable.Saver r4 = r14.getSaver()
            r14 = -61897676(0xfffffffffc4f8434, float:-4.3099474E36)
            java.lang.String r0 = "CC(remember):LazyListState.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r14, r0)
            r14 = r13 & 14
            r14 = r14 ^ 6
            r0 = 4
            r1 = 1
            if (r14 <= r0) goto L3d
            boolean r14 = r12.changed(r10)
            if (r14 != 0) goto L41
        L3d:
            r14 = r13 & 6
            if (r14 != r0) goto L43
        L41:
            r14 = r1
            goto L44
        L43:
            r14 = r2
        L44:
            r0 = r13 & 112(0x70, float:1.57E-43)
            r0 = r0 ^ 48
            r5 = 32
            if (r0 <= r5) goto L52
            boolean r0 = r12.changed(r11)
            if (r0 != 0) goto L56
        L52:
            r13 = r13 & 48
            if (r13 != r5) goto L57
        L56:
            r2 = r1
        L57:
            r13 = r14 | r2
            java.lang.Object r14 = r12.rememberedValue()
            if (r13 != 0) goto L67
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r14 != r13) goto L72
        L67:
            androidx.compose.foundation.lazy.LazyListStateKt$rememberLazyListState$1$1 r13 = new androidx.compose.foundation.lazy.LazyListStateKt$rememberLazyListState$1$1
            r13.<init>(r10, r11)
            r14 = r13
            kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
            r12.updateRememberedValue(r14)
        L72:
            r6 = r14
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r8 = 0
            r9 = 4
            r5 = 0
            r7 = r12
            java.lang.Object r10 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r3, r4, r5, r6, r7, r8, r9)
            androidx.compose.foundation.lazy.LazyListState r10 = (androidx.compose.foundation.lazy.LazyListState) r10
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L8b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8b:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r10
    }
}
