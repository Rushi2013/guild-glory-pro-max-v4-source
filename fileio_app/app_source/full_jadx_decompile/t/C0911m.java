package t;
/* renamed from: t.m  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0911m extends S.p implements q0.InterfaceC0763o {

    /* renamed from: q  reason: collision with root package name */
    public androidx.compose.foundation.lazy.layout.a f7256q;

    @Override // q0.InterfaceC0763o
    public final void e(q0.C0745F r3) {
            r2 = this;
            androidx.compose.foundation.lazy.layout.a r0 = r2.f7256q
            java.util.ArrayList r0 = r0.f3492h
            int r1 = r0.size()
            if (r1 > 0) goto Le
            r3.a()
            return
        Le:
            r3 = 0
            java.lang.Object r3 = r0.get(r3)
            A.AbstractC0016m.m(r3)
            r3 = 0
            throw r3
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof t.C0911m
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            t.m r4 = (t.C0911m) r4
            androidx.compose.foundation.lazy.layout.a r1 = r3.f7256q
            androidx.compose.foundation.lazy.layout.a r4 = r4.f7256q
            boolean r4 = D1.i.a(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.a r0 = r1.f7256q
            int r0 = r0.hashCode()
            return r0
    }

    @Override // S.p
    public final void o0() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.a r0 = r1.f7256q
            r0.getClass()
            return
    }

    @Override // S.p
    public final void p0() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.a r0 = r1.f7256q
            r0.c()
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DisplayingDisappearingItemsNode(animator="
            r0.<init>(r1)
            androidx.compose.foundation.lazy.layout.a r1 = r2.f7256q
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
