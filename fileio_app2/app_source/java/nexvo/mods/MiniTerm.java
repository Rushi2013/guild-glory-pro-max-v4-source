package com.nexvo.mods;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes3.dex */
public final class MiniTerm {
    private static volatile boolean collapsed;
    private static android.widget.TextView countView;
    private static android.os.Handler handler;
    private static android.widget.TextView logView;
    private static android.widget.Button minBtnRef;
    private static android.view.View panel;
    private static java.lang.Thread reader;
    private static volatile boolean running;
    private static android.view.WindowManager.LayoutParams wlpRef;
    private static android.view.WindowManager wmRef;





    public MiniTerm() {
            r0 = this;
            r0.<init>()
            return
    }

    static /* synthetic */ android.view.View access$000() {
            android.view.View r0 = com.nexvo.mods.MiniTerm.panel
            return r0
    }

    static /* synthetic */ boolean access$100() {
            boolean r0 = com.nexvo.mods.MiniTerm.running
            return r0
    }

    static /* synthetic */ java.lang.String access$200() {
            java.lang.String r0 = readLogs()
            return r0
    }

    static /* synthetic */ int access$300(java.lang.String r0) {
            int r0 = countMatches(r0)
            return r0
    }

    static /* synthetic */ java.lang.String access$400(android.content.Context r0) {
            java.lang.String r0 = readStats(r0)
            return r0
    }

    static /* synthetic */ android.widget.TextView access$500() {
            android.widget.TextView r0 = com.nexvo.mods.MiniTerm.logView
            return r0
    }

    static /* synthetic */ android.widget.TextView access$600() {
            android.widget.TextView r0 = com.nexvo.mods.MiniTerm.countView
            return r0
    }

    static /* synthetic */ android.os.Handler access$700() {
            android.os.Handler r0 = com.nexvo.mods.MiniTerm.handler
            return r0
    }

    private static void applyCollapsed(boolean r4) {
            r0 = 8
            r1 = 0
            android.widget.TextView r2 = com.nexvo.mods.MiniTerm.logView     // Catch: java.lang.Throwable -> Lf
            if (r2 == 0) goto Lf
            if (r4 == 0) goto Lb
            r3 = r0
            goto Lc
        Lb:
            r3 = r1
        Lc:
            r2.setVisibility(r3)     // Catch: java.lang.Throwable -> Lf
        Lf:
            android.widget.TextView r2 = com.nexvo.mods.MiniTerm.countView     // Catch: java.lang.Throwable -> L1a
            if (r2 == 0) goto L1a
            if (r4 == 0) goto L16
            goto L17
        L16:
            r0 = r1
        L17:
            r2.setVisibility(r0)     // Catch: java.lang.Throwable -> L1a
        L1a:
            android.widget.Button r0 = com.nexvo.mods.MiniTerm.minBtnRef     // Catch: java.lang.Throwable -> L28
            if (r0 == 0) goto L28
            if (r4 == 0) goto L23
            java.lang.String r4 = "Expand"
            goto L25
        L23:
            java.lang.String r4 = "Minimize"
        L25:
            r0.setText(r4)     // Catch: java.lang.Throwable -> L28
        L28:
            return
    }

    public static synchronized void closeFloating(android.content.Context r4) {
            java.lang.Class<com.nexvo.mods.MiniTerm> r0 = com.nexvo.mods.MiniTerm.class
            monitor-enter(r0)
            hide(r4)     // Catch: java.lang.Throwable -> L1c
            com.nexvo.mods.KeepAlive.stop(r4)     // Catch: java.lang.Throwable -> L9
        L9:
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Throwable -> L1a
            r1.<init>()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r2 = r4.getPackageName()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r3 = "com.nexvo.mods.NexvoService"
            r1.setClassName(r2, r3)     // Catch: java.lang.Throwable -> L1a
            r4.stopService(r1)     // Catch: java.lang.Throwable -> L1a
        L1a:
            monitor-exit(r0)
            return
        L1c:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }

