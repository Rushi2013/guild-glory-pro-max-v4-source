package o1;
/* renamed from: o1.F  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0580F implements kotlin.jvm.functions.Function2 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5333d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f5334e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5335f;

    public /* synthetic */ C0580F(int r1, java.lang.Object r2, boolean r3) {
            r0 = this;
            r0.f5333d = r1
            r0.f5335f = r2
            r0.f5334e = r3
            r0.<init>()
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r28, java.lang.Object r29) {
            r27 = this;
            r0 = r27
            int r1 = r0.f5333d
            switch(r1) {
                case 0: goto L64;
                default: goto L7;
            }
        L7:
            r23 = r28
            G.p r23 = (G.C0113p) r23
            r1 = r29
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L23
            boolean r1 = r23.B()
            if (r1 != 0) goto L1f
            goto L23
        L1f:
            r23.P()
            goto L61
        L23:
            boolean r1 = r0.f5334e
            if (r1 == 0) goto L2b
            long r2 = q1.AbstractC0781h.f6385g
        L29:
            r4 = r2
            goto L2e
        L2b:
            long r2 = q1.AbstractC0781h.f6381c
            goto L29
        L2e:
            r2 = 4624352392379367424(0x402d000000000000, double:14.5)
            long r6 = F1.a.N(r2)
            if (r1 == 0) goto L3a
            E0.l r1 = E0.l.f993i
        L38:
            r9 = r1
            goto L3d
        L3a:
            E0.l r1 = E0.l.f990f
            goto L38
        L3d:
            r22 = 0
            r24 = 3072(0xc00, float:4.305E-42)
            java.lang.Object r1 = r0.f5335f
            r2 = r1
            java.lang.String r2 = (java.lang.String) r2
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
            r25 = 0
            r26 = 131026(0x1ffd2, float:1.83607E-40)
            D.C0.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
        L61:
            r1.m r1 = r1.C0871m.f7018a
            return r1
        L64:
            r23 = r28
            G.p r23 = (G.C0113p) r23
            r1 = r29
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L80
            boolean r1 = r23.B()
            if (r1 != 0) goto L7c
            goto L80
        L7c:
            r23.P()
            goto Le2
        L80:
            java.lang.Object r1 = r0.f5335f
            q1.i r1 = (q1.C0782i) r1
            int r2 = r1.f6411m
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = "/"
            r3.append(r2)
            int r1 = r1.f6412n
            r3.append(r1)
            java.lang.String r1 = " READY"
            r3.append(r1)
            java.lang.String r2 = r3.toString()
            boolean r1 = r0.f5334e
            if (r1 == 0) goto La9
            long r3 = q1.AbstractC0781h.f6388j
        La7:
            r4 = r3
            goto Lac
        La9:
            long r3 = q1.AbstractC0781h.f6383e
            goto La7
        Lac:
            r1 = 11
            long r6 = F1.a.O(r1)
            E0.l r9 = E0.l.f993i
            r10 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            long r11 = F1.a.N(r10)
            S.n r1 = S.n.f2860a
            r3 = 10
            float r3 = (float) r3
            r8 = 6
            float r8 = (float) r8
            S.q r3 = androidx.compose.foundation.layout.b.j(r1, r3, r8)
            r25 = 0
            r26 = 130896(0x1ff50, float:1.83424E-40)
            r8 = 0
            r10 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 12782640(0xc30c30, float:1.7912294E-38)
            D.C0.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
        Le2:
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }
}
