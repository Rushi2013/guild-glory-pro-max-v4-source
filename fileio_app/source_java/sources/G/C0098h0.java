package G;
/* renamed from: G.h0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0098h0 extends Q.y implements android.os.Parcelable, Q.q, G.InterfaceC0088c0, G.S0 {
    public static final android.os.Parcelable.Creator<G.C0098h0> CREATOR = null;

    /* renamed from: e  reason: collision with root package name */
    public G.K0 f1463e;

    static {
            G.e0 r0 = new G.e0
            r1 = 2
            r0.<init>(r1)
            G.C0098h0.CREATOR = r0
            return
    }

    public C0098h0(long r3) {
            r2 = this;
            r2.<init>()
            G.K0 r0 = new G.K0
            r0.<init>(r3)
            F0.n r1 = Q.p.f2648a
            java.lang.Object r1 = r1.g()
            if (r1 == 0) goto L1a
            G.K0 r1 = new G.K0
            r1.<init>(r3)
            r3 = 1
            r1.f2691a = r3
            r0.f2692b = r1
        L1a:
            r2.f1463e = r0
            return
    }

    @Override // Q.x
    public final void a(Q.z r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord"
            D1.i.c(r2, r0)
            G.K0 r2 = (G.K0) r2
            r1.f1463e = r2
            return
    }

    @Override // Q.x
    public final Q.z b() {
            r1 = this;
            G.K0 r0 = r1.f1463e
            return r0
    }

    @Override // Q.x
    public final Q.z c(Q.z r5, Q.z r6, Q.z r7) {
            r4 = this;
            r5 = r6
            G.K0 r5 = (G.K0) r5
            G.K0 r7 = (G.K0) r7
            long r0 = r5.f1378c
            long r2 = r7.f1378c
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 != 0) goto Le
            goto Lf
        Le:
            r6 = 0
        Lf:
            return r6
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

    public final void g(long r5) {
            r4 = this;
            G.K0 r0 = r4.f1463e
            Q.z r0 = Q.p.i(r0)
            G.K0 r0 = (G.K0) r0
            long r1 = r0.f1378c
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 == 0) goto L27
            G.K0 r1 = r4.f1463e
            java.lang.Object r2 = Q.p.f2649b
            monitor-enter(r2)
            Q.i r3 = Q.p.k()     // Catch: java.lang.Throwable -> L24
            Q.z r0 = Q.p.o(r1, r4, r3, r0)     // Catch: java.lang.Throwable -> L24
            G.K0 r0 = (G.K0) r0     // Catch: java.lang.Throwable -> L24
            r0.f1378c = r5     // Catch: java.lang.Throwable -> L24
            monitor-exit(r2)
            Q.p.n(r3, r4)
            goto L27
        L24:
            r5 = move-exception
            monitor-exit(r2)
            throw r5
        L27:
            return
    }

    @Override // G.S0
    public java.lang.Object getValue() {
            r2 = this;
            G.K0 r0 = r2.f1463e
            Q.z r0 = Q.p.t(r0, r2)
            G.K0 r0 = (G.K0) r0
            long r0 = r0.f1378c
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
    }

    @Override // G.InterfaceC0088c0
    public void setValue(java.lang.Object r3) {
            r2 = this;
            java.lang.Number r3 = (java.lang.Number) r3
            long r0 = r3.longValue()
            r2.g(r0)
            return
    }

    public final java.lang.String toString() {
            r4 = this;
            G.K0 r0 = r4.f1463e
            Q.z r0 = Q.p.i(r0)
            G.K0 r0 = (G.K0) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "MutableLongState(value="
            r1.<init>(r2)
            long r2 = r0.f1378c
            r1.append(r2)
            java.lang.String r0 = ")@"
            r1.append(r0)
            int r0 = r4.hashCode()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            G.K0 r4 = r2.f1463e
            Q.z r4 = Q.p.t(r4, r2)
            G.K0 r4 = (G.K0) r4
            long r0 = r4.f1378c
            r3.writeLong(r0)
            return
    }
}
