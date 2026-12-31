package com.chaquo.python.android;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public class PyApplication extends android.app.Application {
    public PyApplication() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.app.Application
    public void onCreate() {
            r1 = this;
            super.onCreate()
            com.chaquo.python.android.AndroidPlatform r0 = new com.chaquo.python.android.AndroidPlatform
            r0.<init>(r1)
            com.chaquo.python.Python.start(r0)
            return
    }
}
