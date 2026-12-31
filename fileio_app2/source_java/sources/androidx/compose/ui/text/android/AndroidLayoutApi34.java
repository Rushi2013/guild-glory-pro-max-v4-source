package androidx.compose.ui.text.android;
/* compiled from: TextLayout.android.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JA\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\fH\u0001¢\u0006\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/text/android/AndroidLayoutApi34;", "", "()V", "getRangeForRect", "", "layout", "Landroidx/compose/ui/text/android/TextLayout;", "rectF", "Landroid/graphics/RectF;", "granularity", "", "inclusionStrategy", "Lkotlin/Function2;", "", "getRangeForRect$ui_text_release", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidLayoutApi34 {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.android.AndroidLayoutApi34 INSTANCE = null;

    /* renamed from: $r8$lambda$8Qf6Vtl1-pxlFHiMZeMUbAdi_ww  reason: not valid java name */
    public static /* synthetic */ boolean m5831$r8$lambda$8Qf6Vtl1pxlFHiMZeMUbAdi_ww(kotlin.jvm.functions.Function2 r0, android.graphics.RectF r1, android.graphics.RectF r2) {
            boolean r0 = getRangeForRect$lambda$0(r0, r1, r2)
            return r0
    }

    static {
            androidx.compose.ui.text.android.AndroidLayoutApi34 r0 = new androidx.compose.ui.text.android.AndroidLayoutApi34
            r0.<init>()
            androidx.compose.ui.text.android.AndroidLayoutApi34.INSTANCE = r0
            return
    }

    private AndroidLayoutApi34() {
            r0 = this;
            r0.<init>()
            return
    }

    private static final boolean getRangeForRect$lambda$0(kotlin.jvm.functions.Function2 r0, android.graphics.RectF r1, android.graphics.RectF r2) {
            java.lang.Object r0 = r0.invoke(r1, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final int[] getRangeForRect$ui_text_release(androidx.compose.ui.text.android.TextLayout r4, android.graphics.RectF r5, int r6, kotlin.jvm.functions.Function2<? super android.graphics.RectF, ? super android.graphics.RectF, java.lang.Boolean> r7) {
            r3 = this;
            r0 = 1
            if (r6 != r0) goto L19
            androidx.compose.ui.text.android.selection.Api34SegmentFinder r6 = androidx.compose.ui.text.android.selection.Api34SegmentFinder.INSTANCE
            androidx.compose.ui.text.android.selection.WordSegmentFinder r0 = new androidx.compose.ui.text.android.selection.WordSegmentFinder
            java.lang.CharSequence r1 = r4.getText()
            androidx.compose.ui.text.android.selection.WordIterator r2 = r4.getWordIterator()
            r0.<init>(r1, r2)
            androidx.compose.ui.text.android.selection.SegmentFinder r0 = (androidx.compose.ui.text.android.selection.SegmentFinder) r0
            android.text.SegmentFinder r6 = r6.toAndroidSegmentFinder$ui_text_release(r0)
            goto L28
        L19:
            android.text.GraphemeClusterSegmentFinder r6 = new android.text.GraphemeClusterSegmentFinder
            java.lang.CharSequence r0 = r4.getText()
            android.text.TextPaint r1 = r4.getTextPaint()
            r6.<init>(r0, r1)
            android.text.SegmentFinder r6 = (android.text.SegmentFinder) r6
        L28:
            android.text.Layout r4 = r4.getLayout()
            androidx.compose.ui.text.android.AndroidLayoutApi34$$ExternalSyntheticLambda0 r0 = new androidx.compose.ui.text.android.AndroidLayoutApi34$$ExternalSyntheticLambda0
            r0.<init>(r7)
            int[] r4 = r4.getRangeForRect(r5, r6, r0)
            return r4
    }
}
