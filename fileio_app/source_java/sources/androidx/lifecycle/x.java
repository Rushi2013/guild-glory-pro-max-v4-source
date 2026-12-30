package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class x {

    /* renamed from: a  reason: collision with root package name */
    public static final java.util.HashMap f3685a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final java.util.HashMap f3686b = null;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            androidx.lifecycle.x.f3685a = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            androidx.lifecycle.x.f3686b = r0
            return
    }

    public static void a(java.lang.reflect.Constructor r0, androidx.lifecycle.InterfaceC0259t r1) {
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch: java.lang.reflect.InvocationTargetException -> L13 java.lang.InstantiationException -> L15 java.lang.IllegalAccessException -> L17
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L13 java.lang.InstantiationException -> L15 java.lang.IllegalAccessException -> L17
            java.lang.String r1 = "{\n            constructo…tance(`object`)\n        }"
            D1.i.d(r0, r1)     // Catch: java.lang.reflect.InvocationTargetException -> L13 java.lang.InstantiationException -> L15 java.lang.IllegalAccessException -> L17
            java.lang.ClassCastException r0 = new java.lang.ClassCastException     // Catch: java.lang.reflect.InvocationTargetException -> L13 java.lang.InstantiationException -> L15 java.lang.IllegalAccessException -> L17
            r0.<init>()     // Catch: java.lang.reflect.InvocationTargetException -> L13 java.lang.InstantiationException -> L15 java.lang.IllegalAccessException -> L17
            throw r0     // Catch: java.lang.reflect.InvocationTargetException -> L13 java.lang.InstantiationException -> L15 java.lang.IllegalAccessException -> L17
        L13:
            r0 = move-exception
            goto L19
        L15:
            r0 = move-exception
            goto L1f
        L17:
            r0 = move-exception
            goto L25
        L19:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L1f:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L25:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }

    public static int b(java.lang.Class r13) {
            java.util.HashMap r0 = androidx.lifecycle.x.f3685a
            java.lang.Object r1 = r0.get(r13)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto Lf
            int r13 = r1.intValue()
            return r13
        Lf:
            java.lang.String r1 = r13.getCanonicalName()
            r2 = 1
            if (r1 != 0) goto L18
            goto L150
        L18:
            r1 = 0
            java.lang.Package r3 = r13.getPackage()     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            java.lang.String r4 = r13.getCanonicalName()     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            if (r3 == 0) goto L2a
            java.lang.String r3 = r3.getName()     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            goto L2c
        L28:
            r13 = move-exception
            goto L8f
        L2a:
            java.lang.String r3 = ""
        L2c:
            java.lang.String r5 = "fullPackage"
            D1.i.d(r3, r5)     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            int r5 = r3.length()     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            if (r5 != 0) goto L38
            goto L4b
        L38:
            java.lang.String r5 = "name"
            D1.i.d(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            int r5 = r3.length()     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            int r5 = r5 + r2
            java.lang.String r4 = r4.substring(r5)     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            java.lang.String r5 = "this as java.lang.String).substring(startIndex)"
            D1.i.d(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
        L4b:
            java.lang.String r5 = "if (fullPackage.isEmpty(…g(fullPackage.length + 1)"
            D1.i.d(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            java.lang.String r5 = "."
            java.lang.String r6 = "_"
            java.lang.String r4 = L1.n.n0(r4, r5, r6)     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            java.lang.String r5 = "_LifecycleAdapter"
            java.lang.String r4 = r4.concat(r5)     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            int r5 = r3.length()     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            if (r5 != 0) goto L65
            goto L79
        L65:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            r5.<init>()     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            r5.append(r3)     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            r3 = 46
            r5.append(r3)     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            r5.append(r4)     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            java.lang.String r4 = r5.toString()     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
        L79:
            java.lang.Class r3 = java.lang.Class.forName(r4)     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            java.lang.Class[] r4 = new java.lang.Class[]{r13}     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            java.lang.reflect.Constructor r3 = r3.getDeclaredConstructor(r4)     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            boolean r4 = r3.isAccessible()     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            if (r4 != 0) goto L96
            r3.setAccessible(r2)     // Catch: java.lang.NoSuchMethodException -> L28 java.lang.ClassNotFoundException -> L95
            goto L96
        L8f:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r13)
            throw r0
        L95:
            r3 = r1
        L96:
            java.util.HashMap r4 = androidx.lifecycle.x.f3686b
            r5 = 2
            if (r3 == 0) goto La5
            java.util.List r1 = Y.f.v(r3)
            r4.put(r13, r1)
        La2:
            r2 = r5
            goto L150
        La5:
            androidx.lifecycle.d r3 = androidx.lifecycle.C0244d.f3659c
            java.util.HashMap r6 = r3.f3661b
            java.lang.Object r7 = r6.get(r13)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r8 = 0
            if (r7 == 0) goto Lb7
            boolean r3 = r7.booleanValue()
            goto Ld9
        Lb7:
            java.lang.reflect.Method[] r7 = r13.getDeclaredMethods()     // Catch: java.lang.NoClassDefFoundError -> L158
            int r9 = r7.length
            r10 = r8
        Lbd:
            if (r10 >= r9) goto Ld3
            r11 = r7[r10]
            java.lang.Class<androidx.lifecycle.y> r12 = androidx.lifecycle.y.class
            java.lang.annotation.Annotation r11 = r11.getAnnotation(r12)
            androidx.lifecycle.y r11 = (androidx.lifecycle.y) r11
            if (r11 == 0) goto Ld0
            r3.a(r13, r7)
            r3 = r2
            goto Ld9
        Ld0:
            int r10 = r10 + 1
            goto Lbd
        Ld3:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r6.put(r13, r3)
            r3 = r8
        Ld9:
            if (r3 == 0) goto Ldd
            goto L150
        Ldd:
            java.lang.Class r3 = r13.getSuperclass()
            java.lang.Class<androidx.lifecycle.t> r6 = androidx.lifecycle.InterfaceC0259t.class
            if (r3 == 0) goto Led
            boolean r7 = r6.isAssignableFrom(r3)
            if (r7 == 0) goto Led
            r7 = r2
            goto Lee
        Led:
            r7 = r8
        Lee:
            if (r7 == 0) goto L10a
            java.lang.String r1 = "superclass"
            D1.i.d(r3, r1)
            int r1 = b(r3)
            if (r1 != r2) goto Lfc
            goto L150
        Lfc:
            java.util.ArrayList r1 = new java.util.ArrayList
            java.lang.Object r3 = r4.get(r3)
            D1.i.b(r3)
            java.util.Collection r3 = (java.util.Collection) r3
            r1.<init>(r3)
        L10a:
            java.lang.Class[] r3 = r13.getInterfaces()
            java.lang.String r7 = "klass.interfaces"
            D1.i.d(r3, r7)
            int r7 = r3.length
            r9 = r8
        L115:
            if (r9 >= r7) goto L149
            r10 = r3[r9]
            if (r10 == 0) goto L123
            boolean r11 = r6.isAssignableFrom(r10)
            if (r11 == 0) goto L123
            r11 = r2
            goto L124
        L123:
            r11 = r8
        L124:
            if (r11 != 0) goto L127
            goto L146
        L127:
            java.lang.String r11 = "intrface"
            D1.i.d(r10, r11)
            int r11 = b(r10)
            if (r11 != r2) goto L133
            goto L150
        L133:
            if (r1 != 0) goto L13a
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L13a:
            java.lang.Object r10 = r4.get(r10)
            D1.i.b(r10)
            java.util.Collection r10 = (java.util.Collection) r10
            r1.addAll(r10)
        L146:
            int r9 = r9 + 1
            goto L115
        L149:
            if (r1 == 0) goto L150
            r4.put(r13, r1)
            goto La2
        L150:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r0.put(r13, r1)
            return r2
        L158:
            r13 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor."
            r0.<init>(r1, r13)
            throw r0
    }
}
