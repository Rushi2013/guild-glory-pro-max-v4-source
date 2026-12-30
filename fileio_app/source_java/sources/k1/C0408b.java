package k1;
/* renamed from: k1.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0408b implements androidx.lifecycle.InterfaceC0258s {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f4499d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Object f4500e;

    public /* synthetic */ C0408b(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f4499d = r1
            r0.f4500e = r2
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.InterfaceC0258s
    public final void b(androidx.lifecycle.InterfaceC0260u r6, androidx.lifecycle.EnumC0254n r7) {
            r5 = this;
            int r0 = r5.f4499d
            switch(r0) {
                case 0: goto L57;
                case 1: goto L3f;
                case 2: goto L14;
                default: goto L5;
            }
        L5:
            java.lang.Object r6 = r5.f4500e
            com.guild.glory.updated.dbs3.MainActivity r6 = (com.guild.glory.updated.dbs3.MainActivity) r6
            b.p.access$ensureViewModelStore(r6)
            androidx.lifecycle.p r6 = r6.getLifecycle()
            r6.b(r5)
            return
        L14:
            androidx.lifecycle.n r0 = androidx.lifecycle.EnumC0254n.ON_CREATE
            if (r7 != r0) goto L27
            androidx.lifecycle.p r6 = r6.getLifecycle()
            r6.b(r5)
            java.lang.Object r6 = r5.f4500e
            androidx.lifecycle.K r6 = (androidx.lifecycle.K) r6
            r6.b()
            return
        L27:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Next event must be ON_CREATE, it was "
            r6.<init>(r0)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        L3f:
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.lang.Object r6 = r5.f4500e
            androidx.lifecycle.i[] r6 = (androidx.lifecycle.InterfaceC0249i[]) r6
            int r7 = r6.length
            r0 = 0
            r1 = 0
            if (r7 > 0) goto L54
            int r7 = r6.length
            if (r7 > 0) goto L51
            return
        L51:
            r6 = r6[r1]
            throw r0
        L54:
            r6 = r6[r1]
            throw r0
        L57:
            androidx.lifecycle.n r0 = androidx.lifecycle.EnumC0254n.ON_CREATE
            if (r7 != r0) goto L16b
            androidx.lifecycle.p r6 = r6.getLifecycle()
            r6.b(r5)
            java.lang.Object r6 = r5.f4500e
            k1.e r7 = r6.getSavedStateRegistry()
            java.lang.String r0 = "androidx.savedstate.Restarter"
            android.os.Bundle r7 = r7.a(r0)
            if (r7 != 0) goto L72
            goto L162
        L72:
            java.lang.String r0 = "classes_to_restore"
            java.util.ArrayList r7 = r7.getStringArrayList(r0)
            if (r7 == 0) goto L163
            java.util.Iterator r7 = r7.iterator()
        L7e:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L162
            java.lang.Object r0 = r7.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "Class "
            java.lang.Class<k1.b> r2 = k1.C0408b.class
            java.lang.ClassLoader r2 = r2.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L14a
            r3 = 0
            java.lang.Class r2 = java.lang.Class.forName(r0, r3, r2)     // Catch: java.lang.ClassNotFoundException -> L14a
            java.lang.Class<k1.c> r3 = k1.InterfaceC0409c.class
            java.lang.Class r2 = r2.asSubclass(r3)     // Catch: java.lang.ClassNotFoundException -> L14a
            java.lang.String r3 = "{\n                Class.…class.java)\n            }"
            D1.i.d(r2, r3)     // Catch: java.lang.ClassNotFoundException -> L14a
            r3 = 0
            java.lang.reflect.Constructor r1 = r2.getDeclaredConstructor(r3)     // Catch: java.lang.NoSuchMethodException -> L12e
            r2 = 1
            r1.setAccessible(r2)
            java.lang.Object r1 = r1.newInstance(r3)     // Catch: java.lang.Exception -> L119
            java.lang.String r2 = "{\n                constr…wInstance()\n            }"
            D1.i.d(r1, r2)     // Catch: java.lang.Exception -> L119
            k1.c r1 = (k1.InterfaceC0409c) r1     // Catch: java.lang.Exception -> L119
            boolean r0 = r6 instanceof androidx.lifecycle.U
            if (r0 == 0) goto L111
            r0 = r6
            androidx.lifecycle.U r0 = (androidx.lifecycle.U) r0
            androidx.lifecycle.T r0 = r0.getViewModelStore()
            k1.e r1 = r6.getSavedStateRegistry()
            r0.getClass()
            java.util.HashSet r2 = new java.util.HashSet
            java.util.LinkedHashMap r0 = r0.f3648a
            java.util.Set r3 = r0.keySet()
            java.util.Collection r3 = (java.util.Collection) r3
            r2.<init>(r3)
            java.util.Iterator r2 = r2.iterator()
        Ld9:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Lfb
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "key"
            D1.i.e(r3, r4)
            java.lang.Object r3 = r0.get(r3)
            androidx.lifecycle.O r3 = (androidx.lifecycle.O) r3
            D1.i.b(r3)
            androidx.lifecycle.p r4 = r6.getLifecycle()
            androidx.lifecycle.J.a(r3, r1, r4)
            goto Ld9
        Lfb:
            java.util.HashSet r2 = new java.util.HashSet
            java.util.Set r0 = r0.keySet()
            java.util.Collection r0 = (java.util.Collection) r0
            r2.<init>(r0)
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L7e
            r1.d()
            goto L7e
        L111:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner"
            r6.<init>(r7)
            throw r6
        L119:
            r6 = move-exception
            java.lang.RuntimeException r7 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to instantiate "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r7.<init>(r0, r6)
            throw r7
        L12e:
            r6 = move-exception
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            java.lang.String r1 = r2.getSimpleName()
            r0.append(r1)
            java.lang.String r1 = " must have default constructor in order to be automatically recreated"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r6)
            throw r7
        L14a:
            r6 = move-exception
            java.lang.RuntimeException r7 = new java.lang.RuntimeException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            r2.append(r0)
            java.lang.String r0 = " wasn't found"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r7.<init>(r0, r6)
            throw r7
        L162:
            return
        L163:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\""
            r6.<init>(r7)
            throw r6
        L16b:
            java.lang.AssertionError r6 = new java.lang.AssertionError
            java.lang.String r7 = "Next event must be ON_CREATE"
            r6.<init>(r7)
            throw r6
    }
}
