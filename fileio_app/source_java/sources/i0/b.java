package i0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final android.view.KeyEvent f4206a;

    public /* synthetic */ b(android.view.KeyEvent r1) {
            r0 = this;
            r0.<init>()
            r0.f4206a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof i0.b
            r1 = 0
            if (r0 != 0) goto L6
            goto L14
        L6:
            i0.b r3 = (i0.b) r3
            android.view.KeyEvent r3 = r3.f4206a
            android.view.KeyEvent r0 = r2.f4206a
            boolean r3 = D1.i.a(r0, r3)
            if (r3 != 0) goto L13
            goto L14
        L13:
            r1 = 1
        L14:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            android.view.KeyEvent r0 = r1.f4206a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "KeyEvent(nativeKeyEvent="
            r0.<init>(r1)
            android.view.KeyEvent r1 = r2.f4206a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
