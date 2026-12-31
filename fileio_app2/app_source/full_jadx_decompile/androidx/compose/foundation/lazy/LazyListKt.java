package androidx.compose.foundation.lazy;
/* compiled from: LazyList.kt */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0098\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00010\u0019¢\u0006\u0002\b\u001bH\u0001¢\u0006\u0002\u0010\u001c\u001a\u009a\u0001\u0010\u001d\u001a\u0019\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001e¢\u0006\u0002\b\u001b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\tH\u0003¢\u0006\u0002\u0010*¨\u0006+"}, d2 = {"LazyList", "", "modifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/lazy/LazyListState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "isVertical", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "userScrollEnabled", "beyondBoundsItemCount", "", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/LazyListScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/gestures/FlingBehavior;ZILandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "rememberLazyListMeasurePolicy", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "itemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/LazyListItemProvider;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "stickyHeadersEnabled", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZZILandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;ZLandroidx/compose/runtime/Composer;II)Lkotlin/jvm/functions/Function2;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyListKt {
    public static final void LazyList(androidx.compose.ui.Modifier r37, androidx.compose.foundation.lazy.LazyListState r38, androidx.compose.foundation.layout.PaddingValues r39, boolean r40, boolean r41, androidx.compose.foundation.gestures.FlingBehavior r42, boolean r43, int r44, androidx.compose.ui.Alignment.Horizontal r45, androidx.compose.foundation.layout.Arrangement.Vertical r46, androidx.compose.ui.Alignment.Vertical r47, androidx.compose.foundation.layout.Arrangement.Horizontal r48, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.LazyListScope, kotlin.Unit> r49, androidx.compose.runtime.Composer r50, int r51, int r52, int r53) {
            r1 = r37
            r0 = r38
            r15 = r41
            r14 = r49
            r13 = r51
            r12 = r52
            r11 = r53
            r2 = 620764179(0x25001c13, float:1.1111742E-16)
            r3 = r50
            androidx.compose.runtime.Composer r10 = r3.startRestartGroup(r2)
            java.lang.String r3 = "C(LazyList)P(7,9,2,8,6,3,10!1,4,12,11,5)81@3859L50,83@3935L48,84@4009L24,85@4081L7,86@4150L7,88@4183L395,109@4816L278,117@5164L153,123@5480L7,116@5108L481,128@5650L317,105@4671L1429:LazyList.kt#428nma"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r3)
            r3 = r11 & 1
            if (r3 == 0) goto L23
            r3 = r13 | 6
            goto L33
        L23:
            r3 = r13 & 6
            if (r3 != 0) goto L32
            boolean r3 = r10.changed(r1)
            if (r3 == 0) goto L2f
            r3 = 4
            goto L30
        L2f:
            r3 = 2
        L30:
            r3 = r3 | r13
            goto L33
        L32:
            r3 = r13
        L33:
            r6 = r11 & 2
            if (r6 == 0) goto L3a
            r3 = r3 | 48
            goto L4a
        L3a:
            r6 = r13 & 48
            if (r6 != 0) goto L4a
            boolean r6 = r10.changed(r0)
            if (r6 == 0) goto L47
            r6 = 32
            goto L49
        L47:
            r6 = 16
        L49:
            r3 = r3 | r6
        L4a:
            r6 = r11 & 4
            r16 = 128(0x80, float:1.8E-43)
            if (r6 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L67
        L53:
            r6 = r13 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L67
            r6 = r39
            boolean r17 = r10.changed(r6)
            if (r17 == 0) goto L62
            r17 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r17 = r16
        L64:
            r3 = r3 | r17
            goto L69
        L67:
            r6 = r39
        L69:
            r17 = r11 & 8
            if (r17 == 0) goto L70
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L84
        L70:
            r4 = r13 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L84
            r4 = r40
            boolean r17 = r10.changed(r4)
            if (r17 == 0) goto L7f
            r17 = 2048(0x800, float:2.87E-42)
            goto L81
        L7f:
            r17 = 1024(0x400, float:1.435E-42)
        L81:
            r3 = r3 | r17
            goto L86
        L84:
            r4 = r40
        L86:
            r17 = r11 & 16
            if (r17 == 0) goto L8d
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9d
        L8d:
            r5 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L9d
            boolean r5 = r10.changed(r15)
            if (r5 == 0) goto L9a
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r5 = 8192(0x2000, float:1.148E-41)
        L9c:
            r3 = r3 | r5
        L9d:
            r5 = r11 & 32
            r18 = 196608(0x30000, float:2.75506E-40)
            if (r5 == 0) goto La6
            r3 = r3 | r18
            goto Lba
        La6:
            r5 = r13 & r18
            if (r5 != 0) goto Lba
            r5 = r42
            boolean r18 = r10.changed(r5)
            if (r18 == 0) goto Lb5
            r18 = 131072(0x20000, float:1.83671E-40)
            goto Lb7
        Lb5:
            r18 = 65536(0x10000, float:9.1835E-41)
        Lb7:
            r3 = r3 | r18
            goto Lbc
        Lba:
            r5 = r42
        Lbc:
            r18 = r11 & 64
            if (r18 == 0) goto Lc7
            r18 = 1572864(0x180000, float:2.204052E-39)
            r3 = r3 | r18
            r2 = r43
            goto Ldc
        Lc7:
            r18 = 1572864(0x180000, float:2.204052E-39)
            r18 = r13 & r18
            r2 = r43
            if (r18 != 0) goto Ldc
            boolean r19 = r10.changed(r2)
            if (r19 == 0) goto Ld8
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto Lda
        Ld8:
            r19 = 524288(0x80000, float:7.34684E-40)
        Lda:
            r3 = r3 | r19
        Ldc:
            r7 = r11 & 128(0x80, float:1.8E-43)
            r20 = 12582912(0xc00000, float:1.7632415E-38)
            if (r7 == 0) goto Le7
            r3 = r3 | r20
            r8 = r44
            goto Lfa
        Le7:
            r20 = r13 & r20
            r8 = r44
            if (r20 != 0) goto Lfa
            boolean r21 = r10.changed(r8)
            if (r21 == 0) goto Lf6
            r21 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf8
        Lf6:
            r21 = 4194304(0x400000, float:5.877472E-39)
        Lf8:
            r3 = r3 | r21
        Lfa:
            r9 = r11 & 256(0x100, float:3.59E-43)
            r22 = 100663296(0x6000000, float:2.4074124E-35)
            if (r9 == 0) goto L105
            r3 = r3 | r22
            r2 = r45
            goto L118
        L105:
            r22 = r13 & r22
            r2 = r45
            if (r22 != 0) goto L118
            boolean r22 = r10.changed(r2)
            if (r22 == 0) goto L114
            r22 = 67108864(0x4000000, float:1.5046328E-36)
            goto L116
        L114:
            r22 = 33554432(0x2000000, float:9.403955E-38)
        L116:
            r3 = r3 | r22
        L118:
            r2 = r11 & 512(0x200, float:7.17E-43)
            r22 = 805306368(0x30000000, float:4.656613E-10)
            if (r2 == 0) goto L123
            r3 = r3 | r22
            r4 = r46
            goto L136
        L123:
            r22 = r13 & r22
            r4 = r46
            if (r22 != 0) goto L136
            boolean r22 = r10.changed(r4)
            if (r22 == 0) goto L132
            r22 = 536870912(0x20000000, float:1.0842022E-19)
            goto L134
        L132:
            r22 = 268435456(0x10000000, float:2.524355E-29)
        L134:
            r3 = r3 | r22
        L136:
            r4 = r11 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L13f
            r17 = r12 | 6
            r5 = r47
            goto L155
        L13f:
            r22 = r12 & 6
            r5 = r47
            if (r22 != 0) goto L153
            boolean r22 = r10.changed(r5)
            if (r22 == 0) goto L14e
            r17 = 4
            goto L150
        L14e:
            r17 = 2
        L150:
            r17 = r12 | r17
            goto L155
        L153:
            r17 = r12
        L155:
            r5 = r11 & 2048(0x800, float:2.87E-42)
            if (r5 == 0) goto L15c
            r17 = r17 | 48
            goto L16f
        L15c:
            r22 = r12 & 48
            r6 = r48
            if (r22 != 0) goto L16f
            boolean r22 = r10.changed(r6)
            if (r22 == 0) goto L16b
            r19 = 32
            goto L16d
        L16b:
            r19 = 16
        L16d:
            r17 = r17 | r19
        L16f:
            r6 = r17
            r8 = r11 & 4096(0x1000, float:5.74E-42)
            if (r8 == 0) goto L178
            r6 = r6 | 384(0x180, float:5.38E-43)
            goto L186
        L178:
            r8 = r12 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L186
            boolean r8 = r10.changedInstance(r14)
            if (r8 == 0) goto L184
            r16 = 256(0x100, float:3.59E-43)
        L184:
            r6 = r6 | r16
        L186:
            r8 = 306783379(0x12492493, float:6.34695E-28)
            r8 = r8 & r3
            r11 = 306783378(0x12492492, float:6.3469493E-28)
            if (r8 != r11) goto L1ac
            r8 = r6 & 147(0x93, float:2.06E-43)
            r11 = 146(0x92, float:2.05E-43)
            if (r8 != r11) goto L1ac
            boolean r8 = r10.getSkipping()
            if (r8 != 0) goto L19c
            goto L1ac
        L19c:
            r10.skipToGroupEnd()
            r8 = r44
            r9 = r45
            r11 = r47
            r12 = r48
            r14 = r10
            r10 = r46
            goto L37d
        L1ac:
            if (r7 == 0) goto L1b1
            r7 = 0
            r11 = r7
            goto L1b3
        L1b1:
            r11 = r44
        L1b3:
            r7 = 0
            if (r9 == 0) goto L1b9
            r19 = r7
            goto L1bb
        L1b9:
            r19 = r45
        L1bb:
            if (r2 == 0) goto L1c0
            r20 = r7
            goto L1c2
        L1c0:
            r20 = r46
        L1c2:
            if (r4 == 0) goto L1c7
            r21 = r7
            goto L1c9
        L1c7:
            r21 = r47
        L1c9:
            if (r5 == 0) goto L1ce
            r22 = r7
            goto L1d0
        L1ce:
            r22 = r48
        L1d0:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L1de
            java.lang.String r2 = "androidx.compose.foundation.lazy.LazyList (LazyList.kt:80)"
            r4 = 620764179(0x25001c13, float:1.1111742E-16)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r3, r6, r2)
        L1de:
            int r2 = r3 >> 3
            r18 = r2 & 14
            int r2 = r6 >> 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            r2 = r18 | r2
            kotlin.jvm.functions.Function0 r23 = androidx.compose.foundation.lazy.LazyListItemProviderKt.rememberLazyListItemProviderLambda(r0, r14, r10, r2)
            int r9 = r3 >> 9
            r2 = r9 & 112(0x70, float:1.57E-43)
            r2 = r18 | r2
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r24 = androidx.compose.foundation.lazy.LazyListSemanticsKt.rememberLazyListSemanticState(r0, r15, r10, r2)
            r2 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r4 = "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r2, r4)
            r2 = -954367824(0xffffffffc71d80b0, float:-40320.688)
            java.lang.String r4 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r2, r4)
            java.lang.Object r2 = r10.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r2 != r4) goto L223
            kotlin.coroutines.EmptyCoroutineContext r2 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            kotlinx.coroutines.CoroutineScope r2 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r2, r10)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r4 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r4.<init>(r2)
            r10.updateRememberedValue(r4)
            r2 = r4
        L223:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r2 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            kotlinx.coroutines.CoroutineScope r16 = r2.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalGraphicsContext()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r8 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r7 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r8, r7)
            java.lang.Object r2 = r10.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            r17 = r2
            androidx.compose.ui.graphics.GraphicsContext r17 = (androidx.compose.ui.graphics.GraphicsContext) r17
            androidx.compose.runtime.CompositionLocal r2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalScrollCaptureInProgress()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r8, r7)
            java.lang.Object r2 = r10.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r25 = r2 ^ 1
            r26 = r3 & 112(0x70, float:1.57E-43)
            r5 = r3 & 7168(0x1c00, float:1.0045E-41)
            r2 = 65520(0xfff0, float:9.1813E-41)
            r2 = r2 & r3
            int r27 = r3 >> 6
            r28 = 458752(0x70000, float:6.42848E-40)
            r4 = r27 & r28
            r2 = r2 | r4
            r4 = 3670016(0x380000, float:5.142788E-39)
            r4 = r27 & r4
            r2 = r2 | r4
            int r4 = r6 << 21
            r6 = 29360128(0x1c00000, float:7.052966E-38)
            r6 = r6 & r4
            r2 = r2 | r6
            r6 = 234881024(0xe000000, float:1.5777218E-30)
            r4 = r4 & r6
            r2 = r2 | r4
            r4 = 1879048192(0x70000000, float:1.5845633E29)
            r4 = r4 & r3
            r29 = r2 | r4
            r30 = 0
            r2 = r23
            r31 = r3
            r3 = r38
            r4 = r39
            r32 = r5
            r5 = r40
            r6 = r41
            r33 = r7
            r7 = r11
            r8 = r19
            r34 = r9
            r9 = r21
            r44 = r10
            r10 = r22
            r35 = r11
            r11 = r20
            r12 = r16
            r13 = r17
            r14 = r25
            r15 = r44
            r16 = r29
            r17 = r30
            kotlin.jvm.functions.Function2 r2 = rememberLazyListMeasurePolicy(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            if (r41 == 0) goto L2b7
            androidx.compose.foundation.gestures.Orientation r3 = androidx.compose.foundation.gestures.Orientation.Vertical
            goto L2b9
        L2b7:
            androidx.compose.foundation.gestures.Orientation r3 = androidx.compose.foundation.gestures.Orientation.Horizontal
        L2b9:
            r12 = r3
            androidx.compose.ui.layout.RemeasurementModifier r3 = r38.getRemeasurementModifier$foundation_release()
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            androidx.compose.ui.Modifier r3 = r1.then(r3)
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r4 = r38.getAwaitLayoutModifier$foundation_release()
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            androidx.compose.ui.Modifier r3 = r3.then(r4)
            r4 = 57344(0xe000, float:8.0356E-41)
            r4 = r27 & r4
            int r5 = r31 << 6
            r5 = r5 & r28
            r10 = r4 | r5
            r4 = r23
            r5 = r24
            r6 = r12
            r7 = r43
            r8 = r40
            r9 = r44
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(r3, r4, r5, r6, r7, r8, r9, r10)
            int r4 = r31 >> 18
            r4 = r4 & 112(0x70, float:1.57E-43)
            r4 = r18 | r4
            r14 = r44
            r15 = r35
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r4 = androidx.compose.foundation.lazy.LazyListBeyondBoundsModifierKt.rememberLazyListBeyondBoundsState(r0, r15, r14, r4)
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo r5 = r38.getBeyondBoundsInfo$foundation_release()
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r6 = (androidx.compose.runtime.CompositionLocal) r6
            r7 = r33
            r8 = 2023513938(0x789c5f52, float:2.5372864E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r8, r7)
            java.lang.Object r6 = r14.consume(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r7 = r6
            androidx.compose.ui.unit.LayoutDirection r7 = (androidx.compose.ui.unit.LayoutDirection) r7
            int r6 = androidx.compose.runtime.collection.MutableVector.$stable
            int r6 = r6 << 6
            r6 = r6 | r32
            r8 = 3670016(0x380000, float:5.142788E-39)
            r8 = r31 & r8
            r11 = r6 | r8
            r6 = r40
            r8 = r12
            r9 = r43
            r10 = r14
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r4 = r38.getItemAnimator$foundation_release()
            androidx.compose.ui.Modifier r4 = r4.getModifier()
            androidx.compose.ui.Modifier r3 = r3.then(r4)
            r4 = r0
            androidx.compose.foundation.gestures.ScrollableState r4 = (androidx.compose.foundation.gestures.ScrollableState) r4
            androidx.compose.foundation.interaction.MutableInteractionSource r9 = r38.getInternalInteractionSource$foundation_release()
            r5 = r34
            r5 = r5 & 7168(0x1c00, float:1.0045E-41)
            r5 = r26 | r5
            r6 = 57344(0xe000, float:8.0356E-41)
            int r7 = r31 << 3
            r6 = r6 & r7
            r5 = r5 | r6
            r6 = r31 & r28
            r13 = r5 | r6
            r16 = 64
            r10 = 0
            r5 = r12
            r6 = r43
            r7 = r40
            r8 = r42
            r11 = r14
            r12 = r13
            r13 = r16
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.ScrollingContainerKt.scrollingContainer(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r5 = r38.getPrefetchState$foundation_release()
            r8 = 0
            r9 = 0
            r3 = r23
            r6 = r2
            r7 = r14
            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(r3, r4, r5, r6, r7, r8, r9)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L374
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L374:
            r8 = r15
            r9 = r19
            r10 = r20
            r11 = r21
            r12 = r22
        L37d:
            androidx.compose.runtime.ScopeUpdateScope r15 = r14.endRestartGroup()
            if (r15 == 0) goto L3ab
            androidx.compose.foundation.lazy.LazyListKt$LazyList$1 r17 = new androidx.compose.foundation.lazy.LazyListKt$LazyList$1
            r0 = r17
            r1 = r37
            r2 = r38
            r3 = r39
            r4 = r40
            r5 = r41
            r6 = r42
            r7 = r43
            r13 = r49
            r14 = r51
            r36 = r15
            r15 = r52
            r16 = r53
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r0 = r17
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r36
            r1.updateScope(r0)
        L3ab:
            return
    }

    private static final kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> rememberLazyListMeasurePolicy(kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.LazyListItemProvider> r21, androidx.compose.foundation.lazy.LazyListState r22, androidx.compose.foundation.layout.PaddingValues r23, boolean r24, boolean r25, int r26, androidx.compose.ui.Alignment.Horizontal r27, androidx.compose.ui.Alignment.Vertical r28, androidx.compose.foundation.layout.Arrangement.Horizontal r29, androidx.compose.foundation.layout.Arrangement.Vertical r30, kotlinx.coroutines.CoroutineScope r31, androidx.compose.ui.graphics.GraphicsContext r32, boolean r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
            r0 = r34
            r1 = r35
            r2 = r36
            java.lang.String r3 = "C(rememberLazyListMeasurePolicy)P(7,9,1,8,6!1,4,11,5,12)170@7305L8413:LazyList.kt#428nma"
            r4 = 1972347046(0x758fa0a6, float:3.6413906E32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r3)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L19
            java.lang.String r3 = "androidx.compose.foundation.lazy.rememberLazyListMeasurePolicy (LazyList.kt:170)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r3)
        L19:
            r3 = 581121742(0x22a336ce, float:4.4239265E-18)
            java.lang.String r4 = "CC(remember):LazyList.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r4)
            r3 = r1 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r4 = 32
            r6 = 1
            if (r3 <= r4) goto L33
            r3 = r22
            boolean r7 = r0.changed(r3)
            if (r7 != 0) goto L39
            goto L35
        L33:
            r3 = r22
        L35:
            r7 = r1 & 48
            if (r7 != r4) goto L3b
        L39:
            r4 = r6
            goto L3c
        L3b:
            r4 = 0
        L3c:
            r7 = r1 & 896(0x380, float:1.256E-42)
            r7 = r7 ^ 384(0x180, float:5.38E-43)
            r8 = 256(0x100, float:3.59E-43)
            r10 = r23
            if (r7 <= r8) goto L4c
            boolean r7 = r0.changed(r10)
            if (r7 != 0) goto L50
        L4c:
            r7 = r1 & 384(0x180, float:5.38E-43)
            if (r7 != r8) goto L52
        L50:
            r7 = r6
            goto L53
        L52:
            r7 = 0
        L53:
            r4 = r4 | r7
            r7 = r1 & 7168(0x1c00, float:1.0045E-41)
            r7 = r7 ^ 3072(0xc00, float:4.305E-42)
            r9 = 2048(0x800, float:2.87E-42)
            r11 = r24
            if (r7 <= r9) goto L64
            boolean r7 = r0.changed(r11)
            if (r7 != 0) goto L68
        L64:
            r7 = r1 & 3072(0xc00, float:4.305E-42)
            if (r7 != r9) goto L6a
        L68:
            r7 = r6
            goto L6b
        L6a:
            r7 = 0
        L6b:
            r4 = r4 | r7
            r7 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r1
            r7 = r7 ^ 24576(0x6000, float:3.4438E-41)
            r9 = 16384(0x4000, float:2.2959E-41)
            r12 = r25
            if (r7 <= r9) goto L7e
            boolean r7 = r0.changed(r12)
            if (r7 != 0) goto L82
        L7e:
            r7 = r1 & 24576(0x6000, float:3.4438E-41)
            if (r7 != r9) goto L84
        L82:
            r7 = r6
            goto L85
        L84:
            r7 = 0
        L85:
            r4 = r4 | r7
            r7 = 3670016(0x380000, float:5.142788E-39)
            r7 = r7 & r1
            r9 = 1572864(0x180000, float:2.204052E-39)
            r7 = r7 ^ r9
            r13 = 1048576(0x100000, float:1.469368E-39)
            r15 = r27
            if (r7 <= r13) goto L98
            boolean r7 = r0.changed(r15)
            if (r7 != 0) goto L9c
        L98:
            r7 = r1 & r9
            if (r7 != r13) goto L9e
        L9c:
            r7 = r6
            goto L9f
        L9e:
            r7 = 0
        L9f:
            r4 = r4 | r7
            r7 = 29360128(0x1c00000, float:7.052966E-38)
            r7 = r7 & r1
            r9 = 12582912(0xc00000, float:1.7632415E-38)
            r7 = r7 ^ r9
            r13 = 8388608(0x800000, float:1.1754944E-38)
            r14 = r28
            if (r7 <= r13) goto Lb2
            boolean r7 = r0.changed(r14)
            if (r7 != 0) goto Lb6
        Lb2:
            r7 = r1 & r9
            if (r7 != r13) goto Lb8
        Lb6:
            r7 = r6
            goto Lb9
        Lb8:
            r7 = 0
        Lb9:
            r4 = r4 | r7
            r7 = 234881024(0xe000000, float:1.5777218E-30)
            r7 = r7 & r1
            r9 = 100663296(0x6000000, float:2.4074124E-35)
            r7 = r7 ^ r9
            r13 = 67108864(0x4000000, float:1.5046328E-36)
            if (r7 <= r13) goto Lcd
            r7 = r29
            boolean r16 = r0.changed(r7)
            if (r16 != 0) goto Ld2
            goto Lcf
        Lcd:
            r7 = r29
        Lcf:
            r9 = r9 & r1
            if (r9 != r13) goto Ld4
        Ld2:
            r9 = r6
            goto Ld5
        Ld4:
            r9 = 0
        Ld5:
            r4 = r4 | r9
            r9 = 1879048192(0x70000000, float:1.5845633E29)
            r9 = r9 & r1
            r13 = 805306368(0x30000000, float:4.656613E-10)
            r9 = r9 ^ r13
            r5 = 536870912(0x20000000, float:1.0842022E-19)
            if (r9 <= r5) goto Le9
            r9 = r30
            boolean r17 = r0.changed(r9)
            if (r17 != 0) goto Lee
            goto Leb
        Le9:
            r9 = r30
        Leb:
            r1 = r1 & r13
            if (r1 != r5) goto Lf0
        Lee:
            r1 = r6
            goto Lf1
        Lf0:
            r1 = 0
        Lf1:
            r1 = r1 | r4
            r4 = r32
            boolean r5 = r0.changed(r4)
            r1 = r1 | r5
            r5 = r2 & 896(0x380, float:1.256E-42)
            r5 = r5 ^ 384(0x180, float:5.38E-43)
            if (r5 <= r8) goto L108
            r5 = r33
            boolean r13 = r0.changed(r5)
            if (r13 != 0) goto L10e
            goto L10a
        L108:
            r5 = r33
        L10a:
            r2 = r2 & 384(0x180, float:5.38E-43)
            if (r2 != r8) goto L111
        L10e:
            r16 = r6
            goto L113
        L111:
            r16 = 0
        L113:
            r1 = r1 | r16
            java.lang.Object r2 = r34.rememberedValue()
            if (r1 != 0) goto L123
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L149
        L123:
            androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1 r1 = new androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
            r7 = r1
            r8 = r22
            r9 = r25
            r10 = r23
            r11 = r24
            r12 = r21
            r13 = r30
            r14 = r29
            r15 = r33
            r16 = r26
            r17 = r31
            r18 = r32
            r19 = r27
            r20 = r28
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r2 = r1
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.updateRememberedValue(r2)
        L149:
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r34)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L157
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L157:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r34)
            return r2
    }
}
