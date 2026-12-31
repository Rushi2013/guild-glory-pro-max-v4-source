package androidx.compose.material3;
/* compiled from: Tooltip.android.kt */
@kotlin.Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ao\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0093\u0001\u0010\u0014\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010¢\u0006\u0002\b\u00112\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010¢\u0006\u0002\b\u00112\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001aH\u0010\u001c\u001a\u00020\u001d*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010&H\u0003ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006)"}, d2 = {"PlainTooltip", "", "Landroidx/compose/material3/TooltipScope;", "modifier", "Landroidx/compose/ui/Modifier;", "caretSize", "Landroidx/compose/ui/unit/DpSize;", "shape", "Landroidx/compose/ui/graphics/Shape;", "contentColor", "Landroidx/compose/ui/graphics/Color;", "containerColor", "tonalElevation", "Landroidx/compose/ui/unit/Dp;", "shadowElevation", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "PlainTooltip-7QI4Sbk", "(Landroidx/compose/material3/TooltipScope;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "RichTooltip", "title", "action", "colors", "Landroidx/compose/material3/RichTooltipColors;", "text", "RichTooltip-yDvdmqw", "(Landroidx/compose/material3/TooltipScope;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/RichTooltipColors;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "drawCaretWithPath", "Landroidx/compose/ui/draw/DrawResult;", "Landroidx/compose/ui/draw/CacheDrawScope;", "caretType", "Landroidx/compose/material3/CaretType;", "density", "Landroidx/compose/ui/unit/Density;", "configuration", "Landroid/content/res/Configuration;", "anchorLayoutCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "drawCaretWithPath-JKu-mZY", "(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/material3/CaretType;Landroidx/compose/ui/unit/Density;Landroid/content/res/Configuration;JJLandroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/draw/DrawResult;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Tooltip_androidKt {
    /* renamed from: PlainTooltip-7QI4Sbk  reason: not valid java name */
    public static final void m2524PlainTooltip7QI4Sbk(androidx.compose.material3.TooltipScope r33, androidx.compose.ui.Modifier r34, long r35, androidx.compose.ui.graphics.Shape r37, long r38, long r40, float r42, float r43, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r44, androidx.compose.runtime.Composer r45, int r46, int r47) {
            r1 = r33
            r12 = r44
            r13 = r46
            r14 = r47
            r0 = 1407069716(0x53de2e14, float:1.9085116E12)
            r2 = r45
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(PlainTooltip)P(4,0:c#ui.unit.DpSize,6,3:c#ui.graphics.Color,1:c#ui.graphics.Color,7:c#ui.unit.Dp,5:c#ui.unit.Dp)208@8412L26,209@8482L24,211@8552L26,96@3876L606,90@3685L797:Tooltip.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r14
            if (r3 == 0) goto L1e
            r3 = r13 | 6
            goto L37
        L1e:
            r3 = r13 & 6
            if (r3 != 0) goto L36
            r3 = r13 & 8
            if (r3 != 0) goto L2b
            boolean r3 = r2.changed(r1)
            goto L2f
        L2b:
            boolean r3 = r2.changedInstance(r1)
        L2f:
            if (r3 == 0) goto L33
            r3 = 4
            goto L34
        L33:
            r3 = 2
        L34:
            r3 = r3 | r13
            goto L37
        L36:
            r3 = r13
        L37:
            r4 = r14 & 1
            if (r4 == 0) goto L3e
            r3 = r3 | 48
            goto L51
        L3e:
            r5 = r13 & 48
            if (r5 != 0) goto L51
            r5 = r34
            boolean r6 = r2.changed(r5)
            if (r6 == 0) goto L4d
            r6 = 32
            goto L4f
        L4d:
            r6 = 16
        L4f:
            r3 = r3 | r6
            goto L53
        L51:
            r5 = r34
        L53:
            r6 = r13 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L6a
            r6 = r14 & 2
            r8 = r35
            if (r6 != 0) goto L66
            boolean r6 = r2.changed(r8)
            if (r6 == 0) goto L66
            r6 = 256(0x100, float:3.59E-43)
            goto L68
        L66:
            r6 = 128(0x80, float:1.8E-43)
        L68:
            r3 = r3 | r6
            goto L6c
        L6a:
            r8 = r35
        L6c:
            r6 = r13 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L85
            r6 = r14 & 4
            if (r6 != 0) goto L7f
            r6 = r37
            boolean r10 = r2.changed(r6)
            if (r10 == 0) goto L81
            r10 = 2048(0x800, float:2.87E-42)
            goto L83
        L7f:
            r6 = r37
        L81:
            r10 = 1024(0x400, float:1.435E-42)
        L83:
            r3 = r3 | r10
            goto L87
        L85:
            r6 = r37
        L87:
            r10 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto La0
            r10 = r14 & 8
            if (r10 != 0) goto L9a
            r10 = r38
            boolean r15 = r2.changed(r10)
            if (r15 == 0) goto L9c
            r15 = 16384(0x4000, float:2.2959E-41)
            goto L9e
        L9a:
            r10 = r38
        L9c:
            r15 = 8192(0x2000, float:1.148E-41)
        L9e:
            r3 = r3 | r15
            goto La2
        La0:
            r10 = r38
        La2:
            r15 = 196608(0x30000, float:2.75506E-40)
            r16 = r13 & r15
            if (r16 != 0) goto Lbc
            r16 = r14 & 16
            r7 = r40
            if (r16 != 0) goto Lb7
            boolean r16 = r2.changed(r7)
            if (r16 == 0) goto Lb7
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb9
        Lb7:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb9:
            r3 = r3 | r16
            goto Lbe
        Lbc:
            r7 = r40
        Lbe:
            r16 = r14 & 32
            r17 = 1572864(0x180000, float:2.204052E-39)
            if (r16 == 0) goto Lc9
            r3 = r3 | r17
            r9 = r42
            goto Ldc
        Lc9:
            r17 = r13 & r17
            r9 = r42
            if (r17 != 0) goto Ldc
            boolean r18 = r2.changed(r9)
            if (r18 == 0) goto Ld8
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto Lda
        Ld8:
            r18 = 524288(0x80000, float:7.34684E-40)
        Lda:
            r3 = r3 | r18
        Ldc:
            r18 = r14 & 64
            r19 = 12582912(0xc00000, float:1.7632415E-38)
            if (r18 == 0) goto Le7
            r3 = r3 | r19
            r15 = r43
            goto Lfa
        Le7:
            r20 = r13 & r19
            r15 = r43
            if (r20 != 0) goto Lfa
            boolean r21 = r2.changed(r15)
            if (r21 == 0) goto Lf6
            r21 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf8
        Lf6:
            r21 = 4194304(0x400000, float:5.877472E-39)
        Lf8:
            r3 = r3 | r21
        Lfa:
            r0 = r14 & 128(0x80, float:1.8E-43)
            r22 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto L103
            r3 = r3 | r22
            goto L113
        L103:
            r0 = r13 & r22
            if (r0 != 0) goto L113
            boolean r0 = r2.changedInstance(r12)
            if (r0 == 0) goto L110
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            goto L112
        L110:
            r0 = 33554432(0x2000000, float:9.403955E-38)
        L112:
            r3 = r3 | r0
        L113:
            r0 = 38347923(0x2492493, float:1.4777644E-37)
            r0 = r0 & r3
            r5 = 38347922(0x2492492, float:1.4777643E-37)
            if (r0 != r5) goto L130
            boolean r0 = r2.getSkipping()
            if (r0 != 0) goto L123
            goto L130
        L123:
            r2.skipToGroupEnd()
            r3 = r34
            r4 = r35
            r13 = r9
            r28 = r15
            r8 = r7
            goto L2f8
        L130:
            r2.startDefaults()
            r0 = r13 & 1
            r22 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L16a
            boolean r0 = r2.getDefaultsInvalid()
            if (r0 == 0) goto L141
            goto L16a
        L141:
            r2.skipToGroupEnd()
            r0 = r14 & 2
            if (r0 == 0) goto L14a
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
        L14a:
            r0 = r14 & 4
            if (r0 == 0) goto L150
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L150:
            r0 = r14 & 8
            if (r0 == 0) goto L156
            r3 = r3 & r22
        L156:
            r0 = r14 & 16
            if (r0 == 0) goto L15e
            r0 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r0
        L15e:
            r0 = r34
            r5 = r9
            r28 = r15
            r15 = r3
            r8 = r7
            r7 = 0
            r3 = r35
            goto L1cd
        L16a:
            if (r4 == 0) goto L171
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L173
        L171:
            r0 = r34
        L173:
            r4 = r14 & 2
            if (r4 == 0) goto L180
            androidx.compose.ui.unit.DpSize$Companion r4 = androidx.compose.ui.unit.DpSize.Companion
            long r24 = r4.m6406getUnspecifiedMYxV2XQ()
            r3 = r3 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L182
        L180:
            r24 = r35
        L182:
            r4 = r14 & 4
            r5 = 6
            if (r4 == 0) goto L190
            androidx.compose.material3.TooltipDefaults r4 = androidx.compose.material3.TooltipDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r4 = r4.getPlainTooltipContainerShape(r2, r5)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            goto L191
        L190:
            r4 = r6
        L191:
            r6 = r14 & 8
            if (r6 == 0) goto L19d
            androidx.compose.material3.TooltipDefaults r6 = androidx.compose.material3.TooltipDefaults.INSTANCE
            long r10 = r6.getPlainTooltipContentColor(r2, r5)
            r3 = r3 & r22
        L19d:
            r6 = r14 & 16
            if (r6 == 0) goto L1ac
            androidx.compose.material3.TooltipDefaults r6 = androidx.compose.material3.TooltipDefaults.INSTANCE
            long r5 = r6.getPlainTooltipContainerColor(r2, r5)
            r7 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r7
            goto L1ad
        L1ac:
            r5 = r7
        L1ad:
            r7 = 0
            if (r16 == 0) goto L1b6
            float r8 = (float) r7
            float r8 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
            goto L1b7
        L1b6:
            r8 = r9
        L1b7:
            if (r18 == 0) goto L1c2
            float r9 = (float) r7
            float r9 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            r15 = r3
            r28 = r9
            goto L1c5
        L1c2:
            r28 = r15
            r15 = r3
        L1c5:
            r31 = r5
            r6 = r4
            r5 = r8
            r3 = r24
            r8 = r31
        L1cd:
            r2.endDefaults()
            boolean r16 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r16 == 0) goto L1df
            r7 = -1
            java.lang.String r13 = "androidx.compose.material3.PlainTooltip (Tooltip.android.kt:73)"
            r14 = 1407069716(0x53de2e14, float:1.9085116E12)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r15, r7, r13)
        L1df:
            r7 = -333850415(0xffffffffec19d8d1, float:-7.4395815E26)
            r2.startReplaceGroup(r7)
            java.lang.String r7 = "76@3183L7,77@3242L7,78@3281L343"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r7)
            r13 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r7 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r7 == 0) goto L1f5
            r7 = 1
            goto L1f6
        L1f5:
            r7 = 0
        L1f6:
            if (r7 == 0) goto L2a1
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r7 = (androidx.compose.runtime.CompositionLocal) r7
            r14 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r13 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r14, r13)
            java.lang.Object r7 = r2.consume(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.unit.Density r7 = (androidx.compose.ui.unit.Density) r7
            androidx.compose.runtime.ProvidableCompositionLocal r13 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration()
            androidx.compose.runtime.CompositionLocal r13 = (androidx.compose.runtime.CompositionLocal) r13
            r42 = r5
            java.lang.String r5 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r14, r5)
            java.lang.Object r5 = r2.consume(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            android.content.res.Configuration r5 = (android.content.res.Configuration) r5
            androidx.compose.ui.Modifier$Companion r13 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r13 = (androidx.compose.ui.Modifier) r13
            r14 = -333845325(0xffffffffec19ecb3, float:-7.443337E26)
            r43 = r6
            java.lang.String r6 = "CC(remember):Tooltip.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r14, r6)
            boolean r6 = r2.changed(r7)
            boolean r14 = r2.changedInstance(r5)
            r6 = r6 | r14
            r14 = 458752(0x70000, float:6.42848E-40)
            r14 = r14 & r15
            r16 = 196608(0x30000, float:2.75506E-40)
            r14 = r14 ^ r16
            r29 = r10
            r10 = 131072(0x20000, float:1.83671E-40)
            if (r14 <= r10) goto L24f
            boolean r11 = r2.changed(r8)
            if (r11 != 0) goto L253
        L24f:
            r11 = r15 & r16
            if (r11 != r10) goto L255
        L253:
            r10 = 1
            goto L256
        L255:
            r10 = 0
        L256:
            r6 = r6 | r10
            r10 = r15 & 896(0x380, float:1.256E-42)
            r10 = r10 ^ 384(0x180, float:5.38E-43)
            r11 = 256(0x100, float:3.59E-43)
            if (r10 <= r11) goto L265
            boolean r10 = r2.changed(r3)
            if (r10 != 0) goto L269
        L265:
            r10 = r15 & 384(0x180, float:5.38E-43)
            if (r10 != r11) goto L26c
        L269:
            r26 = 1
            goto L26e
        L26c:
            r26 = 0
        L26e:
            r6 = r6 | r26
            java.lang.Object r10 = r2.rememberedValue()
            if (r6 != 0) goto L27e
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r10 != r6) goto L293
        L27e:
            androidx.compose.material3.Tooltip_androidKt$PlainTooltip$drawCaretModifier$1$1 r6 = new androidx.compose.material3.Tooltip_androidKt$PlainTooltip$drawCaretModifier$1$1
            r34 = r6
            r35 = r7
            r36 = r5
            r37 = r8
            r39 = r3
            r34.<init>(r35, r36, r37, r39)
            r10 = r6
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r2.updateRememberedValue(r10)
        L293:
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.Modifier r5 = r1.drawCaret(r13, r10)
            androidx.compose.ui.Modifier r5 = r5.then(r0)
            goto L2a8
        L2a1:
            r42 = r5
            r43 = r6
            r29 = r10
            r5 = r0
        L2a8:
            r2.endReplaceGroup()
            androidx.compose.material3.Tooltip_androidKt$PlainTooltip$1 r6 = new androidx.compose.material3.Tooltip_androidKt$PlainTooltip$1
            r10 = r29
            r6.<init>(r10, r12)
            r7 = 54
            r13 = 1430116975(0x553dda6f, float:1.3046616E13)
            r14 = 1
            androidx.compose.runtime.internal.ComposableLambda r6 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r13, r14, r6, r2, r7)
            r24 = r6
            kotlin.jvm.functions.Function2 r24 = (kotlin.jvm.functions.Function2) r24
            int r6 = r15 >> 6
            r7 = r6 & 112(0x70, float:1.57E-43)
            r7 = r7 | r19
            int r13 = r15 >> 9
            r13 = r13 & 896(0x380, float:1.256E-42)
            r7 = r7 | r13
            r13 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r6
            r7 = r7 | r13
            r13 = 458752(0x70000, float:6.42848E-40)
            r6 = r6 & r13
            r26 = r7 | r6
            r27 = 72
            r19 = 0
            r23 = 0
            r15 = r5
            r16 = r43
            r17 = r8
            r21 = r42
            r22 = r28
            r25 = r2
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r15, r16, r17, r19, r21, r22, r23, r24, r25, r26, r27)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L2f2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2f2:
            r13 = r42
            r6 = r43
            r4 = r3
            r3 = r0
        L2f8:
            androidx.compose.runtime.ScopeUpdateScope r15 = r2.endRestartGroup()
            if (r15 == 0) goto L31b
            androidx.compose.material3.Tooltip_androidKt$PlainTooltip$2 r16 = new androidx.compose.material3.Tooltip_androidKt$PlainTooltip$2
            r0 = r16
            r1 = r33
            r2 = r3
            r3 = r4
            r5 = r6
            r6 = r10
            r10 = r13
            r11 = r28
            r12 = r44
            r13 = r46
            r14 = r47
            r0.<init>(r1, r2, r3, r5, r6, r8, r10, r11, r12, r13, r14)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L31b:
            return
    }

    /* renamed from: RichTooltip-yDvdmqw  reason: not valid java name */
    public static final void m2525RichTooltipyDvdmqw(androidx.compose.material3.TooltipScope r31, androidx.compose.ui.Modifier r32, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r33, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r34, long r35, androidx.compose.ui.graphics.Shape r37, androidx.compose.material3.RichTooltipColors r38, float r39, float r40, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r41, androidx.compose.runtime.Composer r42, int r43, int r44) {
            r1 = r31
            r11 = r41
            r12 = r43
            r13 = r44
            r0 = 1867454921(0x6f4f19c9, float:6.409457E28)
            r2 = r42
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(RichTooltip)P(3,7!1,1:c#ui.unit.DpSize,5!1,8:c#ui.unit.Dp,4:c#ui.unit.Dp)255@9959L25,257@10034L19,*148@5873L7,150@5944L11,150@5956L61,178@6991L1595,167@6622L1964:Tooltip.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r13
            if (r3 == 0) goto L1e
            r3 = r12 | 6
            goto L37
        L1e:
            r3 = r12 & 6
            if (r3 != 0) goto L36
            r3 = r12 & 8
            if (r3 != 0) goto L2b
            boolean r3 = r2.changed(r1)
            goto L2f
        L2b:
            boolean r3 = r2.changedInstance(r1)
        L2f:
            if (r3 == 0) goto L33
            r3 = 4
            goto L34
        L33:
            r3 = 2
        L34:
            r3 = r3 | r12
            goto L37
        L36:
            r3 = r12
        L37:
            r4 = r13 & 1
            if (r4 == 0) goto L3e
            r3 = r3 | 48
            goto L51
        L3e:
            r5 = r12 & 48
            if (r5 != 0) goto L51
            r5 = r32
            boolean r6 = r2.changed(r5)
            if (r6 == 0) goto L4d
            r6 = 32
            goto L4f
        L4d:
            r6 = 16
        L4f:
            r3 = r3 | r6
            goto L53
        L51:
            r5 = r32
        L53:
            r6 = r13 & 2
            if (r6 == 0) goto L5a
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L6d
        L5a:
            r7 = r12 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L6d
            r7 = r33
            boolean r8 = r2.changedInstance(r7)
            if (r8 == 0) goto L69
            r8 = 256(0x100, float:3.59E-43)
            goto L6b
        L69:
            r8 = 128(0x80, float:1.8E-43)
        L6b:
            r3 = r3 | r8
            goto L6f
        L6d:
            r7 = r33
        L6f:
            r8 = r13 & 4
            if (r8 == 0) goto L76
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L89
        L76:
            r9 = r12 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L89
            r9 = r34
            boolean r10 = r2.changedInstance(r9)
            if (r10 == 0) goto L85
            r10 = 2048(0x800, float:2.87E-42)
            goto L87
        L85:
            r10 = 1024(0x400, float:1.435E-42)
        L87:
            r3 = r3 | r10
            goto L8b
        L89:
            r9 = r34
        L8b:
            r10 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto La2
            r10 = r13 & 8
            r14 = r35
            if (r10 != 0) goto L9e
            boolean r10 = r2.changed(r14)
            if (r10 == 0) goto L9e
            r10 = 16384(0x4000, float:2.2959E-41)
            goto La0
        L9e:
            r10 = 8192(0x2000, float:1.148E-41)
        La0:
            r3 = r3 | r10
            goto La4
        La2:
            r14 = r35
        La4:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r12
            if (r10 != 0) goto Lbf
            r10 = r13 & 16
            if (r10 != 0) goto Lb8
            r10 = r37
            boolean r16 = r2.changed(r10)
            if (r16 == 0) goto Lba
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lbc
        Lb8:
            r10 = r37
        Lba:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lbc:
            r3 = r3 | r16
            goto Lc1
        Lbf:
            r10 = r37
        Lc1:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r12 & r16
            if (r16 != 0) goto Ldb
            r16 = r13 & 32
            r0 = r38
            if (r16 != 0) goto Ld6
            boolean r17 = r2.changed(r0)
            if (r17 == 0) goto Ld6
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld8
        Ld6:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld8:
            r3 = r3 | r17
            goto Ldd
        Ldb:
            r0 = r38
        Ldd:
            r17 = r13 & 64
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            if (r17 == 0) goto Le8
            r3 = r3 | r18
            r0 = r39
            goto Lfb
        Le8:
            r19 = r12 & r18
            r0 = r39
            if (r19 != 0) goto Lfb
            boolean r19 = r2.changed(r0)
            if (r19 == 0) goto Lf7
            r19 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf9
        Lf7:
            r19 = 4194304(0x400000, float:5.877472E-39)
        Lf9:
            r3 = r3 | r19
        Lfb:
            r0 = r13 & 128(0x80, float:1.8E-43)
            r19 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto L106
            r3 = r3 | r19
            r5 = r40
            goto L119
        L106:
            r19 = r12 & r19
            r5 = r40
            if (r19 != 0) goto L119
            boolean r19 = r2.changed(r5)
            if (r19 == 0) goto L115
            r19 = 67108864(0x4000000, float:1.5046328E-36)
            goto L117
        L115:
            r19 = 33554432(0x2000000, float:9.403955E-38)
        L117:
            r3 = r3 | r19
        L119:
            r5 = r13 & 256(0x100, float:3.59E-43)
            r19 = 805306368(0x30000000, float:4.656613E-10)
            if (r5 == 0) goto L122
            r3 = r3 | r19
            goto L132
        L122:
            r5 = r12 & r19
            if (r5 != 0) goto L132
            boolean r5 = r2.changedInstance(r11)
            if (r5 == 0) goto L12f
            r5 = 536870912(0x20000000, float:1.0842022E-19)
            goto L131
        L12f:
            r5 = 268435456(0x10000000, float:2.524355E-29)
        L131:
            r3 = r3 | r5
        L132:
            r5 = 306783379(0x12492493, float:6.34695E-28)
            r5 = r5 & r3
            r7 = 306783378(0x12492492, float:6.3469493E-28)
            if (r5 != r7) goto L153
            boolean r5 = r2.getSkipping()
            if (r5 != 0) goto L142
            goto L153
        L142:
            r2.skipToGroupEnd()
            r4 = r32
            r3 = r33
            r8 = r38
            r27 = r40
            r7 = r9
            r5 = r14
            r9 = r39
            goto L35e
        L153:
            r2.startDefaults()
            r5 = r12 & 1
            r7 = 6
            if (r5 == 0) goto L18c
            boolean r5 = r2.getDefaultsInvalid()
            if (r5 == 0) goto L162
            goto L18c
        L162:
            r2.skipToGroupEnd()
            r0 = r13 & 8
            if (r0 == 0) goto L16d
            r0 = -57345(0xffffffffffff1fff, float:NaN)
            r3 = r3 & r0
        L16d:
            r0 = r13 & 16
            if (r0 == 0) goto L175
            r0 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r0
        L175:
            r0 = r13 & 32
            if (r0 == 0) goto L17d
            r0 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r0
        L17d:
            r4 = r32
            r6 = r33
            r0 = r38
            r27 = r40
            r5 = r9
            r8 = r14
            r14 = r3
            r3 = r39
            goto L1ea
        L18c:
            if (r4 == 0) goto L193
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto L195
        L193:
            r4 = r32
        L195:
            r5 = 0
            if (r6 == 0) goto L19a
            r6 = r5
            goto L19c
        L19a:
            r6 = r33
        L19c:
            if (r8 == 0) goto L19f
            goto L1a0
        L19f:
            r5 = r9
        L1a0:
            r8 = r13 & 8
            if (r8 == 0) goto L1af
            androidx.compose.ui.unit.DpSize$Companion r8 = androidx.compose.ui.unit.DpSize.Companion
            long r8 = r8.m6406getUnspecifiedMYxV2XQ()
            r14 = -57345(0xffffffffffff1fff, float:NaN)
            r3 = r3 & r14
            goto L1b0
        L1af:
            r8 = r14
        L1b0:
            r14 = r13 & 16
            if (r14 == 0) goto L1be
            androidx.compose.material3.TooltipDefaults r10 = androidx.compose.material3.TooltipDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r10 = r10.getRichTooltipContainerShape(r2, r7)
            r14 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r14
        L1be:
            r14 = r13 & 32
            if (r14 == 0) goto L1cd
            androidx.compose.material3.TooltipDefaults r14 = androidx.compose.material3.TooltipDefaults.INSTANCE
            androidx.compose.material3.RichTooltipColors r14 = r14.richTooltipColors(r2, r7)
            r15 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r15
            goto L1cf
        L1cd:
            r14 = r38
        L1cf:
            if (r17 == 0) goto L1d8
            androidx.compose.material3.tokens.ElevationTokens r15 = androidx.compose.material3.tokens.ElevationTokens.INSTANCE
            float r15 = r15.m2853getLevel0D9Ej5fM()
            goto L1da
        L1d8:
            r15 = r39
        L1da:
            if (r0 == 0) goto L1e5
            androidx.compose.material3.tokens.RichTooltipTokens r0 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE
            float r0 = r0.m3151getContainerElevationD9Ej5fM()
            r27 = r0
            goto L1e7
        L1e5:
            r27 = r40
        L1e7:
            r0 = r14
            r14 = r3
            r3 = r15
        L1ea:
            r2.endDefaults()
            boolean r15 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r15 == 0) goto L1fc
            r15 = -1
            java.lang.String r7 = "androidx.compose.material3.RichTooltip (Tooltip.android.kt:147)"
            r12 = 1867454921(0x6f4f19c9, float:6.409457E28)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r14, r15, r7)
        L1fc:
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.compose.material3.SurfaceKt.getLocalAbsoluteTonalElevation()
            androidx.compose.runtime.CompositionLocal r7 = (androidx.compose.runtime.CompositionLocal) r7
            r12 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r15 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r12, r15)
            java.lang.Object r7 = r2.consume(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.unit.Dp r7 = (androidx.compose.ui.unit.Dp) r7
            float r7 = r7.m6313unboximpl()
            float r7 = r7 + r3
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            androidx.compose.material3.MaterialTheme r12 = androidx.compose.material3.MaterialTheme.INSTANCE
            r13 = 6
            androidx.compose.material3.ColorScheme r12 = r12.getColorScheme(r2, r13)
            long r16 = r0.m2079getContainerColor0d7_KjU()
            r13 = 0
            r32 = r12
            r33 = r16
            r35 = r7
            r36 = r2
            r37 = r13
            long r12 = androidx.compose.material3.ColorSchemeKt.m1607applyTonalElevationRFCenO8(r32, r33, r35, r36, r37)
            r7 = 1472746423(0x57c853b7, float:4.4052376E14)
            r2.startReplaceGroup(r7)
            java.lang.String r7 = "153@6122L7,154@6181L7,155@6220L341"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r7)
            r16 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r7 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            r39 = r3
            if (r7 == 0) goto L24e
            r7 = 1
            goto L24f
        L24e:
            r7 = 0
        L24f:
            if (r7 == 0) goto L2e3
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r7 = (androidx.compose.runtime.CompositionLocal) r7
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r3, r15)
            java.lang.Object r7 = r2.consume(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.unit.Density r7 = (androidx.compose.ui.unit.Density) r7
            androidx.compose.runtime.ProvidableCompositionLocal r16 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration()
            r28 = r10
            r10 = r16
            androidx.compose.runtime.CompositionLocal r10 = (androidx.compose.runtime.CompositionLocal) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r3, r15)
            java.lang.Object r3 = r2.consume(r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            android.content.res.Configuration r3 = (android.content.res.Configuration) r3
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r10 = (androidx.compose.ui.Modifier) r10
            r15 = 1472751513(0x57c86799, float:4.4069455E14)
            r29 = r5
            java.lang.String r5 = "CC(remember):Tooltip.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r15, r5)
            boolean r5 = r2.changed(r7)
            boolean r15 = r2.changedInstance(r3)
            r5 = r5 | r15
            boolean r15 = r2.changed(r12)
            r5 = r5 | r15
            r15 = 57344(0xe000, float:8.0356E-41)
            r15 = r15 & r14
            r15 = r15 ^ 24576(0x6000, float:3.4438E-41)
            r30 = r6
            r6 = 16384(0x4000, float:2.2959E-41)
            if (r15 <= r6) goto L2aa
            boolean r15 = r2.changed(r8)
            if (r15 != 0) goto L2ae
        L2aa:
            r15 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r15 != r6) goto L2b0
        L2ae:
            r6 = 1
            goto L2b1
        L2b0:
            r6 = 0
        L2b1:
            r5 = r5 | r6
            java.lang.Object r6 = r2.rememberedValue()
            if (r5 != 0) goto L2c0
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L2d5
        L2c0:
            androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1 r5 = new androidx.compose.material3.Tooltip_androidKt$RichTooltip$drawCaretModifier$1$1
            r32 = r5
            r33 = r7
            r34 = r3
            r35 = r12
            r37 = r8
            r32.<init>(r33, r34, r35, r37)
            r6 = r5
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r2.updateRememberedValue(r6)
        L2d5:
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.Modifier r3 = r1.drawCaret(r10, r6)
            androidx.compose.ui.Modifier r3 = r3.then(r4)
            goto L2ea
        L2e3:
            r29 = r5
            r30 = r6
            r28 = r10
            r3 = r4
        L2ea:
            r2.endReplaceGroup()
            float r5 = androidx.compose.material3.TooltipKt.getTooltipMinWidth()
            float r6 = androidx.compose.material3.TooltipKt.getRichTooltipMaxWidth()
            float r7 = androidx.compose.material3.TooltipKt.getTooltipMinHeight()
            r10 = 8
            r12 = 0
            r13 = 0
            r32 = r3
            r33 = r5
            r34 = r7
            r35 = r6
            r36 = r13
            r37 = r10
            r38 = r12
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.SizeKt.m730sizeInqDBjuR0$default(r32, r33, r34, r35, r36, r37, r38)
            long r16 = r0.m2079getContainerColor0d7_KjU()
            androidx.compose.material3.Tooltip_androidKt$RichTooltip$1 r5 = new androidx.compose.material3.Tooltip_androidKt$RichTooltip$1
            r7 = r29
            r6 = r30
            r5.<init>(r6, r7, r0, r11)
            r10 = 54
            r12 = 317290958(0x12e979ce, float:1.4734394E-27)
            r13 = 1
            androidx.compose.runtime.internal.ComposableLambda r5 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r12, r13, r5, r2, r10)
            r23 = r5
            kotlin.jvm.functions.Function2 r23 = (kotlin.jvm.functions.Function2) r23
            int r5 = r14 >> 12
            r5 = r5 & 112(0x70, float:1.57E-43)
            r5 = r5 | r18
            int r10 = r14 >> 9
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r10
            r5 = r5 | r12
            r12 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r12
            r25 = r5 | r10
            r26 = 72
            r18 = 0
            r22 = 0
            r14 = r3
            r15 = r28
            r20 = r39
            r21 = r27
            r24 = r2
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r14, r15, r16, r18, r20, r21, r22, r23, r24, r25, r26)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L357
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L357:
            r3 = r6
            r5 = r8
            r10 = r28
            r9 = r39
            r8 = r0
        L35e:
            androidx.compose.runtime.ScopeUpdateScope r14 = r2.endRestartGroup()
            if (r14 == 0) goto L37c
            androidx.compose.material3.Tooltip_androidKt$RichTooltip$2 r15 = new androidx.compose.material3.Tooltip_androidKt$RichTooltip$2
            r0 = r15
            r1 = r31
            r2 = r4
            r4 = r7
            r7 = r10
            r10 = r27
            r11 = r41
            r12 = r43
            r13 = r44
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9, r10, r11, r12, r13)
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            r14.updateScope(r15)
        L37c:
            return
    }

    /* renamed from: access$drawCaretWithPath-JKu-mZY  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.draw.DrawResult m2526access$drawCaretWithPathJKumZY(androidx.compose.ui.draw.CacheDrawScope r0, androidx.compose.material3.CaretType r1, androidx.compose.ui.unit.Density r2, android.content.res.Configuration r3, long r4, long r6, androidx.compose.ui.layout.LayoutCoordinates r8) {
            androidx.compose.ui.draw.DrawResult r0 = m2527drawCaretWithPathJKumZY(r0, r1, r2, r3, r4, r6, r8)
            return r0
    }

    /* renamed from: drawCaretWithPath-JKu-mZY  reason: not valid java name */
    private static final androidx.compose.ui.draw.DrawResult m2527drawCaretWithPathJKumZY(androidx.compose.ui.draw.CacheDrawScope r17, androidx.compose.material3.CaretType r18, androidx.compose.ui.unit.Density r19, android.content.res.Configuration r20, long r21, long r23, androidx.compose.ui.layout.LayoutCoordinates r25) {
            r0 = r19
            r1 = r25
            androidx.compose.ui.graphics.Path r2 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            if (r1 == 0) goto L138
            float r3 = androidx.compose.ui.unit.DpSize.m6395getHeightD9Ej5fM(r23)
            int r3 = r0.mo367roundToPx0680j_4(r3)
            float r4 = androidx.compose.ui.unit.DpSize.m6397getWidthD9Ej5fM(r23)
            int r4 = r0.mo367roundToPx0680j_4(r4)
            r5 = r20
            int r5 = r5.screenWidthDp
            float r5 = (float) r5
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            int r5 = r0.mo367roundToPx0680j_4(r5)
            float r6 = androidx.compose.material3.TooltipKt.getSpacingBetweenTooltipAndAnchor()
            int r0 = r0.mo367roundToPx0680j_4(r6)
            androidx.compose.ui.geometry.Rect r6 = androidx.compose.ui.layout.LayoutCoordinatesKt.boundsInWindow(r25)
            float r7 = r6.getLeft()
            float r8 = r6.getRight()
            float r6 = r6.getTop()
            float r9 = r8 + r7
            r10 = 2
            float r11 = (float) r10
            float r9 = r9 / r11
            float r12 = r8 - r7
            long r13 = r17.m3489getSizeNHjbRc()
            float r13 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r13)
            long r14 = r17.m3489getSizeNHjbRc()
            float r14 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r14)
            float r6 = r6 - r14
            float r0 = (float) r0
            float r6 = r6 - r0
            r0 = 0
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 >= 0) goto L60
            r6 = 1
            goto L61
        L60:
            r6 = 0
        L61:
            if (r6 == 0) goto L64
            r14 = r0
        L64:
            androidx.compose.material3.CaretType r15 = androidx.compose.material3.CaretType.Plain
            r10 = r18
            if (r10 != r15) goto L8f
            float r8 = r13 / r11
            float r8 = r8 + r9
            float r5 = (float) r5
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r8 <= 0) goto L79
            float r5 = r5 - r9
            float r13 = r13 - r5
            long r7 = androidx.compose.ui.geometry.OffsetKt.Offset(r13, r14)
            goto Lc9
        L79:
            long r15 = r17.m3489getSizeNHjbRc()
            float r5 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r15)
            float r5 = r5 / r11
            float r12 = r12 / r11
            float r5 = r5 - r12
            float r7 = r7 - r5
            float r0 = java.lang.Math.max(r7, r0)
            float r9 = r9 - r0
            long r7 = androidx.compose.ui.geometry.OffsetKt.Offset(r9, r14)
            goto Lc9
        L8f:
            float r10 = r9 - r7
            long r15 = androidx.compose.ui.geometry.OffsetKt.Offset(r10, r14)
            float r10 = r7 + r13
            float r5 = (float) r5
            int r10 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r10 <= 0) goto Lc8
            float r10 = r8 - r13
            float r15 = r9 - r10
            long r15 = androidx.compose.ui.geometry.OffsetKt.Offset(r15, r14)
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 >= 0) goto Lc8
            float r10 = r13 / r11
            float r7 = r7 - r10
            float r12 = r12 / r11
            float r7 = r7 + r12
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 > 0) goto Lb6
            long r7 = androidx.compose.ui.geometry.OffsetKt.Offset(r9, r14)
            goto Lc9
        Lb6:
            float r8 = r8 + r10
            float r8 = r8 - r12
            int r0 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r0 < 0) goto Lc3
            float r5 = r5 - r9
            float r13 = r13 - r5
            long r7 = androidx.compose.ui.geometry.OffsetKt.Offset(r13, r14)
            goto Lc9
        Lc3:
            long r7 = androidx.compose.ui.geometry.OffsetKt.Offset(r10, r14)
            goto Lc9
        Lc8:
            r7 = r15
        Lc9:
            if (r6 == 0) goto L102
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r7)
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
            r2.moveTo(r0, r5)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r7)
            r5 = 2
            int r4 = r4 / r5
            float r4 = (float) r4
            float r0 = r0 + r4
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
            r2.lineTo(r0, r5)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r7)
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
            float r3 = (float) r3
            float r5 = r5 - r3
            r2.lineTo(r0, r5)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r7)
            float r0 = r0 - r4
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
            r2.lineTo(r0, r3)
            r2.close()
            goto L138
        L102:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r7)
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
            r2.moveTo(r0, r5)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r7)
            r5 = 2
            int r4 = r4 / r5
            float r4 = (float) r4
            float r0 = r0 + r4
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
            r2.lineTo(r0, r5)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r7)
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
            float r3 = (float) r3
            float r5 = r5 + r3
            r2.lineTo(r0, r5)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r7)
            float r0 = r0 - r4
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
            r2.lineTo(r0, r3)
            r2.close()
        L138:
            androidx.compose.material3.Tooltip_androidKt$drawCaretWithPath$4 r0 = new androidx.compose.material3.Tooltip_androidKt$drawCaretWithPath$4
            r3 = r21
            r0.<init>(r1, r2, r3)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r1 = r17
            androidx.compose.ui.draw.DrawResult r0 = r1.onDrawWithContent(r0)
            return r0
    }
}
