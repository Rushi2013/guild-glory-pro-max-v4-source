package androidx.compose.ui.platform;
/* compiled from: InspectableValue.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u001e\u0012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\u0002\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001f\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/platform/InspectorValueInfo;", "Landroidx/compose/ui/platform/InspectableValue;", "info", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;)V", "_values", "inspectableElements", "Lkotlin/sequences/Sequence;", "Landroidx/compose/ui/platform/ValueElement;", "getInspectableElements", "()Lkotlin/sequences/Sequence;", "nameFallback", "", "getNameFallback", "()Ljava/lang/String;", "valueOverride", "", "getValueOverride", "()Ljava/lang/Object;", "values", "getValues", "()Landroidx/compose/ui/platform/InspectorInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class InspectorValueInfo implements androidx.compose.ui.platform.InspectableValue {
    public static final int $stable = 8;
    private androidx.compose.ui.platform.InspectorInfo _values;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> info;

    static {
            return
    }

    public InspectorValueInfo(kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.info = r1
            return
    }

    private final androidx.compose.ui.platform.InspectorInfo getValues() {
            r2 = this;
            androidx.compose.ui.platform.InspectorInfo r0 = r2._values
            if (r0 != 0) goto Le
            androidx.compose.ui.platform.InspectorInfo r0 = new androidx.compose.ui.platform.InspectorInfo
            r0.<init>()
            kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r1 = r2.info
            r1.invoke(r0)
        Le:
            r2._values = r0
            return r0
    }

    @Override // androidx.compose.ui.platform.InspectableValue
    public kotlin.sequences.Sequence<androidx.compose.ui.platform.ValueElement> getInspectableElements() {
            r1 = this;
            androidx.compose.ui.platform.InspectorInfo r0 = r1.getValues()
            androidx.compose.ui.platform.ValueElementSequence r0 = r0.getProperties()
            kotlin.sequences.Sequence r0 = (kotlin.sequences.Sequence) r0
            return r0
    }

    @Override // androidx.compose.ui.platform.InspectableValue
    public java.lang.String getNameFallback() {
            r1 = this;
            androidx.compose.ui.platform.InspectorInfo r0 = r1.getValues()
            java.lang.String r0 = r0.getName()
            return r0
    }

    @Override // androidx.compose.ui.platform.InspectableValue
    public java.lang.Object getValueOverride() {
            r1 = this;
            androidx.compose.ui.platform.InspectorInfo r0 = r1.getValues()
            java.lang.Object r0 = r0.getValue()
            return r0
    }
}
