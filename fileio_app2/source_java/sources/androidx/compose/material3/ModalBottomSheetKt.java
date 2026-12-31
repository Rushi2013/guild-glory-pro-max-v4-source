package androidx.compose.material3;
/* compiled from: ModalBottomSheet.kt */
@kotlin.Metadata(d1 = {"\u0000\u0098\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÄ\u0001\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00132\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010\n¢\u0006\u0002\b\u00182\u0013\b\u0002\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u001a0\n¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\b0\u001e¢\u0006\u0002\b\u0018¢\u0006\u0002\b H\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a0\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00132\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010%\u001a\u00020&H\u0003ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a-\u0010)\u001a\u00020\u000e2\b\b\u0002\u0010*\u001a\u00020&2\u0014\b\u0002\u0010+\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020&0\u001eH\u0007¢\u0006\u0002\u0010-\u001aó\u0001\u0010.\u001a\u00020\b*\u00020/2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000203012\u0006\u00104\u001a\u0002052\f\u00106\u001a\b\u0012\u0004\u0012\u00020\b0\n2!\u00107\u001a\u001d\u0012\u0013\u0012\u001102¢\u0006\f\b8\u0012\b\b9\u0012\u0004\b\b(:\u0012\u0004\u0012\u00020\b0\u001e2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00042\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010\n¢\u0006\u0002\b\u00182\u0013\b\u0002\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u001a0\n¢\u0006\u0002\b\u00182\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\b0\u001e¢\u0006\u0002\b\u0018¢\u0006\u0002\b H\u0001ø\u0001\u0000¢\u0006\u0004\b;\u0010<\u001a\u0014\u0010=\u001a\u000202*\u00020>2\u0006\u0010?\u001a\u000202H\u0002\u001a\u0014\u0010@\u001a\u000202*\u00020>2\u0006\u0010?\u001a\u000202H\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A²\u0006\n\u0010B\u001a\u000202X\u008a\u0084\u0002"}, d2 = {"PredictiveBackChildTransformOrigin", "Landroidx/compose/ui/graphics/TransformOrigin;", "J", "PredictiveBackMaxScaleXDistance", "Landroidx/compose/ui/unit/Dp;", "F", "PredictiveBackMaxScaleYDistance", "ModalBottomSheet", "", "onDismissRequest", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "sheetState", "Landroidx/compose/material3/SheetState;", "sheetMaxWidth", "shape", "Landroidx/compose/ui/graphics/Shape;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "tonalElevation", "scrimColor", "dragHandle", "Landroidx/compose/runtime/Composable;", "contentWindowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "properties", "Landroidx/compose/material3/ModalBottomSheetProperties;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "ModalBottomSheet-dYc4hso", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SheetState;FLandroidx/compose/ui/graphics/Shape;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/ModalBottomSheetProperties;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "Scrim", "color", "visible", "", "Scrim-3J-VO9M", "(JLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "rememberModalBottomSheetState", "skipPartiallyExpanded", "confirmValueChange", "Landroidx/compose/material3/SheetValue;", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SheetState;", "ModalBottomSheetContent", "Landroidx/compose/foundation/layout/BoxScope;", "predictiveBackProgress", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "animateToDismiss", "settleToDismiss", "Lkotlin/ParameterName;", "name", "velocity", "ModalBottomSheetContent-IQkwcL4", "(Landroidx/compose/foundation/layout/BoxScope;Landroidx/compose/animation/core/Animatable;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SheetState;FLandroidx/compose/ui/graphics/Shape;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "calculatePredictiveBackScaleX", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "progress", "calculatePredictiveBackScaleY", "material3_release", "alpha"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ModalBottomSheetKt {
    private static final long PredictiveBackChildTransformOrigin = 0;
    private static final float PredictiveBackMaxScaleXDistance = 0.0f;
    private static final float PredictiveBackMaxScaleYDistance = 0.0f;

    static {
            r0 = 48
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ModalBottomSheetKt.PredictiveBackMaxScaleXDistance = r0
            r0 = 24
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ModalBottomSheetKt.PredictiveBackMaxScaleYDistance = r0
            r0 = 1056964608(0x3f000000, float:0.5)
            r1 = 0
            long r0 = androidx.compose.ui.graphics.TransformOriginKt.TransformOrigin(r0, r1)
            androidx.compose.material3.ModalBottomSheetKt.PredictiveBackChildTransformOrigin = r0
            return
    }

    /* renamed from: ModalBottomSheet-dYc4hso  reason: not valid java name */
    public static final void m1922ModalBottomSheetdYc4hso(kotlin.jvm.functions.Function0<kotlin.Unit> r45, androidx.compose.ui.Modifier r46, androidx.compose.material3.SheetState r47, float r48, androidx.compose.ui.graphics.Shape r49, long r50, long r52, float r54, long r55, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r57, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.foundation.layout.WindowInsets> r58, androidx.compose.material3.ModalBottomSheetProperties r59, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r60, androidx.compose.runtime.Composer r61, int r62, int r63, int r64) {
            r1 = r45
            r15 = r62
            r14 = r63
            r13 = r64
            r0 = 2132719801(0x7f1eb8b9, float:2.1097716E38)
            r2 = r61
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(ModalBottomSheet)P(6,5,11,10:c#ui.unit.Dp,9,0:c#ui.graphics.Color,2:c#ui.graphics.Color,12:c#ui.unit.Dp,8:c#ui.graphics.Color,4,3,7)121@6012L31,123@6143L13,124@6206L14,125@6248L31,127@6356L10,133@6697L24,134@6761L327,145@7142L149,151@7326L42,155@7458L708,167@8231L771,153@7374L1628,193@9077L21,193@9050L48:ModalBottomSheet.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r13 & 1
            if (r3 == 0) goto L1d
            r3 = r15 | 6
            goto L2d
        L1d:
            r3 = r15 & 6
            if (r3 != 0) goto L2c
            boolean r3 = r2.changedInstance(r1)
            if (r3 == 0) goto L29
            r3 = 4
            goto L2a
        L29:
            r3 = 2
        L2a:
            r3 = r3 | r15
            goto L2d
        L2c:
            r3 = r15
        L2d:
            r6 = r13 & 2
            if (r6 == 0) goto L34
            r3 = r3 | 48
            goto L47
        L34:
            r9 = r15 & 48
            if (r9 != 0) goto L47
            r9 = r46
            boolean r10 = r2.changed(r9)
            if (r10 == 0) goto L43
            r10 = 32
            goto L45
        L43:
            r10 = 16
        L45:
            r3 = r3 | r10
            goto L49
        L47:
            r9 = r46
        L49:
            r10 = r15 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L63
            r10 = r13 & 4
            if (r10 != 0) goto L5c
            r10 = r47
            boolean r16 = r2.changed(r10)
            if (r16 == 0) goto L5e
            r16 = 256(0x100, float:3.59E-43)
            goto L60
        L5c:
            r10 = r47
        L5e:
            r16 = 128(0x80, float:1.8E-43)
        L60:
            r3 = r3 | r16
            goto L65
        L63:
            r10 = r47
        L65:
            r16 = r13 & 8
            if (r16 == 0) goto L6c
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L80
        L6c:
            r7 = r15 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L80
            r7 = r48
            boolean r17 = r2.changed(r7)
            if (r17 == 0) goto L7b
            r17 = 2048(0x800, float:2.87E-42)
            goto L7d
        L7b:
            r17 = 1024(0x400, float:1.435E-42)
        L7d:
            r3 = r3 | r17
            goto L82
        L80:
            r7 = r48
        L82:
            r8 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L9c
            r8 = r13 & 16
            if (r8 != 0) goto L95
            r8 = r49
            boolean r18 = r2.changed(r8)
            if (r18 == 0) goto L97
            r18 = 16384(0x4000, float:2.2959E-41)
            goto L99
        L95:
            r8 = r49
        L97:
            r18 = 8192(0x2000, float:1.148E-41)
        L99:
            r3 = r3 | r18
            goto L9e
        L9c:
            r8 = r49
        L9e:
            r18 = 196608(0x30000, float:2.75506E-40)
            r18 = r15 & r18
            if (r18 != 0) goto Lb8
            r18 = r13 & 32
            r4 = r50
            if (r18 != 0) goto Lb3
            boolean r20 = r2.changed(r4)
            if (r20 == 0) goto Lb3
            r20 = 131072(0x20000, float:1.83671E-40)
            goto Lb5
        Lb3:
            r20 = 65536(0x10000, float:9.1835E-41)
        Lb5:
            r3 = r3 | r20
            goto Lba
        Lb8:
            r4 = r50
        Lba:
            r20 = 1572864(0x180000, float:2.204052E-39)
            r20 = r15 & r20
            if (r20 != 0) goto Ld4
            r20 = r13 & 64
            r11 = r52
            if (r20 != 0) goto Lcf
            boolean r22 = r2.changed(r11)
            if (r22 == 0) goto Lcf
            r22 = 1048576(0x100000, float:1.469368E-39)
            goto Ld1
        Lcf:
            r22 = 524288(0x80000, float:7.34684E-40)
        Ld1:
            r3 = r3 | r22
            goto Ld6
        Ld4:
            r11 = r52
        Ld6:
            r0 = r13 & 128(0x80, float:1.8E-43)
            r23 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le1
            r3 = r3 | r23
            r4 = r54
            goto Lf3
        Le1:
            r23 = r15 & r23
            r4 = r54
            if (r23 != 0) goto Lf3
            boolean r5 = r2.changed(r4)
            if (r5 == 0) goto Lf0
            r5 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf2
        Lf0:
            r5 = 4194304(0x400000, float:5.877472E-39)
        Lf2:
            r3 = r3 | r5
        Lf3:
            r5 = 100663296(0x6000000, float:2.4074124E-35)
            r5 = r5 & r15
            if (r5 != 0) goto L10e
            r5 = r13 & 256(0x100, float:3.59E-43)
            if (r5 != 0) goto L107
            r4 = r55
            boolean r23 = r2.changed(r4)
            if (r23 == 0) goto L109
            r23 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10b
        L107:
            r4 = r55
        L109:
            r23 = 33554432(0x2000000, float:9.403955E-38)
        L10b:
            r3 = r3 | r23
            goto L110
        L10e:
            r4 = r55
        L110:
            r4 = r13 & 512(0x200, float:7.17E-43)
            r5 = 805306368(0x30000000, float:4.656613E-10)
            if (r4 == 0) goto L118
            r3 = r3 | r5
            goto L12b
        L118:
            r5 = r5 & r15
            if (r5 != 0) goto L12b
            r5 = r57
            boolean r23 = r2.changedInstance(r5)
            if (r23 == 0) goto L126
            r23 = 536870912(0x20000000, float:1.0842022E-19)
            goto L128
        L126:
            r23 = 268435456(0x10000000, float:2.524355E-29)
        L128:
            r3 = r3 | r23
            goto L12d
        L12b:
            r5 = r57
        L12d:
            r23 = r14 & 6
            if (r23 != 0) goto L147
            r5 = r13 & 1024(0x400, float:1.435E-42)
            if (r5 != 0) goto L140
            r5 = r58
            boolean r23 = r2.changedInstance(r5)
            if (r23 == 0) goto L142
            r23 = 4
            goto L144
        L140:
            r5 = r58
        L142:
            r23 = 2
        L144:
            r23 = r14 | r23
            goto L14b
        L147:
            r5 = r58
            r23 = r14
        L14b:
            r5 = r13 & 2048(0x800, float:2.87E-42)
            if (r5 == 0) goto L152
            r23 = r23 | 48
            goto L165
        L152:
            r24 = r14 & 48
            r7 = r59
            if (r24 != 0) goto L165
            boolean r24 = r2.changed(r7)
            if (r24 == 0) goto L161
            r17 = 32
            goto L163
        L161:
            r17 = 16
        L163:
            r23 = r23 | r17
        L165:
            r7 = r23
            r8 = r13 & 4096(0x1000, float:5.74E-42)
            if (r8 == 0) goto L16e
            r7 = r7 | 384(0x180, float:5.38E-43)
            goto L182
        L16e:
            r8 = r14 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L182
            r8 = r60
            boolean r17 = r2.changedInstance(r8)
            if (r17 == 0) goto L17d
            r20 = 256(0x100, float:3.59E-43)
            goto L17f
        L17d:
            r20 = 128(0x80, float:1.8E-43)
        L17f:
            r7 = r7 | r20
            goto L184
        L182:
            r8 = r60
        L184:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r8 = r3 & r17
            r9 = 306783378(0x12492492, float:6.3469493E-28)
            if (r8 != r9) goto L1b3
            r8 = r7 & 147(0x93, float:2.06E-43)
            r9 = 146(0x92, float:2.05E-43)
            if (r8 != r9) goto L1b3
            boolean r8 = r2.getSkipping()
            if (r8 != 0) goto L19b
            goto L1b3
        L19b:
            r2.skipToGroupEnd()
            r3 = r46
            r4 = r48
            r5 = r49
            r6 = r50
            r20 = r57
            r14 = r58
            r15 = r59
            r8 = r11
            r11 = r54
            r12 = r55
            goto L4c8
        L1b3:
            r2.startDefaults()
            r8 = r15 & 1
            r9 = 0
            if (r8 == 0) goto L207
            boolean r8 = r2.getDefaultsInvalid()
            if (r8 == 0) goto L1c2
            goto L207
        L1c2:
            r2.skipToGroupEnd()
            r0 = r13 & 4
            if (r0 == 0) goto L1cb
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L1cb:
            r0 = r13 & 16
            if (r0 == 0) goto L1d3
            r0 = -57345(0xffffffffffff1fff, float:NaN)
            r3 = r3 & r0
        L1d3:
            r0 = r13 & 32
            if (r0 == 0) goto L1db
            r0 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r0
        L1db:
            r0 = r13 & 64
            if (r0 == 0) goto L1e3
            r0 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r0
        L1e3:
            r0 = r13 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L1eb
            r0 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r3 = r3 & r0
        L1eb:
            r0 = r13 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L1f1
            r7 = r7 & (-15)
        L1f1:
            r0 = r46
            r4 = r49
            r8 = r50
            r5 = r54
            r20 = r57
            r42 = r58
            r43 = r59
            r13 = r3
            r14 = r7
            r3 = r48
            r6 = r55
            goto L2d4
        L207:
            if (r6 == 0) goto L20e
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            goto L210
        L20e:
            r6 = r46
        L210:
            r8 = r13 & 4
            if (r8 == 0) goto L21d
            r8 = 3
            r10 = 0
            androidx.compose.material3.SheetState r8 = rememberModalBottomSheetState(r9, r10, r2, r9, r8)
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L21e
        L21d:
            r8 = r10
        L21e:
            if (r16 == 0) goto L227
            androidx.compose.material3.BottomSheetDefaults r10 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            float r10 = r10.m1472getSheetMaxWidthD9Ej5fM()
            goto L229
        L227:
            r10 = r48
        L229:
            r16 = r13 & 16
            if (r16 == 0) goto L23c
            androidx.compose.material3.BottomSheetDefaults r9 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            r46 = r6
            r6 = 6
            androidx.compose.ui.graphics.Shape r9 = r9.getExpandedShape(r2, r6)
            r17 = -57345(0xffffffffffff1fff, float:NaN)
            r3 = r3 & r17
            goto L241
        L23c:
            r46 = r6
            r6 = 6
            r9 = r49
        L241:
            r17 = r13 & 32
            r47 = r8
            if (r17 == 0) goto L256
            androidx.compose.material3.BottomSheetDefaults r8 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            long r23 = r8.getContainerColor(r2, r6)
            r6 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r6
            r48 = r9
            r8 = r23
            goto L25a
        L256:
            r48 = r9
            r8 = r50
        L25a:
            r6 = r13 & 64
            if (r6 == 0) goto L26a
            int r6 = r3 >> 15
            r6 = r6 & 14
            long r11 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r8, r2, r6)
            r6 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r6
        L26a:
            if (r0 == 0) goto L273
            r0 = 0
            float r6 = (float) r0
            float r6 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r6)
            goto L276
        L273:
            r0 = 0
            r6 = r54
        L276:
            r0 = r13 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L289
            androidx.compose.material3.BottomSheetDefaults r0 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            r49 = r6
            r6 = 6
            long r23 = r0.getScrimColor(r2, r6)
            r0 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r0 = r0 & r3
            r3 = r0
            goto L28d
        L289:
            r49 = r6
            r23 = r55
        L28d:
            if (r4 == 0) goto L296
            androidx.compose.material3.ComposableSingletons$ModalBottomSheetKt r0 = androidx.compose.material3.ComposableSingletons$ModalBottomSheetKt.INSTANCE
            kotlin.jvm.functions.Function2 r0 = r0.m1649getLambda1$material3_release()
            goto L298
        L296:
            r0 = r57
        L298:
            r4 = r13 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L2a3
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$1 r4 = androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$1.INSTANCE
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r7 = r7 & (-15)
            goto L2a5
        L2a3:
            r4 = r58
        L2a5:
            if (r5 == 0) goto L2c1
            androidx.compose.material3.ModalBottomSheetDefaults r5 = androidx.compose.material3.ModalBottomSheetDefaults.INSTANCE
            androidx.compose.material3.ModalBottomSheetProperties r5 = r5.getProperties()
            r20 = r0
            r13 = r3
            r42 = r4
            r43 = r5
            r14 = r7
            r3 = r10
            r6 = r23
            r0 = r46
            r10 = r47
            r4 = r48
            r5 = r49
            goto L2d4
        L2c1:
            r5 = r49
            r43 = r59
            r20 = r0
            r13 = r3
            r42 = r4
            r14 = r7
            r3 = r10
            r6 = r23
            r0 = r46
            r10 = r47
            r4 = r48
        L2d4:
            r2.endDefaults()
            boolean r23 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r23 == 0) goto L2e8
            java.lang.String r15 = "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:132)"
            r52 = r5
            r5 = 2132719801(0x7f1eb8b9, float:2.1097716E38)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r13, r14, r15)
            goto L2ea
        L2e8:
            r52 = r5
        L2ea:
            r5 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r15 = "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r5, r15)
            r5 = -954363344(0xffffffffc71d9230, float:-40338.188)
            java.lang.String r15 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r5, r15)
            java.lang.Object r5 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r15 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r15 = r15.getEmpty()
            if (r5 != r15) goto L317
            kotlin.coroutines.EmptyCoroutineContext r5 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            kotlinx.coroutines.CoroutineScope r5 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r5, r2)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r15 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r15.<init>(r5)
            r2.updateRememberedValue(r15)
            r5 = r15
        L317:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r5 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            kotlinx.coroutines.CoroutineScope r5 = r5.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r15 = -2011393839(0xffffffff881c90d1, float:-4.7114773E-34)
            r22 = r14
            java.lang.String r14 = "CC(remember):ModalBottomSheet.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r15, r14)
            r15 = r13 & 896(0x380, float:1.256E-42)
            r15 = r15 ^ 384(0x180, float:5.38E-43)
            r53 = r11
            r12 = 256(0x100, float:3.59E-43)
            if (r15 <= r12) goto L33d
            boolean r21 = r2.changed(r10)
            if (r21 != 0) goto L341
        L33d:
            r11 = r13 & 384(0x180, float:5.38E-43)
            if (r11 != r12) goto L343
        L341:
            r11 = 1
            goto L344
        L343:
            r11 = 0
        L344:
            boolean r12 = r2.changedInstance(r5)
            r11 = r11 | r12
            r12 = r13 & 14
            r56 = r8
            r8 = 4
            if (r12 != r8) goto L352
            r8 = 1
            goto L353
        L352:
            r8 = 0
        L353:
            r8 = r8 | r11
            java.lang.Object r9 = r2.rememberedValue()
            if (r8 != 0) goto L362
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r9 != r8) goto L36d
        L362:
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$animateToDismiss$1$1 r8 = new androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$animateToDismiss$1$1
            r8.<init>(r10, r5, r1)
            r9 = r8
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            r2.updateRememberedValue(r9)
        L36d:
            r26 = r9
            kotlin.jvm.functions.Function0 r26 = (kotlin.jvm.functions.Function0) r26
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r8 = -2011381825(0xffffffff881cbfbf, float:-4.716994E-34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r8, r14)
            boolean r8 = r2.changedInstance(r5)
            r9 = 256(0x100, float:3.59E-43)
            if (r15 <= r9) goto L388
            boolean r11 = r2.changed(r10)
            if (r11 != 0) goto L38c
        L388:
            r11 = r13 & 384(0x180, float:5.38E-43)
            if (r11 != r9) goto L38e
        L38c:
            r9 = 1
            goto L38f
        L38e:
            r9 = 0
        L38f:
            r8 = r8 | r9
            r9 = 4
            if (r12 != r9) goto L395
            r9 = 1
            goto L396
        L395:
            r9 = 0
        L396:
            r8 = r8 | r9
            java.lang.Object r9 = r2.rememberedValue()
            if (r8 != 0) goto L3a5
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r9 != r8) goto L3b0
        L3a5:
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1 r8 = new androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1
            r8.<init>(r5, r10, r1)
            r9 = r8
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            r2.updateRememberedValue(r9)
        L3b0:
            r30 = r9
            kotlin.jvm.functions.Function1 r30 = (kotlin.jvm.functions.Function1) r30
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r8 = -2011376044(0xffffffff881cd654, float:-4.7196484E-34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r8, r14)
            java.lang.Object r8 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r8 != r9) goto L3d7
            r8 = 0
            r9 = 0
            r58 = r4
            r4 = 2
            r11 = 0
            androidx.compose.animation.core.Animatable r8 = androidx.compose.animation.core.AnimatableKt.Animatable$default(r8, r9, r4, r11)
            r2.updateRememberedValue(r8)
            goto L3d9
        L3d7:
            r58 = r4
        L3d9:
            r4 = r8
            androidx.compose.animation.core.Animatable r4 = (androidx.compose.animation.core.Animatable) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r8 = -2011371154(0xffffffff881ce96e, float:-4.7218938E-34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r8, r14)
            r8 = 256(0x100, float:3.59E-43)
            if (r15 <= r8) goto L3ef
            boolean r9 = r2.changed(r10)
            if (r9 != 0) goto L3f3
        L3ef:
            r9 = r13 & 384(0x180, float:5.38E-43)
            if (r9 != r8) goto L3f5
        L3f3:
            r8 = 1
            goto L3f6
        L3f5:
            r8 = 0
        L3f6:
            boolean r9 = r2.changedInstance(r5)
            r8 = r8 | r9
            boolean r9 = r2.changedInstance(r4)
            r8 = r8 | r9
            r9 = 4
            if (r12 != r9) goto L405
            r9 = 1
            goto L406
        L405:
            r9 = 0
        L406:
            r8 = r8 | r9
            java.lang.Object r9 = r2.rememberedValue()
            if (r8 != 0) goto L415
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r9 != r8) goto L420
        L415:
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1 r8 = new androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1
            r8.<init>(r10, r5, r4, r1)
            r9 = r8
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            r2.updateRememberedValue(r9)
        L420:
            r8 = r9
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3 r9 = new androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3
            r23 = r9
            r24 = r6
            r27 = r10
            r28 = r4
            r29 = r5
            r31 = r0
            r32 = r3
            r33 = r58
            r34 = r56
            r36 = r53
            r38 = r52
            r39 = r20
            r40 = r42
            r41 = r60
            r23.<init>(r24, r26, r27, r28, r29, r30, r31, r32, r33, r34, r36, r38, r39, r40, r41)
            r5 = 54
            r11 = -314673510(0xffffffffed3e769a, float:-3.6840958E27)
            r12 = 1
            androidx.compose.runtime.internal.ComposableLambda r5 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r12, r9, r2, r5)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r9 = r22 & 112(0x70, float:1.57E-43)
            r9 = r9 | 3072(0xc00, float:4.305E-42)
            int r11 = androidx.compose.animation.core.Animatable.$stable
            r17 = 6
            int r11 = r11 << 6
            r9 = r9 | r11
            r46 = r8
            r47 = r43
            r48 = r4
            r49 = r5
            r50 = r2
            r51 = r9
            androidx.compose.material3.ModalBottomSheet_androidKt.ModalBottomSheetDialog(r46, r47, r48, r49, r50, r51)
            boolean r4 = r10.getHasExpandedState()
            if (r4 == 0) goto L4b0
            r4 = -2011320033(0xffffffff881db11f, float:-4.7453674E-34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r4, r14)
            r4 = 256(0x100, float:3.59E-43)
            if (r15 <= r4) goto L483
            boolean r5 = r2.changed(r10)
            if (r5 != 0) goto L487
        L483:
            r5 = r13 & 384(0x180, float:5.38E-43)
            if (r5 != r4) goto L489
        L487:
            r9 = r12
            goto L48a
        L489:
            r9 = 0
        L48a:
            java.lang.Object r4 = r2.rememberedValue()
            if (r9 != 0) goto L498
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r4 != r5) goto L4a3
        L498:
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$4$1 r4 = new androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$4$1
            r5 = 0
            r4.<init>(r10, r5)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r2.updateRememberedValue(r4)
        L4a3:
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r5 = 6
            int r5 = r13 >> 6
            r5 = r5 & 14
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r10, r4, r2, r5)
        L4b0:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L4b9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4b9:
            r11 = r52
            r8 = r53
            r5 = r58
            r4 = r3
            r12 = r6
            r14 = r42
            r15 = r43
            r6 = r56
            r3 = r0
        L4c8:
            androidx.compose.runtime.ScopeUpdateScope r2 = r2.endRestartGroup()
            if (r2 == 0) goto L4f0
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$5 r21 = new androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$5
            r0 = r21
            r1 = r45
            r44 = r2
            r2 = r3
            r3 = r10
            r10 = r11
            r11 = r12
            r13 = r20
            r16 = r60
            r17 = r62
            r18 = r63
            r19 = r64
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10, r11, r13, r14, r15, r16, r17, r18, r19)
            r0 = r21
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r44
            r1.updateScope(r0)
        L4f0:
            return
    }

    /* renamed from: ModalBottomSheetContent-IQkwcL4  reason: not valid java name */
    public static final void m1923ModalBottomSheetContentIQkwcL4(androidx.compose.foundation.layout.BoxScope r47, androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r48, kotlinx.coroutines.CoroutineScope r49, kotlin.jvm.functions.Function0<kotlin.Unit> r50, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r51, androidx.compose.ui.Modifier r52, androidx.compose.material3.SheetState r53, float r54, androidx.compose.ui.graphics.Shape r55, long r56, long r58, float r60, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r61, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.foundation.layout.WindowInsets> r62, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r63, androidx.compose.runtime.Composer r64, int r65, int r66, int r67) {
            r1 = r47
            r2 = r48
            r5 = r51
            r15 = r65
            r14 = r66
            r12 = r67
            r0 = -1676960531(0xffffffff9c0b9ced, float:-4.6194064E-22)
            r3 = r64
            androidx.compose.runtime.Composer r0 = r3.startRestartGroup(r0)
            java.lang.String r3 = "C(ModalBottomSheetContent)P(7,8!1,9,6,12,11:c#ui.unit.Dp,10,1:c#ui.graphics.Color,3:c#ui.graphics.Color,13:c#ui.unit.Dp,5,4)205@9432L31,207@9563L13,208@9626L14,209@9668L31,215@10018L48,224@10294L324,232@10728L1476,267@12552L23,269@12621L112,273@12765L612,288@13518L2623,217@10072L6069:ModalBottomSheet.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r3)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r12
            if (r3 == 0) goto L22
            r3 = r15 | 6
            goto L32
        L22:
            r3 = r15 & 6
            if (r3 != 0) goto L31
            boolean r3 = r0.changed(r1)
            if (r3 == 0) goto L2e
            r3 = 4
            goto L2f
        L2e:
            r3 = 2
        L2f:
            r3 = r3 | r15
            goto L32
        L31:
            r3 = r15
        L32:
            r7 = r12 & 1
            if (r7 == 0) goto L39
            r3 = r3 | 48
            goto L52
        L39:
            r7 = r15 & 48
            if (r7 != 0) goto L52
            r7 = r15 & 64
            if (r7 != 0) goto L46
            boolean r7 = r0.changed(r2)
            goto L4a
        L46:
            boolean r7 = r0.changedInstance(r2)
        L4a:
            if (r7 == 0) goto L4f
            r7 = 32
            goto L51
        L4f:
            r7 = 16
        L51:
            r3 = r3 | r7
        L52:
            r7 = r12 & 2
            if (r7 == 0) goto L59
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L6c
        L59:
            r7 = r15 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L6c
            r7 = r49
            boolean r13 = r0.changedInstance(r7)
            if (r13 == 0) goto L68
            r13 = 256(0x100, float:3.59E-43)
            goto L6a
        L68:
            r13 = 128(0x80, float:1.8E-43)
        L6a:
            r3 = r3 | r13
            goto L6e
        L6c:
            r7 = r49
        L6e:
            r13 = r12 & 4
            r16 = 2048(0x800, float:2.87E-42)
            r17 = 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L79
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L8d
        L79:
            r13 = r15 & 3072(0xc00, float:4.305E-42)
            if (r13 != 0) goto L8d
            r13 = r50
            boolean r18 = r0.changedInstance(r13)
            if (r18 == 0) goto L88
            r18 = r16
            goto L8a
        L88:
            r18 = r17
        L8a:
            r3 = r3 | r18
            goto L8f
        L8d:
            r13 = r50
        L8f:
            r18 = r12 & 8
            r19 = 8192(0x2000, float:1.148E-41)
            if (r18 == 0) goto L98
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto La8
        L98:
            r8 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto La8
            boolean r8 = r0.changedInstance(r5)
            if (r8 == 0) goto La5
            r8 = 16384(0x4000, float:2.2959E-41)
            goto La7
        La5:
            r8 = r19
        La7:
            r3 = r3 | r8
        La8:
            r8 = r12 & 16
            r20 = 196608(0x30000, float:2.75506E-40)
            if (r8 == 0) goto Lb3
            r3 = r3 | r20
            r10 = r52
            goto Lc6
        Lb3:
            r20 = r15 & r20
            r10 = r52
            if (r20 != 0) goto Lc6
            boolean r21 = r0.changed(r10)
            if (r21 == 0) goto Lc2
            r21 = 131072(0x20000, float:1.83671E-40)
            goto Lc4
        Lc2:
            r21 = 65536(0x10000, float:9.1835E-41)
        Lc4:
            r3 = r3 | r21
        Lc6:
            r21 = 1572864(0x180000, float:2.204052E-39)
            r22 = r15 & r21
            if (r22 != 0) goto Le0
            r22 = r12 & 32
            r9 = r53
            if (r22 != 0) goto Ldb
            boolean r24 = r0.changed(r9)
            if (r24 == 0) goto Ldb
            r24 = 1048576(0x100000, float:1.469368E-39)
            goto Ldd
        Ldb:
            r24 = 524288(0x80000, float:7.34684E-40)
        Ldd:
            r3 = r3 | r24
            goto Le2
        Le0:
            r9 = r53
        Le2:
            r24 = r12 & 64
            r25 = 12582912(0xc00000, float:1.7632415E-38)
            if (r24 == 0) goto Led
            r3 = r3 | r25
            r4 = r54
            goto L100
        Led:
            r25 = r15 & r25
            r4 = r54
            if (r25 != 0) goto L100
            boolean r26 = r0.changed(r4)
            if (r26 == 0) goto Lfc
            r26 = 8388608(0x800000, float:1.1754944E-38)
            goto Lfe
        Lfc:
            r26 = 4194304(0x400000, float:5.877472E-39)
        Lfe:
            r3 = r3 | r26
        L100:
            r26 = 100663296(0x6000000, float:2.4074124E-35)
            r26 = r15 & r26
            if (r26 != 0) goto L11c
            r6 = r12 & 128(0x80, float:1.8E-43)
            if (r6 != 0) goto L115
            r6 = r55
            boolean r27 = r0.changed(r6)
            if (r27 == 0) goto L117
            r27 = 67108864(0x4000000, float:1.5046328E-36)
            goto L119
        L115:
            r6 = r55
        L117:
            r27 = 33554432(0x2000000, float:9.403955E-38)
        L119:
            r3 = r3 | r27
            goto L11e
        L11c:
            r6 = r55
        L11e:
            r27 = 805306368(0x30000000, float:4.656613E-10)
            r27 = r15 & r27
            if (r27 != 0) goto L137
            r11 = r12 & 256(0x100, float:3.59E-43)
            r6 = r56
            if (r11 != 0) goto L133
            boolean r11 = r0.changed(r6)
            if (r11 == 0) goto L133
            r11 = 536870912(0x20000000, float:1.0842022E-19)
            goto L135
        L133:
            r11 = 268435456(0x10000000, float:2.524355E-29)
        L135:
            r3 = r3 | r11
            goto L139
        L137:
            r6 = r56
        L139:
            r11 = r14 & 6
            if (r11 != 0) goto L14e
            r11 = r12 & 512(0x200, float:7.17E-43)
            r6 = r58
            if (r11 != 0) goto L14b
            boolean r11 = r0.changed(r6)
            if (r11 == 0) goto L14b
            r11 = 4
            goto L14c
        L14b:
            r11 = 2
        L14c:
            r11 = r11 | r14
            goto L151
        L14e:
            r6 = r58
            r11 = r14
        L151:
            r4 = r12 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L15a
            r11 = r11 | 48
            r6 = r60
            goto L16d
        L15a:
            r28 = r14 & 48
            r6 = r60
            if (r28 != 0) goto L16d
            boolean r7 = r0.changed(r6)
            if (r7 == 0) goto L169
            r18 = 32
            goto L16b
        L169:
            r18 = 16
        L16b:
            r11 = r11 | r18
        L16d:
            r7 = r12 & 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L174
            r11 = r11 | 384(0x180, float:5.38E-43)
            goto L188
        L174:
            r6 = r14 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L188
            r6 = r61
            boolean r18 = r0.changedInstance(r6)
            if (r18 == 0) goto L183
            r20 = 256(0x100, float:3.59E-43)
            goto L185
        L183:
            r20 = 128(0x80, float:1.8E-43)
        L185:
            r11 = r11 | r20
            goto L18a
        L188:
            r6 = r61
        L18a:
            r6 = r14 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L1a2
            r6 = r12 & 4096(0x1000, float:5.74E-42)
            if (r6 != 0) goto L19b
            r6 = r62
            boolean r18 = r0.changedInstance(r6)
            if (r18 == 0) goto L19d
            goto L19f
        L19b:
            r6 = r62
        L19d:
            r16 = r17
        L19f:
            r11 = r11 | r16
            goto L1a4
        L1a2:
            r6 = r62
        L1a4:
            r6 = r12 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L1ab
            r11 = r11 | 24576(0x6000, float:3.4438E-41)
            goto L1bc
        L1ab:
            r6 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L1bc
            r6 = r63
            boolean r16 = r0.changedInstance(r6)
            if (r16 == 0) goto L1b9
            r19 = 16384(0x4000, float:2.2959E-41)
        L1b9:
            r11 = r11 | r19
            goto L1be
        L1bc:
            r6 = r63
        L1be:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r6 = r3 & r16
            r9 = 306783378(0x12492492, float:6.3469493E-28)
            if (r6 != r9) goto L1eb
            r6 = r11 & 9363(0x2493, float:1.312E-41)
            r9 = 9362(0x2492, float:1.3119E-41)
            if (r6 != r9) goto L1eb
            boolean r6 = r0.getSkipping()
            if (r6 != 0) goto L1d5
            goto L1eb
        L1d5:
            r0.skipToGroupEnd()
            r7 = r53
            r8 = r54
            r9 = r55
            r12 = r58
            r14 = r60
            r15 = r61
            r16 = r62
            r6 = r10
            r10 = r56
            goto L4ce
        L1eb:
            r0.startDefaults()
            r6 = r15 & 1
            r9 = 0
            if (r6 == 0) goto L235
            boolean r6 = r0.getDefaultsInvalid()
            if (r6 == 0) goto L1fa
            goto L235
        L1fa:
            r0.skipToGroupEnd()
            r4 = r12 & 32
            if (r4 == 0) goto L205
            r4 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r4
        L205:
            r4 = r12 & 128(0x80, float:1.8E-43)
            if (r4 == 0) goto L20d
            r4 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r3 = r3 & r4
        L20d:
            r4 = r12 & 256(0x100, float:3.59E-43)
            if (r4 == 0) goto L215
            r4 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r3 = r3 & r4
        L215:
            r4 = r12 & 512(0x200, float:7.17E-43)
            if (r4 == 0) goto L21b
            r11 = r11 & (-15)
        L21b:
            r4 = r12 & 4096(0x1000, float:5.74E-42)
            if (r4 == 0) goto L221
            r11 = r11 & (-7169(0xffffffffffffe3ff, float:NaN))
        L221:
            r4 = r54
            r6 = r55
            r8 = r56
            r29 = r58
            r7 = r60
            r31 = r62
            r12 = r3
            r13 = r11
            r3 = r53
            r11 = r61
            goto L2d8
        L235:
            if (r8 == 0) goto L23c
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            goto L23d
        L23c:
            r6 = r10
        L23d:
            r8 = r12 & 32
            if (r8 == 0) goto L24c
            r8 = 3
            r10 = 0
            androidx.compose.material3.SheetState r8 = rememberModalBottomSheetState(r9, r10, r0, r9, r8)
            r10 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r10
            goto L24e
        L24c:
            r8 = r53
        L24e:
            if (r24 == 0) goto L257
            androidx.compose.material3.BottomSheetDefaults r10 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            float r10 = r10.m1472getSheetMaxWidthD9Ej5fM()
            goto L259
        L257:
            r10 = r54
        L259:
            r9 = r12 & 128(0x80, float:1.8E-43)
            r52 = r6
            r6 = 6
            if (r9 == 0) goto L26c
            androidx.compose.material3.BottomSheetDefaults r9 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r9 = r9.getExpandedShape(r0, r6)
            r17 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r3 = r3 & r17
            goto L26e
        L26c:
            r9 = r55
        L26e:
            r6 = r12 & 256(0x100, float:3.59E-43)
            if (r6 == 0) goto L284
            androidx.compose.material3.BottomSheetDefaults r6 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            r17 = r8
            r8 = 6
            long r18 = r6.getContainerColor(r0, r8)
            r6 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r3 = r3 & r6
            r53 = r9
            r8 = r18
            goto L28a
        L284:
            r17 = r8
            r53 = r9
            r8 = r56
        L28a:
            r6 = r12 & 512(0x200, float:7.17E-43)
            if (r6 == 0) goto L299
            int r6 = r3 >> 27
            r6 = r6 & 14
            long r18 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r8, r0, r6)
            r11 = r11 & (-15)
            goto L29b
        L299:
            r18 = r58
        L29b:
            if (r4 == 0) goto L2a4
            androidx.compose.material3.BottomSheetDefaults r4 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            float r4 = r4.m1471getElevationD9Ej5fM()
            goto L2a6
        L2a4:
            r4 = r60
        L2a6:
            if (r7 == 0) goto L2af
            androidx.compose.material3.ComposableSingletons$ModalBottomSheetKt r6 = androidx.compose.material3.ComposableSingletons$ModalBottomSheetKt.INSTANCE
            kotlin.jvm.functions.Function2 r6 = r6.m1650getLambda2$material3_release()
            goto L2b1
        L2af:
            r6 = r61
        L2b1:
            r7 = r12 & 4096(0x1000, float:5.74E-42)
            if (r7 == 0) goto L2c9
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$1 r7 = androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$1.INSTANCE
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r11 = r11 & (-7169(0xffffffffffffe3ff, float:NaN))
            r12 = r3
            r31 = r7
            r13 = r11
            r3 = r17
            r29 = r18
            r7 = r4
            r11 = r6
            r4 = r10
            r10 = r52
            goto L2d6
        L2c9:
            r31 = r62
            r12 = r3
            r7 = r4
            r4 = r10
            r13 = r11
            r3 = r17
            r29 = r18
            r10 = r52
            r11 = r6
        L2d6:
            r6 = r53
        L2d8:
            r0.endDefaults()
            boolean r17 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r17 == 0) goto L2e9
            r14 = -1676960531(0xffffffff9c0b9ced, float:-4.6194064E-22)
            java.lang.String r15 = "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:214)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r12, r13, r15)
        L2e9:
            androidx.compose.material3.internal.Strings$Companion r14 = androidx.compose.material3.internal.Strings.Companion
            int r14 = androidx.compose.material3.R.string.m3c_bottom_sheet_pane_title
            int r14 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r14)
            r15 = 0
            java.lang.String r14 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r14, r0, r15)
            androidx.compose.ui.Alignment$Companion r15 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r15 = r15.getTopCenter()
            androidx.compose.ui.Modifier r15 = r1.align(r10, r15)
            r1 = 0
            r60 = r10
            r10 = 1
            r61 = r7
            r7 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m733widthInVpY3zN4$default(r15, r1, r4, r10, r7)
            r15 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r1, r15, r10, r7)
            r7 = 1237857395(0x49c83473, float:1640078.4)
            java.lang.String r15 = "CC(remember):ModalBottomSheet.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r7, r15)
            r7 = 3670016(0x380000, float:5.142788E-39)
            r7 = r7 & r12
            r7 = r7 ^ r21
            r10 = 1048576(0x100000, float:1.469368E-39)
            if (r7 <= r10) goto L32b
            boolean r17 = r0.changed(r3)
            if (r17 != 0) goto L328
            goto L32b
        L328:
            r32 = r4
            goto L331
        L32b:
            r32 = r4
            r4 = r12 & r21
            if (r4 != r10) goto L333
        L331:
            r4 = 1
            goto L334
        L333:
            r4 = 0
        L334:
            java.lang.Object r10 = r0.rememberedValue()
            if (r4 != 0) goto L342
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r10 != r4) goto L34b
        L342:
            androidx.compose.foundation.gestures.Orientation r4 = androidx.compose.foundation.gestures.Orientation.Vertical
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r10 = androidx.compose.material3.SheetDefaultsKt.ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(r3, r4, r5)
            r0.updateRememberedValue(r10)
        L34b:
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r10 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r33 = r8
            r4 = 2
            r8 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt.nestedScroll$default(r1, r10, r8, r4, r8)
            androidx.compose.material3.internal.AnchoredDraggableState r4 = r3.getAnchoredDraggableState$material3_release()
            androidx.compose.foundation.gestures.Orientation r8 = androidx.compose.foundation.gestures.Orientation.Vertical
            r9 = 1237872435(0x49c86f33, float:1641958.4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r9, r15)
            r9 = 1048576(0x100000, float:1.469368E-39)
            if (r7 <= r9) goto L36e
            boolean r10 = r0.changed(r3)
            if (r10 != 0) goto L372
        L36e:
            r10 = r12 & r21
            if (r10 != r9) goto L374
        L372:
            r9 = 1
            goto L375
        L374:
            r9 = 0
        L375:
            java.lang.Object r10 = r0.rememberedValue()
            if (r9 != 0) goto L383
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto L38e
        L383:
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$3$1 r9 = new androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$3$1
            r9.<init>(r3)
            r10 = r9
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r0.updateRememberedValue(r10)
        L38e:
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.ui.Modifier r35 = androidx.compose.material3.internal.AnchoredDraggableKt.draggableAnchors(r1, r4, r8, r10)
            androidx.compose.material3.internal.AnchoredDraggableState r1 = r3.getAnchoredDraggableState$material3_release()
            androidx.compose.foundation.gestures.DraggableState r36 = r1.getDraggableState$material3_release()
            androidx.compose.foundation.gestures.Orientation r37 = androidx.compose.foundation.gestures.Orientation.Vertical
            boolean r38 = r3.isVisible()
            androidx.compose.material3.internal.AnchoredDraggableState r1 = r3.getAnchoredDraggableState$material3_release()
            boolean r40 = r1.isAnimationRunning()
            r1 = 1237929350(0x49c94d86, float:1649072.8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r1, r15)
            r1 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r12
            r4 = 16384(0x4000, float:2.2959E-41)
            if (r1 != r4) goto L3bd
            r1 = 1
            goto L3be
        L3bd:
            r1 = 0
        L3be:
            java.lang.Object r4 = r0.rememberedValue()
            if (r1 != 0) goto L3cc
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r4 != r1) goto L3d8
        L3cc:
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$4$1 r1 = new androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$4$1
            r4 = 0
            r1.<init>(r5, r4)
            r4 = r1
            kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
            r0.updateRememberedValue(r4)
        L3d8:
            r42 = r4
            kotlin.jvm.functions.Function3 r42 = (kotlin.jvm.functions.Function3) r42
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r44 = 168(0xa8, float:2.35E-43)
            r45 = 0
            r39 = 0
            r41 = 0
            r43 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.gestures.DraggableKt.draggable$default(r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45)
            r4 = 1237931647(0x49c9567f, float:1649359.9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r15)
            boolean r4 = r0.changed(r14)
            java.lang.Object r8 = r0.rememberedValue()
            if (r4 != 0) goto L405
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r8 != r4) goto L410
        L405:
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$5$1 r4 = new androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$5$1
            r4.<init>(r14)
            r8 = r4
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r0.updateRememberedValue(r8)
        L410:
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r4 = 0
            r9 = 0
            r10 = 1
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r1, r4, r8, r10, r9)
            r8 = 1237936755(0x49c96a73, float:1649998.4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r8, r15)
            r8 = 1048576(0x100000, float:1.469368E-39)
            if (r7 <= r8) goto L42c
            boolean r7 = r0.changed(r3)
            if (r7 != 0) goto L430
        L42c:
            r7 = r12 & r21
            if (r7 != r8) goto L432
        L430:
            r15 = 1
            goto L433
        L432:
            r15 = r4
        L433:
            r7 = r12 & 112(0x70, float:1.57E-43)
            r8 = 32
            if (r7 == r8) goto L446
            r7 = r12 & 64
            if (r7 == 0) goto L444
            boolean r7 = r0.changedInstance(r2)
            if (r7 == 0) goto L444
            goto L446
        L444:
            r9 = r4
            goto L447
        L446:
            r9 = 1
        L447:
            r4 = r15 | r9
            java.lang.Object r7 = r0.rememberedValue()
            if (r4 != 0) goto L457
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r7 != r4) goto L462
        L457:
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$6$1 r4 = new androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$6$1
            r4.<init>(r3, r2)
            r7 = r4
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r0.updateRememberedValue(r7)
        L462:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.ui.Modifier r16 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r1, r7)
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7 r1 = new androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7
            r52 = r1
            r53 = r31
            r54 = r48
            r55 = r11
            r56 = r3
            r57 = r50
            r58 = r49
            r59 = r63
            r52.<init>(r53, r54, r55, r56, r57, r58, r59)
            r4 = 54
            r7 = -692668920(0xffffffffd6b6b608, float:-1.0044647E14)
            r8 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r7, r8, r1, r0, r4)
            r25 = r1
            kotlin.jvm.functions.Function2 r25 = (kotlin.jvm.functions.Function2) r25
            int r1 = r12 >> 21
            r4 = r1 & 112(0x70, float:1.57E-43)
            r7 = 12582912(0xc00000, float:1.7632415E-38)
            r4 = r4 | r7
            r1 = r1 & 896(0x380, float:1.256E-42)
            r1 = r1 | r4
            int r4 = r13 << 9
            r7 = r4 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r7
            r7 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r7
            r27 = r1 | r4
            r28 = 96
            r23 = 0
            r24 = 0
            r17 = r6
            r18 = r33
            r20 = r29
            r22 = r61
            r26 = r0
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r16, r17, r18, r20, r22, r23, r24, r25, r26, r27, r28)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L4bf
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4bf:
            r14 = r61
            r7 = r3
            r9 = r6
            r15 = r11
            r12 = r29
            r16 = r31
            r8 = r32
            r10 = r33
            r6 = r60
        L4ce:
            androidx.compose.runtime.ScopeUpdateScope r4 = r0.endRestartGroup()
            if (r4 == 0) goto L4f8
            androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$8 r21 = new androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$8
            r0 = r21
            r1 = r47
            r2 = r48
            r3 = r49
            r46 = r4
            r4 = r50
            r5 = r51
            r17 = r63
            r18 = r65
            r19 = r66
            r20 = r67
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r14, r15, r16, r17, r18, r19, r20)
            r0 = r21
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r46
            r1.updateScope(r0)
        L4f8:
            return
    }

    /* renamed from: Scrim-3J-VO9M  reason: not valid java name */
    private static final void m1924Scrim3JVO9M(long r22, kotlin.jvm.functions.Function0<kotlin.Unit> r24, boolean r25, androidx.compose.runtime.Composer r26, int r27) {
            r1 = r22
            r3 = r24
            r4 = r25
            r5 = r27
            r0 = 951870469(0x38bc6405, float:8.983169E-5)
            r6 = r26
            androidx.compose.runtime.Composer r14 = r6.startRestartGroup(r0)
            java.lang.String r6 = "C(Scrim)P(0:c#ui.graphics.Color)410@18376L87,411@18489L29,426@19112L79,426@19062L129:ModalBottomSheet.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r6)
            r6 = r5 & 6
            if (r6 != 0) goto L25
            boolean r6 = r14.changed(r1)
            if (r6 == 0) goto L22
            r6 = 4
            goto L23
        L22:
            r6 = 2
        L23:
            r6 = r6 | r5
            goto L26
        L25:
            r6 = r5
        L26:
            r7 = r5 & 48
            r13 = 32
            if (r7 != 0) goto L37
            boolean r7 = r14.changedInstance(r3)
            if (r7 == 0) goto L34
            r7 = r13
            goto L36
        L34:
            r7 = 16
        L36:
            r6 = r6 | r7
        L37:
            r7 = r5 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L47
            boolean r7 = r14.changed(r4)
            if (r7 == 0) goto L44
            r7 = 256(0x100, float:3.59E-43)
            goto L46
        L44:
            r7 = 128(0x80, float:1.8E-43)
        L46:
            r6 = r6 | r7
        L47:
            r12 = r6
            r6 = r12 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r6 != r7) goto L5a
            boolean r6 = r14.getSkipping()
            if (r6 != 0) goto L55
            goto L5a
        L55:
            r14.skipToGroupEnd()
            goto L16f
        L5a:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L66
            r6 = -1
            java.lang.String r7 = "androidx.compose.material3.Scrim (ModalBottomSheet.kt:407)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r12, r6, r7)
        L66:
            r6 = 16
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 == 0) goto L166
            if (r4 == 0) goto L71
            r6 = 1065353216(0x3f800000, float:1.0)
            goto L72
        L71:
            r6 = 0
        L72:
            androidx.compose.animation.core.TweenSpec r7 = new androidx.compose.animation.core.TweenSpec
            r20 = 7
            r21 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r16 = r7
            r16.<init>(r17, r18, r19, r20, r21)
            androidx.compose.animation.core.AnimationSpec r7 = (androidx.compose.animation.core.AnimationSpec) r7
            r16 = 48
            r17 = 28
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = r14
            r18 = r12
            r12 = r16
            r15 = r13
            r13 = r17
            androidx.compose.runtime.State r6 = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(r6, r7, r8, r9, r10, r11, r12, r13)
            androidx.compose.material3.internal.Strings$Companion r7 = androidx.compose.material3.internal.Strings.Companion
            int r7 = androidx.compose.ui.R.string.close_sheet
            int r7 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r7)
            r8 = 0
            java.lang.String r7 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r7, r14, r8)
            r9 = -1785653838(0xffffffff959115b2, float:-5.859926E-26)
            r14.startReplaceGroup(r9)
            java.lang.String r9 = "414@18629L44,415@18730L263"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r9)
            r9 = 0
            java.lang.String r10 = "CC(remember):ModalBottomSheet.kt#9igjgp"
            r11 = 1
            if (r4 == 0) goto L11e
            androidx.compose.ui.Modifier$Companion r12 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r12 = (androidx.compose.ui.Modifier) r12
            r13 = -1785652017(0xffffffff95911ccf, float:-5.8610486E-26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r13, r10)
            r13 = r18 & 112(0x70, float:1.57E-43)
            if (r13 != r15) goto Lc7
            r16 = r11
            goto Lc9
        Lc7:
            r16 = r8
        Lc9:
            java.lang.Object r8 = r14.rememberedValue()
            if (r16 != 0) goto Ld7
            androidx.compose.runtime.Composer$Companion r16 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r16.getEmpty()
            if (r8 != r0) goto Le2
        Ld7:
            androidx.compose.material3.ModalBottomSheetKt$Scrim$dismissSheet$1$1 r0 = new androidx.compose.material3.ModalBottomSheetKt$Scrim$dismissSheet$1$1
            r0.<init>(r3, r9)
            r8 = r0
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r14.updateRememberedValue(r8)
        Le2:
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r12, r3, r8)
            r8 = -1785648566(0xffffffff95912a4a, float:-5.8631754E-26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r8, r10)
            boolean r8 = r14.changed(r7)
            if (r13 != r15) goto Lf9
            r12 = r11
            goto Lfa
        Lf9:
            r12 = 0
        Lfa:
            r8 = r8 | r12
            java.lang.Object r12 = r14.rememberedValue()
            if (r8 != 0) goto L109
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r12 != r8) goto L114
        L109:
            androidx.compose.material3.ModalBottomSheetKt$Scrim$dismissSheet$2$1 r8 = new androidx.compose.material3.ModalBottomSheetKt$Scrim$dismissSheet$2$1
            r8.<init>(r7, r3)
            r12 = r8
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            r14.updateRememberedValue(r12)
        L114:
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r0, r11, r12)
            goto L122
        L11e:
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
        L122:
            r14.endReplaceGroup()
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            r8 = 0
            androidx.compose.ui.Modifier r7 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r7, r8, r11, r9)
            androidx.compose.ui.Modifier r0 = r7.then(r0)
            r7 = -1785636526(0xffffffff95915952, float:-5.8705956E-26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r7, r10)
            r7 = r18 & 14
            r8 = 4
            if (r7 != r8) goto L13e
            goto L13f
        L13e:
            r11 = 0
        L13f:
            boolean r7 = r14.changed(r6)
            r7 = r7 | r11
            java.lang.Object r8 = r14.rememberedValue()
            if (r7 != 0) goto L152
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r8 != r7) goto L15d
        L152:
            androidx.compose.material3.ModalBottomSheetKt$Scrim$1$1 r7 = new androidx.compose.material3.ModalBottomSheetKt$Scrim$1$1
            r7.<init>(r1, r6)
            r8 = r7
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r14.updateRememberedValue(r8)
        L15d:
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r6 = 0
            androidx.compose.foundation.CanvasKt.Canvas(r0, r8, r14, r6)
        L166:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L16f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L16f:
            androidx.compose.runtime.ScopeUpdateScope r6 = r14.endRestartGroup()
            if (r6 == 0) goto L188
            androidx.compose.material3.ModalBottomSheetKt$Scrim$2 r7 = new androidx.compose.material3.ModalBottomSheetKt$Scrim$2
            r0 = r7
            r1 = r22
            r3 = r24
            r4 = r25
            r5 = r27
            r0.<init>(r1, r3, r4, r5)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r6.updateScope(r7)
        L188:
            return
    }

    private static final float Scrim_3J_VO9M$lambda$10(androidx.compose.runtime.State<java.lang.Float> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    /* renamed from: access$Scrim-3J-VO9M  reason: not valid java name */
    public static final /* synthetic */ void m1925access$Scrim3JVO9M(long r0, kotlin.jvm.functions.Function0 r2, boolean r3, androidx.compose.runtime.Composer r4, int r5) {
            m1924Scrim3JVO9M(r0, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ float access$Scrim_3J_VO9M$lambda$10(androidx.compose.runtime.State r0) {
            float r0 = Scrim_3J_VO9M$lambda$10(r0)
            return r0
    }

    public static final /* synthetic */ float access$calculatePredictiveBackScaleX(androidx.compose.ui.graphics.GraphicsLayerScope r0, float r1) {
            float r0 = calculatePredictiveBackScaleX(r0, r1)
            return r0
    }

    public static final /* synthetic */ float access$calculatePredictiveBackScaleY(androidx.compose.ui.graphics.GraphicsLayerScope r0, float r1) {
            float r0 = calculatePredictiveBackScaleY(r0, r1)
            return r0
    }

    public static final /* synthetic */ long access$getPredictiveBackChildTransformOrigin$p() {
            long r0 = androidx.compose.material3.ModalBottomSheetKt.PredictiveBackChildTransformOrigin
            return r0
    }

    private static final float calculatePredictiveBackScaleX(androidx.compose.ui.graphics.GraphicsLayerScope r4, float r5) {
            long r0 = r4.mo4027getSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r0)
            boolean r1 = java.lang.Float.isNaN(r0)
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 != 0) goto L26
            r1 = 0
            int r3 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r3 != 0) goto L16
            goto L26
        L16:
            float r3 = androidx.compose.material3.ModalBottomSheetKt.PredictiveBackMaxScaleXDistance
            float r4 = r4.mo373toPx0680j_4(r3)
            float r4 = java.lang.Math.min(r4, r0)
            float r4 = androidx.compose.ui.util.MathHelpersKt.lerp(r1, r4, r5)
            float r4 = r4 / r0
            float r2 = r2 - r4
        L26:
            return r2
    }

    private static final float calculatePredictiveBackScaleY(androidx.compose.ui.graphics.GraphicsLayerScope r4, float r5) {
            long r0 = r4.mo4027getSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r0)
            boolean r1 = java.lang.Float.isNaN(r0)
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 != 0) goto L26
            r1 = 0
            int r3 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r3 != 0) goto L16
            goto L26
        L16:
            float r3 = androidx.compose.material3.ModalBottomSheetKt.PredictiveBackMaxScaleYDistance
            float r4 = r4.mo373toPx0680j_4(r3)
            float r4 = java.lang.Math.min(r4, r0)
            float r4 = androidx.compose.ui.util.MathHelpersKt.lerp(r1, r4, r5)
            float r4 = r4 / r0
            float r2 = r2 - r4
        L26:
            return r2
    }

    public static final androidx.compose.material3.SheetState rememberModalBottomSheetState(boolean r9, kotlin.jvm.functions.Function1<? super androidx.compose.material3.SheetValue, java.lang.Boolean> r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
            java.lang.String r0 = "C(rememberModalBottomSheetState)P(1)400@18058L160:ModalBottomSheet.kt#uh7d8r"
            r1 = -778250030(0xffffffffd19cd8d2, float:-8.420657E10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r0)
            r0 = r13 & 1
            if (r0 == 0) goto Ld
            r9 = 0
        Ld:
            r2 = r9
            r9 = r13 & 2
            if (r9 == 0) goto L17
            androidx.compose.material3.ModalBottomSheetKt$rememberModalBottomSheetState$1 r9 = androidx.compose.material3.ModalBottomSheetKt$rememberModalBottomSheetState$1.INSTANCE
            r10 = r9
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
        L17:
            r3 = r10
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L24
            r9 = -1
            java.lang.String r10 = "androidx.compose.material3.rememberModalBottomSheetState (ModalBottomSheet.kt:400)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r12, r9, r10)
        L24:
            androidx.compose.material3.SheetValue r4 = androidx.compose.material3.SheetValue.Hidden
            r9 = r12 & 14
            r9 = r9 | 384(0x180, float:5.38E-43)
            r10 = r12 & 112(0x70, float:1.57E-43)
            r7 = r9 | r10
            r8 = 8
            r5 = 0
            r6 = r11
            androidx.compose.material3.SheetState r9 = androidx.compose.material3.SheetDefaultsKt.rememberSheetState(r2, r3, r4, r5, r6, r7, r8)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L3f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3f:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            return r9
    }
}
