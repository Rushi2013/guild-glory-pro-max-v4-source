package v1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c implements v1.i, java.io.Serializable {

    /* renamed from: d  reason: collision with root package name */
    public final v1.i f7351d;

    /* renamed from: e  reason: collision with root package name */
    public final v1.g f7352e;

    public c(v1.g r2, v1.i r3) {
            r1 = this;
            java.lang.String r0 = "left"
            D1.i.e(r3, r0)
            java.lang.String r0 = "element"
            D1.i.e(r2, r0)
            r1.<init>()
            r1.f7351d = r3
            r1.f7352e = r2
            return
    }

    @Override // v1.i
    public final v1.i d(v1.h r4) {
            r3 = this;
            java.lang.String r0 = "key"
            D1.i.e(r4, r0)
            v1.g r0 = r3.f7352e
            v1.g r1 = r0.j(r4)
            v1.i r2 = r3.f7351d
            if (r1 == 0) goto L10
            return r2
        L10:
            v1.i r4 = r2.d(r4)
            if (r4 != r2) goto L18
            r0 = r3
            goto L23
        L18:
            v1.j r1 = v1.j.f7354d
            if (r4 != r1) goto L1d
            goto L23
        L1d:
            v1.c r1 = new v1.c
            r1.<init>(r0, r4)
            r0 = r1
        L23:
            return r0
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            if (r6 == r7) goto L63
            boolean r0 = r7 instanceof v1.c
            r1 = 0
            if (r0 == 0) goto L64
            v1.c r7 = (v1.c) r7
            r7.getClass()
            r0 = 2
            r2 = r7
            r3 = r0
        Lf:
            v1.i r2 = r2.f7351d
            boolean r4 = r2 instanceof v1.c
            r5 = 0
            if (r4 == 0) goto L19
            v1.c r2 = (v1.c) r2
            goto L1a
        L19:
            r2 = r5
        L1a:
            if (r2 != 0) goto L60
            r2 = r6
        L1d:
            v1.i r2 = r2.f7351d
            boolean r4 = r2 instanceof v1.c
            if (r4 == 0) goto L26
            v1.c r2 = (v1.c) r2
            goto L27
        L26:
            r2 = r5
        L27:
            if (r2 != 0) goto L5d
            if (r3 != r0) goto L64
            r0 = r6
        L2c:
            v1.g r2 = r0.f7352e
            v1.h r3 = r2.getKey()
            v1.g r3 = r7.j(r3)
            boolean r2 = D1.i.a(r3, r2)
            if (r2 != 0) goto L3e
            r7 = r1
            goto L5a
        L3e:
            v1.i r0 = r0.f7351d
            boolean r2 = r0 instanceof v1.c
            if (r2 == 0) goto L47
            v1.c r0 = (v1.c) r0
            goto L2c
        L47:
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element"
            D1.i.c(r0, r2)
            v1.g r0 = (v1.g) r0
            v1.h r2 = r0.getKey()
            v1.g r7 = r7.j(r2)
            boolean r7 = D1.i.a(r7, r0)
        L5a:
            if (r7 == 0) goto L64
            goto L63
        L5d:
            int r0 = r0 + 1
            goto L1d
        L60:
            int r3 = r3 + 1
            goto Lf
        L63:
            r1 = 1
        L64:
            return r1
    }

    @Override // v1.i
    public final java.lang.Object g(java.lang.Object r2, kotlin.jvm.functions.Function2 r3) {
            r1 = this;
            v1.i r0 = r1.f7351d
            java.lang.Object r2 = r0.g(r2, r3)
            v1.g r0 = r1.f7352e
            java.lang.Object r2 = r3.invoke(r2, r0)
            return r2
    }

    public final int hashCode() {
            r2 = this;
            v1.i r0 = r2.f7351d
            int r0 = r0.hashCode()
            v1.g r1 = r2.f7352e
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    @Override // v1.i
    public final v1.g j(v1.h r3) {
            r2 = this;
            java.lang.String r0 = "key"
            D1.i.e(r3, r0)
            r0 = r2
        L6:
            v1.g r1 = r0.f7352e
            v1.g r1 = r1.j(r3)
            if (r1 == 0) goto Lf
            return r1
        Lf:
            v1.i r0 = r0.f7351d
            boolean r1 = r0 instanceof v1.c
            if (r1 == 0) goto L18
            v1.c r0 = (v1.c) r0
            goto L6
        L18:
            v1.g r3 = r0.j(r3)
            return r3
    }

    @Override // v1.i
    public final v1.i o(v1.i r2) {
            r1 = this;
            java.lang.String r0 = "context"
            D1.i.e(r2, r0)
            v1.j r0 = v1.j.f7354d
            if (r2 != r0) goto Lb
            r2 = r1
            goto L13
        Lb:
            v1.b r0 = v1.b.f7349g
            java.lang.Object r2 = r2.g(r1, r0)
            v1.i r2 = (v1.i) r2
        L13:
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            v1.b r1 = v1.b.f7348f
            java.lang.String r2 = ""
            java.lang.Object r1 = r3.g(r2, r1)
            java.lang.String r1 = (java.lang.String) r1
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
