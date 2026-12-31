package androidx.compose.material3;
/* compiled from: Scaffold.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a±\u0001\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0013\b\u0002\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\t2\u0013\b\u0002\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\t2\u0013\b\u0002\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\t2\u0013\b\u0002\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00040\u0015¢\u0006\u0002\b\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0087\u0001\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u000e2\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\t2\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00040\u0015¢\u0006\u0002\b\t2\u0011\u0010\u001b\u001a\r\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\t2\u0011\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\tH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, d2 = {"FabSpacing", "Landroidx/compose/ui/unit/Dp;", "F", "Scaffold", "", "modifier", "Landroidx/compose/ui/Modifier;", "topBar", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "bottomBar", "snackbarHost", "floatingActionButton", "floatingActionButtonPosition", "Landroidx/compose/material3/FabPosition;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "contentWindowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/PaddingValues;", "Scaffold-TvnljyQ", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IJJLandroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ScaffoldLayout", "fabPosition", "snackbar", "fab", "ScaffoldLayout-FMILGgc", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScaffoldKt {
    private static final float FabSpacing = 0.0f;

    static {
            r0 = 16
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ScaffoldKt.FabSpacing = r0
            return
    }

    /* renamed from: Scaffold-TvnljyQ  reason: not valid java name */
    public static final void m2088ScaffoldTvnljyQ(androidx.compose.ui.Modifier r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r31, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r32, int r33, long r34, long r36, androidx.compose.foundation.layout.WindowInsets r38, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.PaddingValues, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r39, androidx.compose.runtime.Composer r40, int r41, int r42) {
            r13 = r41
            r14 = r42
            r0 = -1219521777(0xffffffffb74f930f, float:-1.2372401E-5)
            r1 = r40
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(Scaffold)P(7,9!1,8,5,6:c#material3.FabPosition,1:c#ui.graphics.Color,3:c#ui.graphics.Color,4)90@4654L11,91@4704L31,92@4794L19,95@4889L74,98@5047L224,104@5347L314,96@4968L693:Scaffold.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r14 & 1
            if (r2 == 0) goto L1c
            r3 = r13 | 6
            r4 = r3
            r3 = r28
            goto L30
        L1c:
            r3 = r13 & 6
            if (r3 != 0) goto L2d
            r3 = r28
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L2a
            r4 = 4
            goto L2b
        L2a:
            r4 = 2
        L2b:
            r4 = r4 | r13
            goto L30
        L2d:
            r3 = r28
            r4 = r13
        L30:
            r5 = r14 & 2
            if (r5 == 0) goto L37
            r4 = r4 | 48
            goto L4a
        L37:
            r6 = r13 & 48
            if (r6 != 0) goto L4a
            r6 = r29
            boolean r7 = r1.changedInstance(r6)
            if (r7 == 0) goto L46
            r7 = 32
            goto L48
        L46:
            r7 = 16
        L48:
            r4 = r4 | r7
            goto L4c
        L4a:
            r6 = r29
        L4c:
            r7 = r14 & 4
            if (r7 == 0) goto L53
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r8 = r13 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L66
            r8 = r30
            boolean r9 = r1.changedInstance(r8)
            if (r9 == 0) goto L62
            r9 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r9 = 128(0x80, float:1.8E-43)
        L64:
            r4 = r4 | r9
            goto L68
        L66:
            r8 = r30
        L68:
            r9 = r14 & 8
            if (r9 == 0) goto L6f
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r10 = r13 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L82
            r10 = r31
            boolean r11 = r1.changedInstance(r10)
            if (r11 == 0) goto L7e
            r11 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r11 = 1024(0x400, float:1.435E-42)
        L80:
            r4 = r4 | r11
            goto L84
        L82:
            r10 = r31
        L84:
            r11 = r14 & 16
            if (r11 == 0) goto L8b
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r12 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L9e
            r12 = r32
            boolean r15 = r1.changedInstance(r12)
            if (r15 == 0) goto L9a
            r15 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r15 = 8192(0x2000, float:1.148E-41)
        L9c:
            r4 = r4 | r15
            goto La0
        L9e:
            r12 = r32
        La0:
            r15 = r14 & 32
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r15 == 0) goto Lab
            r4 = r4 | r16
            r0 = r33
            goto Lbe
        Lab:
            r16 = r13 & r16
            r0 = r33
            if (r16 != 0) goto Lbe
            boolean r17 = r1.changed(r0)
            if (r17 == 0) goto Lba
            r17 = 131072(0x20000, float:1.83671E-40)
            goto Lbc
        Lba:
            r17 = 65536(0x10000, float:9.1835E-41)
        Lbc:
            r4 = r4 | r17
        Lbe:
            r17 = 1572864(0x180000, float:2.204052E-39)
            r17 = r13 & r17
            if (r17 != 0) goto Lda
            r17 = r14 & 64
            r40 = r11
            r10 = r34
            if (r17 != 0) goto Ld5
            boolean r17 = r1.changed(r10)
            if (r17 == 0) goto Ld5
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld7
        Ld5:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld7:
            r4 = r4 | r17
            goto Lde
        Lda:
            r40 = r11
            r10 = r34
        Lde:
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            r18 = r13 & r17
            if (r18 != 0) goto Lf7
            r0 = r14 & 128(0x80, float:1.8E-43)
            r10 = r36
            if (r0 != 0) goto Lf3
            boolean r0 = r1.changed(r10)
            if (r0 == 0) goto Lf3
            r0 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf5
        Lf3:
            r0 = 4194304(0x400000, float:5.877472E-39)
        Lf5:
            r4 = r4 | r0
            goto Lf9
        Lf7:
            r10 = r36
        Lf9:
            r0 = 100663296(0x6000000, float:2.4074124E-35)
            r18 = r13 & r0
            if (r18 != 0) goto L115
            r0 = r14 & 256(0x100, float:3.59E-43)
            if (r0 != 0) goto L10e
            r0 = r38
            boolean r20 = r1.changed(r0)
            if (r20 == 0) goto L110
            r20 = 67108864(0x4000000, float:1.5046328E-36)
            goto L112
        L10e:
            r0 = r38
        L110:
            r20 = 33554432(0x2000000, float:9.403955E-38)
        L112:
            r4 = r4 | r20
            goto L117
        L115:
            r0 = r38
        L117:
            r0 = r14 & 512(0x200, float:7.17E-43)
            r20 = 805306368(0x30000000, float:4.656613E-10)
            if (r0 == 0) goto L120
            r4 = r4 | r20
            goto L134
        L120:
            r0 = r13 & r20
            if (r0 != 0) goto L134
            r0 = r39
            boolean r20 = r1.changedInstance(r0)
            if (r20 == 0) goto L12f
            r20 = 536870912(0x20000000, float:1.0842022E-19)
            goto L131
        L12f:
            r20 = 268435456(0x10000000, float:2.524355E-29)
        L131:
            r4 = r4 | r20
            goto L136
        L134:
            r0 = r39
        L136:
            r20 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r4 & r20
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r3) goto L159
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto L147
            goto L159
        L147:
            r1.skipToGroupEnd()
            r2 = r28
            r4 = r31
            r13 = r38
            r3 = r8
            r5 = r12
            r8 = r33
            r11 = r10
            r9 = r34
            goto L2eb
        L159:
            r1.startDefaults()
            r0 = r13 & 1
            r3 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r20 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r21 = -3670017(0xffffffffffc7ffff, float:NaN)
            if (r0 == 0) goto L194
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L170
            goto L194
        L170:
            r1.skipToGroupEnd()
            r0 = r14 & 64
            if (r0 == 0) goto L179
            r4 = r4 & r21
        L179:
            r0 = r14 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L17f
            r4 = r4 & r20
        L17f:
            r0 = r14 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L184
            r4 = r4 & r3
        L184:
            r0 = r28
            r9 = r4
            r2 = r6
            r5 = r8
            r7 = r12
            r6 = r31
            r8 = r33
            r3 = r34
        L190:
            r12 = r38
            goto L205
        L194:
            if (r2 == 0) goto L19b
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L19d
        L19b:
            r0 = r28
        L19d:
            if (r5 == 0) goto L1a6
            androidx.compose.material3.ComposableSingletons$ScaffoldKt r2 = androidx.compose.material3.ComposableSingletons$ScaffoldKt.INSTANCE
            kotlin.jvm.functions.Function2 r2 = r2.m1653getLambda1$material3_release()
            goto L1a7
        L1a6:
            r2 = r6
        L1a7:
            if (r7 == 0) goto L1b0
            androidx.compose.material3.ComposableSingletons$ScaffoldKt r5 = androidx.compose.material3.ComposableSingletons$ScaffoldKt.INSTANCE
            kotlin.jvm.functions.Function2 r5 = r5.m1654getLambda2$material3_release()
            goto L1b1
        L1b0:
            r5 = r8
        L1b1:
            if (r9 == 0) goto L1ba
            androidx.compose.material3.ComposableSingletons$ScaffoldKt r6 = androidx.compose.material3.ComposableSingletons$ScaffoldKt.INSTANCE
            kotlin.jvm.functions.Function2 r6 = r6.m1655getLambda3$material3_release()
            goto L1bc
        L1ba:
            r6 = r31
        L1bc:
            if (r40 == 0) goto L1c5
            androidx.compose.material3.ComposableSingletons$ScaffoldKt r7 = androidx.compose.material3.ComposableSingletons$ScaffoldKt.INSTANCE
            kotlin.jvm.functions.Function2 r7 = r7.m1656getLambda4$material3_release()
            goto L1c6
        L1c5:
            r7 = r12
        L1c6:
            if (r15 == 0) goto L1cf
            androidx.compose.material3.FabPosition$Companion r8 = androidx.compose.material3.FabPosition.Companion
            int r8 = r8.m1785getEndERTFSPs()
            goto L1d1
        L1cf:
            r8 = r33
        L1d1:
            r9 = r14 & 64
            r12 = 6
            if (r9 == 0) goto L1e6
            androidx.compose.material3.MaterialTheme r9 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r9 = r9.getColorScheme(r1, r12)
            long r22 = r9.m1571getBackground0d7_KjU()
            r4 = r4 & r21
            r9 = r4
            r3 = r22
            goto L1e9
        L1e6:
            r9 = r4
            r3 = r34
        L1e9:
            r15 = r14 & 128(0x80, float:1.8E-43)
            if (r15 == 0) goto L1f7
            int r10 = r9 >> 18
            r10 = r10 & 14
            long r10 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r3, r1, r10)
            r9 = r9 & r20
        L1f7:
            r15 = r14 & 256(0x100, float:3.59E-43)
            if (r15 == 0) goto L190
            androidx.compose.material3.ScaffoldDefaults r15 = androidx.compose.material3.ScaffoldDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r12 = r15.getContentWindowInsets(r1, r12)
            r15 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r9 = r9 & r15
        L205:
            r1.endDefaults()
            boolean r15 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r15 == 0) goto L217
            r15 = -1
            java.lang.String r13 = "androidx.compose.material3.Scaffold (Scaffold.kt:94)"
            r14 = -1219521777(0xffffffffb74f930f, float:-1.2372401E-5)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r9, r15, r13)
        L217:
            r13 = -1794939901(0xffffffff95036403, float:-2.6534135E-26)
            java.lang.String r14 = "CC(remember):Scaffold.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r13, r14)
            r13 = 234881024(0xe000000, float:1.5777218E-30)
            r13 = r13 & r9
            r14 = 100663296(0x6000000, float:2.4074124E-35)
            r13 = r13 ^ r14
            r15 = 67108864(0x4000000, float:1.5046328E-36)
            if (r13 <= r15) goto L233
            boolean r16 = r1.changed(r12)
            if (r16 != 0) goto L230
            goto L233
        L230:
            r37 = r10
            goto L239
        L233:
            r37 = r10
            r10 = r9 & r14
            if (r10 != r15) goto L23b
        L239:
            r10 = 1
            goto L23c
        L23b:
            r10 = 0
        L23c:
            java.lang.Object r11 = r1.rememberedValue()
            if (r10 != 0) goto L24a
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r11 != r10) goto L252
        L24a:
            androidx.compose.material3.internal.MutableWindowInsets r11 = new androidx.compose.material3.internal.MutableWindowInsets
            r11.<init>(r12)
            r1.updateRememberedValue(r11)
        L252:
            r10 = r11
            androidx.compose.material3.internal.MutableWindowInsets r10 = (androidx.compose.material3.internal.MutableWindowInsets) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r11 = -1794934695(0xffffffff95037859, float:-2.6550177E-26)
            java.lang.String r14 = "CC(remember):Scaffold.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r11, r14)
            boolean r11 = r1.changed(r10)
            r14 = 67108864(0x4000000, float:1.5046328E-36)
            if (r13 <= r14) goto L26e
            boolean r13 = r1.changed(r12)
            if (r13 != 0) goto L273
        L26e:
            r13 = 100663296(0x6000000, float:2.4074124E-35)
            r13 = r13 & r9
            if (r13 != r14) goto L275
        L273:
            r13 = 1
            goto L276
        L275:
            r13 = 0
        L276:
            r11 = r11 | r13
            java.lang.Object r13 = r1.rememberedValue()
            if (r11 != 0) goto L285
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r13 != r11) goto L290
        L285:
            androidx.compose.material3.ScaffoldKt$Scaffold$1$1 r11 = new androidx.compose.material3.ScaffoldKt$Scaffold$1$1
            r11.<init>(r10, r12)
            r13 = r11
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r1.updateRememberedValue(r13)
        L290:
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.Modifier r15 = androidx.compose.foundation.layout.WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(r0, r13)
            androidx.compose.material3.ScaffoldKt$Scaffold$2 r11 = new androidx.compose.material3.ScaffoldKt$Scaffold$2
            r28 = r11
            r29 = r8
            r30 = r2
            r31 = r39
            r32 = r6
            r33 = r7
            r34 = r10
            r35 = r5
            r28.<init>(r29, r30, r31, r32, r33, r34, r35)
            r10 = 54
            r13 = -1979205334(0xffffffff8a07b92a, float:-6.534839E-33)
            r14 = 1
            androidx.compose.runtime.internal.ComposableLambda r10 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r13, r14, r11, r1, r10)
            r24 = r10
            kotlin.jvm.functions.Function2 r24 = (kotlin.jvm.functions.Function2) r24
            int r9 = r9 >> 12
            r10 = r9 & 896(0x380, float:1.256E-42)
            r10 = r10 | r17
            r9 = r9 & 7168(0x1c00, float:1.0045E-41)
            r26 = r10 | r9
            r27 = 114(0x72, float:1.6E-43)
            r16 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r17 = r3
            r19 = r37
            r25 = r1
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r15, r16, r17, r19, r21, r22, r23, r24, r25, r26, r27)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L2e2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2e2:
            r9 = r3
            r3 = r5
            r4 = r6
            r5 = r7
            r13 = r12
            r11 = r37
            r6 = r2
            r2 = r0
        L2eb:
            androidx.compose.runtime.ScopeUpdateScope r15 = r1.endRestartGroup()
            if (r15 == 0) goto L30b
            androidx.compose.material3.ScaffoldKt$Scaffold$3 r16 = new androidx.compose.material3.ScaffoldKt$Scaffold$3
            r0 = r16
            r1 = r2
            r2 = r6
            r6 = r8
            r7 = r9
            r9 = r11
            r11 = r13
            r12 = r39
            r13 = r41
            r14 = r42
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9, r11, r12, r13, r14)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L30b:
            return
    }

    /* renamed from: ScaffoldLayout-FMILGgc  reason: not valid java name */
    private static final void m2089ScaffoldLayoutFMILGgc(int r18, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r19, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.PaddingValues, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r20, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r21, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r22, androidx.compose.foundation.layout.WindowInsets r23, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.Composer r25, int r26) {
            r8 = r26
            r0 = -975511942(0xffffffffc5dade7a, float:-7003.8096)
            r1 = r25
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(ScaffoldLayout)P(4:c#material3.FabPosition,6,1,5,3,2)139@6582L6951,139@6565L6968:Scaffold.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r8 & 6
            if (r2 != 0) goto L21
            r2 = r18
            boolean r4 = r1.changed(r2)
            if (r4 == 0) goto L1e
            r4 = 4
            goto L1f
        L1e:
            r4 = 2
        L1f:
            r4 = r4 | r8
            goto L24
        L21:
            r2 = r18
            r4 = r8
        L24:
            r5 = r8 & 48
            r6 = 32
            if (r5 != 0) goto L38
            r5 = r19
            boolean r7 = r1.changedInstance(r5)
            if (r7 == 0) goto L34
            r7 = r6
            goto L36
        L34:
            r7 = 16
        L36:
            r4 = r4 | r7
            goto L3a
        L38:
            r5 = r19
        L3a:
            r7 = r8 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L4d
            r7 = r20
            boolean r10 = r1.changedInstance(r7)
            if (r10 == 0) goto L49
            r10 = 256(0x100, float:3.59E-43)
            goto L4b
        L49:
            r10 = 128(0x80, float:1.8E-43)
        L4b:
            r4 = r4 | r10
            goto L4f
        L4d:
            r7 = r20
        L4f:
            r10 = r8 & 3072(0xc00, float:4.305E-42)
            r11 = 2048(0x800, float:2.87E-42)
            r15 = r21
            if (r10 != 0) goto L62
            boolean r10 = r1.changedInstance(r15)
            if (r10 == 0) goto L5f
            r10 = r11
            goto L61
        L5f:
            r10 = 1024(0x400, float:1.435E-42)
        L61:
            r4 = r4 | r10
        L62:
            r10 = r8 & 24576(0x6000, float:3.4438E-41)
            r14 = r22
            if (r10 != 0) goto L74
            boolean r10 = r1.changedInstance(r14)
            if (r10 == 0) goto L71
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L73
        L71:
            r10 = 8192(0x2000, float:1.148E-41)
        L73:
            r4 = r4 | r10
        L74:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r8
            r13 = 131072(0x20000, float:1.83671E-40)
            if (r10 != 0) goto L8b
            r10 = r23
            boolean r16 = r1.changed(r10)
            if (r16 == 0) goto L86
            r16 = r13
            goto L88
        L86:
            r16 = 65536(0x10000, float:9.1835E-41)
        L88:
            r4 = r4 | r16
            goto L8d
        L8b:
            r10 = r23
        L8d:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r8 & r16
            r9 = r24
            if (r16 != 0) goto La2
            boolean r17 = r1.changedInstance(r9)
            if (r17 == 0) goto L9e
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto La0
        L9e:
            r17 = 524288(0x80000, float:7.34684E-40)
        La0:
            r4 = r4 | r17
        La2:
            r17 = 599187(0x92493, float:8.3964E-40)
            r3 = r4 & r17
            r12 = 599186(0x92492, float:8.39638E-40)
            if (r3 != r12) goto Lb8
            boolean r3 = r1.getSkipping()
            if (r3 != 0) goto Lb3
            goto Lb8
        Lb3:
            r1.skipToGroupEnd()
            goto L14e
        Lb8:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Lc4
            r3 = -1
            java.lang.String r12 = "androidx.compose.material3.ScaffoldLayout (Scaffold.kt:138)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r3, r12)
        Lc4:
            r0 = 1690368138(0x64c0f88a, float:2.8477472E22)
            java.lang.String r3 = "CC(remember):Scaffold.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r3)
            r0 = r4 & 112(0x70, float:1.57E-43)
            r3 = 1
            r12 = 0
            if (r0 != r6) goto Ld4
            r0 = r3
            goto Ld5
        Ld4:
            r0 = r12
        Ld5:
            r6 = r4 & 7168(0x1c00, float:1.0045E-41)
            if (r6 != r11) goto Ldb
            r6 = r3
            goto Ldc
        Ldb:
            r6 = r12
        Ldc:
            r0 = r0 | r6
            r6 = 458752(0x70000, float:6.42848E-40)
            r6 = r6 & r4
            if (r6 != r13) goto Le4
            r6 = r3
            goto Le5
        Le4:
            r6 = r12
        Le5:
            r0 = r0 | r6
            r6 = 57344(0xe000, float:8.0356E-41)
            r6 = r6 & r4
            r11 = 16384(0x4000, float:2.2959E-41)
            if (r6 != r11) goto Lf0
            r6 = r3
            goto Lf1
        Lf0:
            r6 = r12
        Lf1:
            r0 = r0 | r6
            r6 = r4 & 14
            r11 = 4
            if (r6 != r11) goto Lf9
            r6 = r3
            goto Lfa
        Lf9:
            r6 = r12
        Lfa:
            r0 = r0 | r6
            r6 = 3670016(0x380000, float:5.142788E-39)
            r6 = r6 & r4
            r11 = 1048576(0x100000, float:1.469368E-39)
            if (r6 != r11) goto L104
            r6 = r3
            goto L105
        L104:
            r6 = r12
        L105:
            r0 = r0 | r6
            r4 = r4 & 896(0x380, float:1.256E-42)
            r6 = 256(0x100, float:3.59E-43)
            if (r4 != r6) goto L10e
            r4 = r3
            goto L10f
        L10e:
            r4 = r12
        L10f:
            r0 = r0 | r4
            java.lang.Object r4 = r1.rememberedValue()
            if (r0 != 0) goto L122
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r4 != r0) goto L11f
            goto L122
        L11f:
            r0 = r4
            r4 = r12
            goto L13c
        L122:
            androidx.compose.material3.ScaffoldKt$ScaffoldLayout$1$1 r0 = new androidx.compose.material3.ScaffoldKt$ScaffoldLayout$1$1
            r9 = r0
            r10 = r19
            r11 = r21
            r4 = r12
            r12 = r22
            r13 = r18
            r14 = r23
            r15 = r24
            r16 = r20
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1.updateRememberedValue(r0)
        L13c:
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r6 = 0
            androidx.compose.ui.layout.SubcomposeLayoutKt.SubcomposeLayout(r6, r0, r1, r4, r3)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L14e:
            androidx.compose.runtime.ScopeUpdateScope r9 = r1.endRestartGroup()
            if (r9 == 0) goto L16f
            androidx.compose.material3.ScaffoldKt$ScaffoldLayout$2 r10 = new androidx.compose.material3.ScaffoldKt$ScaffoldLayout$2
            r0 = r10
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r24
            r8 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        L16f:
            return
    }

    /* renamed from: access$ScaffoldLayout-FMILGgc  reason: not valid java name */
    public static final /* synthetic */ void m2090access$ScaffoldLayoutFMILGgc(int r0, kotlin.jvm.functions.Function2 r1, kotlin.jvm.functions.Function3 r2, kotlin.jvm.functions.Function2 r3, kotlin.jvm.functions.Function2 r4, androidx.compose.foundation.layout.WindowInsets r5, kotlin.jvm.functions.Function2 r6, androidx.compose.runtime.Composer r7, int r8) {
            m2089ScaffoldLayoutFMILGgc(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static final /* synthetic */ float access$getFabSpacing$p() {
            float r0 = androidx.compose.material3.ScaffoldKt.FabSpacing
            return r0
    }
}
