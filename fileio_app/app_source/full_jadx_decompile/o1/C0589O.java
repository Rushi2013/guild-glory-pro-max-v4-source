package o1;
/* renamed from: o1.O  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0589O extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ android.content.Context f5361h;

    public C0589O(android.content.Context r1, v1.d r2) {
            r0 = this;
            r0.f5361h = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r2, v1.d r3) {
            r1 = this;
            o1.O r2 = new o1.O
            android.content.Context r0 = r1.f5361h
            r2.<init>(r0, r3)
            return r2
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r1) {
            r0 = this;
            Y.d.o0(r1)
            java.io.File r1 = p1.AbstractC0718r.f6036a
            android.content.Context r1 = r0.f5361h
            D1.i.b(r1)
            p1.A r1 = p1.AbstractC0718r.a(r1)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            o1.O r1 = (o1.C0589O) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
