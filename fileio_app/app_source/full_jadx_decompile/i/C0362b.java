package i;
/* renamed from: i.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0362b extends i.AbstractC0365e implements java.util.Iterator {

    /* renamed from: d  reason: collision with root package name */
    public i.C0363c f4178d;

    /* renamed from: e  reason: collision with root package name */
    public i.C0363c f4179e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f4180f;

    public C0362b(i.C0363c r1, i.C0363c r2, int r3) {
            r0 = this;
            r0.f4180f = r3
            r0.<init>()
            r0.f4178d = r2
            r0.f4179e = r1
            return
    }

    @Override // i.AbstractC0365e
    public final void a(i.C0363c r4) {
            r3 = this;
            i.c r0 = r3.f4178d
            r1 = 0
            if (r0 != r4) goto Ld
            i.c r0 = r3.f4179e
            if (r4 != r0) goto Ld
            r3.f4179e = r1
            r3.f4178d = r1
        Ld:
            i.c r0 = r3.f4178d
            if (r0 != r4) goto L1d
            int r2 = r3.f4180f
            switch(r2) {
                case 0: goto L19;
                default: goto L16;
            }
        L16:
            i.c r0 = r0.f4183f
            goto L1b
        L19:
            i.c r0 = r0.f4184g
        L1b:
            r3.f4178d = r0
        L1d:
            i.c r0 = r3.f4179e
            if (r0 != r4) goto L2e
            i.c r4 = r3.f4178d
            if (r0 == r4) goto L2c
            if (r4 != 0) goto L28
            goto L2c
        L28:
            i.c r1 = r3.b(r0)
        L2c:
            r3.f4179e = r1
        L2e:
            return
    }

    public final i.C0363c b(i.C0363c r2) {
            r1 = this;
            int r0 = r1.f4180f
            switch(r0) {
                case 0: goto L8;
                default: goto L5;
            }
        L5:
            i.c r2 = r2.f4184g
            return r2
        L8:
            i.c r2 = r2.f4183f
            return r2
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            i.c r0 = r1.f4179e
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r2 = this;
            i.c r0 = r2.f4179e
            i.c r1 = r2.f4178d
            if (r0 == r1) goto Le
            if (r1 != 0) goto L9
            goto Le
        L9:
            i.c r1 = r2.b(r0)
            goto Lf
        Le:
            r1 = 0
        Lf:
            r2.f4179e = r1
            return r0
    }
}
