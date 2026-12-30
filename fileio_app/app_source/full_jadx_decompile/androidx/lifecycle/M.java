package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class M implements androidx.lifecycle.Q {

    /* renamed from: a  reason: collision with root package name */
    public final android.app.Application f3636a;

    /* renamed from: b  reason: collision with root package name */
    public final androidx.lifecycle.P f3637b;

    /* renamed from: c  reason: collision with root package name */
    public final android.os.Bundle f3638c;

    /* renamed from: d  reason: collision with root package name */
    public final androidx.lifecycle.AbstractC0256p f3639d;

    /* renamed from: e  reason: collision with root package name */
    public final k1.C0411e f3640e;

    public M(android.app.Application r2, com.guild.glory.updated.dbs3.MainActivity r3, android.os.Bundle r4) {
            r1 = this;
            r1.<init>()
            k1.e r0 = r3.getSavedStateRegistry()
            r1.f3640e = r0
            androidx.lifecycle.p r3 = r3.getLifecycle()
            r1.f3639d = r3
            r1.f3638c = r4
            r1.f3636a = r2
            if (r2 == 0) goto L26
            androidx.lifecycle.P r3 = androidx.lifecycle.P.f3644c
            if (r3 != 0) goto L20
            androidx.lifecycle.P r3 = new androidx.lifecycle.P
            r3.<init>(r2)
            androidx.lifecycle.P.f3644c = r3
        L20:
            androidx.lifecycle.P r2 = androidx.lifecycle.P.f3644c
            D1.i.b(r2)
            goto L2c
        L26:
            androidx.lifecycle.P r2 = new androidx.lifecycle.P
            r3 = 0
            r2.<init>(r3)
        L2c:
            r1.f3637b = r2
            return
    }

    @Override // androidx.lifecycle.Q
    public final androidx.lifecycle.O b(java.lang.Class r2) {
            r1 = this;
            java.lang.String r0 = r2.getCanonicalName()
            if (r0 == 0) goto Lb
            androidx.lifecycle.O r2 = r1.d(r0, r2)
            return r2
        Lb:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
            r2.<init>(r0)
            throw r2
    }

    @Override // androidx.lifecycle.Q
    public final androidx.lifecycle.O c(java.lang.Class r4, g1.C0354c r5) {
            r3 = this;
            i1.d r0 = i1.C0371d.f4221a
            java.util.LinkedHashMap r1 = r5.f4169a
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L73
            E0.a r2 = androidx.lifecycle.J.f3627a
            java.lang.Object r2 = r1.get(r2)
            if (r2 == 0) goto L62
            E0.a r2 = androidx.lifecycle.J.f3628b
            java.lang.Object r2 = r1.get(r2)
            if (r2 == 0) goto L62
            E0.a r0 = androidx.lifecycle.P.f3645d
            java.lang.Object r0 = r1.get(r0)
            android.app.Application r0 = (android.app.Application) r0
            java.lang.Class<androidx.lifecycle.a> r1 = androidx.lifecycle.AbstractC0241a.class
            boolean r1 = r1.isAssignableFrom(r4)
            if (r1 == 0) goto L35
            if (r0 == 0) goto L35
            java.util.List r2 = androidx.lifecycle.N.f3641a
            java.lang.reflect.Constructor r2 = androidx.lifecycle.N.a(r4, r2)
            goto L3b
        L35:
            java.util.List r2 = androidx.lifecycle.N.f3642b
            java.lang.reflect.Constructor r2 = androidx.lifecycle.N.a(r4, r2)
        L3b:
            if (r2 != 0) goto L44
            androidx.lifecycle.P r0 = r3.f3637b
            androidx.lifecycle.O r4 = r0.c(r4, r5)
            return r4
        L44:
            if (r1 == 0) goto L55
            if (r0 == 0) goto L55
            androidx.lifecycle.G r5 = androidx.lifecycle.J.c(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r0, r5}
            androidx.lifecycle.O r4 = androidx.lifecycle.N.b(r4, r2, r5)
            goto L6a
        L55:
            androidx.lifecycle.G r5 = androidx.lifecycle.J.c(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            androidx.lifecycle.O r4 = androidx.lifecycle.N.b(r4, r2, r5)
            goto L6a
        L62:
            androidx.lifecycle.p r5 = r3.f3639d
            if (r5 == 0) goto L6b
            androidx.lifecycle.O r4 = r3.d(r0, r4)
        L6a:
            return r4
        L6b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel."
            r4.<init>(r5)
            throw r4
        L73:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "VIEW_MODEL_KEY must always be provided by ViewModelProvider"
            r4.<init>(r5)
            throw r4
    }

    public final androidx.lifecycle.O d(java.lang.String r9, java.lang.Class r10) {
            r8 = this;
            androidx.lifecycle.p r0 = r8.f3639d
            if (r0 == 0) goto L8f
            java.lang.Class<androidx.lifecycle.a> r1 = androidx.lifecycle.AbstractC0241a.class
            boolean r1 = r1.isAssignableFrom(r10)
            android.app.Application r2 = r8.f3636a
            if (r1 == 0) goto L17
            if (r2 == 0) goto L17
            java.util.List r3 = androidx.lifecycle.N.f3641a
            java.lang.reflect.Constructor r3 = androidx.lifecycle.N.a(r10, r3)
            goto L1d
        L17:
            java.util.List r3 = androidx.lifecycle.N.f3642b
            java.lang.reflect.Constructor r3 = androidx.lifecycle.N.a(r10, r3)
        L1d:
            if (r3 != 0) goto L3d
            if (r2 == 0) goto L28
            androidx.lifecycle.P r9 = r8.f3637b
            androidx.lifecycle.O r9 = r9.b(r10)
            goto L3c
        L28:
            androidx.lifecycle.S r9 = androidx.lifecycle.S.f3647a
            if (r9 != 0) goto L33
            androidx.lifecycle.S r9 = new androidx.lifecycle.S
            r9.<init>()
            androidx.lifecycle.S.f3647a = r9
        L33:
            androidx.lifecycle.S r9 = androidx.lifecycle.S.f3647a
            D1.i.b(r9)
            androidx.lifecycle.O r9 = Y.f.p(r10)
        L3c:
            return r9
        L3d:
            k1.e r4 = r8.f3640e
            D1.i.b(r4)
            android.os.Bundle r5 = r4.a(r9)
            java.lang.Class[] r6 = androidx.lifecycle.G.f3618f
            android.os.Bundle r6 = r8.f3638c
            androidx.lifecycle.G r5 = androidx.lifecycle.J.b(r5, r6)
            androidx.lifecycle.H r6 = new androidx.lifecycle.H
            r6.<init>(r9, r5)
            r6.e(r0, r4)
            r9 = r0
            androidx.lifecycle.w r9 = (androidx.lifecycle.w) r9
            androidx.lifecycle.o r9 = r9.f3678c
            androidx.lifecycle.o r7 = androidx.lifecycle.EnumC0255o.f3668e
            if (r9 == r7) goto L71
            androidx.lifecycle.o r7 = androidx.lifecycle.EnumC0255o.f3670g
            int r9 = r9.compareTo(r7)
            if (r9 < 0) goto L68
            goto L71
        L68:
            androidx.lifecycle.g r9 = new androidx.lifecycle.g
            r9.<init>(r0, r4)
            r0.a(r9)
            goto L74
        L71:
            r4.d()
        L74:
            if (r1 == 0) goto L81
            if (r2 == 0) goto L81
            java.lang.Object[] r9 = new java.lang.Object[]{r2, r5}
            androidx.lifecycle.O r9 = androidx.lifecycle.N.b(r10, r3, r9)
            goto L89
        L81:
            java.lang.Object[] r9 = new java.lang.Object[]{r5}
            androidx.lifecycle.O r9 = androidx.lifecycle.N.b(r10, r3, r9)
        L89:
            java.lang.String r10 = "androidx.lifecycle.savedstate.vm.tag"
            r9.a(r10, r6)
            return r9
        L8f:
            java.lang.UnsupportedOperationException r9 = new java.lang.UnsupportedOperationException
            java.lang.String r10 = "SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras)."
            r9.<init>(r10)
            throw r9
    }
}
