package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGrid.kt */
@kotlin.Metadata(d1 = {"\u0000v\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a~\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017H\u0001¢\u0006\u0002\u0010\u0018\u001a~\u0010\u0019\u001a\u0019\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001a¢\u0006\u0002\b\u00172\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0003¢\u0006\u0002\u0010%¨\u0006&"}, d2 = {"LazyGrid", "", "modifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "slots", "Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "isVertical", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "userScrollEnabled", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/LazyGridScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "rememberLazyGridMeasurePolicy", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "itemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemProvider;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyGridKt {
    public static final void LazyGrid(androidx.compose.ui.Modifier r29, androidx.compose.foundation.lazy.grid.LazyGridState r30, androidx.compose.foundation.lazy.grid.LazyGridSlotsProvider r31, androidx.compose.foundation.layout.PaddingValues r32, boolean r33, boolean r34, androidx.compose.foundation.gestures.FlingBehavior r35, boolean r36, androidx.compose.foundation.layout.Arrangement.Vertical r37, androidx.compose.foundation.layout.Arrangement.Horizontal r38, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.grid.LazyGridScope, kotlin.Unit> r39, androidx.compose.runtime.Composer r40, int r41, int r42, int r43) {
            r12 = r30
            r13 = r31
            r14 = r34
            r15 = r39
            r11 = r41
            r10 = r43
            r0 = -649686062(0xffffffffd94693d2, float:-3.493411E15)
            r1 = r40
            androidx.compose.runtime.Composer r9 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(LazyGrid)P(5,8,7,1,6,4,2,9,10,3)68@3233L15,78@3657L50,80@3733L51,82@3811L24,83@3883L7,84@3915L269,102@4422L278,110@4770L48,113@4981L7,109@4714L376,118@5151L317,98@4277L1324:LazyGrid.kt#7791vq"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r1 = r10 & 1
            if (r1 == 0) goto L24
            r4 = r11 | 6
            r5 = r4
            r4 = r29
            goto L38
        L24:
            r4 = r11 & 6
            if (r4 != 0) goto L35
            r4 = r29
            boolean r5 = r9.changed(r4)
            if (r5 == 0) goto L32
            r5 = 4
            goto L33
        L32:
            r5 = 2
        L33:
            r5 = r5 | r11
            goto L38
        L35:
            r4 = r29
            r5 = r11
        L38:
            r6 = r10 & 2
            if (r6 == 0) goto L3f
            r5 = r5 | 48
            goto L4f
        L3f:
            r6 = r11 & 48
            if (r6 != 0) goto L4f
            boolean r6 = r9.changed(r12)
            if (r6 == 0) goto L4c
            r6 = 32
            goto L4e
        L4c:
            r6 = 16
        L4e:
            r5 = r5 | r6
        L4f:
            r6 = r10 & 4
            if (r6 == 0) goto L56
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L6f
        L56:
            r6 = r11 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L6f
            r6 = r11 & 512(0x200, float:7.17E-43)
            if (r6 != 0) goto L63
            boolean r6 = r9.changed(r13)
            goto L67
        L63:
            boolean r6 = r9.changedInstance(r13)
        L67:
            if (r6 == 0) goto L6c
            r6 = 256(0x100, float:3.59E-43)
            goto L6e
        L6c:
            r6 = 128(0x80, float:1.8E-43)
        L6e:
            r5 = r5 | r6
        L6f:
            r6 = r10 & 8
            if (r6 == 0) goto L76
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            goto L89
        L76:
            r7 = r11 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L89
            r7 = r32
            boolean r8 = r9.changed(r7)
            if (r8 == 0) goto L85
            r8 = 2048(0x800, float:2.87E-42)
            goto L87
        L85:
            r8 = 1024(0x400, float:1.435E-42)
        L87:
            r5 = r5 | r8
            goto L8b
        L89:
            r7 = r32
        L8b:
            r8 = r10 & 16
            if (r8 == 0) goto L92
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            goto La6
        L92:
            r2 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r2 != 0) goto La6
            r2 = r33
            boolean r16 = r9.changed(r2)
            if (r16 == 0) goto La1
            r16 = 16384(0x4000, float:2.2959E-41)
            goto La3
        La1:
            r16 = 8192(0x2000, float:1.148E-41)
        La3:
            r5 = r5 | r16
            goto La8
        La6:
            r2 = r33
        La8:
            r16 = r10 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r16 == 0) goto Lb1
            r5 = r5 | r17
            goto Lc2
        Lb1:
            r16 = r11 & r17
            if (r16 != 0) goto Lc2
            boolean r16 = r9.changed(r14)
            if (r16 == 0) goto Lbe
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lc0
        Lbe:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lc0:
            r5 = r5 | r16
        Lc2:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r11 & r16
            if (r16 != 0) goto Ldc
            r16 = r10 & 64
            r0 = r35
            if (r16 != 0) goto Ld7
            boolean r17 = r9.changed(r0)
            if (r17 == 0) goto Ld7
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld9
        Ld7:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld9:
            r5 = r5 | r17
            goto Lde
        Ldc:
            r0 = r35
        Lde:
            r3 = r10 & 128(0x80, float:1.8E-43)
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            if (r3 == 0) goto Le7
            r5 = r5 | r18
            goto Lfb
        Le7:
            r3 = r11 & r18
            if (r3 != 0) goto Lfb
            r3 = r36
            boolean r18 = r9.changed(r3)
            if (r18 == 0) goto Lf6
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf8
        Lf6:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lf8:
            r5 = r5 | r18
            goto Lfd
        Lfb:
            r3 = r36
        Lfd:
            r0 = r10 & 256(0x100, float:3.59E-43)
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto L106
            r5 = r5 | r18
            goto L11a
        L106:
            r0 = r11 & r18
            if (r0 != 0) goto L11a
            r0 = r37
            boolean r18 = r9.changed(r0)
            if (r18 == 0) goto L115
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L117
        L115:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L117:
            r5 = r5 | r18
            goto L11c
        L11a:
            r0 = r37
        L11c:
            r0 = r10 & 512(0x200, float:7.17E-43)
            r18 = 805306368(0x30000000, float:4.656613E-10)
            if (r0 == 0) goto L125
            r5 = r5 | r18
            goto L139
        L125:
            r0 = r11 & r18
            if (r0 != 0) goto L139
            r0 = r38
            boolean r18 = r9.changed(r0)
            if (r18 == 0) goto L134
            r18 = 536870912(0x20000000, float:1.0842022E-19)
            goto L136
        L134:
            r18 = 268435456(0x10000000, float:2.524355E-29)
        L136:
            r5 = r5 | r18
            goto L13b
        L139:
            r0 = r38
        L13b:
            r0 = r10 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L142
            r0 = r42 | 6
            goto L154
        L142:
            r0 = r42 & 6
            if (r0 != 0) goto L152
            boolean r0 = r9.changedInstance(r15)
            if (r0 == 0) goto L14e
            r0 = 4
            goto L14f
        L14e:
            r0 = 2
        L14f:
            r0 = r42 | r0
            goto L154
        L152:
            r0 = r42
        L154:
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r2 = r5 & r18
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r2 != r3) goto L176
            r2 = r0 & 3
            r3 = 2
            if (r2 != r3) goto L176
            boolean r2 = r9.getSkipping()
            if (r2 != 0) goto L16a
            goto L176
        L16a:
            r9.skipToGroupEnd()
            r5 = r33
            r1 = r4
            r4 = r7
            r13 = r9
            r7 = r35
            goto L348
        L176:
            r9.startDefaults()
            r2 = r11 & 1
            r3 = 6
            if (r2 == 0) goto L199
            boolean r2 = r9.getDefaultsInvalid()
            if (r2 == 0) goto L185
            goto L199
        L185:
            r9.skipToGroupEnd()
            r1 = r10 & 64
            if (r1 == 0) goto L190
            r1 = -3670017(0xffffffffffc7ffff, float:NaN)
            r5 = r5 & r1
        L190:
            r18 = r35
            r8 = r4
            r6 = r5
            r17 = r7
            r7 = r33
            goto L1d1
        L199:
            if (r1 == 0) goto L1a0
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            goto L1a1
        L1a0:
            r1 = r4
        L1a1:
            if (r6 == 0) goto L1ae
            r2 = 0
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.foundation.layout.PaddingValues r2 = androidx.compose.foundation.layout.PaddingKt.m674PaddingValues0680j_4(r2)
            goto L1af
        L1ae:
            r2 = r7
        L1af:
            if (r8 == 0) goto L1b3
            r4 = 0
            goto L1b5
        L1b3:
            r4 = r33
        L1b5:
            r6 = r10 & 64
            if (r6 == 0) goto L1ca
            androidx.compose.foundation.gestures.ScrollableDefaults r6 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE
            androidx.compose.foundation.gestures.FlingBehavior r6 = r6.flingBehavior(r9, r3)
            r7 = -3670017(0xffffffffffc7ffff, float:NaN)
            r5 = r5 & r7
            r8 = r1
            r17 = r2
            r7 = r4
            r18 = r6
            goto L1d0
        L1ca:
            r18 = r35
            r8 = r1
            r17 = r2
            r7 = r4
        L1d0:
            r6 = r5
        L1d1:
            r9.endDefaults()
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L1e2
            java.lang.String r1 = "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)"
            r2 = -649686062(0xffffffffd94693d2, float:-3.493411E15)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r6, r0, r1)
        L1e2:
            int r5 = r6 >> 3
            r4 = r5 & 14
            int r0 = r0 << 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | r4
            kotlin.jvm.functions.Function0 r16 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(r12, r15, r9, r0)
            int r19 = r6 >> 9
            r0 = r19 & 112(0x70, float:1.57E-43)
            r0 = r0 | r4
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r20 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(r12, r7, r9, r0)
            r0 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r1 = "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            r0 = -954367824(0xffffffffc71d80b0, float:-40320.688)
            java.lang.String r1 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            java.lang.Object r0 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L225
            kotlin.coroutines.EmptyCoroutineContext r0 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            kotlinx.coroutines.CoroutineScope r0 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r0, r9)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r1 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r1.<init>(r0)
            r9.updateRememberedValue(r1)
            r0 = r1
        L225:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r0 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            kotlinx.coroutines.CoroutineScope r21 = r0.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalGraphicsContext()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r2)
            java.lang.Object r0 = r9.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            r22 = r0
            androidx.compose.ui.graphics.GraphicsContext r22 = (androidx.compose.ui.graphics.GraphicsContext) r22
            r23 = r6 & 112(0x70, float:1.57E-43)
            r0 = 57344(0xe000, float:8.0356E-41)
            r24 = r6 & r0
            r0 = 524272(0x7fff0, float:7.34662E-40)
            r0 = r0 & r6
            r1 = 3670016(0x380000, float:5.142788E-39)
            r1 = r19 & r1
            r0 = r0 | r1
            r1 = 29360128(0x1c00000, float:7.052966E-38)
            r1 = r1 & r5
            r25 = r0 | r1
            r0 = r16
            r1 = r30
            r2 = r31
            r26 = r3
            r3 = r17
            r13 = r4
            r4 = r7
            r15 = r5
            r5 = r34
            r27 = r6
            r6 = r38
            r28 = r7
            r7 = r37
            r29 = r15
            r15 = r8
            r8 = r21
            r32 = r9
            r9 = r22
            r10 = r32
            r11 = r25
            kotlin.jvm.functions.Function2 r0 = rememberLazyGridMeasurePolicy(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r14 == 0) goto L28c
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
            goto L28e
        L28c:
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
        L28e:
            r10 = r1
            androidx.compose.ui.layout.RemeasurementModifier r1 = r30.getRemeasurementModifier$foundation_release()
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.ui.Modifier r1 = r15.then(r1)
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r2 = r30.getAwaitLayoutModifier$foundation_release()
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            androidx.compose.ui.Modifier r1 = r1.then(r2)
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r19 & r2
            int r3 = r27 << 3
            r4 = 458752(0x70000, float:6.42848E-40)
            r3 = r3 & r4
            r8 = r2 | r3
            r2 = r16
            r3 = r20
            r4 = r10
            r5 = r36
            r6 = r28
            r7 = r32
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(r1, r2, r3, r4, r5, r6, r7, r8)
            r11 = r32
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r2 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(r12, r11, r13)
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo r3 = r30.getBeyondBoundsInfo$foundation_release()
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            r5 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r6 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r5, r6)
            java.lang.Object r4 = r11.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r5 = r4
            androidx.compose.ui.unit.LayoutDirection r5 = (androidx.compose.ui.unit.LayoutDirection) r5
            int r4 = androidx.compose.runtime.collection.MutableVector.$stable
            int r4 = r4 << 6
            r13 = r29
            r6 = r13 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 | r6
            r6 = 3670016(0x380000, float:5.142788E-39)
            r6 = r6 & r13
            r9 = r4 | r6
            r4 = r28
            r6 = r10
            r7 = r36
            r8 = r11
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r2 = r30.getItemAnimator$foundation_release()
            androidx.compose.ui.Modifier r2 = r2.getModifier()
            androidx.compose.ui.Modifier r1 = r1.then(r2)
            r2 = r12
            androidx.compose.foundation.gestures.ScrollableState r2 = (androidx.compose.foundation.gestures.ScrollableState) r2
            androidx.compose.foundation.interaction.MutableInteractionSource r7 = r30.getInternalInteractionSource$foundation_release()
            int r3 = r27 >> 12
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r3 = r23 | r3
            r3 = r3 | r24
            r4 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r13
            r13 = r3 | r4
            r19 = 64
            r8 = 0
            r3 = r10
            r4 = r36
            r5 = r28
            r6 = r18
            r9 = r11
            r10 = r13
            r13 = r11
            r11 = r19
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.ScrollingContainerKt.scrollingContainer(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r3 = r30.getPrefetchState$foundation_release()
            r6 = 0
            r7 = 0
            r1 = r16
            r4 = r0
            r5 = r13
            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(r1, r2, r3, r4, r5, r6, r7)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L341
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L341:
            r1 = r15
            r4 = r17
            r7 = r18
            r5 = r28
        L348:
            androidx.compose.runtime.ScopeUpdateScope r15 = r13.endRestartGroup()
            if (r15 == 0) goto L370
            androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1 r16 = new androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
            r0 = r16
            r2 = r30
            r3 = r31
            r6 = r34
            r8 = r36
            r9 = r37
            r10 = r38
            r11 = r39
            r12 = r41
            r13 = r42
            r14 = r43
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L370:
            return
    }

    private static final kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> rememberLazyGridMeasurePolicy(kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.grid.LazyGridItemProvider> r17, androidx.compose.foundation.lazy.grid.LazyGridState r18, androidx.compose.foundation.lazy.grid.LazyGridSlotsProvider r19, androidx.compose.foundation.layout.PaddingValues r20, boolean r21, boolean r22, androidx.compose.foundation.layout.Arrangement.Horizontal r23, androidx.compose.foundation.layout.Arrangement.Vertical r24, kotlinx.coroutines.CoroutineScope r25, androidx.compose.ui.graphics.GraphicsContext r26, androidx.compose.runtime.Composer r27, int r28) {
            r0 = r27
            r1 = r28
            java.lang.String r2 = "C(rememberLazyGridMeasurePolicy)P(5,8,7!1,6,4,3,9)161@6721L9334:LazyGrid.kt#7791vq"
            r3 = -1585069765(0xffffffffa185c13b, float:-9.063578E-19)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L18
            r2 = -1
            java.lang.String r4 = "androidx.compose.foundation.lazy.grid.rememberLazyGridMeasurePolicy (LazyGrid.kt:161)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r4)
        L18:
            r2 = 1026581015(0x3d306217, float:0.043062296)
            java.lang.String r3 = "CC(remember):LazyGrid.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r3)
            r2 = r1 & 112(0x70, float:1.57E-43)
            r2 = r2 ^ 48
            r3 = 32
            r4 = 0
            r5 = 1
            if (r2 <= r3) goto L33
            r2 = r18
            boolean r6 = r0.changed(r2)
            if (r6 != 0) goto L39
            goto L35
        L33:
            r2 = r18
        L35:
            r6 = r1 & 48
            if (r6 != r3) goto L3b
        L39:
            r3 = r5
            goto L3c
        L3b:
            r3 = r4
        L3c:
            r6 = r1 & 896(0x380, float:1.256E-42)
            r6 = r6 ^ 384(0x180, float:5.38E-43)
            r7 = 256(0x100, float:3.59E-43)
            r12 = r19
            if (r6 <= r7) goto L4c
            boolean r6 = r0.changed(r12)
            if (r6 != 0) goto L50
        L4c:
            r6 = r1 & 384(0x180, float:5.38E-43)
            if (r6 != r7) goto L52
        L50:
            r6 = r5
            goto L53
        L52:
            r6 = r4
        L53:
            r3 = r3 | r6
            r6 = r1 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 ^ 3072(0xc00, float:4.305E-42)
            r7 = 2048(0x800, float:2.87E-42)
            r9 = r20
            if (r6 <= r7) goto L64
            boolean r6 = r0.changed(r9)
            if (r6 != 0) goto L68
        L64:
            r6 = r1 & 3072(0xc00, float:4.305E-42)
            if (r6 != r7) goto L6a
        L68:
            r6 = r5
            goto L6b
        L6a:
            r6 = r4
        L6b:
            r3 = r3 | r6
            r6 = 57344(0xe000, float:8.0356E-41)
            r6 = r6 & r1
            r6 = r6 ^ 24576(0x6000, float:3.4438E-41)
            r7 = 16384(0x4000, float:2.2959E-41)
            r10 = r21
            if (r6 <= r7) goto L7e
            boolean r6 = r0.changed(r10)
            if (r6 != 0) goto L82
        L7e:
            r6 = r1 & 24576(0x6000, float:3.4438E-41)
            if (r6 != r7) goto L84
        L82:
            r6 = r5
            goto L85
        L84:
            r6 = r4
        L85:
            r3 = r3 | r6
            r6 = 458752(0x70000, float:6.42848E-40)
            r6 = r6 & r1
            r7 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 ^ r7
            r8 = 131072(0x20000, float:1.83671E-40)
            r11 = r22
            if (r6 <= r8) goto L98
            boolean r6 = r0.changed(r11)
            if (r6 != 0) goto L9c
        L98:
            r6 = r1 & r7
            if (r6 != r8) goto L9e
        L9c:
            r6 = r5
            goto L9f
        L9e:
            r6 = r4
        L9f:
            r3 = r3 | r6
            r6 = 3670016(0x380000, float:5.142788E-39)
            r6 = r6 & r1
            r7 = 1572864(0x180000, float:2.204052E-39)
            r6 = r6 ^ r7
            r8 = 1048576(0x100000, float:1.469368E-39)
            r14 = r23
            if (r6 <= r8) goto Lb2
            boolean r6 = r0.changed(r14)
            if (r6 != 0) goto Lb6
        Lb2:
            r6 = r1 & r7
            if (r6 != r8) goto Lb8
        Lb6:
            r6 = r5
            goto Lb9
        Lb8:
            r6 = r4
        Lb9:
            r3 = r3 | r6
            r6 = 29360128(0x1c00000, float:7.052966E-38)
            r6 = r6 & r1
            r7 = 12582912(0xc00000, float:1.7632415E-38)
            r6 = r6 ^ r7
            r8 = 8388608(0x800000, float:1.1754944E-38)
            r13 = r24
            if (r6 <= r8) goto Lcc
            boolean r6 = r0.changed(r13)
            if (r6 != 0) goto Lcf
        Lcc:
            r1 = r1 & r7
            if (r1 != r8) goto Ld0
        Lcf:
            r4 = r5
        Ld0:
            r1 = r3 | r4
            r3 = r26
            boolean r4 = r0.changed(r3)
            r1 = r1 | r4
            java.lang.Object r4 = r27.rememberedValue()
            if (r1 != 0) goto Le7
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r4 != r1) goto L107
        Le7:
            androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1 r1 = new androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1
            r6 = r1
            r7 = r18
            r8 = r22
            r9 = r20
            r10 = r21
            r11 = r17
            r12 = r19
            r13 = r24
            r14 = r23
            r15 = r25
            r16 = r26
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r4 = r1
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r0.updateRememberedValue(r4)
        L107:
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r27)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L115
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L115:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r27)
            return r4
    }
}
