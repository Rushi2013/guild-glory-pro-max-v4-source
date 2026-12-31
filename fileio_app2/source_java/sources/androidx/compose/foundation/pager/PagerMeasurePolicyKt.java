package androidx.compose.foundation.pager;
/* compiled from: PagerMeasurePolicy.kt */
@kotlin.Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a¡\u0001\u0010\u0000\u001a\u0019\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001¢\u0006\u0002\b\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007H\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010!\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, d2 = {"rememberPagerMeasurePolicy", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "Lkotlin/ExtensionFunctionType;", "itemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "state", "Landroidx/compose/foundation/pager/PagerState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "beyondViewportPageCount", "", "pageSpacing", "Landroidx/compose/ui/unit/Dp;", "pageSize", "Landroidx/compose/foundation/pager/PageSize;", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "snapPosition", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "pageCount", "rememberPagerMeasurePolicy-8u0NR3k", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/Orientation;IFLandroidx/compose/foundation/pager/PageSize;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Lkotlin/jvm/functions/Function2;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PagerMeasurePolicyKt {
    /* renamed from: rememberPagerMeasurePolicy-8u0NR3k  reason: not valid java name */
    public static final kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> m924rememberPagerMeasurePolicy8u0NR3k(kotlin.jvm.functions.Function0<androidx.compose.foundation.pager.PagerLazyLayoutItemProvider> r21, androidx.compose.foundation.pager.PagerState r22, androidx.compose.foundation.layout.PaddingValues r23, boolean r24, androidx.compose.foundation.gestures.Orientation r25, int r26, float r27, androidx.compose.foundation.pager.PageSize r28, androidx.compose.ui.Alignment.Horizontal r29, androidx.compose.ui.Alignment.Vertical r30, androidx.compose.foundation.gestures.snapping.SnapPosition r31, kotlinx.coroutines.CoroutineScope r32, kotlin.jvm.functions.Function0<java.lang.Integer> r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
            r0 = r34
            r1 = r35
            r2 = r36
            java.lang.String r3 = "C(rememberPagerMeasurePolicy)P(4,11,1,9,5!1,8:c#ui.unit.Dp,7,3,12,10)56@2301L6278:PagerMeasurePolicy.kt#g6yjnt"
            r4 = 1391419623(0x52ef60e7, float:5.1406147E11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r3)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L19
            java.lang.String r3 = "androidx.compose.foundation.pager.rememberPagerMeasurePolicy (PagerMeasurePolicy.kt:56)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r3)
        L19:
            r3 = 35232261(0x2199a05, float:1.1284866E-37)
            java.lang.String r4 = "CC(remember):PagerMeasurePolicy.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r4)
            r3 = r1 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r4 = 32
            if (r3 <= r4) goto L32
            r3 = r22
            boolean r7 = r0.changed(r3)
            if (r7 != 0) goto L38
            goto L34
        L32:
            r3 = r22
        L34:
            r7 = r1 & 48
            if (r7 != r4) goto L3a
        L38:
            r4 = 1
            goto L3b
        L3a:
            r4 = 0
        L3b:
            r7 = r1 & 896(0x380, float:1.256E-42)
            r7 = r7 ^ 384(0x180, float:5.38E-43)
            r8 = 256(0x100, float:3.59E-43)
            r10 = r23
            if (r7 <= r8) goto L4b
            boolean r7 = r0.changed(r10)
            if (r7 != 0) goto L4f
        L4b:
            r7 = r1 & 384(0x180, float:5.38E-43)
            if (r7 != r8) goto L51
        L4f:
            r7 = 1
            goto L52
        L51:
            r7 = 0
        L52:
            r4 = r4 | r7
            r7 = r1 & 7168(0x1c00, float:1.0045E-41)
            r7 = r7 ^ 3072(0xc00, float:4.305E-42)
            r9 = 2048(0x800, float:2.87E-42)
            r11 = r24
            if (r7 <= r9) goto L63
            boolean r7 = r0.changed(r11)
            if (r7 != 0) goto L67
        L63:
            r7 = r1 & 3072(0xc00, float:4.305E-42)
            if (r7 != r9) goto L69
        L67:
            r7 = 1
            goto L6a
        L69:
            r7 = 0
        L6a:
            r4 = r4 | r7
            r7 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r1
            r7 = r7 ^ 24576(0x6000, float:3.4438E-41)
            r9 = 16384(0x4000, float:2.2959E-41)
            r12 = r25
            if (r7 <= r9) goto L7d
            boolean r7 = r0.changed(r12)
            if (r7 != 0) goto L81
        L7d:
            r7 = r1 & 24576(0x6000, float:3.4438E-41)
            if (r7 != r9) goto L83
        L81:
            r7 = 1
            goto L84
        L83:
            r7 = 0
        L84:
            r4 = r4 | r7
            r7 = 234881024(0xe000000, float:1.5777218E-30)
            r7 = r7 & r1
            r9 = 100663296(0x6000000, float:2.4074124E-35)
            r7 = r7 ^ r9
            r13 = 67108864(0x4000000, float:1.5046328E-36)
            r15 = r29
            if (r7 <= r13) goto L97
            boolean r7 = r0.changed(r15)
            if (r7 != 0) goto L9b
        L97:
            r7 = r1 & r9
            if (r7 != r13) goto L9d
        L9b:
            r7 = 1
            goto L9e
        L9d:
            r7 = 0
        L9e:
            r4 = r4 | r7
            r7 = 1879048192(0x70000000, float:1.5845633E29)
            r7 = r7 & r1
            r9 = 805306368(0x30000000, float:4.656613E-10)
            r7 = r7 ^ r9
            r13 = 536870912(0x20000000, float:1.0842022E-19)
            r14 = r30
            if (r7 <= r13) goto Lb1
            boolean r7 = r0.changed(r14)
            if (r7 != 0) goto Lb5
        Lb1:
            r7 = r1 & r9
            if (r7 != r13) goto Lb7
        Lb5:
            r7 = 1
            goto Lb8
        Lb7:
            r7 = 0
        Lb8:
            r4 = r4 | r7
            r7 = 3670016(0x380000, float:5.142788E-39)
            r7 = r7 & r1
            r9 = 1572864(0x180000, float:2.204052E-39)
            r7 = r7 ^ r9
            r13 = 1048576(0x100000, float:1.469368E-39)
            if (r7 <= r13) goto Lcc
            r7 = r27
            boolean r16 = r0.changed(r7)
            if (r16 != 0) goto Ld1
            goto Lce
        Lcc:
            r7 = r27
        Lce:
            r9 = r9 & r1
            if (r9 != r13) goto Ld3
        Ld1:
            r9 = 1
            goto Ld4
        Ld3:
            r9 = 0
        Ld4:
            r4 = r4 | r9
            r9 = 29360128(0x1c00000, float:7.052966E-38)
            r9 = r9 & r1
            r13 = 12582912(0xc00000, float:1.7632415E-38)
            r9 = r9 ^ r13
            r5 = 8388608(0x800000, float:1.1754944E-38)
            if (r9 <= r5) goto Le8
            r9 = r28
            boolean r17 = r0.changed(r9)
            if (r17 != 0) goto Led
            goto Lea
        Le8:
            r9 = r28
        Lea:
            r13 = r13 & r1
            if (r13 != r5) goto Lef
        Led:
            r5 = 1
            goto Lf0
        Lef:
            r5 = 0
        Lf0:
            r4 = r4 | r5
            r5 = r2 & 14
            r5 = r5 ^ 6
            r13 = 4
            if (r5 <= r13) goto L101
            r5 = r31
            boolean r17 = r0.changed(r5)
            if (r17 != 0) goto L107
            goto L103
        L101:
            r5 = r31
        L103:
            r6 = r2 & 6
            if (r6 != r13) goto L109
        L107:
            r6 = 1
            goto L10a
        L109:
            r6 = 0
        L10a:
            r4 = r4 | r6
            r6 = r2 & 896(0x380, float:1.256E-42)
            r6 = r6 ^ 384(0x180, float:5.38E-43)
            if (r6 <= r8) goto L11a
            r6 = r33
            boolean r13 = r0.changed(r6)
            if (r13 != 0) goto L120
            goto L11c
        L11a:
            r6 = r33
        L11c:
            r2 = r2 & 384(0x180, float:5.38E-43)
            if (r2 != r8) goto L122
        L120:
            r2 = 1
            goto L123
        L122:
            r2 = 0
        L123:
            r2 = r2 | r4
            r4 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r1
            r8 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 ^ r8
            r8 = 131072(0x20000, float:1.83671E-40)
            if (r4 <= r8) goto L137
            r4 = r26
            boolean r8 = r0.changed(r4)
            if (r8 != 0) goto L140
            goto L139
        L137:
            r4 = r26
        L139:
            r8 = 196608(0x30000, float:2.75506E-40)
            r1 = r1 & r8
            r8 = 131072(0x20000, float:1.83671E-40)
            if (r1 != r8) goto L143
        L140:
            r16 = 1
            goto L145
        L143:
            r16 = 0
        L145:
            r1 = r2 | r16
            r2 = r32
            boolean r8 = r0.changed(r2)
            r1 = r1 | r8
            java.lang.Object r8 = r34.rememberedValue()
            if (r1 != 0) goto L15c
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r8 != r1) goto L182
        L15c:
            androidx.compose.foundation.pager.PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1 r1 = new androidx.compose.foundation.pager.PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1
            r7 = r1
            r8 = r22
            r9 = r25
            r10 = r23
            r11 = r24
            r12 = r27
            r13 = r28
            r14 = r21
            r15 = r33
            r16 = r30
            r17 = r29
            r18 = r26
            r19 = r31
            r20 = r32
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r8 = r1
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r0.updateRememberedValue(r8)
        L182:
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r34)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L190
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L190:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r34)
            return r8
    }
}
