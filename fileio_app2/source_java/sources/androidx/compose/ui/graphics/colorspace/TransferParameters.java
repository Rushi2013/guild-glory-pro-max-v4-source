package androidx.compose.ui.graphics.colorspace;
/* compiled from: TransferParameters.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\""}, d2 = {"Landroidx/compose/ui/graphics/colorspace/TransferParameters;", "", "gamma", "", "a", "b", "c", "d", "e", "f", "(DDDDDDD)V", "getA", "()D", "getB", "getC", "getD", "getE", "getF", "getGamma", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TransferParameters {
    private final double a;
    private final double b;
    private final double c;
    private final double d;
    private final double e;
    private final double f;
    private final double gamma;

    public TransferParameters(double r2, double r4, double r6, double r8, double r10, double r12, double r14) {
            r1 = this;
            r1.<init>()
            r1.gamma = r2
            r1.a = r4
            r1.b = r6
            r1.c = r8
            r1.d = r10
            r1.e = r12
            r1.f = r14
            boolean r0 = java.lang.Double.isNaN(r4)
            if (r0 != 0) goto Lb5
            boolean r6 = java.lang.Double.isNaN(r6)
            if (r6 != 0) goto Lb5
            boolean r6 = java.lang.Double.isNaN(r8)
            if (r6 != 0) goto Lb5
            boolean r6 = java.lang.Double.isNaN(r10)
            if (r6 != 0) goto Lb5
            boolean r6 = java.lang.Double.isNaN(r12)
            if (r6 != 0) goto Lb5
            boolean r6 = java.lang.Double.isNaN(r14)
            if (r6 != 0) goto Lb5
            boolean r6 = java.lang.Double.isNaN(r2)
            if (r6 != 0) goto Lb5
            r6 = 0
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 < 0) goto La0
            r12 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r14 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r14 > 0) goto La0
            int r14 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r14 != 0) goto L5c
            int r14 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r14 == 0) goto L54
            int r14 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r14 == 0) goto L54
            goto L5c
        L54:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Parameter a or g is zero, the transfer function is constant"
            r2.<init>(r3)
            throw r2
        L5c:
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 < 0) goto L6d
            int r10 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r10 == 0) goto L65
            goto L6d
        L65:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Parameter c is zero, the transfer function is constant"
            r2.<init>(r3)
            throw r2
        L6d:
            int r10 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r10 != 0) goto L72
            goto L76
        L72:
            int r10 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r10 != 0) goto L83
        L76:
            int r10 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r10 == 0) goto L7b
            goto L83
        L7b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Parameter a or g is zero, and c is zero, the transfer function is constant"
            r2.<init>(r3)
            throw r2
        L83:
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 < 0) goto L98
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 < 0) goto L90
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 < 0) goto L90
            return
        L90:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "The transfer function must be positive or increasing"
            r2.<init>(r3)
            throw r2
        L98:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "The transfer function must be increasing"
            r2.<init>(r3)
            throw r2
        La0:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Parameter d must be in the range [0..1], was "
            r3.<init>(r4)
            java.lang.StringBuilder r3 = r3.append(r10)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        Lb5:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Parameters cannot be NaN"
            r2.<init>(r3)
            throw r2
    }

    public /* synthetic */ TransferParameters(double r19, double r21, double r23, double r25, double r27, double r29, double r31, int r33, kotlin.jvm.internal.DefaultConstructorMarker r34) {
            r18 = this;
            r0 = r33 & 32
            r1 = 0
            if (r0 == 0) goto L8
            r14 = r1
            goto La
        L8:
            r14 = r29
        La:
            r0 = r33 & 64
            if (r0 == 0) goto L11
            r16 = r1
            goto L13
        L11:
            r16 = r31
        L13:
            r3 = r18
            r4 = r19
            r6 = r21
            r8 = r23
            r10 = r25
            r12 = r27
            r3.<init>(r4, r6, r8, r10, r12, r14, r16)
            return
    }

    public static /* synthetic */ androidx.compose.ui.graphics.colorspace.TransferParameters copy$default(androidx.compose.ui.graphics.colorspace.TransferParameters r15, double r16, double r18, double r20, double r22, double r24, double r26, double r28, int r30, java.lang.Object r31) {
            r0 = r15
            r1 = r30 & 1
            if (r1 == 0) goto L8
            double r1 = r0.gamma
            goto La
        L8:
            r1 = r16
        La:
            r3 = r30 & 2
            if (r3 == 0) goto L11
            double r3 = r0.a
            goto L13
        L11:
            r3 = r18
        L13:
            r5 = r30 & 4
            if (r5 == 0) goto L1a
            double r5 = r0.b
            goto L1c
        L1a:
            r5 = r20
        L1c:
            r7 = r30 & 8
            if (r7 == 0) goto L23
            double r7 = r0.c
            goto L25
        L23:
            r7 = r22
        L25:
            r9 = r30 & 16
            if (r9 == 0) goto L2c
            double r9 = r0.d
            goto L2e
        L2c:
            r9 = r24
        L2e:
            r11 = r30 & 32
            if (r11 == 0) goto L35
            double r11 = r0.e
            goto L37
        L35:
            r11 = r26
        L37:
            r13 = r30 & 64
            if (r13 == 0) goto L3e
            double r13 = r0.f
            goto L40
        L3e:
            r13 = r28
        L40:
            r16 = r1
            r18 = r3
            r20 = r5
            r22 = r7
            r24 = r9
            r26 = r11
            r28 = r13
            androidx.compose.ui.graphics.colorspace.TransferParameters r0 = r15.copy(r16, r18, r20, r22, r24, r26, r28)
            return r0
    }

    public final double component1() {
            r2 = this;
            double r0 = r2.gamma
            return r0
    }

    public final double component2() {
            r2 = this;
            double r0 = r2.a
            return r0
    }

    public final double component3() {
            r2 = this;
            double r0 = r2.b
            return r0
    }

    public final double component4() {
            r2 = this;
            double r0 = r2.c
            return r0
    }

    public final double component5() {
            r2 = this;
            double r0 = r2.d
            return r0
    }

    public final double component6() {
            r2 = this;
            double r0 = r2.e
            return r0
    }

    public final double component7() {
            r2 = this;
            double r0 = r2.f
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.TransferParameters copy(double r17, double r19, double r21, double r23, double r25, double r27, double r29) {
            r16 = this;
            androidx.compose.ui.graphics.colorspace.TransferParameters r15 = new androidx.compose.ui.graphics.colorspace.TransferParameters
            r0 = r15
            r1 = r17
            r3 = r19
            r5 = r21
            r7 = r23
            r9 = r25
            r11 = r27
            r13 = r29
            r0.<init>(r1, r3, r5, r7, r9, r11, r13)
            return r15
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.graphics.colorspace.TransferParameters
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.graphics.colorspace.TransferParameters r8 = (androidx.compose.ui.graphics.colorspace.TransferParameters) r8
            double r3 = r7.gamma
            double r5 = r8.gamma
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L17
            return r2
        L17:
            double r3 = r7.a
            double r5 = r8.a
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L22
            return r2
        L22:
            double r3 = r7.b
            double r5 = r8.b
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L2d
            return r2
        L2d:
            double r3 = r7.c
            double r5 = r8.c
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L38
            return r2
        L38:
            double r3 = r7.d
            double r5 = r8.d
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L43
            return r2
        L43:
            double r3 = r7.e
            double r5 = r8.e
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L4e
            return r2
        L4e:
            double r3 = r7.f
            double r5 = r8.f
            int r8 = java.lang.Double.compare(r3, r5)
            if (r8 == 0) goto L59
            return r2
        L59:
            return r0
    }

    public final double getA() {
            r2 = this;
            double r0 = r2.a
            return r0
    }

    public final double getB() {
            r2 = this;
            double r0 = r2.b
            return r0
    }

    public final double getC() {
            r2 = this;
            double r0 = r2.c
            return r0
    }

    public final double getD() {
            r2 = this;
            double r0 = r2.d
            return r0
    }

    public final double getE() {
            r2 = this;
            double r0 = r2.e
            return r0
    }

    public final double getF() {
            r2 = this;
            double r0 = r2.f
            return r0
    }

    public final double getGamma() {
            r2 = this;
            double r0 = r2.gamma
            return r0
    }

    public int hashCode() {
            r3 = this;
            double r0 = r3.gamma
            int r0 = java.lang.Double.hashCode(r0)
            int r0 = r0 * 31
            double r1 = r3.a
            int r1 = java.lang.Double.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            double r1 = r3.b
            int r1 = java.lang.Double.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            double r1 = r3.c
            int r1 = java.lang.Double.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            double r1 = r3.d
            int r1 = java.lang.Double.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            double r1 = r3.e
            int r1 = java.lang.Double.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            double r1 = r3.f
            int r1 = java.lang.Double.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TransferParameters(gamma="
            r0.<init>(r1)
            double r1 = r3.gamma
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", a="
            java.lang.StringBuilder r0 = r0.append(r1)
            double r1 = r3.a
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", b="
            java.lang.StringBuilder r0 = r0.append(r1)
            double r1 = r3.b
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", c="
            java.lang.StringBuilder r0 = r0.append(r1)
            double r1 = r3.c
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", d="
            java.lang.StringBuilder r0 = r0.append(r1)
            double r1 = r3.d
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", e="
            java.lang.StringBuilder r0 = r0.append(r1)
            double r1 = r3.e
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", f="
            java.lang.StringBuilder r0 = r0.append(r1)
            double r1 = r3.f
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
