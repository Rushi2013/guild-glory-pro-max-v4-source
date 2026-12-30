package com.chaquo.python;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class PyObject extends java.util.AbstractMap<java.lang.String, com.chaquo.python.PyObject> implements java.lang.AutoCloseable {
    private static final java.util.Map<java.lang.Long, java.lang.ref.WeakReference<com.chaquo.python.PyObject>> cache = null;
    public long addr;

    /* renamed from: com.chaquo.python.PyObject$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
    public class AnonymousClass1 extends java.util.AbstractSet<java.util.Map.Entry<java.lang.String, com.chaquo.python.PyObject>> {
        final /* synthetic */ com.chaquo.python.PyObject this$0;

        /* renamed from: com.chaquo.python.PyObject$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
        public class C00021 implements java.util.Iterator<java.util.Map.Entry<java.lang.String, com.chaquo.python.PyObject>> {

            /* renamed from: i  reason: collision with root package name */
            int f3967i;
            java.util.List<java.lang.String> keys;
            final /* synthetic */ com.chaquo.python.PyObject.AnonymousClass1 this$1;


            public C00021(com.chaquo.python.PyObject.AnonymousClass1 r1) {
                    r0 = this;
                    r0.this$1 = r1
                    r0.<init>()
                    com.chaquo.python.PyObject r1 = r1.this$0
                    java.util.List r1 = com.chaquo.python.PyObject.access$000(r1)
                    r0.keys = r1
                    r1 = 0
                    r0.f3967i = r1
                    return
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                    r2 = this;
                    int r0 = r2.f3967i
                    java.util.List<java.lang.String> r1 = r2.keys
                    int r1 = r1.size()
                    if (r0 >= r1) goto Lc
                    r0 = 1
                    goto Ld
                Lc:
                    r0 = 0
                Ld:
                    return r0
            }

            @Override // java.util.Iterator
            public /* bridge */ /* synthetic */ java.util.Map.Entry<java.lang.String, com.chaquo.python.PyObject> next() {
                    r1 = this;
                    java.util.Map$Entry r0 = r1.next2()
                    return r0
            }

            @Override // java.util.Iterator
            /* renamed from: next  reason: avoid collision after fix types in other method */
            public java.util.Map.Entry<java.lang.String, com.chaquo.python.PyObject> next2() {
                    r2 = this;
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L12
                    com.chaquo.python.PyObject$1$1$1 r0 = new com.chaquo.python.PyObject$1$1$1
                    r0.<init>(r2)
                    int r1 = r2.f3967i
                    int r1 = r1 + 1
                    r2.f3967i = r1
                    return r0
                L12:
                    java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
                    r0.<init>()
                    throw r0
            }

            @Override // java.util.Iterator
            public void remove() {
                    r3 = this;
                    com.chaquo.python.PyObject$1 r0 = r3.this$1
                    com.chaquo.python.PyObject r0 = r0.this$0
                    java.util.List<java.lang.String> r1 = r3.keys
                    int r2 = r3.f3967i
                    int r2 = r2 + (-1)
                    java.lang.Object r1 = r1.get(r2)
                    r0.remove(r1)
                    return
            }
        }

        public AnonymousClass1(com.chaquo.python.PyObject r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<java.util.Map.Entry<java.lang.String, com.chaquo.python.PyObject>> iterator() {
                r1 = this;
                com.chaquo.python.PyObject$1$1 r0 = new com.chaquo.python.PyObject$1$1
                r0.<init>(r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
                r1 = this;
                com.chaquo.python.PyObject r0 = r1.this$0
                java.util.List r0 = com.chaquo.python.PyObject.access$000(r0)
                int r0 = r0.size()
                return r0
        }
    }

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.chaquo.python.PyObject.cache = r0
            return
    }

    private PyObject(long r1) {
            r0 = this;
            r0.<init>()
            r0.addr = r1
            return
    }

    public static com.chaquo.python.PyObject _chaquopyCall(com.chaquo.python.StaticProxy r0, java.lang.String r1, java.lang.Object... r2) {
            com.chaquo.python.PyObject r0 = fromJava(r0)     // Catch: java.lang.Throwable -> L9 java.lang.Error -> Lb java.lang.RuntimeException -> Ld
            com.chaquo.python.PyObject r0 = r0.callAttrThrows(r1, r2)     // Catch: java.lang.Throwable -> L9 java.lang.Error -> Lb java.lang.RuntimeException -> Ld
            return r0
        L9:
            r0 = move-exception
            goto Lf
        Lb:
            r0 = move-exception
            goto L15
        Ld:
            r0 = move-exception
            goto L15
        Lf:
            java.lang.reflect.UndeclaredThrowableException r1 = new java.lang.reflect.UndeclaredThrowableException
            r1.<init>(r0)
            throw r1
        L15:
            throw r0
    }

    public static /* synthetic */ java.util.List access$000(com.chaquo.python.PyObject r0) {
            java.util.List r0 = r0.dir()
            return r0
    }

    private native long callAttrThrowsNative(java.lang.String r1, java.lang.Object... r2);

    private native long callThrowsNative(java.lang.Object... r1);

    private native void closeNative();

    private native boolean containsKeyNative(java.lang.String r1);

    private native java.util.List<java.lang.String> dir();

    public static com.chaquo.python.PyObject fromJava(java.lang.Object r2) {
            long r0 = fromJavaNative(r2)
            com.chaquo.python.PyObject r2 = getInstance(r0)
            return r2
    }

    private static native long fromJavaNative(java.lang.Object r0);

    public static com.chaquo.python.PyObject getInstance(long r2) {
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L8
            r2 = 0
            return r2
        L8:
            java.util.Map<java.lang.Long, java.lang.ref.WeakReference<com.chaquo.python.PyObject>> r0 = com.chaquo.python.PyObject.cache
            monitor-enter(r0)
            java.lang.Long r1 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L21
            java.lang.Object r1 = r0.get(r1)     // Catch: java.lang.Throwable -> L21
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L23
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L21
            com.chaquo.python.PyObject r1 = (com.chaquo.python.PyObject) r1     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L23
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            return r1
        L21:
            r2 = move-exception
            goto L36
        L23:
            com.chaquo.python.PyObject r1 = new com.chaquo.python.PyObject     // Catch: java.lang.Throwable -> L21
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L21
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L21
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L21
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L21
            r0.put(r2, r3)     // Catch: java.lang.Throwable -> L21
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            return r1
        L36:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            throw r2
    }

    private native long getNative(java.lang.String r1);

    private native long putNative(java.lang.String r1, java.lang.Object r2);

    private native long removeNative(java.lang.String r1);

    private native long typeNative();

    public java.util.List<com.chaquo.python.PyObject> asList() {
            r1 = this;
            com.chaquo.python.PyList r0 = new com.chaquo.python.PyList
            r0.<init>(r1)
            return r0
    }

    public java.util.Map<com.chaquo.python.PyObject, com.chaquo.python.PyObject> asMap() {
            r1 = this;
            com.chaquo.python.PyMap r0 = new com.chaquo.python.PyMap
            r0.<init>(r1)
            return r0
    }

    public java.util.Set<com.chaquo.python.PyObject> asSet() {
            r1 = this;
            com.chaquo.python.PySet r0 = new com.chaquo.python.PySet
            r0.<init>(r1)
            return r0
    }

    public com.chaquo.python.PyObject call(java.lang.Object... r2) {
            r1 = this;
            com.chaquo.python.PyObject r2 = r1.callThrows(r2)     // Catch: java.lang.Throwable -> L5 com.chaquo.python.PyException -> Lc
            return r2
        L5:
            r2 = move-exception
            com.chaquo.python.PyException r0 = new com.chaquo.python.PyException
            r0.<init>(r2)
            throw r0
        Lc:
            r2 = move-exception
            throw r2
    }

    public com.chaquo.python.PyObject callAttr(java.lang.String r1, java.lang.Object... r2) {
            r0 = this;
            com.chaquo.python.PyObject r1 = r0.callAttrThrows(r1, r2)     // Catch: java.lang.Throwable -> L5 com.chaquo.python.PyException -> Lc
            return r1
        L5:
            r1 = move-exception
            com.chaquo.python.PyException r2 = new com.chaquo.python.PyException
            r2.<init>(r1)
            throw r2
        Lc:
            r1 = move-exception
            throw r1
    }

    public com.chaquo.python.PyObject callAttrThrows(java.lang.String r1, java.lang.Object... r2) {
            r0 = this;
            long r1 = r0.callAttrThrowsNative(r1, r2)
            com.chaquo.python.PyObject r1 = getInstance(r1)
            return r1
    }

    public com.chaquo.python.PyObject callThrows(java.lang.Object... r3) {
            r2 = this;
            long r0 = r2.callThrowsNative(r3)
            com.chaquo.python.PyObject r3 = getInstance(r0)
            return r3
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
            r0 = this;
            super.clear()
            return
    }

    @Override // java.lang.AutoCloseable
    public void close() {
            r6 = this;
            long r0 = r6.addr
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L9
            return
        L9:
            java.util.Map<java.lang.Long, java.lang.ref.WeakReference<com.chaquo.python.PyObject>> r0 = com.chaquo.python.PyObject.cache
            monitor-enter(r0)
            long r4 = r6.addr     // Catch: java.lang.Throwable -> L2e
            java.lang.Long r1 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r1 = r0.remove(r1)     // Catch: java.lang.Throwable -> L2e
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L30
            java.lang.Object r4 = r1.get()     // Catch: java.lang.Throwable -> L2e
            com.chaquo.python.PyObject r4 = (com.chaquo.python.PyObject) r4     // Catch: java.lang.Throwable -> L2e
            if (r4 == 0) goto L30
            if (r4 == r6) goto L30
            long r4 = r6.addr     // Catch: java.lang.Throwable -> L2e
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L2e
            r0.put(r4, r1)     // Catch: java.lang.Throwable -> L2e
            goto L30
        L2e:
            r1 = move-exception
            goto L37
        L30:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            r6.closeNative()
            r6.addr = r2
            return
        L37:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            throw r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(java.lang.Object r1) {
            r0 = this;
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = r0.containsKeyNative(r1)
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(java.lang.Object r1) {
            r0 = this;
            com.chaquo.python.PyObject r1 = fromJava(r1)
            boolean r1 = super.containsValue(r1)
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<java.util.Map.Entry<java.lang.String, com.chaquo.python.PyObject>> entrySet() {
            r1 = this;
            com.chaquo.python.PyObject$1 r0 = new com.chaquo.python.PyObject$1
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public native boolean equals(java.lang.Object r1);

    public void finalize() {
            r0 = this;
            r0.close()
            super.finalize()
            return
    }

    @Override // java.util.AbstractMap, java.util.Map
    public com.chaquo.python.PyObject get(java.lang.Object r3) {
            r2 = this;
            java.lang.String r3 = (java.lang.String) r3
            long r0 = r2.getNative(r3)
            com.chaquo.python.PyObject r3 = getInstance(r0)
            return r3
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ java.lang.Object get(java.lang.Object r1) {
            r0 = this;
            com.chaquo.python.PyObject r1 = r0.get(r1)
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public native int hashCode();

    public native long id();

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
            r1 = this;
            boolean r0 = super.isEmpty()
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<java.lang.String> keySet() {
            r1 = this;
            java.util.Set r0 = super.keySet()
            return r0
    }

    public com.chaquo.python.PyObject put(java.lang.String r1, com.chaquo.python.PyObject r2) {
            r0 = this;
            com.chaquo.python.PyObject r1 = r0.put(r1, r2)
            return r1
    }

    public com.chaquo.python.PyObject put(java.lang.String r1, java.lang.Object r2) {
            r0 = this;
            long r1 = r0.putNative(r1, r2)
            com.chaquo.python.PyObject r1 = getInstance(r1)
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ java.lang.Object put(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.String r1 = (java.lang.String) r1
            com.chaquo.python.PyObject r2 = (com.chaquo.python.PyObject) r2
            com.chaquo.python.PyObject r1 = r0.put(r1, r2)
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public com.chaquo.python.PyObject remove(java.lang.Object r3) {
            r2 = this;
            java.lang.String r3 = (java.lang.String) r3
            long r0 = r2.removeNative(r3)
            com.chaquo.python.PyObject r3 = getInstance(r0)
            return r3
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ java.lang.Object remove(java.lang.Object r1) {
            r0 = this;
            com.chaquo.python.PyObject r1 = r0.remove(r1)
            return r1
    }

    public native java.lang.String repr();

    public native boolean toBoolean();

    public native byte toByte();

    public native char toChar();

    public native double toDouble();

    public native float toFloat();

    public native int toInt();

    public native <T> T toJava(java.lang.Class<T> r1);

    public native long toLong();

    public native short toShort();

    @Override // java.util.AbstractMap
    public native java.lang.String toString();

    public com.chaquo.python.PyObject type() {
            r2 = this;
            long r0 = r2.typeNative()
            com.chaquo.python.PyObject r0 = getInstance(r0)
            java.util.Objects.requireNonNull(r0)
            return r0
    }
}
