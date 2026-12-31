package androidx.compose.material3;
/* compiled from: DatePickerDialog.android.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u009a\u0001\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00012\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00070\u0017¢\u0006\u0002\b\u000b¢\u0006\u0002\b\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"DialogButtonsCrossAxisSpacing", "Landroidx/compose/ui/unit/Dp;", "F", "DialogButtonsMainAxisSpacing", "DialogButtonsPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "DatePickerDialog", "", "onDismissRequest", "Lkotlin/Function0;", "confirmButton", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "dismissButton", "shape", "Landroidx/compose/ui/graphics/Shape;", "tonalElevation", "colors", "Landroidx/compose/material3/DatePickerColors;", "properties", "Landroidx/compose/ui/window/DialogProperties;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "DatePickerDialog-GmEhDVc", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;FLandroidx/compose/material3/DatePickerColors;Landroidx/compose/ui/window/DialogProperties;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DatePickerDialog_androidKt {
    private static final float DialogButtonsCrossAxisSpacing = 0.0f;
    private static final float DialogButtonsMainAxisSpacing = 0.0f;
    private static final androidx.compose.foundation.layout.PaddingValues DialogButtonsPadding = null;

    static {
            r0 = 8
            float r0 = (float) r0
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r1 = 6
            float r1 = (float) r1
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            r5 = 3
            r6 = 0
            r1 = 0
            r2 = 0
            androidx.compose.foundation.layout.PaddingValues r1 = androidx.compose.foundation.layout.PaddingKt.m678PaddingValuesa9UjIt4$default(r1, r2, r3, r4, r5, r6)
            androidx.compose.material3.DatePickerDialog_androidKt.DialogButtonsPadding = r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.DatePickerDialog_androidKt.DialogButtonsMainAxisSpacing = r0
            r0 = 12
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.DatePickerDialog_androidKt.DialogButtonsCrossAxisSpacing = r0
            return
    }

    /* renamed from: DatePickerDialog-GmEhDVc  reason: not valid java name */
    public static final void m1704DatePickerDialogGmEhDVc(kotlin.jvm.functions.Function0<kotlin.Unit> r24, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.ui.Modifier r26, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.ui.graphics.Shape r28, float r29, androidx.compose.material3.DatePickerColors r30, androidx.compose.ui.window.DialogProperties r31, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r32, androidx.compose.runtime.Composer r33, int r34, int r35) {
            r10 = r34
            r11 = r35
            r0 = -36517340(0xfffffffffdd2ca24, float:-3.5023432E37)
            r1 = r33
            androidx.compose.runtime.Composer r8 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(DatePickerDialog)P(5,1,4,3,7,8:c#ui.unit.Dp!1,6)71@3518L5,73@3635L8,81@3937L1615,77@3787L1765:DatePickerDialog.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r1)
            r1 = r11 & 1
            if (r1 == 0) goto L1b
            r1 = r10 | 6
            r9 = r24
            goto L2d
        L1b:
            r1 = r10 & 6
            r9 = r24
            if (r1 != 0) goto L2c
            boolean r1 = r8.changedInstance(r9)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r10
            goto L2d
        L2c:
            r1 = r10
        L2d:
            r2 = r11 & 2
            if (r2 == 0) goto L36
            r1 = r1 | 48
            r7 = r25
            goto L48
        L36:
            r2 = r10 & 48
            r7 = r25
            if (r2 != 0) goto L48
            boolean r2 = r8.changedInstance(r7)
            if (r2 == 0) goto L45
            r2 = 32
            goto L47
        L45:
            r2 = 16
        L47:
            r1 = r1 | r2
        L48:
            r2 = r11 & 4
            if (r2 == 0) goto L4f
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L62
        L4f:
            r3 = r10 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L62
            r3 = r26
            boolean r4 = r8.changed(r3)
            if (r4 == 0) goto L5e
            r4 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r4 = 128(0x80, float:1.8E-43)
        L60:
            r1 = r1 | r4
            goto L64
        L62:
            r3 = r26
        L64:
            r4 = r11 & 8
            if (r4 == 0) goto L6b
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r5 = r10 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L7e
            r5 = r27
            boolean r6 = r8.changedInstance(r5)
            if (r6 == 0) goto L7a
            r6 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r6 = 1024(0x400, float:1.435E-42)
        L7c:
            r1 = r1 | r6
            goto L80
        L7e:
            r5 = r27
        L80:
            r6 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L99
            r6 = r11 & 16
            if (r6 != 0) goto L93
            r6 = r28
            boolean r12 = r8.changed(r6)
            if (r12 == 0) goto L95
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L97
        L93:
            r6 = r28
        L95:
            r12 = 8192(0x2000, float:1.148E-41)
        L97:
            r1 = r1 | r12
            goto L9b
        L99:
            r6 = r28
        L9b:
            r12 = r11 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto La3
            r1 = r1 | r13
            goto Lb5
        La3:
            r13 = r13 & r10
            if (r13 != 0) goto Lb5
            r13 = r29
            boolean r14 = r8.changed(r13)
            if (r14 == 0) goto Lb1
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb3
        Lb1:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb3:
            r1 = r1 | r14
            goto Lb7
        Lb5:
            r13 = r29
        Lb7:
            r14 = 1572864(0x180000, float:2.204052E-39)
            r14 = r14 & r10
            if (r14 != 0) goto Ld1
            r14 = r11 & 64
            if (r14 != 0) goto Lcb
            r14 = r30
            boolean r15 = r8.changed(r14)
            if (r15 == 0) goto Lcd
            r15 = 1048576(0x100000, float:1.469368E-39)
            goto Lcf
        Lcb:
            r14 = r30
        Lcd:
            r15 = 524288(0x80000, float:7.34684E-40)
        Lcf:
            r1 = r1 | r15
            goto Ld3
        Ld1:
            r14 = r30
        Ld3:
            r15 = r11 & 128(0x80, float:1.8E-43)
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            if (r15 == 0) goto Lde
            r1 = r1 | r16
            r0 = r31
            goto Lf1
        Lde:
            r16 = r10 & r16
            r0 = r31
            if (r16 != 0) goto Lf1
            boolean r17 = r8.changed(r0)
            if (r17 == 0) goto Led
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lef
        Led:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lef:
            r1 = r1 | r17
        Lf1:
            r0 = r11 & 256(0x100, float:3.59E-43)
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto Lfa
            r1 = r1 | r17
            goto L10e
        Lfa:
            r0 = r10 & r17
            if (r0 != 0) goto L10e
            r0 = r32
            boolean r17 = r8.changedInstance(r0)
            if (r17 == 0) goto L109
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10b
        L109:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        L10b:
            r1 = r1 | r17
            goto L110
        L10e:
            r0 = r32
        L110:
            r17 = 38347923(0x2492493, float:1.4777644E-37)
            r0 = r1 & r17
            r3 = 38347922(0x2492492, float:1.4777643E-37)
            if (r0 != r3) goto L12e
            boolean r0 = r8.getSkipping()
            if (r0 != 0) goto L121
            goto L12e
        L121:
            r8.skipToGroupEnd()
            r3 = r26
            r23 = r31
            r4 = r5
            r5 = r6
            r6 = r13
            r7 = r14
            goto L20a
        L12e:
            r8.startDefaults()
            r0 = r10 & 1
            r17 = -57345(0xffffffffffff1fff, float:NaN)
            r3 = 0
            if (r0 == 0) goto L15e
            boolean r0 = r8.getDefaultsInvalid()
            if (r0 == 0) goto L140
            goto L15e
        L140:
            r8.skipToGroupEnd()
            r0 = r11 & 16
            if (r0 == 0) goto L149
            r1 = r1 & r17
        L149:
            r0 = r11 & 64
            if (r0 == 0) goto L151
            r0 = -3670017(0xffffffffffc7ffff, float:NaN)
            r1 = r1 & r0
        L151:
            r0 = r26
        L153:
            r23 = r31
        L155:
            r19 = r5
            r20 = r6
            r21 = r13
            r22 = r14
            goto L1ad
        L15e:
            if (r2 == 0) goto L165
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L167
        L165:
            r0 = r26
        L167:
            if (r4 == 0) goto L16a
            r5 = r3
        L16a:
            r2 = r11 & 16
            r4 = 6
            if (r2 == 0) goto L178
            androidx.compose.material3.DatePickerDefaults r2 = androidx.compose.material3.DatePickerDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r2 = r2.getShape(r8, r4)
            r1 = r1 & r17
            r6 = r2
        L178:
            if (r12 == 0) goto L181
            androidx.compose.material3.DatePickerDefaults r2 = androidx.compose.material3.DatePickerDefaults.INSTANCE
            float r2 = r2.m1703getTonalElevationD9Ej5fM()
            r13 = r2
        L181:
            r2 = r11 & 64
            if (r2 == 0) goto L190
            androidx.compose.material3.DatePickerDefaults r2 = androidx.compose.material3.DatePickerDefaults.INSTANCE
            androidx.compose.material3.DatePickerColors r2 = r2.colors(r8, r4)
            r4 = -3670017(0xffffffffffc7ffff, float:NaN)
            r1 = r1 & r4
            r14 = r2
        L190:
            if (r15 == 0) goto L153
            androidx.compose.ui.window.DialogProperties r2 = new androidx.compose.ui.window.DialogProperties
            r4 = 3
            r12 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r26 = r2
            r27 = r15
            r28 = r17
            r29 = r18
            r30 = r4
            r31 = r12
            r26.<init>(r27, r28, r29, r30, r31)
            r23 = r2
            goto L155
        L1ad:
            r8.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L1bf
            r2 = -1
            java.lang.String r4 = "androidx.compose.material3.DatePickerDialog (DatePickerDialog.android.kt:76)"
            r5 = -36517340(0xfffffffffdd2ca24, float:-3.5023432E37)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r1, r2, r4)
        L1bf:
            r2 = 0
            r4 = 3
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.wrapContentHeight$default(r0, r3, r2, r4, r3)
            androidx.compose.material3.DatePickerDialog_androidKt$DatePickerDialog$1 r3 = new androidx.compose.material3.DatePickerDialog_androidKt$DatePickerDialog$1
            r12 = r3
            r13 = r20
            r14 = r22
            r15 = r21
            r16 = r32
            r17 = r19
            r18 = r25
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r4 = 54
            r5 = -10625622(0xffffffffff5dddaa, float:-2.9491033E38)
            r6 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r6, r3, r8, r4)
            r4 = r3
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r3 = r1 & 14
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            int r1 = r1 >> 15
            r1 = r1 & 896(0x380, float:1.256E-42)
            r6 = r3 | r1
            r12 = 0
            r1 = r24
            r3 = r23
            r5 = r8
            r7 = r12
            androidx.compose.material3.AlertDialogKt.BasicAlertDialog(r1, r2, r3, r4, r5, r6, r7)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L201
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L201:
            r3 = r0
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
        L20a:
            androidx.compose.runtime.ScopeUpdateScope r12 = r8.endRestartGroup()
            if (r12 == 0) goto L227
            androidx.compose.material3.DatePickerDialog_androidKt$DatePickerDialog$2 r13 = new androidx.compose.material3.DatePickerDialog_androidKt$DatePickerDialog$2
            r0 = r13
            r1 = r24
            r2 = r25
            r8 = r23
            r9 = r32
            r10 = r34
            r11 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L227:
            return
    }

    public static final /* synthetic */ float access$getDialogButtonsCrossAxisSpacing$p() {
            float r0 = androidx.compose.material3.DatePickerDialog_androidKt.DialogButtonsCrossAxisSpacing
            return r0
    }

    public static final /* synthetic */ float access$getDialogButtonsMainAxisSpacing$p() {
            float r0 = androidx.compose.material3.DatePickerDialog_androidKt.DialogButtonsMainAxisSpacing
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.layout.PaddingValues access$getDialogButtonsPadding$p() {
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.material3.DatePickerDialog_androidKt.DialogButtonsPadding
            return r0
    }
}
