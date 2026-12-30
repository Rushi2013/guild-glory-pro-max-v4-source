package G;
/* renamed from: G.f0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0094f0 extends Q.y implements android.os.Parcelable, Q.q, G.InterfaceC0088c0, G.S0 {
    public static final android.os.Parcelable.Creator<G.C0094f0> CREATOR = null;

    /* renamed from: e  reason: collision with root package name */
    public G.I0 f1452e;

    static {
            G.e0 r0 = new G.e0
            r1 = 0
            r0.<init>(r1)
            G.C0094f0.CREATOR = r0
            return
    }

    public C0094f0(float r3) {
            r2 = this;
            r2.<init>()
            G.I0 r0 = new G.I0
            r0.<init>(r3)
            F0.n r1 = Q.p.f2648a
            java.lang.Object r1 = r1.g()
            if (r1 == 0) goto L1a
            G.I0 r1 = new G.I0
            r1.<init>(r3)
            r3 = 1
            r1.f2691a = r3
            r0.f2692b = r1
        L1a:
            r2.f1452e = r0
            return
    }

    @Override // Q.x
    public final void a(Q.z r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord"
            D1.i.c(r2, r0)
            G.I0 r2 = (G.I0) r2
            r1.f1452e = r2
            return
    }

    @Override // Q.x
    public final Q.z b() {
            r1 = this;
            G.I0 r0 = r1.f1452e
            return r0
    }

    @Override // Q.x
    public final Q.z c(Q.z r1, Q.z r2, Q.z r3) {
            r0 = this;
            r1 = r2
            G.I0 r1 = (G.I0) r1
            G.I0 r3 = (G.I0) r3
            float r1 = r1.f1372c
            float r3 = r3.f1372c
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto Le
            goto Lf
        Le:
            r2 = 0
        Lf:
            return r2
    }

    @Override // Q.q
    public final G.M0 d() {
            r1 = this;
            G.W r0 = G.W.f1429i
            return r0
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final float g() {
            r1 = this;
            G.I0 r0 = r1.f1452e
            Q.z r0 = Q.p.t(r0, r1)
            G.I0 r0 = (G.I0) r0
            float r0 = r0.f1372c
            return r0
    }

    @Override // G.S0
    public java.lang.Object getValue() {
            r1 = this;
            float r0 = r1.g()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
    }

    public final void h(float r5) {
            r4 = this;
            G.I0 r0 = r4.f1452e
            Q.z r0 = Q.p.i(r0)
            G.I0 r0 = (G.I0) r0
            float r1 = r0.f1372c
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto Lf
            goto L24
        Lf:
            G.I0 r1 = r4.f1452e
            java.lang.Object r2 = Q.p.f2649b
            monitor-enter(r2)
            Q.i r3 = Q.p.k()     // Catch: java.lang.Throwable -> L25
            Q.z r0 = Q.p.o(r1, r4, r3, r0)     // Catch: java.lang.Throwable -> L25
            G.I0 r0 = (G.I0) r0     // Catch: java.lang.Throwable -> L25
            r0.f1372c = r5     // Catch: java.lang.Throwable -> L25
            monitor-exit(r2)
            Q.p.n(r3, r4)
        L24:
            return
        L25:
            r5 = move-exception
            monitor-exit(r2)
            throw r5
    }

    @Override // G.InterfaceC0088c0
    public void setValue(java.lang.Object r1) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r0.h(r1)
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            G.I0 r0 = r3.f1452e
            Q.z r0 = Q.p.i(r0)
            G.I0 r0 = (G.I0) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "MutableFloatState(value="
            r1.<init>(r2)
            float r0 = r0.f1372c
            r1.append(r0)
            java.lang.String r0 = ")@"
            r1.append(r0)
            int r0 = r3.hashCode()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            float r2 = r0.g()
            r1.writeFloat(r2)
            return
    }
}
