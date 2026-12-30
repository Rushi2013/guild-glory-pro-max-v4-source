package x9.q4;
/* compiled from: a.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 .2\u00020\u0001:\u0001.B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0004H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0010H\u0002J\b\u0010\u0016\u001a\u00020\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\u0002J\u0012\u0010\u001a\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\rH\u0016J\u0012\u0010\u001e\u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\u0012\u0010!\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\b\u0010$\u001a\u00020\rH\u0014J\b\u0010%\u001a\u00020\rH\u0002J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0004H\u0002J\u0010\u0010)\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J\u0012\u0010*\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010+\u001a\u00020\rH\u0002J\u0010\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lx9/q4/a;", "Landroid/app/Activity;", "()V", "finished", "", "locked", "maintenanceShown", "redirectsDone", "", "scheduledRedirects", "ui", "Landroid/os/Handler;", "applyRemote", "", "expired", "link", "", "reopen", "modified", "buildCheckingUi", "Landroid/view/View;", "msg", "buildMaintenanceUi", "buildModifiedUi", "dp", "v", "fireRedirects", "matchWrap", "Landroid/widget/LinearLayout$LayoutParams;", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "onResume", "openOriginal", "root", "Landroid/widget/LinearLayout;", "center", "runGateCheck", "showMaintenance", "showModified", "toast", "s", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes5.dex */
public final class a extends android.app.Activity {
    public static final x9.q4.a.Companion Companion = null;
    private static final int REDIRECTS = 3;
    private static final long REDIRECT_GAP_MS = 2000;
    private static final java.lang.String TAG = null;
    private boolean finished;
    private boolean locked;
    private boolean maintenanceShown;
    private int redirectsDone;
    private int scheduledRedirects;
    private final android.os.Handler ui;

    /* compiled from: a.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lx9/q4/a$Companion;", "", "()V", "REDIRECTS", "", "REDIRECT_GAP_MS", "", "TAG", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes5.dex */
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

    public static /* synthetic */ void $r8$lambda$NIjecZv11Vz6EfNtvlOTkNsrzvg(x9.q4.a r0) {
            onResume$lambda$1(r0)
            return
    }

    public static /* synthetic */ void $r8$lambda$bUBlZfVVMcHDeXYknYaL1XADV9U(x9.q4.a r0, java.lang.String r1) {
            fireRedirects$lambda$5(r0, r1)
            return
    }

    public static /* synthetic */ void $r8$lambda$bzV_leszO1t6msqmEj_wdfLqOLU(x9.q4.a r0, boolean r1) {
            runGateCheck$lambda$3(r0, r1)
            return
    }

