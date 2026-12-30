package b;
/* renamed from: b.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0263b {

    /* renamed from: a  reason: collision with root package name */
    public final float f3712a;

    /* renamed from: b  reason: collision with root package name */
    public final float f3713b;

    /* renamed from: c  reason: collision with root package name */
    public final float f3714c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3715d;

    public C0263b(android.window.BackEvent r5) {
            r4 = this;
            java.lang.String r0 = "backEvent"
            D1.i.e(r5, r0)
            b.a r0 = b.C0262a.f3711a
            float r1 = r0.d(r5)
            float r2 = r0.e(r5)
            float r3 = r0.b(r5)
            int r5 = r0.c(r5)
            r4.<init>()
            r4.f3712a = r1
            r4.f3713b = r2
            r4.f3714c = r3
            r4.f3715d = r5
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BackEventCompat{touchX="
            r0.<init>(r1)
            float r1 = r3.f3712a
            r0.append(r1)
            java.lang.String r1 = ", touchY="
            r0.append(r1)
            float r1 = r3.f3713b
            r0.append(r1)
            java.lang.String r1 = ", progress="
            r0.append(r1)
            float r1 = r3.f3714c
            r0.append(r1)
            java.lang.String r1 = ", swipeEdge="
            r0.append(r1)
            int r1 = r3.f3715d
            r2 = 125(0x7d, float:1.75E-43)
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
