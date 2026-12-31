package com.nexvo.mods;
/* compiled from: NexvoApi.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\u0005J&\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/nexvo/mods/NexvoApi;", "", "<init>", "()V", "BASE", "", "request", "method", "path", "body", "deviceId", "ctx", "Landroid/content/Context;", "fetchCfg", "Lcom/nexvo/mods/Cfg;", "findDevice", "Lcom/nexvo/mods/DevInfo;", "register", "", "deviceName", "model", "appVer", "beat", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class NexvoApi {
    public static final int $stable = 0;
    public static final java.lang.String BASE = "https://nexvopanel-8k2d.web.zaka1.live";
    public static final com.nexvo.mods.NexvoApi INSTANCE = null;

    static {
            com.nexvo.mods.NexvoApi r0 = new com.nexvo.mods.NexvoApi
            r0.<init>()
            com.nexvo.mods.NexvoApi.INSTANCE = r0
            return
    }

    private NexvoApi() {
            r0 = this;
            r0.<init>()
            return
    }

    private final java.lang.String request(java.lang.String r6, java.lang.String r7, java.lang.String r8) {
            r5 = this;
            java.lang.String r0 = "application/json"
            java.lang.String r1 = "https://nexvopanel-8k2d.web.zaka1.live"
            r2 = 0
            java.net.URL r3 = new java.net.URL     // Catch: java.lang.Throwable -> Lb9 java.lang.Exception -> Lc0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb9 java.lang.Exception -> Lc0
            r4.<init>(r1)     // Catch: java.lang.Throwable -> Lb9 java.lang.Exception -> Lc0
            java.lang.StringBuilder r7 = r4.append(r7)     // Catch: java.lang.Throwable -> Lb9 java.lang.Exception -> Lc0
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lb9 java.lang.Exception -> Lc0
            r3.<init>(r7)     // Catch: java.lang.Throwable -> Lb9 java.lang.Exception -> Lc0
            java.net.URLConnection r7 = r3.openConnection()     // Catch: java.lang.Throwable -> Lb9 java.lang.Exception -> Lc0
            java.lang.String r1 = "null cannot be cast to non-null type java.net.HttpURLConnection"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r1)     // Catch: java.lang.Throwable -> Lb9 java.lang.Exception -> Lc0
            java.net.HttpURLConnection r7 = (java.net.HttpURLConnection) r7     // Catch: java.lang.Throwable -> Lb9 java.lang.Exception -> Lc0
            r7.setRequestMethod(r6)     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            r6 = 8000(0x1f40, float:1.121E-41)
            r7.setConnectTimeout(r6)     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            r7.setReadTimeout(r6)     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            java.lang.String r6 = "Accept"
            r7.setRequestProperty(r6, r0)     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            if (r8 == 0) goto L61
            r6 = 1
            r7.setDoOutput(r6)     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            java.lang.String r6 = "Content-Type"
            r7.setRequestProperty(r6, r0)     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            java.io.OutputStream r6 = r7.getOutputStream()     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            java.io.Closeable r6 = (java.io.Closeable) r6     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            r0 = r6
            java.io.OutputStream r0 = (java.io.OutputStream) r0     // Catch: java.lang.Throwable -> L5a
            java.nio.charset.Charset r1 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Throwable -> L5a
            byte[] r8 = r8.getBytes(r1)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r1 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r1)     // Catch: java.lang.Throwable -> L5a
            r0.write(r8)     // Catch: java.lang.Throwable -> L5a
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L5a
            kotlin.io.CloseableKt.closeFinally(r6, r2)     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            goto L61
        L5a:
            r8 = move-exception
            throw r8     // Catch: java.lang.Throwable -> L5c
        L5c:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r6, r8)     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            throw r0     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
        L61:
            int r6 = r7.getResponseCode()     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            r8 = 300(0x12c, float:4.2E-43)
            r0 = 200(0xc8, float:2.8E-43)
            if (r0 > r6) goto L72
            if (r6 >= r8) goto L72
            java.io.InputStream r1 = r7.getInputStream()     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            goto L76
        L72:
            java.io.InputStream r1 = r7.getErrorStream()     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
        L76:
            if (r1 == 0) goto La8
            java.nio.charset.Charset r3 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            r4.<init>(r1, r3)     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            java.io.Reader r4 = (java.io.Reader) r4     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            boolean r1 = r4 instanceof java.io.BufferedReader     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            if (r1 == 0) goto L88
            java.io.BufferedReader r4 = (java.io.BufferedReader) r4     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            goto L90
        L88:
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            r3 = 8192(0x2000, float:1.148E-41)
            r1.<init>(r4, r3)     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            r4 = r1
        L90:
            java.io.Closeable r4 = (java.io.Closeable) r4     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            r1 = r4
            java.io.BufferedReader r1 = (java.io.BufferedReader) r1     // Catch: java.lang.Throwable -> La1
            java.io.Reader r1 = (java.io.Reader) r1     // Catch: java.lang.Throwable -> La1
            java.lang.String r1 = kotlin.io.TextStreamsKt.readText(r1)     // Catch: java.lang.Throwable -> La1
            kotlin.io.CloseableKt.closeFinally(r4, r2)     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            if (r1 != 0) goto Laa
            goto La8
        La1:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> La3
        La3:
            r8 = move-exception
            kotlin.io.CloseableKt.closeFinally(r4, r6)     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
            throw r8     // Catch: java.lang.Throwable -> Lb6 java.lang.Exception -> Lc1
        La8:
            java.lang.String r1 = ""
        Laa:
            if (r0 > r6) goto Lb2
            if (r6 >= r8) goto Lb2
            r7.disconnect()     // Catch: java.lang.Exception -> Lb1
        Lb1:
            return r1
        Lb2:
            r7.disconnect()     // Catch: java.lang.Exception -> Lb5
        Lb5:
            return r2
        Lb6:
            r6 = move-exception
            r2 = r7
            goto Lba
        Lb9:
            r6 = move-exception
        Lba:
            if (r2 == 0) goto Lbf
            r2.disconnect()     // Catch: java.lang.Exception -> Lbf
        Lbf:
            throw r6
        Lc0:
            r7 = r2
        Lc1:
            if (r7 == 0) goto Lc6
            r7.disconnect()     // Catch: java.lang.Exception -> Lc6
        Lc6:
            return r2
    }

    static /* synthetic */ java.lang.String request$default(com.nexvo.mods.NexvoApi r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            java.lang.String r0 = r0.request(r1, r2, r3)
            return r0
    }

    public final void beat(java.lang.String r5, java.lang.String r6) {
            r4 = this;
            java.lang.String r0 = "deviceId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "appVer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L39
            r0.<init>()     // Catch: java.lang.Exception -> L39
            java.lang.String r1 = "device_id"
            org.json.JSONObject r5 = r0.put(r1, r5)     // Catch: java.lang.Exception -> L39
            java.lang.String r0 = "app_ver"
            org.json.JSONObject r5 = r5.put(r0, r6)     // Catch: java.lang.Exception -> L39
            java.lang.String r6 = "ts"
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L39
            r2 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r2     // Catch: java.lang.Exception -> L39
            long r0 = r0 / r2
            org.json.JSONObject r5 = r5.put(r6, r0)     // Catch: java.lang.Exception -> L39
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L39
            java.lang.String r6 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)     // Catch: java.lang.Exception -> L39
            java.lang.String r6 = "POST"
            java.lang.String r0 = "/api/collections/beats/records"
            r4.request(r6, r0, r5)     // Catch: java.lang.Exception -> L39
        L39:
            return
    }

    public final java.lang.String deviceId(android.content.Context r3) {
            r2 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            android.content.ContentResolver r3 = r3.getContentResolver()     // Catch: java.lang.Exception -> L15
            java.lang.String r1 = "android_id"
            java.lang.String r3 = android.provider.Settings.Secure.getString(r3, r1)     // Catch: java.lang.Exception -> L15
            if (r3 != 0) goto L14
            goto L15
        L14:
            r0 = r3
        L15:
            r3 = r0
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            int r3 = r3.length()
            if (r3 <= 0) goto L1f
            goto L21
        L1f:
            java.lang.String r0 = "unknown-device"
        L21:
            return r0
    }

    public final com.nexvo.mods.Cfg fetchCfg() {
            r7 = this;
            java.lang.String r0 = "ifBlank(...)"
            r5 = 4
            r6 = 0
            java.lang.String r2 = "GET"
            java.lang.String r3 = "/api/collections/settings/records?perPage=1"
            r4 = 0
            r1 = r7
            java.lang.String r1 = request$default(r1, r2, r3, r4, r5, r6)
            r2 = 0
            if (r1 != 0) goto L12
            return r2
        L12:
            r3 = 3
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L63
            r4.<init>(r1)     // Catch: java.lang.Exception -> L63
            java.lang.String r1 = "items"
            org.json.JSONArray r1 = r4.optJSONArray(r1)     // Catch: java.lang.Exception -> L63
            if (r1 == 0) goto L5d
            int r4 = r1.length()     // Catch: java.lang.Exception -> L63
            if (r4 != 0) goto L27
            goto L5d
        L27:
            r4 = 0
            org.json.JSONObject r1 = r1.getJSONObject(r4)     // Catch: java.lang.Exception -> L63
            java.lang.String r4 = "tg_verify"
            java.lang.String r4 = r1.optString(r4)     // Catch: java.lang.Exception -> L63
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Exception -> L63
            boolean r5 = kotlin.text.StringsKt.isBlank(r4)     // Catch: java.lang.Exception -> L63
            java.lang.String r6 = "https://t.me/NexvoMods01"
            if (r5 == 0) goto L3d
            r4 = r6
        L3d:
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)     // Catch: java.lang.Exception -> L63
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L63
            java.lang.String r5 = "tg_expired"
            java.lang.String r1 = r1.optString(r5)     // Catch: java.lang.Exception -> L63
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.Exception -> L63
            boolean r5 = kotlin.text.StringsKt.isBlank(r1)     // Catch: java.lang.Exception -> L63
            if (r5 == 0) goto L51
            goto L52
        L51:
            r6 = r1
        L52:
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L63
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L63
            com.nexvo.mods.Cfg r0 = new com.nexvo.mods.Cfg     // Catch: java.lang.Exception -> L63
            r0.<init>(r4, r6)     // Catch: java.lang.Exception -> L63
            goto L68
        L5d:
            com.nexvo.mods.Cfg r0 = new com.nexvo.mods.Cfg     // Catch: java.lang.Exception -> L63
            r0.<init>(r2, r2, r3, r2)     // Catch: java.lang.Exception -> L63
            return r0
        L63:
            com.nexvo.mods.Cfg r0 = new com.nexvo.mods.Cfg
            r0.<init>(r2, r2, r3, r2)
        L68:
            return r0
    }

    public final com.nexvo.mods.DevInfo findDevice(java.lang.String r10) {
            r9 = this;
            java.lang.String r0 = "/api/collections/devices/records?perPage=1&filter="
            java.lang.String r1 = "device_id='"
            java.lang.String r2 = "deviceId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r2)
            r2 = 0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L79
            r3.<init>(r1)     // Catch: java.lang.Exception -> L79
            java.lang.StringBuilder r10 = r3.append(r10)     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = "'"
            java.lang.StringBuilder r10 = r10.append(r1)     // Catch: java.lang.Exception -> L79
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Exception -> L79
            java.lang.String r1 = "UTF-8"
            java.lang.String r10 = java.net.URLEncoder.encode(r10, r1)     // Catch: java.lang.Exception -> L79
            java.lang.String r4 = "GET"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L79
            r1.<init>(r0)     // Catch: java.lang.Exception -> L79
            java.lang.StringBuilder r10 = r1.append(r10)     // Catch: java.lang.Exception -> L79
            java.lang.String r5 = r10.toString()     // Catch: java.lang.Exception -> L79
            r7 = 4
            r8 = 0
            r6 = 0
            r3 = r9
            java.lang.String r10 = request$default(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L79
            if (r10 != 0) goto L3d
            return r2
        L3d:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L79
            r0.<init>(r10)     // Catch: java.lang.Exception -> L79
            java.lang.String r10 = "items"
            org.json.JSONArray r10 = r0.optJSONArray(r10)     // Catch: java.lang.Exception -> L79
            r0 = 0
            r3 = 0
            if (r10 == 0) goto L71
            int r4 = r10.length()     // Catch: java.lang.Exception -> L79
            if (r4 != 0) goto L54
            goto L71
        L54:
            org.json.JSONObject r10 = r10.getJSONObject(r3)     // Catch: java.lang.Exception -> L79
            com.nexvo.mods.DevInfo r3 = new com.nexvo.mods.DevInfo     // Catch: java.lang.Exception -> L79
            java.lang.String r4 = "expire_at"
            long r0 = r10.optLong(r4, r0)     // Catch: java.lang.Exception -> L79
            java.lang.String r4 = "id"
            java.lang.String r10 = r10.optString(r4)     // Catch: java.lang.Exception -> L79
            java.lang.String r4 = "optString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r4)     // Catch: java.lang.Exception -> L79
            r4 = 1
            r3.<init>(r4, r0, r10)     // Catch: java.lang.Exception -> L79
            r2 = r3
            goto L79
        L71:
            com.nexvo.mods.DevInfo r10 = new com.nexvo.mods.DevInfo     // Catch: java.lang.Exception -> L79
            java.lang.String r4 = ""
            r10.<init>(r3, r0, r4)     // Catch: java.lang.Exception -> L79
            r2 = r10
        L79:
            return r2
    }

    public final boolean register(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
            r3 = this;
            java.lang.String r0 = "deviceId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "deviceName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r1 = "appVer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r2 = "device_id"
            org.json.JSONObject r4 = r1.put(r2, r4)
            java.lang.String r1 = "device_name"
            org.json.JSONObject r4 = r4.put(r1, r5)
            org.json.JSONObject r4 = r4.put(r0, r6)
            java.lang.String r5 = "app_ver"
            org.json.JSONObject r4 = r4.put(r5, r7)
            java.lang.String r5 = "expire_at"
            r6 = 0
            org.json.JSONObject r4 = r4.put(r5, r6)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            java.lang.String r5 = "POST"
            java.lang.String r7 = "/api/collections/devices/records"
            java.lang.String r4 = r3.request(r5, r7, r4)
            if (r4 == 0) goto L4a
            r6 = 1
        L4a:
            return r6
    }
}
