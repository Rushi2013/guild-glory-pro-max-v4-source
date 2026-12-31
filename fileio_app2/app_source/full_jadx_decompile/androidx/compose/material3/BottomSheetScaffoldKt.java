package androidx.compose.material3;
/* compiled from: BottomSheetScaffold.kt */
@kotlin.Metadata(d1 = {"\u0000p\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u008a\u0002\u0010\u0000\u001a\u00020\u00012\u001c\u0010\u0002\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\f2\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0016¢\u0006\u0002\b\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0016¢\u0006\u0002\b\u00052\u0019\b\u0002\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u00112\b\b\u0002\u0010\u001d\u001a\u00020\u00112\u0017\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a\u008e\u0001\u0010\"\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0013\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0016¢\u0006\u0002\b\u00052\u0011\u0010#\u001a\r\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u00052\u0011\u0010$\u001a\r\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u00052\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00162\u0006\u0010'\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0011H\u0003ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a\u008d\u0001\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\f2\u0013\u00101\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0016¢\u0006\u0002\b\u00052\u001c\u0010\u001e\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0006H\u0003ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a!\u00104\u001a\u00020\n2\b\b\u0002\u00105\u001a\u00020(2\b\b\u0002\u00106\u001a\u00020\u001bH\u0007¢\u0006\u0002\u00107\u001a7\u00108\u001a\u00020(2\b\b\u0002\u00109\u001a\u00020:2\u0014\b\u0002\u0010;\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0002\u0010<\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010=\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006>"}, d2 = {"BottomSheetScaffold", "", "sheetContent", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "modifier", "Landroidx/compose/ui/Modifier;", "scaffoldState", "Landroidx/compose/material3/BottomSheetScaffoldState;", "sheetPeekHeight", "Landroidx/compose/ui/unit/Dp;", "sheetMaxWidth", "sheetShape", "Landroidx/compose/ui/graphics/Shape;", "sheetContainerColor", "Landroidx/compose/ui/graphics/Color;", "sheetContentColor", "sheetTonalElevation", "sheetShadowElevation", "sheetDragHandle", "Lkotlin/Function0;", "sheetSwipeEnabled", "", "topBar", "snackbarHost", "Landroidx/compose/material3/SnackbarHostState;", "containerColor", "contentColor", "content", "Landroidx/compose/foundation/layout/PaddingValues;", "BottomSheetScaffold-sdMYb0k", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/BottomSheetScaffoldState;FFLandroidx/compose/ui/graphics/Shape;JJFFLkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "BottomSheetScaffoldLayout", "body", "bottomSheet", "sheetOffset", "", "sheetState", "Landroidx/compose/material3/SheetState;", "BottomSheetScaffoldLayout-2E65NiM", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/SheetState;JJLandroidx/compose/runtime/Composer;I)V", "StandardBottomSheet", "state", "peekHeight", "shape", "tonalElevation", "shadowElevation", "dragHandle", "StandardBottomSheet-w7I5h1o", "(Landroidx/compose/material3/SheetState;FFZLandroidx/compose/ui/graphics/Shape;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "rememberBottomSheetScaffoldState", "bottomSheetState", "snackbarHostState", "(Landroidx/compose/material3/SheetState;Landroidx/compose/material3/SnackbarHostState;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/BottomSheetScaffoldState;", "rememberStandardBottomSheetState", "initialValue", "Landroidx/compose/material3/SheetValue;", "confirmValueChange", "skipHiddenState", "(Landroidx/compose/material3/SheetValue;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SheetState;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BottomSheetScaffoldKt {
    /* renamed from: BottomSheetScaffold-sdMYb0k  reason: not valid java name */
    public static final void m1474BottomSheetScaffoldsdMYb0k(kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.ui.Modifier r31, androidx.compose.material3.BottomSheetScaffoldState r32, float r33, float r34, androidx.compose.ui.graphics.Shape r35, long r36, long r38, float r40, float r41, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r42, boolean r43, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r44, kotlin.jvm.functions.Function3<? super androidx.compose.material3.SnackbarHostState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r45, long r46, long r48, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.PaddingValues, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r50, androidx.compose.runtime.Composer r51, int r52, int r53, int r54) {
            r15 = r50
            r14 = r52
            r13 = r53
            r12 = r54
            r0 = -1523924135(0xffffffffa52ac359, float:-1.4811336E-16)
            r1 = r51
            androidx.compose.runtime.Composer r0 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(BottomSheetScaffold)P(6,3,4,10:c#ui.unit.Dp,9:c#ui.unit.Dp,12,5:c#ui.graphics.Color,7:c#ui.graphics.Color,14:c#ui.unit.Dp,11:c#ui.unit.Dp,8,13,16,15,0:c#ui.graphics.Color,2:c#ui.graphics.Color)112@5992L34,115@6194L13,116@6262L14,117@6309L36,124@6741L11,125@6788L31,131@6974L52,137@7329L597,132@7051L49,133@7124L50,128@6878L1054:BottomSheetScaffold.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L20
            r1 = r14 | 6
            r4 = r1
            r1 = r30
            goto L34
        L20:
            r1 = r14 & 6
            if (r1 != 0) goto L31
            r1 = r30
            boolean r4 = r0.changedInstance(r1)
            if (r4 == 0) goto L2e
            r4 = 4
            goto L2f
        L2e:
            r4 = 2
        L2f:
            r4 = r4 | r14
            goto L34
        L31:
            r1 = r30
            r4 = r14
        L34:
            r5 = r12 & 2
            if (r5 == 0) goto L3b
            r4 = r4 | 48
            goto L4e
        L3b:
            r8 = r14 & 48
            if (r8 != 0) goto L4e
            r8 = r31
            boolean r9 = r0.changed(r8)
            if (r9 == 0) goto L4a
            r9 = 32
            goto L4c
        L4a:
            r9 = 16
        L4c:
            r4 = r4 | r9
            goto L50
        L4e:
            r8 = r31
        L50:
            r9 = r14 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L6a
            r9 = r12 & 4
            if (r9 != 0) goto L63
            r9 = r32
            boolean r16 = r0.changed(r9)
            if (r16 == 0) goto L65
            r16 = 256(0x100, float:3.59E-43)
            goto L67
        L63:
            r9 = r32
        L65:
            r16 = 128(0x80, float:1.8E-43)
        L67:
            r4 = r4 | r16
            goto L6c
        L6a:
            r9 = r32
        L6c:
            r16 = r12 & 8
            r17 = 2048(0x800, float:2.87E-42)
            r18 = 1024(0x400, float:1.435E-42)
            if (r16 == 0) goto L77
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L8b
        L77:
            r2 = r14 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L8b
            r2 = r33
            boolean r19 = r0.changed(r2)
            if (r19 == 0) goto L86
            r19 = r17
            goto L88
        L86:
            r19 = r18
        L88:
            r4 = r4 | r19
            goto L8d
        L8b:
            r2 = r33
        L8d:
            r19 = r12 & 16
            r20 = 8192(0x2000, float:1.148E-41)
            r21 = 16384(0x4000, float:2.2959E-41)
            if (r19 == 0) goto L98
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto Lac
        L98:
            r3 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto Lac
            r3 = r34
            boolean r23 = r0.changed(r3)
            if (r23 == 0) goto La7
            r23 = r21
            goto La9
        La7:
            r23 = r20
        La9:
            r4 = r4 | r23
            goto Lae
        Lac:
            r3 = r34
        Lae:
            r23 = 196608(0x30000, float:2.75506E-40)
            r23 = r14 & r23
            r24 = 65536(0x10000, float:9.1835E-41)
            if (r23 != 0) goto Lca
            r23 = r12 & 32
            r6 = r35
            if (r23 != 0) goto Lc5
            boolean r25 = r0.changed(r6)
            if (r25 == 0) goto Lc5
            r25 = 131072(0x20000, float:1.83671E-40)
            goto Lc7
        Lc5:
            r25 = r24
        Lc7:
            r4 = r4 | r25
            goto Lcc
        Lca:
            r6 = r35
        Lcc:
            r25 = 1572864(0x180000, float:2.204052E-39)
            r26 = r14 & r25
            if (r26 != 0) goto Le6
            r26 = r12 & 64
            r7 = r36
            if (r26 != 0) goto Le1
            boolean r27 = r0.changed(r7)
            if (r27 == 0) goto Le1
            r27 = 1048576(0x100000, float:1.469368E-39)
            goto Le3
        Le1:
            r27 = 524288(0x80000, float:7.34684E-40)
        Le3:
            r4 = r4 | r27
            goto Le8
        Le6:
            r7 = r36
        Le8:
            r27 = 12582912(0xc00000, float:1.7632415E-38)
            r27 = r14 & r27
            if (r27 != 0) goto L104
            r11 = r12 & 128(0x80, float:1.8E-43)
            if (r11 != 0) goto Lfd
            r10 = r38
            boolean r28 = r0.changed(r10)
            if (r28 == 0) goto Lff
            r28 = 8388608(0x800000, float:1.1754944E-38)
            goto L101
        Lfd:
            r10 = r38
        Lff:
            r28 = 4194304(0x400000, float:5.877472E-39)
        L101:
            r4 = r4 | r28
            goto L106
        L104:
            r10 = r38
        L106:
            r1 = r12 & 256(0x100, float:3.59E-43)
            r28 = 100663296(0x6000000, float:2.4074124E-35)
            if (r1 == 0) goto L111
            r4 = r4 | r28
            r2 = r40
            goto L124
        L111:
            r28 = r14 & r28
            r2 = r40
            if (r28 != 0) goto L124
            boolean r28 = r0.changed(r2)
            if (r28 == 0) goto L120
            r28 = 67108864(0x4000000, float:1.5046328E-36)
            goto L122
        L120:
            r28 = 33554432(0x2000000, float:9.403955E-38)
        L122:
            r4 = r4 | r28
        L124:
            r2 = r12 & 512(0x200, float:7.17E-43)
            r28 = 805306368(0x30000000, float:4.656613E-10)
            if (r2 == 0) goto L12f
            r4 = r4 | r28
            r3 = r41
            goto L142
        L12f:
            r28 = r14 & r28
            r3 = r41
            if (r28 != 0) goto L142
            boolean r28 = r0.changed(r3)
            if (r28 == 0) goto L13e
            r28 = 536870912(0x20000000, float:1.0842022E-19)
            goto L140
        L13e:
            r28 = 268435456(0x10000000, float:2.524355E-29)
        L140:
            r4 = r4 | r28
        L142:
            r3 = r12 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L14b
            r22 = r13 | 6
            r6 = r42
            goto L161
        L14b:
            r28 = r13 & 6
            r6 = r42
            if (r28 != 0) goto L15f
            boolean r28 = r0.changedInstance(r6)
            if (r28 == 0) goto L15a
            r22 = 4
            goto L15c
        L15a:
            r22 = 2
        L15c:
            r22 = r13 | r22
            goto L161
        L15f:
            r22 = r13
        L161:
            r6 = r12 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L16a
            r22 = r22 | 48
            r7 = r43
            goto L17d
        L16a:
            r28 = r13 & 48
            r7 = r43
            if (r28 != 0) goto L17d
            boolean r8 = r0.changed(r7)
            if (r8 == 0) goto L179
            r23 = 32
            goto L17b
        L179:
            r23 = 16
        L17b:
            r22 = r22 | r23
        L17d:
            r8 = r22
            r7 = r12 & 4096(0x1000, float:5.74E-42)
            if (r7 == 0) goto L186
            r8 = r8 | 384(0x180, float:5.38E-43)
            goto L19a
        L186:
            r9 = r13 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L19a
            r9 = r44
            boolean r22 = r0.changedInstance(r9)
            if (r22 == 0) goto L195
            r27 = 256(0x100, float:3.59E-43)
            goto L197
        L195:
            r27 = 128(0x80, float:1.8E-43)
        L197:
            r8 = r8 | r27
            goto L19c
        L19a:
            r9 = r44
        L19c:
            r9 = r12 & 8192(0x2000, float:1.148E-41)
            if (r9 == 0) goto L1a3
            r8 = r8 | 3072(0xc00, float:4.305E-42)
            goto L1b5
        L1a3:
            r10 = r13 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L1b5
            r10 = r45
            boolean r11 = r0.changedInstance(r10)
            if (r11 == 0) goto L1b0
            goto L1b2
        L1b0:
            r17 = r18
        L1b2:
            r8 = r8 | r17
            goto L1b7
        L1b5:
            r10 = r45
        L1b7:
            r11 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L1cf
            r11 = r12 & 16384(0x4000, float:2.2959E-41)
            if (r11 != 0) goto L1ca
            r10 = r46
            boolean r17 = r0.changed(r10)
            if (r17 == 0) goto L1cc
            r20 = r21
            goto L1cc
        L1ca:
            r10 = r46
        L1cc:
            r8 = r8 | r20
            goto L1d1
        L1cf:
            r10 = r46
        L1d1:
            r17 = 196608(0x30000, float:2.75506E-40)
            r17 = r13 & r17
            r18 = 32768(0x8000, float:4.5918E-41)
            if (r17 != 0) goto L1ee
            r17 = r12 & r18
            r10 = r48
            if (r17 != 0) goto L1e9
            boolean r17 = r0.changed(r10)
            if (r17 == 0) goto L1e9
            r17 = 131072(0x20000, float:1.83671E-40)
            goto L1eb
        L1e9:
            r17 = r24
        L1eb:
            r8 = r8 | r17
            goto L1f0
        L1ee:
            r10 = r48
        L1f0:
            r17 = r12 & r24
            if (r17 == 0) goto L1f7
            r8 = r8 | r25
            goto L208
        L1f7:
            r17 = r13 & r25
            if (r17 != 0) goto L208
            boolean r17 = r0.changedInstance(r15)
            if (r17 == 0) goto L204
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto L206
        L204:
            r17 = 524288(0x80000, float:7.34684E-40)
        L206:
            r8 = r8 | r17
        L208:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r10 = r4 & r17
            r11 = 306783378(0x12492492, float:6.3469493E-28)
            if (r10 != r11) goto L245
            r10 = 599187(0x92493, float:8.3964E-40)
            r10 = r10 & r8
            r11 = 599186(0x92492, float:8.39638E-40)
            if (r10 != r11) goto L245
            boolean r10 = r0.getSkipping()
            if (r10 != 0) goto L222
            goto L245
        L222:
            r0.skipToGroupEnd()
            r2 = r31
            r3 = r32
            r4 = r33
            r5 = r34
            r6 = r35
            r7 = r36
            r9 = r38
            r11 = r40
            r12 = r41
            r13 = r42
            r14 = r43
            r15 = r44
            r16 = r45
            r17 = r46
            r19 = r48
            goto L4a3
        L245:
            r0.startDefaults()
            r10 = r14 & 1
            if (r10 == 0) goto L2a6
            boolean r10 = r0.getDefaultsInvalid()
            if (r10 == 0) goto L253
            goto L2a6
        L253:
            r0.skipToGroupEnd()
            r1 = r12 & 4
            if (r1 == 0) goto L25c
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        L25c:
            r1 = r12 & 32
            if (r1 == 0) goto L264
            r1 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r1
        L264:
            r1 = r12 & 64
            if (r1 == 0) goto L26c
            r1 = -3670017(0xffffffffffc7ffff, float:NaN)
            r4 = r4 & r1
        L26c:
            r1 = r12 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L274
            r1 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r4 = r4 & r1
        L274:
            r1 = r12 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L27c
            r1 = -57345(0xffffffffffff1fff, float:NaN)
            r8 = r8 & r1
        L27c:
            r1 = r12 & r18
            if (r1 == 0) goto L284
            r1 = -458753(0xfffffffffff8ffff, float:NaN)
            r8 = r8 & r1
        L284:
            r1 = r31
            r2 = r32
            r10 = r33
            r16 = r34
            r3 = r35
            r21 = r38
            r6 = r40
            r7 = r41
            r9 = r43
            r20 = r44
            r11 = r45
            r18 = r46
            r23 = r48
            r12 = r4
            r13 = r8
            r4 = r36
            r8 = r42
            goto L3ad
        L2a6:
            if (r5 == 0) goto L2ad
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            goto L2af
        L2ad:
            r5 = r31
        L2af:
            r10 = r12 & 4
            r11 = 0
            if (r10 == 0) goto L2bf
            r10 = 0
            r31 = r5
            r5 = 3
            androidx.compose.material3.BottomSheetScaffoldState r5 = rememberBottomSheetScaffoldState(r11, r11, r0, r10, r5)
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L2c3
        L2bf:
            r31 = r5
            r5 = r32
        L2c3:
            if (r16 == 0) goto L2cc
            androidx.compose.material3.BottomSheetDefaults r10 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            float r10 = r10.m1473getSheetPeekHeightD9Ej5fM()
            goto L2ce
        L2cc:
            r10 = r33
        L2ce:
            if (r19 == 0) goto L2d7
            androidx.compose.material3.BottomSheetDefaults r16 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            float r16 = r16.m1472getSheetMaxWidthD9Ej5fM()
            goto L2d9
        L2d7:
            r16 = r34
        L2d9:
            r19 = r12 & 32
            r11 = 6
            r32 = r5
            if (r19 == 0) goto L2ec
            androidx.compose.material3.BottomSheetDefaults r5 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r5 = r5.getExpandedShape(r0, r11)
            r19 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r19
            goto L2ee
        L2ec:
            r5 = r35
        L2ee:
            r19 = r12 & 64
            r33 = r5
            if (r19 == 0) goto L303
            androidx.compose.material3.BottomSheetDefaults r5 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            long r21 = r5.getContainerColor(r0, r11)
            r5 = -3670017(0xffffffffffc7ffff, float:NaN)
            r4 = r4 & r5
            r19 = r4
            r4 = r21
            goto L307
        L303:
            r19 = r4
            r4 = r36
        L307:
            r11 = r12 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L319
            int r11 = r19 >> 18
            r11 = r11 & 14
            long r21 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r4, r0, r11)
            r11 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r11 = r19 & r11
            goto L31d
        L319:
            r21 = r38
            r11 = r19
        L31d:
            if (r1 == 0) goto L326
            r1 = 0
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            goto L328
        L326:
            r1 = r40
        L328:
            if (r2 == 0) goto L331
            androidx.compose.material3.BottomSheetDefaults r2 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            float r2 = r2.m1471getElevationD9Ej5fM()
            goto L333
        L331:
            r2 = r41
        L333:
            if (r3 == 0) goto L33c
            androidx.compose.material3.ComposableSingletons$BottomSheetScaffoldKt r3 = androidx.compose.material3.ComposableSingletons$BottomSheetScaffoldKt.INSTANCE
            kotlin.jvm.functions.Function2 r3 = r3.m1637getLambda1$material3_release()
            goto L33e
        L33c:
            r3 = r42
        L33e:
            if (r6 == 0) goto L342
            r6 = 1
            goto L344
        L342:
            r6 = r43
        L344:
            if (r7 == 0) goto L349
            r20 = 0
            goto L34b
        L349:
            r20 = r44
        L34b:
            if (r9 == 0) goto L354
            androidx.compose.material3.ComposableSingletons$BottomSheetScaffoldKt r7 = androidx.compose.material3.ComposableSingletons$BottomSheetScaffoldKt.INSTANCE
            kotlin.jvm.functions.Function3 r7 = r7.m1638getLambda2$material3_release()
            goto L356
        L354:
            r7 = r45
        L356:
            r9 = r12 & 16384(0x4000, float:2.2959E-41)
            if (r9 == 0) goto L36f
            androidx.compose.material3.MaterialTheme r9 = androidx.compose.material3.MaterialTheme.INSTANCE
            r35 = r1
            r1 = 6
            androidx.compose.material3.ColorScheme r1 = r9.getColorScheme(r0, r1)
            long r23 = r1.m1595getSurface0d7_KjU()
            r1 = -57345(0xffffffffffff1fff, float:NaN)
            r8 = r8 & r1
            r1 = r8
            r8 = r23
            goto L374
        L36f:
            r35 = r1
            r1 = r8
            r8 = r46
        L374:
            r18 = r12 & r18
            if (r18 == 0) goto L398
            int r18 = r1 >> 12
            r34 = r2
            r2 = r18 & 14
            long r18 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r8, r0, r2)
            r2 = -458753(0xfffffffffff8ffff, float:NaN)
            r1 = r1 & r2
            r2 = r32
            r13 = r1
            r12 = r11
            r23 = r18
            r1 = r31
            r11 = r7
            r18 = r8
            r7 = r34
            r8 = r3
            r9 = r6
            r3 = r33
            goto L3ab
        L398:
            r34 = r2
            r2 = r32
            r23 = r48
            r13 = r1
            r18 = r8
            r12 = r11
            r1 = r31
            r8 = r3
            r9 = r6
            r11 = r7
            r3 = r33
            r7 = r34
        L3ab:
            r6 = r35
        L3ad:
            r0.endDefaults()
            boolean r25 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r25 == 0) goto L3c1
            r14 = -1523924135(0xffffffffa52ac359, float:-1.4811336E-16)
            r45 = r1
            java.lang.String r1 = "androidx.compose.material3.BottomSheetScaffold (BottomSheetScaffold.kt:127)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r12, r13, r1)
            goto L3c3
        L3c1:
            r45 = r1
        L3c3:
            androidx.compose.material3.SheetState r1 = r2.getBottomSheetState()
            androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1 r14 = new androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$1
            r14.<init>(r15, r10)
            r15 = 54
            r46 = r1
            r1 = -459880832(0xffffffffe496c680, float:-2.225052E22)
            r25 = r13
            r13 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r13, r14, r0, r15)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$2 r13 = new androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$2
            r31 = r13
            r32 = r2
            r33 = r10
            r34 = r16
            r35 = r9
            r36 = r3
            r37 = r4
            r39 = r21
            r41 = r6
            r42 = r7
            r43 = r8
            r44 = r30
            r31.<init>(r32, r33, r34, r35, r36, r37, r39, r41, r42, r43, r44)
            r14 = 54
            r15 = 1961872927(0x74efce1f, float:1.5199458E32)
            r44 = r3
            r3 = 1
            androidx.compose.runtime.internal.ComposableLambda r13 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r15, r3, r13, r0, r14)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3 r14 = new androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$3
            r14.<init>(r11, r2)
            r15 = 54
            r47 = r4
            r4 = 88659390(0x548d5be, float:9.443213E-36)
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r4, r3, r14, r0, r15)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = -1349215175(0xffffffffaf949c39, float:-2.7032046E-10)
            java.lang.String r14 = "CC(remember):BottomSheetScaffold.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r5, r14)
            r5 = r12 & 896(0x380, float:1.256E-42)
            r5 = r5 ^ 384(0x180, float:5.38E-43)
            r14 = 256(0x100, float:3.59E-43)
            if (r5 <= r14) goto L42f
            boolean r5 = r0.changed(r2)
            if (r5 != 0) goto L435
        L42f:
            r5 = r12 & 384(0x180, float:5.38E-43)
            if (r5 != r14) goto L434
            goto L435
        L434:
            r3 = 0
        L435:
            java.lang.Object r5 = r0.rememberedValue()
            if (r3 != 0) goto L443
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r5 != r3) goto L44e
        L443:
            androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$4$1 r3 = new androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$4$1
            r3.<init>(r2)
            r5 = r3
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r0.updateRememberedValue(r5)
        L44e:
            r3 = r5
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            int r5 = r12 >> 3
            r5 = r5 & 14
            r5 = r5 | 28032(0x6d80, float:3.9281E-41)
            int r12 = r25 >> 3
            r12 = r12 & 112(0x70, float:1.57E-43)
            r5 = r5 | r12
            int r12 = r25 << 9
            r14 = 29360128(0x1c00000, float:7.052966E-38)
            r14 = r14 & r12
            r5 = r5 | r14
            r14 = 234881024(0xe000000, float:1.5777218E-30)
            r12 = r12 & r14
            r5 = r5 | r12
            r31 = r45
            r32 = r20
            r33 = r1
            r34 = r13
            r35 = r4
            r36 = r3
            r37 = r46
            r38 = r18
            r40 = r23
            r42 = r0
            r43 = r5
            m1475BottomSheetScaffoldLayout2E65NiM(r31, r32, r33, r34, r35, r36, r37, r38, r40, r42, r43)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L48b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L48b:
            r3 = r2
            r12 = r7
            r13 = r8
            r14 = r9
            r4 = r10
            r5 = r16
            r17 = r18
            r15 = r20
            r9 = r21
            r19 = r23
            r2 = r45
            r7 = r47
            r16 = r11
            r11 = r6
            r6 = r44
        L4a3:
            androidx.compose.runtime.ScopeUpdateScope r1 = r0.endRestartGroup()
            if (r1 == 0) goto L4c5
            androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$5 r25 = new androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffold$5
            r0 = r25
            r29 = r1
            r1 = r30
            r21 = r50
            r22 = r52
            r23 = r53
            r24 = r54
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9, r11, r12, r13, r14, r15, r16, r17, r19, r21, r22, r23, r24)
            r0 = r25
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r29
            r1.updateScope(r0)
        L4c5:
            return
    }

    /* renamed from: BottomSheetScaffoldLayout-2E65NiM  reason: not valid java name */
    private static final void m1475BottomSheetScaffoldLayout2E65NiM(androidx.compose.ui.Modifier r20, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r21, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, kotlin.jvm.functions.Function0<java.lang.Float> r25, androidx.compose.material3.SheetState r26, long r27, long r29, androidx.compose.runtime.Composer r31, int r32) {
            r2 = r21
            r4 = r23
            r5 = r24
            r6 = r25
            r7 = r26
            r12 = r32
            r0 = -1651214892(0xffffffff9d9475d4, float:-3.9297105E-21)
            r1 = r31
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(BottomSheetScaffoldLayout)P(4,8!2,7,5,6,2:c#ui.graphics.Color,3:c#ui.graphics.Color)359@16300L255,370@16635L1950,355@16183L2402:BottomSheetScaffold.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r12 & 6
            if (r3 != 0) goto L2b
            r3 = r20
            boolean r10 = r1.changed(r3)
            if (r10 == 0) goto L28
            r10 = 4
            goto L29
        L28:
            r10 = 2
        L29:
            r10 = r10 | r12
            goto L2e
        L2b:
            r3 = r20
            r10 = r12
        L2e:
            r11 = r12 & 48
            if (r11 != 0) goto L3e
            boolean r11 = r1.changedInstance(r2)
            if (r11 == 0) goto L3b
            r11 = 32
            goto L3d
        L3b:
            r11 = 16
        L3d:
            r10 = r10 | r11
        L3e:
            r11 = r12 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L51
            r11 = r22
            boolean r13 = r1.changedInstance(r11)
            if (r13 == 0) goto L4d
            r13 = 256(0x100, float:3.59E-43)
            goto L4f
        L4d:
            r13 = 128(0x80, float:1.8E-43)
        L4f:
            r10 = r10 | r13
            goto L53
        L51:
            r11 = r22
        L53:
            r13 = r12 & 3072(0xc00, float:4.305E-42)
            if (r13 != 0) goto L63
            boolean r13 = r1.changedInstance(r4)
            if (r13 == 0) goto L60
            r13 = 2048(0x800, float:2.87E-42)
            goto L62
        L60:
            r13 = 1024(0x400, float:1.435E-42)
        L62:
            r10 = r10 | r13
        L63:
            r13 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L73
            boolean r13 = r1.changedInstance(r5)
            if (r13 == 0) goto L70
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L72
        L70:
            r13 = 8192(0x2000, float:1.148E-41)
        L72:
            r10 = r10 | r13
        L73:
            r13 = 196608(0x30000, float:2.75506E-40)
            r13 = r13 & r12
            r15 = 131072(0x20000, float:1.83671E-40)
            if (r13 != 0) goto L85
            boolean r13 = r1.changedInstance(r6)
            if (r13 == 0) goto L82
            r13 = r15
            goto L84
        L82:
            r13 = 65536(0x10000, float:9.1835E-41)
        L84:
            r10 = r10 | r13
        L85:
            r13 = 1572864(0x180000, float:2.204052E-39)
            r13 = r13 & r12
            if (r13 != 0) goto L96
            boolean r13 = r1.changed(r7)
            if (r13 == 0) goto L93
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto L95
        L93:
            r13 = 524288(0x80000, float:7.34684E-40)
        L95:
            r10 = r10 | r13
        L96:
            r13 = 12582912(0xc00000, float:1.7632415E-38)
            r13 = r13 & r12
            r8 = r27
            if (r13 != 0) goto La9
            boolean r13 = r1.changed(r8)
            if (r13 == 0) goto La6
            r13 = 8388608(0x800000, float:1.1754944E-38)
            goto La8
        La6:
            r13 = 4194304(0x400000, float:5.877472E-39)
        La8:
            r10 = r10 | r13
        La9:
            r13 = 100663296(0x6000000, float:2.4074124E-35)
            r13 = r13 & r12
            r11 = r29
            if (r13 != 0) goto Lbc
            boolean r13 = r1.changed(r11)
            if (r13 == 0) goto Lb9
            r13 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lbb
        Lb9:
            r13 = 33554432(0x2000000, float:9.403955E-38)
        Lbb:
            r10 = r10 | r13
        Lbc:
            r13 = 38347923(0x2492493, float:1.4777644E-37)
            r13 = r13 & r10
            r14 = 38347922(0x2492492, float:1.4777643E-37)
            if (r13 != r14) goto Ld1
            boolean r13 = r1.getSkipping()
            if (r13 != 0) goto Lcc
            goto Ld1
        Lcc:
            r1.skipToGroupEnd()
            goto L229
        Ld1:
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto Ldd
            r13 = -1
            java.lang.String r14 = "androidx.compose.material3.BottomSheetScaffoldLayout (BottomSheetScaffold.kt:354)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r13, r14)
        Ldd:
            r0 = 4
            kotlin.jvm.functions.Function2[] r0 = new kotlin.jvm.functions.Function2[r0]
            if (r2 != 0) goto Le9
            androidx.compose.material3.ComposableSingletons$BottomSheetScaffoldKt r13 = androidx.compose.material3.ComposableSingletons$BottomSheetScaffoldKt.INSTANCE
            kotlin.jvm.functions.Function2 r13 = r13.m1639getLambda3$material3_release()
            goto Lea
        Le9:
            r13 = r2
        Lea:
            r14 = 0
            r0[r14] = r13
            androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1 r13 = new androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1
            r31 = r13
            r2 = 1048576(0x100000, float:1.469368E-39)
            r14 = r20
            r15 = r27
            r17 = r29
            r19 = r22
            r13.<init>(r14, r15, r17, r19)
            r13 = 54
            r14 = 398963586(0x17c7b382, float:1.2905388E-24)
            r15 = 1
            r2 = r31
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r14, r15, r2, r1, r13)
            r0[r15] = r2
            r2 = 2
            r0[r2] = r4
            r2 = 3
            r0[r2] = r5
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            r2 = 1221133327(0x48c9040f, float:411680.47)
            java.lang.String r13 = "CC(remember):BottomSheetScaffold.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r2, r13)
            r2 = 3670016(0x380000, float:5.142788E-39)
            r2 = r2 & r10
            r13 = 1048576(0x100000, float:1.469368E-39)
            if (r2 != r13) goto L127
            r14 = r15
            goto L128
        L127:
            r14 = 0
        L128:
            r2 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r10
            r10 = 131072(0x20000, float:1.83671E-40)
            if (r2 != r10) goto L130
            goto L131
        L130:
            r15 = 0
        L131:
            r2 = r14 | r15
            java.lang.Object r10 = r1.rememberedValue()
            if (r2 != 0) goto L141
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r10 != r2) goto L14c
        L141:
            androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$2$1 r2 = new androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$2$1
            r2.<init>(r7, r6)
            r10 = r2
            androidx.compose.ui.layout.MultiContentMeasurePolicy r10 = (androidx.compose.ui.layout.MultiContentMeasurePolicy) r10
            r1.updateRememberedValue(r10)
        L14c:
            androidx.compose.ui.layout.MultiContentMeasurePolicy r10 = (androidx.compose.ui.layout.MultiContentMeasurePolicy) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r2 = 1399185516(0x5365e06c, float:9.873127E11)
            java.lang.String r13 = "CC(Layout)P(!1,2)173@6976L62,170@6862L182:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r2, r13)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            kotlin.jvm.functions.Function2 r0 = androidx.compose.ui.layout.LayoutKt.combineAsVirtualLayouts(r0)
            r13 = -290761997(0xffffffffeeab52f3, float:-2.6511108E28)
            java.lang.String r14 = "CC(remember):Layout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r13, r14)
            boolean r13 = r1.changed(r10)
            java.lang.Object r14 = r1.rememberedValue()
            if (r13 != 0) goto L17b
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r14 != r13) goto L182
        L17b:
            androidx.compose.ui.layout.MeasurePolicy r14 = androidx.compose.ui.layout.MultiContentMeasurePolicyKt.createMeasurePolicy(r10)
            r1.updateRememberedValue(r14)
        L182:
            androidx.compose.ui.layout.MeasurePolicy r14 = (androidx.compose.ui.layout.MeasurePolicy) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r10 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r13 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r10, r13)
            r10 = 0
            int r13 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r1, r10)
            androidx.compose.runtime.CompositionLocalMap r10 = r1.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r1, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r15 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r15 = r15.getConstructor()
            r3 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r4 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r4)
            androidx.compose.runtime.Applier r3 = r1.getApplier()
            boolean r3 = r3 instanceof androidx.compose.runtime.Applier
            if (r3 != 0) goto L1b5
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1b5:
            r1.startReusableNode()
            boolean r3 = r1.getInserting()
            if (r3 == 0) goto L1c2
            r1.createNode(r15)
            goto L1c5
        L1c2:
            r1.useNode()
        L1c5:
            androidx.compose.runtime.Composer r3 = androidx.compose.runtime.Updater.m3333constructorimpl(r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r14, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r10, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetCompositeKeyHash()
            boolean r10 = r3.getInserting()
            if (r10 != 0) goto L1f5
            java.lang.Object r10 = r3.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r13)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r14)
            if (r10 != 0) goto L203
        L1f5:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r13)
            r3.updateRememberedValue(r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r13)
            r3.apply(r10, r4)
        L203:
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r2, r4)
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.invoke(r1, r2)
            r1.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L229
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L229:
            androidx.compose.runtime.ScopeUpdateScope r13 = r1.endRestartGroup()
            if (r13 == 0) goto L24e
            androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$3 r14 = new androidx.compose.material3.BottomSheetScaffoldKt$BottomSheetScaffoldLayout$3
            r0 = r14
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r25
            r7 = r26
            r8 = r27
            r10 = r29
            r12 = r32
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r10, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L24e:
            return
    }

    /* renamed from: StandardBottomSheet-w7I5h1o  reason: not valid java name */
    private static final void m1476StandardBottomSheetw7I5h1o(androidx.compose.material3.SheetState r23, float r24, float r25, boolean r26, androidx.compose.ui.graphics.Shape r27, long r28, long r30, float r32, float r33, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r34, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.Composer r36, int r37, int r38) {
            r6 = r23
            r7 = r24
            r8 = r25
            r5 = r26
            r4 = r37
            r0 = 721467526(0x2b00b886, float:4.5730813E-13)
            r1 = r36
            androidx.compose.runtime.Composer r3 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(StandardBottomSheet)P(9,4:c#ui.unit.Dp,7:c#ui.unit.Dp,8,6,0:c#ui.graphics.Color,2:c#ui.graphics.Color,10:c#ui.unit.Dp,5:c#ui.unit.Dp,3)225@10249L24,*227@10358L7,248@11164L1938,294@13493L2297,242@10889L4901:BottomSheetScaffold.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r1)
            r1 = r4 & 6
            if (r1 != 0) goto L27
            boolean r1 = r3.changed(r6)
            if (r1 == 0) goto L24
            r1 = 4
            goto L25
        L24:
            r1 = 2
        L25:
            r1 = r1 | r4
            goto L28
        L27:
            r1 = r4
        L28:
            r10 = r4 & 48
            if (r10 != 0) goto L38
            boolean r10 = r3.changed(r7)
            if (r10 == 0) goto L35
            r10 = 32
            goto L37
        L35:
            r10 = 16
        L37:
            r1 = r1 | r10
        L38:
            r10 = r4 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L48
            boolean r10 = r3.changed(r8)
            if (r10 == 0) goto L45
            r10 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r10 = 128(0x80, float:1.8E-43)
        L47:
            r1 = r1 | r10
        L48:
            r10 = r4 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L58
            boolean r10 = r3.changed(r5)
            if (r10 == 0) goto L55
            r10 = 2048(0x800, float:2.87E-42)
            goto L57
        L55:
            r10 = 1024(0x400, float:1.435E-42)
        L57:
            r1 = r1 | r10
        L58:
            r10 = r4 & 24576(0x6000, float:3.4438E-41)
            r15 = r27
            if (r10 != 0) goto L6a
            boolean r10 = r3.changed(r15)
            if (r10 == 0) goto L67
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L69
        L67:
            r10 = 8192(0x2000, float:1.148E-41)
        L69:
            r1 = r1 | r10
        L6a:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r4
            r13 = r28
            if (r10 != 0) goto L7d
            boolean r10 = r3.changed(r13)
            if (r10 == 0) goto L7a
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L7c
        L7a:
            r10 = 65536(0x10000, float:9.1835E-41)
        L7c:
            r1 = r1 | r10
        L7d:
            r10 = 1572864(0x180000, float:2.204052E-39)
            r10 = r10 & r4
            r11 = r30
            if (r10 != 0) goto L90
            boolean r10 = r3.changed(r11)
            if (r10 == 0) goto L8d
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto L8f
        L8d:
            r10 = 524288(0x80000, float:7.34684E-40)
        L8f:
            r1 = r1 | r10
        L90:
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            r10 = r4 & r17
            if (r10 != 0) goto La6
            r10 = r32
            boolean r16 = r3.changed(r10)
            if (r16 == 0) goto La1
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto La3
        La1:
            r16 = 4194304(0x400000, float:5.877472E-39)
        La3:
            r1 = r1 | r16
            goto La8
        La6:
            r10 = r32
        La8:
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            r16 = r4 & r16
            r15 = r33
            if (r16 != 0) goto Lbd
            boolean r16 = r3.changed(r15)
            if (r16 == 0) goto Lb9
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lbb
        Lb9:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lbb:
            r1 = r1 | r16
        Lbd:
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r16 = r4 & r16
            r15 = r34
            if (r16 != 0) goto Ld2
            boolean r16 = r3.changedInstance(r15)
            if (r16 == 0) goto Lce
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld0
        Lce:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        Ld0:
            r1 = r1 | r16
        Ld2:
            r16 = r38 & 6
            r15 = r35
            if (r16 != 0) goto Le8
            boolean r16 = r3.changedInstance(r15)
            if (r16 == 0) goto Le1
            r16 = 4
            goto Le3
        Le1:
            r16 = 2
        Le3:
            r16 = r38 | r16
            r2 = r16
            goto Lea
        Le8:
            r2 = r38
        Lea:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r1 & r16
            r9 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r9) goto L106
            r0 = r2 & 3
            r9 = 2
            if (r0 != r9) goto L106
            boolean r0 = r3.getSkipping()
            if (r0 != 0) goto L100
            goto L106
        L100:
            r3.skipToGroupEnd()
            r0 = r3
            goto L273
        L106:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L114
            java.lang.String r0 = "androidx.compose.material3.StandardBottomSheet (BottomSheetScaffold.kt:224)"
            r9 = 721467526(0x2b00b886, float:4.5730813E-13)
            androidx.compose.runtime.ComposerKt.traceEventStart(r9, r1, r2, r0)
        L114:
            r0 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r2 = "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            r0 = -954363344(0xffffffffc71d9230, float:-40338.188)
            java.lang.String r2 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            java.lang.Object r0 = r3.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto L141
            kotlin.coroutines.EmptyCoroutineContext r0 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            kotlinx.coroutines.CoroutineScope r0 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r0, r3)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r2 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r2.<init>(r0)
            r3.updateRememberedValue(r2)
            r0 = r2
        L141:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r0 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            kotlinx.coroutines.CoroutineScope r2 = r0.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            androidx.compose.runtime.ProvidableCompositionLocal r9 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r9 = (androidx.compose.runtime.CompositionLocal) r9
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r10 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r4, r10)
            java.lang.Object r4 = r3.consume(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.ui.unit.Density r4 = (androidx.compose.ui.unit.Density) r4
            float r4 = r4.mo373toPx0680j_4(r7)
            r9 = -1831611516(0xffffffff92d3d384, float:-1.3368115E-27)
            r3.startReplaceGroup(r9)
            java.lang.String r9 = "231@10496L326"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r9)
            java.lang.String r9 = "CC(remember):BottomSheetScaffold.kt#9igjgp"
            if (r5 == 0) goto L1b5
            androidx.compose.ui.Modifier$Companion r18 = androidx.compose.ui.Modifier.Companion
            r10 = r18
            androidx.compose.ui.Modifier r10 = (androidx.compose.ui.Modifier) r10
            androidx.compose.material3.internal.AnchoredDraggableState r5 = r23.getAnchoredDraggableState$material3_release()
            r11 = -1831609222(0xffffffff92d3dc7a, float:-1.3370324E-27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r11, r9)
            boolean r5 = r3.changed(r5)
            java.lang.Object r11 = r3.rememberedValue()
            if (r5 != 0) goto L19b
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r11 != r5) goto L1a9
        L19b:
            androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$nestedScroll$1$1 r5 = new androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$nestedScroll$1$1
            r5.<init>(r2, r6)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r11 = androidx.compose.material3.SheetDefaultsKt.ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(r6, r0, r5)
            r3.updateRememberedValue(r11)
        L1a9:
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r11 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r5 = 0
            r12 = 2
            androidx.compose.ui.Modifier r10 = androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt.nestedScroll$default(r10, r11, r5, r12, r5)
            goto L1ba
        L1b5:
            r5 = 0
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r10 = (androidx.compose.ui.Modifier) r10
        L1ba:
            r3.endReplaceGroup()
            androidx.compose.ui.Modifier$Companion r11 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
            r12 = 0
            r15 = 1
            androidx.compose.ui.Modifier r11 = androidx.compose.foundation.layout.SizeKt.m733widthInVpY3zN4$default(r11, r12, r8, r15, r5)
            androidx.compose.ui.Modifier r11 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r11, r12, r15, r5)
            r15 = 2
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.SizeKt.m717requiredHeightInVpY3zN4$default(r11, r7, r12, r15, r5)
            androidx.compose.ui.Modifier r5 = r5.then(r10)
            androidx.compose.material3.internal.AnchoredDraggableState r10 = r23.getAnchoredDraggableState$material3_release()
            r11 = -1831586234(0xffffffff92d43646, float:-1.339246E-27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r11, r9)
            r9 = r1 & 14
            r11 = 4
            if (r9 != r11) goto L1e5
            r9 = 1
            goto L1e6
        L1e5:
            r9 = 0
        L1e6:
            boolean r11 = r3.changed(r4)
            r9 = r9 | r11
            java.lang.Object r11 = r3.rememberedValue()
            if (r9 != 0) goto L1f9
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r11 != r9) goto L204
        L1f9:
            androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$1$1 r9 = new androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$1$1
            r9.<init>(r6, r4)
            r11 = r9
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r3.updateRememberedValue(r11)
        L204:
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.ui.Modifier r9 = androidx.compose.material3.internal.AnchoredDraggableKt.draggableAnchors(r5, r10, r0, r11)
            androidx.compose.material3.internal.AnchoredDraggableState r10 = r23.getAnchoredDraggableState$material3_release()
            r15 = 24
            r16 = 0
            r4 = 0
            r5 = 0
            r11 = r0
            r12 = r26
            r13 = r4
            r14 = r5
            r5 = 1
            androidx.compose.ui.Modifier r9 = androidx.compose.material3.internal.AnchoredDraggableKt.anchoredDraggable$default(r9, r10, r11, r12, r13, r14, r15, r16)
            androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$2 r10 = new androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$2
            r0 = r10
            r11 = r1
            r1 = r34
            r4 = r2
            r2 = r23
            r15 = r3
            r3 = r26
            r12 = r5
            r5 = r35
            r0.<init>(r1, r2, r3, r4, r5)
            r0 = 54
            r1 = 390720907(0x1749ed8b, float:6.5246424E-25)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r12, r10, r15, r0)
            r18 = r0
            kotlin.jvm.functions.Function2 r18 = (kotlin.jvm.functions.Function2) r18
            int r0 = r11 >> 9
            r1 = r0 & 112(0x70, float:1.57E-43)
            r1 = r1 | r17
            r2 = r0 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            r2 = r0 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r2
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r20 = r1 | r0
            r21 = 64
            r17 = 0
            r10 = r27
            r11 = r28
            r13 = r30
            r0 = r15
            r15 = r32
            r16 = r33
            r19 = r0
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r9, r10, r11, r13, r15, r16, r17, r18, r19, r20, r21)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L273
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L273:
            androidx.compose.runtime.ScopeUpdateScope r15 = r0.endRestartGroup()
            if (r15 == 0) goto L2a5
            androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$3 r16 = new androidx.compose.material3.BottomSheetScaffoldKt$StandardBottomSheet$3
            r0 = r16
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r8 = r30
            r10 = r32
            r11 = r33
            r12 = r34
            r13 = r35
            r14 = r37
            r22 = r15
            r15 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10, r11, r12, r13, r14, r15)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r22
            r1.updateScope(r0)
        L2a5:
            return
    }

    /* renamed from: access$BottomSheetScaffoldLayout-2E65NiM  reason: not valid java name */
    public static final /* synthetic */ void m1477access$BottomSheetScaffoldLayout2E65NiM(androidx.compose.ui.Modifier r0, kotlin.jvm.functions.Function2 r1, kotlin.jvm.functions.Function2 r2, kotlin.jvm.functions.Function2 r3, kotlin.jvm.functions.Function2 r4, kotlin.jvm.functions.Function0 r5, androidx.compose.material3.SheetState r6, long r7, long r9, androidx.compose.runtime.Composer r11, int r12) {
            m1475BottomSheetScaffoldLayout2E65NiM(r0, r1, r2, r3, r4, r5, r6, r7, r9, r11, r12)
            return
    }

    /* renamed from: access$StandardBottomSheet-w7I5h1o  reason: not valid java name */
    public static final /* synthetic */ void m1478access$StandardBottomSheetw7I5h1o(androidx.compose.material3.SheetState r0, float r1, float r2, boolean r3, androidx.compose.ui.graphics.Shape r4, long r5, long r7, float r9, float r10, kotlin.jvm.functions.Function2 r11, kotlin.jvm.functions.Function3 r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            m1476StandardBottomSheetw7I5h1o(r0, r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15)
            return
    }

    public static final androidx.compose.material3.BottomSheetScaffoldState rememberBottomSheetScaffoldState(androidx.compose.material3.SheetState r8, androidx.compose.material3.SnackbarHostState r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            java.lang.String r0 = "C(rememberBottomSheetScaffoldState)178@8695L34,179@8774L32,181@8848L196:BottomSheetScaffold.kt#uh7d8r"
            r1 = -1474606134(0xffffffffa81b4bca, float:-8.6206626E-15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r0)
            r0 = r12 & 1
            if (r0 == 0) goto L16
            r6 = 0
            r7 = 7
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = r10
            androidx.compose.material3.SheetState r8 = rememberStandardBottomSheetState(r2, r3, r4, r5, r6, r7)
        L16:
            r12 = r12 & 2
            java.lang.String r0 = "CC(remember):BottomSheetScaffold.kt#9igjgp"
            if (r12 == 0) goto L3b
            r9 = -787714761(0xffffffffd10c6d37, float:-3.7695484E10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r9, r0)
            java.lang.Object r9 = r10.rememberedValue()
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r9 != r12) goto L36
            androidx.compose.material3.SnackbarHostState r9 = new androidx.compose.material3.SnackbarHostState
            r9.<init>()
            r10.updateRememberedValue(r9)
        L36:
            androidx.compose.material3.SnackbarHostState r9 = (androidx.compose.material3.SnackbarHostState) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
        L3b:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L47
            r12 = -1
            java.lang.String r2 = "androidx.compose.material3.rememberBottomSheetScaffoldState (BottomSheetScaffold.kt:180)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r11, r12, r2)
        L47:
            r12 = -787712229(0xffffffffd10c771b, float:-3.7705855E10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r12, r0)
            r12 = r11 & 14
            r12 = r12 ^ 6
            r0 = 0
            r1 = 4
            r2 = 1
            if (r12 <= r1) goto L5c
            boolean r12 = r10.changed(r8)
            if (r12 != 0) goto L60
        L5c:
            r12 = r11 & 6
            if (r12 != r1) goto L62
        L60:
            r12 = r2
            goto L63
        L62:
            r12 = r0
        L63:
            r1 = r11 & 112(0x70, float:1.57E-43)
            r1 = r1 ^ 48
            r3 = 32
            if (r1 <= r3) goto L71
            boolean r1 = r10.changed(r9)
            if (r1 != 0) goto L75
        L71:
            r11 = r11 & 48
            if (r11 != r3) goto L76
        L75:
            r0 = r2
        L76:
            r11 = r12 | r0
            java.lang.Object r12 = r10.rememberedValue()
            if (r11 != 0) goto L86
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto L8e
        L86:
            androidx.compose.material3.BottomSheetScaffoldState r12 = new androidx.compose.material3.BottomSheetScaffoldState
            r12.<init>(r8, r9)
            r10.updateRememberedValue(r12)
        L8e:
            androidx.compose.material3.BottomSheetScaffoldState r12 = (androidx.compose.material3.BottomSheetScaffoldState) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L9c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9c:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            return r12
    }

    public static final androidx.compose.material3.SheetState rememberStandardBottomSheetState(androidx.compose.material3.SheetValue r9, kotlin.jvm.functions.Function1<? super androidx.compose.material3.SheetValue, java.lang.Boolean> r10, boolean r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            java.lang.String r0 = "C(rememberStandardBottomSheetState)P(1)204@9680L154:BottomSheetScaffold.kt#uh7d8r"
            r1 = 678511581(0x287143dd, float:1.3392903E-14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r0)
            r0 = r14 & 1
            if (r0 == 0) goto Le
            androidx.compose.material3.SheetValue r9 = androidx.compose.material3.SheetValue.PartiallyExpanded
        Le:
            r4 = r9
            r9 = r14 & 2
            if (r9 == 0) goto L18
            androidx.compose.material3.BottomSheetScaffoldKt$rememberStandardBottomSheetState$1 r9 = androidx.compose.material3.BottomSheetScaffoldKt$rememberStandardBottomSheetState$1.INSTANCE
            r10 = r9
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
        L18:
            r3 = r10
            r9 = r14 & 4
            if (r9 == 0) goto L1e
            r11 = 1
        L1e:
            r5 = r11
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L2b
            r9 = -1
            java.lang.String r10 = "androidx.compose.material3.rememberStandardBottomSheetState (BottomSheetScaffold.kt:204)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r13, r9, r10)
        L2b:
            r9 = r13 & 112(0x70, float:1.57E-43)
            int r10 = r13 << 6
            r10 = r10 & 896(0x380, float:1.256E-42)
            r9 = r9 | r10
            int r10 = r13 << 3
            r10 = r10 & 7168(0x1c00, float:1.0045E-41)
            r7 = r9 | r10
            r8 = 1
            r2 = 0
            r6 = r12
            androidx.compose.material3.SheetState r9 = androidx.compose.material3.SheetDefaultsKt.rememberSheetState(r2, r3, r4, r5, r6, r7, r8)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L48
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L48:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r9
    }
}