    private static int countMatches(java.lang.String r3) {
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            r1 = r0
        L5:
            java.lang.String r2 = "LOOP match #"
            int r0 = r3.indexOf(r2, r0)
            if (r0 >= 0) goto Le
            return r1
        Le:
            int r1 = r1 + 1
            int r0 = r0 + 12
            goto L5
    }

    private static int dp(android.content.Context r0, int r1) {
            float r1 = (float) r1
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r1 = r1 * r0
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r0
            int r0 = (int) r1
            return r0
    }

    public static synchronized void hide(android.content.Context r4) {
            java.lang.Class<com.nexvo.mods.MiniTerm> r0 = com.nexvo.mods.MiniTerm.class
            monitor-enter(r0)
            r1 = 0
            com.nexvo.mods.MiniTerm.running = r1     // Catch: java.lang.Throwable -> L3d
            android.view.View r2 = com.nexvo.mods.MiniTerm.panel     // Catch: java.lang.Throwable -> L3d
            if (r2 == 0) goto Lf
            r3 = 8
            r2.setVisibility(r3)     // Catch: java.lang.Throwable -> Lf
        Lf:
            r3 = 0
            com.nexvo.mods.MiniTerm.panel = r3     // Catch: java.lang.Throwable -> L3d
            com.nexvo.mods.MiniTerm.logView = r3     // Catch: java.lang.Throwable -> L3d
            com.nexvo.mods.MiniTerm.countView = r3     // Catch: java.lang.Throwable -> L3d
            com.nexvo.mods.MiniTerm.minBtnRef = r3     // Catch: java.lang.Throwable -> L3d
            com.nexvo.mods.MiniTerm.collapsed = r1     // Catch: java.lang.Throwable -> L3d
            android.os.Handler r1 = com.nexvo.mods.MiniTerm.handler     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L21
            r1.removeCallbacksAndMessages(r3)     // Catch: java.lang.Throwable -> L21
        L21:
            com.nexvo.mods.MiniTerm.handler = r3     // Catch: java.lang.Throwable -> L3d
            java.lang.Thread r1 = com.nexvo.mods.MiniTerm.reader     // Catch: java.lang.Throwable -> L3d
            com.nexvo.mods.MiniTerm.reader = r3     // Catch: java.lang.Throwable -> L3d
            if (r1 == 0) goto L2c
            r1.interrupt()     // Catch: java.lang.Throwable -> L2c
        L2c:
            if (r2 == 0) goto L3b
            java.lang.String r1 = "window"
            java.lang.Object r4 = r4.getSystemService(r1)     // Catch: java.lang.Throwable -> L3b
            android.view.WindowManager r4 = (android.view.WindowManager) r4     // Catch: java.lang.Throwable -> L3b
            if (r4 == 0) goto L3b
            r4.removeViewImmediate(r2)     // Catch: java.lang.Throwable -> L3b
        L3b:
            monitor-exit(r0)
            return
        L3d:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }

