package androidx.compose.material3;
/* compiled from: AndroidAlertDialog.android.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aß\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, d2 = {"AlertDialog", "", "onDismissRequest", "Lkotlin/Function0;", "confirmButton", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "dismissButton", "icon", "title", "text", "shape", "Landroidx/compose/ui/graphics/Shape;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "iconContentColor", "titleContentColor", "textContentColor", "tonalElevation", "Landroidx/compose/ui/unit/Dp;", "properties", "Landroidx/compose/ui/window/DialogProperties;", "AlertDialog-Oix01E0", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;JJJJFLandroidx/compose/ui/window/DialogProperties;Landroidx/compose/runtime/Composer;III)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidAlertDialog_androidKt {
    /* renamed from: AlertDialog-Oix01E0  reason: not valid java name */
    public static final void m1440AlertDialogOix01E0(kotlin.jvm.functions.Function0<kotlin.Unit> r46, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r47, androidx.compose.ui.Modifier r48, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r49, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r50, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r51, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r52, androidx.compose.ui.graphics.Shape r53, long r54, long r56, long r58, long r60, float r62, androidx.compose.ui.window.DialogProperties r63, androidx.compose.runtime.Composer r64, int r65, int r66, int r67) {
            r15 = r65
            r13 = r66
            r14 = r67
            r0 = -2081346864(0xffffffff83f12ad0, float:-1.4174536E-36)
            r1 = r64
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(AlertDialog)P(6!1,5,2,3,11,9,8,1:c#ui.graphics.Color,4:c#ui.graphics.Color,12:c#ui.graphics.Color,10:c#ui.graphics.Color,13:c#ui.unit.Dp)62@4918L5,62@4973L14,62@5039L16,62@5108L17,62@5177L16,46@1648L513:AndroidAlertDialog.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r14 & 1
            if (r2 == 0) goto L1e
            r2 = r15 | 6
            r5 = r2
            r2 = r46
            goto L32
        L1e:
            r2 = r15 & 6
            if (r2 != 0) goto L2f
            r2 = r46
            boolean r5 = r1.changedInstance(r2)
            if (r5 == 0) goto L2c
            r5 = 4
            goto L2d
        L2c:
            r5 = 2
        L2d:
            r5 = r5 | r15
            goto L32
        L2f:
            r2 = r46
            r5 = r15
        L32:
            r6 = r14 & 2
            if (r6 == 0) goto L39
            r5 = r5 | 48
            goto L4c
        L39:
            r6 = r15 & 48
            if (r6 != 0) goto L4c
            r6 = r47
            boolean r9 = r1.changedInstance(r6)
            if (r9 == 0) goto L48
            r9 = 32
            goto L4a
        L48:
            r9 = 16
        L4a:
            r5 = r5 | r9
            goto L4e
        L4c:
            r6 = r47
        L4e:
            r9 = r14 & 4
            if (r9 == 0) goto L55
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L69
        L55:
            r12 = r15 & 384(0x180, float:5.38E-43)
            if (r12 != 0) goto L69
            r12 = r48
            boolean r16 = r1.changed(r12)
            if (r16 == 0) goto L64
            r16 = 256(0x100, float:3.59E-43)
            goto L66
        L64:
            r16 = 128(0x80, float:1.8E-43)
        L66:
            r5 = r5 | r16
            goto L6b
        L69:
            r12 = r48
        L6b:
            r16 = r14 & 8
            r17 = 2048(0x800, float:2.87E-42)
            r18 = 1024(0x400, float:1.435E-42)
            if (r16 == 0) goto L76
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            goto L8a
        L76:
            r3 = r15 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L8a
            r3 = r49
            boolean r19 = r1.changedInstance(r3)
            if (r19 == 0) goto L85
            r19 = r17
            goto L87
        L85:
            r19 = r18
        L87:
            r5 = r5 | r19
            goto L8c
        L8a:
            r3 = r49
        L8c:
            r19 = r14 & 16
            if (r19 == 0) goto L93
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            goto La7
        L93:
            r4 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto La7
            r4 = r50
            boolean r21 = r1.changedInstance(r4)
            if (r21 == 0) goto La2
            r21 = 16384(0x4000, float:2.2959E-41)
            goto La4
        La2:
            r21 = 8192(0x2000, float:1.148E-41)
        La4:
            r5 = r5 | r21
            goto La9
        La7:
            r4 = r50
        La9:
            r21 = r14 & 32
            r22 = 196608(0x30000, float:2.75506E-40)
            if (r21 == 0) goto Lb4
            r5 = r5 | r22
            r7 = r51
            goto Lc7
        Lb4:
            r22 = r15 & r22
            r7 = r51
            if (r22 != 0) goto Lc7
            boolean r23 = r1.changedInstance(r7)
            if (r23 == 0) goto Lc3
            r23 = 131072(0x20000, float:1.83671E-40)
            goto Lc5
        Lc3:
            r23 = 65536(0x10000, float:9.1835E-41)
        Lc5:
            r5 = r5 | r23
        Lc7:
            r23 = r14 & 64
            r24 = 1572864(0x180000, float:2.204052E-39)
            if (r23 == 0) goto Ld2
            r5 = r5 | r24
            r8 = r52
            goto Le5
        Ld2:
            r24 = r15 & r24
            r8 = r52
            if (r24 != 0) goto Le5
            boolean r25 = r1.changedInstance(r8)
            if (r25 == 0) goto Le1
            r25 = 1048576(0x100000, float:1.469368E-39)
            goto Le3
        Le1:
            r25 = 524288(0x80000, float:7.34684E-40)
        Le3:
            r5 = r5 | r25
        Le5:
            r25 = 12582912(0xc00000, float:1.7632415E-38)
            r25 = r15 & r25
            if (r25 != 0) goto L101
            r10 = r14 & 128(0x80, float:1.8E-43)
            if (r10 != 0) goto Lfa
            r10 = r53
            boolean r26 = r1.changed(r10)
            if (r26 == 0) goto Lfc
            r26 = 8388608(0x800000, float:1.1754944E-38)
            goto Lfe
        Lfa:
            r10 = r53
        Lfc:
            r26 = 4194304(0x400000, float:5.877472E-39)
        Lfe:
            r5 = r5 | r26
            goto L103
        L101:
            r10 = r53
        L103:
            r26 = 100663296(0x6000000, float:2.4074124E-35)
            r26 = r15 & r26
            if (r26 != 0) goto L11c
            r11 = r14 & 256(0x100, float:3.59E-43)
            r2 = r54
            if (r11 != 0) goto L118
            boolean r11 = r1.changed(r2)
            if (r11 == 0) goto L118
            r11 = 67108864(0x4000000, float:1.5046328E-36)
            goto L11a
        L118:
            r11 = 33554432(0x2000000, float:9.403955E-38)
        L11a:
            r5 = r5 | r11
            goto L11e
        L11c:
            r2 = r54
        L11e:
            r11 = 805306368(0x30000000, float:4.656613E-10)
            r11 = r11 & r15
            if (r11 != 0) goto L136
            r11 = r14 & 512(0x200, float:7.17E-43)
            r2 = r56
            if (r11 != 0) goto L132
            boolean r11 = r1.changed(r2)
            if (r11 == 0) goto L132
            r11 = 536870912(0x20000000, float:1.0842022E-19)
            goto L134
        L132:
            r11 = 268435456(0x10000000, float:2.524355E-29)
        L134:
            r5 = r5 | r11
            goto L138
        L136:
            r2 = r56
        L138:
            r11 = r13 & 6
            if (r11 != 0) goto L150
            r11 = r14 & 1024(0x400, float:1.435E-42)
            r2 = r58
            if (r11 != 0) goto L14b
            boolean r11 = r1.changed(r2)
            if (r11 == 0) goto L14b
            r20 = 4
            goto L14d
        L14b:
            r20 = 2
        L14d:
            r11 = r13 | r20
            goto L153
        L150:
            r2 = r58
            r11 = r13
        L153:
            r20 = r13 & 48
            if (r20 != 0) goto L16b
            r0 = r14 & 2048(0x800, float:2.87E-42)
            r2 = r60
            if (r0 != 0) goto L166
            boolean r0 = r1.changed(r2)
            if (r0 == 0) goto L166
            r22 = 32
            goto L168
        L166:
            r22 = 16
        L168:
            r11 = r11 | r22
            goto L16d
        L16b:
            r2 = r60
        L16d:
            r0 = r14 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L174
            r11 = r11 | 384(0x180, float:5.38E-43)
            goto L188
        L174:
            r2 = r13 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L188
            r2 = r62
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L183
            r26 = 256(0x100, float:3.59E-43)
            goto L185
        L183:
            r26 = 128(0x80, float:1.8E-43)
        L185:
            r11 = r11 | r26
            goto L18a
        L188:
            r2 = r62
        L18a:
            r3 = r14 & 8192(0x2000, float:1.148E-41)
            if (r3 == 0) goto L191
            r11 = r11 | 3072(0xc00, float:4.305E-42)
            goto L1a3
        L191:
            r2 = r13 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L1a3
            r2 = r63
            boolean r22 = r1.changed(r2)
            if (r22 == 0) goto L19e
            goto L1a0
        L19e:
            r17 = r18
        L1a0:
            r11 = r11 | r17
            goto L1a5
        L1a3:
            r2 = r63
        L1a5:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r2 = r5 & r17
            r4 = 306783378(0x12492492, float:6.3469493E-28)
            if (r2 != r4) goto L1d5
            r2 = r11 & 1171(0x493, float:1.641E-42)
            r4 = 1170(0x492, float:1.64E-42)
            if (r2 != r4) goto L1d5
            boolean r2 = r1.getSkipping()
            if (r2 != 0) goto L1bc
            goto L1d5
        L1bc:
            r1.skipToGroupEnd()
            r4 = r49
            r5 = r50
            r13 = r58
            r41 = r60
            r17 = r62
            r18 = r63
            r6 = r7
            r7 = r8
            r8 = r10
            r3 = r12
            r9 = r54
            r11 = r56
            goto L318
        L1d5:
            r1.startDefaults()
            r2 = r15 & 1
            r4 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r17 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            if (r2 == 0) goto L220
            boolean r2 = r1.getDefaultsInvalid()
            if (r2 == 0) goto L1e9
            goto L220
        L1e9:
            r1.skipToGroupEnd()
            r0 = r14 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L1f2
            r5 = r5 & r17
        L1f2:
            r0 = r14 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L1f7
            r5 = r5 & r4
        L1f7:
            r0 = r14 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L1ff
            r0 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r5 = r5 & r0
        L1ff:
            r0 = r14 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L205
            r11 = r11 & (-15)
        L205:
            r0 = r14 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L20b
            r11 = r11 & (-113(0xffffffffffffff8f, float:NaN))
        L20b:
            r9 = r49
            r0 = r50
            r3 = r54
            r37 = r56
            r39 = r58
            r41 = r60
            r2 = r8
            r6 = r11
            r8 = r63
            r11 = r5
            r5 = r62
            goto L2c2
        L220:
            if (r9 == 0) goto L227
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r12 = r2
        L227:
            r2 = 0
            if (r16 == 0) goto L22c
            r9 = r2
            goto L22e
        L22c:
            r9 = r49
        L22e:
            if (r19 == 0) goto L233
            r16 = r2
            goto L235
        L233:
            r16 = r50
        L235:
            if (r21 == 0) goto L238
            r7 = r2
        L238:
            if (r23 == 0) goto L23b
            goto L23c
        L23b:
            r2 = r8
        L23c:
            r8 = r14 & 128(0x80, float:1.8E-43)
            r4 = 6
            if (r8 == 0) goto L24a
            androidx.compose.material3.AlertDialogDefaults r8 = androidx.compose.material3.AlertDialogDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r8 = r8.getShape(r1, r4)
            r5 = r5 & r17
            r10 = r8
        L24a:
            r8 = r14 & 256(0x100, float:3.59E-43)
            if (r8 == 0) goto L259
            androidx.compose.material3.AlertDialogDefaults r8 = androidx.compose.material3.AlertDialogDefaults.INSTANCE
            long r17 = r8.getContainerColor(r1, r4)
            r8 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r5 = r5 & r8
            goto L25b
        L259:
            r17 = r54
        L25b:
            r8 = r14 & 512(0x200, float:7.17E-43)
            if (r8 == 0) goto L26a
            androidx.compose.material3.AlertDialogDefaults r8 = androidx.compose.material3.AlertDialogDefaults.INSTANCE
            long r21 = r8.getIconContentColor(r1, r4)
            r8 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r5 = r5 & r8
            goto L26c
        L26a:
            r21 = r56
        L26c:
            r8 = r14 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L279
            androidx.compose.material3.AlertDialogDefaults r8 = androidx.compose.material3.AlertDialogDefaults.INSTANCE
            long r23 = r8.getTitleContentColor(r1, r4)
            r11 = r11 & (-15)
            goto L27b
        L279:
            r23 = r58
        L27b:
            r8 = r14 & 2048(0x800, float:2.87E-42)
            if (r8 == 0) goto L289
            androidx.compose.material3.AlertDialogDefaults r8 = androidx.compose.material3.AlertDialogDefaults.INSTANCE
            long r25 = r8.getTextContentColor(r1, r4)
            r4 = r11 & (-113(0xffffffffffffff8f, float:NaN))
            r11 = r4
            goto L28b
        L289:
            r25 = r60
        L28b:
            if (r0 == 0) goto L294
            androidx.compose.material3.AlertDialogDefaults r0 = androidx.compose.material3.AlertDialogDefaults.INSTANCE
            float r0 = r0.m1434getTonalElevationD9Ej5fM()
            goto L296
        L294:
            r0 = r62
        L296:
            if (r3 == 0) goto L2b3
            androidx.compose.ui.window.DialogProperties r3 = new androidx.compose.ui.window.DialogProperties
            r4 = 7
            r8 = 0
            r19 = 0
            r27 = 0
            r28 = 0
            r48 = r3
            r49 = r19
            r50 = r27
            r51 = r28
            r52 = r4
            r53 = r8
            r48.<init>(r49, r50, r51, r52, r53)
            r8 = r3
            goto L2b5
        L2b3:
            r8 = r63
        L2b5:
            r6 = r11
            r3 = r17
            r37 = r21
            r39 = r23
            r41 = r25
            r11 = r5
            r5 = r0
            r0 = r16
        L2c2:
            r1.endDefaults()
            boolean r16 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r16 == 0) goto L2d3
            java.lang.String r13 = "androidx.compose.material3.AlertDialog (AndroidAlertDialog.android.kt:46)"
            r14 = -2081346864(0xffffffff83f12ad0, float:-1.4174536E-36)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r11, r6, r13)
        L2d3:
            r13 = 2147483646(0x7ffffffe, float:NaN)
            r35 = r11 & r13
            r6 = r6 & 8190(0x1ffe, float:1.1477E-41)
            r36 = r6
            r16 = r46
            r17 = r47
            r18 = r12
            r19 = r9
            r20 = r0
            r21 = r7
            r22 = r2
            r23 = r10
            r24 = r3
            r26 = r37
            r28 = r39
            r30 = r41
            r32 = r5
            r33 = r8
            r34 = r1
            androidx.compose.material3.AlertDialogKt.m1437AlertDialogImplwrnwzgE(r16, r17, r18, r19, r20, r21, r22, r23, r24, r26, r28, r30, r32, r33, r34, r35, r36)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L306
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L306:
            r17 = r5
            r6 = r7
            r18 = r8
            r8 = r10
            r13 = r39
            r5 = r0
            r7 = r2
            r44 = r3
            r4 = r9
            r9 = r44
            r3 = r12
            r11 = r37
        L318:
            androidx.compose.runtime.ScopeUpdateScope r2 = r1.endRestartGroup()
            if (r2 == 0) goto L33c
            androidx.compose.material3.AndroidAlertDialog_androidKt$AlertDialog$1 r22 = new androidx.compose.material3.AndroidAlertDialog_androidKt$AlertDialog$1
            r0 = r22
            r1 = r46
            r43 = r2
            r2 = r47
            r15 = r41
            r19 = r65
            r20 = r66
            r21 = r67
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r13, r15, r17, r18, r19, r20, r21)
            r0 = r22
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r43
            r1.updateScope(r0)
        L33c:
            return
    }
}