    /* renamed from: $r8$lambda$jpy5fH7-VMsE2H9793n7VcKeF_Y  reason: not valid java name */
    public static /* synthetic */ void m1508$r8$lambda$jpy5fH7VMsE2H9793n7VcKeF_Y(x9.q4.a r0, boolean r1, java.lang.String r2, boolean r3, boolean r4) {
            runGateCheck$lambda$3$lambda$2(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void $r8$lambda$li3FaVy0nq6YeVfpUhap4x9k9gk(x9.q4.a r0, boolean r1, boolean r2, java.lang.String r3) {
            onResume$lambda$1$lambda$0(r0, r1, r2, r3)
            return
    }

    static {
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = 90
            r0[r1] = r2
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x001e: FILL_ARRAY_DATA  , data: [59, -120, -106, -81, -108, 60, 123, 85} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            x9.q4.a.TAG = r0
            x9.q4.a$Companion r0 = new x9.q4.a$Companion
            r1 = 0
            r0.<init>(r1)
            x9.q4.a.Companion = r0
            return
    }

    public a() {
            r2 = this;
            r2.<init>()
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.ui = r0
            return
    }

    private final void applyRemote(boolean r4, java.lang.String r5, boolean r6, boolean r7) {
            r3 = this;
            if (r7 == 0) goto L6
            r3.showModified()
            goto L35
        L6:
            r0 = 0
            if (r4 == 0) goto L2b
            r1 = r5
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = 1
            if (r1 == 0) goto L18
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            if (r1 == 0) goto L16
            goto L18
        L16:
            r1 = r0
            goto L19
        L18:
            r1 = r2
        L19:
            if (r1 != 0) goto L2b
            r3.locked = r2
            if (r6 == 0) goto L27
            boolean r0 = r3.maintenanceShown
            if (r0 == 0) goto L27
            r3.fireRedirects(r5)
            goto L35
        L27:
            r3.showMaintenance(r5)
            goto L35
        L2b:
            com.softworks.ytlite.n r1 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L36
            r1.a4()     // Catch: java.lang.Throwable -> L36
            r3.locked = r0
            r3.openOriginal()
        L35:
            return
        L36:
            r0 = move-exception
            return
    }

    static /* synthetic */ void applyRemote$default(x9.q4.a r1, boolean r2, java.lang.String r3, boolean r4, boolean r5, int r6, java.lang.Object r7) {
            r7 = r6 & 4
            r0 = 0
            if (r7 == 0) goto L6
            r4 = r0
        L6:
            r6 = r6 & 8
            if (r6 == 0) goto Lb
            r5 = r0
        Lb:
            r1.applyRemote(r2, r3, r4, r5)
            return
    }

    private final android.view.View buildCheckingUi(java.lang.String r8) {
            r7 = this;
            r0 = 1
            android.widget.LinearLayout r0 = r7.root(r0)
            android.widget.TextView r1 = new android.widget.TextView
            r2 = r7
            android.content.Context r2 = (android.content.Context) r2
            r1.<init>(r2)
            r2 = 9
            byte[] r2 = new byte[r2]
            r2 = {x0096: FILL_ARRAY_DATA  , data: [30, 25, -44, -40, -36, 55, 33, 40, 94} // fill-array
            r3 = 8
            byte[] r4 = new byte[r3]
            r4 = {x00a0: FILL_ARRAY_DATA  , data: [-4, -103, 118, 58, 92, -107, -61, -88} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.setText(r2)
            r2 = 1109917696(0x42280000, float:42.0)
            r1.setTextSize(r2)
            r2 = 7
            byte[] r4 = new byte[r2]
            r4 = {x00a8: FILL_ARRAY_DATA  , data: [116, -62, -89, 85, 14, 126, 89} // fill-array
            byte[] r5 = new byte[r3]
            r5 = {x00b0: FILL_ARRAY_DATA  , data: [87, -15, -30, 20, 56, 56, 31, 99} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            int r4 = android.graphics.Color.parseColor(r4)
            r1.setTextColor(r4)
            r4 = 17
            r1.setGravity(r4)
            r5 = r1
            android.view.View r5 = (android.view.View) r5
            android.widget.LinearLayout$LayoutParams r6 = r7.matchWrap()
            android.view.ViewGroup$LayoutParams r6 = (android.view.ViewGroup.LayoutParams) r6
            r0.addView(r5, r6)
            android.widget.TextView r5 = new android.widget.TextView
            r6 = r7
            android.content.Context r6 = (android.content.Context) r6
            r5.<init>(r6)
            r6 = r8
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r5.setText(r6)
            r6 = 1099431936(0x41880000, float:17.0)
            r5.setTextSize(r6)
            byte[] r2 = new byte[r2]
            r2 = {x00b8: FILL_ARRAY_DATA  , data: [-36, 20, -125, 72, -110, -54, 102} // fill-array
            byte[] r3 = new byte[r3]
            r3 = {x00c0: FILL_ARRAY_DATA  , data: [-1, 87, -69, 12, -96, -113, 86, -107} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            int r2 = android.graphics.Color.parseColor(r2)
            r5.setTextColor(r2)
            r5.setGravity(r4)
            r2 = 18
            int r2 = r7.dp(r2)
            r3 = 0
            r5.setPadding(r3, r2, r3, r3)
            r2 = r5
            android.view.View r2 = (android.view.View) r2
            android.widget.LinearLayout$LayoutParams r3 = r7.matchWrap()
            android.view.ViewGroup$LayoutParams r3 = (android.view.ViewGroup.LayoutParams) r3
            r0.addView(r2, r3)
            r2 = r0
            android.view.View r2 = (android.view.View) r2
            return r2
    }

    private final android.view.View buildMaintenanceUi() {
            r12 = this;
            android.widget.ScrollView r0 = new android.widget.ScrollView
            r1 = r12
            android.content.Context r1 = (android.content.Context) r1
            r0.<init>(r1)
            r1 = 1
            r0.setFillViewport(r1)
            android.widget.LinearLayout r2 = r12.root(r1)
            r3 = 17
            r2.setGravity(r3)
            android.widget.TextView r4 = new android.widget.TextView
            r5 = r12
            android.content.Context r5 = (android.content.Context) r5
            r4.<init>(r5)
            r5 = 3
            byte[] r5 = new byte[r5]
            r5 = {x013e: FILL_ARRAY_DATA  , data: [82, -3, 62} // fill-array
            r6 = 8
            byte[] r7 = new byte[r6]
            r7 = {x0144: FILL_ARRAY_DATA  , data: [-80, 103, -98, -86, -72, 108, 2, 123} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r7)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r4.setText(r5)
            r5 = 1113587712(0x42600000, float:56.0)
            r4.setTextSize(r5)
            r4.setGravity(r3)
            r5 = r4
            android.view.View r5 = (android.view.View) r5
            android.widget.LinearLayout$LayoutParams r7 = r12.matchWrap()
            android.view.ViewGroup$LayoutParams r7 = (android.view.ViewGroup.LayoutParams) r7
            r2.addView(r5, r7)
            android.widget.TextView r5 = new android.widget.TextView
            r7 = r12
            android.content.Context r7 = (android.content.Context) r7
            r5.<init>(r7)
            r7 = 15
            byte[] r7 = new byte[r7]
            r7 = {x014c: FILL_ARRAY_DATA  , data: [30, 37, 123, -10, 5, -30, 64, 69, 46, 36, 106, -2, 3, -30, 4} // fill-array
            byte[] r8 = new byte[r6]
            r8 = {x0158: FILL_ARRAY_DATA  , data: [75, 85, 31, -105, 113, -121, 96, 23} // fill-array
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r8)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r5.setText(r7)
            r7 = 1104150528(0x41d00000, float:26.0)
            r5.setTextSize(r7)
            r7 = 0
            r5.setTypeface(r7, r1)
            r1 = -1
            r5.setTextColor(r1)
            r5.setGravity(r3)
            r7 = 14
            int r7 = r12.dp(r7)
            r8 = 6
            int r8 = r12.dp(r8)
            r9 = 0
            r5.setPadding(r9, r7, r9, r8)
            r7 = r5
            android.view.View r7 = (android.view.View) r7
            android.widget.LinearLayout$LayoutParams r8 = r12.matchWrap()
            android.view.ViewGroup$LayoutParams r8 = (android.view.ViewGroup.LayoutParams) r8
            r2.addView(r7, r8)
            android.widget.TextView r7 = new android.widget.TextView
            r8 = r12
            android.content.Context r8 = (android.content.Context) r8
            r7.<init>(r8)
            r8 = 54
            byte[] r8 = new byte[r8]
            r8 = {x0160: FILL_ARRAY_DATA  , data: [-12, -79, 89, 21, -56, 0, 89, -119, -57, -30, 94, 31, -47, 0, 70, -97, -107, -16, 65, 17, -42, 76, 78, -114, -39, -12, 25, 122, -17, 76, 74, -115, -58, -12, 23, 5, -49, 68, 78, -104, -48, -79, 67, 31, -97, 67, 64, -126, -63, -8, 89, 5, -38, 14} // fill-array
            byte[] r10 = new byte[r6]
            r10 = {x0180: FILL_ARRAY_DATA  , data: [-75, -111, 55, 112, -65, 32, 47, -20} // fill-array
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r8, r10)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r7.setText(r8)
            r8 = 1097859072(0x41700000, float:15.0)
            r7.setTextSize(r8)
            r8 = 7
            byte[] r10 = new byte[r8]
            r10 = {x0188: FILL_ARRAY_DATA  , data: [43, -29, 47, 90, 41, 43, -15} // fill-array
            byte[] r11 = new byte[r6]
            r11 = {x0190: FILL_ARRAY_DATA  , data: [8, -38, 110, 27, 31, 105, -55, 69} // fill-array
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r11)
            int r10 = android.graphics.Color.parseColor(r10)
            r7.setTextColor(r10)
            r7.setGravity(r3)
            r10 = 4
            int r10 = r12.dp(r10)
            r11 = 28
            int r11 = r12.dp(r11)
            r7.setPadding(r9, r10, r9, r11)
            r9 = r7
            android.view.View r9 = (android.view.View) r9
            android.widget.LinearLayout$LayoutParams r10 = r12.matchWrap()
            android.view.ViewGroup$LayoutParams r10 = (android.view.ViewGroup.LayoutParams) r10
            r2.addView(r9, r10)
            android.widget.TextView r9 = new android.widget.TextView
            r10 = r12
            android.content.Context r10 = (android.content.Context) r10
            r9.<init>(r10)
            r10 = 33
            byte[] r10 = new byte[r10]
            r10 = {x0198: FILL_ARRAY_DATA  , data: [-42, -56, -37, -42, -108, -3, -83, -86, -81, -59, -53, -42, -111, -15, -91, -81, -3, -62, -51, -126, -122, -16, -31, -75, -25, -56, -36, -126, -113, -19, 35, 70, 41} // fill-array
            byte[] r11 = new byte[r6]
            r11 = {x01ae: FILL_ARRAY_DATA  , data: [-113, -89, -82, -10, -29, -108, -63, -58} // fill-array
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r11)
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            r9.setText(r10)
            r10 = 1095761920(0x41500000, float:13.0)
            r9.setTextSize(r10)
            byte[] r8 = new byte[r8]
            r8 = {x01b6: FILL_ARRAY_DATA  , data: [-19, 93, 15, -24, -67, -12, -1} // fill-array
            byte[] r6 = new byte[r6]
            r6 = {x01be: FILL_ARRAY_DATA  , data: [-50, 104, 73, -34, -1, -61, -71, -11} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r8, r6)
            int r6 = android.graphics.Color.parseColor(r6)
            r9.setTextColor(r6)
            r9.setGravity(r3)
            r3 = r9
            android.view.View r3 = (android.view.View) r3
            android.widget.LinearLayout$LayoutParams r6 = r12.matchWrap()
            android.view.ViewGroup$LayoutParams r6 = (android.view.ViewGroup.LayoutParams) r6
            r2.addView(r3, r6)
            r3 = r2
            android.view.View r3 = (android.view.View) r3
            android.widget.FrameLayout$LayoutParams r6 = new android.widget.FrameLayout$LayoutParams
            r6.<init>(r1, r1)
            android.view.ViewGroup$LayoutParams r6 = (android.view.ViewGroup.LayoutParams) r6
            r0.addView(r3, r6)
            r1 = r0
            android.view.View r1 = (android.view.View) r1
            return r1
    }

    private final android.view.View buildModifiedUi() {
            r11 = this;
            android.widget.ScrollView r0 = new android.widget.ScrollView
            r1 = r11
            android.content.Context r1 = (android.content.Context) r1
            r0.<init>(r1)
            r1 = 1
            r0.setFillViewport(r1)
            android.widget.LinearLayout r2 = r11.root(r1)
            r3 = 17
            r2.setGravity(r3)
            android.widget.TextView r4 = new android.widget.TextView
            r5 = r11
            android.content.Context r5 = (android.content.Context) r5
            r4.<init>(r5)
            r5 = 3
            byte[] r5 = new byte[r5]
            r5 = {x00f8: FILL_ARRAY_DATA  , data: [-49, 114, 69} // fill-array
            r6 = 8
            byte[] r7 = new byte[r6]
            r7 = {x00fe: FILL_ARRAY_DATA  , data: [45, -24, -27, 79, 73, -124, 119, 125} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r7)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r4.setText(r5)
            r5 = 1113587712(0x42600000, float:56.0)
            r4.setTextSize(r5)
            r4.setGravity(r3)
            r5 = r4
            android.view.View r5 = (android.view.View) r5
            android.widget.LinearLayout$LayoutParams r7 = r11.matchWrap()
            android.view.ViewGroup$LayoutParams r7 = (android.view.ViewGroup.LayoutParams) r7
            r2.addView(r5, r7)
            android.widget.TextView r5 = new android.widget.TextView
            r7 = r11
            android.content.Context r7 = (android.content.Context) r7
            r5.<init>(r7)
            r7 = 12
            byte[] r7 = new byte[r7]
            r7 = {x0106: FILL_ARRAY_DATA  , data: [53, 120, 124, 101, -124, -112, 50, -111, 18, 97, 105, 33} // fill-array
            byte[] r8 = new byte[r6]
            r8 = {x0110: FILL_ARRAY_DATA  , data: [116, 8, 12, 69, -23, -1, 86, -8} // fill-array
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r8)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r5.setText(r7)
            r7 = 1104150528(0x41d00000, float:26.0)
            r5.setTextSize(r7)
            r7 = 0
            r5.setTypeface(r7, r1)
            r1 = -1
            r5.setTextColor(r1)
            r5.setGravity(r3)
            r7 = 14
            int r7 = r11.dp(r7)
            r8 = 6
            int r8 = r11.dp(r8)
            r9 = 0
            r5.setPadding(r9, r7, r9, r8)
            r7 = r5
            android.view.View r7 = (android.view.View) r7
            android.widget.LinearLayout$LayoutParams r8 = r11.matchWrap()
            android.view.ViewGroup$LayoutParams r8 = (android.view.ViewGroup.LayoutParams) r8
            r2.addView(r7, r8)
            android.widget.TextView r7 = new android.widget.TextView
            r8 = r11
            android.content.Context r8 = (android.content.Context) r8
            r7.<init>(r8)
            r8 = 56
            byte[] r8 = new byte[r8]
            r8 = {x0118: FILL_ARRAY_DATA  , data: [20, -83, 42, -71, -22, 64, -111, 73, 96, -78, 34, -71, -22, 76, -114, 93, 41, -93, 42, -81, -82, 15, -21, 112, 46, -74, 55, -85, -90, 77, -63, 86, 50, -84, 36, -93, -92, 64, -115, 25, 33, -75, 51, -22, -66, 78, -63, 90, 47, -85, 55, -93, -92, 84, -124, 23} // fill-array
            byte[] r10 = new byte[r6]
            r10 = {x0138: FILL_ARRAY_DATA  , data: [64, -59, 67, -54, -54, 33, -31, 57} // fill-array
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r8, r10)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            r7.setText(r8)
            r8 = 1097859072(0x41700000, float:15.0)
            r7.setTextSize(r8)
            r8 = 7
            byte[] r8 = new byte[r8]
            r8 = {x0140: FILL_ARRAY_DATA  , data: [-92, 89, -71, -98, 16, -27, -49} // fill-array
            byte[] r6 = new byte[r6]
            r6 = {x0148: FILL_ARRAY_DATA  , data: [-121, 96, -8, -33, 38, -89, -9, 126} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r8, r6)
            int r6 = android.graphics.Color.parseColor(r6)
            r7.setTextColor(r6)
            r7.setGravity(r3)
            r3 = 4
            int r3 = r11.dp(r3)
            r6 = 28
            int r6 = r11.dp(r6)
            r7.setPadding(r9, r3, r9, r6)
            r3 = r7
            android.view.View r3 = (android.view.View) r3
            android.widget.LinearLayout$LayoutParams r6 = r11.matchWrap()
            android.view.ViewGroup$LayoutParams r6 = (android.view.ViewGroup.LayoutParams) r6
            r2.addView(r3, r6)
            r3 = r2
            android.view.View r3 = (android.view.View) r3
            android.widget.FrameLayout$LayoutParams r6 = new android.widget.FrameLayout$LayoutParams
            r6.<init>(r1, r1)
            android.view.ViewGroup$LayoutParams r6 = (android.view.ViewGroup.LayoutParams) r6
            r0.addView(r3, r6)
            r1 = r0
            android.view.View r1 = (android.view.View) r1
            return r1
    }

    private final int dp(int r3) {
            r2 = this;
            float r0 = (float) r3
            android.content.res.Resources r1 = r2.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r1 = r1.density
            float r0 = r0 * r1
            int r0 = java.lang.Math.round(r0)
            return r0
    }

    private final void fireRedirects(java.lang.String r11) {
            r10 = this;
            boolean r0 = r10.finished
            if (r0 == 0) goto L5
            return
        L5:
            if (r11 != 0) goto L12
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE
            java.lang.String r0 = r0.getRedirectUrl()
            if (r0 != 0) goto L13
            java.lang.String r0 = ""
            goto L13
        L12:
            r0 = r11
        L13:
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r0 = r0.toString()
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            r2 = 1
            if (r1 != 0) goto L29
            r1 = r2
            goto L2a
        L29:
            r1 = 0
        L2a:
            if (r1 == 0) goto L2d
            return
        L2d:
            int r1 = r10.scheduledRedirects
            r3 = 3
            if (r1 < r3) goto L33
            return
        L33:
            int r1 = r10.redirectsDone
            r4 = r1
        L36:
            if (r4 >= r3) goto L56
            int r5 = r10.scheduledRedirects
            if (r5 >= r3) goto L56
            int r5 = r10.scheduledRedirects
            int r5 = r5 + r2
            r10.scheduledRedirects = r5
            r5 = r4
            int r6 = r4 - r1
            long r6 = (long) r6
            r8 = 2000(0x7d0, double:9.88E-321)
            long r6 = r6 * r8
            android.os.Handler r8 = r10.ui
            x9.q4.a$$ExternalSyntheticLambda3 r9 = new x9.q4.a$$ExternalSyntheticLambda3
            r9.<init>(r10, r0)
            r8.postDelayed(r9, r6)
            int r4 = r4 + 1
            goto L36
        L56:
            return
    }

    private static final void fireRedirects$lambda$5(x9.q4.a r5, java.lang.String r6) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x006e: FILL_ARRAY_DATA  , data: [-56, 106, -105, 76, 59, 126} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0076: FILL_ARRAY_DATA  , data: [-68, 2, -2, 63, 31, 78, -76, 42} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x007e: FILL_ARRAY_DATA  , data: [71, 35, 57, -69, 112, 17, -17} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0086: FILL_ARRAY_DATA  , data: [99, 87, 88, -55, 23, 116, -101, 49} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r5.finished
            if (r0 == 0) goto L2b
            return
        L2b:
            int r0 = r5.redirectsDone
            r1 = 3
            if (r0 < r1) goto L31
            return
        L31:
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE
            r1 = r5
            android.content.Context r1 = (android.content.Context) r1
            boolean r0 = r0.openRedirect(r1, r6)
            if (r0 == 0) goto L6c
            int r0 = r5.redirectsDone
            int r0 = r0 + 1
            r5.redirectsDone = r0
            java.lang.String r0 = x9.q4.a.TAG
            int r1 = r5.redirectsDone
            r2 = 60
            java.lang.String r2 = kotlin.text.StringsKt.take(r6, r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "redirect "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r1 = r3.append(r1)
            java.lang.String r3 = "/3 → "
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.i(r0, r1)
        L6c:
            return
    }

    private final android.widget.LinearLayout.LayoutParams matchWrap() {
            r3 = this;
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r1 = -1
            r2 = -2
            r0.<init>(r1, r2)
            return r0
    }

    private static final void onResume$lambda$1(x9.q4.a r6) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x005a: FILL_ARRAY_DATA  , data: [90, -89, 8, -35, -121, -78} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0062: FILL_ARRAY_DATA  , data: [46, -49, 97, -82, -93, -126, 47, -90} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.softworks.ytlite.UsageSync r0 = com.softworks.ytlite.UsageSync.INSTANCE     // Catch: java.lang.Throwable -> L1d
            r1 = r6
            android.content.Context r1 = (android.content.Context) r1     // Catch: java.lang.Throwable -> L1d
            r0.reportDevice(r1)     // Catch: java.lang.Throwable -> L1d
            goto L1e
        L1d:
            r0 = move-exception
        L1e:
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> L28
            r1 = r6
            android.content.Context r1 = (android.content.Context) r1     // Catch: java.lang.Throwable -> L28
            kotlin.Pair r0 = r0.refresh(r1)     // Catch: java.lang.Throwable -> L28
            goto L34
        L28:
            r0 = move-exception
            r1 = 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2 = 0
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r0 = r1
        L34:
            java.lang.Object r1 = r0.getFirst()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            java.lang.Object r2 = r0.getSecond()
            java.lang.String r2 = (java.lang.String) r2
            com.softworks.ytlite.SessionState r3 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> L4b
            boolean r3 = r3.isModified()     // Catch: java.lang.Throwable -> L4b
            goto L4e
        L4b:
            r3 = move-exception
            r4 = 0
            r3 = r4
        L4e:
            android.os.Handler r4 = r6.ui
            x9.q4.a$$ExternalSyntheticLambda1 r5 = new x9.q4.a$$ExternalSyntheticLambda1
            r5.<init>(r6, r3, r1, r2)
            r4.post(r5)
            return
    }

    private static final void onResume$lambda$1$lambda$0(x9.q4.a r3, boolean r4, boolean r5, java.lang.String r6) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0052: FILL_ARRAY_DATA  , data: [80, 69, -8, 18, 107, 65} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x005a: FILL_ARRAY_DATA  , data: [36, 45, -111, 97, 79, 113, -7, 87} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = r3.finished
            if (r0 != 0) goto L50
            boolean r0 = r3.isFinishing()
            if (r0 == 0) goto L1f
            goto L50
        L1f:
            if (r4 == 0) goto L25
            r3.showModified()
            goto L4f
        L25:
            r0 = 0
            if (r5 == 0) goto L48
            r1 = r6
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = 1
            if (r1 == 0) goto L37
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            if (r1 == 0) goto L35
            goto L37
        L35:
            r1 = r0
            goto L38
        L37:
            r1 = r2
        L38:
            if (r1 != 0) goto L48
            r3.locked = r2
            boolean r0 = r3.maintenanceShown
            if (r0 != 0) goto L44
            r3.showMaintenance(r6)
            goto L4f
        L44:
            r3.fireRedirects(r6)
            goto L4f
        L48:
            r3.locked = r0
            r3.maintenanceShown = r0
            r3.openOriginal()
        L4f:
            return
        L50:
            return
    }

    private final void openOriginal() {
            r7 = this;
            boolean r0 = r7.finished
            if (r0 == 0) goto L5
            return
        L5:
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L6c
            r0.a4()     // Catch: java.lang.Throwable -> L6c
            r0 = 1
            r7.finished = r0
            r0 = 8
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Throwable -> L38
            r1.<init>()     // Catch: java.lang.Throwable -> L38
            r2 = r1
            r3 = 0
            java.lang.String r4 = r7.getPackageName()     // Catch: java.lang.Throwable -> L38
            r5 = 7
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L38
            r5 = {x006e: FILL_ARRAY_DATA  , data: [31, 91, 76, 91, -39, 120, -121} // fill-array     // Catch: java.lang.Throwable -> L38
            byte[] r6 = new byte[r0]     // Catch: java.lang.Throwable -> L38
            r6 = {x0076: FILL_ARRAY_DATA  , data: [103, 98, 98, 42, -19, 86, -27, -39} // fill-array     // Catch: java.lang.Throwable -> L38
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)     // Catch: java.lang.Throwable -> L38
            r2.setClassName(r4, r5)     // Catch: java.lang.Throwable -> L38
            r4 = 335544320(0x14000000, float:6.4623485E-27)
            r2.addFlags(r4)     // Catch: java.lang.Throwable -> L38
            r7.startActivity(r1)     // Catch: java.lang.Throwable -> L38
            goto L68
        L38:
            r1 = move-exception
            java.lang.String r2 = x9.q4.a.TAG
            java.lang.String r3 = r1.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "open b failed: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            android.util.Log.w(r2, r3)
            r2 = 23
            byte[] r2 = new byte[r2]
            r2 = {x007e: FILL_ARRAY_DATA  , data: [101, 100, -101, -84, 88, 81, -83, -60, 82, 43, -127, -80, 89, 31, -29, -33, 78, 110, -50, -95, 76, 1, -19} // fill-array
            byte[] r0 = new byte[r0]
            r0 = {x008e: FILL_ARRAY_DATA  , data: [38, 11, -18, -64, 60, 113, -61, -85} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r2, r0)
            r7.toast(r0)
        L68:
            r7.finish()
            return
        L6c:
            r0 = move-exception
            return
    }

    private final android.widget.LinearLayout root(boolean r6) {
            r5 = this;
            android.widget.LinearLayout r0 = new android.widget.LinearLayout
            r1 = r5
            android.content.Context r1 = (android.content.Context) r1
            r0.<init>(r1)
            r1 = 1
            r0.setOrientation(r1)
            r1 = 48
            if (r6 == 0) goto L13
            r2 = 17
            goto L14
        L13:
            r2 = r1
        L14:
            r0.setGravity(r2)
            r2 = 7
            byte[] r2 = new byte[r2]
            r2 = {x0046: FILL_ARRAY_DATA  , data: [29, -128, -95, 92, -93, -71, -79} // fill-array
            r3 = 8
            byte[] r3 = new byte[r3]
            r3 = {x004e: FILL_ARRAY_DATA  , data: [62, -80, -29, 108, -27, -120, -122, -125} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            int r2 = android.graphics.Color.parseColor(r2)
            r0.setBackgroundColor(r2)
            r2 = 24
            int r3 = r5.dp(r2)
            int r1 = r5.dp(r1)
            int r4 = r5.dp(r2)
            int r2 = r5.dp(r2)
            r0.setPadding(r3, r1, r4, r2)
            return r0
    }

    private final void runGateCheck(boolean r3) {
            r2 = this;
            java.lang.Thread r0 = new java.lang.Thread
            x9.q4.a$$ExternalSyntheticLambda4 r1 = new x9.q4.a$$ExternalSyntheticLambda4
            r1.<init>(r2, r3)
            r0.<init>(r1)
            r0.start()
            return
    }

    private static final void runGateCheck$lambda$3(x9.q4.a r11, boolean r12) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0056: FILL_ARRAY_DATA  , data: [38, 90, -82, 105, -121, 44} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x005e: FILL_ARRAY_DATA  , data: [82, 50, -57, 26, -93, 28, -66, 96} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> L1e
            r1 = r11
            android.content.Context r1 = (android.content.Context) r1     // Catch: java.lang.Throwable -> L1e
            kotlin.Pair r0 = r0.refresh(r1)     // Catch: java.lang.Throwable -> L1e
            goto L2a
        L1e:
            r0 = move-exception
            r1 = 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2 = 0
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r0 = r1
        L2a:
            java.lang.Object r1 = r0.getFirst()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            java.lang.Object r2 = r0.getSecond()
            r8 = r2
            java.lang.String r8 = (java.lang.String) r8
            com.softworks.ytlite.SessionState r2 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> L43
            boolean r2 = r2.isModified()     // Catch: java.lang.Throwable -> L43
            r7 = r2
            goto L46
        L43:
            r2 = move-exception
            r3 = 0
            r7 = r3
        L46:
            android.os.Handler r9 = r11.ui
            x9.q4.a$$ExternalSyntheticLambda0 r10 = new x9.q4.a$$ExternalSyntheticLambda0
            r2 = r10
            r3 = r11
            r4 = r1
            r5 = r8
            r6 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            r9.post(r10)
            return
    }

    private static final void runGateCheck$lambda$3$lambda$2(x9.q4.a r2, boolean r3, java.lang.String r4, boolean r5, boolean r6) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0024: FILL_ARRAY_DATA  , data: [55, 78, -116, -105, -67, 86} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x002c: FILL_ARRAY_DATA  , data: [67, 38, -27, -28, -103, 102, 22, 38} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = r2.finished
            if (r0 != 0) goto L23
            boolean r0 = r2.isFinishing()
            if (r0 == 0) goto L1f
            goto L23
        L1f:
            r2.applyRemote(r3, r4, r5, r6)
            return
        L23:
            return
    }

    private final void showMaintenance(java.lang.String r2) {
            r1 = this;
            r0 = 1
            r1.locked = r0
            r1.maintenanceShown = r0
            android.view.View r0 = r1.buildMaintenanceUi()
            r1.setContentView(r0)
            r1.fireRedirects(r2)
            return
    }

    private final void showModified() {
            r1 = this;
            r0 = 1
            r1.locked = r0
            r0 = 0
            r1.maintenanceShown = r0
            r0 = 3
            r1.scheduledRedirects = r0
            r1.redirectsDone = r0
            android.view.View r0 = r1.buildModifiedUi()
            r1.setContentView(r0)
            return
    }

    private final void toast(java.lang.String r4) {
            r3 = this;
            r0 = r3
            android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> Lf
            r1 = r4
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1     // Catch: java.lang.Throwable -> Lf
            r2 = 0
            android.widget.Toast r0 = android.widget.Toast.makeText(r0, r1, r2)     // Catch: java.lang.Throwable -> Lf
            r0.show()     // Catch: java.lang.Throwable -> Lf
            goto L10
        Lf:
            r0 = move-exception
        L10:
            return
    }

    @Override // android.app.Activity
    public void onBackPressed() {
            r1 = this;
            boolean r0 = r1.locked
            if (r0 == 0) goto L5
            return
        L5:
            super.onBackPressed()
            return
    }

    @Override // android.app.Activity
    protected void onCreate(android.os.Bundle r5) {
            r4 = this;
            super.onCreate(r5)
            java.lang.String r0 = x9.q4.a.TAG
            r1 = 10
            byte[] r1 = new byte[r1]
            r1 = {x0036: FILL_ARRAY_DATA  , data: [-127, 93, -115, -10, -16, 14, 91, 113, -108, 24} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x0040: FILL_ARRAY_DATA  , data: [-32, 125, -30, -104, -77, 124, 62, 16} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            android.util.Log.i(r0, r1)
            r0 = 14
            byte[] r0 = new byte[r0]
            r0 = {x0048: FILL_ARRAY_DATA  , data: [76, -114, -101, 73, 44, -39, -7, 103, 66, -114, -114, 9, 107, -103} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x0054: FILL_ARRAY_DATA  , data: [3, -2, -2, 39, 69, -73, -98, 71} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            android.view.View r0 = r4.buildCheckingUi(r0)
            r4.setContentView(r0)
            r0 = 0
            r4.runGateCheck(r0)
            return
    }

    @Override // android.app.Activity
    protected void onNewIntent(android.content.Intent r2) {
            r1 = this;
            super.onNewIntent(r2)
            r1.setIntent(r2)
            boolean r0 = r1.finished
            if (r0 != 0) goto L16
            boolean r0 = r1.isFinishing()
            if (r0 == 0) goto L11
            goto L16
        L11:
            r0 = 1
            r1.runGateCheck(r0)
            return
        L16:
            return
    }

    @Override // android.app.Activity
    protected void onResume() {
            r2 = this;
            super.onResume()
            boolean r0 = r2.finished
            if (r0 != 0) goto L21
            boolean r0 = r2.isFinishing()
            if (r0 == 0) goto Le
            goto L21
        Le:
            boolean r0 = r2.locked
            if (r0 != 0) goto L13
            return
        L13:
            java.lang.Thread r0 = new java.lang.Thread
            x9.q4.a$$ExternalSyntheticLambda2 r1 = new x9.q4.a$$ExternalSyntheticLambda2
            r1.<init>(r2)
            r0.<init>(r1)
            r0.start()
            return
        L21:
            return
    }
}
