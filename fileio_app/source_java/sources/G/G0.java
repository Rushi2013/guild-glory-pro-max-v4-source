package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class G0 implements java.lang.Iterable, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final G.F0 f1345d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1346e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1347f;

    public G0(G.F0 r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f1345d = r1
            r0.f1346e = r2
            r0.f1347f = r3
            return
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator iterator() {
            r6 = this;
            G.F0 r0 = r6.f1345d
            int r1 = r0.f1339j
            int r2 = r6.f1347f
            if (r1 != r2) goto L47
            java.util.HashMap r1 = r0.f1341l
            r2 = 0
            int r3 = r6.f1346e
            if (r1 == 0) goto L36
            boolean r4 = r0.f1338i
            if (r4 != 0) goto L30
            if (r3 < 0) goto L27
            int r4 = r0.f1334e
            if (r3 >= r4) goto L27
            java.util.ArrayList r5 = r0.f1340k
            int r4 = G.C0089d.P(r5, r3, r4)
            if (r4 < 0) goto L27
            java.lang.Object r2 = r5.get(r4)
            G.c r2 = (G.C0087c) r2
        L27:
            if (r2 == 0) goto L36
            java.lang.Object r1 = r1.get(r2)
            G.M r1 = (G.M) r1
            goto L36
        L30:
            java.lang.String r0 = "use active SlotWriter to crate an anchor for location instead"
            G.C0089d.u(r0)
            throw r2
        L36:
            G.L r1 = new G.L
            int r2 = r3 + 1
            int[] r4 = r0.f1333d
            int r5 = r3 * 5
            int r5 = r5 + 3
            r4 = r4[r5]
            int r4 = r4 + r3
            r1.<init>(r0, r2, r4)
            return r1
        L47:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }
}
