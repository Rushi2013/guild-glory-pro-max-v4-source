package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridMeasurePolicy.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u007f\u0010\u0000\u001a\u0019\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001¢\u0006\u0002\b\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a)\u0010\u001c\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002¢\u0006\u0002\u0010\u001f\u001a)\u0010 \u001a\u00020\u0012*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002¢\u0006\u0002\u0010\u001f\u001a!\u0010!\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eH\u0002¢\u0006\u0002\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, d2 = {"rememberStaggeredGridMeasurePolicy", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "Lkotlin/ExtensionFunctionType;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "itemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "mainAxisSpacing", "Landroidx/compose/ui/unit/Dp;", "crossAxisSpacing", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "slots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "rememberStaggeredGridMeasurePolicy-qKj4JfE", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/Orientation;FFLkotlinx/coroutines/CoroutineScope;Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;Landroidx/compose/ui/graphics/GraphicsContext;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "afterPadding", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "(Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/ui/unit/LayoutDirection;)F", "beforePadding", "startPadding", "(Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/unit/LayoutDirection;)F", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridMeasurePolicyKt {

    /* compiled from: LazyStaggeredGridMeasurePolicy.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.foundation.gestures.Orientation[] r0 = androidx.compose.foundation.gestures.Orientation.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static final /* synthetic */ float access$afterPadding(androidx.compose.foundation.layout.PaddingValues r0, androidx.compose.foundation.gestures.Orientation r1, boolean r2, androidx.compose.ui.unit.LayoutDirection r3) {
            float r0 = afterPadding(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ float access$beforePadding(androidx.compose.foundation.layout.PaddingValues r0, androidx.compose.foundation.gestures.Orientation r1, boolean r2, androidx.compose.ui.unit.LayoutDirection r3) {
            float r0 = beforePadding(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ float access$startPadding(androidx.compose.foundation.layout.PaddingValues r0, androidx.compose.foundation.gestures.Orientation r1, androidx.compose.ui.unit.LayoutDirection r2) {
            float r0 = startPadding(r0, r1, r2)
            return r0
    }

    private static final float afterPadding(androidx.compose.foundation.layout.PaddingValues r1, androidx.compose.foundation.gestures.Orientation r2, boolean r3, androidx.compose.ui.unit.LayoutDirection r4) {
            int[] r0 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L20
            r0 = 2
            if (r2 != r0) goto L1a
            if (r3 == 0) goto L15
            float r1 = androidx.compose.foundation.layout.PaddingKt.calculateStartPadding(r1, r4)
            goto L2b
        L15:
            float r1 = androidx.compose.foundation.layout.PaddingKt.calculateEndPadding(r1, r4)
            goto L2b
        L1a:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        L20:
            if (r3 == 0) goto L27
            float r1 = r1.mo634calculateTopPaddingD9Ej5fM()
            goto L2b
        L27:
            float r1 = r1.mo631calculateBottomPaddingD9Ej5fM()
        L2b:
            return r1
    }

    private static final float beforePadding(androidx.compose.foundation.layout.PaddingValues r1, androidx.compose.foundation.gestures.Orientation r2, boolean r3, androidx.compose.ui.unit.LayoutDirection r4) {
            int[] r0 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L20
            r0 = 2
            if (r2 != r0) goto L1a
            if (r3 == 0) goto L15
            float r1 = androidx.compose.foundation.layout.PaddingKt.calculateEndPadding(r1, r4)
            goto L2b
        L15:
            float r1 = androidx.compose.foundation.layout.PaddingKt.calculateStartPadding(r1, r4)
            goto L2b
        L1a:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        L20:
            if (r3 == 0) goto L27
            float r1 = r1.mo631calculateBottomPaddingD9Ej5fM()
            goto L2b
        L27:
            float r1 = r1.mo634calculateTopPaddingD9Ej5fM()
        L2b:
            return r1
    }

    /* renamed from: rememberStaggeredGridMeasurePolicy-qKj4JfE  reason: not valid java name */
    public static final kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult> m893rememberStaggeredGridMeasurePolicyqKj4JfE(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r15, kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider> r16, androidx.compose.foundation.layout.PaddingValues r17, boolean r18, androidx.compose.foundation.gestures.Orientation r19, float r20, float r21, kotlinx.coroutines.CoroutineScope r22, androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider r23, androidx.compose.ui.graphics.GraphicsContext r24, androidx.compose.runtime.Composer r25, int r26) {
            r0 = r25
            r1 = r26
            java.lang.String r2 = "C(rememberStaggeredGridMeasurePolicy)P(9,4!1,7,6,5:c#ui.unit.Dp,2:c#ui.unit.Dp!1,8)50@2173L2923:LazyStaggeredGridMeasurePolicy.kt#fzvcnm"
            r3 = 1630140849(0x6129f9b1, float:1.9596824E20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L18
            r2 = -1
            java.lang.String r4 = "androidx.compose.foundation.lazy.staggeredgrid.rememberStaggeredGridMeasurePolicy (LazyStaggeredGridMeasurePolicy.kt:50)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r4)
        L18:
            r2 = -1650675918(0xffffffff9d9caf32, float:-4.1474004E-21)
            java.lang.String r3 = "CC(remember):LazyStaggeredGridMeasurePolicy.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r3)
            r2 = r15
            boolean r3 = r0.changed(r15)
            r4 = r1 & 112(0x70, float:1.57E-43)
            r4 = r4 ^ 48
            r5 = 32
            r6 = 0
            r7 = 1
            r8 = r16
            if (r4 <= r5) goto L37
            boolean r4 = r0.changed(r8)
            if (r4 != 0) goto L3b
        L37:
            r4 = r1 & 48
            if (r4 != r5) goto L3d
        L3b:
            r4 = r7
            goto L3e
        L3d:
            r4 = r6
        L3e:
            r3 = r3 | r4
            r4 = r1 & 896(0x380, float:1.256E-42)
            r4 = r4 ^ 384(0x180, float:5.38E-43)
            r5 = 256(0x100, float:3.59E-43)
            r9 = r17
            if (r4 <= r5) goto L4f
            boolean r4 = r0.changed(r9)
            if (r4 != 0) goto L53
        L4f:
            r4 = r1 & 384(0x180, float:5.38E-43)
            if (r4 != r5) goto L55
        L53:
            r4 = r7
            goto L56
        L55:
            r4 = r6
        L56:
            r3 = r3 | r4
            r4 = r1 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 ^ 3072(0xc00, float:4.305E-42)
            r5 = 2048(0x800, float:2.87E-42)
            r10 = r18
            if (r4 <= r5) goto L67
            boolean r4 = r0.changed(r10)
            if (r4 != 0) goto L6b
        L67:
            r4 = r1 & 3072(0xc00, float:4.305E-42)
            if (r4 != r5) goto L6d
        L6b:
            r4 = r7
            goto L6e
        L6d:
            r4 = r6
        L6e:
            r3 = r3 | r4
            r4 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r1
            r4 = r4 ^ 24576(0x6000, float:3.4438E-41)
            r5 = 16384(0x4000, float:2.2959E-41)
            r11 = r19
            if (r4 <= r5) goto L81
            boolean r4 = r0.changed(r11)
            if (r4 != 0) goto L85
        L81:
            r4 = r1 & 24576(0x6000, float:3.4438E-41)
            if (r4 != r5) goto L87
        L85:
            r4 = r7
            goto L88
        L87:
            r4 = r6
        L88:
            r3 = r3 | r4
            r4 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r1
            r5 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 ^ r5
            r12 = 131072(0x20000, float:1.83671E-40)
            r13 = r20
            if (r4 <= r12) goto L9b
            boolean r4 = r0.changed(r13)
            if (r4 != 0) goto L9f
        L9b:
            r4 = r1 & r5
            if (r4 != r12) goto La1
        L9f:
            r4 = r7
            goto La2
        La1:
            r4 = r6
        La2:
            r3 = r3 | r4
            r4 = 3670016(0x380000, float:5.142788E-39)
            r4 = r4 & r1
            r5 = 1572864(0x180000, float:2.204052E-39)
            r4 = r4 ^ r5
            r12 = 1048576(0x100000, float:1.469368E-39)
            if (r4 <= r12) goto Lb5
            r4 = r21
            boolean r4 = r0.changed(r4)
            if (r4 != 0) goto Lb9
        Lb5:
            r4 = r1 & r5
            if (r4 != r12) goto Lbb
        Lb9:
            r4 = r7
            goto Lbc
        Lbb:
            r4 = r6
        Lbc:
            r3 = r3 | r4
            r4 = 234881024(0xe000000, float:1.5777218E-30)
            r4 = r4 & r1
            r5 = 100663296(0x6000000, float:2.4074124E-35)
            r4 = r4 ^ r5
            r12 = 67108864(0x4000000, float:1.5046328E-36)
            r14 = r23
            if (r4 <= r12) goto Lcf
            boolean r4 = r0.changed(r14)
            if (r4 != 0) goto Ld2
        Lcf:
            r1 = r1 & r5
            if (r1 != r12) goto Ld3
        Ld2:
            r6 = r7
        Ld3:
            r1 = r3 | r6
            r3 = r24
            boolean r4 = r0.changed(r3)
            r1 = r1 | r4
            java.lang.Object r4 = r25.rememberedValue()
            if (r1 != 0) goto Lea
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r4 != r1) goto L107
        Lea:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1 r1 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
            r4 = r1
            r5 = r15
            r6 = r19
            r7 = r23
            r8 = r16
            r9 = r17
            r10 = r18
            r11 = r20
            r12 = r22
            r13 = r24
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r4 = r1
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r0.updateRememberedValue(r4)
        L107:
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L115
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L115:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            return r4
    }

    private static final float startPadding(androidx.compose.foundation.layout.PaddingValues r1, androidx.compose.foundation.gestures.Orientation r2, androidx.compose.ui.unit.LayoutDirection r3) {
            int[] r0 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L19
            r3 = 2
            if (r2 != r3) goto L13
            float r1 = r1.mo634calculateTopPaddingD9Ej5fM()
            goto L1d
        L13:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        L19:
            float r1 = androidx.compose.foundation.layout.PaddingKt.calculateStartPadding(r1, r3)
        L1d:
            return r1
    }
}
