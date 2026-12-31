package androidx.compose.foundation.pager;
/* compiled from: PageSize.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001:\u0002\u0007\bJ\u001c\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/pager/PageSize;", "", "calculateMainAxisPageSize", "", "Landroidx/compose/ui/unit/Density;", "availableSpace", "pageSpacing", "Fill", "Fixed", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface PageSize {

    /* compiled from: PageSize.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/pager/PageSize$Fill;", "Landroidx/compose/foundation/pager/PageSize;", "()V", "calculateMainAxisPageSize", "", "Landroidx/compose/ui/unit/Density;", "availableSpace", "pageSpacing", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Fill implements androidx.compose.foundation.pager.PageSize {
        public static final int $stable = 0;
        public static final androidx.compose.foundation.pager.PageSize.Fill INSTANCE = null;

        static {
                androidx.compose.foundation.pager.PageSize$Fill r0 = new androidx.compose.foundation.pager.PageSize$Fill
                r0.<init>()
                androidx.compose.foundation.pager.PageSize.Fill.INSTANCE = r0
                return
        }

        private Fill() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // androidx.compose.foundation.pager.PageSize
        public int calculateMainAxisPageSize(androidx.compose.ui.unit.Density r1, int r2, int r3) {
                r0 = this;
                return r2
        }
    }

    /* compiled from: PageSize.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\u001c\u0010\u000e\u001a\u00020\r*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0016R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/pager/PageSize$Fixed;", "Landroidx/compose/foundation/pager/PageSize;", "pageSize", "Landroidx/compose/ui/unit/Dp;", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getPageSize-D9Ej5fM", "()F", "F", "equals", "", "other", "", "hashCode", "", "calculateMainAxisPageSize", "Landroidx/compose/ui/unit/Density;", "availableSpace", "pageSpacing", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Fixed implements androidx.compose.foundation.pager.PageSize {
        public static final int $stable = 0;
        private final float pageSize;

        static {
                return
        }

        private Fixed(float r1) {
                r0 = this;
                r0.<init>()
                r0.pageSize = r1
                return
        }

        public /* synthetic */ Fixed(float r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @Override // androidx.compose.foundation.pager.PageSize
        public int calculateMainAxisPageSize(androidx.compose.ui.unit.Density r1, int r2, int r3) {
                r0 = this;
                float r2 = r0.pageSize
                int r1 = r1.mo367roundToPx0680j_4(r2)
                return r1
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L4
                r2 = 1
                return r2
            L4:
                boolean r0 = r2 instanceof androidx.compose.foundation.pager.PageSize.Fixed
                if (r0 != 0) goto La
                r2 = 0
                return r2
            La:
                float r0 = r1.pageSize
                androidx.compose.foundation.pager.PageSize$Fixed r2 = (androidx.compose.foundation.pager.PageSize.Fixed) r2
                float r2 = r2.pageSize
                boolean r2 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r0, r2)
                return r2
        }

        /* renamed from: getPageSize-D9Ej5fM  reason: not valid java name */
        public final float m917getPageSizeD9Ej5fM() {
                r1 = this;
                float r0 = r1.pageSize
                return r0
        }

        public int hashCode() {
                r1 = this;
                float r0 = r1.pageSize
                int r0 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r0)
                return r0
        }
    }

    int calculateMainAxisPageSize(androidx.compose.ui.unit.Density r1, int r2, int r3);
}
