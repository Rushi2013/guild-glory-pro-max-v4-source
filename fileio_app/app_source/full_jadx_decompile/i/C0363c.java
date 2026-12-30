package i;
/* renamed from: i.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0363c implements java.util.Map.Entry {

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Object f4181d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Object f4182e;

    /* renamed from: f  reason: collision with root package name */
    public i.C0363c f4183f;

    /* renamed from: g  reason: collision with root package name */
    public i.C0363c f4184g;

    public C0363c(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.<init>()
            r0.f4181d = r1
            r0.f4182e = r2
            return
    }

    @Override // java.util.Map.Entry
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof i.C0363c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            i.c r5 = (i.C0363c) r5
            java.lang.Object r1 = r5.f4181d
            java.lang.Object r3 = r4.f4181d
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L21
            java.lang.Object r1 = r4.f4182e
            java.lang.Object r5 = r5.f4182e
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L21
            goto L22
        L21:
            r0 = r2
        L22:
            return r0
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getKey() {
            r1 = this;
            java.lang.Object r0 = r1.f4181d
            return r0
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getValue() {
            r1 = this;
            java.lang.Object r0 = r1.f4182e
            return r0
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
            r2 = this;
            java.lang.Object r0 = r2.f4181d
            int r0 = r0.hashCode()
            java.lang.Object r1 = r2.f4182e
            int r1 = r1.hashCode()
            r0 = r0 ^ r1
            return r0
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object setValue(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "An entry modification is not supported"
            r2.<init>(r0)
            throw r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Object r1 = r2.f4181d
            r0.append(r1)
            java.lang.String r1 = "="
            r0.append(r1)
            java.lang.Object r1 = r2.f4182e
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
