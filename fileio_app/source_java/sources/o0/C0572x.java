package o0;
/* renamed from: o0.x  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0572x extends q0.AbstractC0741B {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ o0.C0525A f5307b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function2 f5308c;

    public C0572x(o0.C0525A r1, kotlin.jvm.functions.Function2 r2, java.lang.String r3) {
            r0 = this;
            r0.f5307b = r1
            r0.f5308c = r2
            r0.<init>(r3)
            return
    }

    @Override // o0.InterfaceC0529E
    public final o0.InterfaceC0530F c(o0.InterfaceC0531G r7, java.util.List r8, long r9) {
            r6 = this;
            o0.A r2 = r6.f5307b
            L0.k r8 = r7.getLayoutDirection()
            o0.v r0 = r2.f5220k
            r0.f5298d = r8
            float r8 = r7.b()
            r0.f5299e = r8
            float r8 = r7.q()
            r0.f5300f = r8
            boolean r7 = r7.A()
            kotlin.jvm.functions.Function2 r8 = r6.f5308c
            r1 = 0
            if (r7 != 0) goto L40
            q0.D r7 = r2.f5213d
            q0.D r7 = r7.f6101f
            if (r7 == 0) goto L40
            r2.f5217h = r1
            L0.a r7 = new L0.a
            r7.<init>(r9)
            o0.t r9 = r2.f5221l
            java.lang.Object r7 = r8.invoke(r9, r7)
            r4 = r7
            o0.F r4 = (o0.InterfaceC0530F) r4
            int r3 = r2.f5217h
            o0.w r7 = new o0.w
            r5 = 0
            r0 = r7
            r1 = r4
            r0.<init>(r1, r2, r3, r4, r5)
            return r7
        L40:
            r2.f5216g = r1
            L0.a r7 = new L0.a
            r7.<init>(r9)
            java.lang.Object r7 = r8.invoke(r0, r7)
            r4 = r7
            o0.F r4 = (o0.InterfaceC0530F) r4
            int r3 = r2.f5216g
            o0.w r7 = new o0.w
            r5 = 1
            r0 = r7
            r1 = r4
            r0.<init>(r1, r2, r3, r4, r5)
            return r7
    }
}
