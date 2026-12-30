package G;
/* renamed from: G.j0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0102j0 extends Q.y implements android.os.Parcelable, Q.q {
    public static final android.os.Parcelable.Creator<G.C0102j0> CREATOR = null;

    /* renamed from: e  reason: collision with root package name */
    public final G.M0 f1466e;

    /* renamed from: f  reason: collision with root package name */
    public G.L0 f1467f;

    static {
            G.i0 r0 = new G.i0
            r0.<init>()
            G.C0102j0.CREATOR = r0
            return
    }

    public C0102j0(java.lang.Object r3, G.M0 r4) {
            r2 = this;
            r2.<init>()
            r2.f1466e = r4
            G.L0 r4 = new G.L0
            r4.<init>(r3)
            F0.n r0 = Q.p.f2648a
            java.lang.Object r0 = r0.g()
            r1 = 1
            if (r0 == 0) goto L15
            r0 = r1
            goto L16
        L15:
            r0 = 0
        L16:
            if (r0 == 0) goto L21
            G.L0 r0 = new G.L0
            r0.<init>(r3)
            r0.f2691a = r1
            r4.f2692b = r0
        L21:
            r2.f1467f = r4
            return
    }

    @Override // Q.x
    public final void a(Q.z r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>"
            D1.i.c(r2, r0)
            G.L0 r2 = (G.L0) r2
            r1.f1467f = r2
            return
    }

    @Override // Q.x
    public final Q.z b() {
            r1 = this;
            G.L0 r0 = r1.f1467f
            return r0
    }

    @Override // Q.x
    public final Q.z c(Q.z r2, Q.z r3, Q.z r4) {
            r1 = this;
            G.L0 r2 = (G.L0) r2
            r2 = r3
            G.L0 r2 = (G.L0) r2
            G.L0 r4 = (G.L0) r4
            java.lang.Object r2 = r2.f1384c
            java.lang.Object r4 = r4.f1384c
            G.M0 r0 = r1.f1466e
            boolean r2 = r0.a(r2, r4)
            if (r2 == 0) goto L14
            goto L15
        L14:
            r3 = 0
        L15:
            return r3
    }

    @Override // Q.q
    public final G.M0 d() {
            r1 = this;
            G.M0 r0 = r1.f1466e
            return r0
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // G.S0
    public final java.lang.Object getValue() {
            r1 = this;
            G.L0 r0 = r1.f1467f
            Q.z r0 = Q.p.t(r0, r1)
            G.L0 r0 = (G.L0) r0
            java.lang.Object r0 = r0.f1384c
            return r0
    }

    @Override // G.InterfaceC0088c0
    public final void setValue(java.lang.Object r5) {
            r4 = this;
            G.L0 r0 = r4.f1467f
            Q.z r0 = Q.p.i(r0)
            G.L0 r0 = (G.L0) r0
            G.M0 r1 = r4.f1466e
            java.lang.Object r2 = r0.f1384c
            boolean r1 = r1.a(r2, r5)
            if (r1 != 0) goto L2b
            G.L0 r1 = r4.f1467f
            java.lang.Object r2 = Q.p.f2649b
            monitor-enter(r2)
            Q.i r3 = Q.p.k()     // Catch: java.lang.Throwable -> L28
            Q.z r0 = Q.p.o(r1, r4, r3, r0)     // Catch: java.lang.Throwable -> L28
            G.L0 r0 = (G.L0) r0     // Catch: java.lang.Throwable -> L28
            r0.f1384c = r5     // Catch: java.lang.Throwable -> L28
            monitor-exit(r2)
            Q.p.n(r3, r4)
            goto L2b
        L28:
            r5 = move-exception
            monitor-exit(r2)
            throw r5
        L2b:
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            G.L0 r0 = r3.f1467f
            Q.z r0 = Q.p.i(r0)
            G.L0 r0 = (G.L0) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "MutableState(value="
            r1.<init>(r2)
            java.lang.Object r0 = r0.f1384c
            r1.append(r0)
            java.lang.String r0 = ")@"
            r1.append(r0)
            int r0 = r3.hashCode()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            java.lang.Object r3 = r1.getValue()
            r2.writeValue(r3)
            G.W r3 = G.W.f1426f
            G.M0 r0 = r1.f1466e
            boolean r3 = D1.i.a(r0, r3)
            if (r3 == 0) goto L13
            r3 = 0
            goto L26
        L13:
            G.W r3 = G.W.f1429i
            boolean r3 = D1.i.a(r0, r3)
            if (r3 == 0) goto L1d
            r3 = 1
            goto L26
        L1d:
            G.W r3 = G.W.f1427g
            boolean r3 = D1.i.a(r0, r3)
            if (r3 == 0) goto L2a
            r3 = 2
        L26:
            r2.writeInt(r3)
            return
        L2a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Only known types of MutableState's SnapshotMutationPolicy are supported"
            r2.<init>(r3)
            throw r2
    }
}
