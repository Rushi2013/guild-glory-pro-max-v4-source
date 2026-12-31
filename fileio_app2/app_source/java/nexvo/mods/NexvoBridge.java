package com.nexvo.mods;
/* compiled from: NexvoBridge.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012J-\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0016\u0010\u0016\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0017\"\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010\u0018J\u001e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005J\u0016\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005J\u0006\u0010\u001f\u001a\u00020\u0005J\u000e\u0010 \u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010!\u001a\u00020\u0005J\u0006\u0010\"\u001a\u00020\u0005J\u0006\u0010#\u001a\u00020\u0005J\u0006\u0010$\u001a\u00020\u0005J\u0006\u0010%\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006&"}, d2 = {"Lcom/nexvo/mods/NexvoBridge;", "", "<init>", "()V", "KEY_SEED", "", "value", "", "booted", "getBooted", "()Z", "lastError", "getLastError", "()Ljava/lang/String;", "setLastError", "(Ljava/lang/String;)V", "decryptVault", "ctx", "Landroid/content/Context;", "boot", "call", "name", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "generate", "count", "", "guildId", "region", "start", "stop", "status", "logs", "accounts", "accountCount", "clearLogs", "deleteAllBots", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class NexvoBridge {
    public static final int $stable = 0;
    public static final com.nexvo.mods.NexvoBridge INSTANCE = null;
    private static final java.lang.String KEY_SEED = "NEXVO::VAULT::LOCK3::2026-12-30::qT8vN4xP2mK7sR9d";
    private static volatile boolean booted;
    private static volatile java.lang.String lastError;

    static {
            com.nexvo.mods.NexvoBridge r0 = new com.nexvo.mods.NexvoBridge
            r0.<init>()
            com.nexvo.mods.NexvoBridge.INSTANCE = r0
            java.lang.String r0 = ""
            com.nexvo.mods.NexvoBridge.lastError = r0
            r0 = 8
            com.nexvo.mods.NexvoBridge.$stable = r0
            return
    }

    private NexvoBridge() {
            r0 = this;
            r0.<init>()
            return
    }

    private final java.lang.String call(java.lang.String r3, java.lang.Object... r4) {
            r2 = this;
            com.chaquo.python.Python r0 = com.chaquo.python.Python.getInstance()     // Catch: java.lang.Throwable -> L1d
            java.lang.String r1 = "nexvo_engine"
            com.chaquo.python.PyObject r0 = r0.getModule(r1)     // Catch: java.lang.Throwable -> L1d
            java.lang.String r1 = "getModule(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)     // Catch: java.lang.Throwable -> L1d
            int r1 = r4.length     // Catch: java.lang.Throwable -> L1d
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)     // Catch: java.lang.Throwable -> L1d
            com.chaquo.python.PyObject r3 = r0.callAttr(r3, r4)     // Catch: java.lang.Throwable -> L1d
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L1d
            goto L37
        L1d:
            r3 = move-exception
            java.lang.String r4 = r3.toString()
            com.nexvo.mods.NexvoBridge.lastError = r4
            java.lang.String r3 = r3.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "ERR:"
            r4.<init>(r0)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
        L37:
            return r3
    }

    private final java.lang.String decryptVault(android.content.Context r6) {
            r5 = this;
            r3 = r6
            android.content.res.AssetManager r6 = r6.getAssets()
            java.lang.String r0 = "nexvo_vault.bin"
            java.io.InputStream r6 = r6.open(r0)
            java.io.Closeable r6 = (java.io.Closeable) r6
            r0 = r6
            java.io.InputStream r0 = (java.io.InputStream) r0     // Catch: java.lang.Throwable -> L82
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L82
            byte[] r0 = kotlin.io.ByteStreamsKt.readBytes(r0)     // Catch: java.lang.Throwable -> L82
            r1 = 0
            kotlin.io.CloseableKt.closeFinally(r6, r1)
            java.lang.String r6 = "SHA-256"
            java.security.MessageDigest r6 = java.security.MessageDigest.getInstance(r6)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r1 = "NEXVO::VAULT::LOCK3::2026-12-30::qT8vN4xP2mK7sR9d"
            r2.append(r1)
            java.lang.String r1 = "|"
            r2.append(r1)
            com.nexvo.mods.Integrity r1 = com.nexvo.mods.Integrity.INSTANCE
            java.lang.String r1 = r1.certFingerprint(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.nio.charset.Charset r2 = kotlin.text.Charsets.UTF_8
            byte[] r1 = r1.getBytes(r2)
            java.lang.String r2 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            byte[] r6 = r6.digest(r1)
            r1 = 0
            r2 = 12
            byte[] r1 = kotlin.collections.ArraysKt.copyOfRange(r0, r1, r2)
            int r3 = r0.length
            byte[] r0 = kotlin.collections.ArraysKt.copyOfRange(r0, r2, r3)
            java.lang.String r2 = "AES/GCM/NoPadding"
            javax.crypto.Cipher r2 = javax.crypto.Cipher.getInstance(r2)
            javax.crypto.spec.SecretKeySpec r3 = new javax.crypto.spec.SecretKeySpec
            java.lang.String r4 = "AES"
            r3.<init>(r6, r4)
            java.security.Key r3 = (java.security.Key) r3
            javax.crypto.spec.GCMParameterSpec r6 = new javax.crypto.spec.GCMParameterSpec
            r4 = 128(0x80, float:1.8E-43)
            r6.<init>(r4, r1)
            java.security.spec.AlgorithmParameterSpec r6 = (java.security.spec.AlgorithmParameterSpec) r6
            r1 = 2
            r2.init(r1, r3, r6)
            byte[] r6 = r2.doFinal(r0)
            java.lang.String r6 = android.util.Base64.encodeToString(r6, r1)
            java.lang.String r0 = "encodeToString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            return r6
        L82:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L84
        L84:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r6, r0)
            throw r1
    }

    public final java.lang.String accountCount() {
            r2 = this;
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "account_count"
            java.lang.String r0 = r2.call(r1, r0)
            return r0
    }

    public final java.lang.String accounts() {
            r2 = this;
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "accounts"
            java.lang.String r0 = r2.call(r1, r0)
            return r0
    }

    public final synchronized boolean boot(android.content.Context r5) {
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)     // Catch: java.lang.Throwable -> L6b
            boolean r0 = com.nexvo.mods.NexvoBridge.booted     // Catch: java.lang.Throwable -> L6b
            if (r0 == 0) goto Ld
            monitor-exit(r4)
            r5 = 1
            return r5
        Ld:
            r0 = 0
            boolean r1 = com.chaquo.python.Python.isStarted()     // Catch: java.lang.Throwable -> L62
            if (r1 != 0) goto L1e
            com.chaquo.python.android.AndroidPlatform r1 = new com.chaquo.python.android.AndroidPlatform     // Catch: java.lang.Throwable -> L62
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L62
            com.chaquo.python.Python$Platform r1 = (com.chaquo.python.Python.Platform) r1     // Catch: java.lang.Throwable -> L62
            com.chaquo.python.Python.start(r1)     // Catch: java.lang.Throwable -> L62
        L1e:
            java.lang.String r1 = r4.decryptVault(r5)     // Catch: java.lang.Throwable -> L62
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L62
            java.io.File r5 = r5.getFilesDir()     // Catch: java.lang.Throwable -> L62
            java.lang.String r3 = "engine"
            r2.<init>(r5, r3)     // Catch: java.lang.Throwable -> L62
            java.lang.String r5 = r2.getAbsolutePath()     // Catch: java.lang.Throwable -> L62
            com.chaquo.python.Python r2 = com.chaquo.python.Python.getInstance()     // Catch: java.lang.Throwable -> L62
            java.lang.String r3 = "nexvo_engine"
            com.chaquo.python.PyObject r2 = r2.getModule(r3)     // Catch: java.lang.Throwable -> L62
            java.lang.String r3 = "getModule(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)     // Catch: java.lang.Throwable -> L62
            java.lang.String r3 = "boot"
            java.lang.Object[] r5 = new java.lang.Object[]{r1, r5}     // Catch: java.lang.Throwable -> L62
            com.chaquo.python.PyObject r5 = r2.callAttr(r3, r5)     // Catch: java.lang.Throwable -> L62
            boolean r5 = r5.toBoolean()     // Catch: java.lang.Throwable -> L62
            com.nexvo.mods.NexvoBridge.booted = r5     // Catch: java.lang.Throwable -> L62
            if (r5 != 0) goto L60
            java.lang.String r1 = "last_error"
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L62
            com.chaquo.python.PyObject r1 = r2.callAttr(r1, r3)     // Catch: java.lang.Throwable -> L62
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L62
            com.nexvo.mods.NexvoBridge.lastError = r1     // Catch: java.lang.Throwable -> L62
        L60:
            r0 = r5
            goto L69
        L62:
            r5 = move-exception
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L6b
            com.nexvo.mods.NexvoBridge.lastError = r5     // Catch: java.lang.Throwable -> L6b
        L69:
            monitor-exit(r4)
            return r0
        L6b:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6b
            throw r5
    }

    public final java.lang.String clearLogs() {
            r2 = this;
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "clear_logs"
            java.lang.String r0 = r2.call(r1, r0)
            return r0
    }

    public final java.lang.String deleteAllBots() {
            r2 = this;
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "delete_all_bots"
            java.lang.String r0 = r2.call(r1, r0)
            return r0
    }

    public final java.lang.String generate(int r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "guildId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "region"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r4}
            java.lang.String r3 = "generate"
            java.lang.String r2 = r1.call(r3, r2)
            return r2
    }

    public final boolean getBooted() {
            r1 = this;
            boolean r0 = com.nexvo.mods.NexvoBridge.booted
            return r0
    }

    public final java.lang.String getLastError() {
            r1 = this;
            java.lang.String r0 = com.nexvo.mods.NexvoBridge.lastError
            return r0
    }

    public final java.lang.String logs() {
            r2 = this;
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "logs"
            java.lang.String r0 = r2.call(r1, r0)
            return r0
    }

    public final void setLastError(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.nexvo.mods.NexvoBridge.lastError = r2
            return
    }

    public final java.lang.String start(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "guildId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "region"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "start"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r2 = r1.call(r0, r2)
            return r2
    }

    public final java.lang.String status(int r2) {
            r1 = this;
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r0 = "status"
            java.lang.String r2 = r1.call(r0, r2)
            return r2
    }

    public final java.lang.String stop() {
            r2 = this;
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "stop"
            java.lang.String r0 = r2.call(r1, r0)
            return r0
    }
}
