package com.chaquo.python;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
class PyList extends java.util.AbstractList<com.chaquo.python.PyObject> {
    private final com.chaquo.python.MethodCache methods;
    private final com.chaquo.python.PyObject obj;

    public PyList(com.chaquo.python.PyObject r2) {
            r1 = this;
            r1.<init>()
            r1.obj = r2
            com.chaquo.python.MethodCache r0 = new com.chaquo.python.MethodCache
            r0.<init>(r2)
            r1.methods = r0
            java.lang.String r2 = "__getitem__"
            r0.get(r2)
            java.lang.String r2 = "__len__"
            r0.get(r2)
            return
    }

    private void checkLowerBound(int r1) {
            r0 = this;
            if (r1 < 0) goto L3
            return
        L3:
            java.lang.IndexOutOfBoundsException r1 = r0.outOfBounds(r1)
            throw r1
    }

    private java.lang.RuntimeException maybeOutOfBounds(int r3, com.chaquo.python.PyException r4) {
            r2 = this;
            java.lang.String r0 = r4.getMessage()
            java.lang.String r1 = "IndexError:"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L11
            java.lang.IndexOutOfBoundsException r3 = r2.outOfBounds(r3)
            return r3
        L11:
            return r4
    }

    private java.lang.IndexOutOfBoundsException outOfBounds(int r4) {
            r3 = this;
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Invalid index "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = ", size is "
            java.lang.StringBuilder r4 = r4.append(r1)
            int r1 = r3.size()
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            return r0
    }

    public void add(int r3, com.chaquo.python.PyObject r4) {
            r2 = this;
            r2.checkLowerBound(r3)
            int r0 = r2.size()
            if (r3 > r0) goto L1d
            com.chaquo.python.MethodCache r0 = r2.methods
            java.lang.String r1 = "insert"
            com.chaquo.python.PyObject r0 = r0.get(r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}
            r0.call(r3)
            return
        L1d:
            java.lang.IndexOutOfBoundsException r3 = r2.outOfBounds(r3)
            throw r3
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int r1, java.lang.Object r2) {
            r0 = this;
            com.chaquo.python.PyObject r2 = (com.chaquo.python.PyObject) r2
            r0.add(r1, r2)
            return
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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

    @Override // java.util.AbstractList, java.util.List
    public com.chaquo.python.PyObject get(int r3) {
            r2 = this;
            r2.checkLowerBound(r3)
            com.chaquo.python.MethodCache r0 = r2.methods     // Catch: com.chaquo.python.PyException -> L18
            java.lang.String r1 = "__getitem__"
            com.chaquo.python.PyObject r0 = r0.get(r1)     // Catch: com.chaquo.python.PyException -> L18
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)     // Catch: com.chaquo.python.PyException -> L18
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch: com.chaquo.python.PyException -> L18
            com.chaquo.python.PyObject r3 = r0.call(r1)     // Catch: com.chaquo.python.PyException -> L18
            return r3
        L18:
            r0 = move-exception
            java.lang.RuntimeException r3 = r2.maybeOutOfBounds(r3, r0)
            throw r3
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ java.lang.Object get(int r1) {
            r0 = this;
            com.chaquo.python.PyObject r1 = r0.get(r1)
            return r1
    }

    @Override // java.util.AbstractList, java.util.List
    public com.chaquo.python.PyObject remove(int r3) {
            r2 = this;
            r2.checkLowerBound(r3)
            com.chaquo.python.MethodCache r0 = r2.methods     // Catch: com.chaquo.python.PyException -> L18
            java.lang.String r1 = "pop"
            com.chaquo.python.PyObject r0 = r0.get(r1)     // Catch: com.chaquo.python.PyException -> L18
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)     // Catch: com.chaquo.python.PyException -> L18
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch: com.chaquo.python.PyException -> L18
            com.chaquo.python.PyObject r3 = r0.call(r1)     // Catch: com.chaquo.python.PyException -> L18
            return r3
        L18:
            r0 = move-exception
            java.lang.RuntimeException r3 = r2.maybeOutOfBounds(r3, r0)
            throw r3
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ java.lang.Object remove(int r1) {
            r0 = this;
            com.chaquo.python.PyObject r1 = r0.remove(r1)
            return r1
    }

    public com.chaquo.python.PyObject set(int r4, com.chaquo.python.PyObject r5) {
            r3 = this;
            com.chaquo.python.PyObject r0 = r3.get(r4)
            com.chaquo.python.MethodCache r1 = r3.methods
            java.lang.String r2 = "__setitem__"
            com.chaquo.python.PyObject r1 = r1.get(r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}
            r1.call(r4)
            return r0
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ java.lang.Object set(int r1, java.lang.Object r2) {
            r0 = this;
            com.chaquo.python.PyObject r2 = (com.chaquo.python.PyObject) r2
            com.chaquo.python.PyObject r1 = r0.set(r1, r2)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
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
