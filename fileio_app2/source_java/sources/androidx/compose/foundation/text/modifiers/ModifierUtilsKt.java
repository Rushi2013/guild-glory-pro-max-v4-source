package androidx.compose.foundation.text.modifiers;
/* compiled from: ModifierUtils.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a&\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\t"}, d2 = {"maxWidthForTextLayout", "", "Landroidx/compose/ui/unit/Constraints;", "softWrap", "", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "maxWidthForTextLayout-R2G3SPE", "(JZI)I", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ModifierUtilsKt {
    /* renamed from: maxWidthForTextLayout-R2G3SPE  reason: not valid java name */
    public static final int m1303maxWidthForTextLayoutR2G3SPE(long r0, boolean r2, int r3) {
            if (r2 != 0) goto Le
            androidx.compose.ui.text.style.TextOverflow$Companion r2 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r2 = r2.m6238getEllipsisgIe3tQ8()
            boolean r2 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r3, r2)
            if (r2 == 0) goto L19
        Le:
            boolean r2 = androidx.compose.ui.unit.Constraints.m6248getHasBoundedWidthimpl(r0)
            if (r2 == 0) goto L19
            int r0 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r0)
            goto L1c
        L19:
            r0 = 2147483647(0x7fffffff, float:NaN)
        L1c:
            return r0
    }
}
