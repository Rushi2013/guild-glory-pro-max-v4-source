package k0;
/* renamed from: k0.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0393a implements k0.o {

    /* renamed from: b  reason: collision with root package name */
    public final int f4420b;

    public C0393a(int r1) {
            r0 = this;
            r0.<init>()
            r0.f4420b = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            if (r4 == 0) goto Lb
            java.lang.Class r1 = r4.getClass()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            java.lang.Class<k0.a> r2 = k0.C0393a.class
            boolean r1 = r2.equals(r1)
            r2 = 0
            if (r1 != 0) goto L16
            return r2
        L16:
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType"
            D1.i.c(r4, r1)
            k0.a r4 = (k0.C0393a) r4
            int r1 = r3.f4420b
            int r4 = r4.f4420b
            if (r1 == r4) goto L24
            return r2
        L24:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f4420b
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AndroidPointerIcon(type="
            r0.<init>(r1)
            int r1 = r3.f4420b
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
