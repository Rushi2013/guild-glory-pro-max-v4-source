package androidx.compose.foundation.pager;
/* compiled from: Pager.kt */
@kotlin.Metadata(d1 = {"\u0000\u0096\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001aâ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e21\u0010\u001f\u001a-\u0012\u0004\u0012\u00020!\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00010 ¢\u0006\u0002\b#¢\u0006\u0002\b$H\u0007ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001aâ\u0001\u0010'\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e21\u0010\u001f\u001a-\u0012\u0004\u0012\u00020!\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00010 ¢\u0006\u0002\b#¢\u0006\u0002\b$H\u0007ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010,\u001a\u00020\u00012\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.H\u0082\b\u001aL\u00100\u001a\u00020\u000b*\u00020\u001e2\u0006\u00101\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u000bH\u0000\u001a,\u00109\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u00132\u0006\u0010;\u001a\u00020<2\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006="}, d2 = {"HorizontalPager", "", "state", "Landroidx/compose/foundation/pager/PagerState;", "modifier", "Landroidx/compose/ui/Modifier;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "pageSize", "Landroidx/compose/foundation/pager/PageSize;", "beyondViewportPageCount", "", "pageSpacing", "Landroidx/compose/ui/unit/Dp;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "flingBehavior", "Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "userScrollEnabled", "", "reverseLayout", "key", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "index", "", "pageNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "snapPosition", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "pageContent", "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/PagerScope;", "page", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "HorizontalPager-oI3XNZo", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/pager/PageSize;IFLandroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/TargetedFlingBehavior;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "VerticalPager", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "VerticalPager-oI3XNZo", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/pager/PageSize;IFLandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/TargetedFlingBehavior;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;III)V", "debugLog", "generateMsg", "Lkotlin/Function0;", "", "currentPageOffset", "layoutSize", "spaceBetweenPages", "beforeContentPadding", "afterContentPadding", "currentPage", "currentPageOffsetFraction", "", "pageCount", "pagerSemantics", "isVertical", "scope", "Lkotlinx/coroutines/CoroutineScope;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PagerKt {
    /* renamed from: HorizontalPager-oI3XNZo  reason: not valid java name */
    public static final void m918HorizontalPageroI3XNZo(androidx.compose.foundation.pager.PagerState r34, androidx.compose.ui.Modifier r35, androidx.compose.foundation.layout.PaddingValues r36, androidx.compose.foundation.pager.PageSize r37, int r38, float r39, androidx.compose.ui.Alignment.Vertical r40, androidx.compose.foundation.gestures.TargetedFlingBehavior r41, boolean r42, boolean r43, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r44, androidx.compose.ui.input.nestedscroll.NestedScrollConnection r45, androidx.compose.foundation.gestures.snapping.SnapPosition r46, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.pager.PagerScope, ? super java.lang.Integer, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r47, androidx.compose.runtime.Composer r48, int r49, int r50, int r51) {
            r15 = r34
            r14 = r49
            r13 = r50
            r11 = r51
            r9 = 1870896258(0x6f839c82, float:8.1463485E28)
            r0 = r48
            androidx.compose.runtime.Composer r10 = r0.startRestartGroup(r9)
            java.lang.String r0 = "C(HorizontalPager)P(11,4,1,7!1,8:c#ui.unit.Dp,13!1,12,9!1,6,10)114@6534L28,118@6750L79,125@6952L661:Pager.kt#g6yjnt"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
            r0 = r11 & 1
            if (r0 == 0) goto L1d
            r0 = r14 | 6
            goto L2d
        L1d:
            r0 = r14 & 6
            if (r0 != 0) goto L2c
            boolean r0 = r10.changed(r15)
            if (r0 == 0) goto L29
            r0 = 4
            goto L2a
        L29:
            r0 = 2
        L2a:
            r0 = r0 | r14
            goto L2d
        L2c:
            r0 = r14
        L2d:
            r3 = r11 & 2
            if (r3 == 0) goto L34
            r0 = r0 | 48
            goto L47
        L34:
            r6 = r14 & 48
            if (r6 != 0) goto L47
            r6 = r35
            boolean r7 = r10.changed(r6)
            if (r7 == 0) goto L43
            r7 = 32
            goto L45
        L43:
            r7 = 16
        L45:
            r0 = r0 | r7
            goto L49
        L47:
            r6 = r35
        L49:
            r7 = r11 & 4
            if (r7 == 0) goto L50
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L64
        L50:
            r1 = r14 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L64
            r1 = r36
            boolean r16 = r10.changed(r1)
            if (r16 == 0) goto L5f
            r16 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r16 = 128(0x80, float:1.8E-43)
        L61:
            r0 = r0 | r16
            goto L66
        L64:
            r1 = r36
        L66:
            r16 = r11 & 8
            r17 = 1024(0x400, float:1.435E-42)
            r18 = 2048(0x800, float:2.87E-42)
            if (r16 == 0) goto L71
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L85
        L71:
            r2 = r14 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L85
            r2 = r37
            boolean r20 = r10.changed(r2)
            if (r20 == 0) goto L80
            r20 = r18
            goto L82
        L80:
            r20 = r17
        L82:
            r0 = r0 | r20
            goto L87
        L85:
            r2 = r37
        L87:
            r20 = r11 & 16
            if (r20 == 0) goto L8e
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            goto La2
        L8e:
            r4 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto La2
            r4 = r38
            boolean r22 = r10.changed(r4)
            if (r22 == 0) goto L9d
            r22 = 16384(0x4000, float:2.2959E-41)
            goto L9f
        L9d:
            r22 = 8192(0x2000, float:1.148E-41)
        L9f:
            r0 = r0 | r22
            goto La4
        La2:
            r4 = r38
        La4:
            r22 = r11 & 32
            r23 = 196608(0x30000, float:2.75506E-40)
            if (r22 == 0) goto Laf
            r0 = r0 | r23
            r5 = r39
            goto Lc2
        Laf:
            r24 = r14 & r23
            r5 = r39
            if (r24 != 0) goto Lc2
            boolean r25 = r10.changed(r5)
            if (r25 == 0) goto Lbe
            r25 = 131072(0x20000, float:1.83671E-40)
            goto Lc0
        Lbe:
            r25 = 65536(0x10000, float:9.1835E-41)
        Lc0:
            r0 = r0 | r25
        Lc2:
            r25 = r11 & 64
            r26 = 1572864(0x180000, float:2.204052E-39)
            if (r25 == 0) goto Lcd
            r0 = r0 | r26
            r8 = r40
            goto Le0
        Lcd:
            r26 = r14 & r26
            r8 = r40
            if (r26 != 0) goto Le0
            boolean r27 = r10.changed(r8)
            if (r27 == 0) goto Ldc
            r27 = 1048576(0x100000, float:1.469368E-39)
            goto Lde
        Ldc:
            r27 = 524288(0x80000, float:7.34684E-40)
        Lde:
            r0 = r0 | r27
        Le0:
            r27 = 12582912(0xc00000, float:1.7632415E-38)
            r27 = r14 & r27
            if (r27 != 0) goto Lfc
            r12 = r11 & 128(0x80, float:1.8E-43)
            if (r12 != 0) goto Lf5
            r12 = r41
            boolean r28 = r10.changed(r12)
            if (r28 == 0) goto Lf7
            r28 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf9
        Lf5:
            r12 = r41
        Lf7:
            r28 = 4194304(0x400000, float:5.877472E-39)
        Lf9:
            r0 = r0 | r28
            goto Lfe
        Lfc:
            r12 = r41
        Lfe:
            r9 = r11 & 256(0x100, float:3.59E-43)
            r29 = 100663296(0x6000000, float:2.4074124E-35)
            if (r9 == 0) goto L109
            r0 = r0 | r29
            r8 = r42
            goto L11c
        L109:
            r29 = r14 & r29
            r8 = r42
            if (r29 != 0) goto L11c
            boolean r29 = r10.changed(r8)
            if (r29 == 0) goto L118
            r29 = 67108864(0x4000000, float:1.5046328E-36)
            goto L11a
        L118:
            r29 = 33554432(0x2000000, float:9.403955E-38)
        L11a:
            r0 = r0 | r29
        L11c:
            r8 = r11 & 512(0x200, float:7.17E-43)
            r29 = 805306368(0x30000000, float:4.656613E-10)
            if (r8 == 0) goto L12b
            r0 = r0 | r29
            r30 = r0
            r29 = r8
            r8 = r43
            goto L147
        L12b:
            r29 = r14 & r29
            if (r29 != 0) goto L141
            r29 = r8
            r8 = r43
            boolean r30 = r10.changed(r8)
            if (r30 == 0) goto L13c
            r30 = 536870912(0x20000000, float:1.0842022E-19)
            goto L13e
        L13c:
            r30 = 268435456(0x10000000, float:2.524355E-29)
        L13e:
            r0 = r0 | r30
            goto L145
        L141:
            r29 = r8
            r8 = r43
        L145:
            r30 = r0
        L147:
            r0 = r11 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L150
            r19 = r13 | 6
            r8 = r44
            goto L166
        L150:
            r31 = r13 & 6
            r8 = r44
            if (r31 != 0) goto L164
            boolean r31 = r10.changedInstance(r8)
            if (r31 == 0) goto L15f
            r19 = 4
            goto L161
        L15f:
            r19 = 2
        L161:
            r19 = r13 | r19
            goto L166
        L164:
            r19 = r13
        L166:
            r31 = r13 & 48
            if (r31 != 0) goto L182
            r31 = r0
            r0 = r11 & 2048(0x800, float:2.87E-42)
            if (r0 != 0) goto L17b
            r0 = r45
            boolean r32 = r10.changedInstance(r0)
            if (r32 == 0) goto L17d
            r21 = 32
            goto L17f
        L17b:
            r0 = r45
        L17d:
            r21 = 16
        L17f:
            r19 = r19 | r21
            goto L186
        L182:
            r31 = r0
            r0 = r45
        L186:
            r0 = r19
            r8 = r11 & 4096(0x1000, float:5.74E-42)
            if (r8 == 0) goto L18f
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L1a3
        L18f:
            r1 = r13 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L1a3
            r1 = r46
            boolean r19 = r10.changed(r1)
            if (r19 == 0) goto L19e
            r26 = 256(0x100, float:3.59E-43)
            goto L1a0
        L19e:
            r26 = 128(0x80, float:1.8E-43)
        L1a0:
            r0 = r0 | r26
            goto L1a5
        L1a3:
            r1 = r46
        L1a5:
            r1 = r11 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L1ac
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L1bd
        L1ac:
            r1 = r13 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L1bd
            r1 = r47
            boolean r19 = r10.changedInstance(r1)
            if (r19 == 0) goto L1ba
            r17 = r18
        L1ba:
            r0 = r0 | r17
            goto L1bf
        L1bd:
            r1 = r47
        L1bf:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r30 & r17
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r1 != r2) goto L1f1
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r2 = 1170(0x492, float:1.64E-42)
            if (r1 != r2) goto L1f1
            boolean r1 = r10.getSkipping()
            if (r1 != 0) goto L1d6
            goto L1f1
        L1d6:
            r10.skipToGroupEnd()
            r3 = r36
            r7 = r40
            r9 = r42
            r11 = r44
            r13 = r46
            r2 = r6
            r28 = r10
            r8 = r12
            r10 = r43
            r12 = r45
            r6 = r5
            r5 = r4
            r4 = r37
            goto L3a4
        L1f1:
            r10.startDefaults()
            r1 = r14 & 1
            if (r1 == 0) goto L22d
            boolean r1 = r10.getDefaultsInvalid()
            if (r1 == 0) goto L1ff
            goto L22d
        L1ff:
            r10.skipToGroupEnd()
            r1 = r11 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L20b
            r1 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r30 = r30 & r1
        L20b:
            r1 = r11 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L211
            r0 = r0 & (-113(0xffffffffffffff8f, float:NaN))
        L211:
            r21 = r36
            r22 = r37
            r25 = r40
            r27 = r42
            r29 = r43
            r31 = r45
            r32 = r46
            r23 = r4
            r24 = r5
            r20 = r6
            r26 = r12
            r1 = r30
            r30 = r44
            goto L2fb
        L22d:
            if (r3 == 0) goto L236
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r17 = r1
            goto L238
        L236:
            r17 = r6
        L238:
            r6 = 0
            if (r7 == 0) goto L247
            float r1 = (float) r6
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.foundation.layout.PaddingValues r1 = androidx.compose.foundation.layout.PaddingKt.m674PaddingValues0680j_4(r1)
            r18 = r1
            goto L249
        L247:
            r18 = r36
        L249:
            if (r16 == 0) goto L252
            androidx.compose.foundation.pager.PageSize$Fill r1 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE
            androidx.compose.foundation.pager.PageSize r1 = (androidx.compose.foundation.pager.PageSize) r1
            r16 = r1
            goto L254
        L252:
            r16 = r37
        L254:
            if (r20 == 0) goto L259
            r19 = r6
            goto L25b
        L259:
            r19 = r4
        L25b:
            if (r22 == 0) goto L265
            float r1 = (float) r6
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            r20 = r1
            goto L267
        L265:
            r20 = r5
        L267:
            if (r25 == 0) goto L272
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getCenterVertically()
            r21 = r1
            goto L274
        L272:
            r21 = r40
        L274:
            r1 = r11 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L29d
            androidx.compose.foundation.pager.PagerDefaults r1 = androidx.compose.foundation.pager.PagerDefaults.INSTANCE
            r2 = r30 & 14
            r7 = r2 | r23
            r12 = 30
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r22 = r0
            r23 = r31
            r0 = r1
            r1 = r34
            r24 = r6
            r6 = r10
            r26 = r8
            r25 = r29
            r8 = r12
            androidx.compose.foundation.gestures.TargetedFlingBehavior r0 = r0.flingBehavior(r1, r2, r3, r4, r5, r6, r7, r8)
            r1 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r30 = r30 & r1
            goto L2a8
        L29d:
            r22 = r0
            r24 = r6
            r26 = r8
            r25 = r29
            r23 = r31
            r0 = r12
        L2a8:
            if (r9 == 0) goto L2ac
            r1 = 1
            goto L2ae
        L2ac:
            r1 = r42
        L2ae:
            if (r25 == 0) goto L2b1
            goto L2b3
        L2b1:
            r24 = r43
        L2b3:
            if (r23 == 0) goto L2b7
            r2 = 0
            goto L2b9
        L2b7:
            r2 = r44
        L2b9:
            r3 = r11 & 2048(0x800, float:2.87E-42)
            if (r3 == 0) goto L2cc
            androidx.compose.foundation.pager.PagerDefaults r3 = androidx.compose.foundation.pager.PagerDefaults.INSTANCE
            androidx.compose.foundation.gestures.Orientation r4 = androidx.compose.foundation.gestures.Orientation.Horizontal
            r5 = r30 & 14
            r5 = r5 | 432(0x1b0, float:6.05E-43)
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r3 = r3.pageNestedScrollConnection(r15, r4, r10, r5)
            r4 = r22 & (-113(0xffffffffffffff8f, float:NaN))
            goto L2d0
        L2cc:
            r3 = r45
            r4 = r22
        L2d0:
            if (r26 == 0) goto L2e0
            androidx.compose.foundation.gestures.snapping.SnapPosition$Start r5 = androidx.compose.foundation.gestures.snapping.SnapPosition.Start.INSTANCE
            androidx.compose.foundation.gestures.snapping.SnapPosition r5 = (androidx.compose.foundation.gestures.snapping.SnapPosition) r5
            r26 = r0
            r27 = r1
            r31 = r3
            r0 = r4
            r32 = r5
            goto L2e9
        L2e0:
            r32 = r46
            r26 = r0
            r27 = r1
            r31 = r3
            r0 = r4
        L2e9:
            r22 = r16
            r23 = r19
            r25 = r21
            r29 = r24
            r1 = r30
            r30 = r2
            r21 = r18
            r24 = r20
            r20 = r17
        L2fb:
            r10.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L30c
            java.lang.String r2 = "androidx.compose.foundation.pager.HorizontalPager (Pager.kt:124)"
            r3 = 1870896258(0x6f839c82, float:8.1463485E28)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r0, r2)
        L30c:
            androidx.compose.foundation.gestures.Orientation r4 = androidx.compose.foundation.gestures.Orientation.Horizontal
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r12 = r2.getCenterHorizontally()
            int r2 = r1 >> 3
            r2 = r2 & 14
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
            int r3 = r1 << 3
            r3 = r3 & 112(0x70, float:1.57E-43)
            r2 = r2 | r3
            r3 = r1 & 896(0x380, float:1.256E-42)
            r2 = r2 | r3
            int r3 = r1 >> 18
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 | r3
            int r3 = r1 >> 6
            r5 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r3
            r2 = r2 | r5
            r5 = 3670016(0x380000, float:5.142788E-39)
            r3 = r3 & r5
            r2 = r2 | r3
            int r3 = r1 << 9
            r5 = 29360128(0x1c00000, float:7.052966E-38)
            r5 = r5 & r3
            r2 = r2 | r5
            r5 = 234881024(0xe000000, float:1.5777218E-30)
            r3 = r3 & r5
            r2 = r2 | r3
            int r3 = r1 << 18
            r5 = 1879048192(0x70000000, float:1.5845633E29)
            r3 = r3 & r5
            r17 = r2 | r3
            int r2 = r0 >> 3
            r2 = r2 & 14
            r2 = r2 | 384(0x180, float:5.38E-43)
            int r3 = r0 << 3
            r3 = r3 & 112(0x70, float:1.57E-43)
            r2 = r2 | r3
            int r1 = r1 >> 9
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r2
            int r0 = r0 << 6
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r18 = r1 | r0
            r19 = 0
            r0 = r20
            r1 = r34
            r2 = r21
            r3 = r29
            r5 = r26
            r6 = r27
            r7 = r23
            r8 = r24
            r9 = r22
            r28 = r10
            r10 = r31
            r11 = r30
            r13 = r25
            r14 = r32
            r15 = r47
            r16 = r28
            androidx.compose.foundation.pager.LazyLayoutPagerKt.m914PageruYRUAWA(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L38c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L38c:
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r27
            r10 = r29
            r11 = r30
            r12 = r31
            r13 = r32
        L3a4:
            androidx.compose.runtime.ScopeUpdateScope r15 = r28.endRestartGroup()
            if (r15 == 0) goto L3c6
            androidx.compose.foundation.pager.PagerKt$HorizontalPager$1 r18 = new androidx.compose.foundation.pager.PagerKt$HorizontalPager$1
            r0 = r18
            r1 = r34
            r14 = r47
            r33 = r15
            r15 = r49
            r16 = r50
            r17 = r51
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r0 = r18
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r33
            r1.updateScope(r0)
        L3c6:
            return
    }

    /* renamed from: VerticalPager-oI3XNZo  reason: not valid java name */
    public static final void m919VerticalPageroI3XNZo(androidx.compose.foundation.pager.PagerState r34, androidx.compose.ui.Modifier r35, androidx.compose.foundation.layout.PaddingValues r36, androidx.compose.foundation.pager.PageSize r37, int r38, float r39, androidx.compose.ui.Alignment.Horizontal r40, androidx.compose.foundation.gestures.TargetedFlingBehavior r41, boolean r42, boolean r43, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r44, androidx.compose.ui.input.nestedscroll.NestedScrollConnection r45, androidx.compose.foundation.gestures.snapping.SnapPosition r46, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.pager.PagerScope, ? super java.lang.Integer, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r47, androidx.compose.runtime.Composer r48, int r49, int r50, int r51) {
            r15 = r34
            r14 = r49
            r12 = r50
            r11 = r51
            r9 = 909160706(0x3630b102, float:2.6329076E-6)
            r0 = r48
            androidx.compose.runtime.Composer r10 = r0.startRestartGroup(r9)
            java.lang.String r0 = "C(VerticalPager)P(12,5,1,8!1,9:c#ui.unit.Dp,3!1,13,10!1,7,11)201@11541L28,205@11757L77,212@11957L659:Pager.kt#g6yjnt"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
            r0 = r11 & 1
            if (r0 == 0) goto L1d
            r0 = r14 | 6
            goto L2d
        L1d:
            r0 = r14 & 6
            if (r0 != 0) goto L2c
            boolean r0 = r10.changed(r15)
            if (r0 == 0) goto L29
            r0 = 4
            goto L2a
        L29:
            r0 = 2
        L2a:
            r0 = r0 | r14
            goto L2d
        L2c:
            r0 = r14
        L2d:
            r3 = r11 & 2
            if (r3 == 0) goto L34
            r0 = r0 | 48
            goto L47
        L34:
            r6 = r14 & 48
            if (r6 != 0) goto L47
            r6 = r35
            boolean r7 = r10.changed(r6)
            if (r7 == 0) goto L43
            r7 = 32
            goto L45
        L43:
            r7 = 16
        L45:
            r0 = r0 | r7
            goto L49
        L47:
            r6 = r35
        L49:
            r7 = r11 & 4
            if (r7 == 0) goto L50
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L64
        L50:
            r1 = r14 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L64
            r1 = r36
            boolean r16 = r10.changed(r1)
            if (r16 == 0) goto L5f
            r16 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r16 = 128(0x80, float:1.8E-43)
        L61:
            r0 = r0 | r16
            goto L66
        L64:
            r1 = r36
        L66:
            r16 = r11 & 8
            r17 = 1024(0x400, float:1.435E-42)
            r18 = 2048(0x800, float:2.87E-42)
            if (r16 == 0) goto L71
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L85
        L71:
            r2 = r14 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L85
            r2 = r37
            boolean r20 = r10.changed(r2)
            if (r20 == 0) goto L80
            r20 = r18
            goto L82
        L80:
            r20 = r17
        L82:
            r0 = r0 | r20
            goto L87
        L85:
            r2 = r37
        L87:
            r20 = r11 & 16
            if (r20 == 0) goto L8e
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            goto La2
        L8e:
            r4 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto La2
            r4 = r38
            boolean r22 = r10.changed(r4)
            if (r22 == 0) goto L9d
            r22 = 16384(0x4000, float:2.2959E-41)
            goto L9f
        L9d:
            r22 = 8192(0x2000, float:1.148E-41)
        L9f:
            r0 = r0 | r22
            goto La4
        La2:
            r4 = r38
        La4:
            r22 = r11 & 32
            r23 = 196608(0x30000, float:2.75506E-40)
            if (r22 == 0) goto Laf
            r0 = r0 | r23
            r5 = r39
            goto Lc2
        Laf:
            r24 = r14 & r23
            r5 = r39
            if (r24 != 0) goto Lc2
            boolean r25 = r10.changed(r5)
            if (r25 == 0) goto Lbe
            r25 = 131072(0x20000, float:1.83671E-40)
            goto Lc0
        Lbe:
            r25 = 65536(0x10000, float:9.1835E-41)
        Lc0:
            r0 = r0 | r25
        Lc2:
            r25 = r11 & 64
            r26 = 1572864(0x180000, float:2.204052E-39)
            if (r25 == 0) goto Lcd
            r0 = r0 | r26
            r8 = r40
            goto Le0
        Lcd:
            r26 = r14 & r26
            r8 = r40
            if (r26 != 0) goto Le0
            boolean r27 = r10.changed(r8)
            if (r27 == 0) goto Ldc
            r27 = 1048576(0x100000, float:1.469368E-39)
            goto Lde
        Ldc:
            r27 = 524288(0x80000, float:7.34684E-40)
        Lde:
            r0 = r0 | r27
        Le0:
            r27 = 12582912(0xc00000, float:1.7632415E-38)
            r27 = r14 & r27
            if (r27 != 0) goto Lfc
            r13 = r11 & 128(0x80, float:1.8E-43)
            if (r13 != 0) goto Lf5
            r13 = r41
            boolean r28 = r10.changed(r13)
            if (r28 == 0) goto Lf7
            r28 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf9
        Lf5:
            r13 = r41
        Lf7:
            r28 = 4194304(0x400000, float:5.877472E-39)
        Lf9:
            r0 = r0 | r28
            goto Lfe
        Lfc:
            r13 = r41
        Lfe:
            r9 = r11 & 256(0x100, float:3.59E-43)
            r29 = 100663296(0x6000000, float:2.4074124E-35)
            if (r9 == 0) goto L109
            r0 = r0 | r29
            r8 = r42
            goto L11c
        L109:
            r29 = r14 & r29
            r8 = r42
            if (r29 != 0) goto L11c
            boolean r29 = r10.changed(r8)
            if (r29 == 0) goto L118
            r29 = 67108864(0x4000000, float:1.5046328E-36)
            goto L11a
        L118:
            r29 = 33554432(0x2000000, float:9.403955E-38)
        L11a:
            r0 = r0 | r29
        L11c:
            r8 = r11 & 512(0x200, float:7.17E-43)
            r29 = 805306368(0x30000000, float:4.656613E-10)
            if (r8 == 0) goto L12b
            r0 = r0 | r29
            r30 = r0
            r29 = r8
            r8 = r43
            goto L147
        L12b:
            r29 = r14 & r29
            if (r29 != 0) goto L141
            r29 = r8
            r8 = r43
            boolean r30 = r10.changed(r8)
            if (r30 == 0) goto L13c
            r30 = 536870912(0x20000000, float:1.0842022E-19)
            goto L13e
        L13c:
            r30 = 268435456(0x10000000, float:2.524355E-29)
        L13e:
            r0 = r0 | r30
            goto L145
        L141:
            r29 = r8
            r8 = r43
        L145:
            r30 = r0
        L147:
            r0 = r11 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L150
            r19 = r12 | 6
            r8 = r44
            goto L166
        L150:
            r31 = r12 & 6
            r8 = r44
            if (r31 != 0) goto L164
            boolean r31 = r10.changedInstance(r8)
            if (r31 == 0) goto L15f
            r19 = 4
            goto L161
        L15f:
            r19 = 2
        L161:
            r19 = r12 | r19
            goto L166
        L164:
            r19 = r12
        L166:
            r31 = r12 & 48
            if (r31 != 0) goto L182
            r31 = r0
            r0 = r11 & 2048(0x800, float:2.87E-42)
            if (r0 != 0) goto L17b
            r0 = r45
            boolean r32 = r10.changedInstance(r0)
            if (r32 == 0) goto L17d
            r21 = 32
            goto L17f
        L17b:
            r0 = r45
        L17d:
            r21 = 16
        L17f:
            r19 = r19 | r21
            goto L186
        L182:
            r31 = r0
            r0 = r45
        L186:
            r0 = r19
            r8 = r11 & 4096(0x1000, float:5.74E-42)
            if (r8 == 0) goto L18f
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L1a3
        L18f:
            r1 = r12 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L1a3
            r1 = r46
            boolean r19 = r10.changed(r1)
            if (r19 == 0) goto L19e
            r26 = 256(0x100, float:3.59E-43)
            goto L1a0
        L19e:
            r26 = 128(0x80, float:1.8E-43)
        L1a0:
            r0 = r0 | r26
            goto L1a5
        L1a3:
            r1 = r46
        L1a5:
            r1 = r11 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L1ac
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L1bd
        L1ac:
            r1 = r12 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L1bd
            r1 = r47
            boolean r19 = r10.changedInstance(r1)
            if (r19 == 0) goto L1ba
            r17 = r18
        L1ba:
            r0 = r0 | r17
            goto L1bf
        L1bd:
            r1 = r47
        L1bf:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r30 & r17
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r1 != r2) goto L1f1
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r2 = 1170(0x492, float:1.64E-42)
            if (r1 != r2) goto L1f1
            boolean r1 = r10.getSkipping()
            if (r1 != 0) goto L1d6
            goto L1f1
        L1d6:
            r10.skipToGroupEnd()
            r3 = r36
            r7 = r40
            r9 = r42
            r11 = r44
            r12 = r45
            r2 = r6
            r28 = r10
            r8 = r13
            r10 = r43
            r13 = r46
            r6 = r5
            r5 = r4
            r4 = r37
            goto L3a4
        L1f1:
            r10.startDefaults()
            r1 = r14 & 1
            if (r1 == 0) goto L22d
            boolean r1 = r10.getDefaultsInvalid()
            if (r1 == 0) goto L1ff
            goto L22d
        L1ff:
            r10.skipToGroupEnd()
            r1 = r11 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L20b
            r1 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r30 = r30 & r1
        L20b:
            r1 = r11 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L211
            r0 = r0 & (-113(0xffffffffffffff8f, float:NaN))
        L211:
            r21 = r36
            r22 = r37
            r25 = r40
            r27 = r42
            r29 = r43
            r31 = r45
            r32 = r46
            r23 = r4
            r24 = r5
            r20 = r6
            r26 = r13
            r1 = r30
            r30 = r44
            goto L2fb
        L22d:
            if (r3 == 0) goto L236
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r17 = r1
            goto L238
        L236:
            r17 = r6
        L238:
            r6 = 0
            if (r7 == 0) goto L247
            float r1 = (float) r6
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.foundation.layout.PaddingValues r1 = androidx.compose.foundation.layout.PaddingKt.m674PaddingValues0680j_4(r1)
            r18 = r1
            goto L249
        L247:
            r18 = r36
        L249:
            if (r16 == 0) goto L252
            androidx.compose.foundation.pager.PageSize$Fill r1 = androidx.compose.foundation.pager.PageSize.Fill.INSTANCE
            androidx.compose.foundation.pager.PageSize r1 = (androidx.compose.foundation.pager.PageSize) r1
            r16 = r1
            goto L254
        L252:
            r16 = r37
        L254:
            if (r20 == 0) goto L259
            r19 = r6
            goto L25b
        L259:
            r19 = r4
        L25b:
            if (r22 == 0) goto L265
            float r1 = (float) r6
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            r20 = r1
            goto L267
        L265:
            r20 = r5
        L267:
            if (r25 == 0) goto L272
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r1 = r1.getCenterHorizontally()
            r21 = r1
            goto L274
        L272:
            r21 = r40
        L274:
            r1 = r11 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L29d
            androidx.compose.foundation.pager.PagerDefaults r1 = androidx.compose.foundation.pager.PagerDefaults.INSTANCE
            r2 = r30 & 14
            r7 = r2 | r23
            r13 = 30
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r22 = r0
            r23 = r31
            r0 = r1
            r1 = r34
            r24 = r6
            r6 = r10
            r26 = r8
            r25 = r29
            r8 = r13
            androidx.compose.foundation.gestures.TargetedFlingBehavior r0 = r0.flingBehavior(r1, r2, r3, r4, r5, r6, r7, r8)
            r1 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r30 = r30 & r1
            goto L2a8
        L29d:
            r22 = r0
            r24 = r6
            r26 = r8
            r25 = r29
            r23 = r31
            r0 = r13
        L2a8:
            if (r9 == 0) goto L2ac
            r1 = 1
            goto L2ae
        L2ac:
            r1 = r42
        L2ae:
            if (r25 == 0) goto L2b1
            goto L2b3
        L2b1:
            r24 = r43
        L2b3:
            if (r23 == 0) goto L2b7
            r2 = 0
            goto L2b9
        L2b7:
            r2 = r44
        L2b9:
            r3 = r11 & 2048(0x800, float:2.87E-42)
            if (r3 == 0) goto L2cc
            androidx.compose.foundation.pager.PagerDefaults r3 = androidx.compose.foundation.pager.PagerDefaults.INSTANCE
            androidx.compose.foundation.gestures.Orientation r4 = androidx.compose.foundation.gestures.Orientation.Vertical
            r5 = r30 & 14
            r5 = r5 | 432(0x1b0, float:6.05E-43)
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r3 = r3.pageNestedScrollConnection(r15, r4, r10, r5)
            r4 = r22 & (-113(0xffffffffffffff8f, float:NaN))
            goto L2d0
        L2cc:
            r3 = r45
            r4 = r22
        L2d0:
            if (r26 == 0) goto L2e0
            androidx.compose.foundation.gestures.snapping.SnapPosition$Start r5 = androidx.compose.foundation.gestures.snapping.SnapPosition.Start.INSTANCE
            androidx.compose.foundation.gestures.snapping.SnapPosition r5 = (androidx.compose.foundation.gestures.snapping.SnapPosition) r5
            r26 = r0
            r27 = r1
            r31 = r3
            r0 = r4
            r32 = r5
            goto L2e9
        L2e0:
            r32 = r46
            r26 = r0
            r27 = r1
            r31 = r3
            r0 = r4
        L2e9:
            r22 = r16
            r23 = r19
            r25 = r21
            r29 = r24
            r1 = r30
            r30 = r2
            r21 = r18
            r24 = r20
            r20 = r17
        L2fb:
            r10.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L30c
            java.lang.String r2 = "androidx.compose.foundation.pager.VerticalPager (Pager.kt:211)"
            r3 = 909160706(0x3630b102, float:2.6329076E-6)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r0, r2)
        L30c:
            androidx.compose.foundation.gestures.Orientation r4 = androidx.compose.foundation.gestures.Orientation.Vertical
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r13 = r2.getCenterVertically()
            int r2 = r1 >> 3
            r2 = r2 & 14
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
            int r3 = r1 << 3
            r3 = r3 & 112(0x70, float:1.57E-43)
            r2 = r2 | r3
            r3 = r1 & 896(0x380, float:1.256E-42)
            r2 = r2 | r3
            int r3 = r1 >> 18
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 | r3
            int r3 = r1 >> 6
            r5 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r3
            r2 = r2 | r5
            r5 = 3670016(0x380000, float:5.142788E-39)
            r3 = r3 & r5
            r2 = r2 | r3
            int r3 = r1 << 9
            r5 = 29360128(0x1c00000, float:7.052966E-38)
            r5 = r5 & r3
            r2 = r2 | r5
            r5 = 234881024(0xe000000, float:1.5777218E-30)
            r3 = r3 & r5
            r2 = r2 | r3
            int r3 = r1 << 18
            r5 = 1879048192(0x70000000, float:1.5845633E29)
            r3 = r3 & r5
            r17 = r2 | r3
            int r2 = r0 >> 3
            r2 = r2 & 14
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            int r3 = r0 << 3
            r3 = r3 & 112(0x70, float:1.57E-43)
            r2 = r2 | r3
            int r1 = r1 >> 12
            r1 = r1 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r0 = r0 << 6
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r18 = r1 | r0
            r19 = 0
            r0 = r20
            r1 = r34
            r2 = r21
            r3 = r29
            r5 = r26
            r6 = r27
            r7 = r23
            r8 = r24
            r9 = r22
            r28 = r10
            r10 = r31
            r11 = r30
            r12 = r25
            r14 = r32
            r15 = r47
            r16 = r28
            androidx.compose.foundation.pager.LazyLayoutPagerKt.m914PageruYRUAWA(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L38c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L38c:
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r27
            r10 = r29
            r11 = r30
            r12 = r31
            r13 = r32
        L3a4:
            androidx.compose.runtime.ScopeUpdateScope r15 = r28.endRestartGroup()
            if (r15 == 0) goto L3c6
            androidx.compose.foundation.pager.PagerKt$VerticalPager$1 r18 = new androidx.compose.foundation.pager.PagerKt$VerticalPager$1
            r0 = r18
            r1 = r34
            r14 = r47
            r33 = r15
            r15 = r49
            r16 = r50
            r17 = r51
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r0 = r18
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r33
            r1.updateScope(r0)
        L3c6:
            return
    }

    public static final /* synthetic */ boolean access$pagerSemantics$performBackwardPaging(androidx.compose.foundation.pager.PagerState r0, kotlinx.coroutines.CoroutineScope r1) {
            boolean r0 = pagerSemantics$performBackwardPaging(r0, r1)
            return r0
    }

    public static final /* synthetic */ boolean access$pagerSemantics$performForwardPaging(androidx.compose.foundation.pager.PagerState r0, kotlinx.coroutines.CoroutineScope r1) {
            boolean r0 = pagerSemantics$performForwardPaging(r0, r1)
            return r0
    }

    public static final int currentPageOffset(androidx.compose.foundation.gestures.snapping.SnapPosition r7, int r8, int r9, int r10, int r11, int r12, int r13, float r14, int r15) {
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r15
            int r7 = r0.position(r1, r2, r3, r4, r5, r6)
            float r7 = (float) r7
            int r9 = r9 + r10
            float r8 = (float) r9
            float r14 = r14 * r8
            float r7 = r7 - r14
            int r7 = kotlin.math.MathKt.roundToInt(r7)
            return r7
    }

    private static final void debugLog(kotlin.jvm.functions.Function0<java.lang.String> r0) {
            return
    }

    public static final androidx.compose.ui.Modifier pagerSemantics(androidx.compose.ui.Modifier r1, androidx.compose.foundation.pager.PagerState r2, boolean r3, kotlinx.coroutines.CoroutineScope r4, boolean r5) {
            if (r5 == 0) goto L19
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            androidx.compose.foundation.pager.PagerKt$pagerSemantics$1 r0 = new androidx.compose.foundation.pager.PagerKt$pagerSemantics$1
            r0.<init>(r3, r2, r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r2 = 1
            r3 = 0
            r4 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r5, r4, r0, r2, r3)
            androidx.compose.ui.Modifier r1 = r1.then(r2)
            goto L21
        L19:
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            androidx.compose.ui.Modifier r1 = r1.then(r2)
        L21:
            return r1
    }

    private static final boolean pagerSemantics$performBackwardPaging(androidx.compose.foundation.pager.PagerState r8, kotlinx.coroutines.CoroutineScope r9) {
            boolean r0 = r8.getCanScrollBackward()
            if (r0 == 0) goto L19
            androidx.compose.foundation.pager.PagerKt$pagerSemantics$performBackwardPaging$1 r0 = new androidx.compose.foundation.pager.PagerKt$pagerSemantics$performBackwardPaging$1
            r1 = 0
            r0.<init>(r8, r1)
            r5 = r0
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            r2 = r9
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
            r8 = 1
            goto L1a
        L19:
            r8 = 0
        L1a:
            return r8
    }

    private static final boolean pagerSemantics$performForwardPaging(androidx.compose.foundation.pager.PagerState r8, kotlinx.coroutines.CoroutineScope r9) {
            boolean r0 = r8.getCanScrollForward()
            if (r0 == 0) goto L19
            androidx.compose.foundation.pager.PagerKt$pagerSemantics$performForwardPaging$1 r0 = new androidx.compose.foundation.pager.PagerKt$pagerSemantics$performForwardPaging$1
            r1 = 0
            r0.<init>(r8, r1)
            r5 = r0
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            r2 = r9
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
            r8 = 1
            goto L1a
        L19:
            r8 = 0
        L1a:
            return r8
    }
}
