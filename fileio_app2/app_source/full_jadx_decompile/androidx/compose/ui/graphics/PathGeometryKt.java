package androidx.compose.ui.graphics;
/* compiled from: PathGeometry.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006\u001a \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b*\u00020\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u001a\u0014\u0010\n\u001a\u00020\u0006*\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0006¨\u0006\f"}, d2 = {"floatCountForType", "", "type", "Landroidx/compose/ui/graphics/PathSegment$Type;", "computeDirection", "Landroidx/compose/ui/graphics/Path$Direction;", "Landroidx/compose/ui/graphics/Path;", "divide", "", "contours", "reverse", "destination", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PathGeometryKt {

    /* compiled from: PathGeometry.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.graphics.PathSegment$Type[] r0 = androidx.compose.ui.graphics.PathSegment.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Move     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Line     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Quadratic     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Conic     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Cubic     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Close     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Done     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                androidx.compose.ui.graphics.PathGeometryKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static final androidx.compose.ui.graphics.Path.Direction computeDirection(androidx.compose.ui.graphics.Path r28) {
            androidx.compose.ui.graphics.PathIterator r0 = r28.iterator()
            r1 = 8
            float[] r1 = new float[r1]
            r2 = 0
            r3 = 2
            r4 = 0
            androidx.compose.ui.graphics.PathSegment$Type r5 = androidx.compose.ui.graphics.PathIterator.next$default(r0, r1, r2, r3, r4)
            r6 = 1
            r7 = 0
            r8 = r6
            r9 = r7
            r12 = r9
            r13 = r12
            r18 = r13
            r19 = r18
        L19:
            androidx.compose.ui.graphics.PathSegment$Type r10 = androidx.compose.ui.graphics.PathSegment.Type.Done
            if (r5 == r10) goto Lcf
            int[] r10 = androidx.compose.ui.graphics.PathGeometryKt.WhenMappings.$EnumSwitchMapping$0
            int r11 = r5.ordinal()
            r10 = r10[r11]
            r11 = 5
            r14 = 4
            r15 = 3
            switch(r10) {
                case 1: goto Lbd;
                case 2: goto La3;
                case 3: goto L79;
                case 4: goto L19;
                case 5: goto L5a;
                case 6: goto L2d;
                case 7: goto Lcf;
                default: goto L2b;
            }
        L2b:
            goto Lc9
        L2d:
            float r5 = r12 - r18
            float r5 = java.lang.Math.abs(r5)
            r10 = 895483904(0x35600000, float:8.34465E-7)
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r5 >= 0) goto L45
            float r5 = r13 - r19
            float r5 = java.lang.Math.abs(r5)
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r5 >= 0) goto L45
            goto Lc9
        L45:
            r10 = r12
            r11 = r13
            r14 = r18
            r15 = r19
            r16 = r18
            r17 = r19
            float r5 = androidx.compose.ui.graphics.BezierKt.cubicArea(r10, r11, r12, r13, r14, r15, r16, r17)
            float r9 = r9 + r5
            r12 = r18
            r13 = r19
            goto Lc9
        L5a:
            r10 = r1[r2]
            r5 = r1[r6]
            r12 = r1[r3]
            r13 = r1[r15]
            r14 = r1[r14]
            r15 = r1[r11]
            r20 = 6
            r16 = r1[r20]
            r21 = 7
            r17 = r1[r21]
            r11 = r5
            float r5 = androidx.compose.ui.graphics.BezierKt.cubicArea(r10, r11, r12, r13, r14, r15, r16, r17)
            float r9 = r9 + r5
            r12 = r1[r20]
            r13 = r1[r21]
            goto Lc9
        L79:
            r20 = r1[r2]
            r21 = r1[r6]
            r5 = r1[r3]
            r10 = r1[r15]
            r12 = r1[r14]
            r13 = r1[r11]
            float r11 = r5 - r20
            r14 = 1059760811(0x3f2aaaab, float:0.6666667)
            float r11 = r11 * r14
            float r22 = r20 + r11
            float r11 = r10 - r21
            float r11 = r11 * r14
            float r23 = r21 + r11
            float r5 = r5 - r12
            float r5 = r5 * r14
            float r24 = r12 + r5
            float r10 = r10 - r13
            float r10 = r10 * r14
            float r25 = r13 + r10
            r26 = r12
            r27 = r13
            float r5 = androidx.compose.ui.graphics.BezierKt.cubicArea(r20, r21, r22, r23, r24, r25, r26, r27)
            goto Lbb
        La3:
            r22 = r1[r2]
            r23 = r1[r6]
            r12 = r1[r3]
            r13 = r1[r15]
            r20 = r22
            r21 = r23
            r24 = r12
            r25 = r13
            r26 = r12
            r27 = r13
            float r5 = androidx.compose.ui.graphics.BezierKt.cubicArea(r20, r21, r22, r23, r24, r25, r26, r27)
        Lbb:
            float r9 = r9 + r5
            goto Lc9
        Lbd:
            if (r8 != 0) goto Lc0
            goto Lcf
        Lc0:
            r5 = r1[r2]
            r8 = r1[r6]
            r18 = r5
            r19 = r8
            r8 = r2
        Lc9:
            androidx.compose.ui.graphics.PathSegment$Type r5 = androidx.compose.ui.graphics.PathIterator.next$default(r0, r1, r2, r3, r4)
            goto L19
        Lcf:
            int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r0 < 0) goto Ld6
            androidx.compose.ui.graphics.Path$Direction r0 = androidx.compose.ui.graphics.Path.Direction.Clockwise
            goto Ld8
        Ld6:
            androidx.compose.ui.graphics.Path$Direction r0 = androidx.compose.ui.graphics.Path.Direction.CounterClockwise
        Ld8:
            return r0
    }

    public static final java.util.List<androidx.compose.ui.graphics.Path> divide(androidx.compose.ui.graphics.Path r17, java.util.List<androidx.compose.ui.graphics.Path> r18) {
            r0 = r18
            androidx.compose.ui.graphics.Path r1 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            androidx.compose.ui.graphics.PathIterator r2 = r17.iterator()
            r3 = 8
            float[] r3 = new float[r3]
            r4 = 0
            r5 = 2
            r6 = 0
            androidx.compose.ui.graphics.PathSegment$Type r7 = androidx.compose.ui.graphics.PathIterator.next$default(r2, r3, r4, r5, r6)
            r8 = 1
            r9 = r8
            r16 = r9
        L19:
            androidx.compose.ui.graphics.PathSegment$Type r10 = androidx.compose.ui.graphics.PathSegment.Type.Done
            if (r7 == r10) goto L73
            int[] r10 = androidx.compose.ui.graphics.PathGeometryKt.WhenMappings.$EnumSwitchMapping$0
            int r11 = r7.ordinal()
            r10 = r10[r11]
            r11 = 5
            r12 = 4
            r13 = 3
            switch(r10) {
                case 1: goto L59;
                case 2: goto L50;
                case 3: goto L44;
                case 4: goto L19;
                case 5: goto L30;
                case 6: goto L2c;
                case 7: goto L19;
                default: goto L2b;
            }
        L2b:
            goto L6e
        L2c:
            r1.close()
            goto L6e
        L30:
            r10 = r3[r5]
            r7 = r3[r13]
            r12 = r3[r12]
            r13 = r3[r11]
            r9 = 6
            r14 = r3[r9]
            r9 = 7
            r15 = r3[r9]
            r9 = r1
            r11 = r7
            r9.cubicTo(r10, r11, r12, r13, r14, r15)
            goto L57
        L44:
            r7 = r3[r5]
            r9 = r3[r13]
            r10 = r3[r12]
            r11 = r3[r11]
            r1.quadraticTo(r7, r9, r10, r11)
            goto L57
        L50:
            r7 = r3[r5]
            r9 = r3[r13]
            r1.lineTo(r7, r9)
        L57:
            r9 = r4
            goto L6e
        L59:
            if (r16 != 0) goto L64
            if (r9 != 0) goto L64
            r0.add(r1)
            androidx.compose.ui.graphics.Path r1 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
        L64:
            r7 = r3[r4]
            r9 = r3[r8]
            r1.moveTo(r7, r9)
            r16 = r4
            r9 = r8
        L6e:
            androidx.compose.ui.graphics.PathSegment$Type r7 = androidx.compose.ui.graphics.PathIterator.next$default(r2, r3, r4, r5, r6)
            goto L19
        L73:
            if (r16 != 0) goto L7a
            if (r9 != 0) goto L7a
            r0.add(r1)
        L7a:
            return r0
    }

    public static /* synthetic */ java.util.List divide$default(androidx.compose.ui.graphics.Path r0, java.util.List r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto Lb
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
        Lb:
            java.util.List r0 = divide(r0, r1)
            return r0
    }

    private static final int floatCountForType(androidx.compose.ui.graphics.PathSegment.Type r2) {
            int[] r0 = androidx.compose.ui.graphics.PathGeometryKt.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 0
            r1 = 8
            switch(r2) {
                case 1: goto L1a;
                case 2: goto L18;
                case 3: goto L16;
                case 4: goto L14;
                case 5: goto L14;
                case 6: goto L1b;
                case 7: goto L1b;
                default: goto Le;
            }
        Le:
            kotlin.NoWhenBranchMatchedException r2 = new kotlin.NoWhenBranchMatchedException
            r2.<init>()
            throw r2
        L14:
            r0 = r1
            goto L1b
        L16:
            r0 = 6
            goto L1b
        L18:
            r0 = 4
            goto L1b
        L1a:
            r0 = 2
        L1b:
            return r0
    }

    public static final androidx.compose.ui.graphics.Path reverse(androidx.compose.ui.graphics.Path r19, androidx.compose.ui.graphics.Path r20) {
            r7 = r20
            androidx.compose.ui.graphics.PathIterator r0 = r19.iterator()
            r8 = 0
            int r1 = r0.calculateSize(r8)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>(r1)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>(r1)
            r1 = 8
            float[] r1 = new float[r1]
            r11 = 2
            r2 = 0
            androidx.compose.ui.graphics.PathSegment$Type r3 = androidx.compose.ui.graphics.PathIterator.next$default(r0, r1, r8, r11, r2)
        L1f:
            androidx.compose.ui.graphics.PathSegment$Type r4 = androidx.compose.ui.graphics.PathSegment.Type.Done
            if (r3 == r4) goto L3f
            r9.add(r3)
            androidx.compose.ui.graphics.PathSegment$Type r4 = androidx.compose.ui.graphics.PathSegment.Type.Close
            if (r3 == r4) goto L3a
            int r3 = floatCountForType(r3)
            float[] r3 = java.util.Arrays.copyOf(r1, r3)
            java.lang.String r4 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            r10.add(r3)
        L3a:
            androidx.compose.ui.graphics.PathSegment$Type r3 = androidx.compose.ui.graphics.PathIterator.next$default(r0, r1, r8, r11, r2)
            goto L1f
        L3f:
            int r0 = r10.size()
            int r1 = r9.size()
            r12 = 1
            int r1 = r1 - r12
            r13 = r1
            r14 = r8
            r1 = r12
        L4c:
            r2 = -1
            if (r2 >= r13) goto Ld2
            if (r1 == 0) goto L6a
            int r0 = r0 + (-1)
            java.lang.Object r1 = r10.get(r0)
            float[] r1 = (float[]) r1
            int r2 = kotlin.collections.ArraysKt.getLastIndex(r1)
            int r3 = r2 + (-1)
            r3 = r1[r3]
            r2 = r1[r2]
            r7.moveTo(r3, r2)
            r15 = r0
            r16 = r8
            goto L74
        L6a:
            java.lang.Object r2 = r10.get(r0)
            float[] r2 = (float[]) r2
            r15 = r0
            r16 = r1
            r1 = r2
        L74:
            java.lang.Object r0 = r9.get(r13)
            androidx.compose.ui.graphics.PathSegment$Type r0 = (androidx.compose.ui.graphics.PathSegment.Type) r0
            int[] r2 = androidx.compose.ui.graphics.PathGeometryKt.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r2[r0]
            if (r0 == r12) goto Lc6
            if (r0 == r11) goto Lbc
            r2 = 3
            if (r0 == r2) goto Lb0
            r3 = 5
            if (r0 == r3) goto L95
            r1 = 6
            if (r0 == r1) goto L93
        L8f:
            r0 = r15
            r1 = r16
            goto Lce
        L93:
            r14 = r12
            goto L8f
        L95:
            r0 = 4
            r4 = r1[r0]
            r3 = r1[r3]
            r5 = r1[r11]
            r6 = r1[r2]
            r17 = r1[r8]
            r18 = r1[r12]
            r0 = r20
            r1 = r4
            r2 = r3
            r3 = r5
            r4 = r6
            r5 = r17
            r6 = r18
            r0.cubicTo(r1, r2, r3, r4, r5, r6)
            goto Lc3
        Lb0:
            r0 = r1[r11]
            r2 = r1[r2]
            r3 = r1[r8]
            r1 = r1[r12]
            r7.quadraticTo(r0, r2, r3, r1)
            goto Lc3
        Lbc:
            r0 = r1[r8]
            r1 = r1[r12]
            r7.lineTo(r0, r1)
        Lc3:
            int r15 = r15 + (-1)
            goto L8f
        Lc6:
            if (r14 == 0) goto Lcc
            r20.close()
            r14 = r8
        Lcc:
            r1 = r12
            r0 = r15
        Lce:
            int r13 = r13 + (-1)
            goto L4c
        Ld2:
            if (r14 == 0) goto Ld7
            r20.close()
        Ld7:
            return r7
    }

    public static /* synthetic */ androidx.compose.ui.graphics.Path reverse$default(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.Path r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L8
            androidx.compose.ui.graphics.Path r1 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
        L8:
            androidx.compose.ui.graphics.Path r0 = reverse(r0, r1)
            return r0
    }
}
