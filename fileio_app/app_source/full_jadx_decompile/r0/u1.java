package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class u1 {

    /* renamed from: a  reason: collision with root package name */
    public static final android.view.ViewGroup.LayoutParams f6899a = null;

    static {
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r1 = -2
            r0.<init>(r1, r1)
            r0.u1.f6899a = r0
            return
    }

    public static final r0.s1 a(r0.AbstractC0808a r6, G.r r7, O.o r8) {
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.AbstractC0848u0.f6897a
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            r3 = 0
            if (r0 == 0) goto L41
            r0 = 6
            O1.b r0 = O1.i.a(r2, r1, r0)
            r1.k r2 = r0.C0811b0.f6760p
            java.lang.Object r2 = r2.getValue()
            v1.i r2 = (v1.i) r2
            R1.d r2 = M1.AbstractC0157x.a(r2)
            r0.t0 r4 = new r0.t0
            r4.<init>(r0, r3)
            r5 = 3
            M1.AbstractC0157x.p(r2, r3, r1, r4, r5)
            A.h0 r2 = new A.h0
            r4 = 28
            r2.<init>(r4, r0)
            java.lang.Object r0 = Q.p.f2649b
            monitor-enter(r0)
            java.lang.Object r4 = Q.p.f2655h     // Catch: java.lang.Throwable -> L3e
            java.util.List r4 = (java.util.List) r4     // Catch: java.lang.Throwable -> L3e
            java.util.ArrayList r2 = s1.l.Z(r4, r2)     // Catch: java.lang.Throwable -> L3e
            Q.p.f2655h = r2     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r0)
            Q.p.a()
            goto L41
        L3e:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        L41:
            int r0 = r6.getChildCount()
            if (r0 <= 0) goto L54
            android.view.View r0 = r6.getChildAt(r1)
            boolean r1 = r0 instanceof r0.C0851w
            if (r1 == 0) goto L52
            r0.w r0 = (r0.C0851w) r0
            goto L58
        L52:
            r0 = r3
            goto L58
        L54:
            r6.removeAllViews()
            goto L52
        L58:
            if (r0 != 0) goto L70
            r0.w r0 = new r0.w
            android.content.Context r1 = r6.getContext()
            v1.i r2 = r7.h()
            r0.<init>(r1, r2)
            android.view.View r1 = r0.getView()
            android.view.ViewGroup$LayoutParams r2 = r0.u1.f6899a
            r6.addView(r1, r2)
        L70:
            F0.n r6 = new F0.n
            q0.D r1 = r0.getRoot()
            r6.<init>(r1)
            G.u r1 = new G.u
            r1.<init>(r7, r6)
            android.view.View r6 = r0.getView()
            r2 = 2131034199(0x7f050057, float:1.7678909E38)
            java.lang.Object r6 = r6.getTag(r2)
            boolean r4 = r6 instanceof r0.s1
            if (r4 == 0) goto L90
            r3 = r6
            r0.s1 r3 = (r0.s1) r3
        L90:
            if (r3 != 0) goto L9e
            r0.s1 r3 = new r0.s1
            r3.<init>(r0, r1)
            android.view.View r6 = r0.getView()
            r6.setTag(r2, r3)
        L9e:
            r3.f(r8)
            v1.i r6 = r0.getCoroutineContext()
            v1.i r8 = r7.h()
            boolean r6 = D1.i.a(r6, r8)
            if (r6 != 0) goto Lb6
            v1.i r6 = r7.h()
            r0.setCoroutineContext(r6)
        Lb6:
            return r3
    }
}
