package androidx.compose.foundation;
/* compiled from: BorderStroke.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/BorderStroke;", "", "width", "Landroidx/compose/ui/unit/Dp;", "brush", "Landroidx/compose/ui/graphics/Brush;", "(FLandroidx/compose/ui/graphics/Brush;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", "getWidth-D9Ej5fM", "()F", "F", "copy", "copy-D5KLDUw", "(FLandroidx/compose/ui/graphics/Brush;)Landroidx/compose/foundation/BorderStroke;", "equals", "", "other", "hashCode", "", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BorderStroke {
    public static final int $stable = 0;
    private final androidx.compose.ui.graphics.Brush brush;
    private final float width;

    static {
            return
    }

    private BorderStroke(float r1, androidx.compose.ui.graphics.Brush r2) {
            r0 = this;
            r0.<init>()
            r0.width = r1
            r0.brush = r2
            return
    }

    public /* synthetic */ BorderStroke(float r1, androidx.compose.ui.graphics.Brush r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    /* renamed from: copy-D5KLDUw$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.BorderStroke m260copyD5KLDUw$default(androidx.compose.foundation.BorderStroke r0, float r1, androidx.compose.ui.graphics.Brush r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            float r1 = r0.width
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            androidx.compose.ui.graphics.Brush r2 = r0.brush
        Lc:
            androidx.compose.foundation.BorderStroke r0 = r0.m261copyD5KLDUw(r1, r2)
            return r0
    }

    /* renamed from: copy-D5KLDUw  reason: not valid java name */
    public final androidx.compose.foundation.BorderStroke m261copyD5KLDUw(float r3, androidx.compose.ui.graphics.Brush r4) {
            r2 = this;
            androidx.compose.foundation.BorderStroke r0 = new androidx.compose.foundation.BorderStroke
            r1 = 0
            r0.<init>(r3, r4, r1)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.BorderStroke
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            float r1 = r4.width
            androidx.compose.foundation.BorderStroke r5 = (androidx.compose.foundation.BorderStroke) r5
            float r3 = r5.width
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.graphics.Brush r1 = r4.brush
            androidx.compose.ui.graphics.Brush r5 = r5.brush
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final androidx.compose.ui.graphics.Brush getBrush() {
            r1 = this;
            androidx.compose.ui.graphics.Brush r0 = r1.brush
            return r0
    }

    /* renamed from: getWidth-D9Ej5fM  reason: not valid java name */
    public final float m262getWidthD9Ej5fM() {
            r1 = this;
            float r0 = r1.width
            return r0
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.width
            int r0 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r0)
            int r0 = r0 * 31
            androidx.compose.ui.graphics.Brush r1 = r2.brush
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BorderStroke(width="
            r0.<init>(r1)
            float r1 = r2.width
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", brush="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.graphics.Brush r1 = r2.brush
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
