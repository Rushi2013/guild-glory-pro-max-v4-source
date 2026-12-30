package L;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class a implements java.util.Map.Entry, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Object f1866d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Object f1867e;

    public a(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.<init>()
            r0.f1866d = r1
            r0.f1867e = r2
            return
    }

    @Override // java.util.Map.Entry
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof java.util.Map.Entry
            if (r0 == 0) goto L7
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            goto L8
        L7:
            r4 = 0
        L8:
            r0 = 0
            if (r4 == 0) goto L26
            java.lang.Object r1 = r4.getKey()
            java.lang.Object r2 = r3.f1866d
            boolean r1 = D1.i.a(r1, r2)
            if (r1 == 0) goto L26
            java.lang.Object r4 = r4.getValue()
            java.lang.Object r1 = r3.getValue()
            boolean r4 = D1.i.a(r4, r1)
            if (r4 == 0) goto L26
            r0 = 1
        L26:
            return r0
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getKey() {
            r1 = this;
            java.lang.Object r0 = r1.f1866d
            return r0
    }

    @Override // java.util.Map.Entry
    public java.lang.Object getValue() {
            r1 = this;
            java.lang.Object r0 = r1.f1867e
            return r0
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.Object r1 = r3.f1866d
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            java.lang.Object r2 = r3.getValue()
            if (r2 == 0) goto L15
            int r0 = r2.hashCode()
        L15:
            r0 = r0 ^ r1
            return r0
    }

    @Override // java.util.Map.Entry
    public java.lang.Object setValue(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Object r1 = r2.f1866d
            r0.append(r1)
            r1 = 61
            r0.append(r1)
            java.lang.Object r1 = r2.getValue()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
