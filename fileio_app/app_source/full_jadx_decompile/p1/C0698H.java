package p1;
/* renamed from: p1.H  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0698H {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5930a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f5931b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f5932c;

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.String f5933d;

    /* renamed from: e  reason: collision with root package name */
    public final int f5934e;

    /* renamed from: f  reason: collision with root package name */
    public final int f5935f;

    /* renamed from: g  reason: collision with root package name */
    public final int f5936g;

    /* renamed from: h  reason: collision with root package name */
    public final int f5937h;

    /* renamed from: i  reason: collision with root package name */
    public final java.lang.Double f5938i;

    /* renamed from: j  reason: collision with root package name */
    public final java.lang.String f5939j;

    /* renamed from: k  reason: collision with root package name */
    public final java.util.List f5940k;

    /* renamed from: l  reason: collision with root package name */
    public final java.util.List f5941l;

    /* renamed from: m  reason: collision with root package name */
    public final java.util.List f5942m;

    public /* synthetic */ C0698H(boolean r15, java.util.ArrayList r16, java.util.List r17, int r18) {
            r14 = this;
            s1.t r11 = s1.t.f7169d
            r0 = r18
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto La
            r12 = r11
            goto Lc
        La:
            r12 = r16
        Lc:
            r2 = 0
            r3 = 0
            java.lang.String r4 = "BR_RANK"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            java.lang.String r10 = ""
            r0 = r14
            r1 = r15
            r13 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    public C0698H(boolean r2, boolean r3, boolean r4, java.lang.String r5, int r6, int r7, int r8, int r9, java.lang.Double r10, java.lang.String r11, java.util.List r12, java.util.List r13, java.util.List r14) {
            r1 = this;
            java.lang.String r0 = "mode"
            D1.i.e(r5, r0)
            java.lang.String r0 = "statusLabel"
            D1.i.e(r11, r0)
            java.lang.String r0 = "squads"
            D1.i.e(r12, r0)
            java.lang.String r0 = "accounts"
            D1.i.e(r13, r0)
            java.lang.String r0 = "logs"
            D1.i.e(r14, r0)
            r1.<init>()
            r1.f5930a = r2
            r1.f5931b = r3
            r1.f5932c = r4
            r1.f5933d = r5
            r1.f5934e = r6
            r1.f5935f = r7
            r1.f5936g = r8
            r1.f5937h = r9
            r1.f5938i = r10
            r1.f5939j = r11
            r1.f5940k = r12
            r1.f5941l = r13
            r1.f5942m = r14
            return
    }

    public final int a() {
            r5 = this;
            boolean r0 = r5.f5931b
            r1 = 0
            if (r0 != 0) goto L6
            goto L3e
        L6:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r2 = r5.f5940k
            java.util.Iterator r2 = r2.iterator()
        L11:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L26
            java.lang.Object r3 = r2.next()
            r4 = r3
            p1.I r4 = (p1.C0699I) r4
            boolean r4 = r4.f5946d
            if (r4 == 0) goto L11
            r0.add(r3)
            goto L11
        L26:
            java.util.Iterator r0 = r0.iterator()
        L2a:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r0.next()
            p1.I r2 = (p1.C0699I) r2
            java.util.ArrayList r2 = r2.f5951i
            int r2 = r2.size()
            int r1 = r1 + r2
            goto L2a
        L3e:
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p1.C0698H
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            p1.H r5 = (p1.C0698H) r5
            boolean r1 = r5.f5930a
            boolean r3 = r4.f5930a
            if (r3 == r1) goto L13
            return r2
        L13:
            boolean r1 = r4.f5931b
            boolean r3 = r5.f5931b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            boolean r1 = r4.f5932c
            boolean r3 = r5.f5932c
            if (r1 == r3) goto L21
            return r2
        L21:
            java.lang.String r1 = r4.f5933d
            java.lang.String r3 = r5.f5933d
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L2c
            return r2
        L2c:
            int r1 = r4.f5934e
            int r3 = r5.f5934e
            if (r1 == r3) goto L33
            return r2
        L33:
            int r1 = r4.f5935f
            int r3 = r5.f5935f
            if (r1 == r3) goto L3a
            return r2
        L3a:
            int r1 = r4.f5936g
            int r3 = r5.f5936g
            if (r1 == r3) goto L41
            return r2
        L41:
            int r1 = r4.f5937h
            int r3 = r5.f5937h
            if (r1 == r3) goto L48
            return r2
        L48:
            java.lang.Double r1 = r4.f5938i
            java.lang.Double r3 = r5.f5938i
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L53
            return r2
        L53:
            java.lang.String r1 = r4.f5939j
            java.lang.String r3 = r5.f5939j
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L5e
            return r2
        L5e:
            java.util.List r1 = r4.f5940k
            java.util.List r3 = r5.f5940k
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L69
            return r2
        L69:
            java.util.List r1 = r4.f5941l
            java.util.List r3 = r5.f5941l
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L74
            return r2
        L74:
            java.util.List r1 = r4.f5942m
            java.util.List r5 = r5.f5942m
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L7f
            return r2
        L7f:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f5930a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f5931b
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            boolean r2 = r3.f5932c
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            java.lang.String r2 = r3.f5933d
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            int r0 = r3.f5934e
            int r0 = m.AbstractC0457g.a(r0, r2, r1)
            int r2 = r3.f5935f
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            int r2 = r3.f5936g
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            int r2 = r3.f5937h
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            java.lang.Double r2 = r3.f5938i
            if (r2 != 0) goto L3b
            r2 = 0
            goto L3f
        L3b:
            int r2 = r2.hashCode()
        L3f:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r3.f5939j
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            java.util.List r0 = r3.f5940k
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.util.List r2 = r3.f5941l
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            java.util.List r0 = r3.f5942m
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TargetSnapshot(initialized="
            r0.<init>(r1)
            boolean r1 = r2.f5930a
            r0.append(r1)
            java.lang.String r1 = ", running="
            r0.append(r1)
            boolean r1 = r2.f5931b
            r0.append(r1)
            java.lang.String r1 = ", stopping="
            r0.append(r1)
            boolean r1 = r2.f5932c
            r0.append(r1)
            java.lang.String r1 = ", mode="
            r0.append(r1)
            java.lang.String r1 = r2.f5933d
            r0.append(r1)
            java.lang.String r1 = ", rounds="
            r0.append(r1)
            int r1 = r2.f5934e
            r0.append(r1)
            java.lang.String r1 = ", liveMatches="
            r0.append(r1)
            int r1 = r2.f5935f
            r0.append(r1)
            java.lang.String r1 = ", doneMatches="
            r0.append(r1)
            int r1 = r2.f5936g
            r0.append(r1)
            java.lang.String r1 = ", failedMatches="
            r0.append(r1)
            int r1 = r2.f5937h
            r0.append(r1)
            java.lang.String r1 = ", avgHonor="
            r0.append(r1)
            java.lang.Double r1 = r2.f5938i
            r0.append(r1)
            java.lang.String r1 = ", statusLabel="
            r0.append(r1)
            java.lang.String r1 = r2.f5939j
            r0.append(r1)
            java.lang.String r1 = ", squads="
            r0.append(r1)
            java.util.List r1 = r2.f5940k
            r0.append(r1)
            java.lang.String r1 = ", accounts="
            r0.append(r1)
            java.util.List r1 = r2.f5941l
            r0.append(r1)
            java.lang.String r1 = ", logs="
            r0.append(r1)
            java.util.List r1 = r2.f5942m
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
