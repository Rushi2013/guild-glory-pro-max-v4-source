package com.guild.glory.updated.dbs3.engine;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class EngineSpoofContext extends android.content.ContextWrapper {
    public static final int $stable = 8;
    private final com.guild.glory.updated.dbs3.engine.EnginePackageManager packageManager;
    private final r1.InterfaceC0862d spoofResources$delegate;

    public EngineSpoofContext(android.content.Context r3, byte[] r4) {
            r2 = this;
            java.lang.String r0 = "base"
            D1.i.e(r3, r0)
            java.lang.String r0 = "certDer"
            D1.i.e(r4, r0)
            r2.<init>(r3)
            o1.T r0 = new o1.T
            r1 = 2
            r0.<init>(r1, r3)
            r1.k r3 = Y.h.z(r0)
            r2.spoofResources$delegate = r3
            com.guild.glory.updated.dbs3.engine.EnginePackageManager r3 = new com.guild.glory.updated.dbs3.engine.EnginePackageManager
            r3.<init>(r4)
            r2.packageManager = r3
            return
    }

    public static /* synthetic */ p1.C0722v a(android.content.Context r0) {
            p1.v r0 = spoofResources_delegate$lambda$0(r0)
            return r0
    }

    private final android.content.res.Resources getSpoofResources() {
            r1 = this;
            r1.d r0 = r1.spoofResources$delegate
            java.lang.Object r0 = r0.getValue()
            android.content.res.Resources r0 = (android.content.res.Resources) r0
            return r0
    }

    private static final p1.C0722v spoofResources_delegate$lambda$0(android.content.Context r4) {
            android.content.res.Resources r0 = r4.getResources()
            p1.v r1 = new p1.v
            android.content.res.AssetManager r4 = r4.getAssets()
            java.lang.String r2 = "getAssets(...)"
            D1.i.d(r4, r2)
            android.util.DisplayMetrics r2 = r0.getDisplayMetrics()
            java.lang.String r3 = "getDisplayMetrics(...)"
            D1.i.d(r2, r3)
            android.content.res.Configuration r0 = r0.getConfiguration()
            java.lang.String r3 = "getConfiguration(...)"
            D1.i.d(r0, r3)
            r1.<init>(r4, r2, r0)
            return r1
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public android.content.pm.PackageManager getPackageManager() {
            r1 = this;
            com.guild.glory.updated.dbs3.engine.EnginePackageManager r0 = r1.packageManager
            return r0
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public java.lang.String getPackageName() {
            r1 = this;
            java.lang.String r0 = "com.mroppy.guildglory"
            return r0
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public android.content.res.Resources getResources() {
            r1 = this;
            android.content.res.Resources r0 = r1.getSpoofResources()
            return r0
    }
}
