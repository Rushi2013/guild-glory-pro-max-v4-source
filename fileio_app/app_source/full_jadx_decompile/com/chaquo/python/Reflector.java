package com.chaquo.python;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class Reflector {
    private static java.util.Map<java.lang.Class<?>, com.chaquo.python.Reflector> instances;
    private java.util.Map<java.lang.String, java.lang.Class<?>> classes;
    private java.util.Map<java.lang.String, java.lang.reflect.Field> fields;
    private final java.lang.Class<?> klass;
    private java.util.Map<java.lang.String, java.lang.reflect.Member> methods;
    private java.util.Map<java.lang.String, java.util.List<java.lang.reflect.Member>> multipleMethods;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.chaquo.python.Reflector.instances = r0
            return
    }

    private Reflector(java.lang.Class<?> r1) {
            r0 = this;
            r0.<init>()
            r0.klass = r1
            return
    }

    private java.util.Collection<java.lang.reflect.Field> getDeclaredFields() {
            r7 = this;
            java.lang.Class<?> r0 = r7.klass     // Catch: java.lang.NoClassDefFoundError -> Lb
            java.lang.reflect.Field[] r0 = r0.getDeclaredFields()     // Catch: java.lang.NoClassDefFoundError -> Lb
            java.util.List r0 = java.util.Arrays.asList(r0)     // Catch: java.lang.NoClassDefFoundError -> Lb
            return r0
        Lb:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.lang.Class<?> r1 = r7.klass     // Catch: java.lang.NoClassDefFoundError -> L2d
            java.lang.reflect.Field[] r1 = r1.getFields()     // Catch: java.lang.NoClassDefFoundError -> L2d
            int r2 = r1.length     // Catch: java.lang.NoClassDefFoundError -> L2d
            r3 = 0
        L18:
            if (r3 >= r2) goto L2d
            r4 = r1[r3]     // Catch: java.lang.NoClassDefFoundError -> L2d
            java.lang.Class r5 = r4.getDeclaringClass()     // Catch: java.lang.NoClassDefFoundError -> L2d
            java.lang.Class<?> r6 = r7.klass     // Catch: java.lang.NoClassDefFoundError -> L2d
            if (r5 != r6) goto L2a
            r4.getType()     // Catch: java.lang.NoClassDefFoundError -> L2a
            r0.add(r4)     // Catch: java.lang.NoClassDefFoundError -> L2a
        L2a:
            int r3 = r3 + 1
            goto L18
        L2d:
            return r0
    }

    private java.util.Collection<java.lang.reflect.Method> getDeclaredMethods() {
            r7 = this;
            java.lang.Class<?> r0 = r7.klass     // Catch: java.lang.NoClassDefFoundError -> Lb
            java.lang.reflect.Method[] r0 = r0.getDeclaredMethods()     // Catch: java.lang.NoClassDefFoundError -> Lb
            java.util.List r0 = java.util.Arrays.asList(r0)     // Catch: java.lang.NoClassDefFoundError -> Lb
            return r0
        Lb:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.lang.Class<?> r1 = r7.klass     // Catch: java.lang.NoClassDefFoundError -> L30
            java.lang.reflect.Method[] r1 = r1.getMethods()     // Catch: java.lang.NoClassDefFoundError -> L30
            int r2 = r1.length     // Catch: java.lang.NoClassDefFoundError -> L30
            r3 = 0
        L18:
            if (r3 >= r2) goto L30
            r4 = r1[r3]     // Catch: java.lang.NoClassDefFoundError -> L30
            java.lang.Class r5 = r4.getDeclaringClass()     // Catch: java.lang.NoClassDefFoundError -> L30
            java.lang.Class<?> r6 = r7.klass     // Catch: java.lang.NoClassDefFoundError -> L30
            if (r5 != r6) goto L2d
            r4.getReturnType()     // Catch: java.lang.NoClassDefFoundError -> L2d
            r4.getParameterTypes()     // Catch: java.lang.NoClassDefFoundError -> L2d
            r0.add(r4)     // Catch: java.lang.NoClassDefFoundError -> L2d
        L2d:
            int r3 = r3 + 1
            goto L18
        L30:
            java.lang.Class<?> r1 = r7.klass
        L32:
            java.lang.Class r1 = r1.getSuperclass()
            if (r1 == 0) goto L62
            com.chaquo.python.Reflector r2 = getInstance(r1)
            java.util.Collection r2 = r2.getDeclaredMethods()
            java.util.Iterator r2 = r2.iterator()
        L44:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L32
            java.lang.Object r3 = r2.next()
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3
            java.lang.Class<?> r4 = r7.klass     // Catch: java.lang.NoSuchMethodException -> L44
            java.lang.String r5 = r3.getName()     // Catch: java.lang.NoSuchMethodException -> L44
            java.lang.Class[] r3 = r3.getParameterTypes()     // Catch: java.lang.NoSuchMethodException -> L44
            java.lang.reflect.Method r3 = r4.getDeclaredMethod(r5, r3)     // Catch: java.lang.NoSuchMethodException -> L44
            r0.add(r3)     // Catch: java.lang.NoSuchMethodException -> L44
            goto L44
        L62:
            return r0
    }

    public static com.chaquo.python.Reflector getInstance(java.lang.Class<?> r2) {
            java.util.Map<java.lang.Class<?>, com.chaquo.python.Reflector> r0 = com.chaquo.python.Reflector.instances
            java.lang.Object r0 = r0.get(r2)
            com.chaquo.python.Reflector r0 = (com.chaquo.python.Reflector) r0
            if (r0 == 0) goto Lb
            return r0
        Lb:
            com.chaquo.python.Reflector r0 = new com.chaquo.python.Reflector
            r0.<init>(r2)
            java.util.Map<java.lang.Class<?>, com.chaquo.python.Reflector> r1 = com.chaquo.python.Reflector.instances
            r1.put(r2, r0)
            return r0
    }

    private boolean isAccessible(int r1) {
            r0 = this;
            r1 = r1 & 5
            if (r1 == 0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            return r1
    }

    private boolean isAccessible(java.lang.reflect.Member r3) {
            r2 = this;
            int r0 = r3.getModifiers()
            boolean r0 = r2.isAccessible(r0)
            r1 = 0
            if (r0 != 0) goto Lc
            return r1
        Lc:
            boolean r3 = r3.isSynthetic()
            if (r3 == 0) goto L13
            return r1
        L13:
            r3 = 1
            return r3
    }

    private void loadClasses() {
            r6 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r6.classes = r0
            java.lang.Class<?> r0 = r6.klass
            java.lang.Class[] r0 = r0.getDeclaredClasses()
            int r1 = r0.length
            r2 = 0
        Lf:
            if (r2 >= r1) goto L30
            r3 = r0[r2]
            int r4 = r3.getModifiers()
            boolean r4 = r6.isAccessible(r4)
            if (r4 == 0) goto L2d
            java.lang.String r4 = r3.getSimpleName()
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L28
            goto L2d
        L28:
            java.util.Map<java.lang.String, java.lang.Class<?>> r5 = r6.classes
            r5.put(r4, r3)
        L2d:
            int r2 = r2 + 1
            goto Lf
        L30:
            return
    }

    private void loadFields() {
            r4 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r4.fields = r0
            java.util.Collection r0 = r4.getDeclaredFields()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r0.next()
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            boolean r2 = r4.isAccessible(r1)
            if (r2 == 0) goto Lf
            java.util.Map<java.lang.String, java.lang.reflect.Field> r2 = r4.fields
            java.lang.String r3 = r1.getName()
            r2.put(r3, r1)
            goto Lf
        L2b:
            return
    }

    private void loadMethod(java.lang.reflect.Member r3, java.lang.String r4) {
            r2 = this;
            java.util.Map<java.lang.String, java.lang.reflect.Member> r0 = r2.methods
            java.lang.Object r0 = r0.remove(r4)
            java.lang.reflect.Member r0 = (java.lang.reflect.Member) r0
            if (r0 == 0) goto L1b
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.add(r0)
            r1.add(r3)
            java.util.Map<java.lang.String, java.util.List<java.lang.reflect.Member>> r3 = r2.multipleMethods
            r3.put(r4, r1)
            goto L2e
        L1b:
            java.util.Map<java.lang.String, java.util.List<java.lang.reflect.Member>> r0 = r2.multipleMethods
            java.lang.Object r0 = r0.get(r4)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L29
            r0.add(r3)
            goto L2e
        L29:
            java.util.Map<java.lang.String, java.lang.reflect.Member> r0 = r2.methods
            r0.put(r4, r3)
        L2e:
            return
    }

    private void loadMethods() {
            r5 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r5.methods = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r5.multipleMethods = r0
            java.lang.Class<?> r0 = r5.klass
            java.lang.reflect.Constructor[] r0 = r0.getDeclaredConstructors()
            int r1 = r0.length
            r2 = 0
        L16:
            if (r2 >= r1) goto L28
            r3 = r0[r2]
            boolean r4 = r5.isAccessible(r3)
            if (r4 == 0) goto L25
            java.lang.String r4 = "<init>"
            r5.loadMethod(r3, r4)
        L25:
            int r2 = r2 + 1
            goto L16
        L28:
            java.util.Collection r0 = r5.getDeclaredMethods()
            java.util.Iterator r0 = r0.iterator()
        L30:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4a
            java.lang.Object r1 = r0.next()
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1
            boolean r2 = r5.isAccessible(r1)
            if (r2 == 0) goto L30
            java.lang.String r2 = r1.getName()
            r5.loadMethod(r1, r2)
            goto L30
        L4a:
            return
    }

    public synchronized java.lang.String[] dir() {
            r2 = this;
            monitor-enter(r2)
            java.util.Map<java.lang.String, java.lang.reflect.Member> r0 = r2.methods     // Catch: java.lang.Throwable -> L9
            if (r0 != 0) goto Lb
            r2.loadMethods()     // Catch: java.lang.Throwable -> L9
            goto Lb
        L9:
            r0 = move-exception
            goto L4d
        Lb:
            java.util.Map<java.lang.String, java.lang.reflect.Field> r0 = r2.fields     // Catch: java.lang.Throwable -> L9
            if (r0 != 0) goto L12
            r2.loadFields()     // Catch: java.lang.Throwable -> L9
        L12:
            java.util.Map<java.lang.String, java.lang.Class<?>> r0 = r2.classes     // Catch: java.lang.Throwable -> L9
            if (r0 != 0) goto L19
            r2.loadClasses()     // Catch: java.lang.Throwable -> L9
        L19:
            java.util.HashSet r0 = new java.util.HashSet     // Catch: java.lang.Throwable -> L9
            r0.<init>()     // Catch: java.lang.Throwable -> L9
            java.util.Map<java.lang.String, java.lang.reflect.Member> r1 = r2.methods     // Catch: java.lang.Throwable -> L9
            java.util.Set r1 = r1.keySet()     // Catch: java.lang.Throwable -> L9
            r0.addAll(r1)     // Catch: java.lang.Throwable -> L9
            java.util.Map<java.lang.String, java.util.List<java.lang.reflect.Member>> r1 = r2.multipleMethods     // Catch: java.lang.Throwable -> L9
            java.util.Set r1 = r1.keySet()     // Catch: java.lang.Throwable -> L9
            r0.addAll(r1)     // Catch: java.lang.Throwable -> L9
            java.util.Map<java.lang.String, java.lang.reflect.Field> r1 = r2.fields     // Catch: java.lang.Throwable -> L9
            java.util.Set r1 = r1.keySet()     // Catch: java.lang.Throwable -> L9
            r0.addAll(r1)     // Catch: java.lang.Throwable -> L9
            java.util.Map<java.lang.String, java.lang.Class<?>> r1 = r2.classes     // Catch: java.lang.Throwable -> L9
            java.util.Set r1 = r1.keySet()     // Catch: java.lang.Throwable -> L9
            r0.addAll(r1)     // Catch: java.lang.Throwable -> L9
            r1 = 0
            java.lang.String[] r1 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L9
            java.lang.Object[] r0 = r0.toArray(r1)     // Catch: java.lang.Throwable -> L9
            java.lang.String[] r0 = (java.lang.String[]) r0     // Catch: java.lang.Throwable -> L9
            monitor-exit(r2)
            return r0
        L4d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9
            throw r0
    }

    public synchronized java.lang.reflect.Field getField(java.lang.String r2) {
            r1 = this;
            monitor-enter(r1)
            java.util.Map<java.lang.String, java.lang.reflect.Field> r0 = r1.fields     // Catch: java.lang.Throwable -> L9
            if (r0 != 0) goto Lb
            r1.loadFields()     // Catch: java.lang.Throwable -> L9
            goto Lb
        L9:
            r2 = move-exception
            goto L15
        Lb:
            java.util.Map<java.lang.String, java.lang.reflect.Field> r0 = r1.fields     // Catch: java.lang.Throwable -> L9
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L9
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2     // Catch: java.lang.Throwable -> L9
            monitor-exit(r1)
            return r2
        L15:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            throw r2
    }

    public synchronized java.lang.reflect.Member[] getMethods(java.lang.String r3) {
            r2 = this;
            r0 = 0
            monitor-enter(r2)
            java.util.Map<java.lang.String, java.lang.reflect.Member> r1 = r2.methods     // Catch: java.lang.Throwable -> La
            if (r1 != 0) goto Lc
            r2.loadMethods()     // Catch: java.lang.Throwable -> La
            goto Lc
        La:
            r3 = move-exception
            goto L34
        Lc:
            java.util.Map<java.lang.String, java.util.List<java.lang.reflect.Member>> r1 = r2.multipleMethods     // Catch: java.lang.Throwable -> La
            java.lang.Object r1 = r1.get(r3)     // Catch: java.lang.Throwable -> La
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> La
            if (r1 == 0) goto L20
            java.lang.reflect.Member[] r3 = new java.lang.reflect.Member[r0]     // Catch: java.lang.Throwable -> La
            java.lang.Object[] r3 = r1.toArray(r3)     // Catch: java.lang.Throwable -> La
            java.lang.reflect.Member[] r3 = (java.lang.reflect.Member[]) r3     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)
            return r3
        L20:
            java.util.Map<java.lang.String, java.lang.reflect.Member> r1 = r2.methods     // Catch: java.lang.Throwable -> La
            java.lang.Object r3 = r1.get(r3)     // Catch: java.lang.Throwable -> La
            java.lang.reflect.Member r3 = (java.lang.reflect.Member) r3     // Catch: java.lang.Throwable -> La
            if (r3 == 0) goto L31
            r1 = 1
            java.lang.reflect.Member[] r1 = new java.lang.reflect.Member[r1]     // Catch: java.lang.Throwable -> La
            r1[r0] = r3     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)
            return r1
        L31:
            monitor-exit(r2)
            r3 = 0
            return r3
        L34:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r3
    }

    public synchronized java.lang.Class<?> getNestedClass(java.lang.String r2) {
            r1 = this;
            monitor-enter(r1)
            java.util.Map<java.lang.String, java.lang.Class<?>> r0 = r1.classes     // Catch: java.lang.Throwable -> L9
            if (r0 != 0) goto Lb
            r1.loadClasses()     // Catch: java.lang.Throwable -> L9
            goto Lb
        L9:
            r2 = move-exception
            goto L15
        Lb:
            java.util.Map<java.lang.String, java.lang.Class<?>> r0 = r1.classes     // Catch: java.lang.Throwable -> L9
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L9
            java.lang.Class r2 = (java.lang.Class) r2     // Catch: java.lang.Throwable -> L9
            monitor-exit(r1)
            return r2
        L15:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            throw r2
    }
}
