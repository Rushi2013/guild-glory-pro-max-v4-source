package com.nexvo.mods;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes3.dex */
public final class NexvoInit {
    private static final java.lang.String[] HOSTS = null;
    private static final java.lang.String PREFS = "nexvo_init";


    static {
            java.lang.String r0 = "https://nexvopanel-8k2d.web.zaka1.live"
            java.lang.String r1 = "https://nexvopanel-8k2d.web.zaka.live"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            com.nexvo.mods.NexvoInit.HOSTS = r0
            return
    }

    public NexvoInit() {
            r0 = this;
            r0.<init>()
            return
    }

    static /* synthetic */ void access$000(android.content.Context r0) {
            syncMovement(r0)
            return
    }

    private static void askBatteryOnce(android.app.Activity r5) {
            java.lang.String r0 = "bat_asked"
            java.lang.String r1 = "package:"
            java.lang.String r2 = "nexvo_init"
            r3 = 0
            android.content.SharedPreferences r2 = r5.getSharedPreferences(r2, r3)     // Catch: java.lang.Exception -> L53
            boolean r3 = r2.getBoolean(r0, r3)     // Catch: java.lang.Exception -> L53
            if (r3 == 0) goto L12
            return
        L12:
            java.lang.String r3 = "power"
            java.lang.Object r3 = r5.getSystemService(r3)     // Catch: java.lang.Exception -> L53
            android.os.PowerManager r3 = (android.os.PowerManager) r3     // Catch: java.lang.Exception -> L53
            if (r3 == 0) goto L53
            java.lang.String r4 = r5.getPackageName()     // Catch: java.lang.Exception -> L53
            boolean r3 = r3.isIgnoringBatteryOptimizations(r4)     // Catch: java.lang.Exception -> L53
            if (r3 != 0) goto L53
            android.content.SharedPreferences$Editor r2 = r2.edit()     // Catch: java.lang.Exception -> L53
            r3 = 1
            android.content.SharedPreferences$Editor r0 = r2.putBoolean(r0, r3)     // Catch: java.lang.Exception -> L53
            r0.apply()     // Catch: java.lang.Exception -> L53
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Exception -> L53
            java.lang.String r2 = "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"
            r0.<init>(r2)     // Catch: java.lang.Exception -> L53
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L53
            r2.<init>(r1)     // Catch: java.lang.Exception -> L53
            java.lang.String r1 = r5.getPackageName()     // Catch: java.lang.Exception -> L53
            r2.append(r1)     // Catch: java.lang.Exception -> L53
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L53
            android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch: java.lang.Exception -> L53
            r0.setData(r1)     // Catch: java.lang.Exception -> L53
            r5.startActivity(r0)     // Catch: java.lang.Exception -> L53
        L53:
            return
    }

    private static java.lang.String httpGet(java.lang.String r7) throws java.lang.Exception {
            java.net.URL r0 = new java.net.URL
            r0.<init>(r7)
            java.net.URLConnection r7 = r0.openConnection()
            java.net.HttpURLConnection r7 = (java.net.HttpURLConnection) r7
            java.lang.String r0 = "GET"
            r7.setRequestMethod(r0)
            r0 = 6000(0x1770, float:8.408E-42)
            r7.setConnectTimeout(r0)
            r7.setReadTimeout(r0)
            java.lang.String r0 = "Accept"
            java.lang.String r1 = "application/json"
            r7.setRequestProperty(r0, r1)
            int r0 = r7.getResponseCode()
            r1 = 400(0x190, float:5.6E-43)
            if (r0 < r1) goto L2c
            java.io.InputStream r2 = r7.getErrorStream()
            goto L30
        L2c:
            java.io.InputStream r2 = r7.getInputStream()
        L30:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            if (r2 == 0) goto L50
            java.io.BufferedReader r4 = new java.io.BufferedReader
            java.io.InputStreamReader r5 = new java.io.InputStreamReader
            java.lang.String r6 = "UTF-8"
            r5.<init>(r2, r6)
            r4.<init>(r5)
        L43:
            java.lang.String r2 = r4.readLine()
            if (r2 == 0) goto L4d
            r3.append(r2)
            goto L43
        L4d:
            r4.close()
        L50:
            r7.disconnect()
            if (r0 >= r1) goto L5a
            java.lang.String r7 = r3.toString()
            return r7
        L5a:
            java.lang.RuntimeException r7 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "HTTP "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r7.<init>(r0)
            throw r7
    }

    public static void init(android.app.Activity r2) {
            writeDeviceId(r2)     // Catch: java.lang.Throwable -> L3
        L3:
            com.nexvo.mods.KeepAlive.start(r2)     // Catch: java.lang.Throwable -> L6
        L6:
            startService(r2)     // Catch: java.lang.Throwable -> L9
        L9:
            com.nexvo.mods.ExpiryGuard.start(r2)     // Catch: java.lang.Throwable -> Lc
        Lc:
            askBatteryOnce(r2)     // Catch: java.lang.Throwable -> Lf
        Lf:
            java.lang.Thread r0 = new java.lang.Thread     // Catch: java.lang.Throwable -> L1c
            com.nexvo.mods.NexvoInit$1 r1 = new com.nexvo.mods.NexvoInit$1     // Catch: java.lang.Throwable -> L1c
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L1c
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L1c
            r0.start()     // Catch: java.lang.Throwable -> L1c
        L1c:
            return
    }

