package G;
/* renamed from: G.g0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0096g0 extends Q.y implements android.os.Parcelable, Q.q, G.InterfaceC0088c0, G.S0 {
    public static final android.os.Parcelable.Creator<G.C0096g0> CREATOR = null;

    /* renamed from: e  reason: collision with root package name */
    public G.J0 f1459e;

    static {
            G.e0 r0 = new G.e0
            r1 = 1
            r0.<init>(r1)
            G.C0096g0.CREATOR = r0
            return
    }

    public C0096g0(int r3) {
            r2 = this;
            r2.<init>()
            G.J0 r0 = new G.J0
            r0.<init>(r3)
            F0.n r1 = Q.p.f2648a
            java.lang.Object r1 = r1.g()
            if (r1 == 0) goto L1a
            G.J0 r1 = new G.J0
            r1.<init>(r3)
            r3 = 1
            r1.f2691a = r3
            r0.f2692b = r1
        L1a:
            r2.f1459e = r0
            return
    }

    @Override // Q.x
    public final void a(Q.z r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord"
            D1.i.c(r2, r0)
            G.J0 r2 = (G.J0) r2
            r1.f1459e = r2
            return
    }

    @Override // Q.x
    public final Q.z b() {
            r1 = this;
            G.J0 r0 = r1.f1459e
            return r0
    }

    @Override // Q.x
    public final Q.z c(Q.z r1, Q.z r2, Q.z r3) {
            r0 = this;
            r1 = r2
            G.J0 r1 = (G.J0) r1
            G.J0 r3 = (G.J0) r3
            int r1 = r1.f1374c
            int r3 = r3.f1374c
            if (r1 != r3) goto Lc
            goto Ld
        Lc:
            r2 = 0
        Ld:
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

    public final int g() {
            r1 = this;
            G.J0 r0 = r1.f1459e
            Q.z r0 = Q.p.t(r0, r1)
            G.J0 r0 = (G.J0) r0
            int r0 = r0.f1374c
            return r0
    }

    @Override // G.S0
    public java.lang.Object getValue() {
            r1 = this;
            int r0 = r1.g()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    public final void h(int r5) {
            r4 = this;
            G.J0 r0 = r4.f1459e
            Q.z r0 = Q.p.i(r0)
            G.J0 r0 = (G.J0) r0
            int r1 = r0.f1374c
            if (r1 == r5) goto L25
            G.J0 r1 = r4.f1459e
            java.lang.Object r2 = Q.p.f2649b
            monitor-enter(r2)
            Q.i r3 = Q.p.k()     // Catch: java.lang.Throwable -> L22
            Q.z r0 = Q.p.o(r1, r4, r3, r0)     // Catch: java.lang.Throwable -> L22
            G.J0 r0 = (G.J0) r0     // Catch: java.lang.Throwable -> L22
            r0.f1374c = r5     // Catch: java.lang.Throwable -> L22
            monitor-exit(r2)
            Q.p.n(r3, r4)
            goto L25
        L22:
            r5 = move-exception
            monitor-exit(r2)
            throw r5
        L25:
            return
    }

    @Override // G.InterfaceC0088c0
    public void setValue(java.lang.Object r1) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r0.h(r1)
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            G.J0 r0 = r3.f1459e
            Q.z r0 = Q.p.i(r0)
            G.J0 r0 = (G.J0) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "MutableIntState(value="
            r1.<init>(r2)
            int r0 = r0.f1374c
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
            int r2 = r0.g()
            r1.writeInt(r2)
            return
    }
}
