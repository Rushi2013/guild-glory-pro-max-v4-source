package androidx.compose.ui.platform;
/* compiled from: AccessibilityManager.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/AccessibilityManager;", "", "calculateRecommendedTimeoutMillis", "", "originalTimeoutMillis", "containsIcons", "", "containsText", "containsControls", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface AccessibilityManager {

    /* compiled from: AccessibilityManager.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ long calculateRecommendedTimeoutMillis$default(androidx.compose.ui.platform.AccessibilityManager r0, long r1, boolean r3, boolean r4, boolean r5, int r6, java.lang.Object r7) {
                long r0 = androidx.compose.ui.platform.AccessibilityManager.calculateRecommendedTimeoutMillis$default(r0, r1, r3, r4, r5, r6, r7)
                return r0
        }
    }

    static /* synthetic */ long calculateRecommendedTimeoutMillis$default(androidx.compose.ui.platform.AccessibilityManager r7, long r8, boolean r10, boolean r11, boolean r12, int r13, java.lang.Object r14) {
            if (r14 != 0) goto L1f
            r14 = r13 & 2
            r0 = 0
            if (r14 == 0) goto L9
            r4 = r0
            goto La
        L9:
            r4 = r10
        La:
            r10 = r13 & 4
            if (r10 == 0) goto L10
            r5 = r0
            goto L11
        L10:
            r5 = r11
        L11:
            r10 = r13 & 8
            if (r10 == 0) goto L17
            r6 = r0
            goto L18
        L17:
            r6 = r12
        L18:
            r1 = r7
            r2 = r8
            long r7 = r1.calculateRecommendedTimeoutMillis(r2, r4, r5, r6)
            return r7
        L1f:
            java.lang.UnsupportedOperationException r7 = new java.lang.UnsupportedOperationException
            java.lang.String r8 = "Super calls with default arguments not supported in this target, function: calculateRecommendedTimeoutMillis"
            r7.<init>(r8)
            throw r7
    }

    long calculateRecommendedTimeoutMillis(long r1, boolean r3, boolean r4, boolean r5);
}
