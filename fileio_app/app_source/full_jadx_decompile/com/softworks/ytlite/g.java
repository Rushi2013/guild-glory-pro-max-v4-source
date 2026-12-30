package com.softworks.ytlite;
/* compiled from: g.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\u000b"}, d2 = {"Lcom/softworks/ytlite/g;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "startServiceAndScheduleAlarm", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class g extends android.content.BroadcastReceiver {
    public static final com.softworks.ytlite.g.Companion Companion = null;
    private static final java.lang.String TAG = null;

    /* compiled from: g.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/softworks/ytlite/g$Companion;", "", "()V", "TAG", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = 4
            r0[r1] = r2
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x001e: FILL_ARRAY_DATA  , data: [99, -39, -16, 71, -3, -78, 9, 17} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.g.TAG = r0
            com.softworks.ytlite.g$Companion r0 = new com.softworks.ytlite.g$Companion
            r1 = 0
            r0.<init>(r1)
            com.softworks.ytlite.g.Companion = r0
            return
    }

    public g() {
            r0 = this;
            r0.<init>()
            return
    }

    private final void startServiceAndScheduleAlarm(android.content.Context r9) {
            r8 = this;
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> L8
            boolean r0 = r0.ensureActive(r9)     // Catch: java.lang.Throwable -> L8
            goto Lb
        L8:
            r0 = move-exception
            r1 = 0
            r0 = r1
        Lb:
            r1 = 8
            if (r0 == 0) goto L3b
            android.content.Intent r2 = new android.content.Intent
            java.lang.Class<com.softworks.ytlite.e> r3 = com.softworks.ytlite.e.class
            r2.<init>(r9, r3)
            r9.startForegroundService(r2)     // Catch: java.lang.Exception -> L1d
            goto L50
        L1d:
            r3 = move-exception
            java.lang.String r4 = com.softworks.ytlite.g.TAG
            java.lang.String r5 = r3.getMessage()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "startForegroundService failed: "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r5 = r6.append(r5)
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r4, r5)
            goto L50
        L3b:
            java.lang.String r2 = com.softworks.ytlite.g.TAG
            r3 = 50
            byte[] r3 = new byte[r3]
            r3 = {x006e: FILL_ARRAY_DATA  , data: [125, 21, -108, 89, -119, 79, 93, 93, 121, 31, -123, 88, -119, -49, -79, -95, 58, 22, -113, 83, -35, 2, 68, 92, 118, 27, -125, 87, -119, 94, 84, 64, 108, 29, -125, 89, -119, 94, 69, 83, 104, 0, -64, 79, -62, 68, 65, 66, 127, 16} // fill-array
            byte[] r4 = new byte[r1]
            r4 = {x008c: FILL_ARRAY_DATA  , data: [26, 116, -32, 60, -87, 45, 49, 50} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            android.util.Log.i(r2, r3)
        L50:
            com.softworks.ytlite.f$Companion r2 = com.softworks.ytlite.f.Companion     // Catch: java.lang.Exception -> L56
            r2.schedule(r9)     // Catch: java.lang.Exception -> L56
            goto L57
        L56:
            r2 = move-exception
        L57:
            java.lang.String r2 = com.softworks.ytlite.g.TAG
            r3 = 33
            byte[] r3 = new byte[r3]
            r3 = {x0094: FILL_ARRAY_DATA  , data: [112, -87, -128, 45, 21, 19, -11, -90, 117, -76, -126, 58, 32, 46, -12, -121, 96, -75, -124, 59, 20, 44, -11, -107, 111, -68, -109, 50, 65, 36, -1, -70, 102} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00aa: FILL_ARRAY_DATA  , data: [3, -35, -31, 95, 97, 64, -112, -44} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)
            android.util.Log.i(r2, r1)
            return
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context r5, android.content.Intent r6) {
            r4 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x00d6: FILL_ARRAY_DATA  , data: [-100, 16, 68, 118, 76, -47, -48} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x00de: FILL_ARRAY_DATA  , data: [-1, 127, 42, 2, 41, -87, -92, 92} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x00e6: FILL_ARRAY_DATA  , data: [88, -79, -57, 123, -72, 105} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x00ee: FILL_ARRAY_DATA  , data: [49, -33, -77, 30, -42, 29, 86, 20} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = r6.getAction()
            if (r0 != 0) goto L2d
            return
        L2d:
            int r2 = r0.hashCode()
            switch(r2) {
                case -1787487905: goto L99;
                case 798292259: goto L82;
                case 823795052: goto L36;
                default: goto L34;
            }
        L34:
            goto Lc7
        L36:
            r2 = 34
            byte[] r2 = new byte[r2]
            r2 = {x00f6: FILL_ARRAY_DATA  , data: [-64, -35, -17, 20, 62, 10, 29, 29, -56, -35, -1, 3, 63, 23, 87, 82, -62, -57, -30, 9, 63, 77, 44, 96, -28, -31, -44, 54, 3, 38, 42, 118, -17, -25} // fill-array
            byte[] r3 = new byte[r1]
            r3 = {x010c: FILL_ARRAY_DATA  , data: [-95, -77, -117, 102, 81, 99, 121, 51} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L4d
            goto L34
        L4d:
            com.softworks.ytlite.e$Companion r2 = com.softworks.ytlite.e.Companion
            boolean r2 = r2.isRunning()
            r3 = 46
            if (r2 != 0) goto L6e
            java.lang.String r2 = com.softworks.ytlite.g.TAG
            byte[] r3 = new byte[r3]
            r3 = {x0114: FILL_ARRAY_DATA  , data: [-73, 27, -120, -10, 34, 105, 27, 49, -79, 13, -125, -16, 93, -37, -55, -25, -62, 59, -88, -42, 11, 80, 42, 17, -62, 38, -94, -48, 93, 75, 60, 26, -116, 33, -93, -61, 81, 25, 58, 0, -125, 58, -71, -51, 19, 94} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0130: FILL_ARRAY_DATA  , data: [-30, 72, -51, -92, 125, 57, 73, 116} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)
            android.util.Log.i(r2, r1)
            r4.startServiceAndScheduleAlarm(r5)
            goto Lc7
        L6e:
            java.lang.String r2 = com.softworks.ytlite.g.TAG
            byte[] r3 = new byte[r3]
            r3 = {x0138: FILL_ARRAY_DATA  , data: [-6, 66, -120, -47, -15, 65, 122, 24, -4, 84, -125, -41, -114, -13, -88, -50, -113, 98, -88, -15, -40, 120, 75, 56, -113, 112, -95, -15, -53, 112, 76, 36, -113, 99, -72, -19, -64, 120, 70, 58, -125, 49, -66, -24, -57, 97} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0154: FILL_ARRAY_DATA  , data: [-81, 17, -51, -125, -82, 17, 40, 93} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)
            android.util.Log.d(r2, r1)
            goto Lc7
        L82:
            r2 = 36
            byte[] r2 = new byte[r2]
            r2 = {x015c: FILL_ARRAY_DATA  , data: [67, 116, -77, -61, 18, -25, -121, -20, 75, 116, -93, -44, 19, -6, -51, -93, 65, 110, -66, -34, 19, -96, -95, -115, 109, 78, -120, -14, 50, -61, -77, -114, 103, 78, -110, -11} // fill-array
            byte[] r3 = new byte[r1]
            r3 = {x0172: FILL_ARRAY_DATA  , data: [34, 26, -41, -79, 125, -114, -29, -62} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto Laf
            goto L34
        L99:
            r2 = 39
            byte[] r2 = new byte[r2]
            r2 = {x017a: FILL_ARRAY_DATA  , data: [-21, -111, -24, 2, 92, 111, 108, 118, -29, -111, -8, 21, 93, 114, 38, 57, -23, -117, -27, 31, 93, 40, 89, 13, -61, -68, -57, 50, 124, 73, 92, 7, -38, -80, -37, 53, 97, 73, 70} // fill-array
            byte[] r3 = new byte[r1]
            r3 = {x0192: FILL_ARRAY_DATA  , data: [-118, -1, -116, 112, 51, 6, 8, 88} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L34
        Laf:
            java.lang.String r2 = com.softworks.ytlite.g.TAG
            r3 = 29
            byte[] r3 = new byte[r3]
            r3 = {x019a: FILL_ARRAY_DATA  , data: [-24, 28, -71, 9, -68, -31, -26, -31, -38, 31, -77, 9, -7, -26, -87, 110, 42, -32, -10, 14, -24, -29, -5, -8, -61, 29, -79, 93, -7} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x01ae: FILL_ARRAY_DATA  , data: [-86, 115, -42, 125, -100, -126, -119, -116} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)
            android.util.Log.i(r2, r1)
            r4.startServiceAndScheduleAlarm(r5)
        Lc7:
            return
    }
}
