package androidx.compose.foundation.text;
/* compiled from: TextLinkScope.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0007\u001a\u00020\u0000*\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/text/TextRangeLayoutModifier;", "Landroidx/compose/ui/layout/ParentDataModifier;", "measurePolicy", "Landroidx/compose/foundation/text/TextRangeScopeMeasurePolicy;", "(Landroidx/compose/foundation/text/TextRangeScopeMeasurePolicy;)V", "getMeasurePolicy", "()Landroidx/compose/foundation/text/TextRangeScopeMeasurePolicy;", "modifyParentData", "Landroidx/compose/ui/unit/Density;", "parentData", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextRangeLayoutModifier implements androidx.compose.ui.layout.ParentDataModifier {
    public static final int $stable = 0;
    private final androidx.compose.foundation.text.TextRangeScopeMeasurePolicy measurePolicy;

    static {
            return
    }

    public TextRangeLayoutModifier(androidx.compose.foundation.text.TextRangeScopeMeasurePolicy r1) {
            r0 = this;
            r0.<init>()
            r0.measurePolicy = r1
            return
    }

    public final androidx.compose.foundation.text.TextRangeScopeMeasurePolicy getMeasurePolicy() {
            r1 = this;
            androidx.compose.foundation.text.TextRangeScopeMeasurePolicy r0 = r1.measurePolicy
            return r0
    }

    @Override // androidx.compose.ui.layout.ParentDataModifier
    public androidx.compose.foundation.text.TextRangeLayoutModifier modifyParentData(androidx.compose.ui.unit.Density r1, java.lang.Object r2) {
            r0 = this;
            return r0
    }

    @Override // androidx.compose.ui.layout.ParentDataModifier
    public /* bridge */ /* synthetic */ java.lang.Object modifyParentData(androidx.compose.ui.unit.Density r1, java.lang.Object r2) {
            r0 = this;
            androidx.compose.foundation.text.TextRangeLayoutModifier r1 = r0.modifyParentData(r1, r2)
            return r1
    }
}
