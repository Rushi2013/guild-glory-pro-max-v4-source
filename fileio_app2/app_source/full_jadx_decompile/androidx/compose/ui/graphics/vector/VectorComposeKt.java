package androidx.compose.ui.graphics.vector;
/* compiled from: VectorCompose.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0085\u0001\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0002\u0010\u0013\u001a¦\u0001\u0010\u0014\u001a\u00020\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020\u00052\b\b\u0002\u0010%\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, d2 = {"Group", "", "name", "", "rotation", "", "pivotX", "pivotY", "scaleX", "scaleY", "translationX", "translationY", "clipPathData", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/ui/graphics/vector/VectorComposable;", "(Ljava/lang/String;FFFFFFFLjava/util/List;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Path", "pathData", "pathFillType", "Landroidx/compose/ui/graphics/PathFillType;", "fill", "Landroidx/compose/ui/graphics/Brush;", "fillAlpha", "stroke", "strokeAlpha", "strokeLineWidth", "strokeLineCap", "Landroidx/compose/ui/graphics/StrokeCap;", "strokeLineJoin", "Landroidx/compose/ui/graphics/StrokeJoin;", "strokeLineMiter", "trimPathStart", "trimPathEnd", "trimPathOffset", "Path-9cdaXJ4", "(Ljava/util/List;ILjava/lang/String;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Brush;FFIIFFFFLandroidx/compose/runtime/Composer;III)V", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorComposeKt {
    public static final void Group(java.lang.String r21, float r22, float r23, float r24, float r25, float r26, float r27, float r28, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> r29, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
            r10 = r30
            r11 = r32
            r12 = r33
            r0 = -213417674(0xfffffffff3478136, float:-1.5806393E31)
            r1 = r31
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(Group)P(2,5,3,4,6,7,8,9)58@2500L585:VectorCompose.kt#huu6hf"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r12 & 1
            if (r2 == 0) goto L1e
            r3 = r11 | 6
            r4 = r3
            r3 = r21
            goto L32
        L1e:
            r3 = r11 & 6
            if (r3 != 0) goto L2f
            r3 = r21
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L2c
            r4 = 4
            goto L2d
        L2c:
            r4 = 2
        L2d:
            r4 = r4 | r11
            goto L32
        L2f:
            r3 = r21
            r4 = r11
        L32:
            r5 = r12 & 2
            if (r5 == 0) goto L39
            r4 = r4 | 48
            goto L4c
        L39:
            r6 = r11 & 48
            if (r6 != 0) goto L4c
            r6 = r22
            boolean r7 = r1.changed(r6)
            if (r7 == 0) goto L48
            r7 = 32
            goto L4a
        L48:
            r7 = 16
        L4a:
            r4 = r4 | r7
            goto L4e
        L4c:
            r6 = r22
        L4e:
            r7 = r12 & 4
            if (r7 == 0) goto L55
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L68
        L55:
            r8 = r11 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L68
            r8 = r23
            boolean r9 = r1.changed(r8)
            if (r9 == 0) goto L64
            r9 = 256(0x100, float:3.59E-43)
            goto L66
        L64:
            r9 = 128(0x80, float:1.8E-43)
        L66:
            r4 = r4 | r9
            goto L6a
        L68:
            r8 = r23
        L6a:
            r9 = r12 & 8
            if (r9 == 0) goto L71
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L84
        L71:
            r13 = r11 & 3072(0xc00, float:4.305E-42)
            if (r13 != 0) goto L84
            r13 = r24
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L80
            r14 = 2048(0x800, float:2.87E-42)
            goto L82
        L80:
            r14 = 1024(0x400, float:1.435E-42)
        L82:
            r4 = r4 | r14
            goto L86
        L84:
            r13 = r24
        L86:
            r14 = r12 & 16
            if (r14 == 0) goto L8d
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto La1
        L8d:
            r15 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r15 != 0) goto La1
            r15 = r25
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto L9c
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L9e
        L9c:
            r16 = 8192(0x2000, float:1.148E-41)
        L9e:
            r4 = r4 | r16
            goto La3
        La1:
            r15 = r25
        La3:
            r16 = r12 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r16 == 0) goto Lae
            r4 = r4 | r17
            r0 = r26
            goto Lc1
        Lae:
            r17 = r11 & r17
            r0 = r26
            if (r17 != 0) goto Lc1
            boolean r18 = r1.changed(r0)
            if (r18 == 0) goto Lbd
            r18 = 131072(0x20000, float:1.83671E-40)
            goto Lbf
        Lbd:
            r18 = 65536(0x10000, float:9.1835E-41)
        Lbf:
            r4 = r4 | r18
        Lc1:
            r18 = r12 & 64
            r19 = 1572864(0x180000, float:2.204052E-39)
            if (r18 == 0) goto Lcc
            r4 = r4 | r19
            r0 = r27
            goto Ldf
        Lcc:
            r19 = r11 & r19
            r0 = r27
            if (r19 != 0) goto Ldf
            boolean r19 = r1.changed(r0)
            if (r19 == 0) goto Ldb
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto Ldd
        Ldb:
            r19 = 524288(0x80000, float:7.34684E-40)
        Ldd:
            r4 = r4 | r19
        Ldf:
            r0 = r12 & 128(0x80, float:1.8E-43)
            r19 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Lea
            r4 = r4 | r19
            r3 = r28
            goto Lfd
        Lea:
            r19 = r11 & r19
            r3 = r28
            if (r19 != 0) goto Lfd
            boolean r19 = r1.changed(r3)
            if (r19 == 0) goto Lf9
            r19 = 8388608(0x800000, float:1.1754944E-38)
            goto Lfb
        Lf9:
            r19 = 4194304(0x400000, float:5.877472E-39)
        Lfb:
            r4 = r4 | r19
        Lfd:
            r19 = 100663296(0x6000000, float:2.4074124E-35)
            r19 = r11 & r19
            if (r19 != 0) goto L119
            r3 = r12 & 256(0x100, float:3.59E-43)
            if (r3 != 0) goto L112
            r3 = r29
            boolean r19 = r1.changedInstance(r3)
            if (r19 == 0) goto L114
            r19 = 67108864(0x4000000, float:1.5046328E-36)
            goto L116
        L112:
            r3 = r29
        L114:
            r19 = 33554432(0x2000000, float:9.403955E-38)
        L116:
            r4 = r4 | r19
            goto L11b
        L119:
            r3 = r29
        L11b:
            r3 = r12 & 512(0x200, float:7.17E-43)
            r19 = 805306368(0x30000000, float:4.656613E-10)
            if (r3 == 0) goto L124
            r4 = r4 | r19
            goto L134
        L124:
            r3 = r11 & r19
            if (r3 != 0) goto L134
            boolean r3 = r1.changedInstance(r10)
            if (r3 == 0) goto L131
            r3 = 536870912(0x20000000, float:1.0842022E-19)
            goto L133
        L131:
            r3 = 268435456(0x10000000, float:2.524355E-29)
        L133:
            r4 = r4 | r3
        L134:
            r3 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r3 & r4
            r6 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r6) goto L157
            boolean r3 = r1.getSkipping()
            if (r3 != 0) goto L144
            goto L157
        L144:
            r1.skipToGroupEnd()
            r2 = r21
            r5 = r22
            r6 = r26
            r7 = r27
            r9 = r29
            r3 = r8
            r4 = r13
            r8 = r28
            goto L275
        L157:
            r1.startDefaults()
            r3 = r11 & 1
            r6 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            if (r3 == 0) goto L17d
            boolean r3 = r1.getDefaultsInvalid()
            if (r3 == 0) goto L168
            goto L17d
        L168:
            r1.skipToGroupEnd()
            r0 = r12 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L170
            r4 = r4 & r6
        L170:
            r2 = r21
            r5 = r22
            r7 = r26
            r9 = r27
            r3 = r28
        L17a:
            r0 = r29
            goto L1af
        L17d:
            if (r2 == 0) goto L182
            java.lang.String r2 = ""
            goto L184
        L182:
            r2 = r21
        L184:
            r3 = 0
            if (r5 == 0) goto L189
            r5 = r3
            goto L18b
        L189:
            r5 = r22
        L18b:
            if (r7 == 0) goto L18e
            r8 = r3
        L18e:
            if (r9 == 0) goto L191
            r13 = r3
        L191:
            r7 = 1065353216(0x3f800000, float:1.0)
            if (r14 == 0) goto L196
            r15 = r7
        L196:
            if (r16 == 0) goto L199
            goto L19b
        L199:
            r7 = r26
        L19b:
            if (r18 == 0) goto L19f
            r9 = r3
            goto L1a1
        L19f:
            r9 = r27
        L1a1:
            if (r0 == 0) goto L1a4
            goto L1a6
        L1a4:
            r3 = r28
        L1a6:
            r0 = r12 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L17a
            java.util.List r0 = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath()
            r4 = r4 & r6
        L1af:
            r1.endDefaults()
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L1c1
            r6 = -1
            java.lang.String r14 = "androidx.compose.ui.graphics.vector.Group (VectorCompose.kt:57)"
            r11 = -213417674(0xfffffffff3478136, float:-1.5806393E31)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r4, r6, r14)
        L1c1:
            androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1 r6 = androidx.compose.ui.graphics.vector.VectorComposeKt$Group$1.INSTANCE
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            r11 = -548224868(0xffffffffdf52c09c, float:-1.518631E19)
            java.lang.String r14 = "CC(ComposeNode)P(1,2)336@12596L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r11, r14)
            androidx.compose.runtime.Applier r11 = r1.getApplier()
            boolean r11 = r11 instanceof androidx.compose.ui.graphics.vector.VectorApplier
            if (r11 != 0) goto L1d8
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1d8:
            r1.startNode()
            boolean r11 = r1.getInserting()
            if (r11 == 0) goto L1e5
            r1.createNode(r6)
            goto L1e8
        L1e5:
            r1.useNode()
        L1e8:
            androidx.compose.runtime.Composer r6 = androidx.compose.runtime.Updater.m3333constructorimpl(r1)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1 r11 = androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$1.INSTANCE
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            androidx.compose.runtime.Updater.m3340setimpl(r6, r2, r11)
            java.lang.Float r11 = java.lang.Float.valueOf(r5)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2 r14 = androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$2.INSTANCE
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            androidx.compose.runtime.Updater.m3340setimpl(r6, r11, r14)
            java.lang.Float r11 = java.lang.Float.valueOf(r8)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3 r14 = androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$3.INSTANCE
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            androidx.compose.runtime.Updater.m3340setimpl(r6, r11, r14)
            java.lang.Float r11 = java.lang.Float.valueOf(r13)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4 r14 = androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$4.INSTANCE
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            androidx.compose.runtime.Updater.m3340setimpl(r6, r11, r14)
            java.lang.Float r11 = java.lang.Float.valueOf(r15)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5 r14 = androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$5.INSTANCE
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            androidx.compose.runtime.Updater.m3340setimpl(r6, r11, r14)
            java.lang.Float r11 = java.lang.Float.valueOf(r7)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6 r14 = androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$6.INSTANCE
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            androidx.compose.runtime.Updater.m3340setimpl(r6, r11, r14)
            java.lang.Float r11 = java.lang.Float.valueOf(r9)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7 r14 = androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$7.INSTANCE
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            androidx.compose.runtime.Updater.m3340setimpl(r6, r11, r14)
            java.lang.Float r11 = java.lang.Float.valueOf(r3)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8 r14 = androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$8.INSTANCE
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            androidx.compose.runtime.Updater.m3340setimpl(r6, r11, r14)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9 r11 = androidx.compose.ui.graphics.vector.VectorComposeKt$Group$2$9.INSTANCE
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            androidx.compose.runtime.Updater.m3340setimpl(r6, r0, r11)
            r6 = 541925533(0x204d209d, float:1.7374966E-19)
            java.lang.String r11 = "C72@3070L9:VectorCompose.kt#huu6hf"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r6, r11)
            int r4 = r4 >> 27
            r4 = r4 & 14
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r10.invoke(r1, r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r1.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L26c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L26c:
            r6 = r7
            r7 = r9
            r4 = r13
            r9 = r0
            r20 = r8
            r8 = r3
            r3 = r20
        L275:
            androidx.compose.runtime.ScopeUpdateScope r13 = r1.endRestartGroup()
            if (r13 == 0) goto L28f
            androidx.compose.ui.graphics.vector.VectorComposeKt$Group$4 r14 = new androidx.compose.ui.graphics.vector.VectorComposeKt$Group$4
            r0 = r14
            r1 = r2
            r2 = r5
            r5 = r15
            r10 = r30
            r11 = r32
            r12 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L28f:
            return
    }

    /* renamed from: Path-9cdaXJ4  reason: not valid java name */
    public static final void m4543Path9cdaXJ4(java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> r30, int r31, java.lang.String r32, androidx.compose.ui.graphics.Brush r33, float r34, androidx.compose.ui.graphics.Brush r35, float r36, float r37, int r38, int r39, float r40, float r41, float r42, float r43, androidx.compose.runtime.Composer r44, int r45, int r46, int r47) {
            r1 = r30
            r15 = r45
            r14 = r46
            r13 = r47
            r0 = -1478270750(0xffffffffa7e360e2, float:-6.3110197E-15)
            r2 = r44
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(Path)P(3,4:c#ui.graphics.PathFillType,2!4,10,7:c#ui.graphics.StrokeCap,8:c#ui.graphics.StrokeJoin!1,13)115@5068L876:VectorCompose.kt#huu6hf"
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
            r9 = r31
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
            r9 = r31
        L49:
            r10 = r13 & 4
            if (r10 == 0) goto L50
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L64
        L50:
            r4 = r15 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L64
            r4 = r32
            boolean r16 = r2.changed(r4)
            if (r16 == 0) goto L5f
            r16 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r16 = 128(0x80, float:1.8E-43)
        L61:
            r3 = r3 | r16
            goto L66
        L64:
            r4 = r32
        L66:
            r16 = r13 & 8
            r17 = 2048(0x800, float:2.87E-42)
            r18 = 1024(0x400, float:1.435E-42)
            if (r16 == 0) goto L71
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L85
        L71:
            r5 = r15 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L85
            r5 = r33
            boolean r20 = r2.changed(r5)
            if (r20 == 0) goto L80
            r20 = r17
            goto L82
        L80:
            r20 = r18
        L82:
            r3 = r3 | r20
            goto L87
        L85:
            r5 = r33
        L87:
            r20 = r13 & 16
            if (r20 == 0) goto L8e
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto La2
        L8e:
            r7 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto La2
            r7 = r34
            boolean r22 = r2.changed(r7)
            if (r22 == 0) goto L9d
            r22 = 16384(0x4000, float:2.2959E-41)
            goto L9f
        L9d:
            r22 = 8192(0x2000, float:1.148E-41)
        L9f:
            r3 = r3 | r22
            goto La4
        La2:
            r7 = r34
        La4:
            r22 = r13 & 32
            r23 = 196608(0x30000, float:2.75506E-40)
            if (r22 == 0) goto Laf
            r3 = r3 | r23
            r8 = r35
            goto Lc2
        Laf:
            r23 = r15 & r23
            r8 = r35
            if (r23 != 0) goto Lc2
            boolean r24 = r2.changed(r8)
            if (r24 == 0) goto Lbe
            r24 = 131072(0x20000, float:1.83671E-40)
            goto Lc0
        Lbe:
            r24 = 65536(0x10000, float:9.1835E-41)
        Lc0:
            r3 = r3 | r24
        Lc2:
            r24 = r13 & 64
            r25 = 1572864(0x180000, float:2.204052E-39)
            if (r24 == 0) goto Lcd
            r3 = r3 | r25
            r11 = r36
            goto Le0
        Lcd:
            r25 = r15 & r25
            r11 = r36
            if (r25 != 0) goto Le0
            boolean r26 = r2.changed(r11)
            if (r26 == 0) goto Ldc
            r26 = 1048576(0x100000, float:1.469368E-39)
            goto Lde
        Ldc:
            r26 = 524288(0x80000, float:7.34684E-40)
        Lde:
            r3 = r3 | r26
        Le0:
            r12 = r13 & 128(0x80, float:1.8E-43)
            r27 = 12582912(0xc00000, float:1.7632415E-38)
            if (r12 == 0) goto Leb
            r3 = r3 | r27
            r0 = r37
            goto Lfe
        Leb:
            r27 = r15 & r27
            r0 = r37
            if (r27 != 0) goto Lfe
            boolean r28 = r2.changed(r0)
            if (r28 == 0) goto Lfa
            r28 = 8388608(0x800000, float:1.1754944E-38)
            goto Lfc
        Lfa:
            r28 = 4194304(0x400000, float:5.877472E-39)
        Lfc:
            r3 = r3 | r28
        Lfe:
            r0 = r13 & 256(0x100, float:3.59E-43)
            r28 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto L109
            r3 = r3 | r28
            r4 = r38
            goto L11c
        L109:
            r28 = r15 & r28
            r4 = r38
            if (r28 != 0) goto L11c
            boolean r28 = r2.changed(r4)
            if (r28 == 0) goto L118
            r28 = 67108864(0x4000000, float:1.5046328E-36)
            goto L11a
        L118:
            r28 = 33554432(0x2000000, float:9.403955E-38)
        L11a:
            r3 = r3 | r28
        L11c:
            r4 = r13 & 512(0x200, float:7.17E-43)
            r28 = 805306368(0x30000000, float:4.656613E-10)
            if (r4 == 0) goto L127
            r3 = r3 | r28
            r5 = r39
            goto L13a
        L127:
            r28 = r15 & r28
            r5 = r39
            if (r28 != 0) goto L13a
            boolean r28 = r2.changed(r5)
            if (r28 == 0) goto L136
            r28 = 536870912(0x20000000, float:1.0842022E-19)
            goto L138
        L136:
            r28 = 268435456(0x10000000, float:2.524355E-29)
        L138:
            r3 = r3 | r28
        L13a:
            r5 = r13 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L143
            r19 = r14 | 6
            r7 = r40
            goto L159
        L143:
            r28 = r14 & 6
            r7 = r40
            if (r28 != 0) goto L157
            boolean r28 = r2.changed(r7)
            if (r28 == 0) goto L152
            r19 = 4
            goto L154
        L152:
            r19 = 2
        L154:
            r19 = r14 | r19
            goto L159
        L157:
            r19 = r14
        L159:
            r7 = r13 & 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L160
            r19 = r19 | 48
            goto L173
        L160:
            r28 = r14 & 48
            r8 = r41
            if (r28 != 0) goto L173
            boolean r28 = r2.changed(r8)
            if (r28 == 0) goto L16f
            r21 = 32
            goto L171
        L16f:
            r21 = 16
        L171:
            r19 = r19 | r21
        L173:
            r8 = r19
            r9 = r13 & 4096(0x1000, float:5.74E-42)
            if (r9 == 0) goto L17c
            r8 = r8 | 384(0x180, float:5.38E-43)
            goto L190
        L17c:
            r11 = r14 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L190
            r11 = r42
            boolean r19 = r2.changed(r11)
            if (r19 == 0) goto L18b
            r25 = 256(0x100, float:3.59E-43)
            goto L18d
        L18b:
            r25 = 128(0x80, float:1.8E-43)
        L18d:
            r8 = r8 | r25
            goto L192
        L190:
            r11 = r42
        L192:
            r11 = r13 & 8192(0x2000, float:1.148E-41)
            if (r11 == 0) goto L199
            r8 = r8 | 3072(0xc00, float:4.305E-42)
            goto L1ab
        L199:
            r13 = r14 & 3072(0xc00, float:4.305E-42)
            if (r13 != 0) goto L1ab
            r13 = r43
            boolean r19 = r2.changed(r13)
            if (r19 == 0) goto L1a6
            goto L1a8
        L1a6:
            r17 = r18
        L1a8:
            r8 = r8 | r17
            goto L1ad
        L1ab:
            r13 = r43
        L1ad:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r13 = r3 & r17
            r14 = 306783378(0x12492492, float:6.3469493E-28)
            if (r13 != r14) goto L1e3
            r13 = r8 & 1171(0x493, float:1.641E-42)
            r14 = 1170(0x492, float:1.64E-42)
            if (r13 != r14) goto L1e3
            boolean r13 = r2.getSkipping()
            if (r13 != 0) goto L1c4
            goto L1e3
        L1c4:
            r2.skipToGroupEnd()
            r6 = r31
            r3 = r32
            r4 = r33
            r5 = r34
            r14 = r35
            r7 = r36
            r8 = r37
            r9 = r38
            r10 = r39
            r11 = r40
            r12 = r41
            r13 = r42
            r18 = r43
            goto L323
        L1e3:
            if (r6 == 0) goto L1ea
            int r6 = androidx.compose.ui.graphics.vector.VectorKt.getDefaultFillType()
            goto L1ec
        L1ea:
            r6 = r31
        L1ec:
            if (r10 == 0) goto L1f1
            java.lang.String r10 = ""
            goto L1f3
        L1f1:
            r10 = r32
        L1f3:
            if (r16 == 0) goto L1f7
            r13 = 0
            goto L1f9
        L1f7:
            r13 = r33
        L1f9:
            if (r20 == 0) goto L1fe
            r16 = 1065353216(0x3f800000, float:1.0)
            goto L200
        L1fe:
            r16 = r34
        L200:
            if (r22 == 0) goto L207
            r17 = 0
            r14 = r17
            goto L209
        L207:
            r14 = r35
        L209:
            if (r24 == 0) goto L20e
            r17 = 1065353216(0x3f800000, float:1.0)
            goto L210
        L20e:
            r17 = r36
        L210:
            r18 = 0
            if (r12 == 0) goto L217
            r12 = r18
            goto L219
        L217:
            r12 = r37
        L219:
            if (r0 == 0) goto L220
            int r0 = androidx.compose.ui.graphics.vector.VectorKt.getDefaultStrokeLineCap()
            goto L222
        L220:
            r0 = r38
        L222:
            if (r4 == 0) goto L229
            int r4 = androidx.compose.ui.graphics.vector.VectorKt.getDefaultStrokeLineJoin()
            goto L22b
        L229:
            r4 = r39
        L22b:
            if (r5 == 0) goto L230
            r5 = 1082130432(0x40800000, float:4.0)
            goto L232
        L230:
            r5 = r40
        L232:
            if (r7 == 0) goto L237
            r7 = r18
            goto L239
        L237:
            r7 = r41
        L239:
            if (r9 == 0) goto L23e
            r9 = 1065353216(0x3f800000, float:1.0)
            goto L240
        L23e:
            r9 = r42
        L240:
            if (r11 == 0) goto L243
            goto L245
        L243:
            r18 = r43
        L245:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L253
            java.lang.String r11 = "androidx.compose.ui.graphics.vector.Path (VectorCompose.kt:114)"
            r15 = -1478270750(0xffffffffa7e360e2, float:-6.3110197E-15)
            androidx.compose.runtime.ComposerKt.traceEventStart(r15, r3, r8, r11)
        L253:
            androidx.compose.ui.graphics.vector.VectorComposeKt$Path$1 r3 = androidx.compose.ui.graphics.vector.VectorComposeKt$Path$1.INSTANCE
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r8 = 1886828752(0x7076b8d0, float:3.0542695E29)
            java.lang.String r11 = "CC(ComposeNode):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r8, r11)
            androidx.compose.runtime.Applier r8 = r2.getApplier()
            boolean r8 = r8 instanceof androidx.compose.ui.graphics.vector.VectorApplier
            if (r8 != 0) goto L26a
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L26a:
            r2.startNode()
            boolean r8 = r2.getInserting()
            if (r8 == 0) goto L277
            r2.createNode(r3)
            goto L27a
        L277:
            r2.useNode()
        L27a:
            androidx.compose.runtime.Composer r3 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$1 r8 = androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$1.INSTANCE
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            androidx.compose.runtime.Updater.m3340setimpl(r3, r10, r8)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$2 r8 = androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$2.INSTANCE
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            androidx.compose.runtime.Updater.m3340setimpl(r3, r1, r8)
            androidx.compose.ui.graphics.PathFillType r8 = androidx.compose.ui.graphics.PathFillType.m4115boximpl(r6)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$3 r11 = androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$3.INSTANCE
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            androidx.compose.runtime.Updater.m3340setimpl(r3, r8, r11)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$4 r8 = androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$4.INSTANCE
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            androidx.compose.runtime.Updater.m3340setimpl(r3, r13, r8)
            java.lang.Float r8 = java.lang.Float.valueOf(r16)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$5 r11 = androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$5.INSTANCE
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            androidx.compose.runtime.Updater.m3340setimpl(r3, r8, r11)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$6 r8 = androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$6.INSTANCE
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            androidx.compose.runtime.Updater.m3340setimpl(r3, r14, r8)
            java.lang.Float r8 = java.lang.Float.valueOf(r17)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$7 r11 = androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$7.INSTANCE
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            androidx.compose.runtime.Updater.m3340setimpl(r3, r8, r11)
            java.lang.Float r8 = java.lang.Float.valueOf(r12)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$8 r11 = androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$8.INSTANCE
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            androidx.compose.runtime.Updater.m3340setimpl(r3, r8, r11)
            androidx.compose.ui.graphics.StrokeJoin r8 = androidx.compose.ui.graphics.StrokeJoin.m4196boximpl(r4)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$9 r11 = androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$9.INSTANCE
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            androidx.compose.runtime.Updater.m3340setimpl(r3, r8, r11)
            androidx.compose.ui.graphics.StrokeCap r8 = androidx.compose.ui.graphics.StrokeCap.m4186boximpl(r0)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$10 r11 = androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$10.INSTANCE
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            androidx.compose.runtime.Updater.m3340setimpl(r3, r8, r11)
            java.lang.Float r8 = java.lang.Float.valueOf(r5)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$11 r11 = androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$11.INSTANCE
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            androidx.compose.runtime.Updater.m3340setimpl(r3, r8, r11)
            java.lang.Float r8 = java.lang.Float.valueOf(r7)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$12 r11 = androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$12.INSTANCE
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            androidx.compose.runtime.Updater.m3340setimpl(r3, r8, r11)
            java.lang.Float r8 = java.lang.Float.valueOf(r9)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$13 r11 = androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$13.INSTANCE
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            androidx.compose.runtime.Updater.m3340setimpl(r3, r8, r11)
            java.lang.Float r8 = java.lang.Float.valueOf(r18)
            androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$14 r11 = androidx.compose.ui.graphics.vector.VectorComposeKt$Path$2$14.INSTANCE
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            androidx.compose.runtime.Updater.m3340setimpl(r3, r8, r11)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L317
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L317:
            r11 = r5
            r3 = r10
            r8 = r12
            r5 = r16
            r10 = r4
            r12 = r7
            r4 = r13
            r7 = r17
            r13 = r9
            r9 = r0
        L323:
            androidx.compose.runtime.ScopeUpdateScope r15 = r2.endRestartGroup()
            if (r15 == 0) goto L347
            androidx.compose.ui.graphics.vector.VectorComposeKt$Path$3 r19 = new androidx.compose.ui.graphics.vector.VectorComposeKt$Path$3
            r0 = r19
            r1 = r30
            r2 = r6
            r6 = r14
            r14 = r18
            r29 = r15
            r15 = r45
            r16 = r46
            r17 = r47
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r0 = r19
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r29
            r1.updateScope(r0)
        L347:
            return
    }
}
