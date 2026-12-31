package androidx.compose.ui.semantics;
/* compiled from: SemanticsProperties.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/semantics/ScrollAxisRange;", "", "value", "Lkotlin/Function0;", "", "maxValue", "reverseScrolling", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Z)V", "getMaxValue", "()Lkotlin/jvm/functions/Function0;", "getReverseScrolling", "()Z", "getValue", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScrollAxisRange {
    public static final int $stable = 0;
    private final kotlin.jvm.functions.Function0<java.lang.Float> maxValue;
    private final boolean reverseScrolling;
    private final kotlin.jvm.functions.Function0<java.lang.Float> value;

    static {
            return
    }

    public ScrollAxisRange(kotlin.jvm.functions.Function0<java.lang.Float> r1, kotlin.jvm.functions.Function0<java.lang.Float> r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            r0.maxValue = r2
            r0.reverseScrolling = r3
            return
    }

    public /* synthetic */ ScrollAxisRange(kotlin.jvm.functions.Function0 r1, kotlin.jvm.functions.Function0 r2, boolean r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.<init>(r1, r2, r3)
            return
    }

    public final kotlin.jvm.functions.Function0<java.lang.Float> getMaxValue() {
            r1 = this;
            kotlin.jvm.functions.Function0<java.lang.Float> r0 = r1.maxValue
            return r0
    }

    public final boolean getReverseScrolling() {
            r1 = this;
            boolean r0 = r1.reverseScrolling
            return r0
    }

    public final kotlin.jvm.functions.Function0<java.lang.Float> getValue() {
            r1 = this;
            kotlin.jvm.functions.Function0<java.lang.Float> r0 = r1.value
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ScrollAxisRange(value="
            r0.<init>(r1)
            kotlin.jvm.functions.Function0<java.lang.Float> r1 = r2.value
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", maxValue="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.jvm.functions.Function0<java.lang.Float> r1 = r2.maxValue
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", reverseScrolling="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.reverseScrolling
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
