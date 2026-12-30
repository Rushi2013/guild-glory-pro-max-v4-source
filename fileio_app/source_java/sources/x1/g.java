package x1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class g extends x1.a {
    public g(v1.d r2) {
            r1 = this;
            r1.<init>(r2)
            if (r2 == 0) goto L16
            v1.i r2 = r2.l()
            v1.j r0 = v1.j.f7354d
            if (r2 != r0) goto Le
            goto L16
        Le:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Coroutines with restricted suspension must have EmptyCoroutineContext"
            r2.<init>(r0)
            throw r2
        L16:
            return
    }

    @Override // v1.d
    public final v1.i l() {
            r1 = this;
            v1.j r0 = v1.j.f7354d
            return r0
    }
}
