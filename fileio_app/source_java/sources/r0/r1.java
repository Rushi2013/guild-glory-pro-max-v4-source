package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r1 extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f6878e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ r0.s1 f6879f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ O.o f6880g;

    public /* synthetic */ r1(r0.s1 r1, O.o r2, int r3) {
            r0 = this;
            r0.f6878e = r3
            r0.f6879f = r1
            r0.f6880g = r2
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8) {
            r6 = this;
            int r0 = r6.f6878e
            switch(r0) {
                case 0: goto Lda;
                default: goto L5;
            }
        L5:
            G.p r7 = (G.C0113p) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r8 = r8 & 3
            r0 = 2
            if (r8 != r0) goto L1e
            boolean r8 = r7.B()
            if (r8 != 0) goto L19
            goto L1e
        L19:
            r7.P()
            goto Ld7
        L1e:
            r0.s1 r8 = r6.f6879f
            r0.w r0 = r8.f6884d
            r1 = 2131034165(0x7f050035, float:1.767884E38)
            java.lang.Object r0 = r0.getTag(r1)
            boolean r2 = r0 instanceof java.util.Set
            r3 = 1
            if (r2 == 0) goto L38
            boolean r2 = r0 instanceof E1.a
            if (r2 == 0) goto L36
            boolean r2 = r0 instanceof E1.e
            if (r2 == 0) goto L38
        L36:
            r2 = r3
            goto L39
        L38:
            r2 = 0
        L39:
            r4 = 0
            if (r2 == 0) goto L3f
            java.util.Set r0 = (java.util.Set) r0
            goto L40
        L3f:
            r0 = r4
        L40:
            r0.w r2 = r8.f6884d
            if (r0 != 0) goto L68
            android.view.ViewParent r0 = r2.getParent()
            boolean r5 = r0 instanceof android.view.View
            if (r5 == 0) goto L4f
            android.view.View r0 = (android.view.View) r0
            goto L50
        L4f:
            r0 = r4
        L50:
            if (r0 == 0) goto L57
            java.lang.Object r0 = r0.getTag(r1)
            goto L58
        L57:
            r0 = r4
        L58:
            boolean r1 = r0 instanceof java.util.Set
            if (r1 == 0) goto L67
            boolean r1 = r0 instanceof E1.a
            if (r1 == 0) goto L64
            boolean r1 = r0 instanceof E1.e
            if (r1 == 0) goto L67
        L64:
            java.util.Set r0 = (java.util.Set) r0
            goto L68
        L67:
            r0 = r4
        L68:
            if (r0 == 0) goto L89
            G.F0 r1 = r7.f1513c
            r0.add(r1)
            r7.f1526p = r3
            r7.B = r3
            G.F0 r1 = r7.f1513c
            r1.b()
            G.F0 r1 = r7.f1501G
            r1.b()
            G.H0 r1 = r7.f1502H
            G.F0 r3 = r1.f1348a
            java.util.HashMap r5 = r3.f1341l
            r1.f1352e = r5
            j.r r3 = r3.f1342m
            r1.f1353f = r3
        L89:
            boolean r1 = r7.h(r8)
            java.lang.Object r3 = r7.K()
            G.W r5 = G.C0105l.f1474a
            if (r1 != 0) goto L97
            if (r3 != r5) goto L9f
        L97:
            r0.p1 r3 = new r0.p1
            r3.<init>(r8, r4)
            r7.e0(r3)
        L9f:
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            G.C0089d.e(r7, r2, r3)
            boolean r1 = r7.h(r8)
            java.lang.Object r3 = r7.K()
            if (r1 != 0) goto Lb0
            if (r3 != r5) goto Lb8
        Lb0:
            r0.q1 r3 = new r0.q1
            r3.<init>(r8, r4)
            r7.e0(r3)
        Lb8:
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            G.C0089d.e(r7, r2, r3)
            G.T0 r1 = R.b.f2774a
            G.q0 r0 = r1.a(r0)
            r0.r1 r1 = new r0.r1
            O.o r2 = r6.f6880g
            r3 = 0
            r1.<init>(r8, r2, r3)
            r8 = -1193460702(0xffffffffb8dd3c22, float:-1.0549302E-4)
            O.o r8 = O.t.b(r8, r1, r7)
            r1 = 56
            G.C0089d.a(r0, r8, r7, r1)
        Ld7:
            r1.m r7 = r1.C0871m.f7018a
            return r7
        Lda:
            G.p r7 = (G.C0113p) r7
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r8 = r8 & 3
            r0 = 2
            if (r8 != r0) goto Lf2
            boolean r8 = r7.B()
            if (r8 != 0) goto Lee
            goto Lf2
        Lee:
            r7.P()
            goto Lfc
        Lf2:
            r0.s1 r8 = r6.f6879f
            r0.w r8 = r8.f6884d
            O.o r0 = r6.f6880g
            r1 = 0
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.a(r8, r0, r7, r1)
        Lfc:
            r1.m r7 = r1.C0871m.f7018a
            return r7
    }
}
