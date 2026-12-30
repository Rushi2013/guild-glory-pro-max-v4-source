package i;
/* renamed from: i.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0361a extends i.C0366f {

    /* renamed from: h  reason: collision with root package name */
    public final java.util.HashMap f4177h;

    public C0361a() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f4177h = r0
            return
    }

    @Override // i.C0366f
    public final i.C0363c a(java.lang.Object r2) {
            r1 = this;
            java.util.HashMap r0 = r1.f4177h
            java.lang.Object r2 = r0.get(r2)
            i.c r2 = (i.C0363c) r2
            return r2
    }

    @Override // i.C0366f
    public final java.lang.Object b(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = super.b(r3)
            java.util.HashMap r1 = r2.f4177h
            r1.remove(r3)
            return r0
    }
}
