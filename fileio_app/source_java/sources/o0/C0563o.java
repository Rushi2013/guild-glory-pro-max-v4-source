package o0;
/* renamed from: o0.o  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0563o implements o0.InterfaceC0531G, o0.InterfaceC0561m {

    /* renamed from: d  reason: collision with root package name */
    public final L0.k f5281d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ o0.InterfaceC0561m f5282e;

    public C0563o(o0.InterfaceC0561m r1, L0.k r2) {
            r0 = this;
            r0.<init>()
            r0.f5281d = r2
            r0.f5282e = r1
            return
    }

    @Override // o0.InterfaceC0561m
    public final boolean A() {
            r1 = this;
            o0.m r0 = r1.f5282e
            boolean r0 = r0.A()
            return r0
    }

    @Override // L0.b
    public final long B(long r2) {
            r1 = this;
            o0.m r0 = r1.f5282e
            long r2 = r0.B(r2)
            return r2
    }

    @Override // L0.b
    public final long D(float r3) {
            r2 = this;
            o0.m r0 = r2.f5282e
            long r0 = r0.D(r3)
            return r0
    }

    @Override // L0.b
    public final long E(long r2) {
            r1 = this;
            o0.m r0 = r1.f5282e
            long r2 = r0.E(r2)
            return r2
    }

    @Override // L0.b
    public final float H(float r2) {
            r1 = this;
            o0.m r0 = r1.f5282e
            float r2 = r0.H(r2)
            return r2
    }

    @Override // L0.b
    public final float I(long r2) {
            r1 = this;
            o0.m r0 = r1.f5282e
            float r2 = r0.I(r2)
            return r2
    }

    @Override // L0.b
    public final long U(float r3) {
            r2 = this;
            o0.m r0 = r2.f5282e
            long r0 = r0.U(r3)
            return r0
    }

    @Override // o0.InterfaceC0531G
    public final o0.InterfaceC0530F V(int r2, int r3, java.util.Map r4, kotlin.jvm.functions.Function1 r5) {
            r1 = this;
            r5 = 0
            if (r2 >= 0) goto L4
            r2 = r5
        L4:
            if (r3 >= 0) goto L7
            r3 = r5
        L7:
            r5 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0 = r2 & r5
            if (r0 != 0) goto L16
            r5 = r5 & r3
            if (r5 != 0) goto L16
            o0.n r5 = new o0.n
            r5.<init>(r2, r3, r4)
            return r5
        L16:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Size("
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = " x "
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = ") is out of range. Each dimension must be between 0 and 16777215."
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            Y.h.I(r2)
            r2 = 0
            throw r2
    }

    @Override // L0.b
    public final float b() {
            r1 = this;
            o0.m r0 = r1.f5282e
            float r0 = r0.b()
            return r0
    }

    @Override // L0.b
    public final float d0(int r2) {
            r1 = this;
            o0.m r0 = r1.f5282e
            float r2 = r0.d0(r2)
            return r2
    }

    @Override // L0.b
    public final float e0(long r2) {
            r1 = this;
            o0.m r0 = r1.f5282e
            float r2 = r0.e0(r2)
            return r2
    }

    @Override // L0.b
    public final float f0(float r2) {
            r1 = this;
            o0.m r0 = r1.f5282e
            float r2 = r0.f0(r2)
            return r2
    }

    @Override // o0.InterfaceC0561m
    public final L0.k getLayoutDirection() {
            r1 = this;
            L0.k r0 = r1.f5281d
            return r0
    }

    @Override // L0.b
    public final int k(float r2) {
            r1 = this;
            o0.m r0 = r1.f5282e
            int r2 = r0.k(r2)
            return r2
    }

    @Override // L0.b
    public final float q() {
            r1 = this;
            o0.m r0 = r1.f5282e
            float r0 = r0.q()
            return r0
    }
}
