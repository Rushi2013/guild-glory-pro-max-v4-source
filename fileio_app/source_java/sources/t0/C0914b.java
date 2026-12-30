package t0;
/* renamed from: t0.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0914b {

    /* renamed from: a  reason: collision with root package name */
    public final kotlin.jvm.functions.Function0 f7291a;

    /* renamed from: b  reason: collision with root package name */
    public Y.e f7292b;

    /* renamed from: c  reason: collision with root package name */
    public kotlin.jvm.functions.Function0 f7293c;

    /* renamed from: d  reason: collision with root package name */
    public kotlin.jvm.functions.Function0 f7294d;

    /* renamed from: e  reason: collision with root package name */
    public kotlin.jvm.functions.Function0 f7295e;

    /* renamed from: f  reason: collision with root package name */
    public kotlin.jvm.functions.Function0 f7296f;

    public C0914b(A.K r2) {
            r1 = this;
            Y.e r0 = Y.e.f3096e
            r1.<init>()
            r1.f7291a = r2
            r1.f7292b = r0
            r2 = 0
            r1.f7293c = r2
            r1.f7294d = r2
            r1.f7295e = r2
            r1.f7296f = r2
            return
    }

    public static void a(int r4, android.view.Menu r5) {
            int r0 = m.AbstractC0457g.c(r4)
            int r1 = m.AbstractC0457g.c(r4)
            r2 = 1
            if (r1 == 0) goto L25
            if (r1 == r2) goto L21
            r3 = 2
            if (r1 == r3) goto L1d
            r3 = 3
            if (r1 != r3) goto L17
            r1 = 17039373(0x104000d, float:2.4244607E-38)
            goto L28
        L17:
            M1.o r4 = new M1.o
            r4.<init>()
            throw r4
        L1d:
            r1 = 17039363(0x1040003, float:2.424458E-38)
            goto L28
        L21:
            r1 = 17039371(0x104000b, float:2.4244602E-38)
            goto L28
        L25:
            r1 = 17039361(0x1040001, float:2.4244574E-38)
        L28:
            r3 = 0
            int r4 = m.AbstractC0457g.c(r4)
            android.view.MenuItem r4 = r5.add(r3, r0, r4, r1)
            r4.setShowAsAction(r2)
            return
    }

    public static void b(android.view.Menu r1, int r2, kotlin.jvm.functions.Function0 r3) {
            if (r3 == 0) goto L10
            int r0 = m.AbstractC0457g.c(r2)
            android.view.MenuItem r0 = r1.findItem(r0)
            if (r0 != 0) goto L10
            a(r2, r1)
            goto L23
        L10:
            if (r3 != 0) goto L23
            int r3 = m.AbstractC0457g.c(r2)
            android.view.MenuItem r3 = r1.findItem(r3)
            if (r3 == 0) goto L23
            int r2 = m.AbstractC0457g.c(r2)
            r1.removeItem(r2)
        L23:
            return
    }
}
