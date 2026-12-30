package c1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class u {

    /* renamed from: d  reason: collision with root package name */
    public static final java.lang.ThreadLocal f3948d = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f3949a;

    /* renamed from: b  reason: collision with root package name */
    public final c1.t f3950b;

    /* renamed from: c  reason: collision with root package name */
    public volatile int f3951c;

    static {
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            c1.u.f3948d = r0
            return
    }

    public u(c1.t r2, int r3) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f3951c = r0
            r1.f3950b = r2
            r1.f3949a = r3
            return
    }

    public final int a(int r4) {
            r3 = this;
            d1.a r0 = r3.c()
            r1 = 16
            int r1 = r0.a(r1)
            if (r1 == 0) goto L20
            java.nio.ByteBuffer r2 = r0.f3972b
            int r0 = r0.f3971a
            int r1 = r1 + r0
            int r0 = r2.getInt(r1)
            int r0 = r0 + r1
            int r0 = r0 + 4
            int r4 = r4 * 4
            int r4 = r4 + r0
            int r4 = r2.getInt(r4)
            goto L21
        L20:
            r4 = 0
        L21:
            return r4
    }

    public final int b() {
            r3 = this;
            d1.a r0 = r3.c()
            r1 = 16
            int r1 = r0.a(r1)
            if (r1 == 0) goto L1d
            int r2 = r0.f3971a
            int r1 = r1 + r2
            java.nio.ByteBuffer r2 = r0.f3972b
            int r2 = r2.getInt(r1)
            int r2 = r2 + r1
            java.nio.ByteBuffer r0 = r0.f3972b
            int r0 = r0.getInt(r2)
            goto L1e
        L1d:
            r0 = 0
        L1e:
            return r0
    }

    public final d1.C0303a c() {
            r4 = this;
            java.lang.ThreadLocal r0 = c1.u.f3948d
            java.lang.Object r1 = r0.get()
            d1.a r1 = (d1.C0303a) r1
            if (r1 != 0) goto L12
            d1.a r1 = new d1.a
            r1.<init>()
            r0.set(r1)
        L12:
            c1.t r0 = r4.f3950b
            java.lang.Object r0 = r0.f3944d
            d1.b r0 = (d1.C0304b) r0
            r2 = 6
            int r2 = r0.a(r2)
            if (r2 == 0) goto L56
            int r3 = r0.f3971a
            int r2 = r2 + r3
            java.nio.ByteBuffer r3 = r0.f3972b
            int r3 = r3.getInt(r2)
            int r3 = r3 + r2
            int r3 = r3 + 4
            int r2 = r4.f3949a
            int r2 = r2 * 4
            int r2 = r2 + r3
            java.nio.ByteBuffer r3 = r0.f3972b
            int r3 = r3.getInt(r2)
            int r3 = r3 + r2
            java.nio.ByteBuffer r0 = r0.f3972b
            r1.f3972b = r0
            if (r0 == 0) goto L4f
            r1.f3971a = r3
            int r0 = r0.getInt(r3)
            int r3 = r3 - r0
            r1.f3973c = r3
            java.nio.ByteBuffer r0 = r1.f3972b
            short r0 = r0.getShort(r3)
            r1.f3974d = r0
            goto L56
        L4f:
            r0 = 0
            r1.f3971a = r0
            r1.f3973c = r0
            r1.f3974d = r0
        L56:
            return r1
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            java.lang.String r1 = ", id:"
            r0.append(r1)
            d1.a r1 = r5.c()
            r2 = 4
            int r2 = r1.a(r2)
            r3 = 0
            if (r2 == 0) goto L27
            java.nio.ByteBuffer r4 = r1.f3972b
            int r1 = r1.f3971a
            int r2 = r2 + r1
            int r1 = r4.getInt(r2)
            goto L28
        L27:
            r1 = r3
        L28:
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = ", codepoints:"
            r0.append(r1)
            int r1 = r5.b()
        L38:
            if (r3 >= r1) goto L4d
            int r2 = r5.a(r3)
            java.lang.String r2 = java.lang.Integer.toHexString(r2)
            r0.append(r2)
            java.lang.String r2 = " "
            r0.append(r2)
            int r3 = r3 + 1
            goto L38
        L4d:
            java.lang.String r0 = r0.toString()
            return r0
    }
}
