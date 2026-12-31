package com.chaquo.python;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
class PySet extends java.util.AbstractSet<com.chaquo.python.PyObject> {
    private final com.chaquo.python.MethodCache methods;
    private final com.chaquo.python.PyObject obj;


    public PySet(com.chaquo.python.PyObject r2) {
            r1 = this;
            r1.<init>()
            r1.obj = r2
            com.chaquo.python.MethodCache r0 = new com.chaquo.python.MethodCache
            r0.<init>(r2)
            r1.methods = r0
            java.lang.String r2 = "__contains__"
            r0.get(r2)
            java.lang.String r2 = "__iter__"
            r0.get(r2)
            java.lang.String r2 = "__len__"
            r0.get(r2)
            return
    }

    public boolean add(com.chaquo.python.PyObject r3) {
            r2 = this;
            com.chaquo.python.MethodCache r0 = r2.methods
            java.lang.String r1 = "add"
            com.chaquo.python.PyObject r0 = r0.get(r1)
            boolean r1 = r2.contains(r3)
            if (r1 == 0) goto L10
            r3 = 0
            return r3
        L10:
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r0.call(r3)
            r3 = 1
            return r3
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public /* bridge */ /* synthetic */ boolean add(java.lang.Object r1) {
            r0 = this;
            com.chaquo.python.PyObject r1 = (com.chaquo.python.PyObject) r1
            boolean r1 = r0.add(r1)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
            r2 = this;
            com.chaquo.python.MethodCache r0 = r2.methods
            java.lang.String r1 = "clear"
            com.chaquo.python.PyObject r0 = r0.get(r1)
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.call(r1)
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(java.lang.Object r3) {
            r2 = this;
            com.chaquo.python.MethodCache r0 = r2.methods
            java.lang.String r1 = "__contains__"
            com.chaquo.python.PyObject r0 = r0.get(r1)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            com.chaquo.python.PyObject r3 = r0.call(r3)
            boolean r3 = r3.toBoolean()
            return r3
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public java.util.Iterator<com.chaquo.python.PyObject> iterator() {
            r2 = this;
            com.chaquo.python.PySet$1 r0 = new com.chaquo.python.PySet$1
            com.chaquo.python.MethodCache r1 = r2.methods
            r0.<init>(r2, r1)
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(java.lang.Object r3) {
            r2 = this;
            com.chaquo.python.MethodCache r0 = r2.methods     // Catch: com.chaquo.python.PyException -> L11
            java.lang.String r1 = "remove"
            com.chaquo.python.PyObject r0 = r0.get(r1)     // Catch: com.chaquo.python.PyException -> L11
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: com.chaquo.python.PyException -> L11
            r0.call(r3)     // Catch: com.chaquo.python.PyException -> L11
            r3 = 1
            return r3
        L11:
            r3 = move-exception
            java.lang.String r0 = r3.getMessage()
            java.lang.String r1 = "KeyError:"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L20
            r3 = 0
            return r3
        L20:
            throw r3
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
            r2 = this;
            com.chaquo.python.MethodCache r0 = r2.methods
            java.lang.String r1 = "__len__"
            com.chaquo.python.PyObject r0 = r0.get(r1)
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.chaquo.python.PyObject r0 = r0.call(r1)
            int r0 = r0.toInt()
            return r0
    }
}
