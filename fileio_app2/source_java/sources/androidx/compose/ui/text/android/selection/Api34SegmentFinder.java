package androidx.compose.ui.text.android.selection;
/* compiled from: SegmentFinder.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0001¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/text/android/selection/Api34SegmentFinder;", "", "()V", "toAndroidSegmentFinder", "Landroid/text/SegmentFinder;", "Landroidx/compose/ui/text/android/selection/SegmentFinder;", "toAndroidSegmentFinder$ui_text_release", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Api34SegmentFinder {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.android.selection.Api34SegmentFinder INSTANCE = null;

    static {
            androidx.compose.ui.text.android.selection.Api34SegmentFinder r0 = new androidx.compose.ui.text.android.selection.Api34SegmentFinder
            r0.<init>()
            androidx.compose.ui.text.android.selection.Api34SegmentFinder.INSTANCE = r0
            return
    }

    private Api34SegmentFinder() {
            r0 = this;
            r0.<init>()
            return
    }

    public final android.text.SegmentFinder toAndroidSegmentFinder$ui_text_release(androidx.compose.ui.text.android.selection.SegmentFinder r2) {
            r1 = this;
            androidx.compose.ui.text.android.selection.Api34SegmentFinder$toAndroidSegmentFinder$1 r0 = new androidx.compose.ui.text.android.selection.Api34SegmentFinder$toAndroidSegmentFinder$1
            r0.<init>(r2)
            android.text.SegmentFinder r0 = (android.text.SegmentFinder) r0
            return r0
    }
}
