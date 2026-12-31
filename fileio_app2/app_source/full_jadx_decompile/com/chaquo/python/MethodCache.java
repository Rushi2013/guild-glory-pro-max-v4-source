package com.chaquo.python;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
class MethodCache {
    private java.util.Map<java.lang.String, com.chaquo.python.PyObject> cache;
    private com.chaquo.python.PyObject obj;

    public MethodCache(com.chaquo.python.PyObject r2) {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.cache = r0
            r1.obj = r2
            return
    }

    public com.chaquo.python.PyObject get(java.lang.String r4) {
            r3 = this;
            java.util.Map<java.lang.String, com.chaquo.python.PyObject> r0 = r3.cache
            java.lang.Object r0 = r0.get(r4)
            com.chaquo.python.PyObject r0 = (com.chaquo.python.PyObject) r0
            if (r0 != 0) goto L34
            com.chaquo.python.PyObject r0 = r3.obj
            com.chaquo.python.PyObject r0 = r0.get(r4)
            if (r0 == 0) goto L18
            java.util.Map<java.lang.String, com.chaquo.python.PyObject> r1 = r3.cache
            r1.put(r4, r0)
            goto L34
        L18:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            com.chaquo.python.PyObject r1 = r3.obj
            com.chaquo.python.PyObject r1 = r1.type()
            java.lang.String r2 = "__name__"
            com.chaquo.python.PyObject r1 = r1.get(r2)
            java.lang.Object[] r4 = new java.lang.Object[]{r1, r4}
            java.lang.String r1 = "'%s' object has no attribute '%s'"
            java.lang.String r4 = java.lang.String.format(r1, r4)
            r0.<init>(r4)
            throw r0
        L34:
            return r0
    }
}