    private static java.lang.String readLogs() {
            java.lang.String r0 = "--pid="
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L74
            java.lang.String r3 = "logcat"
            java.lang.String r4 = "-d"
            java.lang.String r5 = "-t"
            java.lang.String r6 = "200"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L74
            int r0 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L74
            r7.append(r0)     // Catch: java.lang.Throwable -> L74
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Throwable -> L74
            java.lang.String[] r0 = new java.lang.String[]{r3, r4, r5, r6, r0}     // Catch: java.lang.Throwable -> L74
            java.lang.Process r0 = r2.exec(r0)     // Catch: java.lang.Throwable -> L74
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L74
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L74
            java.io.InputStream r0 = r0.getInputStream()     // Catch: java.lang.Throwable -> L74
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L74
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L74
            r0 = 0
            r3 = r0
        L3b:
            java.lang.String r4 = r2.readLine()     // Catch: java.lang.Throwable -> L74
            if (r4 == 0) goto L5b
            int r3 = r3 + 1
            int r5 = r4.length()     // Catch: java.lang.Throwable -> L74
            r6 = 90
            if (r5 <= r6) goto L4f
            java.lang.String r4 = r4.substring(r0, r6)     // Catch: java.lang.Throwable -> L74
        L4f:
            r1.append(r4)     // Catch: java.lang.Throwable -> L74
            r4 = 10
            r1.append(r4)     // Catch: java.lang.Throwable -> L74
            r4 = 200(0xc8, float:2.8E-43)
            if (r3 <= r4) goto L3b
        L5b:
            r2.close()     // Catch: java.lang.Throwable -> L74
            java.lang.String r0 = r1.toString()
            int r1 = r0.length()
            r2 = 4000(0xfa0, float:5.605E-42)
            if (r1 <= r2) goto L73
            int r1 = r0.length()
            int r1 = r1 - r2
            java.lang.String r0 = r0.substring(r1)
        L73:
            return r0
        L74:
            java.lang.String r0 = "log unavailable"
            return r0
    }

    private static java.lang.String readStats(android.content.Context r7) {
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> Lc3
            java.io.File r7 = r7.getFilesDir()     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r2 = "engine/nexvo_stats.json"
            r1.<init>(r7, r2)     // Catch: java.lang.Throwable -> Lc3
            boolean r7 = r1.exists()     // Catch: java.lang.Throwable -> Lc3
            if (r7 != 0) goto L13
            return r0
        L13:
            java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> Lc3
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> Lc3
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> Lc3
            r3.<init>(r1)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = "UTF-8"
            r2.<init>(r3, r1)     // Catch: java.lang.Throwable -> Lc3
            r7.<init>(r2)     // Catch: java.lang.Throwable -> Lc3
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc3
            r1.<init>()     // Catch: java.lang.Throwable -> Lc3
        L29:
            java.lang.String r2 = r7.readLine()     // Catch: java.lang.Throwable -> Lc3
            if (r2 == 0) goto L33
            r1.append(r2)     // Catch: java.lang.Throwable -> Lc3
            goto L29
        L33:
            r7.close()     // Catch: java.lang.Throwable -> Lc3
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lc3
            r7.<init>(r1)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = "started"
            r2 = 0
            int r1 = r7.optInt(r1, r2)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r3 = "done"
            int r2 = r7.optInt(r3, r2)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r3 = "seconds"
            r4 = 0
            double r3 = r7.optDouble(r3, r4)     // Catch: java.lang.Throwable -> Lc3
            r5 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            double r3 = r3 / r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc3
            r5.<init>()     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r6 = "▶ "
            r5.append(r6)     // Catch: java.lang.Throwable -> Lc3
            r5.append(r1)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = "   ✔ "
            r5.append(r1)     // Catch: java.lang.Throwable -> Lc3
            r5.append(r2)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = "   ⏱ "
            r5.append(r1)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = "%.1fh"
            java.lang.Double r2 = java.lang.Double.valueOf(r3)     // Catch: java.lang.Throwable -> Lc3
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = java.lang.String.format(r1, r2)     // Catch: java.lang.Throwable -> Lc3
            r5.append(r1)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = "limit_done"
            java.lang.String r2 = ""
            java.lang.String r7 = r7.optString(r1, r2)     // Catch: java.lang.Throwable -> Lc3
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r2 = "yyyy-MM-dd"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> Lc3
            java.util.Date r2 = new java.util.Date     // Catch: java.lang.Throwable -> Lc3
            r2.<init>()     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = r1.format(r2)     // Catch: java.lang.Throwable -> Lc3
            if (r7 == 0) goto Lc3
            int r2 = r7.length()     // Catch: java.lang.Throwable -> Lc3
            r3 = 10
            if (r2 != r3) goto Lc3
            boolean r7 = r7.equals(r1)     // Catch: java.lang.Throwable -> Lc3
            if (r7 == 0) goto Lc3
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc3
            r7.<init>()     // Catch: java.lang.Throwable -> Lc3
            r7.append(r0)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = "   LIMIT"
            r7.append(r1)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lc3
            r0 = r7
        Lc3:
            return r0
    }

