package com.chaquo.python;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
class PyMap extends java.util.AbstractMap<com.chaquo.python.PyObject, com.chaquo.python.PyObject> {
    private final com.chaquo.python.MethodCache methods;
    private final com.chaquo.python.PyObject obj;

    /* renamed from: com.chaquo.python.PyMap$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
    public class AnonymousClass1 extends java.util.AbstractSet<java.util.Map.Entry<com.chaquo.python.PyObject, com.chaquo.python.PyObject>> {
        final /* synthetic */ com.chaquo.python.PyMap this$0;


        public AnonymousClass1(com.chaquo.python.PyMap r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
                r2 = this;
                com.chaquo.python.PyMap r0 = r2.this$0
                com.chaquo.python.MethodCache r0 = com.chaquo.python.PyMap.access$000(r0)
                java.lang.String r1 = "clear"
                com.chaquo.python.PyObject r0 = r0.get(r1)
                r1 = 0
                java.lang.Object[] r1 = new java.lang.Object[r1]
                r0.call(r1)
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<java.util.Map.Entry<com.chaquo.python.PyObject, com.chaquo.python.PyObject>> iterator() {
                r2 = this;
                com.chaquo.python.PyMap$1$1 r0 = new com.chaquo.python.PyMap$1$1
                com.chaquo.python.PyMap r1 = r2.this$0
                com.chaquo.python.MethodCache r1 = com.chaquo.python.PyMap.access$000(r1)
                r0.<init>(r2, r1)
                return r0
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
                r2 = this;
                com.chaquo.python.PyMap r0 = r2.this$0
                com.chaquo.python.MethodCache r0 = com.chaquo.python.PyMap.access$000(r0)
                java.lang.String r1 = "__len__"
                com.chaquo.python.PyObject r0 = r0.get(r1)
                r1 = 0
                java.lang.Object[] r1 = new java.lang.Object[r1]
                com.chaquo.python.PyObject r0 = r0.call(r1)
                int r0 = r0.toInt()
                return r0
        }
    }

    public PyMap(com.chaquo.python.PyObject r2) {
            r1 = this;
            r1.<init>()
            r1.obj = r2
            com.chaquo.python.MethodCache r0 = new com.chaquo.python.MethodCache
            r0.<init>(r2)
            r1.methods = r0
            java.lang.String r2 = "__contains__"
            r0.get(r2)
            java.lang.String r2 = "__getitem__"
            r0.get(r2)
            java.lang.String r2 = "__iter__"
            r0.get(r2)
            java.lang.String r2 = "__len__"
            r0.get(r2)
            return
    }

    public static /* synthetic */ com.chaquo.python.MethodCache access$000(com.chaquo.python.PyMap r0) {
            com.chaquo.python.MethodCache r0 = r0.methods
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(java.lang.Object r3) {
            r2 = this;
            com.chaquo.python.MethodCache r0 = r2.methods
            java.lang.String r1 = "__contains__"
            com.chaquo.python.PyObject r0 = r0.get(r1)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            com.chaquo.python.PyObject r3 = r0.call(r3)
            boolean r3 = r3.toBoolean()
            return r3
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<java.util.Map.Entry<com.chaquo.python.PyObject, com.chaquo.python.PyObject>> entrySet() {
            r1 = this;
            com.chaquo.python.PyMap$1 r0 = new com.chaquo.python.PyMap$1
            r0.<init>(r1)
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public com.chaquo.python.PyObject get(java.lang.Object r3) {
            r2 = this;
            com.chaquo.python.MethodCache r0 = r2.methods     // Catch: com.chaquo.python.PyException -> L11
            java.lang.String r1 = "__getitem__"
            com.chaquo.python.PyObject r0 = r0.get(r1)     // Catch: com.chaquo.python.PyException -> L11
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: com.chaquo.python.PyException -> L11
            com.chaquo.python.PyObject r3 = r0.call(r3)     // Catch: com.chaquo.python.PyException -> L11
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

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ java.lang.Object get(java.lang.Object r1) {
            r0 = this;
            com.chaquo.python.PyObject r1 = r0.get(r1)
            return r1
    }

    public com.chaquo.python.PyObject put(com.chaquo.python.PyObject r4, com.chaquo.python.PyObject r5) {
            r3 = this;
            com.chaquo.python.PyObject r0 = r3.get(r4)
            com.chaquo.python.MethodCache r1 = r3.methods
            java.lang.String r2 = "__setitem__"
            com.chaquo.python.PyObject r1 = r1.get(r2)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}
            r1.call(r4)
            return r0
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ java.lang.Object put(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            com.chaquo.python.PyObject r1 = (com.chaquo.python.PyObject) r1
            com.chaquo.python.PyObject r2 = (com.chaquo.python.PyObject) r2
            com.chaquo.python.PyObject r1 = r0.put(r1, r2)
            return r1
    }

    @Override // java.util.AbstractMap, java.util.Map
    public com.chaquo.python.PyObject remove(java.lang.Object r3) {
            r2 = this;
            com.chaquo.python.MethodCache r0 = r2.methods
            java.lang.String r1 = "pop"
            com.chaquo.python.PyObject r0 = r0.get(r1)
            r1 = 0
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r1}
            com.chaquo.python.PyObject r3 = r0.call(r3)
            return r3
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ java.lang.Object remove(java.lang.Object r1) {
            r0 = this;
            com.chaquo.python.PyObject r1 = r0.remove(r1)
            return r1
    }
}
