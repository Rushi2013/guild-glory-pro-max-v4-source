package androidx.compose.ui.text.font;
/* compiled from: AndroidFontResolveInterceptor.android.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÖ\u0001J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/font/AndroidFontResolveInterceptor;", "Landroidx/compose/ui/text/font/PlatformResolveInterceptor;", "fontWeightAdjustment", "", "(I)V", "component1", "copy", "equals", "", "other", "", "hashCode", "interceptFontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontWeight", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidFontResolveInterceptor implements androidx.compose.ui.text.font.PlatformResolveInterceptor {
    public static final int $stable = 0;
    private final int fontWeightAdjustment;

    static {
            return
    }

    public AndroidFontResolveInterceptor(int r1) {
            r0 = this;
            r0.<init>()
            r0.fontWeightAdjustment = r1
            return
    }

    private final int component1() {
            r1 = this;
            int r0 = r1.fontWeightAdjustment
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.text.font.AndroidFontResolveInterceptor copy$default(androidx.compose.ui.text.font.AndroidFontResolveInterceptor r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            int r1 = r0.fontWeightAdjustment
        L6:
            androidx.compose.ui.text.font.AndroidFontResolveInterceptor r0 = r0.copy(r1)
            return r0
    }

    public final androidx.compose.ui.text.font.AndroidFontResolveInterceptor copy(int r2) {
            r1 = this;
            androidx.compose.ui.text.font.AndroidFontResolveInterceptor r0 = new androidx.compose.ui.text.font.AndroidFontResolveInterceptor
            r0.<init>(r2)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.text.font.AndroidFontResolveInterceptor
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.text.font.AndroidFontResolveInterceptor r4 = (androidx.compose.ui.text.font.AndroidFontResolveInterceptor) r4
            int r1 = r3.fontWeightAdjustment
            int r4 = r4.fontWeightAdjustment
            if (r1 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.fontWeightAdjustment
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    @Override // androidx.compose.ui.text.font.PlatformResolveInterceptor
    public androidx.compose.ui.text.font.FontWeight interceptFontWeight(androidx.compose.ui.text.font.FontWeight r3) {
            r2 = this;
            int r0 = r2.fontWeightAdjustment
            if (r0 == 0) goto L1e
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 != r1) goto La
            goto L1e
        La:
            int r3 = r3.getWeight()
            int r0 = r2.fontWeightAdjustment
            int r3 = r3 + r0
            r0 = 1
            r1 = 1000(0x3e8, float:1.401E-42)
            int r3 = kotlin.ranges.RangesKt.coerceIn(r3, r0, r1)
            androidx.compose.ui.text.font.FontWeight r0 = new androidx.compose.ui.text.font.FontWeight
            r0.<init>(r3)
            return r0
        L1e:
            return r3
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AndroidFontResolveInterceptor(fontWeightAdjustment="
            r0.<init>(r1)
            int r1 = r2.fontWeightAdjustment
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
