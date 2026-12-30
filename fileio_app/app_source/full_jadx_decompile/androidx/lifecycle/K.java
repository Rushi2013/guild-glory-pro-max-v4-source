package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class K implements k1.InterfaceC0410d {

    /* renamed from: a  reason: collision with root package name */
    public final k1.C0411e f3631a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3632b;

    /* renamed from: c  reason: collision with root package name */
    public android.os.Bundle f3633c;

    /* renamed from: d  reason: collision with root package name */
    public final r1.C0869k f3634d;

    public K(k1.C0411e r2, b.p r3) {
            r1 = this;
            java.lang.String r0 = "savedStateRegistry"
            D1.i.e(r2, r0)
            r1.<init>()
            r1.f3631a = r2
            A.K r2 = new A.K
            r0 = 13
            r2.<init>(r0, r3)
            r1.k r2 = Y.h.z(r2)
            r1.f3634d = r2
            return
    }

    @Override // k1.InterfaceC0410d
    public final android.os.Bundle a() {
            r5 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            android.os.Bundle r1 = r5.f3633c
            if (r1 == 0) goto Lc
            r0.putAll(r1)
        Lc:
            r1.k r1 = r5.f3634d
            java.lang.Object r1 = r1.getValue()
            androidx.lifecycle.L r1 = (androidx.lifecycle.L) r1
            java.util.LinkedHashMap r1 = r1.f3635b
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L1e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L48
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            androidx.lifecycle.G r2 = (androidx.lifecycle.G) r2
            k1.d r2 = r2.f3623e
            android.os.Bundle r2 = r2.a()
            android.os.Bundle r4 = android.os.Bundle.EMPTY
            boolean r4 = D1.i.a(r2, r4)
            if (r4 != 0) goto L1e
            r0.putBundle(r3, r2)
            goto L1e
        L48:
            r1 = 0
            r5.f3632b = r1
            return r0
    }

    public final void b() {
            r3 = this;
            boolean r0 = r3.f3632b
            if (r0 != 0) goto L2a
            k1.e r0 = r3.f3631a
            java.lang.String r1 = "androidx.lifecycle.internal.SavedStateHandlesProvider"
            android.os.Bundle r0 = r0.a(r1)
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            android.os.Bundle r2 = r3.f3633c
            if (r2 == 0) goto L18
            r1.putAll(r2)
        L18:
            if (r0 == 0) goto L1d
            r1.putAll(r0)
        L1d:
            r3.f3633c = r1
            r0 = 1
            r3.f3632b = r0
            r1.k r0 = r3.f3634d
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.L r0 = (androidx.lifecycle.L) r0
        L2a:
            return
    }
}
