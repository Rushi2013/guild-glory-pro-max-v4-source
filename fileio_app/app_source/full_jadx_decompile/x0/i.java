package x0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i implements java.lang.Iterable, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final java.util.LinkedHashMap f7825d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f7826e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f7827f;

    public i() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f7825d = r0
            return
    }

    public final boolean a(x0.s r2) {
            r1 = this;
            java.util.LinkedHashMap r0 = r1.f7825d
            boolean r2 = r0.containsKey(r2)
            return r2
    }

    public final java.lang.Object b(x0.s r4) {
            r3 = this;
            java.util.LinkedHashMap r0 = r3.f7825d
            java.lang.Object r0 = r0.get(r4)
            if (r0 == 0) goto L9
            return r0
        L9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Key not present: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = " - consider getOrElse or getOrNull"
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
    }

    public final void c(x0.s r5, java.lang.Object r6) {
            r4 = this;
            boolean r0 = r6 instanceof x0.C0972a
            java.util.LinkedHashMap r1 = r4.f7825d
            if (r0 == 0) goto L2e
            boolean r0 = r1.containsKey(r5)
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r1.get(r5)
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"
            D1.i.c(r0, r2)
            x0.a r0 = (x0.C0972a) r0
            x0.a r2 = new x0.a
            x0.a r6 = (x0.C0972a) r6
            java.lang.String r3 = r6.f7785a
            if (r3 != 0) goto L21
            java.lang.String r3 = r0.f7785a
        L21:
            r1.c r6 = r6.f7786b
            if (r6 != 0) goto L27
            r1.c r6 = r0.f7786b
        L27:
            r2.<init>(r3, r6)
            r1.put(r5, r2)
            goto L31
        L2e:
            r1.put(r5, r6)
        L31:
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof x0.i
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.util.LinkedHashMap r1 = r4.f7825d
            x0.i r5 = (x0.i) r5
            java.util.LinkedHashMap r3 = r5.f7825d
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.f7826e
            boolean r3 = r5.f7826e
            if (r1 == r3) goto L1e
            return r2
        L1e:
            boolean r1 = r4.f7827f
            boolean r5 = r5.f7827f
            if (r1 == r5) goto L25
            return r2
        L25:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.util.LinkedHashMap r0 = r3.f7825d
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f7826e
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            boolean r1 = r3.f7827f
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator iterator() {
            r1 = this;
            java.util.LinkedHashMap r0 = r1.f7825d
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            boolean r1 = r6.f7826e
            java.lang.String r2 = ", "
            if (r1 == 0) goto L12
            java.lang.String r1 = "mergeDescendants=true"
            r0.append(r1)
            r1 = r2
            goto L14
        L12:
            java.lang.String r1 = ""
        L14:
            boolean r3 = r6.f7827f
            if (r3 == 0) goto L21
            r0.append(r1)
            java.lang.String r1 = "isClearingSemantics=true"
            r0.append(r1)
            r1 = r2
        L21:
            java.util.LinkedHashMap r3 = r6.f7825d
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L2b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L53
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            x0.s r5 = (x0.s) r5
            java.lang.Object r4 = r4.getValue()
            r0.append(r1)
            java.lang.String r1 = r5.f7887a
            r0.append(r1)
            java.lang.String r1 = " : "
            r0.append(r1)
            r0.append(r4)
            r1 = r2
            goto L2b
        L53:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r0.Q.p(r6)
            r1.append(r2)
            java.lang.String r2 = "{ "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = " }"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
    }
}
