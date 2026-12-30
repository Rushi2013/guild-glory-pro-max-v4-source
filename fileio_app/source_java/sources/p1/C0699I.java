package p1;
/* renamed from: p1.I  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0699I {

    /* renamed from: a  reason: collision with root package name */
    public final int f5943a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.String f5944b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f5945c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f5946d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f5947e;

    /* renamed from: f  reason: collision with root package name */
    public final java.lang.String f5948f;

    /* renamed from: g  reason: collision with root package name */
    public final java.lang.String f5949g;

    /* renamed from: h  reason: collision with root package name */
    public final int f5950h;

    /* renamed from: i  reason: collision with root package name */
    public final java.util.ArrayList f5951i;

    public C0699I(int r1, java.lang.String r2, boolean r3, boolean r4, boolean r5, java.lang.String r6, java.lang.String r7, int r8, java.util.ArrayList r9) {
            r0 = this;
            r0.<init>()
            r0.f5943a = r1
            r0.f5944b = r2
            r0.f5945c = r3
            r0.f5946d = r4
            r0.f5947e = r5
            r0.f5948f = r6
            r0.f5949g = r7
            r0.f5950h = r8
            r0.f5951i = r9
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p1.C0699I
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            p1.I r5 = (p1.C0699I) r5
            int r1 = r5.f5943a
            int r3 = r4.f5943a
            if (r3 == r1) goto L13
            return r2
        L13:
            java.lang.String r1 = r4.f5944b
            java.lang.String r3 = r5.f5944b
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            boolean r1 = r4.f5945c
            boolean r3 = r5.f5945c
            if (r1 == r3) goto L25
            return r2
        L25:
            boolean r1 = r4.f5946d
            boolean r3 = r5.f5946d
            if (r1 == r3) goto L2c
            return r2
        L2c:
            boolean r1 = r4.f5947e
            boolean r3 = r5.f5947e
            if (r1 == r3) goto L33
            return r2
        L33:
            java.lang.String r1 = r4.f5948f
            java.lang.String r3 = r5.f5948f
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L3e
            return r2
        L3e:
            java.lang.String r1 = r4.f5949g
            java.lang.String r3 = r5.f5949g
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L49
            return r2
        L49:
            int r1 = r4.f5950h
            int r3 = r5.f5950h
            if (r1 == r3) goto L50
            return r2
        L50:
            java.util.ArrayList r1 = r4.f5951i
            java.util.ArrayList r5 = r5.f5951i
            boolean r5 = r1.equals(r5)
            if (r5 != 0) goto L5b
            return r2
        L5b:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f5943a
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f5944b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            boolean r0 = r3.f5945c
            int r0 = A.AbstractC0016m.c(r2, r1, r0)
            boolean r2 = r3.f5946d
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            boolean r2 = r3.f5947e
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            java.lang.String r2 = r3.f5948f
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            java.lang.String r0 = r3.f5949g
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r2 = r3.f5950h
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            java.util.ArrayList r1 = r3.f5951i
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TargetSquadRow(squadNo="
            r0.<init>(r1)
            int r1 = r2.f5943a
            r0.append(r1)
            java.lang.String r1 = ", region="
            r0.append(r1)
            java.lang.String r1 = r2.f5944b
            r0.append(r1)
            java.lang.String r1 = ", eligible="
            r0.append(r1)
            boolean r1 = r2.f5945c
            r0.append(r1)
            java.lang.String r1 = ", running="
            r0.append(r1)
            boolean r1 = r2.f5946d
            r0.append(r1)
            java.lang.String r1 = ", stopping="
            r0.append(r1)
            boolean r1 = r2.f5947e
            r0.append(r1)
            java.lang.String r1 = ", phase="
            r0.append(r1)
            java.lang.String r1 = r2.f5948f
            r0.append(r1)
            java.lang.String r1 = ", statusText="
            r0.append(r1)
            java.lang.String r1 = r2.f5949g
            r0.append(r1)
            java.lang.String r1 = ", liveMatches="
            r0.append(r1)
            int r1 = r2.f5950h
            r0.append(r1)
            java.lang.String r1 = ", memberUids="
            r0.append(r1)
            java.util.ArrayList r1 = r2.f5951i
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
