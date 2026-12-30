package e;
/* renamed from: e.k  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0316k {

    /* renamed from: a  reason: collision with root package name */
    public final java.util.LinkedHashMap f3990a;

    /* renamed from: b  reason: collision with root package name */
    public final java.util.LinkedHashMap f3991b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.LinkedHashMap f3992c;

    /* renamed from: d  reason: collision with root package name */
    public final java.util.ArrayList f3993d;

    /* renamed from: e  reason: collision with root package name */
    public final transient java.util.LinkedHashMap f3994e;

    /* renamed from: f  reason: collision with root package name */
    public final java.util.LinkedHashMap f3995f;

    /* renamed from: g  reason: collision with root package name */
    public final android.os.Bundle f3996g;

    public AbstractC0316k() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f3990a = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f3991b = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f3992c = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f3993d = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f3994e = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f3995f = r0
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1.f3996g = r0
            return
    }

    public final boolean a(int r4, int r5, android.content.Intent r6) {
            r3 = this;
            java.util.LinkedHashMap r0 = r3.f3990a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r4 = r0.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L10
            r4 = 0
            return r4
        L10:
            java.util.LinkedHashMap r0 = r3.f3994e
            java.lang.Object r0 = r0.get(r4)
            e.f r0 = (e.C0311f) r0
            if (r0 == 0) goto L1d
            e.c r1 = r0.f3982a
            goto L1e
        L1d:
            r1 = 0
        L1e:
            if (r1 == 0) goto L39
            java.util.ArrayList r1 = r3.f3993d
            boolean r2 = r1.contains(r4)
            if (r2 == 0) goto L39
            e.c r2 = r0.f3982a
            f.a r0 = r0.f3983b
            java.lang.Object r5 = r0.c(r6, r5)
            Q.h r2 = (Q.h) r2
            r2.b(r5)
            r1.remove(r4)
            goto L48
        L39:
            java.util.LinkedHashMap r0 = r3.f3995f
            r0.remove(r4)
            e.b r0 = new e.b
            r0.<init>(r6, r5)
            android.os.Bundle r5 = r3.f3996g
            r5.putParcelable(r4, r0)
        L48:
            r4 = 1
            return r4
    }

    public abstract void b(int r1, f.AbstractC0318a r2, java.lang.Object r3);

    public final void c(java.lang.String r7) {
            r6 = this;
            java.util.LinkedHashMap r0 = r6.f3991b
            java.lang.Object r1 = r0.get(r7)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto Lb
            return
        Lb:
            e.h r1 = e.C0313h.f3986e
            B1.i r2 = new B1.i
            K1.k r3 = new K1.k
            r4 = 1
            r5 = 1
            r3.<init>(r4, r5)
            r2.<init>(r1, r3)
            K1.a r1 = new K1.a
            r1.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L22:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L51
            java.lang.Object r2 = r1.next()
            java.lang.Number r2 = (java.lang.Number) r2
            int r3 = r2.intValue()
            java.util.LinkedHashMap r4 = r6.f3990a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r3 = r4.containsKey(r3)
            if (r3 != 0) goto L22
            int r1 = r2.intValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r4.put(r2, r7)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.put(r7, r1)
            return
        L51:
            java.util.NoSuchElementException r7 = new java.util.NoSuchElementException
            java.lang.String r0 = "Sequence contains no element matching the predicate."
            r7.<init>(r0)
            throw r7
    }

    public final void d(java.lang.String r7) {
            r6 = this;
            java.lang.String r0 = "key"
            D1.i.e(r7, r0)
            java.util.ArrayList r0 = r6.f3993d
            boolean r0 = r0.contains(r7)
            if (r0 != 0) goto L1c
            java.util.LinkedHashMap r0 = r6.f3991b
            java.lang.Object r0 = r0.remove(r7)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L1c
            java.util.LinkedHashMap r1 = r6.f3990a
            r1.remove(r0)
        L1c:
            java.util.LinkedHashMap r0 = r6.f3994e
            r0.remove(r7)
            java.util.LinkedHashMap r0 = r6.f3995f
            boolean r1 = r0.containsKey(r7)
            java.lang.String r2 = ": "
            java.lang.String r3 = "Dropping pending result for request "
            java.lang.String r4 = "ActivityResultRegistry"
            if (r1 == 0) goto L4b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r7)
            r1.append(r2)
            java.lang.Object r5 = r0.get(r7)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            android.util.Log.w(r4, r1)
            r0.remove(r7)
        L4b:
            android.os.Bundle r0 = r6.f3996g
            boolean r1 = r0.containsKey(r7)
            if (r1 == 0) goto L71
            java.lang.Object r1 = i0.c.v(r7, r0)
            e.b r1 = (e.C0307b) r1
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r3)
            r5.append(r7)
            r5.append(r2)
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            android.util.Log.w(r4, r1)
            r0.remove(r7)
        L71:
            java.util.LinkedHashMap r0 = r6.f3992c
            java.lang.Object r1 = r0.get(r7)
            e.g r1 = (e.C0312g) r1
            if (r1 == 0) goto L99
            java.util.ArrayList r2 = r1.f3985b
            java.util.Iterator r3 = r2.iterator()
        L81:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L93
            java.lang.Object r4 = r3.next()
            androidx.lifecycle.s r4 = (androidx.lifecycle.InterfaceC0258s) r4
            androidx.lifecycle.p r5 = r1.f3984a
            r5.b(r4)
            goto L81
        L93:
            r2.clear()
            r0.remove(r7)
        L99:
            return
    }
}
