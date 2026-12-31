package com.chaquo.python;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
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
    public java.lang.Object invoke(java.lang.Object r5, java.lang.reflect.Method r6, java.lang.Object[] r7) throws java.lang.Throwable {
            r4 = this;
            java.lang.String r0 = r6.getName()
            r0.hashCode()
            int r1 = r0.hashCode()
            r2 = 0
            r3 = -1
            switch(r1) {
                case -983358751: goto L27;
                case 1251498965: goto L1c;
                case 1251991385: goto L11;
                default: goto L10;
            }
        L10:
            goto L31
        L11:
            java.lang.String r1 = "_chaquopyGetType"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L1a
            goto L31
        L1a:
            r3 = 2
            goto L31
        L1c:
            java.lang.String r1 = "_chaquopyGetDict"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L25
            goto L31
        L25:
            r3 = 1
            goto L31
        L27:
            java.lang.String r1 = "_chaquopySetDict"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L30
            goto L31
        L30:
            r3 = r2
        L31:
            r1 = 0
            switch(r3) {
                case 0: goto L53;
                case 1: goto L50;
                case 2: goto L4d;
                default: goto L35;
            }
        L35:
            com.chaquo.python.PyObject r5 = com.chaquo.python.PyObject.fromJava(r5)
            if (r7 != 0) goto L3d
            java.lang.Object[] r7 = new java.lang.Object[r2]
        L3d:
            com.chaquo.python.PyObject r5 = r5.callAttrThrows(r0, r7)
            if (r5 != 0) goto L44
            goto L4c
        L44:
            java.lang.Class r6 = r6.getReturnType()
            java.lang.Object r1 = r5.toJava(r6)
        L4c:
            return r1
        L4d:
            com.chaquo.python.PyObject r5 = r4.type
            return r5
        L50:
            com.chaquo.python.PyObject r5 = r4.dict
            return r5
        L53:
            r5 = r7[r2]
            com.chaquo.python.PyObject r5 = (com.chaquo.python.PyObject) r5
            r4.dict = r5
            return r1
    }
}
