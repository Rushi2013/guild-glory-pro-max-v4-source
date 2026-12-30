package C;
/* renamed from: C.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0039b extends C.y implements C.s {

    /* renamed from: A  reason: collision with root package name */
    public C.r f354A;
    public C.u B;

    @Override // C.s
    public final void Q() {
            r1 = this;
            r0 = 0
            r1.B = r0
            q0.AbstractC0754f.m(r1)
            return
    }

    @Override // S.p
    public final void p0() {
            r5 = this;
            C.r r0 = r5.f354A
            if (r0 == 0) goto L36
            r5.Q()
            y.s r1 = r0.f403g
            java.lang.Object r2 = r1.f7949e
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r2 = r2.get(r5)
            C.u r2 = (C.u) r2
            if (r2 == 0) goto L36
            r2.c()
            java.lang.Object r3 = r1.f7949e
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            java.lang.Object r4 = r3.get(r5)
            C.u r4 = (C.u) r4
            if (r4 == 0) goto L2e
            java.lang.Object r1 = r1.f7950f
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r1 = r1.remove(r4)
            C.s r1 = (C.s) r1
        L2e:
            r3.remove(r5)
            java.util.ArrayList r0 = r0.f402f
            r0.add(r2)
        L36:
            return
    }

    @Override // C.y
    public final void w0(q.C0737k r12, long r13, float r15) {
            r11 = this;
            C.r r0 = r11.f354A
            if (r0 == 0) goto L5
            goto L1a
        L5:
            G.T0 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3583f
            java.lang.Object r0 = q0.AbstractC0754f.i(r11, r0)
            android.view.View r0 = (android.view.View) r0
            android.view.ViewGroup r0 = C.C.b(r0)
            C.r r0 = C.C.a(r0)
            r11.f354A = r0
            D1.i.b(r0)
        L1a:
            C.u r0 = r0.a(r11)
            int r6 = F1.a.a0(r15)
            A.Z r15 = r11.f423t
            long r7 = r15.u()
            D.J r15 = r11.f424u
            java.lang.Object r15 = r15.invoke()
            C.h r15 = (C.C0045h) r15
            A.K r10 = new A.K
            r1 = 2
            r10.<init>(r1, r11)
            boolean r3 = r11.f421r
            float r9 = r15.f371d
            r1 = r0
            r2 = r12
            r4 = r13
            r1.b(r2, r3, r4, r6, r7, r9, r10)
            r11.B = r0
            q0.AbstractC0754f.m(r11)
            return
    }

    @Override // C.y
    public final void x0(q0.C0745F r8) {
            r7 = this;
            b0.b r8 = r8.f6130d
            F0.n r8 = r8.f3754e
            Z.p r8 = r8.h()
            C.u r6 = r7.B
            if (r6 == 0) goto L29
            long r1 = r7.f427x
            A.Z r0 = r7.f423t
            long r3 = r0.u()
            D.J r0 = r7.f424u
            java.lang.Object r0 = r0.invoke()
            C.h r0 = (C.C0045h) r0
            float r5 = r0.f371d
            r0 = r6
            r0.e(r1, r3, r5)
            android.graphics.Canvas r8 = Z.AbstractC0203d.a(r8)
            r6.draw(r8)
        L29:
            return
    }

    @Override // C.y
    public final void z0(q.C0737k r1) {
            r0 = this;
            C.u r1 = r0.B
            if (r1 == 0) goto L7
            r1.d()
        L7:
            return
    }
}
