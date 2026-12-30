package com.softworks.ytlite;
/* compiled from: SyncApplication.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, d2 = {"Lcom/softworks/ytlite/SyncApplication;", "Landroid/app/Application;", "()V", "createNotificationChannel", "", "onCreate", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class SyncApplication extends android.app.Application {
    public SyncApplication() {
            r0 = this;
            r0.<init>()
            return
    }

    private final void createNotificationChannel() {
            r7 = this;
            android.app.NotificationChannel r0 = new android.app.NotificationChannel
            r1 = 12
            byte[] r2 = new byte[r1]
            r2 = {x0076: FILL_ARRAY_DATA  , data: [86, -105, 126, -84, 25, -63, -93, 117, 75, -128, 117, -93} // fill-array
            r3 = 8
            byte[] r4 = new byte[r3]
            r4 = {x0080: FILL_ARRAY_DATA  , data: [37, -18, 16, -49, 70, -94, -53, 20} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)
            r4 = 4
            byte[] r4 = new byte[r4]
            r4 = {x0088: FILL_ARRAY_DATA  , data: [39, -22, -10, 19} // fill-array
            byte[] r5 = new byte[r3]
            r5 = {x008e: FILL_ARRAY_DATA  , data: [116, -109, -104, 112, -42, 91, 81, -49} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r5 = 3
            r0.<init>(r2, r4, r5)
            r2 = r0
            r4 = 0
            r5 = 15
            byte[] r5 = new byte[r5]
            r5 = {x0096: FILL_ARRAY_DATA  , data: [113, -123, 76, 125, -91, -94, -3, -125, 93, -128, 15, 101, -69, -66, -15} // fill-array
            byte[] r6 = new byte[r3]
            r6 = {x00a2: FILL_ARRAY_DATA  , data: [51, -28, 47, 22, -62, -48, -110, -10} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            r2.setDescription(r5)
            r5 = 0
            r2.setShowBadge(r5)
            r5 = 0
            r2.setSound(r5, r5)
            byte[] r1 = new byte[r1]
            r1 = {x00aa: FILL_ARRAY_DATA  , data: [-103, -21, -11, -90, -96, 85, -116, -91, -125, -19, -18, -95} // fill-array
            byte[] r2 = new byte[r3]
            r2 = {x00b4: FILL_ARRAY_DATA  , data: [-9, -124, -127, -49, -58, 60, -17, -60} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            java.lang.Object r1 = r7.getSystemService(r1)
            r2 = 68
            byte[] r2 = new byte[r2]
            r2 = {x00bc: FILL_ARRAY_DATA  , data: [-95, -34, 0, -123, 16, 89, 14, -100, -95, -60, 24, -55, 82, 95, 79, -111, -82, -40, 24, -55, 68, 85, 79, -100, -96, -59, 65, -121, 69, 86, 3, -46, -69, -46, 28, -116, 16, 91, 1, -106, -67, -60, 5, -115, 30, 91, 31, -126, -31, -27, 3, -99, 89, 92, 6, -111, -82, -33, 5, -122, 94, 119, 14, -100, -82, -52, 9, -101} // fill-array
            byte[] r3 = new byte[r3]
            r3 = {x00e2: FILL_ARRAY_DATA  , data: [-49, -85, 108, -23, 48, 58, 111, -14} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            android.app.NotificationManager r1 = (android.app.NotificationManager) r1
            r1.createNotificationChannel(r0)
            return
    }

    @Override // android.app.Application
    public void onCreate() {
            r1 = this;
            super.onCreate()
            r1.createNotificationChannel()     // Catch: java.lang.Throwable -> L7
            goto L8
        L7:
            r0 = move-exception
        L8:
            return
    }
}
