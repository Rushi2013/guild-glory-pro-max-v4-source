package k1;
/* renamed from: k1.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0411e {

    /* renamed from: a  reason: collision with root package name */
    public final i.C0366f f4501a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4502b;

    /* renamed from: c  reason: collision with root package name */
    public android.os.Bundle f4503c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4504d;

    /* renamed from: e  reason: collision with root package name */
    public k1.C0407a f4505e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4506f;

    public C0411e() {
            r1 = this;
            r1.<init>()
            i.f r0 = new i.f
            r0.<init>()
            r1.f4501a = r0
            r0 = 1
            r1.f4506f = r0
            return
    }

    public final android.os.Bundle a(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = "key"
            D1.i.e(r4, r0)
            boolean r0 = r3.f4504d
            if (r0 == 0) goto L28
            android.os.Bundle r0 = r3.f4503c
            r1 = 0
            if (r0 == 0) goto L27
            android.os.Bundle r0 = r0.getBundle(r4)
            android.os.Bundle r2 = r3.f4503c
            if (r2 == 0) goto L19
            r2.remove(r4)
        L19:
            android.os.Bundle r4 = r3.f4503c
            if (r4 == 0) goto L24
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L24
            goto L26
        L24:
            r3.f4503c = r1
        L26:
            return r0
        L27:
            return r1
        L28:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "You can consumeRestoredStateForKey only after super.onCreate of corresponding component"
            r4.<init>(r0)
            throw r4
    }

    public final k1.InterfaceC0410d b() {
            r4 = this;
            i.f r0 = r4.f4501a
            java.util.Iterator r0 = r0.iterator()
        L6:
            r1 = r0
            i.b r1 = (i.C0362b) r1
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2f
            java.lang.Object r1 = r1.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.String r2 = "components"
            D1.i.d(r1, r2)
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            k1.d r1 = (k1.InterfaceC0410d) r1
            java.lang.String r3 = "androidx.lifecycle.internal.SavedStateHandlesProvider"
            boolean r2 = D1.i.a(r2, r3)
            if (r2 == 0) goto L6
            goto L30
        L2f:
            r1 = 0
        L30:
            return r1
    }

    public final void c(java.lang.String r3, k1.InterfaceC0410d r4) {
            r2 = this;
            java.lang.String r0 = "provider"
            D1.i.e(r4, r0)
            i.f r0 = r2.f4501a
            i.c r1 = r0.a(r3)
            if (r1 == 0) goto L10
            java.lang.Object r3 = r1.f4182e
            goto L2b
        L10:
            i.c r1 = new i.c
            r1.<init>(r3, r4)
            int r3 = r0.f4191g
            int r3 = r3 + 1
            r0.f4191g = r3
            i.c r3 = r0.f4189e
            if (r3 != 0) goto L24
            r0.f4188d = r1
            r0.f4189e = r1
            goto L2a
        L24:
            r3.f4183f = r1
            r1.f4184g = r3
            r0.f4189e = r1
        L2a:
            r3 = 0
        L2b:
            k1.d r3 = (k1.InterfaceC0410d) r3
            if (r3 != 0) goto L30
            return
        L30:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "SavedStateProvider with the given key is already registered"
            r3.<init>(r4)
            throw r3
    }

    public final void d() {
            r5 = this;
            java.lang.Class<androidx.lifecycle.k> r0 = androidx.lifecycle.C0251k.class
            boolean r1 = r5.f4506f
            if (r1 == 0) goto L41
            k1.a r1 = r5.f4505e
            if (r1 != 0) goto Lf
            k1.a r1 = new k1.a
            r1.<init>(r5)
        Lf:
            r5.f4505e = r1
            r1 = 0
            r0.getDeclaredConstructor(r1)     // Catch: java.lang.NoSuchMethodException -> L23
            k1.a r1 = r5.f4505e
            if (r1 == 0) goto L22
            java.lang.String r0 = r0.getName()
            java.util.LinkedHashSet r1 = r1.f4498a
            r1.add(r0)
        L22:
            return
        L23:
            r1 = move-exception
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Class "
            r3.<init>(r4)
            java.lang.String r0 = r0.getSimpleName()
            r3.append(r0)
            java.lang.String r0 = " must have default constructor in order to be automatically recreated"
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0, r1)
            throw r2
        L41:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Can not perform this action after onSaveInstanceState"
            r0.<init>(r1)
            throw r0
    }
}
