package z;
/* renamed from: z.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0992g extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f8045e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ z.C0993h f8046f;

    public /* synthetic */ C0992g(z.C0993h r1, int r2) {
            r0 = this;
            r0.f8045e = r2
            r0.f8046f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r31) {
            r30 = this;
            r0 = r30
            int r1 = r0.f8045e
            switch(r1) {
                case 0: goto Laa;
                case 1: goto L32;
                default: goto L7;
            }
        L7:
            r1 = r31
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            z.h r2 = r0.f8046f
            z.f r3 = r2.f8051F
            if (r3 != 0) goto L18
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L31
        L18:
            kotlin.jvm.functions.Function1 r4 = r2.B
            if (r4 == 0) goto L1f
            r4.invoke(r3)
        L1f:
            z.f r3 = r2.f8051F
            if (r3 != 0) goto L24
            goto L26
        L24:
            r3.f8043c = r1
        L26:
            q0.AbstractC0754f.o(r2)
            q0.AbstractC0754f.n(r2)
            q0.AbstractC0754f.m(r2)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
        L31:
            return r1
        L32:
            r3 = r31
            z0.f r3 = (z0.C1011f) r3
            z.h r1 = r0.f8046f
            z.f r2 = r1.f8051F
            if (r2 == 0) goto L76
            z0.f r4 = r2.f8042b
            boolean r4 = D1.i.a(r3, r4)
            if (r4 == 0) goto L45
            goto L9e
        L45:
            r2.f8042b = r3
            z.d r2 = r2.f8044d
            r4 = 0
            if (r2 == 0) goto L9e
            z0.G r5 = r1.f8053r
            E0.e r6 = r1.f8054s
            int r7 = r1.f8056u
            boolean r8 = r1.f8057v
            int r9 = r1.f8058w
            int r10 = r1.f8059x
            java.util.List r11 = r1.f8060y
            r2.f8007a = r3
            r2.f8008b = r5
            r2.f8009c = r6
            r2.f8010d = r7
            r2.f8011e = r8
            r2.f8012f = r9
            r2.f8013g = r10
            r2.f8014h = r11
            r2.f8018l = r4
            r2.f8020n = r4
            r3 = -1
            r2.f8022p = r3
            r2.f8021o = r3
            r1.m r4 = r1.C0871m.f7018a
            goto L9e
        L76:
            z.f r11 = new z.f
            z0.f r2 = r1.f8052q
            r11.<init>(r2, r3)
            z.d r12 = new z.d
            z0.G r4 = r1.f8053r
            E0.e r5 = r1.f8054s
            int r6 = r1.f8056u
            boolean r7 = r1.f8057v
            int r8 = r1.f8058w
            int r9 = r1.f8059x
            java.util.List r10 = r1.f8060y
            r2 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            z.d r2 = r1.w0()
            L0.b r2 = r2.f8017k
            r12.c(r2)
            r11.f8044d = r12
            r1.f8051F = r11
        L9e:
            q0.AbstractC0754f.o(r1)
            q0.AbstractC0754f.n(r1)
            q0.AbstractC0754f.m(r1)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            return r1
        Laa:
            r1 = r31
            java.util.List r1 = (java.util.List) r1
            z.h r2 = r0.f8046f
            z.d r3 = r2.w0()
            z0.D r3 = r3.f8020n
            if (r3 == 0) goto L10d
            z0.C r14 = new z0.C
            z0.C r4 = r3.f8095a
            z0.f r5 = r4.f8085a
            z0.G r15 = r2.f8053r
            A.Z r2 = r2.f8047A
            if (r2 == 0) goto Lcb
            long r6 = r2.u()
        Lc8:
            r16 = r6
            goto Lce
        Lcb:
            long r6 = Z.C0218t.f3288g
            goto Lc8
        Lce:
            r27 = 0
            r29 = 16777214(0xfffffe, float:2.3509884E-38)
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            z0.G r6 = z0.C1003G.e(r15, r16, r18, r20, r21, r22, r23, r25, r26, r27, r29)
            E0.e r13 = r4.f8093i
            long r11 = r4.f8094j
            java.util.List r7 = r4.f8087c
            int r8 = r4.f8088d
            boolean r9 = r4.f8089e
            int r10 = r4.f8090f
            L0.b r2 = r4.f8091g
            L0.k r15 = r4.f8092h
            r4 = r14
            r16 = r11
            r11 = r2
            r12 = r15
            r2 = r14
            r14 = r16
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            z0.D r4 = new z0.D
            z0.m r5 = r3.f8096b
            long r6 = r3.f8097c
            r4.<init>(r2, r5, r6)
            r1.add(r4)
            goto L10e
        L10d:
            r4 = 0
        L10e:
            if (r4 == 0) goto L112
            r1 = 1
            goto L113
        L112:
            r1 = 0
        L113:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
