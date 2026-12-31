package com.chaquo.python;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public class GenericPlatform extends com.chaquo.python.Python.Platform {
    private java.lang.String mPath;

    public GenericPlatform() {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = "PYTHONPATH"
            java.lang.String r0 = java.lang.System.getenv(r0)
            r2.mPath = r0
            java.lang.String r0 = "java.vendor"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r1 = "android"
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L23
            java.lang.String r0 = "chaquopy_java"
            java.lang.System.loadLibrary(r0)
            return
        L23:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Cannot use GenericPlatform on Android. Call Python.start(new AndroidPlatform(context)) before using Python, or use PyApplication to do this automatically."
            r0.<init>(r1)
            throw r0
    }

    @Override // com.chaquo.python.Python.Platform
    public java.lang.String getPath() {
            r1 = this;
            java.lang.String r0 = r1.mPath
            return r0
    }

    public com.chaquo.python.GenericPlatform setPath(java.lang.String r1) {
            r0 = this;
            r0.mPath = r1
            return r0
    }
}
