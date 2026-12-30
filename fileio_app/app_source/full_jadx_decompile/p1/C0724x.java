package p1;
/* renamed from: p1.x  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0724x extends p1.AbstractC0691A {
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof p1.C0724x
            if (r1 != 0) goto La
            r3 = 0
            return r3
        La:
            p1.x r3 = (p1.C0724x) r3
            r3.getClass()
            return r0
    }

    public final int hashCode() {
            r1 = this;
            r0 = -2013726512(0xffffffff87f8f8d0, float:-3.7461132E-34)
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = "Offline(reason=Internet connection required.\nConnect and try again.)"
            return r0
    }
}
