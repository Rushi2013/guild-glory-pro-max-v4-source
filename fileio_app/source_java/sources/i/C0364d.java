package i;
/* renamed from: i.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0364d extends i.AbstractC0365e implements java.util.Iterator {

    /* renamed from: d  reason: collision with root package name */
    public i.C0363c f4185d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f4186e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ i.C0366f f4187f;

    public C0364d(i.C0366f r1) {
            r0 = this;
            r0.<init>()
            r0.f4187f = r1
            r1 = 1
            r0.f4186e = r1
            return
    }

    @Override // i.AbstractC0365e
    public final void a(i.C0363c r2) {
            r1 = this;
            i.c r0 = r1.f4185d
            if (r2 != r0) goto Lf
            i.c r2 = r0.f4184g
            r1.f4185d = r2
            if (r2 != 0) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            r1.f4186e = r2
        Lf:
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r3 = this;
            boolean r0 = r3.f4186e
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Le
            i.f r0 = r3.f4187f
            i.c r0 = r0.f4188d
            if (r0 == 0) goto Ld
            r1 = r2
        Ld:
            return r1
        Le:
            i.c r0 = r3.f4185d
            if (r0 == 0) goto L17
            i.c r0 = r0.f4183f
            if (r0 == 0) goto L17
            r1 = r2
        L17:
            return r1
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r1 = this;
            boolean r0 = r1.f4186e
            if (r0 == 0) goto Le
            r0 = 0
            r1.f4186e = r0
            i.f r0 = r1.f4187f
            i.c r0 = r0.f4188d
            r1.f4185d = r0
            goto L18
        Le:
            i.c r0 = r1.f4185d
            if (r0 == 0) goto L15
            i.c r0 = r0.f4183f
            goto L16
        L15:
            r0 = 0
        L16:
            r1.f4185d = r0
        L18:
            i.c r0 = r1.f4185d
            return r0
    }
}
