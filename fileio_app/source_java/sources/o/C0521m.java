package o;
/* renamed from: o.m  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0521m extends o.AbstractC0522n {

    /* renamed from: a  reason: collision with root package name */
    public final long f5209a;

    public C0521m(long r1) {
            r0 = this;
            r0.<init>()
            r0.f5209a = r1
            boolean r1 = Y.d.b0(r1)
            if (r1 == 0) goto Lc
            return
        Lc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "ContextMenuState.Status should never be open with an unspecified offset. Use ContextMenuState.Status.Closed instead."
            r1.<init>(r2)
            throw r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L4
            r5 = 1
            return r5
        L4:
            boolean r0 = r5 instanceof o.C0521m
            if (r0 != 0) goto La
            r5 = 0
            return r5
        La:
            o.m r5 = (o.C0521m) r5
            long r0 = r5.f5209a
            long r2 = r4.f5209a
            boolean r5 = Y.c.b(r2, r0)
            return r5
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f5209a
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Open(offset="
            r0.<init>(r1)
            long r1 = r3.f5209a
            java.lang.String r1 = Y.c.j(r1)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
