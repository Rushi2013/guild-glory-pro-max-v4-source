package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridState.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0007\u001a+\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\n\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"EmptyLazyGridLayoutInfo", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "rememberLazyGridState", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "initialFirstVisibleItemIndex", "", "initialFirstVisibleItemScrollOffset", "(IILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/grid/LazyGridState;", "prefetchStrategy", "Landroidx/compose/foundation/lazy/grid/LazyGridPrefetchStrategy;", "(IILandroidx/compose/foundation/lazy/grid/LazyGridPrefetchStrategy;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/grid/LazyGridState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyGridStateKt {
    private static final androidx.compose.foundation.lazy.grid.LazyGridMeasureResult EmptyLazyGridLayoutInfo = null;

    static {
            androidx.compose.foundation.lazy.grid.LazyGridStateKt$EmptyLazyGridLayoutInfo$1 r0 = new androidx.compose.foundation.lazy.grid.LazyGridStateKt$EmptyLazyGridLayoutInfo$1
            r0.<init>()
            java.util.List r12 = kotlin.collections.CollectionsKt.emptyList()
            androidx.compose.foundation.gestures.Orientation r17 = androidx.compose.foundation.gestures.Orientation.Vertical
            r1 = 2
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            androidx.compose.ui.unit.Density r9 = androidx.compose.ui.unit.DensityKt.Density$default(r3, r4, r1, r2)
            kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            kotlinx.coroutines.CoroutineScope r8 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r1)
            androidx.compose.foundation.lazy.grid.LazyGridMeasureResult r20 = new androidx.compose.foundation.lazy.grid.LazyGridMeasureResult
            r1 = r20
            r6 = r0
            androidx.compose.ui.layout.MeasureResult r6 = (androidx.compose.ui.layout.MeasureResult) r6
            androidx.compose.foundation.lazy.grid.LazyGridStateKt$EmptyLazyGridLayoutInfo$2 r0 = androidx.compose.foundation.lazy.grid.LazyGridStateKt$EmptyLazyGridLayoutInfo$2.INSTANCE
            r11 = r0
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r18 = 0
            r19 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r7 = 0
            r10 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            androidx.compose.foundation.lazy.grid.LazyGridStateKt.EmptyLazyGridLayoutInfo = r20
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.lazy.grid.LazyGridMeasureResult access$getEmptyLazyGridLayoutInfo$p() {
            androidx.compose.foundation.lazy.grid.LazyGridMeasureResult r0 = androidx.compose.foundation.lazy.grid.LazyGridStateKt.EmptyLazyGridLayoutInfo
            return r0
    }

    public static final androidx.compose.foundation.lazy.grid.LazyGridState rememberLazyGridState(int r12, int r13, androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy r14, androidx.compose.runtime.Composer r15, int r16, int r17) {
            r7 = r15
            r0 = r16
            java.lang.String r1 = "C(rememberLazyGridState)97@4208L39,99@4361L161,99@4279L243:LazyGridState.kt#7791vq"
            r2 = -20335728(0xfffffffffec9b390, float:-1.3405358E38)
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
            java.lang.String r8 = "CC(remember):LazyGridState.kt#9igjgp"
            r9 = 1
            if (r6 == 0) goto L42
            r6 = -890184503(0xffffffffcaf0dcc9, float:-7892580.5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r6, r8)
            java.lang.Object r6 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r6 != r10) goto L3c
            r6 = 0
            androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy r6 = androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategyKt.LazyGridPrefetchStrategy$default(r3, r9, r6)
            r15.updateRememberedValue(r6)
        L3c:
            androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy r6 = (androidx.compose.foundation.lazy.grid.LazyGridPrefetchStrategy) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            goto L43
        L42:
            r6 = r14
        L43:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L4f
            r10 = -1
            java.lang.String r11 = "androidx.compose.foundation.lazy.grid.rememberLazyGridState (LazyGridState.kt:98)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r10, r11)
        L4f:
            java.lang.Object[] r2 = new java.lang.Object[]{r6}
            androidx.compose.foundation.lazy.grid.LazyGridState$Companion r10 = androidx.compose.foundation.lazy.grid.LazyGridState.Companion
            androidx.compose.runtime.saveable.Saver r10 = r10.saver$foundation_release(r6)
            r11 = -890179485(0xffffffffcaf0f063, float:-7895089.5)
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
            androidx.compose.foundation.lazy.grid.LazyGridStateKt$rememberLazyGridState$3$1 r0 = new androidx.compose.foundation.lazy.grid.LazyGridStateKt$rememberLazyGridState$3$1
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
            androidx.compose.foundation.lazy.grid.LazyGridState r0 = (androidx.compose.foundation.lazy.grid.LazyGridState) r0
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Ld1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ld1:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            return r0
    }

    public static final androidx.compose.foundation.lazy.grid.LazyGridState rememberLazyGridState(int r10, int r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            java.lang.String r0 = "C(rememberLazyGridState)72@3315L130,72@3269L176:LazyGridState.kt#7791vq"
            r1 = 29186956(0x1bd5b8c, float:6.9559E-38)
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
            java.lang.String r0 = "androidx.compose.foundation.lazy.grid.rememberLazyGridState (LazyGridState.kt:71)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r13, r14, r0)
        L1f:
            java.lang.Object[] r3 = new java.lang.Object[r2]
            androidx.compose.foundation.lazy.grid.LazyGridState$Companion r14 = androidx.compose.foundation.lazy.grid.LazyGridState.Companion
            androidx.compose.runtime.saveable.Saver r4 = r14.getSaver()
            r14 = -890212988(0xffffffffcaf06d84, float:-7878338.0)
            java.lang.String r0 = "CC(remember):LazyGridState.kt#9igjgp"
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
            androidx.compose.foundation.lazy.grid.LazyGridStateKt$rememberLazyGridState$1$1 r13 = new androidx.compose.foundation.lazy.grid.LazyGridStateKt$rememberLazyGridState$1$1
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
            androidx.compose.foundation.lazy.grid.LazyGridState r10 = (androidx.compose.foundation.lazy.grid.LazyGridState) r10
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L8b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8b:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r10
    }
}
