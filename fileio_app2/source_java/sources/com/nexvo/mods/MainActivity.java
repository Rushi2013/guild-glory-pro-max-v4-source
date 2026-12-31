package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, d2 = {"Lcom/nexvo/mods/MainActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class MainActivity extends androidx.activity.ComponentActivity {
    public static final int $stable = 0;
    public static android.content.Context appCtx;

    static {
            return
    }

    public MainActivity() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            com.nexvo.mods.MainActivity.appCtx = r3
            com.nexvo.mods.NexvoInit.init(r3)
            boolean r4 = com.chaquo.python.Python.isStarted()     // Catch: java.lang.Throwable -> L1b
            if (r4 != 0) goto L1b
            com.chaquo.python.android.AndroidPlatform r4 = new com.chaquo.python.android.AndroidPlatform     // Catch: java.lang.Throwable -> L1b
            r0 = r3
            android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> L1b
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L1b
            com.chaquo.python.Python$Platform r4 = (com.chaquo.python.Python.Platform) r4     // Catch: java.lang.Throwable -> L1b
            com.chaquo.python.Python.start(r4)     // Catch: java.lang.Throwable -> L1b
        L1b:
            com.nexvo.mods.Integrity r4 = com.nexvo.mods.Integrity.INSTANCE
            r0 = r3
            android.content.Context r0 = (android.content.Context) r0
            boolean r4 = r4.isTampered(r0)
            if (r4 == 0) goto L2b
            com.nexvo.mods.Integrity r1 = com.nexvo.mods.Integrity.INSTANCE
            r1.startVibrateLoop(r0)
        L2b:
            r0 = r3
            androidx.activity.ComponentActivity r0 = (androidx.activity.ComponentActivity) r0
            com.nexvo.mods.MainActivity$onCreate$1 r1 = new com.nexvo.mods.MainActivity$onCreate$1
            r1.<init>(r4)
            r4 = -181869104(0xfffffffff528e5d0, float:-2.1410328E32)
            r2 = 1
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r4, r2, r1)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r1 = 0
            androidx.activity.compose.ComponentActivityKt.setContent$default(r0, r1, r4, r2, r1)
            return
    }
}
