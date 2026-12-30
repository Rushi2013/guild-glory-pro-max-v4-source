package p;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class U0 {

    /* renamed from: a  reason: collision with root package name */
    public static final p.C0675v0 f5703a = null;

    static {
            p.v0 r0 = new p.v0
            r1 = 3
            r2 = 0
            r0.<init>(r1, r2)
            p.U0.f5703a = r0
            return
    }

    public static final java.lang.Object a(k0.C0390A r8, x1.a r9) {
            boolean r0 = r9 instanceof p.C0681y0
            if (r0 == 0) goto L13
            r0 = r9
            p.y0 r0 = (p.C0681y0) r0
            int r1 = r0.f5903i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5903i = r1
            goto L18
        L13:
            p.y0 r0 = new p.y0
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f5902h
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5903i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            k0.A r8 = r0.f5901g
            Y.d.o0(r9)
            goto L41
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            Y.d.o0(r9)
        L34:
            r0.f5901g = r8
            r0.f5903i = r3
            k0.j r9 = k0.EnumC0402j.f4447e
            java.lang.Object r9 = r8.a(r9, r0)
            if (r9 != r1) goto L41
            goto L71
        L41:
            k0.i r9 = (k0.C0401i) r9
            java.lang.Object r2 = r9.f4443a
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L4b:
            if (r6 >= r4) goto L59
            java.lang.Object r7 = r2.get(r6)
            k0.s r7 = (k0.s) r7
            r7.a()
            int r6 = r6 + 1
            goto L4b
        L59:
            java.lang.Object r9 = r9.f4443a
            int r2 = r9.size()
        L5f:
            if (r5 >= r2) goto L6f
            java.lang.Object r4 = r9.get(r5)
            k0.s r4 = (k0.s) r4
            boolean r4 = r4.f4462d
            if (r4 == 0) goto L6c
            goto L34
        L6c:
            int r5 = r5 + 1
            goto L5f
        L6f:
            r1.m r1 = r1.C0871m.f7018a
        L71:
            return r1
    }

    public static final java.lang.Object b(k0.C0390A r10, boolean r11, k0.EnumC0402j r12, x1.a r13) {
            boolean r0 = r13 instanceof p.C0677w0
            if (r0 == 0) goto L13
            r0 = r13
            p.w0 r0 = (p.C0677w0) r0
            int r1 = r0.f5886k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5886k = r1
            goto L18
        L13:
            p.w0 r0 = new p.w0
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f5885j
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5886k
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            boolean r10 = r0.f5884i
            k0.j r11 = r0.f5883h
            k0.A r12 = r0.f5882g
            Y.d.o0(r13)
            r9 = r11
            r11 = r10
            r10 = r12
            r12 = r9
            goto L4b
        L31:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L39:
            Y.d.o0(r13)
        L3c:
            r0.f5882g = r10
            r0.f5883h = r12
            r0.f5884i = r11
            r0.f5886k = r3
            java.lang.Object r13 = r10.a(r12, r0)
            if (r13 != r1) goto L4b
            return r1
        L4b:
            k0.i r13 = (k0.C0401i) r13
            java.lang.Object r2 = r13.f4443a
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L55:
            if (r6 >= r4) goto L7c
            java.lang.Object r7 = r2.get(r6)
            k0.s r7 = (k0.s) r7
            if (r11 == 0) goto L71
            boolean r8 = r7.b()
            if (r8 != 0) goto L6f
            boolean r8 = r7.f4466h
            if (r8 != 0) goto L6f
            boolean r7 = r7.f4462d
            if (r7 == 0) goto L6f
            r7 = r3
            goto L75
        L6f:
            r7 = r5
            goto L75
        L71:
            boolean r7 = k0.q.a(r7)
        L75:
            if (r7 != 0) goto L79
            r2 = r5
            goto L7d
        L79:
            int r6 = r6 + 1
            goto L55
        L7c:
            r2 = r3
        L7d:
            if (r2 == 0) goto L3c
            java.lang.Object r10 = r13.f4443a
            java.lang.Object r10 = r10.get(r5)
            return r10
    }

    public static /* synthetic */ java.lang.Object c(k0.C0390A r1, x1.h r2, int r3) {
            r0 = 1
            r3 = r3 & r0
            if (r3 == 0) goto L5
            goto L6
        L5:
            r0 = 0
        L6:
            k0.j r3 = k0.EnumC0402j.f4447e
            java.lang.Object r1 = b(r1, r0, r3, r2)
            return r1
    }

    public static java.lang.Object d(k0.C0392C r8, kotlin.jvm.functions.Function1 r9, x1.i r10) {
            p.S0 r7 = new p.S0
            r6 = 0
            p.v0 r2 = p.U0.f5703a
            r3 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.lang.Object r8 = M1.AbstractC0157x.d(r7, r10)
            w1.a r9 = w1.a.f7763d
            if (r8 != r9) goto L16
            goto L18
        L16:
            r1.m r8 = r1.C0871m.f7018a
        L18:
            return r8
    }

    public static final java.lang.Object e(k0.C0390A r17, k0.EnumC0402j r18, x1.a r19) {
            r0 = r19
            boolean r1 = r0 instanceof p.T0
            if (r1 == 0) goto L15
            r1 = r0
            p.T0 r1 = (p.T0) r1
            int r2 = r1.f5702j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f5702j = r2
            goto L1a
        L15:
            p.T0 r1 = new p.T0
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.f5701i
            w1.a r2 = w1.a.f7763d
            int r3 = r1.f5702j
            r4 = 1
            r5 = 0
            r6 = 2
            if (r3 == 0) goto L45
            if (r3 == r4) goto L3d
            if (r3 != r6) goto L35
            k0.j r3 = r1.f5700h
            k0.A r8 = r1.f5699g
            Y.d.o0(r0)
        L30:
            r15 = r3
            r3 = r1
            r1 = r15
            goto Lb2
        L35:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3d:
            k0.j r3 = r1.f5700h
            k0.A r8 = r1.f5699g
            Y.d.o0(r0)
            goto L62
        L45:
            Y.d.o0(r0)
            r0 = r17
            r3 = r1
            r1 = r18
        L4d:
            r3.f5699g = r0
            r3.f5700h = r1
            r3.f5702j = r4
            java.lang.Object r8 = r0.a(r1, r3)
            if (r8 != r2) goto L5a
            return r2
        L5a:
            r15 = r8
            r8 = r0
            r0 = r15
            r16 = r3
            r3 = r1
            r1 = r16
        L62:
            k0.i r0 = (k0.C0401i) r0
            java.lang.Object r9 = r0.f4443a
            int r10 = r9.size()
            r11 = 0
        L6b:
            java.lang.Object r12 = r0.f4443a
            if (r11 >= r10) goto Ld3
            java.lang.Object r13 = r9.get(r11)
            k0.s r13 = (k0.s) r13
            boolean r13 = k0.q.b(r13)
            if (r13 != 0) goto Ld0
            int r0 = r12.size()
            r9 = 0
        L80:
            if (r9 >= r0) goto La2
            java.lang.Object r10 = r12.get(r9)
            k0.s r10 = (k0.s) r10
            boolean r11 = r10.b()
            if (r11 != 0) goto La1
            k0.C r11 = r8.f4407h
            long r13 = r11.f4419z
            long r6 = r8.c()
            boolean r6 = k0.q.g(r10, r13, r6)
            if (r6 == 0) goto L9d
            goto La1
        L9d:
            int r9 = r9 + 1
            r6 = 2
            goto L80
        La1:
            return r5
        La2:
            k0.j r0 = k0.EnumC0402j.f4448f
            r1.f5699g = r8
            r1.f5700h = r3
            r6 = 2
            r1.f5702j = r6
            java.lang.Object r0 = r8.a(r0, r1)
            if (r0 != r2) goto L30
            return r2
        Lb2:
            k0.i r0 = (k0.C0401i) r0
            java.lang.Object r0 = r0.f4443a
            int r7 = r0.size()
            r9 = 0
        Lbb:
            if (r9 >= r7) goto Lcd
            java.lang.Object r10 = r0.get(r9)
            k0.s r10 = (k0.s) r10
            boolean r10 = r10.b()
            if (r10 == 0) goto Lca
            return r5
        Lca:
            int r9 = r9 + 1
            goto Lbb
        Lcd:
            r0 = r8
            goto L4d
        Ld0:
            int r11 = r11 + 1
            goto L6b
        Ld3:
            r7 = 0
            java.lang.Object r0 = r12.get(r7)
            return r0
    }
}
