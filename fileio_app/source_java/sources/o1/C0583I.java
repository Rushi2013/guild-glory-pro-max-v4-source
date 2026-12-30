package o1;
/* renamed from: o1.I  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0583I implements kotlin.jvm.functions.Function2 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ q1.C0782i f5338d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ s.u f5339e;

    public C0583I(q1.C0782i r1, s.u r2) {
            r0 = this;
            r0.<init>()
            r0.f5338d = r1
            r0.f5339e = r2
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r28, java.lang.Object r29) {
            r27 = this;
            r0 = r27
            r1 = 0
            r9 = r28
            G.p r9 = (G.C0113p) r9
            r2 = r29
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r2 = r2 & 3
            r3 = 2
            if (r2 != r3) goto L20
            boolean r2 = r9.B()
            if (r2 != 0) goto L1b
            goto L20
        L1b:
            r9.P()
            goto L10c
        L20:
            q1.i r2 = r0.f5338d
            java.util.List r3 = r2.f6414p
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto Lc0
            r2 = -1080760022(0xffffffffbf94e92a, float:-1.1633656)
            r9.U(r2)
            r2 = 18
            float r2 = (float) r2
            androidx.compose.foundation.layout.FillElement r3 = androidx.compose.foundation.layout.b.f3477b
            S.q r2 = androidx.compose.foundation.layout.b.i(r3, r2)
            S.i r3 = S.b.f2833d
            o0.E r3 = r.AbstractC0798n.e(r3, r1)
            int r4 = r9.f1510P
            G.n0 r5 = r9.m()
            S.q r2 = S.a.d(r9, r2)
            q0.i r6 = q0.InterfaceC0758j.f6322c
            r6.getClass()
            q0.n r6 = q0.C0757i.f6317b
            r9.Y()
            boolean r7 = r9.f1509O
            if (r7 == 0) goto L5b
            r9.l(r6)
            goto L5e
        L5b:
            r9.h0()
        L5e:
            q0.h r6 = q0.C0757i.f6320e
            G.C0089d.Q(r9, r3, r6)
            q0.h r3 = q0.C0757i.f6319d
            G.C0089d.Q(r9, r5, r3)
            q0.h r3 = q0.C0757i.f6321f
            boolean r5 = r9.f1509O
            if (r5 != 0) goto L7c
            java.lang.Object r5 = r9.K()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            boolean r5 = D1.i.a(r5, r6)
            if (r5 != 0) goto L7f
        L7c:
            A.AbstractC0016m.k(r4, r9, r4, r3)
        L7f:
            q0.h r3 = q0.C0757i.f6318c
            G.C0089d.Q(r9, r2, r3)
            long r4 = q1.AbstractC0781h.f6383e
            r2 = 13
            long r6 = F1.a.O(r2)
            E0.l r23 = E0.l.f991g
            r25 = 0
            r26 = 131026(0x1ffd2, float:1.83607E-40)
            java.lang.String r2 = "No accounts yet. Tap Generate."
            r3 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 200070(0x30d86, float:2.80358E-40)
            r28 = r9
            r9 = r23
            r23 = r28
            D.C0.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r2 = 1
            r13 = r28
            r13.p(r2)
            r13.p(r1)
            goto L10c
        Lc0:
            r13 = r9
            r3 = -1080412729(0xffffffffbf9a35c7, float:-1.2047662)
            r13.U(r3)
            r3 = 14
            float r3 = (float) r3
            r.H r4 = new r.H
            r4.<init>(r3, r3, r3, r3)
            r.b r3 = r.AbstractC0794j.f6502a
            r3 = 8
            float r3 = (float) r3
            r.g r6 = new r.g
            r6.<init>(r3)
            r3 = -1558863360(0xffffffffa315a200, float:-8.111611E-18)
            r13.U(r3)
            boolean r3 = r13.h(r2)
            java.lang.Object r5 = r13.K()
            if (r3 != 0) goto Led
            G.W r3 = G.C0105l.f1474a
            if (r5 != r3) goto Lf5
        Led:
            o1.G r5 = new o1.G
            r5.<init>(r1, r2)
            r13.e0(r5)
        Lf5:
            r10 = r5
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r13.p(r1)
            r7 = 0
            r12 = 24966(0x6186, float:3.4985E-41)
            androidx.compose.foundation.layout.FillElement r2 = androidx.compose.foundation.layout.b.f3477b
            s.u r3 = r0.f5339e
            r5 = 0
            r8 = 0
            r9 = 0
            r11 = r13
            Y.h.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.p(r1)
        L10c:
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }
}
