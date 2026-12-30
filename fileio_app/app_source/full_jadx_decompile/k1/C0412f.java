package k1;
/* renamed from: k1.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0412f {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.Object f4507a;

    /* renamed from: b  reason: collision with root package name */
    public final k1.C0411e f4508b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4509c;

    public C0412f(k1.InterfaceC0413g r1) {
            r0 = this;
            r0.<init>()
            r0.f4507a = r1
            k1.e r1 = new k1.e
            r1.<init>()
            r0.f4508b = r1
            return
    }

    public final void a() {
            r4 = this;
            java.lang.Object r0 = r4.f4507a
            androidx.lifecycle.p r1 = r0.getLifecycle()
            r2 = r1
            androidx.lifecycle.w r2 = (androidx.lifecycle.w) r2
            androidx.lifecycle.o r2 = r2.f3678c
            androidx.lifecycle.o r3 = androidx.lifecycle.EnumC0255o.f3668e
            if (r2 != r3) goto L38
            k1.b r2 = new k1.b
            r3 = 0
            r2.<init>(r3, r0)
            r1.a(r2)
            k1.e r0 = r4.f4508b
            r0.getClass()
            boolean r2 = r0.f4502b
            if (r2 != 0) goto L30
            Y0.f r2 = new Y0.f
            r3 = 1
            r2.<init>(r3, r0)
            r1.a(r2)
            r1 = 1
            r0.f4502b = r1
            r4.f4509c = r1
            return
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "SavedStateRegistry was already attached."
            r0.<init>(r1)
            throw r0
        L38:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Restarter must be created only during owner's initialization stage"
            r0.<init>(r1)
            throw r0
    }

    public final void b(android.os.Bundle r4) {
            r3 = this;
            boolean r0 = r3.f4509c
            if (r0 != 0) goto L7
            r3.a()
        L7:
            java.lang.Object r0 = r3.f4507a
            androidx.lifecycle.p r0 = r0.getLifecycle()
            androidx.lifecycle.w r0 = (androidx.lifecycle.w) r0
            androidx.lifecycle.o r1 = r0.f3678c
            androidx.lifecycle.o r2 = androidx.lifecycle.EnumC0255o.f3670g
            int r1 = r1.compareTo(r2)
            if (r1 >= 0) goto L43
            k1.e r0 = r3.f4508b
            boolean r1 = r0.f4502b
            if (r1 == 0) goto L3b
            boolean r1 = r0.f4504d
            if (r1 != 0) goto L33
            if (r4 == 0) goto L2c
            java.lang.String r1 = "androidx.lifecycle.BundlableSavedStateRegistry.key"
            android.os.Bundle r4 = r4.getBundle(r1)
            goto L2d
        L2c:
            r4 = 0
        L2d:
            r0.f4503c = r4
            r4 = 1
            r0.f4504d = r4
            return
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "SavedStateRegistry was already restored."
            r4.<init>(r0)
            throw r4
        L3b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "You must call performAttach() before calling performRestore(Bundle)."
            r4.<init>(r0)
            throw r4
        L43:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r1 = "performRestore cannot be called when owner is "
            r4.<init>(r1)
            androidx.lifecycle.o r0 = r0.f3678c
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    public final void c(android.os.Bundle r5) {
            r4 = this;
            java.lang.String r0 = "outBundle"
            D1.i.e(r5, r0)
            k1.e r0 = r4.f4508b
            r0.getClass()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            android.os.Bundle r2 = r0.f4503c
            if (r2 == 0) goto L16
            r1.putAll(r2)
        L16:
            i.f r0 = r0.f4501a
            r0.getClass()
            i.d r2 = new i.d
            r2.<init>(r0)
            java.util.WeakHashMap r0 = r0.f4190f
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r0.put(r2, r3)
        L27:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r3 = r0.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r0 = r0.getValue()
            k1.d r0 = (k1.InterfaceC0410d) r0
            android.os.Bundle r0 = r0.a()
            r1.putBundle(r3, r0)
            goto L27
        L47:
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L52
            java.lang.String r0 = "androidx.lifecycle.BundlableSavedStateRegistry.key"
            r5.putBundle(r0, r1)
        L52:
            return
    }
}
