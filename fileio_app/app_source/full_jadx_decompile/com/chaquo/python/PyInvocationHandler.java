package com.chaquo.python;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class PyInvocationHandler implements java.lang.reflect.InvocationHandler {
    private com.chaquo.python.PyObject dict;
    private com.chaquo.python.PyObject type;

    public PyInvocationHandler(com.chaquo.python.PyObject r1) {
            r0 = this;
            r0.<init>()
            r0.type = r1
            return
    }

    @Override // java.lang.reflect.InvocationHandler
    public java.lang.Object invoke(java.lang.Object r6, java.lang.reflect.Method r7, java.lang.Object[] r8) {
            r5 = this;
            java.lang.String r0 = r7.getName()
            r0.getClass()
            r1 = 0
            r2 = 0
            r3 = -1
            int r4 = r0.hashCode()
            switch(r4) {
                case -983358751: goto L28;
                case 1251498965: goto L1d;
                case 1251991385: goto L12;
                default: goto L11;
            }
        L11:
            goto L32
        L12:
            java.lang.String r4 = "_chaquopyGetType"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L1b
            goto L32
        L1b:
            r3 = 2
            goto L32
        L1d:
            java.lang.String r4 = "_chaquopyGetDict"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L26
            goto L32
        L26:
            r3 = 1
            goto L32
        L28:
            java.lang.String r4 = "_chaquopySetDict"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L31
            goto L32
        L31:
            r3 = r2
        L32:
            switch(r3) {
                case 0: goto L53;
                case 1: goto L50;
                case 2: goto L4d;
                default: goto L35;
            }
        L35:
            com.chaquo.python.PyObject r6 = com.chaquo.python.PyObject.fromJava(r6)
            if (r8 != 0) goto L3d
            java.lang.Object[] r8 = new java.lang.Object[r2]
        L3d:
            com.chaquo.python.PyObject r6 = r6.callAttrThrows(r0, r8)
            if (r6 != 0) goto L44
            goto L4c
        L44:
            java.lang.Class r7 = r7.getReturnType()
            java.lang.Object r1 = r6.toJava(r7)
        L4c:
            return r1
        L4d:
            com.chaquo.python.PyObject r6 = r5.type
            return r6
        L50:
            com.chaquo.python.PyObject r6 = r5.dict
            return r6
        L53:
            r6 = r8[r2]
            com.chaquo.python.PyObject r6 = (com.chaquo.python.PyObject) r6
            r5.dict = r6
            return r1
    }
}
