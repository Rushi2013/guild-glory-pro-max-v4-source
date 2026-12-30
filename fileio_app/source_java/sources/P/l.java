package P;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class l implements P.k {

    /* renamed from: a  reason: collision with root package name */
    public final D1.j f2461a;

    /* renamed from: b  reason: collision with root package name */
    public final java.util.LinkedHashMap f2462b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.LinkedHashMap f2463c;

    public l(java.util.Map r1, kotlin.jvm.functions.Function1 r2) {
            r0 = this;
            r0.<init>()
            D1.j r2 = (D1.j) r2
            r0.f2461a = r2
            if (r1 == 0) goto Lf
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>(r1)
            goto L14
        Lf:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
        L14:
            r0.f2462b = r2
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f2463c = r1
            return
    }

    public final java.util.Map a() {
            r9 = this;
            java.lang.String r0 = "<this>"
            java.util.LinkedHashMap r1 = r9.f2462b
            D1.i.e(r1, r0)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>(r1)
            java.util.LinkedHashMap r1 = r9.f2463c
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L16:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L99
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            int r4 = r2.size()
            r5 = 1
            r6 = 0
            if (r4 != r5) goto L62
            java.lang.Object r2 = r2.get(r6)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            java.lang.Object r2 = r2.invoke()
            if (r2 == 0) goto L16
            boolean r4 = r9.b(r2)
            if (r4 == 0) goto L54
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.util.ArrayList r2 = s1.m.F(r2)
            r0.put(r3, r2)
            goto L16
        L54:
            java.lang.String r0 = i0.c.s(r2)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L62:
            int r4 = r2.size()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r4)
        L6b:
            if (r6 >= r4) goto L94
            java.lang.Object r7 = r2.get(r6)
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            java.lang.Object r7 = r7.invoke()
            if (r7 == 0) goto L8e
            boolean r8 = r9.b(r7)
            if (r8 == 0) goto L80
            goto L8e
        L80:
            java.lang.String r0 = i0.c.s(r7)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L8e:
            r5.add(r7)
            int r6 = r6 + 1
            goto L6b
        L94:
            r0.put(r3, r5)
            goto L16
        L99:
            return r0
    }

    @Override // P.k
    public final boolean b(java.lang.Object r2) {
            r1 = this;
            D1.j r0 = r1.f2461a
            java.lang.Object r2 = r0.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            return r2
    }

    @Override // P.k
    public final F0.n c(java.lang.String r4, A.K r5) {
            r3 = this;
            int r0 = r4.length()
            r1 = 0
        L5:
            if (r1 >= r0) goto L2f
            char r2 = r4.charAt(r1)
            boolean r2 = i0.c.C(r2)
            if (r2 != 0) goto L2c
            java.util.LinkedHashMap r0 = r3.f2463c
            java.lang.Object r1 = r0.get(r4)
            if (r1 != 0) goto L21
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.put(r4, r1)
        L21:
            java.util.List r1 = (java.util.List) r1
            r1.add(r5)
            F0.n r0 = new F0.n
            r0.<init>(r3, r4, r5)
            return r0
        L2c:
            int r1 = r1 + 1
            goto L5
        L2f:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Registered key is empty or blank"
            r4.<init>(r5)
            throw r4
    }

    @Override // P.k
    public final java.lang.Object d(java.lang.String r5) {
            r4 = this;
            java.util.LinkedHashMap r0 = r4.f2462b
            java.lang.Object r1 = r0.remove(r5)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L28
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L28
            int r2 = r1.size()
            r3 = 1
            if (r2 <= r3) goto L22
            int r2 = r1.size()
            java.util.List r2 = r1.subList(r3, r2)
            r0.put(r5, r2)
        L22:
            r5 = 0
            java.lang.Object r5 = r1.get(r5)
            goto L29
        L28:
            r5 = 0
        L29:
            return r5
    }
}
