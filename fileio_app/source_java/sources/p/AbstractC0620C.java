package p;
/* renamed from: p.C  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0620C {

    /* renamed from: a  reason: collision with root package name */
    public static final float f5572a = 0.0f;

    static {
            r0 = 4593671619917905920(0x3fc0000000000000, double:0.125)
            float r0 = (float) r0
            r1 = 18
            float r1 = (float) r1
            float r0 = r0 / r1
            p.AbstractC0620C.f5572a = r0
            return
    }

    public static final java.lang.Object a(k0.C0390A r17, long r18, x1.c r20) {
            r0 = r18
            r2 = r20
            boolean r3 = r2 instanceof p.C0676w
            if (r3 == 0) goto L17
            r3 = r2
            p.w r3 = (p.C0676w) r3
            int r4 = r3.f5881j
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L17
            int r4 = r4 - r5
            r3.f5881j = r4
            goto L1c
        L17:
            p.w r3 = new p.w
            r3.<init>(r2)
        L1c:
            java.lang.Object r2 = r3.f5880i
            w1.a r4 = w1.a.f7763d
            int r5 = r3.f5881j
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L38
            if (r5 != r6) goto L30
            D1.s r0 = r3.f5879h
            k0.A r1 = r3.f5878g
            Y.d.o0(r2)
            goto L64
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L38:
            Y.d.o0(r2)
            r2 = r17
            k0.C r5 = r2.f4407h
            k0.i r5 = r5.f4415v
            boolean r5 = d(r5, r0)
            if (r5 == 0) goto L48
            return r7
        L48:
            D1.s r5 = new D1.s
            r5.<init>()
            r5.f942d = r0
            r0 = r5
        L50:
            r3.f5878g = r2
            r3.f5879h = r0
            r3.f5881j = r6
            k0.j r1 = k0.EnumC0402j.f4447e
            java.lang.Object r1 = r2.a(r1, r3)
            if (r1 != r4) goto L5f
            return r4
        L5f:
            r16 = r2
            r2 = r1
            r1 = r16
        L64:
            k0.i r2 = (k0.C0401i) r2
            java.lang.Object r5 = r2.f4443a
            int r8 = r5.size()
            r9 = 0
            r10 = r9
        L6e:
            if (r10 >= r8) goto L85
            java.lang.Object r11 = r5.get(r10)
            r12 = r11
            k0.s r12 = (k0.s) r12
            long r12 = r12.f4459a
            long r14 = r0.f942d
            boolean r12 = k0.r.a(r12, r14)
            if (r12 == 0) goto L82
            goto L86
        L82:
            int r10 = r10 + 1
            goto L6e
        L85:
            r11 = r7
        L86:
            k0.s r11 = (k0.s) r11
            if (r11 != 0) goto L8c
            r11 = r7
            goto Lc0
        L8c:
            boolean r5 = k0.q.c(r11)
            if (r5 == 0) goto Lb4
            java.lang.Object r2 = r2.f4443a
            int r5 = r2.size()
        L98:
            if (r9 >= r5) goto La9
            java.lang.Object r8 = r2.get(r9)
            r10 = r8
            k0.s r10 = (k0.s) r10
            boolean r10 = r10.f4462d
            if (r10 == 0) goto La6
            goto Laa
        La6:
            int r9 = r9 + 1
            goto L98
        La9:
            r8 = r7
        Laa:
            k0.s r8 = (k0.s) r8
            if (r8 != 0) goto Laf
            goto Lc0
        Laf:
            long r8 = r8.f4459a
            r0.f942d = r8
            goto Lca
        Lb4:
            long r8 = k0.q.h(r11, r6)
            r12 = 0
            boolean r2 = Y.c.b(r8, r12)
            if (r2 != 0) goto Lca
        Lc0:
            if (r11 == 0) goto Lc9
            boolean r0 = r11.b()
            if (r0 != 0) goto Lc9
            r7 = r11
        Lc9:
            return r7
        Lca:
            r2 = r1
            goto L50
    }

    public static final java.lang.Object b(k0.C0390A r9, long r10, x1.c r12) {
            boolean r0 = r12 instanceof p.C0678x
            if (r0 == 0) goto L13
            r0 = r12
            p.x r0 = (p.C0678x) r0
            int r1 = r0.f5890j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5890j = r1
            goto L18
        L13:
            p.x r0 = new p.x
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f5889i
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5890j
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            D1.t r9 = r0.f5888h
            k0.s r10 = r0.f5887g
            Y.d.o0(r12)     // Catch: k0.C0403k -> L91
            goto L9a
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L35:
            Y.d.o0(r12)
            k0.C r12 = r9.f4407h
            k0.i r12 = r12.f4415v
            boolean r12 = d(r12, r10)
            if (r12 == 0) goto L43
            return r4
        L43:
            k0.C r12 = r9.f4407h
            k0.i r12 = r12.f4415v
            java.lang.Object r12 = r12.f4443a
            int r2 = r12.size()
            r5 = 0
        L4e:
            if (r5 >= r2) goto L63
            java.lang.Object r6 = r12.get(r5)
            r7 = r6
            k0.s r7 = (k0.s) r7
            long r7 = r7.f4459a
            boolean r7 = k0.r.a(r7, r10)
            if (r7 == 0) goto L60
            goto L64
        L60:
            int r5 = r5 + 1
            goto L4e
        L63:
            r6 = r4
        L64:
            r10 = r6
            k0.s r10 = (k0.s) r10
            if (r10 != 0) goto L6a
            return r4
        L6a:
            D1.t r11 = new D1.t
            r11.<init>()
            D1.t r12 = new D1.t
            r12.<init>()
            r12.f943d = r10
            r0.W0 r2 = r9.d()
            long r5 = r2.f()
            p.y r2 = new p.y     // Catch: k0.C0403k -> L90
            r2.<init>(r12, r11, r4)     // Catch: k0.C0403k -> L90
            r0.f5887g = r10     // Catch: k0.C0403k -> L90
            r0.f5888h = r11     // Catch: k0.C0403k -> L90
            r0.f5890j = r3     // Catch: k0.C0403k -> L90
            java.lang.Object r9 = r9.e(r5, r2, r0)     // Catch: k0.C0403k -> L90
            if (r9 != r1) goto L9a
            return r1
        L90:
            r9 = r11
        L91:
            java.lang.Object r9 = r9.f943d
            k0.s r9 = (k0.s) r9
            if (r9 != 0) goto L99
            r4 = r10
            goto L9a
        L99:
            r4 = r9
        L9a:
            return r4
    }

    public static final java.lang.Object c(k0.C0390A r4, long r5, kotlin.jvm.functions.Function1 r7, x1.c r8) {
            boolean r0 = r8 instanceof p.C0619B
            if (r0 == 0) goto L13
            r0 = r8
            p.B r0 = (p.C0619B) r0
            int r1 = r0.f5570j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5570j = r1
            goto L18
        L13:
            p.B r0 = new p.B
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f5569i
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5570j
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kotlin.jvm.functions.Function1 r4 = r0.f5568h
            k0.A r5 = r0.f5567g
            Y.d.o0(r8)
            r7 = r4
            r4 = r5
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            Y.d.o0(r8)
        L38:
            r0.f5567g = r4
            r0.f5568h = r7
            r0.f5570j = r3
            java.lang.Object r8 = a(r4, r5, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            k0.s r8 = (k0.s) r8
            if (r8 != 0) goto L4c
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4c:
            boolean r5 = k0.q.c(r8)
            if (r5 == 0) goto L55
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L55:
            r7.invoke(r8)
            long r5 = r8.f4459a
            goto L38
    }

    public static final boolean d(k0.C0401i r6, long r7) {
            java.lang.Object r6 = r6.f4443a
            int r0 = r6.size()
            r1 = 0
            r2 = r1
        L8:
            if (r2 >= r0) goto L1d
            java.lang.Object r3 = r6.get(r2)
            r4 = r3
            k0.s r4 = (k0.s) r4
            long r4 = r4.f4459a
            boolean r4 = k0.r.a(r4, r7)
            if (r4 == 0) goto L1a
            goto L1e
        L1a:
            int r2 = r2 + 1
            goto L8
        L1d:
            r3 = 0
        L1e:
            k0.s r3 = (k0.s) r3
            r6 = 1
            if (r3 == 0) goto L28
            boolean r7 = r3.f4462d
            if (r7 != r6) goto L28
            r1 = r6
        L28:
            r6 = r6 ^ r1
            return r6
    }
}
