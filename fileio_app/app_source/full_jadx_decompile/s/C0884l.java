package s;
/* renamed from: s.l  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0884l implements o0.InterfaceC0530F {

    /* renamed from: a  reason: collision with root package name */
    public final s.C0885m f7080a;

    /* renamed from: b  reason: collision with root package name */
    public int f7081b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f7082c;

    /* renamed from: d  reason: collision with root package name */
    public float f7083d;

    /* renamed from: e  reason: collision with root package name */
    public final float f7084e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f7085f;

    /* renamed from: g  reason: collision with root package name */
    public final R1.d f7086g;

    /* renamed from: h  reason: collision with root package name */
    public final L0.b f7087h;

    /* renamed from: i  reason: collision with root package name */
    public final long f7088i;

    /* renamed from: j  reason: collision with root package name */
    public final java.lang.Object f7089j;

    /* renamed from: k  reason: collision with root package name */
    public final int f7090k;

    /* renamed from: l  reason: collision with root package name */
    public final int f7091l;

    /* renamed from: m  reason: collision with root package name */
    public final int f7092m;

    /* renamed from: n  reason: collision with root package name */
    public final p.EnumC0631N f7093n;

    /* renamed from: o  reason: collision with root package name */
    public final int f7094o;

    /* renamed from: p  reason: collision with root package name */
    public final int f7095p;

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ o0.InterfaceC0530F f7096q;

    public C0884l(s.C0885m r4, int r5, boolean r6, float r7, o0.InterfaceC0530F r8, float r9, boolean r10, R1.d r11, L0.b r12, long r13, java.util.List r15, int r16, int r17, int r18, p.EnumC0631N r19, int r20, int r21) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.f7080a = r1
            r1 = r5
            r0.f7081b = r1
            r1 = r6
            r0.f7082c = r1
            r1 = r7
            r0.f7083d = r1
            r1 = r9
            r0.f7084e = r1
            r1 = r10
            r0.f7085f = r1
            r1 = r11
            r0.f7086g = r1
            r1 = r12
            r0.f7087h = r1
            r1 = r13
            r0.f7088i = r1
            r1 = r15
            r0.f7089j = r1
            r1 = r16
            r0.f7090k = r1
            r1 = r17
            r0.f7091l = r1
            r1 = r18
            r0.f7092m = r1
            r1 = r19
            r0.f7093n = r1
            r1 = r20
            r0.f7094o = r1
            r1 = r21
            r0.f7095p = r1
            r1 = r8
            r0.f7096q = r1
            return
    }

    public final boolean a(int r11, boolean r12) {
            r10 = this;
            boolean r0 = r10.f7085f
            r1 = 0
            if (r0 != 0) goto Laa
            java.lang.Object r0 = r10.f7089j
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto Laa
            s.m r2 = r10.f7080a
            if (r2 == 0) goto Laa
            int r3 = r10.f7081b
            int r3 = r3 - r11
            if (r3 < 0) goto Laa
            int r2 = r2.f7109m
            if (r3 >= r2) goto Laa
            java.lang.Object r2 = s1.l.P(r0)
            s.m r2 = (s.C0885m) r2
            java.lang.Object r3 = s1.l.V(r0)
            s.m r3 = (s.C0885m) r3
            r2.getClass()
            r3.getClass()
            int r4 = r10.f7091l
            int r5 = r10.f7090k
            if (r11 >= 0) goto L46
            int r6 = r2.f7107k
            int r2 = r2.f7109m
            int r6 = r6 + r2
            int r6 = r6 - r5
            int r2 = r3.f7107k
            int r3 = r3.f7109m
            int r2 = r2 + r3
            int r2 = r2 - r4
            int r2 = java.lang.Math.min(r6, r2)
            int r3 = -r11
            if (r2 <= r3) goto Laa
            goto L52
        L46:
            int r2 = r2.f7107k
            int r5 = r5 - r2
            int r2 = r3.f7107k
            int r4 = r4 - r2
            int r2 = java.lang.Math.min(r5, r4)
            if (r2 <= r11) goto Laa
        L52:
            int r2 = r10.f7081b
            int r2 = r2 - r11
            r10.f7081b = r2
            int r2 = r0.size()
            r3 = r1
        L5c:
            r4 = 1
            if (r3 >= r2) goto L9e
            java.lang.Object r5 = r0.get(r3)
            s.m r5 = (s.C0885m) r5
            r5.getClass()
            int r6 = r5.f7107k
            int r6 = r6 + r11
            r5.f7107k = r6
            int[] r6 = r5.f7112p
            int r7 = r6.length
            r8 = r1
        L71:
            if (r8 >= r7) goto L80
            int r9 = r8 % 2
            if (r9 == r4) goto L78
            goto L7d
        L78:
            r9 = r6[r8]
            int r9 = r9 + r11
            r6[r8] = r9
        L7d:
            int r8 = r8 + 1
            goto L71
        L80:
            if (r12 == 0) goto L9b
            java.util.List r4 = r5.f7098b
            int r4 = r4.size()
            r6 = r1
        L89:
            if (r6 >= r4) goto L9b
            java.lang.Object r7 = r5.f7104h
            androidx.compose.foundation.lazy.layout.a r8 = r5.f7106j
            j.z r8 = r8.f3485a
            java.lang.Object r7 = r8.e(r7)
            A.AbstractC0016m.m(r7)
            int r6 = r6 + 1
            goto L89
        L9b:
            int r3 = r3 + 1
            goto L5c
        L9e:
            float r12 = (float) r11
            r10.f7083d = r12
            boolean r12 = r10.f7082c
            if (r12 != 0) goto La9
            if (r11 <= 0) goto La9
            r10.f7082c = r4
        La9:
            r1 = r4
        Laa:
            return r1
    }

    @Override // o0.InterfaceC0530F
    public final int f() {
            r1 = this;
            o0.F r0 = r1.f7096q
            int r0 = r0.f()
            return r0
    }

    @Override // o0.InterfaceC0530F
    public final int h() {
            r1 = this;
            o0.F r0 = r1.f7096q
            int r0 = r0.h()
            return r0
    }

    @Override // o0.InterfaceC0530F
    public final java.util.Map i() {
            r1 = this;
            o0.F r0 = r1.f7096q
            java.util.Map r0 = r0.i()
            return r0
    }

    @Override // o0.InterfaceC0530F
    public final void j() {
            r1 = this;
            o0.F r0 = r1.f7096q
            r0.j()
            return
    }

    @Override // o0.InterfaceC0530F
    public final kotlin.jvm.functions.Function1 k() {
            r1 = this;
            o0.F r0 = r1.f7096q
            kotlin.jvm.functions.Function1 r0 = r0.k()
            return r0
    }
}
