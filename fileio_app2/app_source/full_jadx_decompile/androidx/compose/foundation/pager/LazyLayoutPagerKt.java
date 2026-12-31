package androidx.compose.foundation.pager;
/* compiled from: LazyLayoutPager.kt */
@kotlin.Metadata(d1 = {"\u0000\u008c\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÞ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162#\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"21\u0010#\u001a-\u0012\u0004\u0012\u00020%\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00010$¢\u0006\u0002\b'¢\u0006\u0002\b(H\u0001ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a\u0081\u0001\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,2\u0006\u0010\u0004\u001a\u00020\u000521\u0010#\u001a-\u0012\u0004\u0012\u00020%\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00010$¢\u0006\u0002\b'¢\u0006\u0002\b(2#\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00182\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00100,H\u0003¢\u0006\u0002\u0010/\u001a\u0014\u00100\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00061"}, d2 = {"Pager", "", "modifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/pager/PagerState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "flingBehavior", "Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "userScrollEnabled", "beyondViewportPageCount", "", "pageSpacing", "Landroidx/compose/ui/unit/Dp;", "pageSize", "Landroidx/compose/foundation/pager/PageSize;", "pageNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "key", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "index", "", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "snapPosition", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "pageContent", "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/PagerScope;", "page", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "Pager-uYRUAWA", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/gestures/TargetedFlingBehavior;ZIFLandroidx/compose/foundation/pager/PageSize;Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "rememberPagerItemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "pageCount", "(Landroidx/compose/foundation/pager/PagerState;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function0;", "dragDirectionDetector", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutPagerKt {
    /* renamed from: Pager-uYRUAWA  reason: not valid java name */
    public static final void m914PageruYRUAWA(androidx.compose.ui.Modifier r34, androidx.compose.foundation.pager.PagerState r35, androidx.compose.foundation.layout.PaddingValues r36, boolean r37, androidx.compose.foundation.gestures.Orientation r38, androidx.compose.foundation.gestures.TargetedFlingBehavior r39, boolean r40, int r41, float r42, androidx.compose.foundation.pager.PageSize r43, androidx.compose.ui.input.nestedscroll.NestedScrollConnection r44, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r45, androidx.compose.ui.Alignment.Horizontal r46, androidx.compose.ui.Alignment.Vertical r47, androidx.compose.foundation.gestures.snapping.SnapPosition r48, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.pager.PagerScope, ? super java.lang.Integer, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r49, androidx.compose.runtime.Composer r50, int r51, int r52, int r53) {
            r1 = r34
            r0 = r35
            r15 = r38
            r14 = r39
            r13 = r40
            r12 = r44
            r11 = r51
            r10 = r52
            r9 = r53
            r2 = 538371694(0x2016e66e, float:1.2781737E-19)
            r3 = r50
            androidx.compose.runtime.Composer r8 = r3.startRestartGroup(r2)
            java.lang.String r2 = "C(Pager)P(5,13,1,11,6,2,14!1,10:c#ui.unit.Dp,9,8,4!1,15,12)111@5277L19,107@5162L134,113@5323L24,128@5906L19,115@5373L558,131@5957L92,136@6083L94,140@6237L7,141@6278L147,152@6576L277,166@7108L154,172@7425L7,165@7052L482,176@7548L385,148@6431L1730:LazyLayoutPager.kt#g6yjnt"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r2)
            r2 = r9 & 1
            if (r2 == 0) goto L27
            r2 = r11 | 6
            goto L37
        L27:
            r2 = r11 & 6
            if (r2 != 0) goto L36
            boolean r2 = r8.changed(r1)
            if (r2 == 0) goto L33
            r2 = 4
            goto L34
        L33:
            r2 = 2
        L34:
            r2 = r2 | r11
            goto L37
        L36:
            r2 = r11
        L37:
            r4 = r9 & 2
            if (r4 == 0) goto L3e
            r2 = r2 | 48
            goto L4e
        L3e:
            r4 = r11 & 48
            if (r4 != 0) goto L4e
            boolean r4 = r8.changed(r0)
            if (r4 == 0) goto L4b
            r4 = 32
            goto L4d
        L4b:
            r4 = 16
        L4d:
            r2 = r2 | r4
        L4e:
            r4 = r9 & 4
            r16 = 256(0x100, float:3.59E-43)
            r17 = 128(0x80, float:1.8E-43)
            if (r4 == 0) goto L59
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L6d
        L59:
            r4 = r11 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L6d
            r4 = r36
            boolean r18 = r8.changed(r4)
            if (r18 == 0) goto L68
            r18 = r16
            goto L6a
        L68:
            r18 = r17
        L6a:
            r2 = r2 | r18
            goto L6f
        L6d:
            r4 = r36
        L6f:
            r18 = r9 & 8
            r19 = 2048(0x800, float:2.87E-42)
            r20 = 1024(0x400, float:1.435E-42)
            if (r18 == 0) goto L7a
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            goto L8e
        L7a:
            r3 = r11 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L8e
            r3 = r37
            boolean r18 = r8.changed(r3)
            if (r18 == 0) goto L89
            r18 = r19
            goto L8b
        L89:
            r18 = r20
        L8b:
            r2 = r2 | r18
            goto L90
        L8e:
            r3 = r37
        L90:
            r18 = r9 & 16
            r21 = 16384(0x4000, float:2.2959E-41)
            r22 = 8192(0x2000, float:1.148E-41)
            if (r18 == 0) goto L9b
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
            goto Lab
        L9b:
            r5 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto Lab
            boolean r5 = r8.changed(r15)
            if (r5 == 0) goto La8
            r5 = r21
            goto Laa
        La8:
            r5 = r22
        Laa:
            r2 = r2 | r5
        Lab:
            r5 = r9 & 32
            r24 = 196608(0x30000, float:2.75506E-40)
            if (r5 == 0) goto Lb4
            r2 = r2 | r24
            goto Lc4
        Lb4:
            r5 = r11 & r24
            if (r5 != 0) goto Lc4
            boolean r5 = r8.changed(r14)
            if (r5 == 0) goto Lc1
            r5 = 131072(0x20000, float:1.83671E-40)
            goto Lc3
        Lc1:
            r5 = 65536(0x10000, float:9.1835E-41)
        Lc3:
            r2 = r2 | r5
        Lc4:
            r5 = r9 & 64
            if (r5 == 0) goto Lcc
            r5 = 1572864(0x180000, float:2.204052E-39)
        Lca:
            r2 = r2 | r5
            goto Ldd
        Lcc:
            r5 = 1572864(0x180000, float:2.204052E-39)
            r5 = r5 & r11
            if (r5 != 0) goto Ldd
            boolean r5 = r8.changed(r13)
            if (r5 == 0) goto Lda
            r5 = 1048576(0x100000, float:1.469368E-39)
            goto Lca
        Lda:
            r5 = 524288(0x80000, float:7.34684E-40)
            goto Lca
        Ldd:
            r5 = r9 & 128(0x80, float:1.8E-43)
            r25 = 12582912(0xc00000, float:1.7632415E-38)
            if (r5 == 0) goto Le8
            r2 = r2 | r25
            r6 = r41
            goto Lfb
        Le8:
            r25 = r11 & r25
            r6 = r41
            if (r25 != 0) goto Lfb
            boolean r26 = r8.changed(r6)
            if (r26 == 0) goto Lf7
            r26 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf9
        Lf7:
            r26 = 4194304(0x400000, float:5.877472E-39)
        Lf9:
            r2 = r2 | r26
        Lfb:
            r7 = r9 & 256(0x100, float:3.59E-43)
            r27 = 100663296(0x6000000, float:2.4074124E-35)
            if (r7 == 0) goto L106
            r2 = r2 | r27
            r3 = r42
            goto L119
        L106:
            r27 = r11 & r27
            r3 = r42
            if (r27 != 0) goto L119
            boolean r27 = r8.changed(r3)
            if (r27 == 0) goto L115
            r27 = 67108864(0x4000000, float:1.5046328E-36)
            goto L117
        L115:
            r27 = 33554432(0x2000000, float:9.403955E-38)
        L117:
            r2 = r2 | r27
        L119:
            r3 = r9 & 512(0x200, float:7.17E-43)
            if (r3 == 0) goto L121
            r3 = 805306368(0x30000000, float:4.656613E-10)
            r2 = r2 | r3
            goto L136
        L121:
            r3 = 805306368(0x30000000, float:4.656613E-10)
            r3 = r3 & r11
            if (r3 != 0) goto L136
            r3 = r43
            boolean r27 = r8.changed(r3)
            if (r27 == 0) goto L131
            r27 = 536870912(0x20000000, float:1.0842022E-19)
            goto L133
        L131:
            r27 = 268435456(0x10000000, float:2.524355E-29)
        L133:
            r2 = r2 | r27
            goto L138
        L136:
            r3 = r43
        L138:
            r3 = r9 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L13f
            r3 = r10 | 6
            goto L14f
        L13f:
            r3 = r10 & 6
            if (r3 != 0) goto L14e
            boolean r3 = r8.changedInstance(r12)
            if (r3 == 0) goto L14b
            r3 = 4
            goto L14c
        L14b:
            r3 = 2
        L14c:
            r3 = r3 | r10
            goto L14f
        L14e:
            r3 = r10
        L14f:
            r4 = r9 & 2048(0x800, float:2.87E-42)
            if (r4 == 0) goto L156
            r3 = r3 | 48
            goto L16a
        L156:
            r4 = r10 & 48
            if (r4 != 0) goto L16a
            r4 = r45
            boolean r27 = r8.changedInstance(r4)
            if (r27 == 0) goto L165
            r18 = 32
            goto L167
        L165:
            r18 = 16
        L167:
            r3 = r3 | r18
            goto L16c
        L16a:
            r4 = r45
        L16c:
            r4 = r9 & 4096(0x1000, float:5.74E-42)
            if (r4 == 0) goto L173
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L185
        L173:
            r4 = r10 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L185
            r4 = r46
            boolean r18 = r8.changed(r4)
            if (r18 == 0) goto L180
            goto L182
        L180:
            r16 = r17
        L182:
            r3 = r3 | r16
            goto L187
        L185:
            r4 = r46
        L187:
            r4 = r9 & 8192(0x2000, float:1.148E-41)
            if (r4 == 0) goto L18e
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L1a0
        L18e:
            r4 = r10 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L1a0
            r4 = r47
            boolean r16 = r8.changed(r4)
            if (r16 == 0) goto L19b
            goto L19d
        L19b:
            r19 = r20
        L19d:
            r3 = r3 | r19
            goto L1a2
        L1a0:
            r4 = r47
        L1a2:
            r4 = r9 & 16384(0x4000, float:2.2959E-41)
            if (r4 == 0) goto L1a9
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L1bb
        L1a9:
            r4 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto L1bb
            r4 = r48
            boolean r16 = r8.changed(r4)
            if (r16 == 0) goto L1b6
            goto L1b8
        L1b6:
            r21 = r22
        L1b8:
            r3 = r3 | r21
            goto L1bd
        L1bb:
            r4 = r48
        L1bd:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r9 & r16
            if (r16 == 0) goto L1c9
            r3 = r3 | r24
            r1 = r49
            goto L1dc
        L1c9:
            r16 = r10 & r24
            r1 = r49
            if (r16 != 0) goto L1dc
            boolean r16 = r8.changedInstance(r1)
            if (r16 == 0) goto L1d8
            r16 = 131072(0x20000, float:1.83671E-40)
            goto L1da
        L1d8:
            r16 = 65536(0x10000, float:9.1835E-41)
        L1da:
            r3 = r3 | r16
        L1dc:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r2 & r16
            r4 = 306783378(0x12492492, float:6.3469493E-28)
            if (r1 != r4) goto L200
            r1 = 74899(0x12493, float:1.04956E-40)
            r1 = r1 & r3
            r4 = 74898(0x12492, float:1.04954E-40)
            if (r1 != r4) goto L200
            boolean r1 = r8.getSkipping()
            if (r1 != 0) goto L1f6
            goto L200
        L1f6:
            r8.skipToGroupEnd()
            r9 = r42
            r14 = r8
            r11 = r12
            r8 = r6
            goto L4bb
        L200:
            r1 = 0
            if (r5 == 0) goto L204
            r6 = r1
        L204:
            if (r7 == 0) goto L20e
            float r4 = (float) r1
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
            r18 = r4
            goto L210
        L20e:
            r18 = r42
        L210:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L21e
            r4 = 538371694(0x2016e66e, float:1.2781737E-19)
            java.lang.String r5 = "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:101)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r2, r3, r5)
        L21e:
            if (r6 < 0) goto L4f6
            r4 = 1863502769(0x6f12cbb1, float:4.543106E28)
            java.lang.String r7 = "CC(remember):LazyLayoutPager.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r4, r7)
            r5 = r2 & 112(0x70, float:1.57E-43)
            r19 = 1
            r4 = 32
            if (r5 != r4) goto L233
            r16 = r19
            goto L235
        L233:
            r16 = r1
        L235:
            java.lang.Object r1 = r8.rememberedValue()
            if (r16 != 0) goto L243
            androidx.compose.runtime.Composer$Companion r16 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r16.getEmpty()
            if (r1 != r4) goto L24d
        L243:
            androidx.compose.foundation.pager.LazyLayoutPagerKt$Pager$pagerItemProvider$1$1 r1 = new androidx.compose.foundation.pager.LazyLayoutPagerKt$Pager$pagerItemProvider$1$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r8.updateRememberedValue(r1)
        L24d:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            int r4 = r2 >> 3
            r15 = r4 & 14
            int r16 = r3 >> 12
            r17 = r16 & 112(0x70, float:1.57E-43)
            r17 = r15 | r17
            r20 = r2
            int r2 = r3 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r17 = r17 | r2
            r41 = r15
            r15 = r20
            r2 = r35
            r20 = r3
            r3 = r49
            r28 = r4
            r21 = 32
            r4 = r45
            r14 = r5
            r5 = r1
            r1 = r6
            r13 = r21
            r6 = r8
            r13 = r7
            r7 = r17
            kotlin.jvm.functions.Function0 r21 = rememberPagerItemProviderLambda(r2, r3, r4, r5, r6, r7)
            r2 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r3 = "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r2, r3)
            r2 = -954367824(0xffffffffc71d80b0, float:-40320.688)
            java.lang.String r3 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r2, r3)
            java.lang.Object r2 = r8.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto L2ae
            kotlin.coroutines.EmptyCoroutineContext r2 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            kotlinx.coroutines.CoroutineScope r2 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r2, r8)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r3 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r3.<init>(r2)
            r8.updateRememberedValue(r3)
            r2 = r3
        L2ae:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r2 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            kotlinx.coroutines.CoroutineScope r7 = r2.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r2 = 1863522897(0x6f131a51, float:4.552611E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r2, r13)
            r6 = 32
            if (r14 != r6) goto L2c7
            r2 = r19
            goto L2c8
        L2c7:
            r2 = 0
        L2c8:
            java.lang.Object r3 = r8.rememberedValue()
            if (r2 != 0) goto L2d6
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L2e1
        L2d6:
            androidx.compose.foundation.pager.LazyLayoutPagerKt$Pager$measurePolicy$1$1 r2 = new androidx.compose.foundation.pager.LazyLayoutPagerKt$Pager$measurePolicy$1$1
            r2.<init>(r0)
            r3 = r2
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r8.updateRememberedValue(r3)
        L2e1:
            r17 = r3
            kotlin.jvm.functions.Function0 r17 = (kotlin.jvm.functions.Function0) r17
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r5 = r15 & 7168(0x1c00, float:1.0045E-41)
            r2 = 65520(0xfff0, float:9.1813E-41)
            r2 = r2 & r15
            int r4 = r15 >> 6
            r22 = 458752(0x70000, float:6.42848E-40)
            r3 = r4 & r22
            r2 = r2 | r3
            r3 = 3670016(0x380000, float:5.142788E-39)
            r3 = r3 & r4
            r2 = r2 | r3
            r3 = 29360128(0x1c00000, float:7.052966E-38)
            r3 = r3 & r4
            r2 = r2 | r3
            int r3 = r20 << 18
            r20 = 234881024(0xe000000, float:1.5777218E-30)
            r20 = r3 & r20
            r2 = r2 | r20
            r20 = 1879048192(0x70000000, float:1.5845633E29)
            r3 = r3 & r20
            r20 = r2 | r3
            r23 = r16 & 14
            r2 = r21
            r3 = r35
            r29 = r4
            r4 = r36
            r24 = r5
            r5 = r37
            r16 = r6
            r6 = r38
            r42 = r7
            r7 = r1
            r25 = r8
            r8 = r18
            r9 = r43
            r10 = r46
            r11 = r47
            r12 = r48
            r26 = r1
            r1 = r13
            r13 = r42
            r30 = r14
            r14 = r17
            r32 = r41
            r27 = r1
            r31 = r15
            r1 = r38
            r15 = r25
            r16 = r20
            r17 = r23
            kotlin.jvm.functions.Function2 r13 = androidx.compose.foundation.pager.PagerMeasurePolicyKt.m924rememberPagerMeasurePolicy8u0NR3k(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r1 != r2) goto L352
            r2 = r19
            r14 = r25
            r10 = r32
            goto L357
        L352:
            r14 = r25
            r10 = r32
            r2 = 0
        L357:
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r4 = androidx.compose.foundation.pager.PagerSemanticsKt.rememberPagerSemanticState(r0, r2, r14, r10)
            r2 = 1863528636(0x6f1330bc, float:4.5553213E28)
            r3 = r27
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r2, r3)
            r11 = r30
            r2 = 32
            if (r11 != r2) goto L36c
            r5 = r19
            goto L36d
        L36c:
            r5 = 0
        L36d:
            r6 = r31 & r22
            r7 = 131072(0x20000, float:1.83671E-40)
            if (r6 != r7) goto L376
            r6 = r19
            goto L377
        L376:
            r6 = 0
        L377:
            r5 = r5 | r6
            java.lang.Object r6 = r14.rememberedValue()
            if (r5 != 0) goto L38a
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L387
            goto L38a
        L387:
            r15 = r39
            goto L394
        L38a:
            androidx.compose.foundation.pager.PagerWrapperFlingBehavior r6 = new androidx.compose.foundation.pager.PagerWrapperFlingBehavior
            r15 = r39
            r6.<init>(r15, r0)
            r14.updateRememberedValue(r6)
        L394:
            r12 = r6
            androidx.compose.foundation.pager.PagerWrapperFlingBehavior r12 = (androidx.compose.foundation.pager.PagerWrapperFlingBehavior) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.foundation.gestures.BringIntoViewSpec_androidKt.getLocalBringIntoViewSpec()
            androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
            r6 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r7 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r6, r7)
            java.lang.Object r5 = r14.consume(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.foundation.gestures.BringIntoViewSpec r5 = (androidx.compose.foundation.gestures.BringIntoViewSpec) r5
            r6 = 1863534929(0x6f134951, float:4.558293E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r6, r3)
            if (r11 != r2) goto L3bc
            r2 = r19
            goto L3bd
        L3bc:
            r2 = 0
        L3bd:
            boolean r3 = r14.changed(r5)
            r2 = r2 | r3
            java.lang.Object r3 = r14.rememberedValue()
            if (r2 != 0) goto L3d0
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L3d8
        L3d0:
            androidx.compose.foundation.pager.PagerBringIntoViewSpec r3 = new androidx.compose.foundation.pager.PagerBringIntoViewSpec
            r3.<init>(r0, r5)
            r14.updateRememberedValue(r3)
        L3d8:
            r16 = r3
            androidx.compose.foundation.pager.PagerBringIntoViewSpec r16 = (androidx.compose.foundation.pager.PagerBringIntoViewSpec) r16
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.ui.layout.RemeasurementModifier r2 = r35.getRemeasurementModifier$foundation_release()
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r9 = r34
            androidx.compose.ui.Modifier r2 = r9.then(r2)
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r3 = r35.getAwaitLayoutModifier$foundation_release()
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            androidx.compose.ui.Modifier r2 = r2.then(r3)
            r3 = r28
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r5 = 57344(0xe000, float:8.0356E-41)
            r8 = r29
            r5 = r5 & r8
            r3 = r3 | r5
            int r5 = r31 << 6
            r5 = r5 & r22
            r17 = r3 | r5
            r3 = r21
            r5 = r38
            r6 = r40
            r7 = r37
            r15 = r8
            r8 = r14
            r9 = r17
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(r2, r3, r4, r5, r6, r7, r8, r9)
            androidx.compose.foundation.gestures.Orientation r3 = androidx.compose.foundation.gestures.Orientation.Vertical
            r9 = r40
            r4 = r42
            if (r1 != r3) goto L421
            r3 = r19
            goto L422
        L421:
            r3 = 0
        L422:
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.pager.PagerKt.pagerSemantics(r2, r0, r3, r4, r9)
            int r3 = r31 >> 18
            r3 = r3 & 112(0x70, float:1.57E-43)
            r3 = r3 | r10
            r10 = r26
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r3 = androidx.compose.foundation.pager.PagerBeyondBoundsModifierKt.rememberPagerBeyondBoundsState(r0, r10, r14, r3)
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo r4 = r35.getBeyondBoundsInfo$foundation_release()
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
            r6 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r7 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r6, r7)
            java.lang.Object r5 = r14.consume(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r6 = r5
            androidx.compose.ui.unit.LayoutDirection r6 = (androidx.compose.ui.unit.LayoutDirection) r6
            int r5 = androidx.compose.runtime.collection.MutableVector.$stable
            int r5 = r5 << 6
            r5 = r5 | r24
            int r17 = r31 << 3
            r7 = r17 & r22
            r5 = r5 | r7
            r7 = 3670016(0x380000, float:5.142788E-39)
            r7 = r31 & r7
            r19 = r5 | r7
            r5 = r37
            r7 = r38
            r8 = r40
            r9 = r14
            r1 = r10
            r10 = r19
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r3 = r0
            androidx.compose.foundation.gestures.ScrollableState r3 = (androidx.compose.foundation.gestures.ScrollableState) r3
            r7 = r12
            androidx.compose.foundation.gestures.FlingBehavior r7 = (androidx.compose.foundation.gestures.FlingBehavior) r7
            androidx.compose.foundation.interaction.MutableInteractionSource r8 = r35.getInternalInteractionSource$foundation_release()
            r9 = r16
            androidx.compose.foundation.gestures.BringIntoViewSpec r9 = (androidx.compose.foundation.gestures.BringIntoViewSpec) r9
            r4 = r15 & 896(0x380, float:1.256E-42)
            r4 = r4 | r11
            int r5 = r31 >> 9
            r5 = r5 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 | r5
            r5 = 57344(0xe000, float:8.0356E-41)
            r5 = r17 & r5
            r11 = r4 | r5
            r12 = 0
            r4 = r38
            r5 = r40
            r6 = r37
            r10 = r14
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.ScrollingContainerKt.scrollingContainer(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            androidx.compose.ui.Modifier r2 = dragDirectionDetector(r2, r0)
            r3 = 0
            r4 = 0
            r11 = r44
            r5 = 2
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt.nestedScroll$default(r2, r11, r3, r5, r4)
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r5 = r35.getPrefetchState$foundation_release()
            r8 = 0
            r9 = 0
            r3 = r21
            r6 = r13
            r7 = r14
            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(r3, r4, r5, r6, r7, r8, r9)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L4b8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4b8:
            r8 = r1
            r9 = r18
        L4bb:
            androidx.compose.runtime.ScopeUpdateScope r15 = r14.endRestartGroup()
            if (r15 == 0) goto L4f5
            androidx.compose.foundation.pager.LazyLayoutPagerKt$Pager$2 r20 = new androidx.compose.foundation.pager.LazyLayoutPagerKt$Pager$2
            r0 = r20
            r1 = r34
            r2 = r35
            r3 = r36
            r4 = r37
            r5 = r38
            r6 = r39
            r7 = r40
            r10 = r43
            r11 = r44
            r12 = r45
            r13 = r46
            r14 = r47
            r33 = r15
            r15 = r48
            r16 = r49
            r17 = r51
            r18 = r52
            r19 = r53
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r0 = r20
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r33
            r1.updateScope(r0)
        L4f5:
            return
        L4f6:
            r1 = r6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "beyondViewportPageCount should be greater than or equal to 0, you selected "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    private static final androidx.compose.ui.Modifier dragDirectionDetector(androidx.compose.ui.Modifier r3, androidx.compose.foundation.pager.PagerState r4) {
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1 r1 = new androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1
            r2 = 0
            r1.<init>(r4, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r0, r4, r1)
            androidx.compose.ui.Modifier r3 = r3.then(r4)
            return r3
    }

    private static final kotlin.jvm.functions.Function0<androidx.compose.foundation.pager.PagerLazyLayoutItemProvider> rememberPagerItemProviderLambda(androidx.compose.foundation.pager.PagerState r5, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.pager.PagerScope, ? super java.lang.Integer, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r7, kotlin.jvm.functions.Function0<java.lang.Integer> r8, androidx.compose.runtime.Composer r9, int r10) {
            java.lang.String r0 = "C(rememberPagerItemProviderLambda)P(3,1)259@10522L33,260@10576L25,261@10613L677:LazyLayoutPager.kt#g6yjnt"
            r1 = -1372505274(0xffffffffae313b46, float:-4.0297786E-11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.pager.rememberPagerItemProviderLambda (LazyLayoutPager.kt:258)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r0, r2)
        L14:
            int r0 = r10 >> 3
            r0 = r0 & 14
            androidx.compose.runtime.State r6 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r6, r9, r0)
            int r0 = r10 >> 6
            r0 = r0 & 14
            androidx.compose.runtime.State r7 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r7, r9, r0)
            r0 = 1578864961(0x5e1b9141, float:2.802453E18)
            java.lang.String r1 = "CC(remember):LazyLayoutPager.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            r0 = r10 & 14
            r0 = r0 ^ 6
            r1 = 0
            r2 = 1
            r3 = 4
            if (r0 <= r3) goto L3b
            boolean r0 = r9.changed(r5)
            if (r0 != 0) goto L3f
        L3b:
            r0 = r10 & 6
            if (r0 != r3) goto L41
        L3f:
            r0 = r2
            goto L42
        L41:
            r0 = r1
        L42:
            boolean r3 = r9.changed(r6)
            r0 = r0 | r3
            boolean r3 = r9.changed(r7)
            r0 = r0 | r3
            r3 = r10 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 ^ 3072(0xc00, float:4.305E-42)
            r4 = 2048(0x800, float:2.87E-42)
            if (r3 <= r4) goto L5a
            boolean r3 = r9.changed(r8)
            if (r3 != 0) goto L5e
        L5a:
            r10 = r10 & 3072(0xc00, float:4.305E-42)
            if (r10 != r4) goto L5f
        L5e:
            r1 = r2
        L5f:
            r10 = r0 | r1
            java.lang.Object r0 = r9.rememberedValue()
            if (r10 != 0) goto L6f
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r0 != r10) goto L98
        L6f:
            androidx.compose.runtime.SnapshotMutationPolicy r10 = androidx.compose.runtime.SnapshotStateKt.referentialEqualityPolicy()
            androidx.compose.foundation.pager.LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$intervalContentState$1 r0 = new androidx.compose.foundation.pager.LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$intervalContentState$1
            r0.<init>(r6, r7, r8)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.State r6 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r10, r0)
            androidx.compose.runtime.SnapshotMutationPolicy r7 = androidx.compose.runtime.SnapshotStateKt.referentialEqualityPolicy()
            androidx.compose.foundation.pager.LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$itemProviderState$1 r8 = new androidx.compose.foundation.pager.LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$itemProviderState$1
            r8.<init>(r6, r5)
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            androidx.compose.runtime.State r5 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r7, r8)
            androidx.compose.foundation.pager.LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$1 r6 = new androidx.compose.foundation.pager.LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$1
            r6.<init>(r5)
            r0 = r6
            kotlin.reflect.KProperty0 r0 = (kotlin.reflect.KProperty0) r0
            r9.updateRememberedValue(r0)
        L98:
            kotlin.reflect.KProperty0 r0 = (kotlin.reflect.KProperty0) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto La6
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La6:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            return r0
    }
}
