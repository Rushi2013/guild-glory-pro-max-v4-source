package o0;
/* renamed from: o0.w  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0571w implements o0.InterfaceC0530F {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5302a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ o0.InterfaceC0530F f5303b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ o0.C0525A f5304c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5305d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ o0.InterfaceC0530F f5306e;

    public /* synthetic */ C0571w(o0.InterfaceC0530F r1, o0.C0525A r2, int r3, o0.InterfaceC0530F r4, int r5) {
            r0 = this;
            r0.f5302a = r5
            r0.f5304c = r2
            r0.f5305d = r3
            r0.f5306e = r4
            r0.f5303b = r1
            r0.<init>()
            return
    }

    @Override // o0.InterfaceC0530F
    public final int f() {
            r1 = this;
            int r0 = r1.f5302a
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            o0.F r0 = r1.f5303b
            int r0 = r0.f()
            return r0
        Lc:
            o0.F r0 = r1.f5303b
            int r0 = r0.f()
            return r0
    }

    @Override // o0.InterfaceC0530F
    public final int h() {
            r1 = this;
            int r0 = r1.f5302a
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            o0.F r0 = r1.f5303b
            int r0 = r0.h()
            return r0
        Lc:
            o0.F r0 = r1.f5303b
            int r0 = r0.h()
            return r0
    }

    @Override // o0.InterfaceC0530F
    public final java.util.Map i() {
            r1 = this;
            int r0 = r1.f5302a
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            o0.F r0 = r1.f5303b
            java.util.Map r0 = r0.i()
            return r0
        Lc:
            o0.F r0 = r1.f5303b
            java.util.Map r0 = r0.i()
            return r0
    }

    @Override // o0.InterfaceC0530F
    public final void j() {
            r6 = this;
            int r0 = r6.f5302a
            switch(r0) {
                case 0: goto L16;
                default: goto L5;
            }
        L5:
            o0.A r0 = r6.f5304c
            int r1 = r6.f5305d
            r0.f5216g = r1
            o0.F r1 = r6.f5306e
            r1.j()
            int r1 = r0.f5216g
            r0.d(r1)
            return
        L16:
            o0.A r0 = r6.f5304c
            int r1 = r6.f5305d
            r0.f5217h = r1
            o0.F r1 = r6.f5306e
            r1.j()
            java.util.LinkedHashMap r1 = r0.f5224o
            java.util.Set r1 = r1.entrySet()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.lang.String r2 = "<this>"
            D1.i.e(r1, r2)
            java.util.Iterator r1 = r1.iterator()
        L32:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L62
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            o0.T r2 = (o0.InterfaceC0543T) r2
            I.d r4 = r0.f5225p
            int r3 = r4.j(r3)
            r4 = 1
            if (r3 < 0) goto L58
            int r5 = r0.f5217h
            if (r3 < r5) goto L56
            goto L58
        L56:
            r2 = 0
            goto L5c
        L58:
            r2.a()
            r2 = r4
        L5c:
            if (r2 != r4) goto L32
            r1.remove()
            goto L32
        L62:
            return
    }

    @Override // o0.InterfaceC0530F
    public final kotlin.jvm.functions.Function1 k() {
            r1 = this;
            int r0 = r1.f5302a
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            o0.F r0 = r1.f5303b
            kotlin.jvm.functions.Function1 r0 = r0.k()
            return r0
        Lc:
            o0.F r0 = r1.f5303b
            kotlin.jvm.functions.Function1 r0 = r0.k()
            return r0
    }
}
