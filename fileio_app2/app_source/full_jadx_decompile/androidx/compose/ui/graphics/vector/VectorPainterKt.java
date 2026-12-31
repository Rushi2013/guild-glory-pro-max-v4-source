package androidx.compose.ui.graphics.vector;
/* compiled from: VectorPainter.kt */
@kotlin.Metadata(d1 = {"\u0000\u0092\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\u0010\t\u001a$\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0000\u001a*\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a\u0015\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0017H\u0007¢\u0006\u0002\u0010$\u001a\u0096\u0001\u0010\"\u001a\u00020\u00132\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010(\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2@\u0010)\u001a<\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b+\u0012\b\b(\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b+\u0012\b\b(\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00030*¢\u0006\u0002\b,¢\u0006\u0002\b-H\u0007ø\u0001\u0000¢\u0006\u0004\b.\u0010/\u001a \u0001\u0010\"\u001a\u00020\u00132\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010(\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u00100\u001a\u0002012@\u0010)\u001a<\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b+\u0012\b\b(\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b+\u0012\b\b(\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00030*¢\u0006\u0002\b,¢\u0006\u0002\b-H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001aD\u00104\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u001b2\b\b\u0002\u0010(\u001a\u00020\u00012\b\u00106\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u00100\u001a\u000201H\u0000ø\u0001\u0000¢\u0006\u0004\b7\u00108\u001a\u0014\u00109\u001a\u00020\u0019*\u00020\u00192\u0006\u0010:\u001a\u00020\u0005H\u0000\u001a&\u0010;\u001a\u00020\u0003*\u00020<2\u0017\u0010=\u001a\u0013\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u00030>¢\u0006\u0002\b?H\u0082\b\u001a&\u0010@\u001a\u00020\u001b*\u00020\u00152\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0002ø\u0001\u0000¢\u0006\u0004\bA\u0010B\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006C"}, d2 = {"RootGroupName", "", "RenderVectorGroup", "", "group", "Landroidx/compose/ui/graphics/vector/VectorGroup;", "configs", "", "Landroidx/compose/ui/graphics/vector/VectorConfig;", "(Landroidx/compose/ui/graphics/vector/VectorGroup;Ljava/util/Map;Landroidx/compose/runtime/Composer;II)V", "createColorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "tintColor", "Landroidx/compose/ui/graphics/Color;", "tintBlendMode", "Landroidx/compose/ui/graphics/BlendMode;", "createColorFilter-xETnrds", "(JI)Landroidx/compose/ui/graphics/ColorFilter;", "createVectorPainterFromImageVector", "Landroidx/compose/ui/graphics/vector/VectorPainter;", "density", "Landroidx/compose/ui/unit/Density;", "imageVector", "Landroidx/compose/ui/graphics/vector/ImageVector;", "root", "Landroidx/compose/ui/graphics/vector/GroupComponent;", "obtainViewportSize", "Landroidx/compose/ui/geometry/Size;", "defaultSize", "viewportWidth", "", "viewportHeight", "obtainViewportSize-Pq9zytI", "(JFF)J", "rememberVectorPainter", "image", "(Landroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/vector/VectorPainter;", "defaultWidth", "Landroidx/compose/ui/unit/Dp;", "defaultHeight", "name", "content", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/ui/graphics/vector/VectorComposable;", "rememberVectorPainter-mlNsNFs", "(FFFFLjava/lang/String;JILkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/graphics/vector/VectorPainter;", "autoMirror", "", "rememberVectorPainter-vIP8VLU", "(FFFFLjava/lang/String;JIZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/graphics/vector/VectorPainter;", "configureVectorPainter", "viewportSize", "intrinsicColorFilter", "configureVectorPainter-T4PVSW8", "(Landroidx/compose/ui/graphics/vector/VectorPainter;JJLjava/lang/String;Landroidx/compose/ui/graphics/ColorFilter;Z)Landroidx/compose/ui/graphics/vector/VectorPainter;", "createGroupComponent", "currentGroup", "mirror", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "obtainSizePx", "obtainSizePx-VpY3zN4", "(Landroidx/compose/ui/unit/Density;FF)J", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorPainterKt {
    public static final java.lang.String RootGroupName = "VectorRootGroup";

    public static final void RenderVectorGroup(androidx.compose.ui.graphics.vector.VectorGroup r22, java.util.Map<java.lang.String, ? extends androidx.compose.ui.graphics.vector.VectorConfig> r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
            r0 = r22
            r1 = r25
            r2 = r26
            r3 = -446179233(0xffffffffe567d85f, float:-6.8428625E22)
            r4 = r24
            androidx.compose.runtime.Composer r15 = r4.startRestartGroup(r3)
            java.lang.String r4 = "C(RenderVectorGroup)P(1):VectorPainter.kt#huu6hf"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r4)
            r4 = r2 & 1
            if (r4 == 0) goto L1b
            r4 = r1 | 6
            goto L2b
        L1b:
            r4 = r1 & 6
            if (r4 != 0) goto L2a
            boolean r4 = r15.changed(r0)
            if (r4 == 0) goto L27
            r4 = 4
            goto L28
        L27:
            r4 = 2
        L28:
            r4 = r4 | r1
            goto L2b
        L2a:
            r4 = r1
        L2b:
            r5 = r2 & 2
            if (r5 == 0) goto L32
            r4 = r4 | 48
            goto L45
        L32:
            r6 = r1 & 48
            if (r6 != 0) goto L45
            r6 = r23
            boolean r7 = r15.changedInstance(r6)
            if (r7 == 0) goto L41
            r7 = 32
            goto L43
        L41:
            r7 = 16
        L43:
            r4 = r4 | r7
            goto L47
        L45:
            r6 = r23
        L47:
            r7 = r4 & 19
            r8 = 18
            if (r7 != r8) goto L5b
            boolean r7 = r15.getSkipping()
            if (r7 != 0) goto L54
            goto L5b
        L54:
            r15.skipToGroupEnd()
            r3 = r6
            r1 = r15
            goto L2b1
        L5b:
            if (r5 == 0) goto L63
            java.util.Map r5 = kotlin.collections.MapsKt.emptyMap()
            r14 = r5
            goto L64
        L63:
            r14 = r6
        L64:
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L70
            r5 = -1
            java.lang.String r6 = "androidx.compose.ui.graphics.vector.RenderVectorGroup (VectorPainter.kt:430)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r4, r5, r6)
        L70:
            java.util.Iterator r3 = r22.iterator()
        L74:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L2a6
            java.lang.Object r4 = r3.next()
            androidx.compose.ui.graphics.vector.VectorNode r4 = (androidx.compose.ui.graphics.vector.VectorNode) r4
            boolean r5 = r4 instanceof androidx.compose.ui.graphics.vector.VectorPath
            if (r5 == 0) goto L194
            r5 = -23647808(0xfffffffffe9729c0, float:-1.004651E38)
            r15.startReplaceGroup(r5)
            java.lang.String r5 = "434@16086L1719"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r5)
            r17 = r4
            androidx.compose.ui.graphics.vector.VectorPath r17 = (androidx.compose.ui.graphics.vector.VectorPath) r17
            java.lang.String r4 = r17.getName()
            java.lang.Object r4 = r14.get(r4)
            androidx.compose.ui.graphics.vector.VectorConfig r4 = (androidx.compose.ui.graphics.vector.VectorConfig) r4
            if (r4 != 0) goto La6
            androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$config$1 r4 = new androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$config$1
            r4.<init>()
            androidx.compose.ui.graphics.vector.VectorConfig r4 = (androidx.compose.ui.graphics.vector.VectorConfig) r4
        La6:
            r13 = r4
            androidx.compose.ui.graphics.vector.VectorProperty$PathData r4 = androidx.compose.ui.graphics.vector.VectorProperty.PathData.INSTANCE
            androidx.compose.ui.graphics.vector.VectorProperty r4 = (androidx.compose.ui.graphics.vector.VectorProperty) r4
            java.util.List r5 = r17.getPathData()
            java.lang.Object r4 = r13.getOrDefault(r4, r5)
            java.util.List r4 = (java.util.List) r4
            int r5 = r17.m4560getPathFillTypeRgk1Os()
            java.lang.String r6 = r17.getName()
            androidx.compose.ui.graphics.vector.VectorProperty$Fill r7 = androidx.compose.ui.graphics.vector.VectorProperty.Fill.INSTANCE
            androidx.compose.ui.graphics.vector.VectorProperty r7 = (androidx.compose.ui.graphics.vector.VectorProperty) r7
            androidx.compose.ui.graphics.Brush r8 = r17.getFill()
            java.lang.Object r7 = r13.getOrDefault(r7, r8)
            androidx.compose.ui.graphics.Brush r7 = (androidx.compose.ui.graphics.Brush) r7
            androidx.compose.ui.graphics.vector.VectorProperty$FillAlpha r8 = androidx.compose.ui.graphics.vector.VectorProperty.FillAlpha.INSTANCE
            androidx.compose.ui.graphics.vector.VectorProperty r8 = (androidx.compose.ui.graphics.vector.VectorProperty) r8
            float r9 = r17.getFillAlpha()
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            java.lang.Object r8 = r13.getOrDefault(r8, r9)
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            androidx.compose.ui.graphics.vector.VectorProperty$Stroke r9 = androidx.compose.ui.graphics.vector.VectorProperty.Stroke.INSTANCE
            androidx.compose.ui.graphics.vector.VectorProperty r9 = (androidx.compose.ui.graphics.vector.VectorProperty) r9
            androidx.compose.ui.graphics.Brush r10 = r17.getStroke()
            java.lang.Object r9 = r13.getOrDefault(r9, r10)
            androidx.compose.ui.graphics.Brush r9 = (androidx.compose.ui.graphics.Brush) r9
            androidx.compose.ui.graphics.vector.VectorProperty$StrokeAlpha r10 = androidx.compose.ui.graphics.vector.VectorProperty.StrokeAlpha.INSTANCE
            androidx.compose.ui.graphics.vector.VectorProperty r10 = (androidx.compose.ui.graphics.vector.VectorProperty) r10
            float r11 = r17.getStrokeAlpha()
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            java.lang.Object r10 = r13.getOrDefault(r10, r11)
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            androidx.compose.ui.graphics.vector.VectorProperty$StrokeLineWidth r11 = androidx.compose.ui.graphics.vector.VectorProperty.StrokeLineWidth.INSTANCE
            androidx.compose.ui.graphics.vector.VectorProperty r11 = (androidx.compose.ui.graphics.vector.VectorProperty) r11
            float r12 = r17.getStrokeLineWidth()
            java.lang.Float r12 = java.lang.Float.valueOf(r12)
            java.lang.Object r11 = r13.getOrDefault(r11, r12)
            java.lang.Number r11 = (java.lang.Number) r11
            float r11 = r11.floatValue()
            int r12 = r17.m4561getStrokeLineCapKaPHkGw()
            int r16 = r17.m4562getStrokeLineJoinLxFBmk8()
            r23 = r3
            r3 = r13
            r13 = r16
            float r16 = r17.getStrokeLineMiter()
            r0 = r14
            r14 = r16
            androidx.compose.ui.graphics.vector.VectorProperty$TrimPathStart r16 = androidx.compose.ui.graphics.vector.VectorProperty.TrimPathStart.INSTANCE
            r24 = r15
            r15 = r16
            androidx.compose.ui.graphics.vector.VectorProperty r15 = (androidx.compose.ui.graphics.vector.VectorProperty) r15
            float r16 = r17.getTrimPathStart()
            java.lang.Float r1 = java.lang.Float.valueOf(r16)
            java.lang.Object r1 = r3.getOrDefault(r15, r1)
            java.lang.Number r1 = (java.lang.Number) r1
            float r15 = r1.floatValue()
            r1 = r24
            androidx.compose.ui.graphics.vector.VectorProperty$TrimPathEnd r16 = androidx.compose.ui.graphics.vector.VectorProperty.TrimPathEnd.INSTANCE
            r2 = r16
            androidx.compose.ui.graphics.vector.VectorProperty r2 = (androidx.compose.ui.graphics.vector.VectorProperty) r2
            float r16 = r17.getTrimPathEnd()
            r24 = r0
            java.lang.Float r0 = java.lang.Float.valueOf(r16)
            java.lang.Object r0 = r3.getOrDefault(r2, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            float r16 = r0.floatValue()
            androidx.compose.ui.graphics.vector.VectorProperty$TrimPathOffset r0 = androidx.compose.ui.graphics.vector.VectorProperty.TrimPathOffset.INSTANCE
            androidx.compose.ui.graphics.vector.VectorProperty r0 = (androidx.compose.ui.graphics.vector.VectorProperty) r0
            float r2 = r17.getTrimPathOffset()
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Object r0 = r3.getOrDefault(r0, r2)
            java.lang.Number r0 = (java.lang.Number) r0
            float r17 = r0.floatValue()
            r20 = 0
            r21 = 0
            r19 = 0
            r18 = r1
            androidx.compose.ui.graphics.vector.VectorComposeKt.m4543Path9cdaXJ4(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r1.endReplaceGroup()
            r0 = r22
            r3 = r23
            r14 = r24
            r2 = r26
            r15 = r1
            goto L2a2
        L194:
            r23 = r3
            r24 = r14
            r1 = r15
            boolean r0 = r4 instanceof androidx.compose.ui.graphics.vector.VectorGroup
            if (r0 == 0) goto L28f
            r0 = -21815553(0xfffffffffeb31eff, float:-1.1904638E38)
            r1.startReplaceGroup(r0)
            java.lang.String r0 = "513@19224L88,479@17944L1368"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r0)
            r0 = r4
            androidx.compose.ui.graphics.vector.VectorGroup r0 = (androidx.compose.ui.graphics.vector.VectorGroup) r0
            java.lang.String r2 = r0.getName()
            r3 = r24
            java.lang.Object r2 = r3.get(r2)
            androidx.compose.ui.graphics.vector.VectorConfig r2 = (androidx.compose.ui.graphics.vector.VectorConfig) r2
            if (r2 != 0) goto L1c0
            androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$config$2 r2 = new androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$config$2
            r2.<init>()
            androidx.compose.ui.graphics.vector.VectorConfig r2 = (androidx.compose.ui.graphics.vector.VectorConfig) r2
        L1c0:
            java.lang.String r5 = r0.getName()
            androidx.compose.ui.graphics.vector.VectorProperty$Rotation r6 = androidx.compose.ui.graphics.vector.VectorProperty.Rotation.INSTANCE
            androidx.compose.ui.graphics.vector.VectorProperty r6 = (androidx.compose.ui.graphics.vector.VectorProperty) r6
            float r7 = r0.getRotation()
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            java.lang.Object r6 = r2.getOrDefault(r6, r7)
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            androidx.compose.ui.graphics.vector.VectorProperty$ScaleX r7 = androidx.compose.ui.graphics.vector.VectorProperty.ScaleX.INSTANCE
            androidx.compose.ui.graphics.vector.VectorProperty r7 = (androidx.compose.ui.graphics.vector.VectorProperty) r7
            float r8 = r0.getScaleX()
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            java.lang.Object r7 = r2.getOrDefault(r7, r8)
            java.lang.Number r7 = (java.lang.Number) r7
            float r8 = r7.floatValue()
            androidx.compose.ui.graphics.vector.VectorProperty$ScaleY r7 = androidx.compose.ui.graphics.vector.VectorProperty.ScaleY.INSTANCE
            androidx.compose.ui.graphics.vector.VectorProperty r7 = (androidx.compose.ui.graphics.vector.VectorProperty) r7
            float r9 = r0.getScaleY()
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            java.lang.Object r7 = r2.getOrDefault(r7, r9)
            java.lang.Number r7 = (java.lang.Number) r7
            float r9 = r7.floatValue()
            androidx.compose.ui.graphics.vector.VectorProperty$TranslateX r7 = androidx.compose.ui.graphics.vector.VectorProperty.TranslateX.INSTANCE
            androidx.compose.ui.graphics.vector.VectorProperty r7 = (androidx.compose.ui.graphics.vector.VectorProperty) r7
            float r10 = r0.getTranslationX()
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            java.lang.Object r7 = r2.getOrDefault(r7, r10)
            java.lang.Number r7 = (java.lang.Number) r7
            float r10 = r7.floatValue()
            androidx.compose.ui.graphics.vector.VectorProperty$TranslateY r7 = androidx.compose.ui.graphics.vector.VectorProperty.TranslateY.INSTANCE
            androidx.compose.ui.graphics.vector.VectorProperty r7 = (androidx.compose.ui.graphics.vector.VectorProperty) r7
            float r11 = r0.getTranslationY()
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            java.lang.Object r7 = r2.getOrDefault(r7, r11)
            java.lang.Number r7 = (java.lang.Number) r7
            float r11 = r7.floatValue()
            androidx.compose.ui.graphics.vector.VectorProperty$PivotX r7 = androidx.compose.ui.graphics.vector.VectorProperty.PivotX.INSTANCE
            androidx.compose.ui.graphics.vector.VectorProperty r7 = (androidx.compose.ui.graphics.vector.VectorProperty) r7
            float r12 = r0.getPivotX()
            java.lang.Float r12 = java.lang.Float.valueOf(r12)
            java.lang.Object r7 = r2.getOrDefault(r7, r12)
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            androidx.compose.ui.graphics.vector.VectorProperty$PivotY r12 = androidx.compose.ui.graphics.vector.VectorProperty.PivotY.INSTANCE
            androidx.compose.ui.graphics.vector.VectorProperty r12 = (androidx.compose.ui.graphics.vector.VectorProperty) r12
            float r13 = r0.getPivotY()
            java.lang.Float r13 = java.lang.Float.valueOf(r13)
            java.lang.Object r12 = r2.getOrDefault(r12, r13)
            java.lang.Number r12 = (java.lang.Number) r12
            float r12 = r12.floatValue()
            androidx.compose.ui.graphics.vector.VectorProperty$PathData r13 = androidx.compose.ui.graphics.vector.VectorProperty.PathData.INSTANCE
            androidx.compose.ui.graphics.vector.VectorProperty r13 = (androidx.compose.ui.graphics.vector.VectorProperty) r13
            java.util.List r0 = r0.getClipPathData()
            java.lang.Object r0 = r2.getOrDefault(r13, r0)
            java.util.List r0 = (java.util.List) r0
            androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$1 r2 = new androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$1
            r2.<init>(r4, r3)
            r4 = 54
            r13 = 1450046638(0x566df4ae, float:6.5408787E13)
            r14 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r13, r14, r2, r1, r4)
            r13 = r2
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r15 = 805306368(0x30000000, float:4.656613E-10)
            r16 = 0
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r12
            r12 = r0
            r14 = r1
            androidx.compose.ui.graphics.vector.VectorComposeKt.Group(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r1.endReplaceGroup()
            goto L29a
        L28f:
            r3 = r24
            r0 = -20402883(0xfffffffffec8ad3d, float:-1.3337255E38)
            r1.startReplaceGroup(r0)
            r1.endReplaceGroup()
        L29a:
            r0 = r22
            r2 = r26
            r15 = r1
            r14 = r3
            r3 = r23
        L2a2:
            r1 = r25
            goto L74
        L2a6:
            r3 = r14
            r1 = r15
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L2b1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2b1:
            androidx.compose.runtime.ScopeUpdateScope r0 = r1.endRestartGroup()
            if (r0 == 0) goto L2c7
            androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$2 r1 = new androidx.compose.ui.graphics.vector.VectorPainterKt$RenderVectorGroup$2
            r2 = r22
            r4 = r25
            r5 = r26
            r1.<init>(r2, r3, r4, r5)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r0.updateScope(r1)
        L2c7:
            return
    }

    /* renamed from: configureVectorPainter-T4PVSW8  reason: not valid java name */
    public static final androidx.compose.ui.graphics.vector.VectorPainter m4553configureVectorPainterT4PVSW8(androidx.compose.ui.graphics.vector.VectorPainter r0, long r1, long r3, java.lang.String r5, androidx.compose.ui.graphics.ColorFilter r6, boolean r7) {
            r0.m4551setSizeuvyYCjk$ui_release(r1)
            r0.setAutoMirror$ui_release(r7)
            r0.setIntrinsicColorFilter$ui_release(r6)
            r0.m4552setViewportSizeuvyYCjk$ui_release(r3)
            r0.setName$ui_release(r5)
            return r0
    }

    /* renamed from: configureVectorPainter-T4PVSW8$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.graphics.vector.VectorPainter m4554configureVectorPainterT4PVSW8$default(androidx.compose.ui.graphics.vector.VectorPainter r9, long r10, long r12, java.lang.String r14, androidx.compose.ui.graphics.ColorFilter r15, boolean r16, int r17, java.lang.Object r18) {
            r0 = r17 & 4
            if (r0 == 0) goto L8
            java.lang.String r0 = "VectorRootGroup"
            r6 = r0
            goto L9
        L8:
            r6 = r14
        L9:
            r0 = r17 & 16
            if (r0 == 0) goto L10
            r0 = 0
            r8 = r0
            goto L12
        L10:
            r8 = r16
        L12:
            r1 = r9
            r2 = r10
            r4 = r12
            r7 = r15
            androidx.compose.ui.graphics.vector.VectorPainter r0 = m4553configureVectorPainterT4PVSW8(r1, r2, r4, r6, r7, r8)
            return r0
    }

    /* renamed from: createColorFilter-xETnrds  reason: not valid java name */
    private static final androidx.compose.ui.graphics.ColorFilter m4555createColorFilterxETnrds(long r2, int r4) {
            r0 = 16
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto Ld
            androidx.compose.ui.graphics.ColorFilter$Companion r0 = androidx.compose.ui.graphics.ColorFilter.Companion
            androidx.compose.ui.graphics.ColorFilter r2 = r0.m3884tintxETnrds(r2, r4)
            goto Le
        Ld:
            r2 = 0
        Le:
            return r2
    }

    public static final androidx.compose.ui.graphics.vector.GroupComponent createGroupComponent(androidx.compose.ui.graphics.vector.GroupComponent r5, androidx.compose.ui.graphics.vector.VectorGroup r6) {
            int r0 = r6.getSize()
            r1 = 0
        L5:
            if (r1 >= r0) goto Ld4
            androidx.compose.ui.graphics.vector.VectorNode r2 = r6.get(r1)
            boolean r3 = r2 instanceof androidx.compose.ui.graphics.vector.VectorPath
            if (r3 == 0) goto L7e
            androidx.compose.ui.graphics.vector.PathComponent r3 = new androidx.compose.ui.graphics.vector.PathComponent
            r3.<init>()
            androidx.compose.ui.graphics.vector.VectorPath r2 = (androidx.compose.ui.graphics.vector.VectorPath) r2
            java.util.List r4 = r2.getPathData()
            r3.setPathData(r4)
            int r4 = r2.m4560getPathFillTypeRgk1Os()
            r3.m4537setPathFillTypeoQ8Xj4U(r4)
            java.lang.String r4 = r2.getName()
            r3.setName(r4)
            androidx.compose.ui.graphics.Brush r4 = r2.getFill()
            r3.setFill(r4)
            float r4 = r2.getFillAlpha()
            r3.setFillAlpha(r4)
            androidx.compose.ui.graphics.Brush r4 = r2.getStroke()
            r3.setStroke(r4)
            float r4 = r2.getStrokeAlpha()
            r3.setStrokeAlpha(r4)
            float r4 = r2.getStrokeLineWidth()
            r3.setStrokeLineWidth(r4)
            int r4 = r2.m4561getStrokeLineCapKaPHkGw()
            r3.m4538setStrokeLineCapBeK7IIE(r4)
            int r4 = r2.m4562getStrokeLineJoinLxFBmk8()
            r3.m4539setStrokeLineJoinWw9F2mQ(r4)
            float r4 = r2.getStrokeLineMiter()
            r3.setStrokeLineMiter(r4)
            float r4 = r2.getTrimPathStart()
            r3.setTrimPathStart(r4)
            float r4 = r2.getTrimPathEnd()
            r3.setTrimPathEnd(r4)
            float r2 = r2.getTrimPathOffset()
            r3.setTrimPathOffset(r2)
            androidx.compose.ui.graphics.vector.VNode r3 = (androidx.compose.ui.graphics.vector.VNode) r3
            r5.insertAt(r1, r3)
            goto Ld0
        L7e:
            boolean r3 = r2 instanceof androidx.compose.ui.graphics.vector.VectorGroup
            if (r3 == 0) goto Ld0
            androidx.compose.ui.graphics.vector.GroupComponent r3 = new androidx.compose.ui.graphics.vector.GroupComponent
            r3.<init>()
            androidx.compose.ui.graphics.vector.VectorGroup r2 = (androidx.compose.ui.graphics.vector.VectorGroup) r2
            java.lang.String r4 = r2.getName()
            r3.setName(r4)
            float r4 = r2.getRotation()
            r3.setRotation(r4)
            float r4 = r2.getScaleX()
            r3.setScaleX(r4)
            float r4 = r2.getScaleY()
            r3.setScaleY(r4)
            float r4 = r2.getTranslationX()
            r3.setTranslationX(r4)
            float r4 = r2.getTranslationY()
            r3.setTranslationY(r4)
            float r4 = r2.getPivotX()
            r3.setPivotX(r4)
            float r4 = r2.getPivotY()
            r3.setPivotY(r4)
            java.util.List r4 = r2.getClipPathData()
            r3.setClipPathData(r4)
            createGroupComponent(r3, r2)
            androidx.compose.ui.graphics.vector.VNode r3 = (androidx.compose.ui.graphics.vector.VNode) r3
            r5.insertAt(r1, r3)
        Ld0:
            int r1 = r1 + 1
            goto L5
        Ld4:
            return r5
    }

    public static final androidx.compose.ui.graphics.vector.VectorPainter createVectorPainterFromImageVector(androidx.compose.ui.unit.Density r10, androidx.compose.ui.graphics.vector.ImageVector r11, androidx.compose.ui.graphics.vector.GroupComponent r12) {
            float r0 = r11.m4527getDefaultWidthD9Ej5fM()
            float r1 = r11.m4526getDefaultHeightD9Ej5fM()
            long r3 = m4556obtainSizePxVpY3zN4(r10, r0, r1)
            float r10 = r11.getViewportWidth()
            float r0 = r11.getViewportHeight()
            long r5 = m4557obtainViewportSizePq9zytI(r3, r10, r0)
            androidx.compose.ui.graphics.vector.VectorPainter r2 = new androidx.compose.ui.graphics.vector.VectorPainter
            r2.<init>(r12)
            java.lang.String r7 = r11.getName()
            long r0 = r11.m4529getTintColor0d7_KjU()
            int r10 = r11.m4528getTintBlendMode0nO6VwU()
            androidx.compose.ui.graphics.ColorFilter r8 = m4555createColorFilterxETnrds(r0, r10)
            boolean r9 = r11.getAutoMirror()
            androidx.compose.ui.graphics.vector.VectorPainter r10 = m4553configureVectorPainterT4PVSW8(r2, r3, r5, r7, r8, r9)
            return r10
    }

    private static final void mirror(androidx.compose.ui.graphics.drawscope.DrawScope r9, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r10) {
            long r0 = r9.mo4395getCenterF1C5BW0()
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r9.getDrawContext()
            long r3 = r2.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r5 = r2.getCanvas()
            r5.save()
            r5 = 1
            androidx.compose.ui.graphics.drawscope.DrawTransform r6 = r2.getTransform()     // Catch: java.lang.Throwable -> L33
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            r8 = 1065353216(0x3f800000, float:1.0)
            r6.mo4324scale0AR0LA0(r7, r8, r0)     // Catch: java.lang.Throwable -> L33
            r10.invoke(r9)     // Catch: java.lang.Throwable -> L33
            kotlin.jvm.internal.InlineMarker.finallyStart(r5)
            androidx.compose.ui.graphics.Canvas r9 = r2.getCanvas()
            r9.restore()
            r2.mo4318setSizeuvyYCjk(r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r5)
            return
        L33:
            r9 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r5)
            androidx.compose.ui.graphics.Canvas r10 = r2.getCanvas()
            r10.restore()
            r2.mo4318setSizeuvyYCjk(r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r5)
            throw r9
    }

    /* renamed from: obtainSizePx-VpY3zN4  reason: not valid java name */
    private static final long m4556obtainSizePxVpY3zN4(androidx.compose.ui.unit.Density r0, float r1, float r2) {
            float r1 = r0.mo373toPx0680j_4(r1)
            float r0 = r0.mo373toPx0680j_4(r2)
            long r0 = androidx.compose.ui.geometry.SizeKt.Size(r1, r0)
            return r0
    }

    /* renamed from: obtainViewportSize-Pq9zytI  reason: not valid java name */
    private static final long m4557obtainViewportSizePq9zytI(long r1, float r3, float r4) {
            boolean r0 = java.lang.Float.isNaN(r3)
            if (r0 == 0) goto La
            float r3 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r1)
        La:
            boolean r0 = java.lang.Float.isNaN(r4)
            if (r0 == 0) goto L14
            float r4 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r1)
        L14:
            long r1 = androidx.compose.ui.geometry.SizeKt.Size(r3, r4)
            return r1
    }

    public static final androidx.compose.ui.graphics.vector.VectorPainter rememberVectorPainter(androidx.compose.ui.graphics.vector.ImageVector r6, androidx.compose.runtime.Composer r7, int r8) {
            java.lang.String r0 = "C(rememberVectorPainter)172@7145L7,174@7229L215:VectorPainter.kt#huu6hf"
            r1 = 1413834416(0x544566b0, float:3.3913255E12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:171)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r0, r2)
        L14:
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r8 = (androidx.compose.runtime.CompositionLocal) r8
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            java.lang.Object r8 = r7.consume(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.ui.unit.Density r8 = (androidx.compose.ui.unit.Density) r8
            int r0 = r6.getGenId$ui_release()
            float r0 = (float) r0
            float r1 = r8.getDensity()
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r2 = (long) r0
            int r0 = java.lang.Float.floatToRawIntBits(r1)
            long r0 = (long) r0
            r4 = 32
            long r2 = r2 << r4
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            r2 = -1837470287(0xffffffff927a6db1, float:-7.9021296E-28)
            java.lang.String r3 = "CC(remember):VectorPainter.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r2, r3)
            boolean r0 = r7.changed(r0)
            java.lang.Object r1 = r7.rememberedValue()
            if (r0 != 0) goto L62
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L77
        L62:
            androidx.compose.ui.graphics.vector.GroupComponent r0 = new androidx.compose.ui.graphics.vector.GroupComponent
            r0.<init>()
            androidx.compose.ui.graphics.vector.VectorGroup r1 = r6.getRoot()
            createGroupComponent(r0, r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            androidx.compose.ui.graphics.vector.VectorPainter r1 = createVectorPainterFromImageVector(r8, r6, r0)
            r7.updateRememberedValue(r1)
        L77:
            androidx.compose.ui.graphics.vector.VectorPainter r1 = (androidx.compose.ui.graphics.vector.VectorPainter) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L85
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L85:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            return r1
    }

    @kotlin.Deprecated(message = "Replace rememberVectorPainter graphicsLayer that consumes the auto mirror flag", replaceWith = @kotlin.ReplaceWith(expression = "rememberVectorPainter(defaultWidth, defaultHeight, viewportWidth, viewportHeight, name, tintColor, tintBlendMode, false, content)", imports = {"androidx.compose.ui.graphics.vector"}))
    /* renamed from: rememberVectorPainter-mlNsNFs  reason: not valid java name */
    public static final androidx.compose.ui.graphics.vector.VectorPainter m4558rememberVectorPaintermlNsNFs(float r16, float r17, float r18, float r19, java.lang.String r20, long r21, int r23, kotlin.jvm.functions.Function4<? super java.lang.Float, ? super java.lang.Float, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
            r0 = r26
            java.lang.String r1 = "C(rememberVectorPainter)P(2:c#ui.unit.Dp,1:c#ui.unit.Dp,7,6,3,5:c#ui.graphics.Color,4:c#ui.graphics.BlendMode)86@3732L207:VectorPainter.kt#huu6hf"
            r2 = -964365210(0xffffffffc684f466, float:-17018.2)
            r15 = r25
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r1)
            r1 = r27 & 4
            r3 = 2143289344(0x7fc00000, float:NaN)
            if (r1 == 0) goto L14
            r5 = r3
            goto L16
        L14:
            r5 = r18
        L16:
            r1 = r27 & 8
            if (r1 == 0) goto L1c
            r6 = r3
            goto L1e
        L1c:
            r6 = r19
        L1e:
            r1 = r27 & 16
            if (r1 == 0) goto L26
            java.lang.String r1 = "VectorRootGroup"
            r7 = r1
            goto L28
        L26:
            r7 = r20
        L28:
            r1 = r27 & 32
            if (r1 == 0) goto L34
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r8 = r3
            goto L36
        L34:
            r8 = r21
        L36:
            r1 = r27 & 64
            if (r1 == 0) goto L42
            androidx.compose.ui.graphics.BlendMode$Companion r1 = androidx.compose.ui.graphics.BlendMode.Companion
            int r1 = r1.m3780getSrcIn0nO6VwU()
            r10 = r1
            goto L44
        L42:
            r10 = r23
        L44:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L50
            r1 = -1
            java.lang.String r3 = "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:86)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L50:
            r1 = r0 & 14
            r2 = 12582912(0xc00000, float:1.7632415E-38)
            r1 = r1 | r2
            r2 = r0 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            r2 = r0 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            r2 = r0 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r2
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 3670016(0x380000, float:5.142788E-39)
            r2 = r2 & r0
            r1 = r1 | r2
            int r0 = r0 << 3
            r2 = 234881024(0xe000000, float:1.5777218E-30)
            r0 = r0 & r2
            r14 = r1 | r0
            r0 = 0
            r11 = 0
            r3 = r16
            r4 = r17
            r12 = r24
            r13 = r25
            r15 = r0
            androidx.compose.ui.graphics.vector.VectorPainter r0 = m4559rememberVectorPaintervIP8VLU(r3, r4, r5, r6, r7, r8, r10, r11, r12, r13, r14, r15)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L8a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8a:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r25)
            return r0
    }

    /* renamed from: rememberVectorPainter-vIP8VLU  reason: not valid java name */
    public static final androidx.compose.ui.graphics.vector.VectorPainter m4559rememberVectorPaintervIP8VLU(float r18, float r19, float r20, float r21, java.lang.String r22, long r23, int r25, boolean r26, kotlin.jvm.functions.Function4<? super java.lang.Float, ? super java.lang.Float, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r30
            java.lang.String r4 = "C(rememberVectorPainter)P(3:c#ui.unit.Dp,2:c#ui.unit.Dp,8,7,4,6:c#ui.graphics.Color,5:c#ui.graphics.BlendMode)131@5630L7,134@5823L94:VectorPainter.kt#huu6hf"
            r5 = 1068590786(0x3fb166c2, float:1.3859484)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r5, r4)
            r4 = r3 & 4
            r6 = 2143289344(0x7fc00000, float:NaN)
            if (r4 == 0) goto L18
            r4 = r6
            goto L1a
        L18:
            r4 = r20
        L1a:
            r7 = r3 & 8
            if (r7 == 0) goto L1f
            goto L21
        L1f:
            r6 = r21
        L21:
            r7 = r3 & 16
            if (r7 == 0) goto L28
            java.lang.String r7 = "VectorRootGroup"
            goto L2a
        L28:
            r7 = r22
        L2a:
            r8 = r3 & 32
            if (r8 == 0) goto L35
            androidx.compose.ui.graphics.Color$Companion r8 = androidx.compose.ui.graphics.Color.Companion
            long r8 = r8.m3876getUnspecified0d7_KjU()
            goto L37
        L35:
            r8 = r23
        L37:
            r10 = r3 & 64
            if (r10 == 0) goto L42
            androidx.compose.ui.graphics.BlendMode$Companion r10 = androidx.compose.ui.graphics.BlendMode.Companion
            int r10 = r10.m3780getSrcIn0nO6VwU()
            goto L44
        L42:
            r10 = r25
        L44:
            r3 = r3 & 128(0x80, float:1.8E-43)
            if (r3 == 0) goto L4a
            r3 = 0
            goto L4c
        L4a:
            r3 = r26
        L4c:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L58
            r12 = -1
            java.lang.String r13 = "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:130)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r2, r12, r13)
        L58:
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
            r12 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r13 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r12, r13)
            java.lang.Object r5 = r1.consume(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            androidx.compose.ui.unit.Density r5 = (androidx.compose.ui.unit.Density) r5
            r12 = r18
            r13 = r19
            long r12 = m4556obtainSizePxVpY3zN4(r5, r12, r13)
            long r14 = m4557obtainViewportSizePq9zytI(r12, r4, r6)
            r5 = -1837515400(0xffffffff9279bd78, float:-7.8804084E-28)
            java.lang.String r11 = "CC(remember):VectorPainter.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r5, r11)
            r5 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r2
            r16 = 196608(0x30000, float:2.75506E-40)
            r5 = r5 ^ r16
            r0 = 131072(0x20000, float:1.83671E-40)
            r17 = r6
            if (r5 <= r0) goto L96
            boolean r5 = r1.changed(r8)
            if (r5 != 0) goto L9a
        L96:
            r5 = r2 & r16
            if (r5 != r0) goto L9c
        L9a:
            r0 = 1
            goto L9d
        L9c:
            r0 = 0
        L9d:
            r5 = 3670016(0x380000, float:5.142788E-39)
            r5 = r5 & r2
            r16 = 1572864(0x180000, float:2.204052E-39)
            r5 = r5 ^ r16
            r6 = 1048576(0x100000, float:1.469368E-39)
            if (r5 <= r6) goto Lae
            boolean r5 = r1.changed(r10)
            if (r5 != 0) goto Lb2
        Lae:
            r5 = r2 & r16
            if (r5 != r6) goto Lb4
        Lb2:
            r5 = 1
            goto Lb5
        Lb4:
            r5 = 0
        Lb5:
            r0 = r0 | r5
            java.lang.Object r5 = r28.rememberedValue()
            if (r0 != 0) goto Lc4
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r5 != r0) goto Lcb
        Lc4:
            androidx.compose.ui.graphics.ColorFilter r5 = m4555createColorFilterxETnrds(r8, r10)
            r1.updateRememberedValue(r5)
        Lcb:
            r0 = r5
            androidx.compose.ui.graphics.ColorFilter r0 = (androidx.compose.ui.graphics.ColorFilter) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            r5 = -1837510348(0xffffffff9279d134, float:-7.882841E-28)
            r1.startReplaceGroup(r5)
            java.lang.String r5 = "*137@5929L28,145@6235L28,146@6291L487"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r5)
            r5 = -1837512074(0xffffffff9279ca76, float:-7.88201E-28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r5, r11)
            java.lang.Object r5 = r28.rememberedValue()
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r5 != r6) goto Lf8
            androidx.compose.ui.graphics.vector.VectorPainter r5 = new androidx.compose.ui.graphics.vector.VectorPainter
            r6 = 0
            r8 = 1
            r5.<init>(r6, r8, r6)
            r1.updateRememberedValue(r5)
        Lf8:
            androidx.compose.ui.graphics.vector.VectorPainter r5 = (androidx.compose.ui.graphics.vector.VectorPainter) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            r18 = r5
            r19 = r12
            r21 = r14
            r23 = r7
            r24 = r0
            r25 = r3
            m4553configureVectorPainterT4PVSW8(r18, r19, r21, r23, r24, r25)
            r8 = 0
            androidx.compose.runtime.CompositionContext r0 = androidx.compose.runtime.ComposablesKt.rememberCompositionContext(r1, r8)
            r3 = 904082560(0x35e33480, float:1.6928097E-6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r11)
            r3 = r2 & 896(0x380, float:1.256E-42)
            r3 = r3 ^ 384(0x180, float:5.38E-43)
            r6 = 256(0x100, float:3.59E-43)
            if (r3 <= r6) goto L125
            boolean r3 = r1.changed(r4)
            if (r3 != 0) goto L129
        L125:
            r3 = r2 & 384(0x180, float:5.38E-43)
            if (r3 != r6) goto L12b
        L129:
            r3 = 1
            goto L12c
        L12b:
            r3 = r8
        L12c:
            r4 = r2 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 ^ 3072(0xc00, float:4.305E-42)
            r6 = 2048(0x800, float:2.87E-42)
            if (r4 <= r6) goto L13c
            r4 = r17
            boolean r4 = r1.changed(r4)
            if (r4 != 0) goto L140
        L13c:
            r4 = r2 & 3072(0xc00, float:4.305E-42)
            if (r4 != r6) goto L142
        L140:
            r4 = 1
            goto L143
        L142:
            r4 = r8
        L143:
            r3 = r3 | r4
            r4 = 234881024(0xe000000, float:1.5777218E-30)
            r4 = r4 & r2
            r6 = 100663296(0x6000000, float:2.4074124E-35)
            r4 = r4 ^ r6
            r7 = 67108864(0x4000000, float:1.5046328E-36)
            if (r4 <= r7) goto L157
            r4 = r27
            boolean r9 = r1.changed(r4)
            if (r9 != 0) goto L15c
            goto L159
        L157:
            r4 = r27
        L159:
            r2 = r2 & r6
            if (r2 != r7) goto L15e
        L15c:
            r11 = 1
            goto L15f
        L15e:
            r11 = r8
        L15f:
            r2 = r3 | r11
            java.lang.Object r3 = r28.rememberedValue()
            if (r2 != 0) goto L16f
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L1a9
        L16f:
            androidx.compose.runtime.Composition r2 = r5.getComposition$ui_release()
            if (r2 == 0) goto L17e
            boolean r3 = r2.isDisposed()
            if (r3 == 0) goto L17c
            goto L17e
        L17c:
            r3 = r2
            goto L194
        L17e:
            androidx.compose.ui.graphics.vector.VectorApplier r2 = new androidx.compose.ui.graphics.vector.VectorApplier
            androidx.compose.ui.graphics.vector.VectorComponent r3 = r5.getVector$ui_release()
            androidx.compose.ui.graphics.vector.GroupComponent r3 = r3.getRoot()
            androidx.compose.ui.graphics.vector.VNode r3 = (androidx.compose.ui.graphics.vector.VNode) r3
            r2.<init>(r3)
            androidx.compose.runtime.Applier r2 = (androidx.compose.runtime.Applier) r2
            androidx.compose.runtime.Composition r0 = androidx.compose.runtime.CompositionKt.Composition(r2, r0)
            r3 = r0
        L194:
            androidx.compose.ui.graphics.vector.VectorPainterKt$rememberVectorPainter$2$1$1 r0 = new androidx.compose.ui.graphics.vector.VectorPainterKt$rememberVectorPainter$2$1$1
            r0.<init>(r4, r14)
            r2 = -824421385(0xffffffffcedc53f7, float:-1.8482451E9)
            r4 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r2, r4, r0)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r3.setContent(r0)
            r1.updateRememberedValue(r3)
        L1a9:
            androidx.compose.runtime.Composition r3 = (androidx.compose.runtime.Composition) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            r5.setComposition$ui_release(r3)
            r28.endReplaceGroup()
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1bd
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1bd:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            return r5
    }
}
