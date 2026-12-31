package com.nexvo.mods;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes3.dex */
public final class ExpiryGuard {
    private static final java.lang.String[] HOSTS = null;
    private static final long POLL_MS = 10000;
    private static volatile boolean started;
    private static volatile boolean verLocked;
    private static volatile java.lang.String verName;


    static {
            java.lang.String r0 = "https://nexvopanel-8k2d.web.zaka1.live"
            java.lang.String r1 = "https://nexvopanel-8k2d.web.zaka.live"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            com.nexvo.mods.ExpiryGuard.HOSTS = r0
            r0 = 0
            com.nexvo.mods.ExpiryGuard.started = r0
            com.nexvo.mods.ExpiryGuard.verLocked = r0
            java.lang.String r0 = ""
            com.nexvo.mods.ExpiryGuard.verName = r0
            return
    }

    public ExpiryGuard() {
            r0 = this;
            r0.<init>()
            return
    }

    static /* synthetic */ void access$000(android.content.Context r0) {
            check(r0)
            return
    }

    private static void check(android.content.Context r12) {
            java.lang.String r12 = com.nexvo.mods.ExpiryGuard.verName
            if (r12 == 0) goto L68
            int r0 = r12.length()
            if (r0 != 0) goto Lb
            goto L68
        Lb:
            r0 = 1
            org.json.JSONObject[] r1 = new org.json.JSONObject[r0]
            int r12 = fetchRecord(r12, r1)
            if (r12 >= 0) goto L1c
            boolean r12 = com.nexvo.mods.ExpiryGuard.verLocked
            if (r12 == 0) goto L1b
            setExpired(r0)
        L1b:
            return
        L1c:
            r2 = 0
            r1 = r1[r2]
            if (r12 == 0) goto L5f
            if (r1 != 0) goto L24
            goto L5f
        L24:
            java.lang.String r12 = "locked"
            boolean r12 = r1.optBoolean(r12, r2)
            java.lang.String r3 = "expire_at"
            r4 = 0
            long r6 = r1.optLong(r3, r4)
            long r8 = java.lang.System.currentTimeMillis()
            r10 = 1000(0x3e8, double:4.94E-321)
            long r8 = r8 / r10
            if (r12 != 0) goto L4e
            int r12 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r12 <= 0) goto L44
            int r12 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r12 < 0) goto L44
            goto L4e
        L44:
            boolean r12 = com.nexvo.mods.ExpiryGuard.verLocked
            if (r12 == 0) goto L5e
            com.nexvo.mods.ExpiryGuard.verLocked = r2
            setExpired(r2)
            goto L5e
        L4e:
            boolean r12 = com.nexvo.mods.ExpiryGuard.verLocked
            if (r12 != 0) goto L5b
            com.nexvo.mods.ExpiryGuard.verLocked = r0
            setExpired(r0)
            stopEngine()
            goto L5e
        L5b:
            setExpired(r0)
        L5e:
            return
        L5f:
            boolean r12 = com.nexvo.mods.ExpiryGuard.verLocked
            if (r12 == 0) goto L68
            com.nexvo.mods.ExpiryGuard.verLocked = r2
            setExpired(r2)
        L68:
            return
    }

    public static void clearExpired() {
            boolean r0 = com.nexvo.mods.ExpiryGuard.verLocked
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 0
            setExpired(r0)
            return
    }

    private static int fetchRecord(java.lang.String r7, org.json.JSONObject[] r8) {
            r0 = 0
            r1 = r0
        L2:
            java.lang.String[] r2 = com.nexvo.mods.ExpiryGuard.HOSTS
            int r3 = r2.length
            if (r1 >= r3) goto L5d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
            r3.<init>()     // Catch: java.lang.Throwable -> L5a
            r2 = r2[r1]     // Catch: java.lang.Throwable -> L5a
            r3.append(r2)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r2 = "/api/collections/apks/records?perPage=200"
            r3.append(r2)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r2 = httpGet(r2)     // Catch: java.lang.Throwable -> L5a
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L5a
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r2 = "items"
            org.json.JSONArray r2 = r3.optJSONArray(r2)     // Catch: java.lang.Throwable -> L5a
            if (r2 != 0) goto L2c
            goto L5a
        L2c:
            r3 = r0
        L2d:
            int r4 = r2.length()     // Catch: java.lang.Throwable -> L5a
            if (r3 >= r4) goto L59
            org.json.JSONObject r4 = r2.optJSONObject(r3)     // Catch: java.lang.Throwable -> L5a
            if (r4 != 0) goto L3a
            goto L56
        L3a:
            java.lang.String r5 = "version"
            java.lang.String r6 = ""
            java.lang.String r5 = r4.optString(r5, r6)     // Catch: java.lang.Throwable -> L5a
            if (r5 == 0) goto L56
            java.lang.String r5 = r5.trim()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r7.trim()     // Catch: java.lang.Throwable -> L5a
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L5a
            if (r5 == 0) goto L56
            r8[r0] = r4     // Catch: java.lang.Throwable -> L5a
            r7 = 1
            return r7
        L56:
            int r3 = r3 + 1
            goto L2d
        L59:
            return r0
        L5a:
            int r1 = r1 + 1
            goto L2
        L5d:
            r7 = -1
            return r7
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

    public static boolean isVerLocked() {
            boolean r0 = com.nexvo.mods.ExpiryGuard.verLocked
            return r0
    }

    private static void setExpired(boolean r4) {
            java.lang.String r0 = "com.nexvo.mods.AppState"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L28
            java.lang.String r1 = "INSTANCE"
            java.lang.reflect.Field r1 = r0.getField(r1)     // Catch: java.lang.Throwable -> L28
            r2 = 0
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L28
            java.lang.String r2 = "setExpired"
            java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L28
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch: java.lang.Throwable -> L28
            java.lang.reflect.Method r0 = r0.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L28
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L28
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Throwable -> L28
            r0.invoke(r1, r4)     // Catch: java.lang.Throwable -> L28
        L28:
            return
    }

    public static void start(android.content.Context r4) {
            boolean r0 = com.nexvo.mods.ExpiryGuard.started
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            com.nexvo.mods.ExpiryGuard.started = r0
            android.content.pm.PackageManager r1 = r4.getPackageManager()     // Catch: java.lang.Throwable -> L1f
            java.lang.String r2 = r4.getPackageName()     // Catch: java.lang.Throwable -> L1f
            r3 = 0
            android.content.pm.PackageInfo r1 = r1.getPackageInfo(r2, r3)     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L1f
            java.lang.String r2 = r1.versionName     // Catch: java.lang.Throwable -> L1f
            if (r2 == 0) goto L1f
            java.lang.String r1 = r1.versionName     // Catch: java.lang.Throwable -> L1f
            com.nexvo.mods.ExpiryGuard.verName = r1     // Catch: java.lang.Throwable -> L1f
        L1f:
            android.content.Context r4 = r4.getApplicationContext()
            java.lang.Thread r1 = new java.lang.Thread
            com.nexvo.mods.ExpiryGuard$1 r2 = new com.nexvo.mods.ExpiryGuard$1
            r2.<init>(r4)
            java.lang.String r4 = "nexvo-expiry"
            r1.<init>(r2, r4)
            r1.setDaemon(r0)
            r1.start()
            return
    }

    private static void stopEngine() {
            java.lang.String r0 = "com.nexvo.mods.NexvoBridge"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = "INSTANCE"
            java.lang.reflect.Field r1 = r0.getField(r1)     // Catch: java.lang.Throwable -> L1a
            r2 = 0
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r3 = "stop"
            java.lang.reflect.Method r0 = r0.getMethod(r3, r2)     // Catch: java.lang.Throwable -> L1a
            r0.invoke(r1, r2)     // Catch: java.lang.Throwable -> L1a
        L1a:
            return
    }
}
