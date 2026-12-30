package D;
/* renamed from: D.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0057g implements o0.InterfaceC0529E {
    public static final void b(java.util.ArrayList r2, D1.r r3, o0.InterfaceC0531G r4, java.util.ArrayList r5, java.util.ArrayList r6, D1.r r7, java.util.ArrayList r8, D1.r r9, D1.r r10) {
            float r0 = D.AbstractC0064n.f768d
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L11
            int r1 = r3.f941d
            int r4 = r4.k(r0)
            int r4 = r4 + r1
            r3.f941d = r4
        L11:
            java.util.List r4 = s1.l.d0(r5)
            r0 = 0
            r2.add(r0, r4)
            int r2 = r7.f941d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r6.add(r2)
            int r2 = r3.f941d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r8.add(r2)
            int r2 = r3.f941d
            int r4 = r7.f941d
            int r2 = r2 + r4
            r3.f941d = r2
            int r2 = r9.f941d
            int r3 = r10.f941d
            int r2 = java.lang.Math.max(r2, r3)
            r9.f941d = r2
            r5.clear()
            r10.f941d = r0
            r7.f941d = r0
            return
    }

    @Override // o0.InterfaceC0529E
    public final o0.InterfaceC0530F c(o0.InterfaceC0531G r23, java.util.List r24, long r25) {
            r22 = this;
            r9 = r23
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            D1.r r13 = new D1.r
            r13.<init>()
            D1.r r14 = new D1.r
            r14.<init>()
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            D1.r r8 = new D1.r
            r8.<init>()
            D1.r r7 = new D1.r
            r7.<init>()
            int r6 = r24.size()
            r0 = 0
            r5 = r0
        L30:
            if (r5 >= r6) goto Lc7
            r4 = r24
            java.lang.Object r0 = r4.get(r5)
            o0.D r0 = (o0.InterfaceC0528D) r0
            r2 = r25
            o0.M r1 = r0.a(r2)
            boolean r0 = r15.isEmpty()
            r16 = r13
            float r13 = D.AbstractC0064n.f767c
            if (r0 != 0) goto L89
            int r0 = r8.f941d
            int r17 = r9.k(r13)
            int r17 = r17 + r0
            int r0 = r1.f5239d
            int r0 = r17 + r0
            r17 = r1
            int r1 = L0.a.h(r25)
            if (r0 > r1) goto L6c
            r19 = r6
            r21 = r8
            r18 = r10
            r20 = r12
            r10 = r17
            r17 = r5
        L6a:
            r12 = r7
            goto L95
        L6c:
            float r0 = D.AbstractC0064n.f765a
            r0 = r10
            r18 = r10
            r10 = r17
            r1 = r14
            r2 = r23
            r3 = r15
            r4 = r11
            r17 = r5
            r5 = r7
            r19 = r6
            r6 = r12
            r20 = r12
            r12 = r7
            r7 = r16
            r21 = r8
            b(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            goto L95
        L89:
            r17 = r5
            r19 = r6
            r21 = r8
            r18 = r10
            r20 = r12
            r10 = r1
            goto L6a
        L95:
            boolean r0 = r15.isEmpty()
            r8 = r21
            if (r0 != 0) goto La6
            int r0 = r8.f941d
            int r1 = r9.k(r13)
            int r1 = r1 + r0
            r8.f941d = r1
        La6:
            r15.add(r10)
            int r0 = r8.f941d
            int r1 = r10.f5239d
            int r0 = r0 + r1
            r8.f941d = r0
            int r0 = r12.f941d
            int r1 = r10.f5240e
            int r0 = java.lang.Math.max(r0, r1)
            r12.f941d = r0
            int r5 = r17 + 1
            r7 = r12
            r13 = r16
            r10 = r18
            r6 = r19
            r12 = r20
            goto L30
        Lc7:
            r18 = r10
            r20 = r12
            r16 = r13
            r12 = r7
            boolean r0 = r15.isEmpty()
            if (r0 != 0) goto Le5
            float r0 = D.AbstractC0064n.f765a
            r0 = r18
            r1 = r14
            r2 = r23
            r3 = r15
            r4 = r11
            r5 = r12
            r6 = r20
            r7 = r16
            b(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        Le5:
            r0 = r16
            int r0 = r0.f941d
            int r1 = L0.a.j(r25)
            int r0 = java.lang.Math.max(r0, r1)
            int r1 = r14.f941d
            int r2 = L0.a.i(r25)
            int r1 = java.lang.Math.max(r1, r2)
            D.f r2 = new D.f
            float r3 = D.AbstractC0064n.f765a
            r3 = r18
            r4 = r20
            r2.<init>(r3, r9, r0, r4)
            s1.u r3 = s1.u.f7170d
            o0.F r0 = r9.s(r0, r1, r3, r2)
            return r0
    }
}
