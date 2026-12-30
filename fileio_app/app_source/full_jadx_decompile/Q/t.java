package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class t {

    /* renamed from: a  reason: collision with root package name */
    public static final java.lang.Object f2663a = null;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Q.t.f2663a = r0
            return
    }

    public static final void a(int r3, int r4) {
            if (r3 < 0) goto L5
            if (r3 >= r4) goto L5
            return
        L5:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "index ("
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = ") is out of bound of [0, "
            r1.append(r3)
            r1.append(r4)
            r3 = 41
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final int b(int[] r4, int r5) {
            int r0 = r4.length
            int r0 = r0 + (-1)
            r1 = 0
        L4:
            if (r1 > r0) goto L17
            int r2 = r1 + r0
            int r2 = r2 >>> 1
            r3 = r4[r2]
            if (r5 <= r3) goto L11
            int r1 = r2 + 1
            goto L4
        L11:
            if (r5 >= r3) goto L16
            int r0 = r2 + (-1)
            goto L4
        L16:
            return r2
        L17:
            int r1 = r1 + 1
            int r4 = -r1
            return r4
    }

    public static Q.i c() {
            F0.n r0 = Q.p.f2648a
            java.lang.Object r0 = r0.g()
            Q.i r0 = (Q.i) r0
            return r0
    }

    public static Q.i d(Q.i r6) {
            boolean r0 = r6 instanceof Q.C
            r1 = 0
            if (r0 == 0) goto L15
            r0 = r6
            Q.C r0 = (Q.C) r0
            long r2 = r0.f2597t
            long r4 = G.C0089d.y()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L15
            r0.f2595r = r1
            goto L31
        L15:
            boolean r0 = r6 instanceof Q.D
            if (r0 == 0) goto L29
            r0 = r6
            Q.D r0 = (Q.D) r0
            long r2 = r0.f2601h
            long r4 = G.C0089d.y()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L29
            r0.f2600g = r1
            goto L31
        L29:
            r0 = 0
            Q.i r6 = Q.p.h(r6, r1, r0)
            r6.j()
        L31:
            return r6
    }

    public static java.lang.Object e(kotlin.jvm.functions.Function0 r8, kotlin.jvm.functions.Function1 r9) {
            if (r9 != 0) goto L7
            java.lang.Object r8 = r8.invoke()
            return r8
        L7:
            F0.n r0 = Q.p.f2648a
            java.lang.Object r0 = r0.g()
            Q.i r0 = (Q.i) r0
            boolean r1 = r0 instanceof Q.C
            r5 = 0
            if (r1 == 0) goto L46
            r1 = r0
            Q.C r1 = (Q.C) r1
            long r2 = r1.f2597t
            long r6 = G.C0089d.y()
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto L46
            kotlin.jvm.functions.Function1 r2 = r1.f2595r
            kotlin.jvm.functions.Function1 r3 = r1.f2596s
            r4 = r0
            Q.C r4 = (Q.C) r4     // Catch: java.lang.Throwable -> L40
            r6 = 1
            kotlin.jvm.functions.Function1 r9 = Q.p.l(r9, r2, r6)     // Catch: java.lang.Throwable -> L40
            r4.f2595r = r9     // Catch: java.lang.Throwable -> L40
            Q.C r0 = (Q.C) r0     // Catch: java.lang.Throwable -> L40
            kotlin.jvm.functions.Function1 r9 = Q.p.b(r5, r3)     // Catch: java.lang.Throwable -> L40
            r0.f2596s = r9     // Catch: java.lang.Throwable -> L40
            java.lang.Object r8 = r8.invoke()     // Catch: java.lang.Throwable -> L40
            r1.f2595r = r2
            r1.f2596s = r3
            return r8
        L40:
            r8 = move-exception
            r1.f2595r = r2
            r1.f2596s = r3
            throw r8
        L46:
            if (r0 == 0) goto L59
            boolean r1 = r0 instanceof Q.C0177d
            if (r1 == 0) goto L4d
            goto L59
        L4d:
            if (r9 != 0) goto L54
            java.lang.Object r8 = r8.invoke()
            return r8
        L54:
            Q.i r9 = r0.t(r9)
            goto L6d
        L59:
            Q.C r1 = new Q.C
            boolean r2 = r0 instanceof Q.C0177d
            if (r2 == 0) goto L63
            Q.d r0 = (Q.C0177d) r0
        L61:
            r3 = r0
            goto L65
        L63:
            r0 = 0
            goto L61
        L65:
            r6 = 1
            r7 = 0
            r2 = r1
            r4 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            r9 = r1
        L6d:
            Q.i r0 = r9.j()     // Catch: java.lang.Throwable -> L81
            java.lang.Object r8 = r8.invoke()     // Catch: java.lang.Throwable -> L7c
            Q.i.p(r0)     // Catch: java.lang.Throwable -> L81
            r9.c()
            return r8
        L7c:
            r8 = move-exception
            Q.i.p(r0)     // Catch: java.lang.Throwable -> L81
            throw r8     // Catch: java.lang.Throwable -> L81
        L81:
            r8 = move-exception
            r9.c()
            throw r8
    }

    public static void f(Q.i r1, Q.i r2, kotlin.jvm.functions.Function1 r3) {
            if (r1 != r2) goto L2c
            boolean r2 = r1 instanceof Q.C
            if (r2 == 0) goto Lb
            Q.C r1 = (Q.C) r1
            r1.f2595r = r3
            goto L35
        Lb:
            boolean r2 = r1 instanceof Q.D
            if (r2 == 0) goto L14
            Q.D r1 = (Q.D) r1
            r1.f2600g = r3
            goto L35
        L14:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Non-transparent snapshot was reused: "
            r3.<init>(r0)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L2c:
            r2.getClass()
            Q.i.p(r1)
            r2.c()
        L35:
            return
    }

    public static final void g() {
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }
}
