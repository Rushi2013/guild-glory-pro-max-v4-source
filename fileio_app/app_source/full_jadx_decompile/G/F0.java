package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class F0 implements java.lang.Iterable, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public int[] f1333d;

    /* renamed from: e  reason: collision with root package name */
    public int f1334e;

    /* renamed from: f  reason: collision with root package name */
    public java.lang.Object[] f1335f;

    /* renamed from: g  reason: collision with root package name */
    public int f1336g;

    /* renamed from: h  reason: collision with root package name */
    public int f1337h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f1338i;

    /* renamed from: j  reason: collision with root package name */
    public int f1339j;

    /* renamed from: k  reason: collision with root package name */
    public java.util.ArrayList f1340k;

    /* renamed from: l  reason: collision with root package name */
    public java.util.HashMap f1341l;

    /* renamed from: m  reason: collision with root package name */
    public j.r f1342m;

    public F0() {
            r2 = this;
            r2.<init>()
            r0 = 0
            int[] r1 = new int[r0]
            r2.f1333d = r1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2.f1335f = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f1340k = r0
            return
    }

    public final int a(G.C0087c r3) {
            r2 = this;
            boolean r0 = r2.f1338i
            r1 = 0
            if (r0 != 0) goto L14
            boolean r0 = r3.a()
            if (r0 == 0) goto Le
            int r3 = r3.f1439a
            return r3
        Le:
            java.lang.String r3 = "Anchor refers to a group that was removed"
            G.C0089d.R(r3)
            throw r1
        L14:
            java.lang.String r3 = "Use active SlotWriter to determine anchor location instead"
            G.C0089d.u(r3)
            throw r1
    }

    public final void b() {
            r1 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f1341l = r0
            return
    }

    public final G.E0 c() {
            r2 = this;
            boolean r0 = r2.f1338i
            if (r0 != 0) goto L10
            int r0 = r2.f1337h
            int r0 = r0 + 1
            r2.f1337h = r0
            G.E0 r0 = new G.E0
            r0.<init>(r2)
            return r0
        L10:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot read while a writer is pending"
            r0.<init>(r1)
            throw r0
    }

    public final G.H0 d() {
            r2 = this;
            boolean r0 = r2.f1338i
            r1 = 0
            if (r0 != 0) goto L1d
            int r0 = r2.f1337h
            if (r0 > 0) goto L17
            r0 = 1
            r2.f1338i = r0
            int r1 = r2.f1339j
            int r1 = r1 + r0
            r2.f1339j = r1
            G.H0 r0 = new G.H0
            r0.<init>(r2)
            return r0
        L17:
            java.lang.String r0 = "Cannot start a writer when a reader is pending"
            G.C0089d.u(r0)
            throw r1
        L1d:
            java.lang.String r0 = "Cannot start a writer when another writer is pending"
            G.C0089d.u(r0)
            throw r1
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator iterator() {
            r3 = this;
            G.L r0 = new G.L
            r1 = 0
            int r2 = r3.f1334e
            r0.<init>(r3, r1, r2)
            return r0
    }
}
