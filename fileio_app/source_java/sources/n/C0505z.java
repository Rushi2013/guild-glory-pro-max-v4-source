package n;
/* renamed from: n.z  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0505z {

    /* renamed from: a  reason: collision with root package name */
    public final android.content.Context f5135a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5136b;

    /* renamed from: c  reason: collision with root package name */
    public long f5137c;

    /* renamed from: d  reason: collision with root package name */
    public android.widget.EdgeEffect f5138d;

    /* renamed from: e  reason: collision with root package name */
    public android.widget.EdgeEffect f5139e;

    /* renamed from: f  reason: collision with root package name */
    public android.widget.EdgeEffect f5140f;

    /* renamed from: g  reason: collision with root package name */
    public android.widget.EdgeEffect f5141g;

    /* renamed from: h  reason: collision with root package name */
    public android.widget.EdgeEffect f5142h;

    /* renamed from: i  reason: collision with root package name */
    public android.widget.EdgeEffect f5143i;

    /* renamed from: j  reason: collision with root package name */
    public android.widget.EdgeEffect f5144j;

    /* renamed from: k  reason: collision with root package name */
    public android.widget.EdgeEffect f5145k;

    public C0505z(android.content.Context r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f5135a = r1
            r0.f5136b = r2
            r1 = 0
            r0.f5137c = r1
            return
    }

    public static boolean f(android.widget.EdgeEffect r0) {
            if (r0 != 0) goto L4
            r0 = 0
            return r0
        L4:
            boolean r0 = r0.isFinished()
            r0 = r0 ^ 1
            return r0
    }

    public static boolean g(android.widget.EdgeEffect r4) {
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            r3 = 0
            if (r1 < r2) goto L12
            n.n r1 = n.C0494n.f5067a
            float r4 = r1.b(r4)
            goto L13
        L12:
            r4 = r3
        L13:
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            r1 = 1
            if (r4 != 0) goto L19
            r0 = r1
        L19:
            r4 = r0 ^ 1
            return r4
    }

    public final android.widget.EdgeEffect a() {
            r6 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            android.content.Context r2 = r6.f5135a
            if (r0 < r1) goto L10
            n.n r0 = n.C0494n.f5067a
            r1 = 0
            android.widget.EdgeEffect r0 = r0.a(r2, r1)
            goto L15
        L10:
            n.I r0 = new n.I
            r0.<init>(r2)
        L15:
            int r1 = r6.f5136b
            r0.setColor(r1)
            long r1 = r6.f5137c
            r3 = 0
            boolean r1 = L0.j.a(r1, r3)
            if (r1 != 0) goto L35
            long r1 = r6.f5137c
            r3 = 32
            long r3 = r1 >> r3
            int r3 = (int) r3
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r4
            int r1 = (int) r1
            r0.setSize(r3, r1)
        L35:
            return r0
    }

    public final android.widget.EdgeEffect b() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.f5139e
            if (r0 != 0) goto La
            android.widget.EdgeEffect r0 = r1.a()
            r1.f5139e = r0
        La:
            return r0
    }

    public final android.widget.EdgeEffect c() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.f5140f
            if (r0 != 0) goto La
            android.widget.EdgeEffect r0 = r1.a()
            r1.f5140f = r0
        La:
            return r0
    }

    public final android.widget.EdgeEffect d() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.f5141g
            if (r0 != 0) goto La
            android.widget.EdgeEffect r0 = r1.a()
            r1.f5141g = r0
        La:
            return r0
    }

    public final android.widget.EdgeEffect e() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.f5138d
            if (r0 != 0) goto La
            android.widget.EdgeEffect r0 = r1.a()
            r1.f5138d = r0
        La:
            return r0
    }
}
