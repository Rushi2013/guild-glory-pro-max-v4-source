package U1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j extends R1.s {

    /* renamed from: h  reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReferenceArray f2997h;

    public j(long r1, U1.j r3, int r4) {
            r0 = this;
            r0.<init>(r1, r3, r4)
            java.util.concurrent.atomic.AtomicReferenceArray r1 = new java.util.concurrent.atomic.AtomicReferenceArray
            int r2 = U1.i.f2996f
            r1.<init>(r2)
            r0.f2997h = r1
            return
    }

    @Override // R1.s
    public final int f() {
            r1 = this;
            int r0 = U1.i.f2996f
            return r0
    }

    @Override // R1.s
    public final void g(int r2, v1.i r3) {
            r1 = this;
            R1.u r3 = U1.i.f2995e
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r1.f2997h
            r0.set(r2, r3)
            r1.h()
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SemaphoreSegment[id="
            r0.<init>(r1)
            long r1 = r3.f2815f
            r0.append(r1)
            java.lang.String r1 = ", hashCode="
            r0.append(r1)
            int r1 = r3.hashCode()
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
