package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGrid.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0089\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, d2 = {"LazyStaggeredGrid", "", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "slots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "modifier", "Landroidx/compose/ui/Modifier;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "userScrollEnabled", "mainAxisSpacing", "Landroidx/compose/ui/unit/Dp;", "crossAxisSpacing", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridScope;", "Lkotlin/ExtensionFunctionType;", "LazyStaggeredGrid-LJWHXA8", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZFFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyStaggeredGridKt {
    /* renamed from: LazyStaggeredGrid-LJWHXA8  reason: not valid java name */
    public static final void m882LazyStaggeredGridLJWHXA8(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r30, androidx.compose.foundation.gestures.Orientation r31, androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider r32, androidx.compose.ui.Modifier r33, androidx.compose.foundation.layout.PaddingValues r34, boolean r35, androidx.compose.foundation.gestures.FlingBehavior r36, boolean r37, float r38, float r39, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridScope, kotlin.Unit> r40, androidx.compose.runtime.Composer r41, int r42, int r43, int r44) {
            r12 = r30
            r13 = r32
            r14 = r40
            r15 = r42
            r11 = r44
            r0 = 288295126(0x112f08d6, float:1.3807789E-28)
            r1 = r41
            androidx.compose.runtime.Composer r10 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(LazyStaggeredGrid)P(9,6,8,5,1,7,3,10,4:c#ui.unit.Dp,2:c#ui.unit.Dp)51@2370L15,61@2769L55,62@2850L24,63@2922L7,64@2954L266,76@3245L60,82@3456L278,90@3804L57,93@4024L7,89@3748L385,98@4194L316,78@3311L1332:LazyStaggeredGrid.kt#fzvcnm"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r11 & 1
            if (r1 == 0) goto L1f
            r1 = r15 | 6
            goto L2f
        L1f:
            r1 = r15 & 6
            if (r1 != 0) goto L2e
            boolean r1 = r10.changedInstance(r12)
            if (r1 == 0) goto L2b
            r1 = 4
            goto L2c
        L2b:
            r1 = 2
        L2c:
            r1 = r1 | r15
            goto L2f
        L2e:
            r1 = r15
        L2f:
            r4 = r11 & 2
            if (r4 == 0) goto L38
            r1 = r1 | 48
            r9 = r31
            goto L4a
        L38:
            r4 = r15 & 48
            r9 = r31
            if (r4 != 0) goto L4a
            boolean r4 = r10.changed(r9)
            if (r4 == 0) goto L47
            r4 = 32
            goto L49
        L47:
            r4 = 16
        L49:
            r1 = r1 | r4
        L4a:
            r4 = r11 & 4
            if (r4 == 0) goto L51
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L6a
        L51:
            r4 = r15 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L6a
            r4 = r15 & 512(0x200, float:7.17E-43)
            if (r4 != 0) goto L5e
            boolean r4 = r10.changed(r13)
            goto L62
        L5e:
            boolean r4 = r10.changedInstance(r13)
        L62:
            if (r4 == 0) goto L67
            r4 = 256(0x100, float:3.59E-43)
            goto L69
        L67:
            r4 = 128(0x80, float:1.8E-43)
        L69:
            r1 = r1 | r4
        L6a:
            r4 = r11 & 8
            if (r4 == 0) goto L71
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L84
        L71:
            r5 = r15 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L84
            r5 = r33
            boolean r6 = r10.changed(r5)
            if (r6 == 0) goto L80
            r6 = 2048(0x800, float:2.87E-42)
            goto L82
        L80:
            r6 = 1024(0x400, float:1.435E-42)
        L82:
            r1 = r1 | r6
            goto L86
        L84:
            r5 = r33
        L86:
            r6 = r11 & 16
            if (r6 == 0) goto L8d
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto La0
        L8d:
            r7 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto La0
            r7 = r34
            boolean r8 = r10.changed(r7)
            if (r8 == 0) goto L9c
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L9e
        L9c:
            r8 = 8192(0x2000, float:1.148E-41)
        L9e:
            r1 = r1 | r8
            goto La2
        La0:
            r7 = r34
        La2:
            r8 = r11 & 32
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r8 == 0) goto Lad
            r1 = r1 | r16
            r2 = r35
            goto Lc0
        Lad:
            r16 = r15 & r16
            r2 = r35
            if (r16 != 0) goto Lc0
            boolean r16 = r10.changed(r2)
            if (r16 == 0) goto Lbc
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lbe
        Lbc:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lbe:
            r1 = r1 | r16
        Lc0:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r15 & r16
            if (r16 != 0) goto Lda
            r16 = r11 & 64
            r0 = r36
            if (r16 != 0) goto Ld5
            boolean r17 = r10.changed(r0)
            if (r17 == 0) goto Ld5
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld7
        Ld5:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld7:
            r1 = r1 | r17
            goto Ldc
        Lda:
            r0 = r36
        Ldc:
            r3 = r11 & 128(0x80, float:1.8E-43)
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            if (r3 == 0) goto Le7
            r1 = r1 | r18
            r0 = r37
            goto Lfa
        Le7:
            r18 = r15 & r18
            r0 = r37
            if (r18 != 0) goto Lfa
            boolean r18 = r10.changed(r0)
            if (r18 == 0) goto Lf6
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf8
        Lf6:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lf8:
            r1 = r1 | r18
        Lfa:
            r0 = r11 & 256(0x100, float:3.59E-43)
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto L105
            r1 = r1 | r18
            r2 = r38
            goto L118
        L105:
            r18 = r15 & r18
            r2 = r38
            if (r18 != 0) goto L118
            boolean r18 = r10.changed(r2)
            if (r18 == 0) goto L114
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L116
        L114:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L116:
            r1 = r1 | r18
        L118:
            r2 = r11 & 512(0x200, float:7.17E-43)
            r18 = 805306368(0x30000000, float:4.656613E-10)
            if (r2 == 0) goto L123
            r1 = r1 | r18
            r5 = r39
            goto L136
        L123:
            r18 = r15 & r18
            r5 = r39
            if (r18 != 0) goto L136
            boolean r18 = r10.changed(r5)
            if (r18 == 0) goto L132
            r18 = 536870912(0x20000000, float:1.0842022E-19)
            goto L134
        L132:
            r18 = 268435456(0x10000000, float:2.524355E-29)
        L134:
            r1 = r1 | r18
        L136:
            r5 = r11 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L13d
            r5 = r43 | 6
            goto L14f
        L13d:
            r5 = r43 & 6
            if (r5 != 0) goto L14d
            boolean r5 = r10.changedInstance(r14)
            if (r5 == 0) goto L149
            r5 = 4
            goto L14a
        L149:
            r5 = 2
        L14a:
            r5 = r43 | r5
            goto L14f
        L14d:
            r5 = r43
        L14f:
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r7 = r1 & r18
            r9 = 306783378(0x12492492, float:6.3469493E-28)
            if (r7 != r9) goto L17a
            r7 = r5 & 3
            r9 = 2
            if (r7 != r9) goto L17a
            boolean r7 = r10.getSkipping()
            if (r7 != 0) goto L165
            goto L17a
        L165:
            r10.skipToGroupEnd()
            r4 = r33
            r5 = r34
            r6 = r35
            r7 = r36
            r8 = r37
            r9 = r38
            r22 = r10
            r10 = r39
            goto L384
        L17a:
            r10.startDefaults()
            r7 = r15 & 1
            r9 = 6
            if (r7 == 0) goto L1a5
            boolean r7 = r10.getDefaultsInvalid()
            if (r7 == 0) goto L189
            goto L1a5
        L189:
            r10.skipToGroupEnd()
            r0 = r11 & 64
            if (r0 == 0) goto L194
            r0 = -3670017(0xffffffffffc7ffff, float:NaN)
            r1 = r1 & r0
        L194:
            r9 = r33
            r17 = r34
            r8 = r35
            r18 = r36
            r19 = r37
            r20 = r38
            r21 = r39
            r7 = r1
            goto L1fd
        L1a5:
            if (r4 == 0) goto L1ac
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto L1ae
        L1ac:
            r4 = r33
        L1ae:
            r7 = 0
            if (r6 == 0) goto L1bb
            float r6 = (float) r7
            float r6 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r6)
            androidx.compose.foundation.layout.PaddingValues r6 = androidx.compose.foundation.layout.PaddingKt.m674PaddingValues0680j_4(r6)
            goto L1bd
        L1bb:
            r6 = r34
        L1bd:
            if (r8 == 0) goto L1c1
            r8 = r7
            goto L1c3
        L1c1:
            r8 = r35
        L1c3:
            r17 = r11 & 64
            if (r17 == 0) goto L1d3
            androidx.compose.foundation.gestures.ScrollableDefaults r7 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE
            androidx.compose.foundation.gestures.FlingBehavior r7 = r7.flingBehavior(r10, r9)
            r17 = -3670017(0xffffffffffc7ffff, float:NaN)
            r1 = r1 & r17
            goto L1d5
        L1d3:
            r7 = r36
        L1d5:
            if (r3 == 0) goto L1d9
            r3 = 1
            goto L1db
        L1d9:
            r3 = r37
        L1db:
            if (r0 == 0) goto L1e4
            r0 = 0
            float r9 = (float) r0
            float r9 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            goto L1e7
        L1e4:
            r0 = 0
            r9 = r38
        L1e7:
            if (r2 == 0) goto L1f1
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r21 = r0
            goto L1f3
        L1f1:
            r21 = r39
        L1f3:
            r19 = r3
            r17 = r6
            r18 = r7
            r20 = r9
            r7 = r1
            r9 = r4
        L1fd:
            r10.endDefaults()
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L20e
            java.lang.String r0 = "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:60)"
            r1 = 288295126(0x112f08d6, float:1.3807789E-28)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r7, r5, r0)
        L20e:
            r6 = r7 & 14
            int r0 = r5 << 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | r6
            kotlin.jvm.functions.Function0 r16 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderKt.rememberStaggeredGridItemProviderLambda(r12, r14, r10, r0)
            r0 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r1 = "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r0, r1)
            r0 = -954367824(0xffffffffc71d80b0, float:-40320.688)
            java.lang.String r1 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r0, r1)
            java.lang.Object r0 = r10.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L246
            kotlin.coroutines.EmptyCoroutineContext r0 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            kotlinx.coroutines.CoroutineScope r0 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r0, r10)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r1 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r1.<init>(r0)
            r10.updateRememberedValue(r1)
            r0 = r1
        L246:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r0 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            kotlinx.coroutines.CoroutineScope r22 = r0.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalGraphicsContext()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r2)
            java.lang.Object r0 = r10.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            r23 = r0
            androidx.compose.ui.graphics.GraphicsContext r23 = (androidx.compose.ui.graphics.GraphicsContext) r23
            int r0 = r7 >> 6
            r1 = r0 & 896(0x380, float:1.256E-42)
            r1 = r1 | r6
            r5 = r0 & 7168(0x1c00, float:1.0045E-41)
            r0 = r1 | r5
            int r1 = r7 << 9
            r24 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r24
            r0 = r0 | r1
            int r25 = r7 >> 9
            r26 = 458752(0x70000, float:6.42848E-40)
            r1 = r25 & r26
            r0 = r0 | r1
            r1 = 3670016(0x380000, float:5.142788E-39)
            r1 = r25 & r1
            r0 = r0 | r1
            int r1 = r7 << 18
            r2 = 234881024(0xe000000, float:1.5777218E-30)
            r1 = r1 & r2
            r27 = r0 | r1
            r0 = r30
            r1 = r16
            r2 = r17
            r3 = r8
            r4 = r31
            r28 = r5
            r5 = r20
            r13 = r6
            r6 = r21
            r29 = r7
            r7 = r22
            r14 = r8
            r8 = r32
            r15 = r9
            r22 = 6
            r9 = r23
            r41 = r10
            r11 = r27
            kotlin.jvm.functions.Function2 r0 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt.m893rememberStaggeredGridMeasurePolicyqKj4JfE(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            int r10 = r29 >> 12
            r1 = r10 & 112(0x70, float:1.57E-43)
            r1 = r1 | r13
            r11 = r41
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r3 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSemanticsKt.rememberLazyStaggeredGridSemanticState(r12, r14, r11, r1)
            androidx.compose.ui.layout.RemeasurementModifier r1 = r30.getRemeasurementModifier$foundation_release()
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.ui.Modifier r1 = r15.then(r1)
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r2 = r30.getAwaitLayoutModifier$foundation_release()
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            androidx.compose.ui.Modifier r1 = r1.then(r2)
            int r2 = r29 << 6
            r2 = r2 & 7168(0x1c00, float:1.0045E-41)
            r4 = r25 & r24
            r2 = r2 | r4
            r4 = r29 & r26
            r8 = r2 | r4
            r2 = r16
            r4 = r31
            r5 = r19
            r6 = r14
            r7 = r11
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r2 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridBeyondBoundsModifierKt.rememberLazyStaggeredGridBeyondBoundsState(r12, r11, r13)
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
            r4 = r4 | r28
            int r6 = r29 << 12
            r6 = r6 & r26
            r4 = r4 | r6
            int r13 = r29 >> 3
            r6 = 3670016(0x380000, float:5.142788E-39)
            r6 = r6 & r13
            r9 = r4 | r6
            r4 = r14
            r6 = r31
            r7 = r19
            r8 = r11
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r2 = r30.getItemAnimator$foundation_release()
            androidx.compose.ui.Modifier r2 = r2.getModifier()
            androidx.compose.ui.Modifier r1 = r1.then(r2)
            r2 = r12
            androidx.compose.foundation.gestures.ScrollableState r2 = (androidx.compose.foundation.gestures.ScrollableState) r2
            androidx.compose.foundation.interaction.MutableInteractionSource r7 = r30.getMutableInteractionSource$foundation_release()
            int r3 = r29 << 3
            r3 = r3 & 1008(0x3f0, float:1.413E-42)
            r4 = r10 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | r4
            r4 = r13 & r24
            r3 = r3 | r4
            r4 = r13 & r26
            r10 = r3 | r4
            r13 = 64
            r8 = 0
            r3 = r31
            r4 = r19
            r5 = r14
            r6 = r18
            r9 = r11
            r22 = r11
            r11 = r13
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.ScrollingContainerKt.scrollingContainer(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r2 = r30.getPrefetchState$foundation_release()
            r3 = 0
            r4 = 0
            r33 = r16
            r34 = r1
            r35 = r2
            r36 = r0
            r37 = r22
            r38 = r3
            r39 = r4
            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(r33, r34, r35, r36, r37, r38, r39)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L378
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L378:
            r6 = r14
            r4 = r15
            r5 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
        L384:
            androidx.compose.runtime.ScopeUpdateScope r15 = r22.endRestartGroup()
            if (r15 == 0) goto L3a6
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt$LazyStaggeredGrid$1 r16 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt$LazyStaggeredGrid$1
            r0 = r16
            r1 = r30
            r2 = r31
            r3 = r32
            r11 = r40
            r12 = r42
            r13 = r43
            r14 = r44
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L3a6:
            return
    }
}
