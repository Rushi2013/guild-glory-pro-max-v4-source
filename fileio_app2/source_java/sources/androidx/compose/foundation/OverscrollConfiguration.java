package androidx.compose.foundation;
/* compiled from: OverscrollConfiguration.android.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/OverscrollConfiguration;", "", "glowColor", "Landroidx/compose/ui/graphics/Color;", "drawPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "(JLandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDrawPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "getGlowColor-0d7_KjU", "()J", "J", "equals", "", "other", "hashCode", "", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class OverscrollConfiguration {
    public static final int $stable = 0;
    private final androidx.compose.foundation.layout.PaddingValues drawPadding;
    private final long glowColor;

    static {
            return
    }

    private OverscrollConfiguration(long r1, androidx.compose.foundation.layout.PaddingValues r3) {
            r0 = this;
            r0.<init>()
            r0.glowColor = r1
            r0.drawPadding = r3
            return
    }

    public /* synthetic */ OverscrollConfiguration(long r1, androidx.compose.foundation.layout.PaddingValues r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto Ld
            r1 = 4284900966(0xff666666, double:2.117022363E-314)
            long r1 = androidx.compose.ui.graphics.ColorKt.Color(r1)
        Ld:
            r4 = r4 & 2
            r5 = 0
            if (r4 == 0) goto L18
            r3 = 3
            r4 = 0
            androidx.compose.foundation.layout.PaddingValues r3 = androidx.compose.foundation.layout.PaddingKt.m676PaddingValuesYgX7TsA$default(r4, r4, r3, r5)
        L18:
            r0.<init>(r1, r3, r5)
            return
    }

    public /* synthetic */ OverscrollConfiguration(long r1, androidx.compose.foundation.layout.PaddingValues r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r3)
            return
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            java.lang.Class r1 = r7.getClass()
            if (r8 == 0) goto Lf
            java.lang.Class r2 = r8.getClass()
            goto L10
        Lf:
            r2 = 0
        L10:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r2 = 0
            if (r1 != 0) goto L18
            return r2
        L18:
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r1)
            androidx.compose.foundation.OverscrollConfiguration r8 = (androidx.compose.foundation.OverscrollConfiguration) r8
            long r3 = r7.glowColor
            long r5 = r8.glowColor
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r1 != 0) goto L2a
            return r2
        L2a:
            androidx.compose.foundation.layout.PaddingValues r1 = r7.drawPadding
            androidx.compose.foundation.layout.PaddingValues r8 = r8.drawPadding
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 != 0) goto L35
            return r2
        L35:
            return r0
    }

    public final androidx.compose.foundation.layout.PaddingValues getDrawPadding() {
            r1 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = r1.drawPadding
            return r0
    }

    /* renamed from: getGlowColor-0d7_KjU  reason: not valid java name */
    public final long m324getGlowColor0d7_KjU() {
            r2 = this;
            long r0 = r2.glowColor
            return r0
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.glowColor
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            androidx.compose.foundation.layout.PaddingValues r1 = r2.drawPadding
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OverscrollConfiguration(glowColor="
            r0.<init>(r1)
            long r1 = r3.glowColor
            java.lang.String r1 = androidx.compose.ui.graphics.Color.m3848toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", drawPadding="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.layout.PaddingValues r1 = r3.drawPadding
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
