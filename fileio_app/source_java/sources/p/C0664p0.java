package p;
/* renamed from: p.p0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0664p0 implements p.U {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p.C0673u0 f5839a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ p.C0667r0 f5840b;

    public C0664p0(p.C0673u0 r1, p.C0667r0 r2) {
            r0 = this;
            r0.<init>()
            r0.f5839a = r1
            r0.f5840b = r2
            return
    }

    @Override // p.U
    public final float a(float r7) {
            r6 = this;
            p.u0 r0 = r6.f5839a
            long r1 = r0.g(r7)
            long r1 = r0.d(r1)
            p.r0 r7 = r6.f5840b
            p.u0 r7 = r7.f5856a
            r3 = 2
            r7.f5874g = r3
            n.c0 r4 = r7.f5869b
            if (r4 == 0) goto L2e
            p.m0 r5 = r7.f5868a
            boolean r5 = r5.a()
            if (r5 != 0) goto L25
            p.m0 r5 = r7.f5868a
            boolean r5 = r5.d()
            if (r5 == 0) goto L2e
        L25:
            int r3 = r7.f5874g
            A.h0 r7 = r7.f5877j
            long r1 = r4.f(r1, r3, r7)
            goto L34
        L2e:
            p.U r4 = r7.f5875h
            long r1 = p.C0673u0.a(r7, r4, r1, r3)
        L34:
            float r7 = r0.f(r1)
            float r7 = r0.c(r7)
            return r7
    }
}
