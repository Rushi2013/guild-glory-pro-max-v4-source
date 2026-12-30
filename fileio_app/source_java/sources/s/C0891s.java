package s;
/* renamed from: s.s  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0891s extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7125h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ s.u f7126i;

    public C0891s(s.u r1, v1.d r2) {
            r0 = this;
            r0.f7126i = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r2, v1.d r3) {
            r1 = this;
            s.s r2 = new s.s
            s.u r0 = r1.f7126i
            r2.<init>(r0, r3)
            return r2
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r5.f7125h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r6)
            goto L38
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L15:
            Y.d.o0(r6)
            s.u r6 = r5.f7126i
            m.j r6 = r6.f7151v
            java.lang.Float r1 = new java.lang.Float
            r3 = 0
            r1.<init>(r3)
            java.lang.Float r3 = new java.lang.Float
            r4 = 1056964608(0x3f000000, float:0.5)
            r3.<init>(r4)
            r4 = 1137180672(0x43c80000, float:400.0)
            m.Q r3 = m.AbstractC0455e.k(r4, r3, r2)
            r5.f7125h = r2
            java.lang.Object r6 = m.AbstractC0455e.d(r6, r1, r3, r5)
            if (r6 != r0) goto L38
            return r0
        L38:
            r1.m r6 = r1.C0871m.f7018a
            return r6
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            s.s r1 = (s.C0891s) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
