package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7670e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ w.Q f7671f;

    public /* synthetic */ r(w.Q r1, int r2) {
            r0 = this;
            r0.f7670e = r2
            r0.f7671f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    public r(w.Q r1, x0.i r2) {
            r0 = this;
            r2 = 3
            r0.f7670e = r2
            r0.f7671f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            r0 = 4
            r1 = 2
            r2 = 0
            r3 = 0
            r4 = 1
            r1.m r5 = r1.C0871m.f7018a
            w.Q r6 = r11.f7671f
            int r7 = r11.f7670e
            switch(r7) {
                case 0: goto L161;
                case 1: goto L156;
                case 2: goto L13c;
                case 3: goto Lfc;
                case 4: goto L40;
                default: goto Le;
            }
        Le:
            F0.y r12 = (F0.y) r12
            z0.f r0 = r12.f1289a
            java.lang.String r0 = r0.f8132a
            z0.f r1 = r6.f7413j
            if (r1 == 0) goto L1b
            java.lang.String r1 = r1.f8132a
            goto L1c
        L1b:
            r1 = r3
        L1c:
            boolean r0 = D1.i.a(r0, r1)
            if (r0 != 0) goto L29
            w.G r0 = w.EnumC0936G.f7374d
            G.j0 r1 = r6.f7414k
            r1.setValue(r0)
        L29:
            long r0 = z0.C1002F.f8105b
            r6.f(r0)
            r6.e(r0)
            kotlin.jvm.functions.Function1 r0 = r6.f7422s
            r0.invoke(r12)
            G.s0 r12 = r6.f7405b
            G.u r0 = r12.f1550b
            if (r0 == 0) goto L3f
            r0.p(r12, r3)
        L3f:
            return r5
        L40:
            F0.l r12 = (F0.l) r12
            int r12 = r12.f1260a
            F0.n r6 = r6.f7421r
            r6.getClass()
            r7 = 7
            boolean r8 = F0.l.a(r12, r7)
            r9 = 5
            r10 = 6
            if (r8 == 0) goto L59
            w.O r0 = r6.m()
            kotlin.jvm.functions.Function1 r0 = r0.f7392a
            goto Laa
        L59:
            boolean r8 = F0.l.a(r12, r1)
            if (r8 == 0) goto L66
            w.O r0 = r6.m()
            kotlin.jvm.functions.Function1 r0 = r0.f7393b
            goto Laa
        L66:
            boolean r8 = F0.l.a(r12, r10)
            if (r8 == 0) goto L73
            w.O r0 = r6.m()
            kotlin.jvm.functions.Function1 r0 = r0.f7394c
            goto Laa
        L73:
            boolean r8 = F0.l.a(r12, r9)
            if (r8 == 0) goto L80
            w.O r0 = r6.m()
            kotlin.jvm.functions.Function1 r0 = r0.f7395d
            goto Laa
        L80:
            r8 = 3
            boolean r8 = F0.l.a(r12, r8)
            if (r8 == 0) goto L8e
            w.O r0 = r6.m()
            kotlin.jvm.functions.Function1 r0 = r0.f7396e
            goto Laa
        L8e:
            boolean r0 = F0.l.a(r12, r0)
            if (r0 == 0) goto L9b
            w.O r0 = r6.m()
            kotlin.jvm.functions.Function1 r0 = r0.f7397f
            goto Laa
        L9b:
            boolean r0 = F0.l.a(r12, r4)
            if (r0 == 0) goto La3
            r0 = r4
            goto La7
        La3:
            boolean r0 = F0.l.a(r12, r2)
        La7:
            if (r0 == 0) goto Lf4
            r0 = r3
        Laa:
            if (r0 == 0) goto Lb1
            r0.invoke(r6)
            r0 = r5
            goto Lb2
        Lb1:
            r0 = r3
        Lb2:
            if (r0 != 0) goto Lf3
            boolean r0 = F0.l.a(r12, r10)
            java.lang.String r2 = "focusManager"
            if (r0 == 0) goto Lcc
            java.lang.Object r12 = r6.f1270c
            X.h r12 = (X.h) r12
            if (r12 == 0) goto Lc8
            androidx.compose.ui.focus.b r12 = (androidx.compose.ui.focus.b) r12
            r12.d(r4)
            goto Lf3
        Lc8:
            D1.i.h(r2)
            throw r3
        Lcc:
            boolean r0 = F0.l.a(r12, r9)
            if (r0 == 0) goto Le2
            java.lang.Object r12 = r6.f1270c
            X.h r12 = (X.h) r12
            if (r12 == 0) goto Lde
            androidx.compose.ui.focus.b r12 = (androidx.compose.ui.focus.b) r12
            r12.d(r1)
            goto Lf3
        Lde:
            D1.i.h(r2)
            throw r3
        Le2:
            boolean r12 = F0.l.a(r12, r7)
            if (r12 == 0) goto Lf3
            java.lang.Object r12 = r6.f1269b
            r0.S0 r12 = (r0.S0) r12
            if (r12 == 0) goto Lf3
            r0.n0 r12 = (r0.C0835n0) r12
            r12.a()
        Lf3:
            return r5
        Lf4:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "invalid ImeAction"
            r12.<init>(r0)
            throw r12
        Lfc:
            z0.f r12 = (z0.C1011f) r12
            F0.E r7 = r6.f7408e
            w.r r8 = r6.f7423t
            if (r7 == 0) goto L125
            F0.f r9 = new F0.f
            r9.<init>()
            F0.a r10 = new F0.a
            r10.<init>(r12, r4)
            F0.i[] r1 = new F0.i[r1]
            r1[r2] = r9
            r1[r4] = r10
            java.util.List r1 = s1.m.H(r1)
            y.s r2 = r6.f7407d
            F0.y r1 = r2.p(r1)
            r7.a(r3, r1)
            r8.invoke(r1)
            r3 = r5
        L125:
            if (r3 != 0) goto L139
            F0.y r1 = new F0.y
            java.lang.String r12 = r12.f8132a
            int r2 = r12.length()
            long r2 = Y.f.e(r2, r2)
            r1.<init>(r12, r2, r0)
            r8.invoke(r1)
        L139:
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            return r12
        L13c:
            java.util.List r12 = (java.util.List) r12
            w.p0 r0 = r6.d()
            if (r0 == 0) goto L151
            w.p0 r0 = r6.d()
            D1.i.b(r0)
            z0.D r0 = r0.f7642a
            r12.add(r0)
            r2 = r4
        L151:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r2)
            return r12
        L156:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            r12.booleanValue()
            G.j0 r0 = r6.f7420q
            r0.setValue(r12)
            return r5
        L161:
            o0.p r12 = (o0.InterfaceC0564p) r12
            w.p0 r0 = r6.d()
            if (r0 != 0) goto L16a
            goto L16c
        L16a:
            r0.f7644c = r12
        L16c:
            return r5
    }
}
