package G;
/* renamed from: G.s0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0119s0 {

    /* renamed from: a  reason: collision with root package name */
    public int f1549a;

    /* renamed from: b  reason: collision with root package name */
    public G.C0122u f1550b;

    /* renamed from: c  reason: collision with root package name */
    public G.C0087c f1551c;

    /* renamed from: d  reason: collision with root package name */
    public kotlin.jvm.functions.Function2 f1552d;

    /* renamed from: e  reason: collision with root package name */
    public int f1553e;

    /* renamed from: f  reason: collision with root package name */
    public j.w f1554f;

    /* renamed from: g  reason: collision with root package name */
    public j.z f1555g;

    public C0119s0(G.C0122u r1) {
            r0 = this;
            r0.<init>()
            r0.f1550b = r1
            return
    }

    public static boolean a(G.F r2, j.z r3) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>"
            D1.i.c(r2, r0)
            G.W r0 = r2.f1331f
            if (r0 != 0) goto Lb
            G.W r0 = G.W.f1429i
        Lb:
            G.E r1 = r2.h()
            java.lang.Object r1 = r1.f1314f
            java.lang.Object r2 = r3.e(r2)
            boolean r2 = r0.a(r1, r2)
            r2 = r2 ^ 1
            return r2
    }

    public final boolean b() {
            r2 = this;
            G.u r0 = r2.f1550b
            r1 = 0
            if (r0 == 0) goto L12
            G.c r0 = r2.f1551c
            if (r0 == 0) goto Le
            boolean r0 = r0.a()
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 == 0) goto L12
            r1 = 1
        L12:
            return r1
    }

    public final int c(java.lang.Object r2) {
            r1 = this;
            G.u r0 = r1.f1550b
            if (r0 == 0) goto La
            int r2 = r0.p(r1, r2)
            if (r2 != 0) goto Lb
        La:
            r2 = 1
        Lb:
            return r2
    }

    public final void d() {
            r2 = this;
            G.u r0 = r2.f1550b
            if (r0 == 0) goto L7
            r1 = 1
            r0.f1586r = r1
        L7:
            r0 = 0
            r2.f1550b = r0
            r2.f1554f = r0
            r2.f1555g = r0
            return
    }

    public final void e(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L9
            int r1 = r0.f1549a
            r1 = r1 | 32
            r0.f1549a = r1
            goto Lf
        L9:
            int r1 = r0.f1549a
            r1 = r1 & (-33)
            r0.f1549a = r1
        Lf:
            return
    }
}
