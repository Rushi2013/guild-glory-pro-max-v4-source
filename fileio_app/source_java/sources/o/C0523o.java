package o;
/* renamed from: o.o  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0523o {

    /* renamed from: a  reason: collision with root package name */
    public final G.C0102j0 f5210a;

    public C0523o() {
            r2 = this;
            o.l r0 = o.C0520l.f5208a
            r2.<init>()
            G.W r1 = G.W.f1429i
            G.j0 r0 = G.C0089d.J(r0, r1)
            r2.f5210a = r0
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r2 instanceof o.C0523o
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            o.o r2 = (o.C0523o) r2
            G.j0 r2 = r2.f5210a
            java.lang.Object r2 = r2.getValue()
            o.n r2 = (o.AbstractC0522n) r2
            G.j0 r0 = r1.f5210a
            java.lang.Object r0 = r0.getValue()
            o.n r0 = (o.AbstractC0522n) r0
            boolean r2 = D1.i.a(r2, r0)
            return r2
    }

    public final int hashCode() {
            r1 = this;
            G.j0 r0 = r1.f5210a
            java.lang.Object r0 = r0.getValue()
            o.n r0 = (o.AbstractC0522n) r0
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ContextMenuState(status="
            r0.<init>(r1)
            G.j0 r1 = r2.f5210a
            java.lang.Object r1 = r1.getValue()
            o.n r1 = (o.AbstractC0522n) r1
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
