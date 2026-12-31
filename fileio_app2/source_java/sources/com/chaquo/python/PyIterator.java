package com.chaquo.python;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
abstract class PyIterator<T> implements java.util.Iterator<T> {
    private boolean hasNextElem;
    private com.chaquo.python.PyObject iter;
    private com.chaquo.python.PyObject nextElem;

    public PyIterator(com.chaquo.python.MethodCache r2) {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.hasNextElem = r0
            java.lang.String r0 = "__iter__"
            com.chaquo.python.PyObject r2 = r2.get(r0)
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            com.chaquo.python.PyObject r2 = r2.call(r0)
            r1.iter = r2
            r1.updateNext()
            return
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r1 = this;
            boolean r0 = r1.hasNextElem
            return r0
    }

    protected abstract T makeNext(com.chaquo.python.PyObject r1);

    @Override // java.util.Iterator
    public T next() {
            r1 = this;
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L10
            com.chaquo.python.PyObject r0 = r1.nextElem
            java.lang.Object r0 = r1.makeNext(r0)
            r1.updateNext()
            return r0
        L10:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Iterator
    public void remove() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Python does not support removing from a container while iterating over it"
            r0.<init>(r1)
            throw r0
    }

    protected void updateNext() {
            r4 = this;
            r0 = 0
            com.chaquo.python.PyObject r1 = r4.iter     // Catch: com.chaquo.python.PyException -> Le
            java.lang.String r2 = "__next__"
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch: com.chaquo.python.PyException -> Le
            com.chaquo.python.PyObject r1 = r1.callAttr(r2, r3)     // Catch: com.chaquo.python.PyException -> Le
            r4.nextElem = r1     // Catch: com.chaquo.python.PyException -> Le
            goto L20
        Le:
            r1 = move-exception
            java.lang.String r2 = r1.getMessage()
            java.lang.String r3 = "StopIteration:"
            boolean r2 = r2.startsWith(r3)
            if (r2 == 0) goto L21
            r4.hasNextElem = r0
            r0 = 0
            r4.nextElem = r0
        L20:
            return
        L21:
            throw r1
    }
}
