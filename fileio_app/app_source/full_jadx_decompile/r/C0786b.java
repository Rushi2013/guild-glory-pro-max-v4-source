package r;
/* renamed from: r.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0786b implements r.InterfaceC0790f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6493a;

    public /* synthetic */ C0786b(int r1) {
            r0 = this;
            r0.f6493a = r1
            r0.<init>()
            return
    }

    public static final r.C0785a c(java.lang.String r1, int r2) {
            java.util.WeakHashMap r0 = r.U.f6466u
            r.a r0 = new r.a
            r0.<init>(r1, r2)
            return r0
    }

    public static final r.S d(java.lang.String r1, int r2) {
            java.util.WeakHashMap r2 = r.U.f6466u
            T0.a r2 = T0.a.f2888e
            r.S r0 = new r.S
            r.D r2 = r.AbstractC0787c.e(r2)
            r0.<init>(r2, r1)
            return r0
    }

    public static r.U e(G.C0113p r4) {
            G.T0 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3583f
            java.lang.Object r0 = r4.k(r0)
            android.view.View r0 = (android.view.View) r0
            java.util.WeakHashMap r1 = r.U.f6466u
            monitor-enter(r1)
            java.lang.Object r2 = r1.get(r0)     // Catch: java.lang.Throwable -> L1a
            if (r2 != 0) goto L1c
            r.U r2 = new r.U     // Catch: java.lang.Throwable -> L1a
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L1a
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L1a
            goto L1c
        L1a:
            r4 = move-exception
            goto L42
        L1c:
            r.U r2 = (r.U) r2     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r1)
            boolean r1 = r4.h(r2)
            boolean r3 = r4.h(r0)
            r1 = r1 | r3
            java.lang.Object r3 = r4.K()
            if (r1 != 0) goto L32
            G.W r1 = G.C0105l.f1474a
            if (r3 != r1) goto L3c
        L32:
            A.y r3 = new A.y
            r1 = 25
            r3.<init>(r2, r1, r0)
            r4.e0(r3)
        L3c:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            G.C0089d.d(r2, r3, r4)
            return r2
        L42:
            monitor-exit(r1)
            throw r4
    }

    @Override // r.InterfaceC0790f
    public void b(L0.b r1, int r2, int[] r3, L0.k r4, int[] r5) {
            r0 = this;
            int r1 = r0.f6493a
            switch(r1) {
                case 0: goto L26;
                case 1: goto L21;
                case 2: goto L13;
                default: goto L5;
            }
        L5:
            L0.k r1 = L0.k.f1917d
            if (r4 != r1) goto Le
            r1 = 0
            r.AbstractC0794j.b(r3, r5, r1)
            goto L12
        Le:
            r1 = 1
            r.AbstractC0794j.c(r2, r3, r5, r1)
        L12:
            return
        L13:
            L0.k r1 = L0.k.f1917d
            if (r4 != r1) goto L1c
            r1 = 0
            r.AbstractC0794j.c(r2, r3, r5, r1)
            goto L20
        L1c:
            r1 = 1
            r.AbstractC0794j.b(r3, r5, r1)
        L20:
            return
        L21:
            r1 = 0
            r.AbstractC0794j.c(r2, r3, r5, r1)
            return
        L26:
            r1 = 0
            r.AbstractC0794j.b(r3, r5, r1)
            return
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.f6493a
            switch(r0) {
                case 0: goto L13;
                case 1: goto L10;
                case 2: goto Ld;
                case 3: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = super.toString()
            return r0
        La:
            java.lang.String r0 = "Arrangement#Start"
            return r0
        Ld:
            java.lang.String r0 = "Arrangement#End"
            return r0
        L10:
            java.lang.String r0 = "AbsoluteArrangement#Right"
            return r0
        L13:
            java.lang.String r0 = "AbsoluteArrangement#Left"
            return r0
    }
}
