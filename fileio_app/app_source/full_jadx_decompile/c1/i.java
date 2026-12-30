package c1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i {

    /* renamed from: j  reason: collision with root package name */
    public static final java.lang.Object f3909j = null;

    /* renamed from: k  reason: collision with root package name */
    public static volatile c1.i f3910k;

    /* renamed from: a  reason: collision with root package name */
    public final java.util.concurrent.locks.ReentrantReadWriteLock f3911a;

    /* renamed from: b  reason: collision with root package name */
    public final j.C0380g f3912b;

    /* renamed from: c  reason: collision with root package name */
    public volatile int f3913c;

    /* renamed from: d  reason: collision with root package name */
    public final android.os.Handler f3914d;

    /* renamed from: e  reason: collision with root package name */
    public final c1.f f3915e;

    /* renamed from: f  reason: collision with root package name */
    public final c1.h f3916f;

    /* renamed from: g  reason: collision with root package name */
    public final E0.a f3917g;

    /* renamed from: h  reason: collision with root package name */
    public final int f3918h;

    /* renamed from: i  reason: collision with root package name */
    public final c1.d f3919i;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            c1.i.f3909j = r0
            return
    }

    public i(c1.r r6) {
            r5 = this;
            r5.<init>()
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = new java.util.concurrent.locks.ReentrantReadWriteLock
            r0.<init>()
            r5.f3911a = r0
            r1 = 3
            r5.f3913c = r1
            c1.h r1 = r6.f3939a
            r5.f3916f = r1
            int r2 = r6.f3940b
            r5.f3918h = r2
            c1.d r6 = r6.f3941c
            r5.f3919i = r6
            android.os.Handler r6 = new android.os.Handler
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r6.<init>(r3)
            r5.f3914d = r6
            j.g r6 = new j.g
            r3 = 0
            r6.<init>(r3)
            r5.f3912b = r6
            E0.a r6 = new E0.a
            r4 = 14
            r6.<init>(r4)
            r5.f3917g = r6
            c1.f r6 = new c1.f
            r6.<init>(r5)
            r5.f3915e = r6
            java.util.concurrent.locks.Lock r4 = r0.writeLock()
            r4.lock()
            if (r2 != 0) goto L53
            r5.f3913c = r3     // Catch: java.lang.Throwable -> L48
            goto L53
        L48:
            r6 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r5.f3911a
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.unlock()
            throw r6
        L53:
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.unlock()
            int r0 = r5.b()
            if (r0 != 0) goto L6d
            c1.e r0 = new c1.e     // Catch: java.lang.Throwable -> L69
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L69
            r1.g(r0)     // Catch: java.lang.Throwable -> L69
            goto L6d
        L69:
            r6 = move-exception
            r5.e(r6)
        L6d:
            return
    }

    public static c1.i a() {
            java.lang.Object r0 = c1.i.f3909j
            monitor-enter(r0)
            c1.i r1 = c1.i.f3910k     // Catch: java.lang.Throwable -> L10
            if (r1 == 0) goto L9
            r2 = 1
            goto La
        L9:
            r2 = 0
        La:
            java.lang.String r3 = "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message."
            if (r2 == 0) goto L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r1
        L10:
            r1 = move-exception
            goto L18
        L12:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L10
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L10
            throw r1     // Catch: java.lang.Throwable -> L10
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r1
    }

    public static boolean c() {
            c1.i r0 = c1.i.f3910k
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final int b() {
            r2 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r2.f3911a
            java.util.concurrent.locks.Lock r0 = r0.readLock()
            r0.lock()
            int r0 = r2.f3913c     // Catch: java.lang.Throwable -> L15
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r2.f3911a
            java.util.concurrent.locks.Lock r1 = r1.readLock()
            r1.unlock()
            return r0
        L15:
            r0 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r2.f3911a
            java.util.concurrent.locks.Lock r1 = r1.readLock()
            r1.unlock()
            throw r0
    }

    public final void d() {
            r3 = this;
            int r0 = r3.f3918h
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            if (r0 == 0) goto L53
            int r0 = r3.b()
            if (r0 != r2) goto L12
            return
        L12:
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r3.f3911a
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.lock()
            int r0 = r3.f3913c     // Catch: java.lang.Throwable -> L48
            if (r0 != 0) goto L29
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r3.f3911a
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.unlock()
            return
        L29:
            r3.f3913c = r1     // Catch: java.lang.Throwable -> L48
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r3.f3911a
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.unlock()
            c1.f r0 = r3.f3915e
            c1.i r1 = r0.f3904a
            c1.e r2 = new c1.e     // Catch: java.lang.Throwable -> L43
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L43
            c1.h r0 = r1.f3916f     // Catch: java.lang.Throwable -> L43
            r0.g(r2)     // Catch: java.lang.Throwable -> L43
            goto L47
        L43:
            r0 = move-exception
            r1.e(r0)
        L47:
            return
        L48:
            r0 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r3.f3911a
            java.util.concurrent.locks.Lock r1 = r1.writeLock()
            r1.unlock()
            throw r0
        L53:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading"
            r0.<init>(r1)
            throw r0
    }

    public final void e(java.lang.Throwable r5) {
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r4.f3911a
            java.util.concurrent.locks.Lock r1 = r1.writeLock()
            r1.lock()
            r1 = 2
            r4.f3913c = r1     // Catch: java.lang.Throwable -> L31
            j.g r1 = r4.f3912b     // Catch: java.lang.Throwable -> L31
            r0.addAll(r1)     // Catch: java.lang.Throwable -> L31
            j.g r1 = r4.f3912b     // Catch: java.lang.Throwable -> L31
            r1.clear()     // Catch: java.lang.Throwable -> L31
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r4.f3911a
            java.util.concurrent.locks.Lock r1 = r1.writeLock()
            r1.unlock()
            android.os.Handler r1 = r4.f3914d
            c1.g r2 = new c1.g
            int r3 = r4.f3913c
            r2.<init>(r0, r3, r5)
            r1.post(r2)
            return
        L31:
            r5 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r4.f3911a
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.unlock()
            throw r5
    }

    public final void f(android.view.inputmethod.EditorInfo r7) {
            r6 = this;
            int r0 = r6.b()
            r1 = 1
            if (r0 != r1) goto L46
            if (r7 != 0) goto La
            goto L46
        La:
            android.os.Bundle r0 = r7.extras
            if (r0 != 0) goto L15
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r7.extras = r0
        L15:
            c1.f r0 = r6.f3915e
            r0.getClass()
            android.os.Bundle r1 = r7.extras
            c1.t r2 = r0.f3906c
            java.lang.Object r2 = r2.f3944d
            d1.b r2 = (d1.C0304b) r2
            r3 = 4
            int r3 = r2.a(r3)
            r4 = 0
            if (r3 == 0) goto L34
            java.nio.ByteBuffer r5 = r2.f3972b
            int r2 = r2.f3971a
            int r3 = r3 + r2
            int r2 = r5.getInt(r3)
            goto L35
        L34:
            r2 = r4
        L35:
            java.lang.String r3 = "android.support.text.emoji.emojiCompat_metadataVersion"
            r1.putInt(r3, r2)
            android.os.Bundle r7 = r7.extras
            c1.i r0 = r0.f3904a
            r0.getClass()
            java.lang.String r0 = "android.support.text.emoji.emojiCompat_replaceAll"
            r7.putBoolean(r0, r4)
        L46:
            return
    }
}
