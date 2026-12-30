package com.softworks.ytlite;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 #2\u00020\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0002J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\"\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0012\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u000fH\u0002J\b\u0010\u001c\u001a\u00020\u000fH\u0002J\b\u0010\u001d\u001a\u00020\u000fH\u0002J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u0007H\u0002J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u001fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/softworks/ytlite/MainActivity;", "Landroid/app/Activity;", "()V", "btnPatch", "Landroid/widget/Button;", "btnPickApk", "outputDir", "Landroid/net/Uri;", "selectedApk", "Ljava/io/File;", "status", "Landroid/widget/TextView;", "tvOutput", "tvSelected", "doPatch", "", "src", "ensureNotificationPermission", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "patchApk", "pickApk", "pickOutputFolder", "queryName", "", "uri", "showDone", "out", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class MainActivity extends android.app.Activity {
    public static final com.softworks.ytlite.MainActivity.Companion Companion = null;
    private static final int REQ_PICK_APK = 1001;
    private static final int REQ_PICK_OUTPUT = 1002;
    private static final int REQ_POST_NOTIF = 1003;
    private static final java.lang.String TAG = null;
    private android.widget.Button btnPatch;
    private android.widget.Button btnPickApk;
    private android.net.Uri outputDir;
    private java.io.File selectedApk;
    private android.widget.TextView status;
    private android.widget.TextView tvOutput;
    private android.widget.TextView tvSelected;

    /* compiled from: MainActivity.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/softworks/ytlite/MainActivity$Companion;", "", "()V", "REQ_PICK_APK", "", "REQ_PICK_OUTPUT", "REQ_POST_NOTIF", "TAG", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

    /* renamed from: $r8$lambda$5Jmu2ns24BRdsYg-r0367OBOAng  reason: not valid java name */
    public static /* synthetic */ void m3$r8$lambda$5Jmu2ns24BRdsYgr0367OBOAng(com.softworks.ytlite.MainActivity r0, android.view.View r1) {
            onCreate$lambda$1(r0, r1)
            return
    }

    public static /* synthetic */ void $r8$lambda$6IVlmc3xPM0_A6UPMOZXUCKjvVM(com.softworks.ytlite.MainActivity r0, android.view.View r1) {
            onCreate$lambda$0(r0, r1)
            return
    }

    /* renamed from: $r8$lambda$BWqz-sQ3sqVtbLN5twtBQa6ry2Q  reason: not valid java name */
    public static /* synthetic */ void m4$r8$lambda$BWqzsQ3sqVtbLN5twtBQa6ry2Q(com.softworks.ytlite.MainActivity r0, java.lang.Throwable r1) {
            doPatch$lambda$8$lambda$7(r0, r1)
            return
    }

    /* renamed from: $r8$lambda$Lf4PLJ4-cRe5irILLsf_dQJDYG0  reason: not valid java name */
    public static /* synthetic */ void m5$r8$lambda$Lf4PLJ4cRe5irILLsf_dQJDYG0(java.lang.String r0, com.softworks.ytlite.MainActivity r1) {
            doPatch$lambda$8$lambda$6(r0, r1)
            return
    }

    public static /* synthetic */ void $r8$lambda$uEcCGr1oVYnh6rCHZZBtWmZgT0E(com.softworks.ytlite.MainActivity r0, java.io.File r1) {
            doPatch$lambda$8(r0, r1)
            return
    }

    static {
            r0 = 9
            byte[] r0 = new byte[r0]
            r0 = {x001e: FILL_ARRAY_DATA  , data: [106, -22, 24, 85, -94, -45, 57, 48, 65} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0028: FILL_ARRAY_DATA  , data: [51, -98, 72, 52, -42, -80, 81, 85} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.MainActivity.TAG = r0
            com.softworks.ytlite.MainActivity$Companion r0 = new com.softworks.ytlite.MainActivity$Companion
            r1 = 0
            r0.<init>(r1)
            com.softworks.ytlite.MainActivity.Companion = r0
            return
    }

    public MainActivity() {
            r0 = this;
            r0.<init>()
            return
    }

    private final void doPatch(java.io.File r5) {
            r4 = this;
            android.widget.Button r0 = r4.btnPatch
            r1 = 0
            r2 = 8
            if (r0 != 0) goto L19
            byte[] r0 = new byte[r2]
            r0 = {x0058: FILL_ARRAY_DATA  , data: [-65, 106, 87, -88, 115, 52, 109, -91} // fill-array
            byte[] r3 = new byte[r2]
            r3 = {x0060: FILL_ARRAY_DATA  , data: [-35, 30, 57, -8, 18, 64, 14, -51} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r3)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        L19:
            r3 = 0
            r0.setEnabled(r3)
            android.widget.TextView r0 = r4.status
            if (r0 != 0) goto L34
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0068: FILL_ARRAY_DATA  , data: [9, 52, -60, 24, -38, 122} // fill-array
            byte[] r3 = new byte[r2]
            r3 = {x0070: FILL_ARRAY_DATA  , data: [122, 64, -91, 108, -81, 9, -37, 19} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r3)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L35
        L34:
            r1 = r0
        L35:
            r0 = 34
            byte[] r0 = new byte[r0]
            r0 = {x0078: FILL_ARRAY_DATA  , data: [39, -117, 68, 46, -21, 37, 83, -89, -107, 106, -106, 109, -9, 36, 84, -77, 87, -121, 81, 52, -93, 56, 92, -85, 18, -54, 81, 109, -18, 37, 83, -75, 3, -113} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x008e: FILL_ARRAY_DATA  , data: [119, -22, 48, 77, -125, 76, 61, -64} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1.setText(r0)
            java.lang.Thread r0 = new java.lang.Thread
            com.softworks.ytlite.MainActivity$$ExternalSyntheticLambda4 r1 = new com.softworks.ytlite.MainActivity$$ExternalSyntheticLambda4
            r1.<init>(r4, r5)
            r0.<init>(r1)
            r0.start()
            return
    }

    private static final void doPatch$lambda$8(com.softworks.ytlite.MainActivity r4, java.io.File r5) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x005c: FILL_ARRAY_DATA  , data: [123, 40, 45, 12, -36, -9} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0064: FILL_ARRAY_DATA  , data: [15, 64, 68, 127, -8, -57, 62, 11} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 4
            byte[] r0 = new byte[r0]
            r0 = {x006c: FILL_ARRAY_DATA  , data: [2, 58, 110, 120} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x0072: FILL_ARRAY_DATA  , data: [38, 73, 28, 27, 79, 105, -103, 127} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.softworks.ytlite.patcher.PatcherEngine r0 = com.softworks.ytlite.patcher.PatcherEngine.INSTANCE     // Catch: java.lang.Throwable -> L3c
            r2 = r4
            android.content.Context r2 = (android.content.Context) r2     // Catch: java.lang.Throwable -> L3c
            android.net.Uri r3 = r4.outputDir     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = r0.patch(r2, r5, r3)     // Catch: java.lang.Throwable -> L3c
            com.softworks.ytlite.MainActivity$$ExternalSyntheticLambda0 r2 = new com.softworks.ytlite.MainActivity$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L3c
            r2.<init>(r0, r4)     // Catch: java.lang.Throwable -> L3c
            r4.runOnUiThread(r2)     // Catch: java.lang.Throwable -> L3c
            goto L5a
        L3c:
            r0 = move-exception
            java.lang.String r2 = com.softworks.ytlite.MainActivity.TAG
            r3 = 13
            byte[] r3 = new byte[r3]
            r3 = {x007a: FILL_ARRAY_DATA  , data: [100, 105, 45, 95, 21, -76, -46, 102, 117, 123, 49, 89, 25} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0086: FILL_ARRAY_DATA  , data: [20, 8, 89, 60, 125, -108, -79, 20} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)
            android.util.Log.e(r2, r1, r0)
            com.softworks.ytlite.MainActivity$$ExternalSyntheticLambda1 r1 = new com.softworks.ytlite.MainActivity$$ExternalSyntheticLambda1
            r1.<init>(r4, r0)
            r4.runOnUiThread(r1)
        L5a:
            return
    }

    private static final void doPatch$lambda$8$lambda$6(java.lang.String r7, com.softworks.ytlite.MainActivity r8) {
            r0 = 6
            byte[] r1 = new byte[r0]
            r1 = {x012a: FILL_ARRAY_DATA  , data: [-65, 106, -7, -26, -15, -73} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x0132: FILL_ARRAY_DATA  , data: [-53, 2, -112, -107, -43, -121, 111, 4} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            r1 = 0
            if (r7 == 0) goto L99
            android.widget.TextView r3 = r8.status
            if (r3 != 0) goto L2d
            byte[] r0 = new byte[r0]
            r0 = {x013a: FILL_ARRAY_DATA  , data: [-3, 29, 10, 72, -23, -18} // fill-array
            byte[] r3 = new byte[r2]
            r3 = {x0142: FILL_ARRAY_DATA  , data: [-114, 105, 107, 60, -100, -99, 127, -7} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r3)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r3 = r1
        L2d:
            r0 = 10
            byte[] r0 = new byte[r0]
            r0 = {x014a: FILL_ARRAY_DATA  , data: [113, 126, 71, -128, 46, 45, -82, -124, 110, 116} // fill-array
            byte[] r4 = new byte[r2]
            r4 = {x0154: FILL_ARRAY_DATA  , data: [33, 63, 19, -61, 102, 104, -22, -92} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r4)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r3.setText(r0)
            android.widget.TextView r0 = r8.tvOutput
            if (r0 != 0) goto L58
            byte[] r0 = new byte[r2]
            r0 = {x015c: FILL_ARRAY_DATA  , data: [-62, 52, -103, 43, 110, 27, 62, -25} // fill-array
            byte[] r3 = new byte[r2]
            r3 = {x0164: FILL_ARRAY_DATA  , data: [-74, 66, -42, 94, 26, 107, 75, -109} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r3)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        L58:
            java.io.File r3 = new java.io.File
            java.io.File r4 = r8.getFilesDir()
            byte[] r5 = new byte[r2]
            r5 = {x016c: FILL_ARRAY_DATA  , data: [-94, 32, -25, 70, -67, 92, 66, -54} // fill-array
            byte[] r6 = new byte[r2]
            r6 = {x0174: FILL_ARRAY_DATA  , data: [-50, 79, -128, 53, -109, 40, 58, -66} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            r3.<init>(r4, r5)
            java.lang.String r3 = r3.getAbsolutePath()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Output:\n"
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.String r5 = "\n\nLogs: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r0.setText(r3)
            r8.showDone(r7)
            goto L10d
        L99:
            android.widget.TextView r3 = r8.status
            if (r3 != 0) goto Laf
            byte[] r0 = new byte[r0]
            r0 = {x017c: FILL_ARRAY_DATA  , data: [3, 47, -56, 7, -70, 74} // fill-array
            byte[] r3 = new byte[r2]
            r3 = {x0184: FILL_ARRAY_DATA  , data: [112, 91, -87, 115, -49, 57, -126, 66} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r3)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r3 = r1
        Laf:
            r0 = 24
            byte[] r0 = new byte[r0]
            r0 = {x018c: FILL_ARRAY_DATA  , data: [-76, 80, 20, 64, 101, -58, 60, 61, -83, 93, 5, 71, 13, 4, -6, -24, -60, 98, 37, 102, 13, -118, 21, 27} // fill-array
            byte[] r4 = new byte[r2]
            r4 = {x019c: FILL_ARRAY_DATA  , data: [-28, 17, 64, 3, 45, -26, 122, 124} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r4)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r3.setText(r0)
            android.widget.TextView r0 = r8.tvOutput
            if (r0 != 0) goto Lda
            byte[] r0 = new byte[r2]
            r0 = {x01a4: FILL_ARRAY_DATA  , data: [-15, -123, -20, 65, 55, -46, 67, 66} // fill-array
            byte[] r3 = new byte[r2]
            r3 = {x01ac: FILL_ARRAY_DATA  , data: [-123, -13, -93, 52, 67, -94, 54, 54} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r3)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        Lda:
            java.io.File r3 = new java.io.File
            java.io.File r4 = r8.getFilesDir()
            byte[] r5 = new byte[r2]
            r5 = {x01b4: FILL_ARRAY_DATA  , data: [18, 13, -77, -39, 90, 30, 11, -52} // fill-array
            byte[] r6 = new byte[r2]
            r6 = {x01bc: FILL_ARRAY_DATA  , data: [126, 98, -44, -86, 116, 106, 115, -72} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            r3.<init>(r4, r5)
            java.lang.String r3 = r3.getAbsolutePath()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Check logcat (tag YtPatcher) or:\n"
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r0.setText(r3)
        L10d:
            android.widget.Button r0 = r8.btnPatch
            if (r0 != 0) goto L123
            byte[] r0 = new byte[r2]
            r0 = {x01c4: FILL_ARRAY_DATA  , data: [44, 125, -64, -9, 77, -117, 105, 101} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x01cc: FILL_ARRAY_DATA  , data: [78, 9, -82, -89, 44, -1, 10, 13} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L124
        L123:
            r1 = r0
        L124:
            r0 = 1
            r1.setEnabled(r0)
            return
    }

    private static final void doPatch$lambda$8$lambda$7(com.softworks.ytlite.MainActivity r6, java.lang.Throwable r7) {
            r0 = 6
            byte[] r1 = new byte[r0]
            r1 = {x0076: FILL_ARRAY_DATA  , data: [-91, -4, 13, -113, 40, -32} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x007e: FILL_ARRAY_DATA  , data: [-47, -108, 100, -4, 12, -48, -105, -72} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            r1 = 2
            byte[] r1 = new byte[r1]
            r1 = {x0086: FILL_ARRAY_DATA  , data: [-76, -37} // fill-array
            byte[] r3 = new byte[r2]
            r3 = {x008c: FILL_ARRAY_DATA  , data: [-112, -81, 1, -85, 24, 85, -95, -109} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            android.widget.TextView r1 = r6.status
            r3 = 0
            if (r1 != 0) goto L3d
            byte[] r0 = new byte[r0]
            r0 = {x0094: FILL_ARRAY_DATA  , data: [-40, -53, -80, 118, 120, 122} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x009c: FILL_ARRAY_DATA  , data: [-85, -65, -47, 2, 13, 9, -79, 14} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = r3
        L3d:
            java.lang.String r0 = r7.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "PATCH FAILED: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r0 = r4.append(r0)
            java.lang.String r0 = r0.toString()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1.setText(r0)
            android.widget.Button r0 = r6.btnPatch
            if (r0 != 0) goto L6f
            byte[] r0 = new byte[r2]
            r0 = {x00a4: FILL_ARRAY_DATA  , data: [59, -33, 79, 13, 36, -6, 79, -116} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x00ac: FILL_ARRAY_DATA  , data: [89, -85, 33, 93, 69, -114, 44, -28} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L70
        L6f:
            r3 = r0
        L70:
            r0 = 1
            r3.setEnabled(r0)
            return
    }

    private final void ensureNotificationPermission() {
            r4 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L37
            r0 = 37
            byte[] r1 = new byte[r0]
            r1 = {x0038: FILL_ARRAY_DATA  , data: [-51, 58, 21, -79, 70, -59, 113, 77, -36, 49, 3, -82, 64, -33, 102, 10, -61, 58, 95, -109, 102, -1, 65, 60, -30, 27, 37, -118, 111, -27, 86, 34, -8, 29, 62, -115, 122} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x0050: FILL_ARRAY_DATA  , data: [-84, 84, 113, -61, 41, -84, 21, 99} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            int r1 = r4.checkSelfPermission(r1)
            if (r1 == 0) goto L37
        L1f:
            byte[] r0 = new byte[r0]
            r0 = {x0058: FILL_ARRAY_DATA  , data: [81, -95, 89, 100, -55, -30, -111, 108, 64, -86, 79, 123, -49, -8, -122, 43, 95, -95, 19, 70, -23, -40, -95, 29, 126, -128, 105, 95, -32, -62, -74, 3, 100, -122, 114, 88, -11} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x0070: FILL_ARRAY_DATA  , data: [48, -49, 61, 22, -90, -117, -11, 66} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1 = 1003(0x3eb, float:1.406E-42)
            r4.requestPermissions(r0, r1)
        L37:
            return
    }

    private static final void onCreate$lambda$0(com.softworks.ytlite.MainActivity r2, android.view.View r3) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0018: FILL_ARRAY_DATA  , data: [87, -100, 52, -121, -15, 83} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0020: FILL_ARRAY_DATA  , data: [35, -12, 93, -12, -43, 99, -32, 29} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r2.pickApk()
            return
    }

    private static final void onCreate$lambda$1(com.softworks.ytlite.MainActivity r2, android.view.View r3) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0018: FILL_ARRAY_DATA  , data: [9, 103, 95, -89, -122, -112} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0020: FILL_ARRAY_DATA  , data: [125, 15, 54, -44, -94, -96, 119, 119} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r2.patchApk()
            return
    }

    private final void patchApk() {
            r1 = this;
            java.io.File r0 = r1.selectedApk
            if (r0 != 0) goto L5
            return
        L5:
            r1.doPatch(r0)
            return
    }

    private final void pickApk() {
            r6 = this;
            android.content.Intent r0 = new android.content.Intent
            r1 = 35
            byte[] r1 = new byte[r1]
            r1 = {x007c: FILL_ARRAY_DATA  , data: [52, -84, 82, -108, 67, 61, 3, -65, 60, -84, 66, -125, 66, 32, 73, -16, 54, -74, 95, -119, 66, 122, 40, -63, 16, -116, 105, -94, 99, 23, 50, -36, 16, -116, 98} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x0092: FILL_ARRAY_DATA  , data: [85, -62, 54, -26, 44, 84, 103, -111} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            r0.<init>(r1)
            r1 = r0
            r3 = 0
            r4 = 32
            byte[] r4 = new byte[r4]
            r4 = {x009a: FILL_ARRAY_DATA  , data: [83, -81, 59, -79, 91, 26, 118, 126, 91, -81, 43, -90, 90, 7, 60, 51, 83, -75, 58, -92, 91, 1, 107, 126, 125, -111, 26, -115, 117, 49, 94, 21} // fill-array
            byte[] r5 = new byte[r2]
            r5 = {x00ae: FILL_ARRAY_DATA  , data: [50, -63, 95, -61, 52, 115, 18, 80} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            r1.addCategory(r4)
            r4 = 3
            byte[] r4 = new byte[r4]
            r4 = {x00b6: FILL_ARRAY_DATA  , data: [-92, 62, 106} // fill-array
            byte[] r5 = new byte[r2]
            r5 = {x00bc: FILL_ARRAY_DATA  , data: [-114, 17, 64, 7, 123, -87, 77, 50} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            r1.setType(r4)
            r1 = 1001(0x3e9, float:1.403E-42)
            r6.startActivityForResult(r0, r1)     // Catch: java.lang.Throwable -> L47
            goto L7b
        L47:
            r1 = move-exception
            android.widget.TextView r3 = r6.status
            if (r3 != 0) goto L5f
            r3 = 6
            byte[] r3 = new byte[r3]
            r3 = {x00c4: FILL_ARRAY_DATA  , data: [51, 87, -68, 2, -104, 98} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x00cc: FILL_ARRAY_DATA  , data: [64, 35, -35, 118, -19, 17, -65, 39} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r3, r2)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r3 = 0
        L5f:
            java.lang.String r2 = r1.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "No file picker available: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.String r2 = r2.toString()
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3.setText(r2)
        L7b:
            return
    }

    private final void pickOutputFolder() {
            r5 = this;
            r0 = 8
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Throwable -> L1e
            r2 = 40
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L1e
            r2 = {x0050: FILL_ARRAY_DATA  , data: [-12, 4, -95, 120, -70, 3, 47, 76, -4, 4, -79, 111, -69, 30, 101, 3, -10, 30, -84, 101, -69, 68, 4, 50, -48, 36, -102, 78, -102, 41, 30, 47, -48, 36, -111, 85, -127, 56, 14, 39} // fill-array     // Catch: java.lang.Throwable -> L1e
            byte[] r3 = new byte[r0]     // Catch: java.lang.Throwable -> L1e
            r3 = {x0068: FILL_ARRAY_DATA  , data: [-107, 106, -59, 10, -43, 106, 75, 98} // fill-array     // Catch: java.lang.Throwable -> L1e
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)     // Catch: java.lang.Throwable -> L1e
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L1e
            r2 = 1002(0x3ea, float:1.404E-42)
            r5.startActivityForResult(r1, r2)     // Catch: java.lang.Throwable -> L1e
            goto L4f
        L1e:
            r1 = move-exception
            r2 = 0
            r5.outputDir = r2
            android.widget.TextView r3 = r5.status
            if (r3 != 0) goto L39
            r3 = 6
            byte[] r3 = new byte[r3]
            r3 = {x0070: FILL_ARRAY_DATA  , data: [97, 63, 51, 41, -125, -122} // fill-array
            byte[] r4 = new byte[r0]
            r4 = {x0078: FILL_ARRAY_DATA  , data: [18, 75, 82, 93, -10, -11, 3, 79} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L3a
        L39:
            r2 = r3
        L3a:
            r3 = 44
            byte[] r3 = new byte[r3]
            r3 = {x0080: FILL_ARRAY_DATA  , data: [-15, 109, 72, 112, -80, -61, -33, -11, -45, 73, 102, 52, -29, 68, 51, 4, -112, 77, 113, 53, -80, -43, -109, -64, -47, 73, 96, 56, -29, -114, -36, -27, -60, 77, 118, 36, -7, -122, -48, -15, -45, 85, 102, 121} // fill-array
            byte[] r0 = new byte[r0]
            r0 = {x009a: FILL_ARRAY_DATA  , data: [-80, 61, 3, 80, -61, -90, -77, -112} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r3, r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r2.setText(r0)
        L4f:
            return
    }

    private final java.lang.String queryName(android.net.Uri r8) {
            r7 = this;
            r0 = 0
            android.content.ContentResolver r1 = r7.getContentResolver()     // Catch: java.lang.Throwable -> L47
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r2 = r8
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto L49
            java.io.Closeable r1 = (java.io.Closeable) r1     // Catch: java.lang.Throwable -> L47
            r2 = r1
            android.database.Cursor r2 = (android.database.Cursor) r2     // Catch: java.lang.Throwable -> L40
            r3 = 0
            r4 = 13
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L40
            r4 = {x004a: FILL_ARRAY_DATA  , data: [35, -114, 104, -16, -40, 87, 57, -64, 35, -124, 96, -18, -51} // fill-array     // Catch: java.lang.Throwable -> L40
            r5 = 8
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L40
            r5 = {x0056: FILL_ARRAY_DATA  , data: [124, -22, 1, -125, -88, 59, 88, -71} // fill-array     // Catch: java.lang.Throwable -> L40
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)     // Catch: java.lang.Throwable -> L40
            int r4 = r2.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L40
            if (r4 < 0) goto L3a
            boolean r5 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L40
            if (r5 == 0) goto L3a
            java.lang.String r5 = r2.getString(r4)     // Catch: java.lang.Throwable -> L40
            goto L3b
        L3a:
            r5 = r0
        L3b:
            kotlin.io.CloseableKt.closeFinally(r1, r0)     // Catch: java.lang.Throwable -> L47
            r0 = r5
            goto L49
        L40:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L42
        L42:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r1, r2)     // Catch: java.lang.Throwable -> L47
            throw r3     // Catch: java.lang.Throwable -> L47
        L47:
            r1 = move-exception
        L49:
            return r0
    }

    private final void showDone(java.lang.String r5) {
            r4 = this;
            android.app.AlertDialog$Builder r0 = new android.app.AlertDialog$Builder     // Catch: java.lang.Throwable -> L5a
            r1 = r4
            android.content.Context r1 = (android.content.Context) r1     // Catch: java.lang.Throwable -> L5a
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L5a
            r1 = 14
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L5a
            r1 = {x005c: FILL_ARRAY_DATA  , data: [-101, -76, 12, -35, 113, -82, -63, -81, -90, -91, 20, -37, 109, -21} // fill-array     // Catch: java.lang.Throwable -> L5a
            r2 = 8
            byte[] r3 = new byte[r2]     // Catch: java.lang.Throwable -> L5a
            r3 = {x0068: FILL_ARRAY_DATA  , data: [-53, -43, 120, -66, 25, -114, -94, -64} // fill-array     // Catch: java.lang.Throwable -> L5a
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)     // Catch: java.lang.Throwable -> L5a
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.Throwable -> L5a
            android.app.AlertDialog$Builder r0 = r0.setTitle(r1)     // Catch: java.lang.Throwable -> L5a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
            r1.<init>()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r3 = "Patched APK saved:\n\n"
            java.lang.StringBuilder r1 = r1.append(r3)     // Catch: java.lang.Throwable -> L5a
            java.lang.StringBuilder r1 = r1.append(r5)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r3 = "\n\nYou can share/install it now."
            java.lang.StringBuilder r1 = r1.append(r3)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L5a
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.Throwable -> L5a
            android.app.AlertDialog$Builder r0 = r0.setMessage(r1)     // Catch: java.lang.Throwable -> L5a
            r1 = 2
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L5a
            r1 = {x0070: FILL_ARRAY_DATA  , data: [36, 45} // fill-array     // Catch: java.lang.Throwable -> L5a
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L5a
            r2 = {x0076: FILL_ARRAY_DATA  , data: [107, 102, -46, -66, 25, -114, -121, 106} // fill-array     // Catch: java.lang.Throwable -> L5a
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)     // Catch: java.lang.Throwable -> L5a
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.Throwable -> L5a
            r2 = 0
            android.app.AlertDialog$Builder r0 = r0.setPositiveButton(r1, r2)     // Catch: java.lang.Throwable -> L5a
            r0.show()     // Catch: java.lang.Throwable -> L5a
            goto L5b
        L5a:
            r0 = move-exception
        L5b:
            return
    }

    @Override // android.app.Activity
    protected void onActivityResult(int r17, int r18, android.content.Intent r19) {
            r16 = this;
            r1 = r16
            r2 = r18
            super.onActivityResult(r17, r18, r19)
            r0 = -1
            r3 = 6
            r4 = 8
            r5 = 0
            switch(r17) {
                case 1001: goto L64;
                case 1002: goto L11;
                default: goto Lf;
            }
        Lf:
            goto L1e3
        L11:
            if (r2 != r0) goto L63
            if (r19 == 0) goto L1a
            android.net.Uri r0 = r19.getData()
            goto L1b
        L1a:
            r0 = r5
        L1b:
            if (r0 != 0) goto L1e
            goto L63
        L1e:
            android.net.Uri r0 = r19.getData()
            r1.outputDir = r0
            android.content.ContentResolver r0 = r16.getContentResolver()     // Catch: java.lang.Throwable -> L34
            android.net.Uri r6 = r1.outputDir     // Catch: java.lang.Throwable -> L34
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)     // Catch: java.lang.Throwable -> L34
            r7 = 3
            r0.takePersistableUriPermission(r6, r7)     // Catch: java.lang.Throwable -> L34
            goto L35
        L34:
            r0 = move-exception
        L35:
            android.widget.TextView r0 = r1.status
            if (r0 != 0) goto L4b
            byte[] r0 = new byte[r3]
            r0 = {x01ec: FILL_ARRAY_DATA  , data: [-18, 117, 56, 53, 62, 118} // fill-array
            byte[] r3 = new byte[r4]
            r3 = {x01f4: FILL_ARRAY_DATA  , data: [-99, 1, 89, 65, 75, 5, -67, -87} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r3)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L4c
        L4b:
            r5 = r0
        L4c:
            r0 = 36
            byte[] r0 = new byte[r0]
            r0 = {x01fc: FILL_ARRAY_DATA  , data: [-101, 59, 48, 51, 18, -107, -39, -91, -69, 34, 32, 38, 21, -63, -102, -85, -69, 61, 33, 45, 71, 3, 121, 87, -12, 62, 54, 38, 20, -110, -39, -109, -75, 58, 39, 43} // fill-array
            byte[] r3 = new byte[r4]
            r3 = {x0212: FILL_ARRAY_DATA  , data: [-44, 78, 68, 67, 103, -31, -7, -61} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r3)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r5.setText(r0)
            goto L1e3
        L63:
            return
        L64:
            if (r2 != r0) goto L1e2
            if (r19 == 0) goto L6d
            android.net.Uri r0 = r19.getData()
            goto L6e
        L6d:
            r0 = r5
        L6e:
            if (r0 != 0) goto L72
            goto L1e2
        L72:
            android.net.Uri r0 = r19.getData()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r6 = r0
            java.lang.String r0 = r1.queryName(r6)
            r7 = 10
            if (r0 != 0) goto L90
            byte[] r0 = new byte[r7]
            r0 = {x021a: FILL_ARRAY_DATA  , data: [-1, -101, -67, 0, 87, 33, -60, -15, -5, -111} // fill-array
            byte[] r8 = new byte[r4]
            r8 = {x0224: FILL_ARRAY_DATA  , data: [-117, -6, -49, 103, 50, 85, -22, -112} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r8)
        L90:
            r8 = r0
            java.io.File r0 = new java.io.File
            java.io.File r9 = r16.getCacheDir()
            r0.<init>(r9, r8)
            r9 = r0
            android.content.ContentResolver r0 = r16.getContentResolver()     // Catch: java.lang.Throwable -> L17b
            java.io.InputStream r0 = r0.openInputStream(r6)     // Catch: java.lang.Throwable -> L17b
            if (r0 == 0) goto Ldf
            r10 = r0
            java.io.Closeable r10 = (java.io.Closeable) r10     // Catch: java.lang.Throwable -> L17b
            r0 = r10
            java.io.InputStream r0 = (java.io.InputStream) r0     // Catch: java.lang.Throwable -> Ld6
            r11 = r0
            r12 = 0
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> Ld6
            r0.<init>(r9)     // Catch: java.lang.Throwable -> Ld6
            r13 = r0
            java.io.Closeable r13 = (java.io.Closeable) r13     // Catch: java.lang.Throwable -> Ld6
            r0 = r13
            java.io.FileOutputStream r0 = (java.io.FileOutputStream) r0     // Catch: java.lang.Throwable -> Lcd
            r14 = 0
            r15 = r0
            java.io.OutputStream r15 = (java.io.OutputStream) r15     // Catch: java.lang.Throwable -> Lcd
            r3 = 0
            r4 = 2
            long r3 = kotlin.io.ByteStreamsKt.copyTo$default(r11, r15, r3, r4, r5)     // Catch: java.lang.Throwable -> Lcd
            kotlin.io.CloseableKt.closeFinally(r13, r5)     // Catch: java.lang.Throwable -> Ld6
            java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> Ld6
            kotlin.io.CloseableKt.closeFinally(r10, r5)     // Catch: java.lang.Throwable -> L17b
            goto Ldf
        Lcd:
            r0 = move-exception
            r3 = r0
            throw r3     // Catch: java.lang.Throwable -> Ld0
        Ld0:
            r0 = move-exception
            r4 = r0
            kotlin.io.CloseableKt.closeFinally(r13, r3)     // Catch: java.lang.Throwable -> Ld6
            throw r4     // Catch: java.lang.Throwable -> Ld6
        Ld6:
            r0 = move-exception
            r3 = r0
            throw r3     // Catch: java.lang.Throwable -> Ld9
        Ld9:
            r0 = move-exception
            r4 = r0
            kotlin.io.CloseableKt.closeFinally(r10, r3)     // Catch: java.lang.Throwable -> L17b
            throw r4     // Catch: java.lang.Throwable -> L17b
        Ldf:
            r1.selectedApk = r9     // Catch: java.lang.Throwable -> L17b
            android.widget.TextView r0 = r1.tvSelected     // Catch: java.lang.Throwable -> L17b
            if (r0 != 0) goto Lf9
            byte[] r0 = new byte[r7]     // Catch: java.lang.Throwable -> L17b
            r0 = {x022c: FILL_ARRAY_DATA  , data: [18, -116, -121, -59, -99, -32, -59, -58, 3, -98} // fill-array     // Catch: java.lang.Throwable -> L17b
            r3 = 8
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> L17b
            r4 = {x0236: FILL_ARRAY_DATA  , data: [102, -6, -44, -96, -15, -123, -90, -78} // fill-array     // Catch: java.lang.Throwable -> L17b
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r4)     // Catch: java.lang.Throwable -> L17b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)     // Catch: java.lang.Throwable -> L17b
            r0 = r5
        Lf9:
            long r3 = r9.length()     // Catch: java.lang.Throwable -> L17b
            r10 = 1024(0x400, float:1.435E-42)
            long r10 = (long) r10     // Catch: java.lang.Throwable -> L17b
            long r3 = r3 / r10
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L17b
            r10.<init>()     // Catch: java.lang.Throwable -> L17b
            java.lang.String r11 = "Selected: "
            java.lang.StringBuilder r10 = r10.append(r11)     // Catch: java.lang.Throwable -> L17b
            java.lang.StringBuilder r10 = r10.append(r8)     // Catch: java.lang.Throwable -> L17b
            java.lang.String r11 = "\n("
            java.lang.StringBuilder r10 = r10.append(r11)     // Catch: java.lang.Throwable -> L17b
            java.lang.StringBuilder r3 = r10.append(r3)     // Catch: java.lang.Throwable -> L17b
            java.lang.String r4 = " KB)"
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> L17b
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L17b
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Throwable -> L17b
            r0.setText(r3)     // Catch: java.lang.Throwable -> L17b
            android.widget.Button r0 = r1.btnPatch     // Catch: java.lang.Throwable -> L17b
            if (r0 != 0) goto L143
            r3 = 8
            byte[] r0 = new byte[r3]     // Catch: java.lang.Throwable -> L17b
            r0 = {x023e: FILL_ARRAY_DATA  , data: [27, -44, -9, -11, 19, -20, 110, -17} // fill-array     // Catch: java.lang.Throwable -> L17b
            r3 = 8
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> L17b
            r4 = {x0246: FILL_ARRAY_DATA  , data: [121, -96, -103, -91, 114, -104, 13, -121} // fill-array     // Catch: java.lang.Throwable -> L17b
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r4)     // Catch: java.lang.Throwable -> L17b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)     // Catch: java.lang.Throwable -> L17b
            r0 = r5
        L143:
            r3 = 1
            r0.setEnabled(r3)     // Catch: java.lang.Throwable -> L17b
            android.widget.TextView r0 = r1.status     // Catch: java.lang.Throwable -> L17b
            if (r0 != 0) goto L160
            r3 = 6
            byte[] r0 = new byte[r3]     // Catch: java.lang.Throwable -> L17b
            r0 = {x024e: FILL_ARRAY_DATA  , data: [-84, -13, -105, 119, 122, -3} // fill-array     // Catch: java.lang.Throwable -> L17b
            r3 = 8
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> L17b
            r4 = {x0256: FILL_ARRAY_DATA  , data: [-33, -121, -10, 3, 15, -114, 34, 77} // fill-array     // Catch: java.lang.Throwable -> L17b
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r4)     // Catch: java.lang.Throwable -> L17b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)     // Catch: java.lang.Throwable -> L17b
            r0 = r5
        L160:
            r3 = 37
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L17b
            r3 = {x025e: FILL_ARRAY_DATA  , data: [-108, 102, 10, -93, -82, 101, 4, 14, -74, 66, 36, -25, -3, -30, -24, -1, -11, 85, 41, -20, -78, 115, 13, 75, -70, 67, 53, -13, -88, 116, 72, 13, -70, 90, 37, -26, -81} // fill-array     // Catch: java.lang.Throwable -> L17b
            r4 = 8
            byte[] r10 = new byte[r4]     // Catch: java.lang.Throwable -> L17b
            r10 = {x0276: FILL_ARRAY_DATA  , data: [-43, 54, 65, -125, -35, 0, 104, 107} // fill-array     // Catch: java.lang.Throwable -> L17b
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r10)     // Catch: java.lang.Throwable -> L17b
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Throwable -> L17b
            r0.setText(r3)     // Catch: java.lang.Throwable -> L17b
            r16.pickOutputFolder()     // Catch: java.lang.Throwable -> L17b
            goto L1e3
        L17b:
            r0 = move-exception
            android.widget.TextView r3 = r1.status
            if (r3 != 0) goto L195
            r3 = 6
            byte[] r3 = new byte[r3]
            r3 = {x027e: FILL_ARRAY_DATA  , data: [-43, -115, -116, -54, 22, -6} // fill-array
            r4 = 8
            byte[] r10 = new byte[r4]
            r10 = {x0286: FILL_ARRAY_DATA  , data: [-90, -7, -19, -66, 99, -119, -27, 1} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r10)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r3 = r5
        L195:
            java.lang.String r4 = r0.getMessage()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Failed to read APK: "
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.StringBuilder r4 = r10.append(r4)
            java.lang.String r4 = r4.toString()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r3.setText(r4)
            android.widget.TextView r3 = r1.tvSelected
            if (r3 != 0) goto L1c9
            byte[] r3 = new byte[r7]
            r3 = {x028e: FILL_ARRAY_DATA  , data: [64, -84, -27, 31, -81, -19, 55, 111, 81, -66} // fill-array
            r4 = 8
            byte[] r7 = new byte[r4]
            r7 = {x0298: FILL_ARRAY_DATA  , data: [52, -38, -74, 122, -61, -120, 84, 27} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r7)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L1cc
        L1c9:
            r4 = 8
            r5 = r3
        L1cc:
            r3 = 15
            byte[] r3 = new byte[r3]
            r3 = {x02a0: FILL_ARRAY_DATA  , data: [-6, 49, -126, 19, 120, 105, -46, 42, -47, 50, -57, 49, 92, 71, -106} // fill-array
            byte[] r4 = new byte[r4]
            r4 = {x02ac: FILL_ARRAY_DATA  , data: [-76, 94, -94, 82, 40, 34, -14, 89} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r5.setText(r3)
            goto L1e3
        L1e2:
            return
        L1e3:
            return
    }

    @Override // android.app.Activity
    protected void onCreate(android.os.Bundle r6) {
            r5 = this;
            super.onCreate(r6)
            int r0 = com.softworks.ytlite.R.layout.activity_main
            r5.setContentView(r0)
            int r0 = com.softworks.ytlite.R.id.tvStatus
            android.view.View r0 = r5.findViewById(r0)
            r1 = 17
            byte[] r2 = new byte[r1]
            r2 = {x0132: FILL_ARRAY_DATA  , data: [-103, -99, 16, -94, 17, 107, 53, 6, -67, -115, 55, -94, 111, 44, 126, 95, -42} // fill-array
            r3 = 8
            byte[] r4 = new byte[r3]
            r4 = {x0140: FILL_ARRAY_DATA  , data: [-1, -12, 126, -58, 71, 2, 80, 113} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5.status = r0
            int r0 = com.softworks.ytlite.R.id.tvSelected
            android.view.View r0 = r5.findViewById(r0)
            byte[] r2 = new byte[r1]
            r2 = {x0148: FILL_ARRAY_DATA  , data: [-30, 64, 2, 122, 33, 43, 126, 56, -58, 80, 37, 122, 95, 108, 53, 97, -83} // fill-array
            byte[] r4 = new byte[r3]
            r4 = {x0156: FILL_ARRAY_DATA  , data: [-124, 41, 108, 30, 119, 66, 27, 79} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5.tvSelected = r0
            int r0 = com.softworks.ytlite.R.id.tvOutput
            android.view.View r0 = r5.findViewById(r0)
            byte[] r2 = new byte[r1]
            r2 = {x015e: FILL_ARRAY_DATA  , data: [88, -61, 20, -60, -98, -84, -12, -66, 124, -45, 51, -60, -32, -21, -65, -25, 23} // fill-array
            byte[] r4 = new byte[r3]
            r4 = {x016c: FILL_ARRAY_DATA  , data: [62, -86, 122, -96, -56, -59, -111, -55} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5.tvOutput = r0
            int r0 = com.softworks.ytlite.R.id.btnPickApk
            android.view.View r0 = r5.findViewById(r0)
            byte[] r2 = new byte[r1]
            r2 = {x0174: FILL_ARRAY_DATA  , data: [-110, 53, -31, 97, -18, -63, -28, 87, -74, 37, -58, 97, -112, -122, -81, 14, -35} // fill-array
            byte[] r4 = new byte[r3]
            r4 = {x0182: FILL_ARRAY_DATA  , data: [-12, 92, -113, 5, -72, -88, -127, 32} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            android.widget.Button r0 = (android.widget.Button) r0
            r5.btnPickApk = r0
            int r0 = com.softworks.ytlite.R.id.btnPatch
            android.view.View r0 = r5.findViewById(r0)
            byte[] r1 = new byte[r1]
            r1 = {x018a: FILL_ARRAY_DATA  , data: [111, -112, -79, 118, 65, 122, 120, 34, 75, -128, -106, 118, 63, 61, 51, 123, 32} // fill-array
            byte[] r2 = new byte[r3]
            r2 = {x0198: FILL_ARRAY_DATA  , data: [9, -7, -33, 18, 23, 19, 29, 85} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.widget.Button r0 = (android.widget.Button) r0
            r5.btnPatch = r0
            r5.ensureNotificationPermission()
            android.widget.Button r0 = r5.btnPickApk
            r1 = 0
            if (r0 != 0) goto Laf
            r0 = 10
            byte[] r0 = new byte[r0]
            r0 = {x01a0: FILL_ARRAY_DATA  , data: [79, 36, -92, 99, 34, 22, -115, -103, 93, 59} // fill-array
            byte[] r2 = new byte[r3]
            r2 = {x01aa: FILL_ARRAY_DATA  , data: [45, 80, -54, 51, 75, 117, -26, -40} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        Laf:
            com.softworks.ytlite.MainActivity$$ExternalSyntheticLambda2 r2 = new com.softworks.ytlite.MainActivity$$ExternalSyntheticLambda2
            r2.<init>(r5)
            r0.setOnClickListener(r2)
            android.widget.Button r0 = r5.btnPatch
            if (r0 != 0) goto Lcd
            byte[] r0 = new byte[r3]
            r0 = {x01b2: FILL_ARRAY_DATA  , data: [116, 72, 122, 66, -26, -79, -124, -30} // fill-array
            byte[] r2 = new byte[r3]
            r2 = {x01ba: FILL_ARRAY_DATA  , data: [22, 60, 20, 18, -121, -59, -25, -118} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        Lcd:
            com.softworks.ytlite.MainActivity$$ExternalSyntheticLambda3 r2 = new com.softworks.ytlite.MainActivity$$ExternalSyntheticLambda3
            r2.<init>(r5)
            r0.setOnClickListener(r2)
            android.widget.Button r0 = r5.btnPatch
            if (r0 != 0) goto Leb
            byte[] r0 = new byte[r3]
            r0 = {x01c2: FILL_ARRAY_DATA  , data: [55, 90, -11, -76, 123, -61, 85, 116} // fill-array
            byte[] r2 = new byte[r3]
            r2 = {x01ca: FILL_ARRAY_DATA  , data: [85, 46, -101, -28, 26, -73, 54, 28} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        Leb:
            r2 = 0
            r0.setEnabled(r2)
            android.widget.TextView r0 = r5.status
            if (r0 != 0) goto L106
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x01d2: FILL_ARRAY_DATA  , data: [118, 95, -60, 5, -96, 18} // fill-array
            byte[] r2 = new byte[r3]
            r2 = {x01da: FILL_ARRAY_DATA  , data: [5, 43, -91, 113, -43, 97, -6, 118} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L107
        L106:
            r1 = r0
        L107:
            r0 = 42
            byte[] r0 = new byte[r0]
            r0 = {x01e2: FILL_ARRAY_DATA  , data: [85, 53, 25, 103, -34, -80, -27, 85, 92, 0, 77, 64, -45, -72, -8, 85, -18, -31, -83, 3, -40, -75, -27, 26, 127, 4, 25, 66, -43, -3, -53, 37, 71, 65, 77, 76, -101, -83, -21, 1, 111, 9} // fill-array
            byte[] r2 = new byte[r3]
            r2 = {x01fc: FILL_ARRAY_DATA  , data: [12, 97, 57, 35, -69, -35, -118, 117} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1.setText(r0)
            java.lang.String r0 = com.softworks.ytlite.MainActivity.TAG
            r1 = 13
            byte[] r1 = new byte[r1]
            r1 = {x0204: FILL_ARRAY_DATA  , data: [88, -63, 51, -110, 72, 17, -106, 86, 90, -59, 38, -107, 89} // fill-array
            byte[] r2 = new byte[r3]
            r2 = {x0210: FILL_ARRAY_DATA  , data: [40, -96, 71, -15, 32, 116, -28, 118} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            android.util.Log.i(r0, r1)
            return
    }
}
