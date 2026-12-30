package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    public final y.s f4764a;

    /* renamed from: b  reason: collision with root package name */
    public final G.C0102j0 f4765b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ m.h0 f4766c;

    public a0(m.h0 r1, y.s r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f4766c = r1
            r0.f4764a = r2
            G.W r1 = G.W.f1429i
            r2 = 0
            G.j0 r1 = G.C0089d.J(r2, r1)
            r0.f4765b = r1
            return
    }

    public final m.Z a(kotlin.jvm.functions.Function1 r9, kotlin.jvm.functions.Function1 r10) {
            r8 = this;
            G.j0 r0 = r8.f4765b
            java.lang.Object r1 = r0.getValue()
            m.Z r1 = (m.Z) r1
            m.h0 r2 = r8.f4766c
            if (r1 != 0) goto L3d
            m.Z r1 = new m.Z
            m.d0 r3 = new m.d0
            java.lang.Object r4 = r2.c()
            java.lang.Object r4 = r10.invoke(r4)
            java.lang.Object r5 = r2.c()
            java.lang.Object r5 = r10.invoke(r5)
            y.s r6 = r8.f4764a
            java.lang.Object r7 = r6.f7949e
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r5 = r7.invoke(r5)
            m.o r5 = (m.AbstractC0465o) r5
            r5.d()
            r3.<init>(r2, r4, r5, r6)
            r1.<init>(r8, r3, r9, r10)
            r0.setValue(r1)
            Q.s r0 = r2.f4834i
            r0.add(r3)
        L3d:
            D1.j r10 = (D1.j) r10
            r1.f4757f = r10
            D1.j r9 = (D1.j) r9
            r1.f4756e = r9
            m.b0 r9 = r2.f()
            r1.a(r9)
            return r1
    }
}
