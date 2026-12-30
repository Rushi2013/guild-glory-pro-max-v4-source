package androidx.lifecycle;
/* renamed from: androidx.lifecycle.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0244d {

    /* renamed from: c  reason: collision with root package name */
    public static final androidx.lifecycle.C0244d f3659c = null;

    /* renamed from: a  reason: collision with root package name */
    public final java.util.HashMap f3660a;

    /* renamed from: b  reason: collision with root package name */
    public final java.util.HashMap f3661b;

    static {
            androidx.lifecycle.d r0 = new androidx.lifecycle.d
            r0.<init>()
            androidx.lifecycle.C0244d.f3659c = r0
            return
    }

    public C0244d() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f3660a = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f3661b = r0
            return
    }

    public static void b(java.util.HashMap r3, androidx.lifecycle.C0243c r4, androidx.lifecycle.EnumC0254n r5, java.lang.Class r6) {
            java.lang.Object r0 = r3.get(r4)
            androidx.lifecycle.n r0 = (androidx.lifecycle.EnumC0254n) r0
            if (r0 == 0) goto L41
            if (r5 != r0) goto Lb
            goto L41
        Lb:
            java.lang.reflect.Method r3 = r4.f3658b
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Method "
            r1.<init>(r2)
            java.lang.String r3 = r3.getName()
            r1.append(r3)
            java.lang.String r3 = " in "
            r1.append(r3)
            java.lang.String r3 = r6.getName()
            r1.append(r3)
            java.lang.String r3 = " already declared with different @OnLifecycleEvent value: previous value "
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = ", new value "
            r1.append(r3)
            r1.append(r5)
            java.lang.String r3 = r1.toString()
            r4.<init>(r3)
            throw r4
        L41:
            if (r0 != 0) goto L46
            r3.put(r4, r5)
        L46:
            return
    }

    public final androidx.lifecycle.C0242b a(java.lang.Class r13, java.lang.reflect.Method[] r14) {
            r12 = this;
            java.lang.Class r0 = r13.getSuperclass()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2 = 0
            java.util.HashMap r3 = r12.f3660a
            if (r0 == 0) goto L20
            java.lang.Object r4 = r3.get(r0)
            androidx.lifecycle.b r4 = (androidx.lifecycle.C0242b) r4
            if (r4 == 0) goto L17
            goto L1b
        L17:
            androidx.lifecycle.b r4 = r12.a(r0, r2)
        L1b:
            java.util.HashMap r0 = r4.f3656b
            r1.putAll(r0)
        L20:
            java.lang.Class[] r0 = r13.getInterfaces()
            int r4 = r0.length
            r5 = 0
            r6 = r5
        L27:
            if (r6 >= r4) goto L61
            r7 = r0[r6]
            java.lang.Object r8 = r3.get(r7)
            androidx.lifecycle.b r8 = (androidx.lifecycle.C0242b) r8
            if (r8 == 0) goto L34
            goto L38
        L34:
            androidx.lifecycle.b r8 = r12.a(r7, r2)
        L38:
            java.util.HashMap r7 = r8.f3656b
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L42:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L5e
            java.lang.Object r8 = r7.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r9 = r8.getKey()
            androidx.lifecycle.c r9 = (androidx.lifecycle.C0243c) r9
            java.lang.Object r8 = r8.getValue()
            androidx.lifecycle.n r8 = (androidx.lifecycle.EnumC0254n) r8
            b(r1, r9, r8, r13)
            goto L42
        L5e:
            int r6 = r6 + 1
            goto L27
        L61:
            if (r14 == 0) goto L64
            goto L68
        L64:
            java.lang.reflect.Method[] r14 = r13.getDeclaredMethods()     // Catch: java.lang.NoClassDefFoundError -> Le8
        L68:
            int r0 = r14.length
            r2 = r5
            r4 = r2
        L6b:
            if (r2 >= r0) goto Ld6
            r6 = r14[r2]
            java.lang.Class<androidx.lifecycle.y> r7 = androidx.lifecycle.y.class
            java.lang.annotation.Annotation r7 = r6.getAnnotation(r7)
            androidx.lifecycle.y r7 = (androidx.lifecycle.y) r7
            if (r7 != 0) goto L7a
            goto Lcb
        L7a:
            java.lang.Class[] r4 = r6.getParameterTypes()
            int r8 = r4.length
            r9 = 1
            if (r8 <= 0) goto L96
            java.lang.Class<androidx.lifecycle.u> r8 = androidx.lifecycle.InterfaceC0260u.class
            r10 = r4[r5]
            boolean r8 = r8.isAssignableFrom(r10)
            if (r8 == 0) goto L8e
            r8 = r9
            goto L97
        L8e:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "invalid parameter type. Must be one and instanceof LifecycleOwner"
            r13.<init>(r14)
            throw r13
        L96:
            r8 = r5
        L97:
            androidx.lifecycle.n r7 = r7.value()
            int r10 = r4.length
            r11 = 2
            if (r10 <= r9) goto Lbf
            java.lang.Class<androidx.lifecycle.n> r8 = androidx.lifecycle.EnumC0254n.class
            r10 = r4[r9]
            boolean r8 = r8.isAssignableFrom(r10)
            if (r8 == 0) goto Lb7
            androidx.lifecycle.n r8 = androidx.lifecycle.EnumC0254n.ON_ANY
            if (r7 != r8) goto Laf
            r8 = r11
            goto Lbf
        Laf:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "Second arg is supported only for ON_ANY value"
            r13.<init>(r14)
            throw r13
        Lb7:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "invalid parameter type. second arg must be an event"
            r13.<init>(r14)
            throw r13
        Lbf:
            int r4 = r4.length
            if (r4 > r11) goto Lce
            androidx.lifecycle.c r4 = new androidx.lifecycle.c
            r4.<init>(r8, r6)
            b(r1, r4, r7, r13)
            r4 = r9
        Lcb:
            int r2 = r2 + 1
            goto L6b
        Lce:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "cannot have more than 2 params"
            r13.<init>(r14)
            throw r13
        Ld6:
            androidx.lifecycle.b r14 = new androidx.lifecycle.b
            r14.<init>(r1)
            r3.put(r13, r14)
            java.util.HashMap r0 = r12.f3661b
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            r0.put(r13, r1)
            return r14
        Le8:
            r13 = move-exception
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor."
            r14.<init>(r0, r13)
            throw r14
    }
}
