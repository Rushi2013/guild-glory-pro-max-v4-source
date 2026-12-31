package androidx.compose.ui.graphics.vector;
/* compiled from: PathParser.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001aX\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0002\u001aX\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u001a\u001a\u0010\u001a\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u0007\u001a\r\u0010\u001e\u001a\u00020\t*\u00020\tH\u0082\b\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u001f"}, d2 = {"EmptyArray", "", "getEmptyArray", "()[F", "arcToBezier", "", "p", "Landroidx/compose/ui/graphics/Path;", "cx", "", "cy", "a", "b", "e1x", "e1y", "theta", "start", "sweep", "drawArc", "x0", "y0", "x1", "y1", "isMoreThanHalf", "", "isPositiveArc", "toPath", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "target", "toRadians", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PathParserKt {
    private static final float[] EmptyArray = null;

    static {
            r0 = 0
            float[] r0 = new float[r0]
            androidx.compose.ui.graphics.vector.PathParserKt.EmptyArray = r0
            return
    }

    private static final void arcToBezier(androidx.compose.ui.graphics.Path r48, double r49, double r51, double r53, double r55, double r57, double r59, double r61, double r63, double r65) {
            r0 = r53
            r2 = 4
            double r2 = (double) r2
            double r4 = r65 * r2
            r6 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r4 = r4 / r6
            double r4 = java.lang.Math.abs(r4)
            double r4 = java.lang.Math.ceil(r4)
            int r4 = (int) r4
            double r5 = java.lang.Math.cos(r61)
            double r7 = java.lang.Math.sin(r61)
            double r9 = java.lang.Math.cos(r63)
            double r11 = java.lang.Math.sin(r63)
            double r13 = -r0
            double r15 = r13 * r5
            double r17 = r15 * r11
            double r19 = r55 * r7
            double r21 = r19 * r9
            double r17 = r17 - r21
            double r13 = r13 * r7
            double r11 = r11 * r13
            double r21 = r55 * r5
            double r9 = r9 * r21
            double r11 = r11 + r9
            double r9 = (double) r4
            double r9 = r65 / r9
            r23 = 0
            r55 = r57
            r25 = r11
            r27 = r17
            r11 = r23
            r17 = r59
            r23 = r63
        L48:
            if (r11 >= r4) goto Le9
            double r29 = r23 + r9
            double r31 = java.lang.Math.sin(r29)
            double r33 = java.lang.Math.cos(r29)
            double r35 = r0 * r5
            double r35 = r35 * r33
            double r35 = r49 + r35
            double r37 = r19 * r31
            r12 = r4
            r39 = r5
            double r4 = r35 - r37
            double r35 = r0 * r7
            double r35 = r35 * r33
            double r35 = r51 + r35
            double r37 = r21 * r31
            double r0 = r35 + r37
            double r35 = r15 * r31
            double r37 = r19 * r33
            double r35 = r35 - r37
            double r31 = r31 * r13
            double r33 = r33 * r21
            double r31 = r31 + r33
            double r23 = r29 - r23
            r6 = 2
            r61 = r7
            double r6 = (double) r6
            double r6 = r23 / r6
            double r6 = java.lang.Math.tan(r6)
            double r23 = java.lang.Math.sin(r23)
            r33 = 4613937818241073152(0x4008000000000000, double:3.0)
            double r33 = r33 * r6
            double r33 = r33 * r6
            double r33 = r2 + r33
            double r6 = java.lang.Math.sqrt(r33)
            r8 = 1
            r33 = r2
            double r2 = (double) r8
            double r6 = r6 - r2
            double r23 = r23 * r6
            r2 = 3
            double r2 = (double) r2
            double r23 = r23 / r2
            double r27 = r27 * r23
            r2 = r55
            double r2 = r2 + r27
            double r25 = r25 * r23
            double r6 = r17 + r25
            double r17 = r23 * r35
            r55 = r9
            double r8 = r4 - r17
            double r23 = r23 * r31
            r57 = r12
            r17 = r13
            double r12 = r0 - r23
            float r2 = (float) r2
            float r3 = (float) r6
            float r6 = (float) r8
            float r7 = (float) r12
            float r8 = (float) r4
            float r9 = (float) r0
            r41 = r48
            r42 = r2
            r43 = r3
            r44 = r6
            r45 = r7
            r46 = r8
            r47 = r9
            r41.cubicTo(r42, r43, r44, r45, r46, r47)
            int r11 = r11 + 1
            r9 = r55
            r7 = r61
            r55 = r4
            r13 = r17
            r23 = r29
            r25 = r31
            r2 = r33
            r27 = r35
            r5 = r39
            r4 = r57
            r17 = r0
            r0 = r53
            goto L48
        Le9:
            return
    }

    private static final void drawArc(androidx.compose.ui.graphics.Path r32, double r33, double r35, double r37, double r39, double r41, double r43, double r45, boolean r47, boolean r48) {
            r13 = r33
            r5 = r37
            r15 = r48
            r0 = 180(0xb4, float:2.52E-43)
            double r0 = (double) r0
            double r0 = r45 / r0
            r2 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r16 = r0 * r2
            double r3 = java.lang.Math.cos(r16)
            double r7 = java.lang.Math.sin(r16)
            double r0 = r13 * r3
            double r9 = r35 * r7
            double r0 = r0 + r9
            double r0 = r0 / r41
            double r9 = -r13
            double r9 = r9 * r7
            double r11 = r35 * r3
            double r9 = r9 + r11
            double r9 = r9 / r43
            double r11 = r5 * r3
            double r18 = r39 * r7
            double r11 = r11 + r18
            double r11 = r11 / r41
            double r13 = -r5
            double r13 = r13 * r7
            double r18 = r39 * r3
            double r13 = r13 + r18
            double r13 = r13 / r43
            double r18 = r0 - r11
            double r20 = r9 - r13
            double r22 = r0 + r11
            r2 = 2
            double r5 = (double) r2
            double r22 = r22 / r5
            double r24 = r9 + r13
            double r24 = r24 / r5
            double r5 = r18 * r18
            double r26 = r20 * r20
            double r5 = r5 + r26
            r26 = 0
            int r2 = (r5 > r26 ? 1 : (r5 == r26 ? 0 : -1))
            if (r2 != 0) goto L53
            return
        L53:
            r28 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r28 = r28 / r5
            r30 = 4598175219545276416(0x3fd0000000000000, double:0.25)
            double r28 = r28 - r30
            int r2 = (r28 > r26 ? 1 : (r28 == r26 ? 0 : -1))
            if (r2 >= 0) goto L83
            double r0 = java.lang.Math.sqrt(r5)
            r2 = 4611685973391391630(0x3ffffff583a53b8e, double:1.99999)
            double r0 = r0 / r2
            float r0 = (float) r0
            double r0 = (double) r0
            double r9 = r41 * r0
            double r11 = r43 * r0
            r0 = r32
            r1 = r33
            r3 = r35
            r5 = r37
            r7 = r39
            r13 = r45
            r15 = r47
            r16 = r48
            drawArc(r0, r1, r3, r5, r7, r9, r11, r13, r15, r16)
            return
        L83:
            double r5 = java.lang.Math.sqrt(r28)
            double r18 = r18 * r5
            double r5 = r5 * r20
            r2 = r47
            r15 = r48
            if (r2 != r15) goto L96
            double r22 = r22 - r5
            double r24 = r24 + r18
            goto L9a
        L96:
            double r22 = r22 + r5
            double r24 = r24 - r18
        L9a:
            double r9 = r9 - r24
            double r0 = r0 - r22
            double r18 = java.lang.Math.atan2(r9, r0)
            double r13 = r13 - r24
            double r11 = r11 - r22
            double r0 = java.lang.Math.atan2(r13, r11)
            double r0 = r0 - r18
            int r2 = (r0 > r26 ? 1 : (r0 == r26 ? 0 : -1))
            if (r2 < 0) goto Lb2
            r5 = 1
            goto Lb3
        Lb2:
            r5 = 0
        Lb3:
            if (r15 == r5) goto Lbf
            r5 = 4618760256179416344(0x401921fb54442d18, double:6.283185307179586)
            if (r2 <= 0) goto Lbe
            double r0 = r0 - r5
            goto Lbf
        Lbe:
            double r0 = r0 + r5
        Lbf:
            r20 = r0
            double r22 = r22 * r41
            double r24 = r24 * r43
            double r0 = r22 * r3
            double r5 = r24 * r7
            double r1 = r0 - r5
            double r22 = r22 * r7
            double r24 = r24 * r3
            double r3 = r22 + r24
            r0 = r32
            r5 = r41
            r7 = r43
            r9 = r33
            r11 = r35
            r13 = r16
            r15 = r18
            r17 = r20
            arcToBezier(r0, r1, r3, r5, r7, r9, r11, r13, r15, r17)
            return
    }

    public static final float[] getEmptyArray() {
            float[] r0 = androidx.compose.ui.graphics.vector.PathParserKt.EmptyArray
            return r0
    }

    public static final androidx.compose.ui.graphics.Path toPath(java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> r26, androidx.compose.ui.graphics.Path r27) {
            r0 = r26
            r14 = r27
            int r1 = r27.mo3731getFillTypeRgk1Os()
            r27.rewind()
            r14.mo3733setFillTypeoQ8Xj4U(r1)
            boolean r1 = r26.isEmpty()
            r2 = 0
            if (r1 == 0) goto L18
            androidx.compose.ui.graphics.vector.PathNode$Close r1 = androidx.compose.ui.graphics.vector.PathNode.Close.INSTANCE
            goto L1c
        L18:
            java.lang.Object r1 = r0.get(r2)
        L1c:
            androidx.compose.ui.graphics.vector.PathNode r1 = (androidx.compose.ui.graphics.vector.PathNode) r1
            int r15 = r26.size()
            r12 = 0
            r13 = r2
            r2 = r12
            r3 = r2
            r8 = r3
            r9 = r8
            r18 = r9
            r19 = r18
        L2c:
            if (r13 >= r15) goto L379
            java.lang.Object r4 = r0.get(r13)
            r10 = r4
            androidx.compose.ui.graphics.vector.PathNode r10 = (androidx.compose.ui.graphics.vector.PathNode) r10
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.Close
            if (r4 == 0) goto L4b
            r27.close()
            r0 = r10
            r23 = r12
            r22 = r13
            r24 = r15
            r2 = r18
            r8 = r2
            r3 = r19
            r9 = r3
            goto L36c
        L4b:
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeMoveTo
            if (r4 == 0) goto L74
            r1 = r10
            androidx.compose.ui.graphics.vector.PathNode$RelativeMoveTo r1 = (androidx.compose.ui.graphics.vector.PathNode.RelativeMoveTo) r1
            float r4 = r1.getDx()
            float r8 = r8 + r4
            float r4 = r1.getDy()
            float r9 = r9 + r4
            float r4 = r1.getDx()
            float r1 = r1.getDy()
            r14.relativeMoveTo(r4, r1)
            r18 = r8
        L69:
            r19 = r9
        L6b:
            r0 = r10
            r23 = r12
            r22 = r13
            r24 = r15
            goto L36c
        L74:
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.MoveTo
            if (r4 == 0) goto L93
            r1 = r10
            androidx.compose.ui.graphics.vector.PathNode$MoveTo r1 = (androidx.compose.ui.graphics.vector.PathNode.MoveTo) r1
            float r4 = r1.getX()
            float r5 = r1.getY()
            float r6 = r1.getX()
            float r1 = r1.getY()
            r14.moveTo(r6, r1)
            r8 = r4
            r18 = r8
            r9 = r5
            goto L69
        L93:
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeLineTo
            if (r4 == 0) goto Lb0
            r1 = r10
            androidx.compose.ui.graphics.vector.PathNode$RelativeLineTo r1 = (androidx.compose.ui.graphics.vector.PathNode.RelativeLineTo) r1
            float r4 = r1.getDx()
            float r5 = r1.getDy()
            r14.relativeLineTo(r4, r5)
            float r4 = r1.getDx()
            float r8 = r8 + r4
            float r1 = r1.getDy()
        Lae:
            float r9 = r9 + r1
            goto L6b
        Lb0:
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.LineTo
            if (r4 == 0) goto Lcd
            r1 = r10
            androidx.compose.ui.graphics.vector.PathNode$LineTo r1 = (androidx.compose.ui.graphics.vector.PathNode.LineTo) r1
            float r4 = r1.getX()
            float r5 = r1.getY()
            r14.lineTo(r4, r5)
            float r4 = r1.getX()
            float r1 = r1.getY()
        Lca:
            r9 = r1
            r8 = r4
            goto L6b
        Lcd:
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeHorizontalTo
            if (r4 == 0) goto Le1
            r1 = r10
            androidx.compose.ui.graphics.vector.PathNode$RelativeHorizontalTo r1 = (androidx.compose.ui.graphics.vector.PathNode.RelativeHorizontalTo) r1
            float r4 = r1.getDx()
            r14.relativeLineTo(r4, r12)
            float r1 = r1.getDx()
            float r8 = r8 + r1
            goto L6b
        Le1:
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.HorizontalTo
            if (r4 == 0) goto Lf6
            r1 = r10
            androidx.compose.ui.graphics.vector.PathNode$HorizontalTo r1 = (androidx.compose.ui.graphics.vector.PathNode.HorizontalTo) r1
            float r4 = r1.getX()
            r14.lineTo(r4, r9)
            float r1 = r1.getX()
            r8 = r1
            goto L6b
        Lf6:
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeVerticalTo
            if (r4 == 0) goto L109
            r1 = r10
            androidx.compose.ui.graphics.vector.PathNode$RelativeVerticalTo r1 = (androidx.compose.ui.graphics.vector.PathNode.RelativeVerticalTo) r1
            float r4 = r1.getDy()
            r14.relativeLineTo(r12, r4)
            float r1 = r1.getDy()
            goto Lae
        L109:
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.VerticalTo
            if (r4 == 0) goto L11e
            r1 = r10
            androidx.compose.ui.graphics.vector.PathNode$VerticalTo r1 = (androidx.compose.ui.graphics.vector.PathNode.VerticalTo) r1
            float r4 = r1.getY()
            r14.lineTo(r8, r4)
            float r1 = r1.getY()
            r9 = r1
            goto L6b
        L11e:
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeCurveTo
            if (r4 == 0) goto L161
            r11 = r10
            androidx.compose.ui.graphics.vector.PathNode$RelativeCurveTo r11 = (androidx.compose.ui.graphics.vector.PathNode.RelativeCurveTo) r11
            float r2 = r11.getDx1()
            float r3 = r11.getDy1()
            float r4 = r11.getDx2()
            float r5 = r11.getDy2()
            float r6 = r11.getDx3()
            float r7 = r11.getDy3()
            r1 = r27
            r1.relativeCubicTo(r2, r3, r4, r5, r6, r7)
            float r1 = r11.getDx2()
            float r1 = r1 + r8
            float r2 = r11.getDy2()
            float r2 = r2 + r9
            float r3 = r11.getDx3()
            float r8 = r8 + r3
            float r3 = r11.getDy3()
        L155:
            float r9 = r9 + r3
            r3 = r2
            r0 = r10
            r23 = r12
            r22 = r13
            r24 = r15
        L15e:
            r2 = r1
            goto L36c
        L161:
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.CurveTo
            if (r4 == 0) goto L1a0
            r8 = r10
            androidx.compose.ui.graphics.vector.PathNode$CurveTo r8 = (androidx.compose.ui.graphics.vector.PathNode.CurveTo) r8
            float r2 = r8.getX1()
            float r3 = r8.getY1()
            float r4 = r8.getX2()
            float r5 = r8.getY2()
            float r6 = r8.getX3()
            float r7 = r8.getY3()
            r1 = r27
            r1.cubicTo(r2, r3, r4, r5, r6, r7)
            float r1 = r8.getX2()
            float r2 = r8.getY2()
            float r3 = r8.getX3()
            float r4 = r8.getY3()
        L195:
            r8 = r3
            r9 = r4
            r0 = r10
            r23 = r12
            r22 = r13
            r24 = r15
            r3 = r2
            goto L15e
        L1a0:
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeReflectiveCurveTo
            if (r4 == 0) goto L1e0
            boolean r1 = r1.isCurve()
            if (r1 == 0) goto L1b1
            float r1 = r8 - r2
            float r2 = r9 - r3
            r3 = r2
            r2 = r1
            goto L1b3
        L1b1:
            r2 = r12
            r3 = r2
        L1b3:
            r11 = r10
            androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveCurveTo r11 = (androidx.compose.ui.graphics.vector.PathNode.RelativeReflectiveCurveTo) r11
            float r4 = r11.getDx1()
            float r5 = r11.getDy1()
            float r6 = r11.getDx2()
            float r7 = r11.getDy2()
            r1 = r27
            r1.relativeCubicTo(r2, r3, r4, r5, r6, r7)
            float r1 = r11.getDx1()
            float r1 = r1 + r8
            float r2 = r11.getDy1()
            float r2 = r2 + r9
            float r3 = r11.getDx2()
            float r8 = r8 + r3
            float r3 = r11.getDy2()
            goto L155
        L1e0:
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.ReflectiveCurveTo
            r5 = 2
            if (r4 == 0) goto L21f
            boolean r1 = r1.isCurve()
            if (r1 == 0) goto L1f3
            float r1 = (float) r5
            float r8 = r8 * r1
            float r8 = r8 - r2
            float r1 = r1 * r9
            float r1 = r1 - r3
            r3 = r1
            r2 = r8
            goto L1f5
        L1f3:
            r2 = r8
            r3 = r9
        L1f5:
            r8 = r10
            androidx.compose.ui.graphics.vector.PathNode$ReflectiveCurveTo r8 = (androidx.compose.ui.graphics.vector.PathNode.ReflectiveCurveTo) r8
            float r4 = r8.getX1()
            float r5 = r8.getY1()
            float r6 = r8.getX2()
            float r7 = r8.getY2()
            r1 = r27
            r1.cubicTo(r2, r3, r4, r5, r6, r7)
            float r1 = r8.getX1()
            float r2 = r8.getY1()
            float r3 = r8.getX2()
            float r4 = r8.getY2()
            goto L195
        L21f:
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeQuadTo
            if (r4 == 0) goto L24e
            r1 = r10
            androidx.compose.ui.graphics.vector.PathNode$RelativeQuadTo r1 = (androidx.compose.ui.graphics.vector.PathNode.RelativeQuadTo) r1
            float r2 = r1.getDx1()
            float r3 = r1.getDy1()
            float r4 = r1.getDx2()
            float r5 = r1.getDy2()
            r14.relativeQuadraticTo(r2, r3, r4, r5)
            float r2 = r1.getDx1()
            float r2 = r2 + r8
            float r3 = r1.getDy1()
            float r3 = r3 + r9
            float r4 = r1.getDx2()
            float r8 = r8 + r4
            float r1 = r1.getDy2()
            goto Lae
        L24e:
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.QuadTo
            if (r4 == 0) goto L27a
            r1 = r10
            androidx.compose.ui.graphics.vector.PathNode$QuadTo r1 = (androidx.compose.ui.graphics.vector.PathNode.QuadTo) r1
            float r2 = r1.getX1()
            float r3 = r1.getY1()
            float r4 = r1.getX2()
            float r5 = r1.getY2()
            r14.quadraticTo(r2, r3, r4, r5)
            float r2 = r1.getX1()
            float r3 = r1.getY1()
            float r4 = r1.getX2()
            float r1 = r1.getY2()
            goto Lca
        L27a:
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeReflectiveQuadTo
            if (r4 == 0) goto L2a6
            boolean r1 = r1.isQuad()
            if (r1 == 0) goto L289
            float r1 = r8 - r2
            float r2 = r9 - r3
            goto L28b
        L289:
            r1 = r12
            r2 = r1
        L28b:
            r3 = r10
            androidx.compose.ui.graphics.vector.PathNode$RelativeReflectiveQuadTo r3 = (androidx.compose.ui.graphics.vector.PathNode.RelativeReflectiveQuadTo) r3
            float r4 = r3.getDx()
            float r5 = r3.getDy()
            r14.relativeQuadraticTo(r1, r2, r4, r5)
            float r1 = r1 + r8
            float r2 = r2 + r9
            float r4 = r3.getDx()
            float r8 = r8 + r4
            float r3 = r3.getDy()
            goto L155
        L2a6:
            boolean r4 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.ReflectiveQuadTo
            if (r4 == 0) goto L2dc
            boolean r1 = r1.isQuad()
            if (r1 == 0) goto L2b6
            float r1 = (float) r5
            float r8 = r8 * r1
            float r8 = r8 - r2
            float r1 = r1 * r9
            float r9 = r1 - r3
        L2b6:
            r1 = r10
            androidx.compose.ui.graphics.vector.PathNode$ReflectiveQuadTo r1 = (androidx.compose.ui.graphics.vector.PathNode.ReflectiveQuadTo) r1
            float r2 = r1.getX()
            float r3 = r1.getY()
            r14.quadraticTo(r8, r9, r2, r3)
            float r2 = r1.getX()
            float r1 = r1.getY()
            r3 = r9
            r0 = r10
            r23 = r12
            r22 = r13
            r24 = r15
            r9 = r1
            r25 = r8
            r8 = r2
            r2 = r25
            goto L36c
        L2dc:
            boolean r1 = r10 instanceof androidx.compose.ui.graphics.vector.PathNode.RelativeArcTo
            if (r1 == 0) goto L329
            r1 = r10
            androidx.compose.ui.graphics.vector.PathNode$RelativeArcTo r1 = (androidx.compose.ui.graphics.vector.PathNode.RelativeArcTo) r1
            float r2 = r1.getArcStartDx()
            float r11 = r2 + r8
            float r2 = r1.getArcStartDy()
            float r6 = r2 + r9
            double r2 = (double) r8
            double r4 = (double) r9
            double r7 = (double) r11
            r9 = r6
            r6 = r7
            r17 = r13
            double r12 = (double) r9
            r20 = r9
            r8 = r12
            float r12 = r1.getHorizontalEllipseRadius()
            double r12 = (double) r12
            r0 = r10
            r21 = r11
            r10 = r12
            float r12 = r1.getVerticalEllipseRadius()
            double r12 = (double) r12
            r22 = r17
            r23 = 0
            float r14 = r1.getTheta()
            r16 = r15
            double r14 = (double) r14
            r24 = r16
            boolean r16 = r1.isMoreThanHalf()
            boolean r17 = r1.isPositiveArc()
            r1 = r27
            drawArc(r1, r2, r4, r6, r8, r10, r12, r14, r16, r17)
            r3 = r20
            r9 = r3
            r2 = r21
            r8 = r2
            goto L36c
        L329:
            r0 = r10
            r23 = r12
            r22 = r13
            r24 = r15
            boolean r1 = r0 instanceof androidx.compose.ui.graphics.vector.PathNode.ArcTo
            if (r1 == 0) goto L36c
            double r2 = (double) r8
            double r4 = (double) r9
            r20 = r0
            androidx.compose.ui.graphics.vector.PathNode$ArcTo r20 = (androidx.compose.ui.graphics.vector.PathNode.ArcTo) r20
            float r1 = r20.getArcStartX()
            double r6 = (double) r1
            float r1 = r20.getArcStartY()
            double r8 = (double) r1
            float r1 = r20.getHorizontalEllipseRadius()
            double r10 = (double) r1
            float r1 = r20.getVerticalEllipseRadius()
            double r12 = (double) r1
            float r1 = r20.getTheta()
            double r14 = (double) r1
            boolean r16 = r20.isMoreThanHalf()
            boolean r17 = r20.isPositiveArc()
            r1 = r27
            drawArc(r1, r2, r4, r6, r8, r10, r12, r14, r16, r17)
            float r1 = r20.getArcStartX()
            float r2 = r20.getArcStartY()
            r8 = r1
            r3 = r2
            r9 = r3
            r2 = r8
        L36c:
            int r13 = r22 + 1
            r14 = r27
            r1 = r0
            r12 = r23
            r15 = r24
            r0 = r26
            goto L2c
        L379:
            return r27
    }

    public static /* synthetic */ androidx.compose.ui.graphics.Path toPath$default(java.util.List r0, androidx.compose.ui.graphics.Path r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L8
            androidx.compose.ui.graphics.Path r1 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
        L8:
            androidx.compose.ui.graphics.Path r0 = toPath(r0, r1)
            return r0
    }

    private static final double toRadians(double r2) {
            r0 = 180(0xb4, float:2.52E-43)
            double r0 = (double) r0
            double r2 = r2 / r0
            r0 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r2 = r2 * r0
            return r2
    }
}
