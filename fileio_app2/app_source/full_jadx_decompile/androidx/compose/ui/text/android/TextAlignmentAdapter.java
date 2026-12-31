package androidx.compose.ui.text.android;
/* compiled from: TextLayout.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/android/TextAlignmentAdapter;", "", "()V", "ALIGN_LEFT_FRAMEWORK", "Landroid/text/Layout$Alignment;", "ALIGN_RIGHT_FRAMEWORK", "get", "value", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextAlignmentAdapter {
    public static final int $stable = 0;
    private static final android.text.Layout.Alignment ALIGN_LEFT_FRAMEWORK = null;
    private static final android.text.Layout.Alignment ALIGN_RIGHT_FRAMEWORK = null;
    public static final androidx.compose.ui.text.android.TextAlignmentAdapter INSTANCE = null;

    static {
            androidx.compose.ui.text.android.TextAlignmentAdapter r0 = new androidx.compose.ui.text.android.TextAlignmentAdapter
            r0.<init>()
            androidx.compose.ui.text.android.TextAlignmentAdapter.INSTANCE = r0
            android.text.Layout$Alignment[] r0 = android.text.Layout.Alignment.values()
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_NORMAL
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_NORMAL
            int r3 = r0.length
            r4 = 0
        L11:
            if (r4 >= r3) goto L33
            r5 = r0[r4]
            java.lang.String r6 = r5.name()
            java.lang.String r7 = "ALIGN_LEFT"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L23
            r1 = r5
            goto L30
        L23:
            java.lang.String r6 = r5.name()
            java.lang.String r7 = "ALIGN_RIGHT"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L30
            r2 = r5
        L30:
            int r4 = r4 + 1
            goto L11
        L33:
            androidx.compose.ui.text.android.TextAlignmentAdapter.ALIGN_LEFT_FRAMEWORK = r1
            androidx.compose.ui.text.android.TextAlignmentAdapter.ALIGN_RIGHT_FRAMEWORK = r2
            return
    }

    private TextAlignmentAdapter() {
            r0 = this;
            r0.<init>()
            return
    }

    public final android.text.Layout.Alignment get(int r2) {
            r1 = this;
            if (r2 == 0) goto L1d
            r0 = 1
            if (r2 == r0) goto L1a
            r0 = 2
            if (r2 == r0) goto L17
            r0 = 3
            if (r2 == r0) goto L14
            r0 = 4
            if (r2 == r0) goto L11
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_NORMAL
            goto L1f
        L11:
            android.text.Layout$Alignment r2 = androidx.compose.ui.text.android.TextAlignmentAdapter.ALIGN_RIGHT_FRAMEWORK
            goto L1f
        L14:
            android.text.Layout$Alignment r2 = androidx.compose.ui.text.android.TextAlignmentAdapter.ALIGN_LEFT_FRAMEWORK
            goto L1f
        L17:
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_CENTER
            goto L1f
        L1a:
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto L1f
        L1d:
            android.text.Layout$Alignment r2 = android.text.Layout.Alignment.ALIGN_NORMAL
        L1f:
            return r2
    }
}
