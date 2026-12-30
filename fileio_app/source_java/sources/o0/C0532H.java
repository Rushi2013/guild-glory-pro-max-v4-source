package o0;
/* renamed from: o0.H  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0532H implements o0.InterfaceC0548Y {

    /* renamed from: e  reason: collision with root package name */
    public static final o0.C0532H f5232e = null;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5233d;

    static {
            o0.H r0 = new o0.H
            r1 = 0
            r0.<init>(r1)
            o0.C0532H.f5232e = r0
            return
    }

    public /* synthetic */ C0532H(int r1) {
            r0 = this;
            r0.f5233d = r1
            r0.<init>()
            return
    }

    public long a(long r3, long r5) {
            r2 = this;
            int r0 = r2.f5233d
            switch(r0) {
                case 1: goto L3f;
                default: goto L5;
            }
        L5:
            float r0 = Y.i.d(r3)
            float r1 = Y.i.d(r5)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L24
            float r0 = Y.i.b(r3)
            float r1 = Y.i.b(r5)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L24
            r3 = 1065353216(0x3f800000, float:1.0)
            long r3 = o0.AbstractC0542S.a(r3, r3)
            goto L3e
        L24:
            float r0 = Y.i.d(r5)
            float r1 = Y.i.d(r3)
            float r0 = r0 / r1
            float r5 = Y.i.b(r5)
            float r3 = Y.i.b(r3)
            float r5 = r5 / r3
            float r3 = java.lang.Math.min(r0, r5)
            long r3 = o0.AbstractC0542S.a(r3, r3)
        L3e:
            return r3
        L3f:
            float r0 = Y.i.d(r5)
            float r1 = Y.i.d(r3)
            float r0 = r0 / r1
            float r5 = Y.i.b(r5)
            float r3 = Y.i.b(r3)
            float r5 = r5 / r3
            float r3 = java.lang.Math.min(r0, r5)
            long r3 = o0.AbstractC0542S.a(r3, r3)
            return r3
    }

    @Override // o0.InterfaceC0548Y
    public boolean e(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // o0.InterfaceC0548Y
    public void f(o0.C0547X r1) {
            r0 = this;
            r1.clear()
            return
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.f5233d
            switch(r0) {
                case 3: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = super.toString()
            return r0
        La:
            java.lang.String r0 = "ReusedSlotId"
            return r0
    }
}
