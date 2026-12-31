package androidx.compose.ui.platform;
/* compiled from: AndroidAccessibilityManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J(\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/platform/AndroidAccessibilityManager;", "Landroidx/compose/ui/platform/AccessibilityManager;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "calculateRecommendedTimeoutMillis", "", "originalTimeoutMillis", "containsIcons", "", "containsText", "containsControls", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidAccessibilityManager implements androidx.compose.ui.platform.AccessibilityManager {
    public static final int $stable = 0;
    private static final androidx.compose.ui.platform.AndroidAccessibilityManager.Companion Companion = null;
    @java.lang.Deprecated
    public static final int FlagContentControls = 4;
    @java.lang.Deprecated
    public static final int FlagContentIcons = 1;
    @java.lang.Deprecated
    public static final int FlagContentText = 2;
    private final android.view.accessibility.AccessibilityManager accessibilityManager;

    /* compiled from: AndroidAccessibilityManager.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/platform/AndroidAccessibilityManager$Companion;", "", "()V", "FlagContentControls", "", "FlagContentIcons", "FlagContentText", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Companion {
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

    static {
            androidx.compose.ui.platform.AndroidAccessibilityManager$Companion r0 = new androidx.compose.ui.platform.AndroidAccessibilityManager$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.platform.AndroidAccessibilityManager.Companion = r0
            r0 = 8
            androidx.compose.ui.platform.AndroidAccessibilityManager.$stable = r0
            return
    }

    public AndroidAccessibilityManager(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "accessibility"
            java.lang.Object r2 = r2.getSystemService(r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            android.view.accessibility.AccessibilityManager r2 = (android.view.accessibility.AccessibilityManager) r2
            r1.accessibilityManager = r2
            return
    }

    @Override // androidx.compose.ui.platform.AccessibilityManager
    public long calculateRecommendedTimeoutMillis(long r4, boolean r6, boolean r7, boolean r8) {
            r3 = this;
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L8
            return r4
        L8:
            if (r7 == 0) goto Lc
            r6 = r6 | 2
        Lc:
            if (r8 == 0) goto L10
            r6 = r6 | 4
        L10:
            int r7 = android.os.Build.VERSION.SDK_INT
            r0 = 29
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r7 < r0) goto L2d
            androidx.compose.ui.platform.Api29Impl r7 = androidx.compose.ui.platform.Api29Impl.INSTANCE
            android.view.accessibility.AccessibilityManager r8 = r3.accessibilityManager
            int r4 = (int) r4
            int r4 = r7.getRecommendedTimeoutMillis(r8, r4, r6)
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 != r5) goto L2b
        L29:
            r4 = r1
            goto L38
        L2b:
            long r4 = (long) r4
            goto L38
        L2d:
            if (r8 == 0) goto L38
            android.view.accessibility.AccessibilityManager r6 = r3.accessibilityManager
            boolean r6 = r6.isTouchExplorationEnabled()
            if (r6 == 0) goto L38
            goto L29
        L38:
            return r4
    }
}
