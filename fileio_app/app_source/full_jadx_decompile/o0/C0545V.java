package o0;
/* renamed from: o0.V  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0545V {

    /* renamed from: a  reason: collision with root package name */
    public final o0.InterfaceC0548Y f5255a;

    /* renamed from: b  reason: collision with root package name */
    public o0.C0525A f5256b;

    /* renamed from: c  reason: collision with root package name */
    public final o0.C0544U f5257c;

    /* renamed from: d  reason: collision with root package name */
    public final o0.C0544U f5258d;

    /* renamed from: e  reason: collision with root package name */
    public final o0.C0544U f5259e;

    public C0545V(o0.InterfaceC0548Y r2) {
            r1 = this;
            r1.<init>()
            r1.f5255a = r2
            o0.U r2 = new o0.U
            r0 = 2
            r2.<init>(r1, r0)
            r1.f5257c = r2
            o0.U r2 = new o0.U
            r0 = 0
            r2.<init>(r1, r0)
            r1.f5258d = r2
            o0.U r2 = new o0.U
            r0 = 1
            r2.<init>(r1, r0)
            r1.f5259e = r2
            return
    }

    public final o0.C0525A a() {
            r2 = this;
            o0.A r0 = r2.f5256b
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "SubcomposeLayoutState is not attached to SubcomposeLayout"
            r0.<init>(r1)
            throw r0
    }
}