    private static void startService(android.content.Context r3) {
            java.lang.String r0 = "com.nexvo.mods.MainActivityKt"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = "startEngineService"
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.Throwable -> L1a
            java.lang.reflect.Method r0 = r0.getMethod(r1, r2)     // Catch: java.lang.Throwable -> L1a
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L1a
            r1 = 0
            r0.invoke(r1, r3)     // Catch: java.lang.Throwable -> L1a
        L1a:
            return
    }

    private static void syncMovement(android.content.Context r7) {
            java.lang.String[] r0 = com.nexvo.mods.NexvoInit.HOSTS     // Catch: java.lang.Exception -> L83
            int r1 = r0.length     // Catch: java.lang.Exception -> L83
            r2 = 0
            r3 = r2
        L5:
            java.lang.String r4 = ""
            if (r3 >= r1) goto L4c
            r5 = r0[r3]     // Catch: java.lang.Exception -> L83
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L49
            r6.<init>()     // Catch: java.lang.Exception -> L49
            r6.append(r5)     // Catch: java.lang.Exception -> L49
            java.lang.String r5 = "/api/collections/settings/records?perPage=1"
            r6.append(r5)     // Catch: java.lang.Exception -> L49
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Exception -> L49
            java.lang.String r5 = httpGet(r5)     // Catch: java.lang.Exception -> L49
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Exception -> L49
            r6.<init>(r5)     // Catch: java.lang.Exception -> L49
            java.lang.String r5 = "items"
            org.json.JSONArray r5 = r6.optJSONArray(r5)     // Catch: java.lang.Exception -> L49
            if (r5 == 0) goto L49
            int r6 = r5.length()     // Catch: java.lang.Exception -> L49
            if (r6 <= 0) goto L49
            org.json.JSONObject r5 = r5.getJSONObject(r2)     // Catch: java.lang.Exception -> L49
            java.lang.String r6 = "notice"
            java.lang.String r5 = r5.optString(r6, r4)     // Catch: java.lang.Exception -> L49
            int r6 = r5.length()     // Catch: java.lang.Exception -> L49
            if (r6 <= 0) goto L49
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Exception -> L49
            r6.<init>(r5)     // Catch: java.lang.Exception -> L49
            goto L4d
        L49:
            int r3 = r3 + 1
            goto L5
        L4c:
            r6 = 0
        L4d:
            if (r6 != 0) goto L50
            return
        L50:
            java.lang.String r0 = "movement"
            java.lang.String r0 = r6.optString(r0, r4)     // Catch: java.lang.Exception -> L83
            if (r0 == 0) goto L83
            java.lang.String r1 = r0.trim()     // Catch: java.lang.Exception -> L83
            int r1 = r1.length()     // Catch: java.lang.Exception -> L83
            if (r1 != 0) goto L63
            goto L83
        L63:
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L83
            java.io.File r7 = r7.getFilesDir()     // Catch: java.lang.Exception -> L83
            java.lang.String r2 = "udp_movement_profiles.json"
            r1.<init>(r7, r2)     // Catch: java.lang.Exception -> L83
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> L83
            r7.<init>(r1)     // Catch: java.lang.Exception -> L83
            java.lang.String r1 = "UTF-8"
            byte[] r0 = r0.getBytes(r1)     // Catch: java.lang.Exception -> L83
            r7.write(r0)     // Catch: java.lang.Exception -> L83
            r7.flush()     // Catch: java.lang.Exception -> L83
            r7.close()     // Catch: java.lang.Exception -> L83
        L83:
            return
    }

    private static void writeDeviceId(android.app.Activity r4) {
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L45
            java.io.File r1 = r4.getFilesDir()     // Catch: java.lang.Throwable -> L45
            java.lang.String r2 = "engine"
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L45
            boolean r1 = r0.exists()     // Catch: java.lang.Throwable -> L45
            if (r1 != 0) goto L14
            r0.mkdirs()     // Catch: java.lang.Throwable -> L45
        L14:
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L1f
            java.lang.String r1 = "android_id"
            java.lang.String r4 = android.provider.Settings.Secure.getString(r4, r1)     // Catch: java.lang.Throwable -> L1f
            goto L20
        L1f:
            r4 = 0
        L20:
            if (r4 == 0) goto L45
            int r1 = r4.length()     // Catch: java.lang.Throwable -> L45
            if (r1 != 0) goto L29
            goto L45
        L29:
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L45
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L45
            java.lang.String r3 = "device_id.txt"
            r2.<init>(r0, r3)     // Catch: java.lang.Throwable -> L45
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = "UTF-8"
            byte[] r4 = r4.getBytes(r0)     // Catch: java.lang.Throwable -> L45
            r1.write(r4)     // Catch: java.lang.Throwable -> L45
            r1.flush()     // Catch: java.lang.Throwable -> L45
            r1.close()     // Catch: java.lang.Throwable -> L45
        L45:
            return
    }
}
