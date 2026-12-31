package androidx.compose.ui.graphics;
/* compiled from: Matrix.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 G2\u00020\u0001:\u0001GB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0086\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\u001b\u001a\u00020 2\u0006\u0010!\u001a\u00020 ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u0015\u0010\u001b\u001a\u00020$2\u0006\u0010\u001c\u001a\u00020$¢\u0006\u0004\b\u001e\u0010%J\r\u0010&\u001a\u00020\u0018¢\u0006\u0004\b'\u0010\u001aJ\u0015\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u000e¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u000e¢\u0006\u0004\b-\u0010+J\u0015\u0010.\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u000e¢\u0006\u0004\b/\u0010+J+\u00100\u001a\u00020\u00182\b\b\u0002\u00101\u001a\u00020\u000e2\b\b\u0002\u00102\u001a\u00020\u000e2\b\b\u0002\u00103\u001a\u00020\u000e¢\u0006\u0004\b4\u00105J(\u00106\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u00107\u001a\u00020\u000eH\u0086\n¢\u0006\u0004\b8\u00109J\u0018\u0010:\u001a\u00020\u00182\u0006\u0010;\u001a\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b<\u0010=J\u001b\u0010>\u001a\u00020\u00182\u0006\u0010?\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b@\u0010=J\u000f\u0010A\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DJ+\u0010E\u001a\u00020\u00182\b\b\u0002\u00101\u001a\u00020\u000e2\b\b\u0002\u00102\u001a\u00020\u000e2\b\b\u0002\u00103\u001a\u00020\u000e¢\u0006\u0004\bF\u00105R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006H"}, d2 = {"Landroidx/compose/ui/graphics/Matrix;", "", "values", "", "constructor-impl", "([F)[F", "getValues", "()[F", "equals", "", "other", "equals-impl", "([FLjava/lang/Object;)Z", "get", "", "row", "", "column", "get-impl", "([FII)F", "hashCode", "hashCode-impl", "([F)I", "invert", "", "invert-impl", "([F)V", "map", "rect", "Landroidx/compose/ui/geometry/MutableRect;", "map-impl", "([FLandroidx/compose/ui/geometry/MutableRect;)V", "Landroidx/compose/ui/geometry/Offset;", "point", "map-MK-Hz9U", "([FJ)J", "Landroidx/compose/ui/geometry/Rect;", "([FLandroidx/compose/ui/geometry/Rect;)Landroidx/compose/ui/geometry/Rect;", "reset", "reset-impl", "rotateX", "degrees", "rotateX-impl", "([FF)V", "rotateY", "rotateY-impl", "rotateZ", "rotateZ-impl", "scale", "x", "y", "z", "scale-impl", "([FFFF)V", "set", "v", "set-impl", "([FIIF)V", "setFrom", "matrix", "setFrom-58bKbWc", "([F[F)V", "timesAssign", "m", "timesAssign-58bKbWc", "toString", "", "toString-impl", "([F)Ljava/lang/String;", "translate", "translate-impl", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Matrix {
    public static final androidx.compose.ui.graphics.Matrix.Companion Companion = null;
    public static final int Perspective0 = 3;
    public static final int Perspective1 = 7;
    public static final int Perspective2 = 15;
    public static final int ScaleX = 0;
    public static final int ScaleY = 5;
    public static final int ScaleZ = 10;
    public static final int SkewX = 4;
    public static final int SkewY = 1;
    public static final int TranslateX = 12;
    public static final int TranslateY = 13;
    public static final int TranslateZ = 14;
    private final float[] values;

    /* compiled from: Matrix.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/graphics/Matrix$Companion;", "", "()V", "Perspective0", "", "Perspective1", "Perspective2", "ScaleX", "ScaleY", "ScaleZ", "SkewX", "SkewY", "TranslateX", "TranslateY", "TranslateZ", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.compose.ui.graphics.Matrix$Companion r0 = new androidx.compose.ui.graphics.Matrix$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.Matrix.Companion = r0
            return
    }

    private /* synthetic */ Matrix(float[] r1) {
            r0 = this;
            r0.<init>()
            r0.values = r1
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.graphics.Matrix m4069boximpl(float[] r1) {
            androidx.compose.ui.graphics.Matrix r0 = new androidx.compose.ui.graphics.Matrix
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static float[] m4070constructorimpl(float[] r0) {
            return r0
    }

    /* renamed from: constructor-impl$default  reason: not valid java name */
    public static /* synthetic */ float[] m4071constructorimpl$default(float[] r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L42
            r1 = 16
            float[] r1 = new float[r1]
            r2 = 0
            r0 = 1065353216(0x3f800000, float:1.0)
            r1[r2] = r0
            r2 = 0
            r1[r3] = r2
            r3 = 2
            r1[r3] = r2
            r3 = 3
            r1[r3] = r2
            r3 = 4
            r1[r3] = r2
            r3 = 5
            r1[r3] = r0
            r3 = 6
            r1[r3] = r2
            r3 = 7
            r1[r3] = r2
            r3 = 8
            r1[r3] = r2
            r3 = 9
            r1[r3] = r2
            r3 = 10
            r1[r3] = r0
            r3 = 11
            r1[r3] = r2
            r3 = 12
            r1[r3] = r2
            r3 = 13
            r1[r3] = r2
            r3 = 14
            r1[r3] = r2
            r2 = 15
            r1[r2] = r0
        L42:
            float[] r1 = m4070constructorimpl(r1)
            return r1
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m4072equalsimpl(float[] r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.graphics.Matrix
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.graphics.Matrix r3 = (androidx.compose.ui.graphics.Matrix) r3
            float[] r3 = r3.m4092unboximpl()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L13
            return r1
        L13:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m4073equalsimpl0(float[] r0, float[] r1) {
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            return r0
    }

    /* renamed from: get-impl  reason: not valid java name */
    public static final float m4074getimpl(float[] r0, int r1, int r2) {
            int r1 = r1 * 4
            int r1 = r1 + r2
            r0 = r0[r1]
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m4075hashCodeimpl(float[] r0) {
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    /* renamed from: invert-impl  reason: not valid java name */
    public static final void m4076invertimpl(float[] r44) {
            r0 = 0
            r1 = r44[r0]
            r2 = 1
            r3 = r44[r2]
            r4 = 2
            r5 = r44[r4]
            r6 = 3
            r7 = r44[r6]
            r8 = 4
            r9 = r44[r8]
            r10 = 5
            r11 = r44[r10]
            r12 = 6
            r13 = r44[r12]
            r14 = 7
            r15 = r44[r14]
            r16 = 8
            r14 = r44[r16]
            r17 = 9
            r12 = r44[r17]
            r18 = 10
            r19 = r44[r18]
            r20 = 11
            r21 = r44[r20]
            r22 = 12
            r10 = r44[r22]
            r23 = 13
            r24 = r44[r23]
            r25 = 14
            r26 = r44[r25]
            r27 = 15
            r28 = r44[r27]
            float r29 = r1 * r11
            float r30 = r3 * r9
            float r29 = r29 - r30
            float r30 = r1 * r13
            float r31 = r5 * r9
            float r30 = r30 - r31
            float r31 = r1 * r15
            float r32 = r7 * r9
            float r31 = r31 - r32
            float r32 = r3 * r13
            float r33 = r5 * r11
            float r32 = r32 - r33
            float r33 = r3 * r15
            float r34 = r7 * r11
            float r33 = r33 - r34
            float r34 = r5 * r15
            float r35 = r7 * r13
            float r34 = r34 - r35
            float r35 = r14 * r24
            float r36 = r12 * r10
            float r35 = r35 - r36
            float r36 = r14 * r26
            float r37 = r19 * r10
            float r36 = r36 - r37
            float r37 = r14 * r28
            float r38 = r21 * r10
            float r37 = r37 - r38
            float r38 = r12 * r26
            float r39 = r19 * r24
            float r38 = r38 - r39
            float r39 = r12 * r28
            float r40 = r21 * r24
            float r39 = r39 - r40
            float r40 = r19 * r28
            float r41 = r21 * r26
            float r40 = r40 - r41
            float r41 = r29 * r40
            float r42 = r30 * r39
            float r41 = r41 - r42
            float r42 = r31 * r38
            float r41 = r41 + r42
            float r42 = r32 * r37
            float r41 = r41 + r42
            float r42 = r33 * r36
            float r41 = r41 - r42
            float r42 = r34 * r35
            float r41 = r41 + r42
            r42 = 0
            int r42 = (r41 > r42 ? 1 : (r41 == r42 ? 0 : -1))
            if (r42 != 0) goto L9d
            return
        L9d:
            r42 = 1065353216(0x3f800000, float:1.0)
            float r42 = r42 / r41
            float r41 = r11 * r40
            float r43 = r13 * r39
            float r41 = r41 - r43
            float r43 = r15 * r38
            float r41 = r41 + r43
            float r41 = r41 * r42
            r44[r0] = r41
            float r0 = -r3
            float r0 = r0 * r40
            float r41 = r5 * r39
            float r0 = r0 + r41
            float r41 = r7 * r38
            float r0 = r0 - r41
            float r0 = r0 * r42
            r44[r2] = r0
            float r0 = r24 * r34
            float r2 = r26 * r33
            float r0 = r0 - r2
            float r2 = r28 * r32
            float r0 = r0 + r2
            float r0 = r0 * r42
            r44[r4] = r0
            float r0 = -r12
            float r0 = r0 * r34
            float r2 = r19 * r33
            float r0 = r0 + r2
            float r2 = r21 * r32
            float r0 = r0 - r2
            float r0 = r0 * r42
            r44[r6] = r0
            float r0 = -r9
            float r2 = r0 * r40
            float r4 = r13 * r37
            float r2 = r2 + r4
            float r4 = r15 * r36
            float r2 = r2 - r4
            float r2 = r2 * r42
            r44[r8] = r2
            float r40 = r40 * r1
            float r2 = r5 * r37
            float r40 = r40 - r2
            float r2 = r7 * r36
            float r40 = r40 + r2
            float r40 = r40 * r42
            r2 = 5
            r44[r2] = r40
            float r2 = -r10
            float r4 = r2 * r34
            float r6 = r26 * r31
            float r4 = r4 + r6
            float r6 = r28 * r30
            float r4 = r4 - r6
            float r4 = r4 * r42
            r6 = 6
            r44[r6] = r4
            float r34 = r34 * r14
            float r4 = r19 * r31
            float r34 = r34 - r4
            float r4 = r21 * r30
            float r34 = r34 + r4
            float r34 = r34 * r42
            r4 = 7
            r44[r4] = r34
            float r9 = r9 * r39
            float r4 = r11 * r37
            float r9 = r9 - r4
            float r15 = r15 * r35
            float r9 = r9 + r15
            float r9 = r9 * r42
            r44[r16] = r9
            float r4 = -r1
            float r4 = r4 * r39
            float r37 = r37 * r3
            float r4 = r4 + r37
            float r7 = r7 * r35
            float r4 = r4 - r7
            float r4 = r4 * r42
            r44[r17] = r4
            float r10 = r10 * r33
            float r4 = r24 * r31
            float r10 = r10 - r4
            float r28 = r28 * r29
            float r10 = r10 + r28
            float r10 = r10 * r42
            r44[r18] = r10
            float r4 = -r14
            float r4 = r4 * r33
            float r31 = r31 * r12
            float r4 = r4 + r31
            float r21 = r21 * r29
            float r4 = r4 - r21
            float r4 = r4 * r42
            r44[r20] = r4
            float r0 = r0 * r38
            float r11 = r11 * r36
            float r0 = r0 + r11
            float r13 = r13 * r35
            float r0 = r0 - r13
            float r0 = r0 * r42
            r44[r22] = r0
            float r1 = r1 * r38
            float r3 = r3 * r36
            float r1 = r1 - r3
            float r5 = r5 * r35
            float r1 = r1 + r5
            float r1 = r1 * r42
            r44[r23] = r1
            float r2 = r2 * r32
            float r24 = r24 * r30
            float r2 = r2 + r24
            float r26 = r26 * r29
            float r2 = r2 - r26
            float r2 = r2 * r42
            r44[r25] = r2
            float r14 = r14 * r32
            float r12 = r12 * r30
            float r14 = r14 - r12
            float r19 = r19 * r29
            float r14 = r14 + r19
            float r14 = r14 * r42
            r44[r27] = r14
            return
    }

    /* renamed from: map-MK-Hz9U  reason: not valid java name */
    public static final long m4077mapMKHz9U(float[] r4, long r5) {
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r5)
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            r6 = 3
            r6 = r4[r6]
            float r6 = r6 * r0
            r1 = 7
            r1 = r4[r1]
            float r1 = r1 * r5
            float r6 = r6 + r1
            r1 = 15
            r1 = r4[r1]
            float r6 = r6 + r1
            r1 = 1
            float r2 = (float) r1
            float r2 = r2 / r6
            boolean r6 = java.lang.Float.isInfinite(r2)
            if (r6 != 0) goto L26
            boolean r6 = java.lang.Float.isNaN(r2)
            if (r6 != 0) goto L26
            goto L27
        L26:
            r2 = 0
        L27:
            r6 = 0
            r6 = r4[r6]
            float r6 = r6 * r0
            r3 = 4
            r3 = r4[r3]
            float r3 = r3 * r5
            float r6 = r6 + r3
            r3 = 12
            r3 = r4[r3]
            float r6 = r6 + r3
            float r6 = r6 * r2
            r1 = r4[r1]
            float r1 = r1 * r0
            r0 = 5
            r0 = r4[r0]
            float r0 = r0 * r5
            float r1 = r1 + r0
            r5 = 13
            r4 = r4[r5]
            float r1 = r1 + r4
            float r2 = r2 * r1
            long r4 = androidx.compose.ui.geometry.OffsetKt.Offset(r6, r2)
            return r4
    }

    /* renamed from: map-impl  reason: not valid java name */
    public static final androidx.compose.ui.geometry.Rect m4078mapimpl(float[] r11, androidx.compose.ui.geometry.Rect r12) {
            float r0 = r12.getLeft()
            float r1 = r12.getTop()
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            long r0 = m4077mapMKHz9U(r11, r0)
            float r2 = r12.getLeft()
            float r3 = r12.getBottom()
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r3)
            long r2 = m4077mapMKHz9U(r11, r2)
            float r4 = r12.getRight()
            float r5 = r12.getTop()
            long r4 = androidx.compose.ui.geometry.OffsetKt.Offset(r4, r5)
            long r4 = m4077mapMKHz9U(r11, r4)
            float r6 = r12.getRight()
            float r12 = r12.getBottom()
            long r6 = androidx.compose.ui.geometry.OffsetKt.Offset(r6, r12)
            long r11 = m4077mapMKHz9U(r11, r6)
            float r6 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            float r6 = java.lang.Math.min(r6, r7)
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r8 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r11)
            float r7 = java.lang.Math.min(r7, r8)
            float r6 = java.lang.Math.min(r6, r7)
            float r7 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            float r8 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            float r7 = java.lang.Math.min(r7, r8)
            float r8 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            float r9 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r11)
            float r8 = java.lang.Math.min(r8, r9)
            float r7 = java.lang.Math.min(r7, r8)
            float r8 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            float r9 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            float r8 = java.lang.Math.max(r8, r9)
            float r9 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r10 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r11)
            float r9 = java.lang.Math.max(r9, r10)
            float r8 = java.lang.Math.max(r8, r9)
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            float r0 = java.lang.Math.max(r0, r1)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            float r11 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r11)
            float r11 = java.lang.Math.max(r1, r11)
            float r11 = java.lang.Math.max(r0, r11)
            androidx.compose.ui.geometry.Rect r12 = new androidx.compose.ui.geometry.Rect
            r12.<init>(r6, r7, r8, r11)
            return r12
    }

    /* renamed from: map-impl  reason: not valid java name */
    public static final void m4079mapimpl(float[] r10, androidx.compose.ui.geometry.MutableRect r11) {
            float r0 = r11.getLeft()
            float r1 = r11.getTop()
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            long r0 = m4077mapMKHz9U(r10, r0)
            float r2 = r11.getLeft()
            float r3 = r11.getBottom()
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r3)
            long r2 = m4077mapMKHz9U(r10, r2)
            float r4 = r11.getRight()
            float r5 = r11.getTop()
            long r4 = androidx.compose.ui.geometry.OffsetKt.Offset(r4, r5)
            long r4 = m4077mapMKHz9U(r10, r4)
            float r6 = r11.getRight()
            float r7 = r11.getBottom()
            long r6 = androidx.compose.ui.geometry.OffsetKt.Offset(r6, r7)
            long r6 = m4077mapMKHz9U(r10, r6)
            float r10 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            float r8 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            float r10 = java.lang.Math.min(r10, r8)
            float r8 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r9 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            float r8 = java.lang.Math.min(r8, r9)
            float r10 = java.lang.Math.min(r10, r8)
            r11.setLeft(r10)
            float r10 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            float r8 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            float r10 = java.lang.Math.min(r10, r8)
            float r8 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            float r9 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
            float r8 = java.lang.Math.min(r8, r9)
            float r10 = java.lang.Math.min(r10, r8)
            r11.setTop(r10)
            float r10 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            float r8 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            float r10 = java.lang.Math.max(r10, r8)
            float r8 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r9 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            float r8 = java.lang.Math.max(r8, r9)
            float r10 = java.lang.Math.max(r10, r8)
            r11.setRight(r10)
            float r10 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            float r10 = java.lang.Math.max(r10, r0)
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
            float r0 = java.lang.Math.max(r0, r1)
            float r10 = java.lang.Math.max(r10, r0)
            r11.setBottom(r10)
            return
    }

    /* renamed from: reset-impl  reason: not valid java name */
    public static final void m4080resetimpl(float[] r6) {
            r0 = 0
            r1 = r0
        L2:
            r2 = 4
            if (r1 >= r2) goto L19
            r3 = r0
        L6:
            if (r3 >= r2) goto L16
            if (r1 != r3) goto Ld
            r4 = 1065353216(0x3f800000, float:1.0)
            goto Le
        Ld:
            r4 = 0
        Le:
            int r5 = r3 * 4
            int r5 = r5 + r1
            r6[r5] = r4
            int r3 = r3 + 1
            goto L6
        L16:
            int r1 = r1 + 1
            goto L2
        L19:
            return
    }

    /* renamed from: rotateX-impl  reason: not valid java name */
    public static final void m4081rotateXimpl(float[] r20, float r21) {
            r0 = r21
            double r0 = (double) r0
            r2 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r0 = r0 * r2
            r2 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r0 = r0 / r2
            double r2 = java.lang.Math.cos(r0)
            float r2 = (float) r2
            double r0 = java.lang.Math.sin(r0)
            float r0 = (float) r0
            r1 = 1
            r3 = r20[r1]
            r4 = 2
            r5 = r20[r4]
            float r6 = r3 * r2
            float r7 = r5 * r0
            float r6 = r6 - r7
            float r3 = r3 * r0
            float r5 = r5 * r2
            float r3 = r3 + r5
            r5 = 5
            r7 = r20[r5]
            r8 = 6
            r9 = r20[r8]
            float r10 = r7 * r2
            float r11 = r9 * r0
            float r10 = r10 - r11
            float r7 = r7 * r0
            float r9 = r9 * r2
            float r7 = r7 + r9
            r9 = 9
            r11 = r20[r9]
            r12 = 10
            r13 = r20[r12]
            float r14 = r11 * r2
            float r15 = r13 * r0
            float r14 = r14 - r15
            float r11 = r11 * r0
            float r13 = r13 * r2
            float r11 = r11 + r13
            r13 = 13
            r15 = r20[r13]
            r16 = 14
            r17 = r20[r16]
            float r18 = r15 * r2
            float r19 = r17 * r0
            float r18 = r18 - r19
            float r15 = r15 * r0
            float r17 = r17 * r2
            float r15 = r15 + r17
            r20[r1] = r6
            r20[r4] = r3
            r20[r5] = r10
            r20[r8] = r7
            r20[r9] = r14
            r20[r12] = r11
            r20[r13] = r18
            r20[r16] = r15
            return
    }

    /* renamed from: rotateY-impl  reason: not valid java name */
    public static final void m4082rotateYimpl(float[] r20, float r21) {
            r0 = r21
            double r0 = (double) r0
            r2 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r0 = r0 * r2
            r2 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r0 = r0 / r2
            double r2 = java.lang.Math.cos(r0)
            float r2 = (float) r2
            double r0 = java.lang.Math.sin(r0)
            float r0 = (float) r0
            r1 = 0
            r3 = r20[r1]
            r4 = 2
            r5 = r20[r4]
            float r6 = r3 * r2
            float r7 = r5 * r0
            float r6 = r6 + r7
            float r3 = -r3
            float r3 = r3 * r0
            float r5 = r5 * r2
            float r3 = r3 + r5
            r5 = 4
            r7 = r20[r5]
            r8 = 6
            r9 = r20[r8]
            float r10 = r7 * r2
            float r11 = r9 * r0
            float r10 = r10 + r11
            float r7 = -r7
            float r7 = r7 * r0
            float r9 = r9 * r2
            float r7 = r7 + r9
            r9 = 8
            r11 = r20[r9]
            r12 = 10
            r13 = r20[r12]
            float r14 = r11 * r2
            float r15 = r13 * r0
            float r14 = r14 + r15
            float r11 = -r11
            float r11 = r11 * r0
            float r13 = r13 * r2
            float r11 = r11 + r13
            r13 = 12
            r15 = r20[r13]
            r16 = 14
            r17 = r20[r16]
            float r18 = r15 * r2
            float r19 = r17 * r0
            float r18 = r18 + r19
            float r15 = -r15
            float r15 = r15 * r0
            float r17 = r17 * r2
            float r15 = r15 + r17
            r20[r1] = r6
            r20[r4] = r3
            r20[r5] = r10
            r20[r8] = r7
            r20[r9] = r14
            r20[r12] = r11
            r20[r13] = r18
            r20[r16] = r15
            return
    }

    /* renamed from: rotateZ-impl  reason: not valid java name */
    public static final void m4083rotateZimpl(float[] r20, float r21) {
            r0 = r21
            double r0 = (double) r0
            r2 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r0 = r0 * r2
            r2 = 4640537203540230144(0x4066800000000000, double:180.0)
            double r0 = r0 / r2
            double r2 = java.lang.Math.cos(r0)
            float r2 = (float) r2
            double r0 = java.lang.Math.sin(r0)
            float r0 = (float) r0
            r1 = 0
            r3 = r20[r1]
            r4 = 4
            r5 = r20[r4]
            float r6 = r2 * r3
            float r7 = r0 * r5
            float r6 = r6 + r7
            float r7 = -r0
            float r3 = r3 * r7
            float r5 = r5 * r2
            float r3 = r3 + r5
            r5 = 1
            r8 = r20[r5]
            r9 = 5
            r10 = r20[r9]
            float r11 = r2 * r8
            float r12 = r0 * r10
            float r11 = r11 + r12
            float r8 = r8 * r7
            float r10 = r10 * r2
            float r8 = r8 + r10
            r10 = 2
            r12 = r20[r10]
            r13 = 6
            r14 = r20[r13]
            float r15 = r2 * r12
            float r16 = r0 * r14
            float r15 = r15 + r16
            float r12 = r12 * r7
            float r14 = r14 * r2
            float r12 = r12 + r14
            r14 = 3
            r16 = r20[r14]
            r17 = 7
            r18 = r20[r17]
            float r19 = r2 * r16
            float r0 = r0 * r18
            float r19 = r19 + r0
            float r7 = r7 * r16
            float r2 = r2 * r18
            float r7 = r7 + r2
            r20[r1] = r6
            r20[r5] = r11
            r20[r10] = r15
            r20[r14] = r19
            r20[r4] = r3
            r20[r9] = r8
            r20[r13] = r12
            r20[r17] = r7
            return
    }

    /* renamed from: scale-impl  reason: not valid java name */
    public static final void m4084scaleimpl(float[] r2, float r3, float r4, float r5) {
            r0 = 0
            r1 = r2[r0]
            float r1 = r1 * r3
            r2[r0] = r1
            r0 = 1
            r1 = r2[r0]
            float r1 = r1 * r3
            r2[r0] = r1
            r0 = 2
            r1 = r2[r0]
            float r1 = r1 * r3
            r2[r0] = r1
            r0 = 3
            r1 = r2[r0]
            float r1 = r1 * r3
            r2[r0] = r1
            r3 = 4
            r0 = r2[r3]
            float r0 = r0 * r4
            r2[r3] = r0
            r3 = 5
            r0 = r2[r3]
            float r0 = r0 * r4
            r2[r3] = r0
            r3 = 6
            r0 = r2[r3]
            float r0 = r0 * r4
            r2[r3] = r0
            r3 = 7
            r0 = r2[r3]
            float r0 = r0 * r4
            r2[r3] = r0
            r3 = 8
            r4 = r2[r3]
            float r4 = r4 * r5
            r2[r3] = r4
            r3 = 9
            r4 = r2[r3]
            float r4 = r4 * r5
            r2[r3] = r4
            r3 = 10
            r4 = r2[r3]
            float r4 = r4 * r5
            r2[r3] = r4
            r3 = 11
            r4 = r2[r3]
            float r4 = r4 * r5
            r2[r3] = r4
            return
    }

    /* renamed from: scale-impl$default  reason: not valid java name */
    public static /* synthetic */ void m4085scaleimpl$default(float[] r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r6 == 0) goto L7
            r2 = r0
        L7:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            r3 = r0
        Lc:
            r5 = r5 & 4
            if (r5 == 0) goto L11
            r4 = r0
        L11:
            m4084scaleimpl(r1, r2, r3, r4)
            return
    }

    /* renamed from: set-impl  reason: not valid java name */
    public static final void m4086setimpl(float[] r0, int r1, int r2, float r3) {
            int r1 = r1 * 4
            int r1 = r1 + r2
            r0[r1] = r3
            return
    }

    /* renamed from: setFrom-58bKbWc  reason: not valid java name */
    public static final void m4087setFrom58bKbWc(float[] r2, float[] r3) {
            r0 = 0
        L1:
            r1 = 16
            if (r0 >= r1) goto Lc
            r1 = r3[r0]
            r2[r0] = r1
            int r0 = r0 + 1
            goto L1
        Lc:
            return
    }

    /* renamed from: timesAssign-58bKbWc  reason: not valid java name */
    public static final void m4088timesAssign58bKbWc(float[] r21, float[] r22) {
            r0 = r21
            r1 = r22
            r2 = 0
            float r3 = androidx.compose.ui.graphics.MatrixKt.m4093access$dotp89u6pk(r0, r2, r1, r2)
            r4 = 1
            float r5 = androidx.compose.ui.graphics.MatrixKt.m4093access$dotp89u6pk(r0, r2, r1, r4)
            r6 = 2
            float r7 = androidx.compose.ui.graphics.MatrixKt.m4093access$dotp89u6pk(r0, r2, r1, r6)
            r8 = 3
            float r9 = androidx.compose.ui.graphics.MatrixKt.m4093access$dotp89u6pk(r0, r2, r1, r8)
            float r10 = androidx.compose.ui.graphics.MatrixKt.m4093access$dotp89u6pk(r0, r4, r1, r2)
            float r11 = androidx.compose.ui.graphics.MatrixKt.m4093access$dotp89u6pk(r0, r4, r1, r4)
            float r12 = androidx.compose.ui.graphics.MatrixKt.m4093access$dotp89u6pk(r0, r4, r1, r6)
            float r13 = androidx.compose.ui.graphics.MatrixKt.m4093access$dotp89u6pk(r0, r4, r1, r8)
            float r14 = androidx.compose.ui.graphics.MatrixKt.m4093access$dotp89u6pk(r0, r6, r1, r2)
            float r15 = androidx.compose.ui.graphics.MatrixKt.m4093access$dotp89u6pk(r0, r6, r1, r4)
            float r16 = androidx.compose.ui.graphics.MatrixKt.m4093access$dotp89u6pk(r0, r6, r1, r6)
            float r17 = androidx.compose.ui.graphics.MatrixKt.m4093access$dotp89u6pk(r0, r6, r1, r8)
            float r18 = androidx.compose.ui.graphics.MatrixKt.m4093access$dotp89u6pk(r0, r8, r1, r2)
            float r19 = androidx.compose.ui.graphics.MatrixKt.m4093access$dotp89u6pk(r0, r8, r1, r4)
            float r20 = androidx.compose.ui.graphics.MatrixKt.m4093access$dotp89u6pk(r0, r8, r1, r6)
            float r1 = androidx.compose.ui.graphics.MatrixKt.m4093access$dotp89u6pk(r0, r8, r1, r8)
            r0[r2] = r3
            r0[r4] = r5
            r0[r6] = r7
            r0[r8] = r9
            r2 = 4
            r0[r2] = r10
            r2 = 5
            r0[r2] = r11
            r2 = 6
            r0[r2] = r12
            r2 = 7
            r0[r2] = r13
            r2 = 8
            r0[r2] = r14
            r2 = 9
            r0[r2] = r15
            r2 = 10
            r0[r2] = r16
            r2 = 11
            r0[r2] = r17
            r2 = 12
            r0[r2] = r18
            r2 = 13
            r0[r2] = r19
            r2 = 14
            r0[r2] = r20
            r2 = 15
            r0[r2] = r1
            return
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m4089toStringimpl(float[] r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "\n            |"
            r0.<init>(r1)
            r1 = 0
            r1 = r5[r1]
            java.lang.StringBuilder r1 = r0.append(r1)
            r2 = 32
            java.lang.StringBuilder r1 = r1.append(r2)
            r3 = 1
            r3 = r5[r3]
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            r3 = 2
            r3 = r5[r3]
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            r3 = 3
            r3 = r5[r3]
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r3 = "|\n            |"
            java.lang.StringBuilder r1 = r1.append(r3)
            r4 = 4
            r4 = r5[r4]
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.StringBuilder r1 = r1.append(r2)
            r4 = 5
            r4 = r5[r4]
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.StringBuilder r1 = r1.append(r2)
            r4 = 6
            r4 = r5[r4]
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.StringBuilder r1 = r1.append(r2)
            r4 = 7
            r4 = r5[r4]
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.StringBuilder r1 = r1.append(r3)
            r4 = 8
            r4 = r5[r4]
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.StringBuilder r1 = r1.append(r2)
            r4 = 9
            r4 = r5[r4]
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.StringBuilder r1 = r1.append(r2)
            r4 = 10
            r4 = r5[r4]
            java.lang.StringBuilder r1 = r1.append(r4)
            r1.append(r2)
            r1 = 11
            r1 = r5[r1]
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.StringBuilder r1 = r1.append(r3)
            r3 = 12
            r3 = r5[r3]
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            r3 = 13
            r3 = r5[r3]
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            r3 = 14
            r3 = r5[r3]
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            r2 = 15
            r5 = r5[r2]
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.String r1 = "|\n        "
            r5.append(r1)
            java.lang.String r5 = r0.toString()
            java.lang.String r5 = kotlin.text.StringsKt.trimIndent(r5)
            return r5
    }

    /* renamed from: translate-impl  reason: not valid java name */
    public static final void m4090translateimpl(float[] r7, float r8, float r9, float r10) {
            r0 = 0
            r0 = r7[r0]
            float r0 = r0 * r8
            r1 = 4
            r1 = r7[r1]
            float r1 = r1 * r9
            float r0 = r0 + r1
            r1 = 8
            r1 = r7[r1]
            float r1 = r1 * r10
            float r0 = r0 + r1
            r1 = 12
            r2 = r7[r1]
            float r0 = r0 + r2
            r2 = 1
            r2 = r7[r2]
            float r2 = r2 * r8
            r3 = 5
            r3 = r7[r3]
            float r3 = r3 * r9
            float r2 = r2 + r3
            r3 = 9
            r3 = r7[r3]
            float r3 = r3 * r10
            float r2 = r2 + r3
            r3 = 13
            r4 = r7[r3]
            float r2 = r2 + r4
            r4 = 2
            r4 = r7[r4]
            float r4 = r4 * r8
            r5 = 6
            r5 = r7[r5]
            float r5 = r5 * r9
            float r4 = r4 + r5
            r5 = 10
            r5 = r7[r5]
            float r5 = r5 * r10
            float r4 = r4 + r5
            r5 = 14
            r6 = r7[r5]
            float r4 = r4 + r6
            r6 = 3
            r6 = r7[r6]
            float r6 = r6 * r8
            r8 = 7
            r8 = r7[r8]
            float r8 = r8 * r9
            float r6 = r6 + r8
            r8 = 11
            r8 = r7[r8]
            float r8 = r8 * r10
            float r6 = r6 + r8
            r8 = 15
            r9 = r7[r8]
            float r6 = r6 + r9
            r7[r1] = r0
            r7[r3] = r2
            r7[r5] = r4
            r7[r8] = r6
            return
    }

    /* renamed from: translate-impl$default  reason: not valid java name */
    public static /* synthetic */ void m4091translateimpl$default(float[] r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lb
            r3 = r0
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L10
            r4 = r0
        L10:
            m4090translateimpl(r1, r2, r3, r4)
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            float[] r0 = r1.values
            boolean r2 = m4072equalsimpl(r0, r2)
            return r2
    }

    public final float[] getValues() {
            r1 = this;
            float[] r0 = r1.values
            return r0
    }

    public int hashCode() {
            r1 = this;
            float[] r0 = r1.values
            int r0 = m4075hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            float[] r0 = r1.values
            java.lang.String r0 = m4089toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ float[] m4092unboximpl() {
            r1 = this;
            float[] r0 = r1.values
            return r0
    }
}
