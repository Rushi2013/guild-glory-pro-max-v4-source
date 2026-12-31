package com.nexvo.mods;
/* compiled from: Integrity.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\nH\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/nexvo/mods/Integrity;", "", "<init>", "()V", "EXPECTED", "", "loopStarted", "", "certFingerprint", "ctx", "Landroid/content/Context;", "isTampered", "vibrator", "Landroid/os/Vibrator;", "vibrateOnce", "", "startVibrateLoop", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class Integrity {
    public static final int $stable = 0;
    private static final java.lang.String EXPECTED = "abb55e4327f47321b543c1dce9371153e038e6833560757cef2bad8f2724ea86";
    public static final com.nexvo.mods.Integrity INSTANCE = null;
    private static volatile boolean loopStarted;

    public static /* synthetic */ void $r8$lambda$or_8vsXGkzqp6Ql9n7uD8XmhQbQ(android.content.Context r0) {
            startVibrateLoop$lambda$1(r0)
            return
    }

    public static /* synthetic */ java.lang.CharSequence $r8$lambda$yaygB5d6A8MK96qNOQBOtgzXfic(byte r0) {
            java.lang.CharSequence r0 = certFingerprint$lambda$0(r0)
            return r0
    }

    static {
            com.nexvo.mods.Integrity r0 = new com.nexvo.mods.Integrity
            r0.<init>()
            com.nexvo.mods.Integrity.INSTANCE = r0
            r0 = 8
            com.nexvo.mods.Integrity.$stable = r0
            return
    }

    private Integrity() {
            r0 = this;
            r0.<init>()
            return
    }

    private static final java.lang.CharSequence certFingerprint$lambda$0(byte r1) {
            java.lang.Byte r1 = java.lang.Byte.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r0 = 1
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String r0 = "%02x"
            java.lang.String r1 = java.lang.String.format(r0, r1)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            return r1
    }

    private static final void startVibrateLoop$lambda$1(android.content.Context r2) {
        L0:
            com.nexvo.mods.Integrity r0 = com.nexvo.mods.Integrity.INSTANCE
            r0.vibrateOnce(r2)
            r0 = 2200(0x898, double:1.087E-320)
            java.lang.Thread.sleep(r0)     // Catch: java.lang.InterruptedException -> Lb
            goto L0
        Lb:
            return
    }

    private final android.os.Vibrator vibrator(android.content.Context r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L26
            r1 = 31
            if (r0 < r1) goto L18
            java.lang.String r0 = "vibrator_manager"
            java.lang.Object r3 = r3.getSystemService(r0)     // Catch: java.lang.Exception -> L26
            java.lang.String r0 = "null cannot be cast to non-null type android.os.VibratorManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)     // Catch: java.lang.Exception -> L26
            android.os.VibratorManager r3 = (android.os.VibratorManager) r3     // Catch: java.lang.Exception -> L26
            android.os.Vibrator r3 = r3.getDefaultVibrator()     // Catch: java.lang.Exception -> L26
            goto L27
        L18:
            java.lang.String r0 = "vibrator"
            java.lang.Object r3 = r3.getSystemService(r0)     // Catch: java.lang.Exception -> L26
            java.lang.String r0 = "null cannot be cast to non-null type android.os.Vibrator"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)     // Catch: java.lang.Exception -> L26
            android.os.Vibrator r3 = (android.os.Vibrator) r3     // Catch: java.lang.Exception -> L26
            goto L27
        L26:
            r3 = 0
        L27:
            return r3
    }

    public final java.lang.String certFingerprint(android.content.Context r12) {
            r11 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
            android.content.pm.PackageManager r1 = r12.getPackageManager()     // Catch: java.lang.Exception -> L6c
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L6c
            r3 = 28
            if (r2 < r3) goto L30
            java.lang.String r12 = r12.getPackageName()     // Catch: java.lang.Exception -> L6c
            r2 = 134217728(0x8000000, float:3.85186E-34)
            android.content.pm.PackageInfo r12 = r1.getPackageInfo(r12, r2)     // Catch: java.lang.Exception -> L6c
            android.content.pm.SigningInfo r12 = r12.signingInfo     // Catch: java.lang.Exception -> L6c
            if (r12 != 0) goto L20
            return r0
        L20:
            boolean r1 = r12.hasMultipleSigners()     // Catch: java.lang.Exception -> L6c
            if (r1 == 0) goto L2b
            android.content.pm.Signature[] r12 = r12.getApkContentsSigners()     // Catch: java.lang.Exception -> L6c
            goto L3c
        L2b:
            android.content.pm.Signature[] r12 = r12.getSigningCertificateHistory()     // Catch: java.lang.Exception -> L6c
            goto L3c
        L30:
            java.lang.String r12 = r12.getPackageName()     // Catch: java.lang.Exception -> L6c
            r2 = 64
            android.content.pm.PackageInfo r12 = r1.getPackageInfo(r12, r2)     // Catch: java.lang.Exception -> L6c
            android.content.pm.Signature[] r12 = r12.signatures     // Catch: java.lang.Exception -> L6c
        L3c:
            if (r12 == 0) goto L6c
            int r1 = r12.length     // Catch: java.lang.Exception -> L6c
            if (r1 != 0) goto L42
            goto L6c
        L42:
            java.lang.String r1 = "SHA-256"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch: java.lang.Exception -> L6c
            r2 = 0
            r12 = r12[r2]     // Catch: java.lang.Exception -> L6c
            byte[] r12 = r12.toByteArray()     // Catch: java.lang.Exception -> L6c
            byte[] r2 = r1.digest(r12)     // Catch: java.lang.Exception -> L6c
            java.lang.String r12 = "digest(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r12)     // Catch: java.lang.Exception -> L6c
            r3 = r0
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Exception -> L6c
            com.nexvo.mods.Integrity$$ExternalSyntheticLambda1 r8 = new com.nexvo.mods.Integrity$$ExternalSyntheticLambda1     // Catch: java.lang.Exception -> L6c
            r8.<init>()     // Catch: java.lang.Exception -> L6c
            r9 = 30
            r10 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            java.lang.String r0 = kotlin.collections.ArraysKt.joinToString$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L6c
        L6c:
            return r0
    }

    public final boolean isTampered(android.content.Context r7) {
            r6 = this;
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "abb55e4327f47321b543c1dce9371153e038e6833560757cef2bad8f2724ea86"
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.String r2 = "PLACEHOLDER"
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3 = 2
            r4 = 0
            r5 = 0
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r2, r5, r3, r4)
            if (r1 == 0) goto L18
            return r5
        L18:
            java.lang.String r7 = r6.certFingerprint(r7)
            r1 = r7
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            r2 = 1
            if (r1 != 0) goto L27
            goto L2d
        L27:
            boolean r7 = kotlin.text.StringsKt.equals(r7, r0, r2)
            if (r7 != 0) goto L2e
        L2d:
            r5 = r2
        L2e:
            return r5
    }

    public final void startVibrateLoop(android.content.Context r3) {
            r2 = this;
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = com.nexvo.mods.Integrity.loopStarted
            if (r0 == 0) goto La
            return
        La:
            r0 = 1
            com.nexvo.mods.Integrity.loopStarted = r0
            java.lang.Thread r0 = new java.lang.Thread
            com.nexvo.mods.Integrity$$ExternalSyntheticLambda0 r1 = new com.nexvo.mods.Integrity$$ExternalSyntheticLambda0
            r1.<init>(r3)
            r0.<init>(r1)
            r0.start()
            return
    }

    public final void vibrateOnce(android.content.Context r5) {
            r4 = this;
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.os.Vibrator r5 = r4.vibrator(r5)     // Catch: java.lang.Exception -> L24
            if (r5 != 0) goto Lc
            return
        Lc:
            r0 = 6
            long[] r0 = new long[r0]     // Catch: java.lang.Exception -> L24
            r0 = {x0026: FILL_ARRAY_DATA  , data: [0, 450, 140, 450, 140, 700} // fill-array     // Catch: java.lang.Exception -> L24
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L24
            r2 = 26
            r3 = -1
            if (r1 < r2) goto L21
            android.os.VibrationEffect r0 = android.os.VibrationEffect.createWaveform(r0, r3)     // Catch: java.lang.Exception -> L24
            r5.vibrate(r0)     // Catch: java.lang.Exception -> L24
            goto L24
        L21:
            r5.vibrate(r0, r3)     // Catch: java.lang.Exception -> L24
        L24:
            return
    }
}
