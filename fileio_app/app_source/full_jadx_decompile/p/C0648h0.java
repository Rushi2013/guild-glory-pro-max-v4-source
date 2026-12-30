package p;
/* renamed from: p.h0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0648h0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5765h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ long f5766i;

    public C0648h0(long r1, v1.d r3) {
            r0 = this;
            r0.f5766i = r1
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            p.h0 r0 = new p.h0
            long r1 = r3.f5766i
            r0.<init>(r1, r5)
            r0.f5765h = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r5) {
            r4 = this;
            Y.d.o0(r5)
            java.lang.Object r5 = r4.f5765h
            p.r0 r5 = (p.C0667r0) r5
            p.u0 r5 = r5.f5856a
            p.U r0 = r5.f5875h
            r1 = 1
            long r2 = r4.f5766i
            p.C0673u0.a(r5, r0, r2, r1)
            r1.m r5 = r1.C0871m.f7018a
            return r5
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            p.r0 r1 = (p.C0667r0) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.h0 r1 = (p.C0648h0) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            return r2
    }
}
