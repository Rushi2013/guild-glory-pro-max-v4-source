package androidx.compose.ui.graphics;
/* compiled from: GraphicsLayerModifier.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0007\u001a\u0098\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a¤\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a¸\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001aÂ\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010#\u001a\u00020$H\u0007ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a\f\u0010'\u001a\u00020\u0001*\u00020\u0001H\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, d2 = {"graphicsLayer", "Landroidx/compose/ui/Modifier;", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "", "Lkotlin/ExtensionFunctionType;", "scaleX", "", "scaleY", "alpha", "translationX", "translationY", "shadowElevation", "rotationX", "rotationY", "rotationZ", "cameraDistance", "transformOrigin", "Landroidx/compose/ui/graphics/TransformOrigin;", "shape", "Landroidx/compose/ui/graphics/Shape;", "clip", "", "graphicsLayer-sKFY_QE", "(Landroidx/compose/ui/Modifier;FFFFFFFFFFJLandroidx/compose/ui/graphics/Shape;Z)Landroidx/compose/ui/Modifier;", "renderEffect", "Landroidx/compose/ui/graphics/RenderEffect;", "graphicsLayer-2Xn7asI", "(Landroidx/compose/ui/Modifier;FFFFFFFFFFJLandroidx/compose/ui/graphics/Shape;ZLandroidx/compose/ui/graphics/RenderEffect;)Landroidx/compose/ui/Modifier;", "ambientShadowColor", "Landroidx/compose/ui/graphics/Color;", "spotShadowColor", "graphicsLayer-pANQ8Wg", "(Landroidx/compose/ui/Modifier;FFFFFFFFFFJLandroidx/compose/ui/graphics/Shape;ZLandroidx/compose/ui/graphics/RenderEffect;JJ)Landroidx/compose/ui/Modifier;", "compositingStrategy", "Landroidx/compose/ui/graphics/CompositingStrategy;", "graphicsLayer-Ap8cVGQ", "(Landroidx/compose/ui/Modifier;FFFFFFFFFFJLandroidx/compose/ui/graphics/Shape;ZLandroidx/compose/ui/graphics/RenderEffect;JJI)Landroidx/compose/ui/Modifier;", "toolingGraphicsLayer", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class GraphicsLayerModifierKt {
    public static final androidx.compose.ui.Modifier graphicsLayer(androidx.compose.ui.Modifier r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r2) {
            androidx.compose.ui.graphics.BlockGraphicsLayerElement r0 = new androidx.compose.ui.graphics.BlockGraphicsLayerElement
            r0.<init>(r2)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            return r1
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Replace with graphicsLayer that consumes shadow color parameters", replaceWith = @kotlin.ReplaceWith(expression = "Modifier.graphicsLayer(scaleX, scaleY, alpha, translationX, translationY, shadowElevation, rotationX, rotationY, rotationZ, cameraDistance, transformOrigin, shape, clip, null, DefaultShadowColor, DefaultShadowColor)", imports = {"androidx.compose.ui.graphics"}))
    /* renamed from: graphicsLayer-2Xn7asI  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.Modifier m3998graphicsLayer2Xn7asI(androidx.compose.ui.Modifier r21, float r22, float r23, float r24, float r25, float r26, float r27, float r28, float r29, float r30, float r31, long r32, androidx.compose.ui.graphics.Shape r34, boolean r35, androidx.compose.ui.graphics.RenderEffect r36) {
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = r24
            r4 = r25
            r5 = r26
            r6 = r27
            r7 = r28
            r8 = r29
            r9 = r30
            r10 = r31
            r11 = r32
            r13 = r34
            r14 = r35
            r15 = r36
            long r16 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor()
            long r18 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor()
            androidx.compose.ui.graphics.CompositingStrategy$Companion r20 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r20 = r20.m3929getAutoNrFUSI()
            androidx.compose.ui.Modifier r0 = m4000graphicsLayerAp8cVGQ(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r20)
            return r0
    }

    /* renamed from: graphicsLayer-2Xn7asI$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m3999graphicsLayer2Xn7asI$default(androidx.compose.ui.Modifier r15, float r16, float r17, float r18, float r19, float r20, float r21, float r22, float r23, float r24, float r25, long r26, androidx.compose.ui.graphics.Shape r28, boolean r29, androidx.compose.ui.graphics.RenderEffect r30, int r31, java.lang.Object r32) {
            r0 = r31
            r1 = r0 & 1
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto La
            r1 = r2
            goto Lc
        La:
            r1 = r16
        Lc:
            r3 = r0 & 2
            if (r3 == 0) goto L12
            r3 = r2
            goto L14
        L12:
            r3 = r17
        L14:
            r4 = r0 & 4
            if (r4 == 0) goto L19
            goto L1b
        L19:
            r2 = r18
        L1b:
            r4 = r0 & 8
            r5 = 0
            if (r4 == 0) goto L22
            r4 = r5
            goto L24
        L22:
            r4 = r19
        L24:
            r6 = r0 & 16
            if (r6 == 0) goto L2a
            r6 = r5
            goto L2c
        L2a:
            r6 = r20
        L2c:
            r7 = r0 & 32
            if (r7 == 0) goto L32
            r7 = r5
            goto L34
        L32:
            r7 = r21
        L34:
            r8 = r0 & 64
            if (r8 == 0) goto L3a
            r8 = r5
            goto L3c
        L3a:
            r8 = r22
        L3c:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L42
            r9 = r5
            goto L44
        L42:
            r9 = r23
        L44:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L49
            goto L4b
        L49:
            r5 = r24
        L4b:
            r10 = r0 & 512(0x200, float:7.17E-43)
            if (r10 == 0) goto L52
            r10 = 1090519040(0x41000000, float:8.0)
            goto L54
        L52:
            r10 = r25
        L54:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L5f
            androidx.compose.ui.graphics.TransformOrigin$Companion r11 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r11 = r11.m4231getCenterSzJe1aQ()
            goto L61
        L5f:
            r11 = r26
        L61:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L6a
            androidx.compose.ui.graphics.Shape r13 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            goto L6c
        L6a:
            r13 = r28
        L6c:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L72
            r14 = 0
            goto L74
        L72:
            r14 = r29
        L74:
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L7a
            r0 = 0
            goto L7c
        L7a:
            r0 = r30
        L7c:
            r16 = r1
            r17 = r3
            r18 = r2
            r19 = r4
            r20 = r6
            r21 = r7
            r22 = r8
            r23 = r9
            r24 = r5
            r25 = r10
            r26 = r11
            r28 = r13
            r29 = r14
            r30 = r0
            androidx.compose.ui.Modifier r0 = m3998graphicsLayer2Xn7asI(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r28, r29, r30)
            return r0
    }

    /* renamed from: graphicsLayer-Ap8cVGQ  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m4000graphicsLayerAp8cVGQ(androidx.compose.ui.Modifier r23, float r24, float r25, float r26, float r27, float r28, float r29, float r30, float r31, float r32, float r33, long r34, androidx.compose.ui.graphics.Shape r36, boolean r37, androidx.compose.ui.graphics.RenderEffect r38, long r39, long r41, int r43) {
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = r27
            r5 = r28
            r6 = r29
            r7 = r30
            r8 = r31
            r9 = r32
            r10 = r33
            r11 = r34
            r13 = r36
            r14 = r37
            r15 = r38
            r16 = r39
            r18 = r41
            r20 = r43
            androidx.compose.ui.graphics.GraphicsLayerElement r22 = new androidx.compose.ui.graphics.GraphicsLayerElement
            r0 = r22
            r21 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r20, r21)
            r0 = r22
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = r23
            androidx.compose.ui.Modifier r0 = r1.then(r0)
            return r0
    }

    /* renamed from: graphicsLayer-Ap8cVGQ$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m4001graphicsLayerAp8cVGQ$default(androidx.compose.ui.Modifier r20, float r21, float r22, float r23, float r24, float r25, float r26, float r27, float r28, float r29, float r30, long r31, androidx.compose.ui.graphics.Shape r33, boolean r34, androidx.compose.ui.graphics.RenderEffect r35, long r36, long r38, int r40, int r41, java.lang.Object r42) {
            r0 = r41
            r1 = r0 & 1
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto La
            r1 = r2
            goto Lc
        La:
            r1 = r21
        Lc:
            r3 = r0 & 2
            if (r3 == 0) goto L12
            r3 = r2
            goto L14
        L12:
            r3 = r22
        L14:
            r4 = r0 & 4
            if (r4 == 0) goto L19
            goto L1b
        L19:
            r2 = r23
        L1b:
            r4 = r0 & 8
            r5 = 0
            if (r4 == 0) goto L22
            r4 = r5
            goto L24
        L22:
            r4 = r24
        L24:
            r6 = r0 & 16
            if (r6 == 0) goto L2a
            r6 = r5
            goto L2c
        L2a:
            r6 = r25
        L2c:
            r7 = r0 & 32
            if (r7 == 0) goto L32
            r7 = r5
            goto L34
        L32:
            r7 = r26
        L34:
            r8 = r0 & 64
            if (r8 == 0) goto L3a
            r8 = r5
            goto L3c
        L3a:
            r8 = r27
        L3c:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L42
            r9 = r5
            goto L44
        L42:
            r9 = r28
        L44:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L49
            goto L4b
        L49:
            r5 = r29
        L4b:
            r10 = r0 & 512(0x200, float:7.17E-43)
            if (r10 == 0) goto L52
            r10 = 1090519040(0x41000000, float:8.0)
            goto L54
        L52:
            r10 = r30
        L54:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L5f
            androidx.compose.ui.graphics.TransformOrigin$Companion r11 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r11 = r11.m4231getCenterSzJe1aQ()
            goto L61
        L5f:
            r11 = r31
        L61:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L6a
            androidx.compose.ui.graphics.Shape r13 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            goto L6c
        L6a:
            r13 = r33
        L6c:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L72
            r14 = 0
            goto L74
        L72:
            r14 = r34
        L74:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L7a
            r15 = 0
            goto L7c
        L7a:
            r15 = r35
        L7c:
            r35 = r15
            r15 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto L87
            long r15 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor()
            goto L89
        L87:
            r15 = r36
        L89:
            r17 = 32768(0x8000, float:4.5918E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L95
            long r17 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor()
            goto L97
        L95:
            r17 = r38
        L97:
            r19 = 65536(0x10000, float:9.1835E-41)
            r0 = r0 & r19
            if (r0 == 0) goto La4
            androidx.compose.ui.graphics.CompositingStrategy$Companion r0 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r0 = r0.m3929getAutoNrFUSI()
            goto La6
        La4:
            r0 = r40
        La6:
            r21 = r1
            r22 = r3
            r23 = r2
            r24 = r4
            r25 = r6
            r26 = r7
            r27 = r8
            r28 = r9
            r29 = r5
            r30 = r10
            r31 = r11
            r33 = r13
            r34 = r14
            r36 = r15
            r38 = r17
            r40 = r0
            androidx.compose.ui.Modifier r0 = m4000graphicsLayerAp8cVGQ(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r33, r34, r35, r36, r38, r40)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Replace with graphicsLayer that consumes a compositing strategy", replaceWith = @kotlin.ReplaceWith(expression = "Modifier.graphicsLayer(scaleX, scaleY, alpha, translationX, translationY, shadowElevation, rotationX, rotationY, rotationZ, cameraDistance, transformOrigin, shape, clip, null, DefaultShadowColor, DefaultShadowColor, CompositingStrategy.Auto)", imports = {"androidx.compose.ui.graphics"}))
    /* renamed from: graphicsLayer-pANQ8Wg  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.Modifier m4002graphicsLayerpANQ8Wg(androidx.compose.ui.Modifier r21, float r22, float r23, float r24, float r25, float r26, float r27, float r28, float r29, float r30, float r31, long r32, androidx.compose.ui.graphics.Shape r34, boolean r35, androidx.compose.ui.graphics.RenderEffect r36, long r37, long r39) {
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = r24
            r4 = r25
            r5 = r26
            r6 = r27
            r7 = r28
            r8 = r29
            r9 = r30
            r10 = r31
            r11 = r32
            r13 = r34
            r14 = r35
            r15 = r36
            r16 = r37
            r18 = r39
            androidx.compose.ui.graphics.CompositingStrategy$Companion r20 = androidx.compose.ui.graphics.CompositingStrategy.Companion
            int r20 = r20.m3929getAutoNrFUSI()
            androidx.compose.ui.Modifier r0 = m4000graphicsLayerAp8cVGQ(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r20)
            return r0
    }

    /* renamed from: graphicsLayer-pANQ8Wg$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m4003graphicsLayerpANQ8Wg$default(androidx.compose.ui.Modifier r19, float r20, float r21, float r22, float r23, float r24, float r25, float r26, float r27, float r28, float r29, long r30, androidx.compose.ui.graphics.Shape r32, boolean r33, androidx.compose.ui.graphics.RenderEffect r34, long r35, long r37, int r39, java.lang.Object r40) {
            r0 = r39
            r1 = r0 & 1
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto La
            r1 = r2
            goto Lc
        La:
            r1 = r20
        Lc:
            r3 = r0 & 2
            if (r3 == 0) goto L12
            r3 = r2
            goto L14
        L12:
            r3 = r21
        L14:
            r4 = r0 & 4
            if (r4 == 0) goto L19
            goto L1b
        L19:
            r2 = r22
        L1b:
            r4 = r0 & 8
            r5 = 0
            if (r4 == 0) goto L22
            r4 = r5
            goto L24
        L22:
            r4 = r23
        L24:
            r6 = r0 & 16
            if (r6 == 0) goto L2a
            r6 = r5
            goto L2c
        L2a:
            r6 = r24
        L2c:
            r7 = r0 & 32
            if (r7 == 0) goto L32
            r7 = r5
            goto L34
        L32:
            r7 = r25
        L34:
            r8 = r0 & 64
            if (r8 == 0) goto L3a
            r8 = r5
            goto L3c
        L3a:
            r8 = r26
        L3c:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L42
            r9 = r5
            goto L44
        L42:
            r9 = r27
        L44:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L49
            goto L4b
        L49:
            r5 = r28
        L4b:
            r10 = r0 & 512(0x200, float:7.17E-43)
            if (r10 == 0) goto L52
            r10 = 1090519040(0x41000000, float:8.0)
            goto L54
        L52:
            r10 = r29
        L54:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L5f
            androidx.compose.ui.graphics.TransformOrigin$Companion r11 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r11 = r11.m4231getCenterSzJe1aQ()
            goto L61
        L5f:
            r11 = r30
        L61:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L6a
            androidx.compose.ui.graphics.Shape r13 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            goto L6c
        L6a:
            r13 = r32
        L6c:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L72
            r14 = 0
            goto L74
        L72:
            r14 = r33
        L74:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L7a
            r15 = 0
            goto L7c
        L7a:
            r15 = r34
        L7c:
            r34 = r15
            r15 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto L87
            long r15 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor()
            goto L89
        L87:
            r15 = r35
        L89:
            r17 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r17
            if (r0 == 0) goto L95
            long r17 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor()
            goto L97
        L95:
            r17 = r37
        L97:
            r20 = r1
            r21 = r3
            r22 = r2
            r23 = r4
            r24 = r6
            r25 = r7
            r26 = r8
            r27 = r9
            r28 = r5
            r29 = r10
            r30 = r11
            r32 = r13
            r33 = r14
            r35 = r15
            r37 = r17
            androidx.compose.ui.Modifier r0 = m4002graphicsLayerpANQ8Wg(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r32, r33, r34, r35, r37)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Replace with graphicsLayer that consumes an optional RenderEffect parameter and shadow color parameters", replaceWith = @kotlin.ReplaceWith(expression = "Modifier.graphicsLayer(scaleX, scaleY, alpha, translationX, translationY, shadowElevation, rotationX, rotationY, rotationZ, cameraDistance, transformOrigin, shape, clip, null, DefaultShadowColor, DefaultShadowColor)", imports = {"androidx.compose.ui.graphics"}))
    /* renamed from: graphicsLayer-sKFY_QE  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.Modifier m4004graphicsLayersKFY_QE(androidx.compose.ui.Modifier r23, float r24, float r25, float r26, float r27, float r28, float r29, float r30, float r31, float r32, float r33, long r34, androidx.compose.ui.graphics.Shape r36, boolean r37) {
            r0 = r23
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = r27
            r5 = r28
            r6 = r29
            r7 = r30
            r8 = r31
            r9 = r32
            r10 = r33
            r11 = r34
            r13 = r36
            r14 = r37
            r21 = 114688(0x1c000, float:1.60712E-40)
            r22 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r20 = 0
            androidx.compose.ui.Modifier r0 = m4001graphicsLayerAp8cVGQ$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r20, r21, r22)
            return r0
    }

    /* renamed from: graphicsLayer-sKFY_QE$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m4005graphicsLayersKFY_QE$default(androidx.compose.ui.Modifier r14, float r15, float r16, float r17, float r18, float r19, float r20, float r21, float r22, float r23, float r24, long r25, androidx.compose.ui.graphics.Shape r27, boolean r28, int r29, java.lang.Object r30) {
            r0 = r29
            r1 = r0 & 1
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto La
            r1 = r2
            goto Lb
        La:
            r1 = r15
        Lb:
            r3 = r0 & 2
            if (r3 == 0) goto L11
            r3 = r2
            goto L13
        L11:
            r3 = r16
        L13:
            r4 = r0 & 4
            if (r4 == 0) goto L18
            goto L1a
        L18:
            r2 = r17
        L1a:
            r4 = r0 & 8
            r5 = 0
            if (r4 == 0) goto L21
            r4 = r5
            goto L23
        L21:
            r4 = r18
        L23:
            r6 = r0 & 16
            if (r6 == 0) goto L29
            r6 = r5
            goto L2b
        L29:
            r6 = r19
        L2b:
            r7 = r0 & 32
            if (r7 == 0) goto L31
            r7 = r5
            goto L33
        L31:
            r7 = r20
        L33:
            r8 = r0 & 64
            if (r8 == 0) goto L39
            r8 = r5
            goto L3b
        L39:
            r8 = r21
        L3b:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L41
            r9 = r5
            goto L43
        L41:
            r9 = r22
        L43:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L48
            goto L4a
        L48:
            r5 = r23
        L4a:
            r10 = r0 & 512(0x200, float:7.17E-43)
            if (r10 == 0) goto L51
            r10 = 1090519040(0x41000000, float:8.0)
            goto L53
        L51:
            r10 = r24
        L53:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L5e
            androidx.compose.ui.graphics.TransformOrigin$Companion r11 = androidx.compose.ui.graphics.TransformOrigin.Companion
            long r11 = r11.m4231getCenterSzJe1aQ()
            goto L60
        L5e:
            r11 = r25
        L60:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L69
            androidx.compose.ui.graphics.Shape r13 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            goto L6b
        L69:
            r13 = r27
        L6b:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L71
            r0 = 0
            goto L73
        L71:
            r0 = r28
        L73:
            r15 = r1
            r16 = r3
            r17 = r2
            r18 = r4
            r19 = r6
            r20 = r7
            r21 = r8
            r22 = r9
            r23 = r5
            r24 = r10
            r25 = r11
            r27 = r13
            r28 = r0
            androidx.compose.ui.Modifier r0 = m4004graphicsLayersKFY_QE(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r27, r28)
            return r0
    }

    public static final androidx.compose.ui.Modifier toolingGraphicsLayer(androidx.compose.ui.Modifier r24) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L31
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            r1 = r0
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r22 = 131071(0x1ffff, float:1.8367E-40)
            r23 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r21 = 0
            androidx.compose.ui.Modifier r0 = m4001graphicsLayerAp8cVGQ$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r19, r21, r22, r23)
            r1 = r24
            androidx.compose.ui.Modifier r0 = r1.then(r0)
            goto L34
        L31:
            r1 = r24
            r0 = r1
        L34:
            return r0
    }
}