    public static synchronized void show(android.content.Context r12) {
            java.lang.Class<com.nexvo.mods.MiniTerm> r0 = com.nexvo.mods.MiniTerm.class
            monitor-enter(r0)
            android.view.View r1 = com.nexvo.mods.MiniTerm.panel     // Catch: java.lang.Throwable -> L1aa
            if (r1 == 0) goto L9
            monitor-exit(r0)
            return
        L9:
            java.lang.String r1 = "window"
            java.lang.Object r1 = r12.getSystemService(r1)     // Catch: java.lang.Throwable -> L1a5
            android.view.WindowManager r1 = (android.view.WindowManager) r1     // Catch: java.lang.Throwable -> L1a5
            if (r1 != 0) goto L15
            monitor-exit(r0)
            return
        L15:
            android.widget.LinearLayout r2 = new android.widget.LinearLayout     // Catch: java.lang.Throwable -> L1a5
            r2.<init>(r12)     // Catch: java.lang.Throwable -> L1a5
            r3 = 1
            r2.setOrientation(r3)     // Catch: java.lang.Throwable -> L1a5
            r4 = 12
            int r5 = dp(r12, r4)     // Catch: java.lang.Throwable -> L1a5
            r6 = 8
            int r7 = dp(r12, r6)     // Catch: java.lang.Throwable -> L1a5
            int r4 = dp(r12, r4)     // Catch: java.lang.Throwable -> L1a5
            r8 = 10
            int r8 = dp(r12, r8)     // Catch: java.lang.Throwable -> L1a5
            r2.setPadding(r5, r7, r4, r8)     // Catch: java.lang.Throwable -> L1a5
            android.graphics.drawable.GradientDrawable r4 = new android.graphics.drawable.GradientDrawable     // Catch: java.lang.Throwable -> L1a5
            r4.<init>()     // Catch: java.lang.Throwable -> L1a5
            r5 = -301330144(0xffffffffee0a1120, float:-1.0682409E28)
            r4.setColor(r5)     // Catch: java.lang.Throwable -> L1a5
            r5 = 14
            int r7 = dp(r12, r5)     // Catch: java.lang.Throwable -> L1a5
            float r7 = (float) r7     // Catch: java.lang.Throwable -> L1a5
            r4.setCornerRadius(r7)     // Catch: java.lang.Throwable -> L1a5
            int r7 = dp(r12, r3)     // Catch: java.lang.Throwable -> L1a5
            r8 = 1713558510(0x6622d3ee, float:1.922332E23)
            r4.setStroke(r7, r8)     // Catch: java.lang.Throwable -> L1a5
            r2.setBackground(r4)     // Catch: java.lang.Throwable -> L1a5
            android.widget.TextView r4 = new android.widget.TextView     // Catch: java.lang.Throwable -> L1a5
            r4.<init>(r12)     // Catch: java.lang.Throwable -> L1a5
            java.lang.String r7 = "mini-termux  ·  drag"
            r4.setText(r7)     // Catch: java.lang.Throwable -> L1a5
            r7 = -14494738(0xffffffffff22d3ee, float:-2.1643534E38)
            r4.setTextColor(r7)     // Catch: java.lang.Throwable -> L1a5
            r7 = 1095761920(0x41500000, float:13.0)
            r4.setTextSize(r7)     // Catch: java.lang.Throwable -> L1a5
            android.graphics.Typeface r7 = android.graphics.Typeface.MONOSPACE     // Catch: java.lang.Throwable -> L1a5
            r4.setTypeface(r7, r3)     // Catch: java.lang.Throwable -> L1a5
            r7 = 2
            int r8 = dp(r12, r7)     // Catch: java.lang.Throwable -> L1a5
            r9 = 6
            int r10 = dp(r12, r9)     // Catch: java.lang.Throwable -> L1a5
            int r7 = dp(r12, r7)     // Catch: java.lang.Throwable -> L1a5
            int r6 = dp(r12, r6)     // Catch: java.lang.Throwable -> L1a5
            r4.setPadding(r8, r10, r7, r6)     // Catch: java.lang.Throwable -> L1a5
            r2.addView(r4)     // Catch: java.lang.Throwable -> L1a5
            android.widget.TextView r6 = new android.widget.TextView     // Catch: java.lang.Throwable -> L1a5
            r6.<init>(r12)     // Catch: java.lang.Throwable -> L1a5
            com.nexvo.mods.MiniTerm.countView = r6     // Catch: java.lang.Throwable -> L1a5
            java.lang.String r7 = "Matches: 0"
            r6.setText(r7)     // Catch: java.lang.Throwable -> L1a5
            android.widget.TextView r6 = com.nexvo.mods.MiniTerm.countView     // Catch: java.lang.Throwable -> L1a5
            r7 = -8522841(0xffffffffff7df3a7, float:-3.375598E38)
            r6.setTextColor(r7)     // Catch: java.lang.Throwable -> L1a5
            android.widget.TextView r6 = com.nexvo.mods.MiniTerm.countView     // Catch: java.lang.Throwable -> L1a5
            r7 = 1093664768(0x41300000, float:11.0)
            r6.setTextSize(r7)     // Catch: java.lang.Throwable -> L1a5
            android.widget.TextView r6 = com.nexvo.mods.MiniTerm.countView     // Catch: java.lang.Throwable -> L1a5
            android.graphics.Typeface r8 = android.graphics.Typeface.MONOSPACE     // Catch: java.lang.Throwable -> L1a5
            r6.setTypeface(r8, r3)     // Catch: java.lang.Throwable -> L1a5
            android.widget.TextView r6 = com.nexvo.mods.MiniTerm.countView     // Catch: java.lang.Throwable -> L1a5
            r2.addView(r6)     // Catch: java.lang.Throwable -> L1a5
            android.widget.TextView r6 = new android.widget.TextView     // Catch: java.lang.Throwable -> L1a5
            r6.<init>(r12)     // Catch: java.lang.Throwable -> L1a5
            com.nexvo.mods.MiniTerm.logView = r6     // Catch: java.lang.Throwable -> L1a5
            r8 = -2561793(0xffffffffffd8e8ff, float:NaN)
            r6.setTextColor(r8)     // Catch: java.lang.Throwable -> L1a5
            android.widget.TextView r6 = com.nexvo.mods.MiniTerm.logView     // Catch: java.lang.Throwable -> L1a5
            r8 = 1092091904(0x41180000, float:9.5)
            r6.setTextSize(r8)     // Catch: java.lang.Throwable -> L1a5
            android.widget.TextView r6 = com.nexvo.mods.MiniTerm.logView     // Catch: java.lang.Throwable -> L1a5
            android.graphics.Typeface r8 = android.graphics.Typeface.MONOSPACE     // Catch: java.lang.Throwable -> L1a5
            r6.setTypeface(r8)     // Catch: java.lang.Throwable -> L1a5
            android.widget.TextView r6 = com.nexvo.mods.MiniTerm.logView     // Catch: java.lang.Throwable -> L1a5
            r6.setMaxLines(r5)     // Catch: java.lang.Throwable -> L1a5
            android.widget.LinearLayout$LayoutParams r5 = new android.widget.LinearLayout$LayoutParams     // Catch: java.lang.Throwable -> L1a5
            r6 = 250(0xfa, float:3.5E-43)
            int r6 = dp(r12, r6)     // Catch: java.lang.Throwable -> L1a5
            r8 = 150(0x96, float:2.1E-43)
            int r8 = dp(r12, r8)     // Catch: java.lang.Throwable -> L1a5
            r5.<init>(r6, r8)     // Catch: java.lang.Throwable -> L1a5
            int r6 = dp(r12, r9)     // Catch: java.lang.Throwable -> L1a5
            r5.topMargin = r6     // Catch: java.lang.Throwable -> L1a5
            android.widget.TextView r6 = com.nexvo.mods.MiniTerm.logView     // Catch: java.lang.Throwable -> L1a5
            r6.setLayoutParams(r5)     // Catch: java.lang.Throwable -> L1a5
            android.widget.TextView r5 = com.nexvo.mods.MiniTerm.logView     // Catch: java.lang.Throwable -> L1a5
            java.lang.String r6 = "loading logs..."
            r5.setText(r6)     // Catch: java.lang.Throwable -> L1a5
            android.widget.TextView r5 = com.nexvo.mods.MiniTerm.logView     // Catch: java.lang.Throwable -> L1a5
            r2.addView(r5)     // Catch: java.lang.Throwable -> L1a5
            android.widget.LinearLayout r5 = new android.widget.LinearLayout     // Catch: java.lang.Throwable -> L1a5
            r5.<init>(r12)     // Catch: java.lang.Throwable -> L1a5
            r6 = 0
            r5.setOrientation(r6)     // Catch: java.lang.Throwable -> L1a5
            r8 = 8388613(0x800005, float:1.175495E-38)
            r5.setGravity(r8)     // Catch: java.lang.Throwable -> L1a5
            android.widget.Button r8 = new android.widget.Button     // Catch: java.lang.Throwable -> L1a5
            r8.<init>(r12)     // Catch: java.lang.Throwable -> L1a5
            java.lang.String r9 = "Minimize"
            r8.setText(r9)     // Catch: java.lang.Throwable -> L1a5
            r8.setTextSize(r7)     // Catch: java.lang.Throwable -> L1a5
            r8.setAllCaps(r6)     // Catch: java.lang.Throwable -> L1a5
            com.nexvo.mods.MiniTerm$1 r9 = new com.nexvo.mods.MiniTerm$1     // Catch: java.lang.Throwable -> L1a5
            r9.<init>(r12)     // Catch: java.lang.Throwable -> L1a5
            r8.setOnClickListener(r9)     // Catch: java.lang.Throwable -> L1a5
            com.nexvo.mods.MiniTerm.minBtnRef = r8     // Catch: java.lang.Throwable -> L1a5
            android.widget.Button r9 = new android.widget.Button     // Catch: java.lang.Throwable -> L1a5
            r9.<init>(r12)     // Catch: java.lang.Throwable -> L1a5
            java.lang.String r10 = "Close"
            r9.setText(r10)     // Catch: java.lang.Throwable -> L1a5
            r9.setTextSize(r7)     // Catch: java.lang.Throwable -> L1a5
            r9.setAllCaps(r6)     // Catch: java.lang.Throwable -> L1a5
            com.nexvo.mods.MiniTerm$2 r6 = new com.nexvo.mods.MiniTerm$2     // Catch: java.lang.Throwable -> L1a5
            r6.<init>(r12)     // Catch: java.lang.Throwable -> L1a5
            r9.setOnClickListener(r6)     // Catch: java.lang.Throwable -> L1a5
            r5.addView(r8)     // Catch: java.lang.Throwable -> L1a5
            r5.addView(r9)     // Catch: java.lang.Throwable -> L1a5
            r2.addView(r5)     // Catch: java.lang.Throwable -> L1a5
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L1a5
            r6 = 26
            if (r5 < r6) goto L14d
            r5 = 2038(0x7f6, float:2.856E-42)
            goto L14f
        L14d:
            r5 = 2002(0x7d2, float:2.805E-42)
        L14f:
            r9 = r5
            android.view.WindowManager$LayoutParams r5 = new android.view.WindowManager$LayoutParams     // Catch: java.lang.Throwable -> L1a5
            r10 = 40
            r11 = -3
            r7 = -2
            r8 = -2
            r6 = r5
            r6.<init>(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L1a5
            r6 = 8388659(0x800033, float:1.1755015E-38)
            r5.gravity = r6     // Catch: java.lang.Throwable -> L1a5
            r6 = 16
            int r6 = dp(r12, r6)     // Catch: java.lang.Throwable -> L1a5
            r5.x = r6     // Catch: java.lang.Throwable -> L1a5
            r6 = 260(0x104, float:3.64E-43)
            int r6 = dp(r12, r6)     // Catch: java.lang.Throwable -> L1a5
            r5.y = r6     // Catch: java.lang.Throwable -> L1a5
            com.nexvo.mods.MiniTerm.wmRef = r1     // Catch: java.lang.Throwable -> L1a5
            com.nexvo.mods.MiniTerm.wlpRef = r5     // Catch: java.lang.Throwable -> L1a5
            com.nexvo.mods.MiniTerm$3 r6 = new com.nexvo.mods.MiniTerm$3     // Catch: java.lang.Throwable -> L1a5
            r6.<init>(r5, r1)     // Catch: java.lang.Throwable -> L1a5
            r4.setOnTouchListener(r6)     // Catch: java.lang.Throwable -> L1a5
            r1.addView(r2, r5)     // Catch: java.lang.Throwable -> L1a5
            com.nexvo.mods.MiniTerm.panel = r2     // Catch: java.lang.Throwable -> L1a5
            android.os.Handler r1 = new android.os.Handler     // Catch: java.lang.Throwable -> L1a5
            android.os.Looper r2 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L1a5
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L1a5
            com.nexvo.mods.MiniTerm.handler = r1     // Catch: java.lang.Throwable -> L1a5
            com.nexvo.mods.MiniTerm.running = r3     // Catch: java.lang.Throwable -> L1a5
            java.lang.Thread r1 = new java.lang.Thread     // Catch: java.lang.Throwable -> L1a5
            com.nexvo.mods.MiniTerm$4 r2 = new com.nexvo.mods.MiniTerm$4     // Catch: java.lang.Throwable -> L1a5
            r2.<init>(r12)     // Catch: java.lang.Throwable -> L1a5
            java.lang.String r12 = "nexvo-miniterm"
            r1.<init>(r2, r12)     // Catch: java.lang.Throwable -> L1a5
            com.nexvo.mods.MiniTerm.reader = r1     // Catch: java.lang.Throwable -> L1a5
            r1.setDaemon(r3)     // Catch: java.lang.Throwable -> L1a5
            java.lang.Thread r12 = com.nexvo.mods.MiniTerm.reader     // Catch: java.lang.Throwable -> L1a5
            r12.start()     // Catch: java.lang.Throwable -> L1a5
            goto L1a8
        L1a5:
            r12 = 0
            com.nexvo.mods.MiniTerm.panel = r12     // Catch: java.lang.Throwable -> L1aa
        L1a8:
            monitor-exit(r0)
            return
        L1aa:
            r12 = move-exception
            monitor-exit(r0)
            throw r12
    }

    public static synchronized void toggle(android.content.Context r2) {
            java.lang.Class<com.nexvo.mods.MiniTerm> r0 = com.nexvo.mods.MiniTerm.class
            monitor-enter(r0)
            android.view.View r1 = com.nexvo.mods.MiniTerm.panel     // Catch: java.lang.Throwable -> L10
            if (r1 == 0) goto Lb
            hide(r2)     // Catch: java.lang.Throwable -> L10
            goto Le
        Lb:
            show(r2)     // Catch: java.lang.Throwable -> L10
        Le:
            monitor-exit(r0)
            return
        L10:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }
}
