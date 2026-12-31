package androidx.compose.material3;
/* compiled from: TabRow.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00038Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\r\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, d2 = {"Landroidx/compose/material3/TabPosition;", "", "left", "Landroidx/compose/ui/unit/Dp;", "width", "contentWidth", "(FFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getContentWidth-D9Ej5fM", "()F", "F", "getLeft-D9Ej5fM", "right", "getRight-D9Ej5fM", "getWidth-D9Ej5fM", "equals", "", "other", "hashCode", "", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TabPosition {
    public static final int $stable = 0;
    private final float contentWidth;
    private final float left;
    private final float width;

    static {
            return
    }

    private TabPosition(float r1, float r2, float r3) {
            r0 = this;
            r0.<init>()
            r0.left = r1
            r0.width = r2
            r0.contentWidth = r3
            return
    }

    public /* synthetic */ TabPosition(float r1, float r2, float r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.material3.TabPosition
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            float r1 = r4.left
            androidx.compose.material3.TabPosition r5 = (androidx.compose.material3.TabPosition) r5
            float r3 = r5.left
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            float r1 = r4.width
            float r3 = r5.width
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            float r1 = r4.contentWidth
            float r5 = r5.contentWidth
            boolean r5 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r5)
            if (r5 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    /* renamed from: getContentWidth-D9Ej5fM  reason: not valid java name */
    public final float m2262getContentWidthD9Ej5fM() {
            r1 = this;
            float r0 = r1.contentWidth
            return r0
    }

    /* renamed from: getLeft-D9Ej5fM  reason: not valid java name */
    public final float m2263getLeftD9Ej5fM() {
            r1 = this;
            float r0 = r1.left
            return r0
    }

    /* renamed from: getRight-D9Ej5fM  reason: not valid java name */
    public final float m2264getRightD9Ej5fM() {
            r2 = this;
            float r0 = r2.left
            float r1 = r2.width
            float r0 = r0 + r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            return r0
    }

    /* renamed from: getWidth-D9Ej5fM  reason: not valid java name */
    public final float m2265getWidthD9Ej5fM() {
            r1 = this;
            float r0 = r1.width
            return r0
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.left
            int r0 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r0)
            int r0 = r0 * 31
            float r1 = r2.width
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.contentWidth
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TabPosition(left="
            r0.<init>(r1)
            float r1 = r2.left
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", right="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.m2264getRightD9Ej5fM()
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", width="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.width
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", contentWidth="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.contentWidth
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
