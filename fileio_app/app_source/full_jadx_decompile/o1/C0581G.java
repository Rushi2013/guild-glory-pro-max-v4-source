package o1;
/* renamed from: o1.G  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0581G implements kotlin.jvm.functions.Function1 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5336d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5337e;

    public /* synthetic */ C0581G(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f5336d = r1
            r0.f5337e = r2
            r0.<init>()
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r28) {
            r27 = this;
            r0 = r27
            int r1 = r0.f5336d
            switch(r1) {
                case 0: goto L8d;
                default: goto L7;
            }
        L7:
            r1 = r28
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "value"
            D1.i.e(r1, r2)
            boolean r2 = p1.AbstractC0718r.j()
            java.lang.Object r3 = r0.f5337e
            q1.f r3 = (q1.C0779f) r3
            if (r2 == 0) goto L87
            boolean r2 = p1.AbstractC0718r.g()
            if (r2 == 0) goto L87
            boolean r2 = p1.AbstractC0718r.g()
            if (r2 == 0) goto L8a
            int r2 = p1.AbstractC0718r.i()
            if (r2 == 0) goto L2d
            goto L8a
        L2d:
            q1.i r4 = r3.h()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r5 = r1.length()
            r6 = 0
        L3b:
            if (r6 >= r5) goto L4d
            char r7 = r1.charAt(r6)
            boolean r8 = java.lang.Character.isDigit(r7)
            if (r8 == 0) goto L4a
            r2.append(r7)
        L4a:
            int r6 = r6 + 1
            goto L3b
        L4d:
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "toString(...)"
            D1.i.d(r1, r2)
            r2 = 20
            java.lang.String r21 = L1.g.C0(r1, r2)
            r23 = 0
            r26 = 2031615(0x1effff, float:2.846899E-39)
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            q1.i r1 = q1.C0782i.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r3.l(r1)
            r3.j()
            goto L8a
        L87:
            r3.g()
        L8a:
            r1.m r1 = r1.C0871m.f7018a
            return r1
        L8d:
            r1 = r28
            s.f r1 = (s.C0878f) r1
            java.lang.String r2 = "$this$LazyColumn"
            D1.i.e(r1, r2)
            java.lang.Object r2 = r0.f5337e
            q1.i r2 = (q1.C0782i) r2
            java.util.List r2 = r2.f6414p
            o1.H r3 = new o1.H
            r3.<init>()
            int r4 = r2.size()
            A.y r5 = new A.y
            r6 = 20
            r5.<init>(r3, r6, r2)
            A.h0 r3 = new A.h0
            r6 = 21
            r3.<init>(r6, r2)
            H0.c r6 = new H0.c
            r7 = 1
            r6.<init>(r7, r2)
            O.o r2 = new O.o
            r7 = -1091073711(0xffffffffbef78951, float:-0.48346952)
            r8 = 1
            r2.<init>(r7, r6, r8)
            F0.n r6 = new F0.n
            r6.<init>(r5, r3, r2)
            A.l r1 = r1.f7041a
            r1.getClass()
            if (r4 < 0) goto Le7
            if (r4 != 0) goto Ld1
            goto Le4
        Ld1:
            t.h r2 = new t.h
            int r3 = r1.f165d
            r2.<init>(r3, r4, r6)
            int r3 = r1.f165d
            int r3 = r3 + r4
            r1.f165d = r3
            java.lang.Object r1 = r1.f166e
            I.d r1 = (I.d) r1
            r1.b(r2)
        Le4:
            r1.m r1 = r1.C0871m.f7018a
            return r1
        Le7:
            java.lang.String r1 = "size should be >=0, but was "
            java.lang.String r1 = A.AbstractC0016m.d(r1, r4)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }
}
