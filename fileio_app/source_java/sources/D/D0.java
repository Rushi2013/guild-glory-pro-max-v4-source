package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class D0 {

    /* renamed from: a  reason: collision with root package name */
    public final z0.C1003G f545a;

    /* renamed from: b  reason: collision with root package name */
    public final z0.C1003G f546b;

    /* renamed from: c  reason: collision with root package name */
    public final z0.C1003G f547c;

    /* renamed from: d  reason: collision with root package name */
    public final z0.C1003G f548d;

    /* renamed from: e  reason: collision with root package name */
    public final z0.C1003G f549e;

    /* renamed from: f  reason: collision with root package name */
    public final z0.C1003G f550f;

    /* renamed from: g  reason: collision with root package name */
    public final z0.C1003G f551g;

    /* renamed from: h  reason: collision with root package name */
    public final z0.C1003G f552h;

    /* renamed from: i  reason: collision with root package name */
    public final z0.C1003G f553i;

    /* renamed from: j  reason: collision with root package name */
    public final z0.C1003G f554j;

    /* renamed from: k  reason: collision with root package name */
    public final z0.C1003G f555k;

    /* renamed from: l  reason: collision with root package name */
    public final z0.C1003G f556l;

    /* renamed from: m  reason: collision with root package name */
    public final z0.C1003G f557m;

    /* renamed from: n  reason: collision with root package name */
    public final z0.C1003G f558n;

    /* renamed from: o  reason: collision with root package name */
    public final z0.C1003G f559o;

    public D0(z0.C1003G r9, z0.C1003G r10, z0.C1003G r11, z0.C1003G r12, z0.C1003G r13, z0.C1003G r14, int r15) {
            r8 = this;
            z0.G r0 = F.m.f1184d
            z0.G r1 = F.m.f1185e
            z0.G r2 = F.m.f1186f
            z0.G r3 = F.m.f1187g
            r4 = r15 & 16
            if (r4 == 0) goto Le
            z0.G r9 = F.m.f1188h
        Le:
            r4 = r15 & 32
            if (r4 == 0) goto L14
            z0.G r10 = F.m.f1189i
        L14:
            r4 = r15 & 64
            if (r4 == 0) goto L1a
            z0.G r11 = F.m.f1193m
        L1a:
            r4 = r15 & 128(0x80, float:1.8E-43)
            if (r4 == 0) goto L20
            z0.G r12 = F.m.f1194n
        L20:
            z0.G r4 = F.m.f1195o
            z0.G r5 = F.m.f1181a
            r6 = r15 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L2a
            z0.G r13 = F.m.f1182b
        L2a:
            r15 = r15 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto L30
            z0.G r14 = F.m.f1183c
        L30:
            z0.G r15 = F.m.f1190j
            z0.G r6 = F.m.f1191k
            z0.G r7 = F.m.f1192l
            r8.<init>()
            r8.f545a = r0
            r8.f546b = r1
            r8.f547c = r2
            r8.f548d = r3
            r8.f549e = r9
            r8.f550f = r10
            r8.f551g = r11
            r8.f552h = r12
            r8.f553i = r4
            r8.f554j = r5
            r8.f555k = r13
            r8.f556l = r14
            r8.f557m = r15
            r8.f558n = r6
            r8.f559o = r7
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof D.D0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            D.D0 r5 = (D.D0) r5
            z0.G r1 = r5.f545a
            z0.G r3 = r4.f545a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            z0.G r1 = r4.f546b
            z0.G r3 = r5.f546b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            z0.G r1 = r4.f547c
            z0.G r3 = r5.f547c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            z0.G r1 = r4.f548d
            z0.G r3 = r5.f548d
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            z0.G r1 = r4.f549e
            z0.G r3 = r5.f549e
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            z0.G r1 = r4.f550f
            z0.G r3 = r5.f550f
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            z0.G r1 = r4.f551g
            z0.G r3 = r5.f551g
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            z0.G r1 = r4.f552h
            z0.G r3 = r5.f552h
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            z0.G r1 = r4.f553i
            z0.G r3 = r5.f553i
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L6f
            return r2
        L6f:
            z0.G r1 = r4.f554j
            z0.G r3 = r5.f554j
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L7a
            return r2
        L7a:
            z0.G r1 = r4.f555k
            z0.G r3 = r5.f555k
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L85
            return r2
        L85:
            z0.G r1 = r4.f556l
            z0.G r3 = r5.f556l
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L90
            return r2
        L90:
            z0.G r1 = r4.f557m
            z0.G r3 = r5.f557m
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L9b
            return r2
        L9b:
            z0.G r1 = r4.f558n
            z0.G r3 = r5.f558n
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto La6
            return r2
        La6:
            z0.G r1 = r4.f559o
            z0.G r5 = r5.f559o
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto Lb1
            return r2
        Lb1:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            z0.G r0 = r2.f545a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            z0.G r1 = r2.f546b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            z0.G r0 = r2.f547c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            z0.G r1 = r2.f548d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            z0.G r0 = r2.f549e
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            z0.G r1 = r2.f550f
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            z0.G r0 = r2.f551g
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            z0.G r1 = r2.f552h
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            z0.G r0 = r2.f553i
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            z0.G r1 = r2.f554j
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            z0.G r0 = r2.f555k
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            z0.G r1 = r2.f556l
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            z0.G r0 = r2.f557m
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            z0.G r1 = r2.f558n
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            z0.G r0 = r2.f559o
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Typography(displayLarge="
            r0.<init>(r1)
            z0.G r1 = r2.f545a
            r0.append(r1)
            java.lang.String r1 = ", displayMedium="
            r0.append(r1)
            z0.G r1 = r2.f546b
            r0.append(r1)
            java.lang.String r1 = ",displaySmall="
            r0.append(r1)
            z0.G r1 = r2.f547c
            r0.append(r1)
            java.lang.String r1 = ", headlineLarge="
            r0.append(r1)
            z0.G r1 = r2.f548d
            r0.append(r1)
            java.lang.String r1 = ", headlineMedium="
            r0.append(r1)
            z0.G r1 = r2.f549e
            r0.append(r1)
            java.lang.String r1 = ", headlineSmall="
            r0.append(r1)
            z0.G r1 = r2.f550f
            r0.append(r1)
            java.lang.String r1 = ", titleLarge="
            r0.append(r1)
            z0.G r1 = r2.f551g
            r0.append(r1)
            java.lang.String r1 = ", titleMedium="
            r0.append(r1)
            z0.G r1 = r2.f552h
            r0.append(r1)
            java.lang.String r1 = ", titleSmall="
            r0.append(r1)
            z0.G r1 = r2.f553i
            r0.append(r1)
            java.lang.String r1 = ", bodyLarge="
            r0.append(r1)
            z0.G r1 = r2.f554j
            r0.append(r1)
            java.lang.String r1 = ", bodyMedium="
            r0.append(r1)
            z0.G r1 = r2.f555k
            r0.append(r1)
            java.lang.String r1 = ", bodySmall="
            r0.append(r1)
            z0.G r1 = r2.f556l
            r0.append(r1)
            java.lang.String r1 = ", labelLarge="
            r0.append(r1)
            z0.G r1 = r2.f557m
            r0.append(r1)
            java.lang.String r1 = ", labelMedium="
            r0.append(r1)
            z0.G r1 = r2.f558n
            r0.append(r1)
            java.lang.String r1 = ", labelSmall="
            r0.append(r1)
            z0.G r1 = r2.f559o
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
