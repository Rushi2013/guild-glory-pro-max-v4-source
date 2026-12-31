package androidx.compose.ui.text.intl;
/* compiled from: AndroidLocaleDelegate.android.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/intl/AndroidLocaleDelegateAPI24;", "Landroidx/compose/ui/text/intl/PlatformLocaleDelegate;", "()V", "current", "Landroidx/compose/ui/text/intl/LocaleList;", "getCurrent", "()Landroidx/compose/ui/text/intl/LocaleList;", "lastLocaleList", "lastPlatformLocaleList", "Landroid/os/LocaleList;", "lock", "Landroidx/compose/ui/text/platform/SynchronizedObject;", "parseLanguageTag", "Ljava/util/Locale;", "Landroidx/compose/ui/text/intl/PlatformLocale;", "languageTag", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidLocaleDelegateAPI24 implements androidx.compose.ui.text.intl.PlatformLocaleDelegate {
    public static final int $stable = 8;
    private androidx.compose.ui.text.intl.LocaleList lastLocaleList;
    private android.os.LocaleList lastPlatformLocaleList;
    private final androidx.compose.ui.text.platform.SynchronizedObject lock;

    static {
            return
    }

    public AndroidLocaleDelegateAPI24() {
            r1 = this;
            r1.<init>()
            androidx.compose.ui.text.platform.SynchronizedObject r0 = androidx.compose.ui.text.platform.Synchronization_jvmKt.createSynchronizedObject()
            r1.lock = r0
            return
    }

    @Override // androidx.compose.ui.text.intl.PlatformLocaleDelegate
    public androidx.compose.ui.text.intl.LocaleList getCurrent() {
            r7 = this;
            android.os.LocaleList r0 = android.os.LocaleList.getDefault()
            androidx.compose.ui.text.platform.SynchronizedObject r1 = r7.lock
            monitor-enter(r1)
            androidx.compose.ui.text.intl.LocaleList r2 = r7.lastLocaleList     // Catch: java.lang.Throwable -> L39
            if (r2 == 0) goto L11
            android.os.LocaleList r3 = r7.lastPlatformLocaleList     // Catch: java.lang.Throwable -> L39
            if (r0 != r3) goto L11
            monitor-exit(r1)
            return r2
        L11:
            int r2 = r0.size()     // Catch: java.lang.Throwable -> L39
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L39
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L39
            r4 = 0
        L1b:
            if (r4 >= r2) goto L2c
            androidx.compose.ui.text.intl.Locale r5 = new androidx.compose.ui.text.intl.Locale     // Catch: java.lang.Throwable -> L39
            java.util.Locale r6 = r0.get(r4)     // Catch: java.lang.Throwable -> L39
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L39
            r3.add(r5)     // Catch: java.lang.Throwable -> L39
            int r4 = r4 + 1
            goto L1b
        L2c:
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L39
            androidx.compose.ui.text.intl.LocaleList r2 = new androidx.compose.ui.text.intl.LocaleList     // Catch: java.lang.Throwable -> L39
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L39
            r7.lastPlatformLocaleList = r0     // Catch: java.lang.Throwable -> L39
            r7.lastLocaleList = r2     // Catch: java.lang.Throwable -> L39
            monitor-exit(r1)
            return r2
        L39:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
    }

    @Override // androidx.compose.ui.text.intl.PlatformLocaleDelegate
    public java.util.Locale parseLanguageTag(java.lang.String r5) {
            r4 = this;
            java.util.Locale r0 = java.util.Locale.forLanguageTag(r5)
            java.lang.String r1 = r0.toLanguageTag()
            java.lang.String r2 = "und"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L2d
            java.lang.String r1 = androidx.compose.ui.text.intl.AndroidLocaleDelegate_androidKt.access$getTAG$p()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "The language tag "
            r2.<init>(r3)
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r2 = " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'."
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r1, r5)
        L2d:
            return r0
    }
}
