package i;
/* renamed from: i.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class C0366f implements java.lang.Iterable {

    /* renamed from: d  reason: collision with root package name */
    public i.C0363c f4188d;

    /* renamed from: e  reason: collision with root package name */
    public i.C0363c f4189e;

    /* renamed from: f  reason: collision with root package name */
    public final java.util.WeakHashMap f4190f;

    /* renamed from: g  reason: collision with root package name */
    public int f4191g;

    public C0366f() {
            r1 = this;
            r1.<init>()
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            r1.f4190f = r0
            r0 = 0
            r1.f4191g = r0
            return
    }

    public i.C0363c a(java.lang.Object r3) {
            r2 = this;
            i.c r0 = r2.f4188d
        L2:
            if (r0 == 0) goto L10
            java.lang.Object r1 = r0.f4181d
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto Ld
            goto L10
        Ld:
            i.c r0 = r0.f4183f
            goto L2
        L10:
            return r0
    }

    public java.lang.Object b(java.lang.Object r4) {
            r3 = this;
            i.c r4 = r3.a(r4)
            r0 = 0
            if (r4 != 0) goto L8
            return r0
        L8:
            int r1 = r3.f4191g
            int r1 = r1 + (-1)
            r3.f4191g = r1
            java.util.WeakHashMap r1 = r3.f4190f
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L2e
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
        L1e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r1.next()
            i.e r2 = (i.AbstractC0365e) r2
            r2.a(r4)
            goto L1e
        L2e:
            i.c r1 = r4.f4184g
            if (r1 == 0) goto L37
            i.c r2 = r4.f4183f
            r1.f4183f = r2
            goto L3b
        L37:
            i.c r2 = r4.f4183f
            r3.f4188d = r2
        L3b:
            i.c r2 = r4.f4183f
            if (r2 == 0) goto L42
            r2.f4184g = r1
            goto L44
        L42:
            r3.f4189e = r1
        L44:
            r4.f4183f = r0
            r4.f4184g = r0
            java.lang.Object r4 = r4.f4182e
            return r4
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof i.C0366f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            i.f r7 = (i.C0366f) r7
            int r1 = r6.f4191g
            int r3 = r7.f4191g
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L1b:
            r3 = r1
            i.b r3 = (i.C0362b) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            r4 = r7
            i.b r4 = (i.C0362b) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L44
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L3b
            if (r4 != 0) goto L43
        L3b:
            if (r3 == 0) goto L1b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L53
            i.b r7 = (i.C0362b) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L53
            goto L54
        L53:
            r0 = r2
        L54:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.util.Iterator r0 = r4.iterator()
            r1 = 0
        L5:
            r2 = r0
            i.b r2 = (i.C0362b) r2
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L1a
            java.lang.Object r2 = r2.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            int r2 = r2.hashCode()
            int r1 = r1 + r2
            goto L5
        L1a:
            return r1
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator iterator() {
            r4 = this;
            i.b r0 = new i.b
            i.c r1 = r4.f4188d
            i.c r2 = r4.f4189e
            r3 = 0
            r0.<init>(r1, r2, r3)
            java.util.WeakHashMap r1 = r4.f4190f
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.put(r0, r2)
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            java.util.Iterator r1 = r4.iterator()
        Lb:
            r2 = r1
            i.b r2 = (i.C0362b) r2
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2d
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.String r3 = r3.toString()
            r0.append(r3)
            boolean r2 = r2.hasNext()
            if (r2 == 0) goto Lb
            java.lang.String r2 = ", "
            r0.append(r2)
            goto Lb
        L2d:
            java.lang.String r1 = "]"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
