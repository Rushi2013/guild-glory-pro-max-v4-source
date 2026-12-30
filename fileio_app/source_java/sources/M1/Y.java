package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class Y extends R1.j implements M1.E, M1.P, kotlin.jvm.functions.Function1 {

    /* renamed from: g  reason: collision with root package name */
    public M1.d0 f1981g;

    @Override // M1.E
    public final void a() {
            r5 = this;
            M1.d0 r0 = r5.j()
        L4:
            java.lang.Object r1 = r0.Q()
            boolean r2 = r1 instanceof M1.Y
            if (r2 == 0) goto L21
            if (r1 == r5) goto Lf
            goto L6c
        Lf:
            M1.G r2 = M1.AbstractC0157x.f2045j
        L11:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = M1.d0.f2000d
            boolean r4 = r3.compareAndSet(r0, r1, r2)
            if (r4 == 0) goto L1a
            goto L6c
        L1a:
            java.lang.Object r3 = r3.get(r0)
            if (r3 == r1) goto L11
            goto L4
        L21:
            boolean r0 = r1 instanceof M1.P
            if (r0 == 0) goto L6c
            M1.P r1 = (M1.P) r1
            M1.f0 r0 = r1.d()
            if (r0 == 0) goto L6c
        L2d:
            java.lang.Object r0 = r5.g()
            boolean r1 = r0 instanceof R1.p
            if (r1 == 0) goto L3a
            R1.p r0 = (R1.p) r0
            R1.j r0 = r0.f2812a
            goto L6c
        L3a:
            if (r0 != r5) goto L3f
            R1.j r0 = (R1.j) r0
            goto L6c
        L3f:
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            D1.i.c(r0, r1)
            r1 = r0
            R1.j r1 = (R1.j) r1
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = R1.j.f2801f
            java.lang.Object r3 = r2.get(r1)
            R1.p r3 = (R1.p) r3
            if (r3 != 0) goto L59
            R1.p r3 = new R1.p
            r3.<init>(r1)
            r2.lazySet(r1, r3)
        L59:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = R1.j.f2799d
            boolean r4 = r2.compareAndSet(r5, r0, r3)
            if (r4 == 0) goto L65
            r1.e()
            goto L6c
        L65:
            java.lang.Object r2 = r2.get(r5)
            if (r2 == r0) goto L59
            goto L2d
        L6c:
            return
    }

    @Override // M1.P
    public final boolean b() {
            r1 = this;
            r0 = 1
            return r0
    }

    @Override // M1.P
    public final M1.f0 d() {
            r1 = this;
            r0 = 0
            return r0
    }

    public M1.U getParent() {
            r1 = this;
            M1.d0 r0 = r1.j()
            return r0
    }

    public final M1.d0 j() {
            r1 = this;
            M1.d0 r0 = r1.f1981g
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "job"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    public abstract void k(java.lang.Throwable r1);

    @Override // R1.j
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            r1 = 64
            r0.append(r1)
            java.lang.String r1 = M1.AbstractC0157x.h(r2)
            r0.append(r1)
            java.lang.String r1 = "[job@"
            r0.append(r1)
            M1.d0 r1 = r2.j()
            java.lang.String r1 = M1.AbstractC0157x.h(r1)
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
