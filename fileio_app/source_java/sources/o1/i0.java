package o1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i0 implements kotlin.jvm.functions.Function3 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ q1.C0782i f5457d;

    public i0(q1.C0782i r1) {
            r0 = this;
            r0.<init>()
            r0.f5457d = r1
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(java.lang.Object r31, java.lang.Object r32, java.lang.Object r33) {
            r30 = this;
            r0 = r31
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r13 = r32
            G.p r13 = (G.C0113p) r13
            r1 = r33
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.String r2 = "inner"
            D1.i.e(r0, r2)
            r2 = r1 & 6
            if (r2 != 0) goto L23
            boolean r2 = r13.h(r0)
            if (r2 == 0) goto L21
            r2 = 4
            goto L22
        L21:
            r2 = 2
        L22:
            r1 = r1 | r2
        L23:
            r26 = r1
            r1 = r26 & 19
            r2 = 18
            if (r1 != r2) goto L37
            boolean r1 = r13.B()
            if (r1 != 0) goto L32
            goto L37
        L32:
            r13.P()
            goto Lea
        L37:
            S.i r1 = S.b.f2838i
            r8 = 0
            o0.E r1 = r.AbstractC0798n.e(r1, r8)
            int r2 = r13.f1510P
            G.n0 r3 = r13.m()
            androidx.compose.foundation.layout.FillElement r4 = androidx.compose.foundation.layout.b.f3476a
            S.q r4 = S.a.d(r13, r4)
            q0.i r5 = q0.InterfaceC0758j.f6322c
            r5.getClass()
            q0.n r5 = q0.C0757i.f6317b
            r13.Y()
            boolean r6 = r13.f1509O
            if (r6 == 0) goto L5c
            r13.l(r5)
            goto L5f
        L5c:
            r13.h0()
        L5f:
            q0.h r5 = q0.C0757i.f6320e
            G.C0089d.Q(r13, r1, r5)
            q0.h r1 = q0.C0757i.f6319d
            G.C0089d.Q(r13, r3, r1)
            q0.h r1 = q0.C0757i.f6321f
            boolean r3 = r13.f1509O
            if (r3 != 0) goto L7d
            java.lang.Object r3 = r13.K()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            boolean r3 = D1.i.a(r3, r5)
            if (r3 != 0) goto L80
        L7d:
            A.AbstractC0016m.k(r2, r13, r2, r1)
        L80:
            q0.h r1 = q0.C0757i.f6318c
            G.C0089d.Q(r13, r4, r1)
            r1 = 29515158(0x1c25d96, float:7.1398634E-38)
            r13.U(r1)
            r5 = r30
            q1.i r1 = r5.f5457d
            java.lang.String r1 = r1.f6415q
            int r1 = r1.length()
            if (r1 != 0) goto Ld8
            long r3 = q1.AbstractC0781h.f6395q
            r1 = 15
            long r27 = F1.a.O(r1)
            E0.l r22 = E0.l.f991g
            K0.g r6 = new K0.g
            r1 = 6
            r6.<init>(r1)
            r24 = 0
            r25 = 130514(0x1fdd2, float:1.82889E-40)
            java.lang.String r1 = "Enter guild ID"
            r2 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 200070(0x30d86, float:2.80358E-40)
            r29 = r6
            r5 = r27
            r8 = r22
            r31 = r13
            r13 = r29
            r22 = r31
            D.C0.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r1 = r31
            r2 = 0
            goto Lda
        Ld8:
            r2 = r8
            r1 = r13
        Lda:
            r1.p(r2)
            r2 = r26 & 14
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.invoke(r1, r2)
            r0 = 1
            r1.p(r0)
        Lea:
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
