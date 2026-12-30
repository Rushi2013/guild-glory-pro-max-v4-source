package Z;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C extends Z.M {

    /* renamed from: g  reason: collision with root package name */
    public final java.util.ArrayList f3193g;

    /* renamed from: h  reason: collision with root package name */
    public final java.util.ArrayList f3194h;

    /* renamed from: i  reason: collision with root package name */
    public final long f3195i;

    /* renamed from: j  reason: collision with root package name */
    public final long f3196j;

    /* renamed from: k  reason: collision with root package name */
    public final int f3197k;

    public C(java.util.ArrayList r1, java.util.ArrayList r2, long r3, long r5, int r7) {
            r0 = this;
            r0.<init>()
            r0.f3193g = r1
            r0.f3194h = r2
            r0.f3195i = r3
            r0.f3196j = r5
            r0.f3197k = r7
            return
    }

    @Override // Z.M
    public final android.graphics.Shader G(long r23) {
            r22 = this;
            r0 = r22
            long r1 = r0.f3195i
            float r3 = Y.c.d(r1)
            r4 = 2139095040(0x7f800000, float:Infinity)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L13
            float r3 = Y.i.d(r23)
            goto L17
        L13:
            float r3 = Y.c.d(r1)
        L17:
            float r5 = Y.c.e(r1)
            int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r5 != 0) goto L24
            float r1 = Y.i.b(r23)
            goto L28
        L24:
            float r1 = Y.c.e(r1)
        L28:
            long r5 = r0.f3196j
            float r2 = Y.c.d(r5)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L37
            float r2 = Y.i.d(r23)
            goto L3b
        L37:
            float r2 = Y.c.d(r5)
        L3b:
            float r7 = Y.c.e(r5)
            int r4 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r4 != 0) goto L48
            float r4 = Y.i.b(r23)
            goto L4c
        L48:
            float r4 = Y.c.e(r5)
        L4c:
            long r5 = Y.d.z(r3, r1)
            long r1 = Y.d.z(r2, r4)
            java.util.ArrayList r3 = r0.f3193g
            java.util.ArrayList r4 = r0.f3194h
            int r7 = r3.size()
            int r8 = r4.size()
            if (r7 != r8) goto L20b
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 0
            r9 = 1
            r10 = 26
            if (r7 < r10) goto L6c
            r13 = 0
            goto L89
        L6c:
            int r7 = s1.m.G(r3)
            r12 = r9
            r13 = 0
        L72:
            if (r12 >= r7) goto L89
            java.lang.Object r14 = r3.get(r12)
            Z.t r14 = (Z.C0218t) r14
            long r14 = r14.f3290a
            float r14 = Z.C0218t.d(r14)
            int r14 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r14 != 0) goto L86
            int r13 = r13 + 1
        L86:
            int r12 = r12 + 1
            goto L72
        L89:
            android.graphics.LinearGradient r7 = new android.graphics.LinearGradient
            float r15 = Y.c.d(r5)
            float r16 = Y.c.e(r5)
            float r17 = Y.c.d(r1)
            float r18 = Y.c.e(r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r1 < r10) goto Lbd
            int r1 = r3.size()
            int[] r2 = new int[r1]
            r5 = 0
        La6:
            if (r5 >= r1) goto Lb9
            java.lang.Object r6 = r3.get(r5)
            Z.t r6 = (Z.C0218t) r6
            long r11 = r6.f3290a
            int r6 = Z.J.B(r11)
            r2[r5] = r6
            int r5 = r5 + 1
            goto La6
        Lb9:
            r19 = r2
            goto L150
        Lbd:
            int r1 = r3.size()
            int r1 = r1 + r13
            int[] r1 = new int[r1]
            int r2 = s1.m.G(r3)
            int r5 = r3.size()
            r6 = 0
            r10 = 0
        Lce:
            if (r6 >= r5) goto L14e
            java.lang.Object r11 = r3.get(r6)
            Z.t r11 = (Z.C0218t) r11
            long r11 = r11.f3290a
            float r14 = Z.C0218t.d(r11)
            int r14 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r14 != 0) goto L141
            if (r6 != 0) goto Lf9
            int r11 = r10 + 1
            java.lang.Object r12 = r3.get(r9)
            Z.t r12 = (Z.C0218t) r12
            r14 = r10
            long r9 = r12.f3290a
            long r9 = Z.C0218t.b(r8, r9)
            int r9 = Z.J.B(r9)
            r1[r14] = r9
            r10 = r11
            goto L14a
        Lf9:
            r14 = r10
            if (r6 != r2) goto L113
            int r10 = r14 + 1
            int r9 = r6 + (-1)
            java.lang.Object r9 = r3.get(r9)
            Z.t r9 = (Z.C0218t) r9
            long r11 = r9.f3290a
            long r11 = Z.C0218t.b(r8, r11)
            int r9 = Z.J.B(r11)
            r1[r14] = r9
            goto L14a
        L113:
            int r9 = r6 + (-1)
            java.lang.Object r9 = r3.get(r9)
            Z.t r9 = (Z.C0218t) r9
            long r9 = r9.f3290a
            int r11 = r14 + 1
            long r9 = Z.C0218t.b(r8, r9)
            int r9 = Z.J.B(r9)
            r1[r14] = r9
            int r9 = r6 + 1
            java.lang.Object r9 = r3.get(r9)
            Z.t r9 = (Z.C0218t) r9
            long r9 = r9.f3290a
            int r12 = r14 + 2
            long r9 = Z.C0218t.b(r8, r9)
            int r9 = Z.J.B(r9)
            r1[r11] = r9
            r10 = r12
            goto L14a
        L141:
            r14 = r10
            int r10 = r14 + 1
            int r9 = Z.J.B(r11)
            r1[r14] = r9
        L14a:
            int r6 = r6 + 1
            r9 = 1
            goto Lce
        L14e:
            r19 = r1
        L150:
            if (r13 != 0) goto L176
            int r1 = r4.size()
            float[] r1 = new float[r1]
            java.util.Iterator r2 = r4.iterator()
            r3 = 0
        L15d:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L173
            java.lang.Object r4 = r2.next()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            int r5 = r3 + 1
            r1[r3] = r4
            r3 = r5
            goto L15d
        L173:
            r20 = r1
            goto L1ca
        L176:
            int r1 = r3.size()
            int r1 = r1 + r13
            float[] r1 = new float[r1]
            r2 = 0
            java.lang.Object r5 = r4.get(r2)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r1[r2] = r5
            int r2 = s1.m.G(r3)
            r5 = 1
            r6 = 1
        L190:
            if (r5 >= r2) goto L1b9
            java.lang.Object r9 = r3.get(r5)
            Z.t r9 = (Z.C0218t) r9
            long r9 = r9.f3290a
            java.lang.Object r11 = r4.get(r5)
            java.lang.Number r11 = (java.lang.Number) r11
            float r11 = r11.floatValue()
            int r12 = r6 + 1
            r1[r6] = r11
            float r9 = Z.C0218t.d(r9)
            int r9 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r9 != 0) goto L1b5
            int r6 = r6 + 2
            r1[r12] = r11
            goto L1b6
        L1b5:
            r6 = r12
        L1b6:
            int r5 = r5 + 1
            goto L190
        L1b9:
            int r2 = s1.m.G(r3)
            java.lang.Object r2 = r4.get(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r1[r6] = r2
            goto L173
        L1ca:
            int r1 = r0.f3197k
            r2 = 0
            boolean r2 = Z.J.r(r1, r2)
            if (r2 == 0) goto L1d8
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
        L1d5:
            r21 = r1
            goto L206
        L1d8:
            r2 = 1
            boolean r2 = Z.J.r(r1, r2)
            if (r2 == 0) goto L1e2
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.REPEAT
            goto L1d5
        L1e2:
            r2 = 2
            boolean r2 = Z.J.r(r1, r2)
            if (r2 == 0) goto L1ec
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.MIRROR
            goto L1d5
        L1ec:
            r2 = 3
            boolean r1 = Z.J.r(r1, r2)
            if (r1 == 0) goto L203
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r1 < r2) goto L200
            Z.S r1 = Z.S.f3251a
            android.graphics.Shader$TileMode r1 = r1.b()
            goto L1d5
        L200:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
            goto L1d5
        L203:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
            goto L1d5
        L206:
            r14 = r7
            r14.<init>(r15, r16, r17, r18, r19, r20, r21)
            return r7
        L20b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "colors and colorStops arguments must have equal length."
            r1.<init>(r2)
            throw r1
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof Z.C
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Z.C r8 = (Z.C) r8
            java.util.ArrayList r1 = r8.f3193g
            java.util.ArrayList r3 = r7.f3193g
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.ArrayList r1 = r7.f3194h
            java.util.ArrayList r3 = r8.f3194h
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            long r3 = r7.f3195i
            long r5 = r8.f3195i
            boolean r1 = Y.c.b(r3, r5)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            long r3 = r7.f3196j
            long r5 = r8.f3196j
            boolean r1 = Y.c.b(r3, r5)
            if (r1 != 0) goto L38
            return r2
        L38:
            int r1 = r7.f3197k
            int r8 = r8.f3197k
            boolean r8 = Z.J.r(r1, r8)
            if (r8 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final int hashCode() {
            r5 = this;
            java.util.ArrayList r0 = r5.f3193g
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.util.ArrayList r2 = r5.f3194h
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            long r3 = r5.f3195i
            int r0 = A.AbstractC0016m.b(r2, r1, r3)
            long r2 = r5.f3196j
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            int r1 = r5.f3197k
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r6 = this;
            long r0 = r6.f3195i
            boolean r2 = Y.d.Z(r0)
            java.lang.String r3 = ""
            java.lang.String r4 = ", "
            if (r2 == 0) goto L22
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "start="
            r2.<init>(r5)
            java.lang.String r0 = Y.c.j(r0)
            r2.append(r0)
            r2.append(r4)
            java.lang.String r0 = r2.toString()
            goto L23
        L22:
            r0 = r3
        L23:
            long r1 = r6.f3196j
            boolean r5 = Y.d.Z(r1)
            if (r5 == 0) goto L40
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "end="
            r3.<init>(r5)
            java.lang.String r1 = Y.c.j(r1)
            r3.append(r1)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
        L40:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "LinearGradient(colors="
            r1.<init>(r2)
            java.util.ArrayList r2 = r6.f3193g
            r1.append(r2)
            java.lang.String r2 = ", stops="
            r1.append(r2)
            java.util.ArrayList r2 = r6.f3194h
            r1.append(r2)
            r1.append(r4)
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = "tileMode="
            r1.append(r0)
            int r0 = r6.f3197k
            r2 = 0
            boolean r2 = Z.J.r(r0, r2)
            if (r2 == 0) goto L70
            java.lang.String r0 = "Clamp"
            goto L90
        L70:
            r2 = 1
            boolean r2 = Z.J.r(r0, r2)
            if (r2 == 0) goto L7a
            java.lang.String r0 = "Repeated"
            goto L90
        L7a:
            r2 = 2
            boolean r2 = Z.J.r(r0, r2)
            if (r2 == 0) goto L84
            java.lang.String r0 = "Mirror"
            goto L90
        L84:
            r2 = 3
            boolean r0 = Z.J.r(r0, r2)
            if (r0 == 0) goto L8e
            java.lang.String r0 = "Decal"
            goto L90
        L8e:
            java.lang.String r0 = "Unknown"
        L90:
            r1.append(r0)
            r0 = 41
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
    }
}
