package androidx.compose.ui.platform;
/* compiled from: InspectableValue.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", "()V", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "properties", "Landroidx/compose/ui/platform/ValueElementSequence;", "getProperties", "()Landroidx/compose/ui/platform/ValueElementSequence;", "value", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InspectorInfo {
    public static final int $stable = 8;
    private java.lang.String name;
    private final androidx.compose.ui.platform.ValueElementSequence properties;
    private java.lang.Object value;

    static {
            return
    }

    public InspectorInfo() {
            r1 = this;
            r1.<init>()
            androidx.compose.ui.platform.ValueElementSequence r0 = new androidx.compose.ui.platform.ValueElementSequence
            r0.<init>()
            r1.properties = r0
            return
    }

    public final java.lang.String getName() {
            r1 = this;
            java.lang.String r0 = r1.name
            return r0
    }

    public final androidx.compose.ui.platform.ValueElementSequence getProperties() {
            r1 = this;
            androidx.compose.ui.platform.ValueElementSequence r0 = r1.properties
            return r0
    }

    public final java.lang.Object getValue() {
            r1 = this;
            java.lang.Object r0 = r1.value
            return r0
    }

    public final void setName(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }

    public final void setValue(java.lang.Object r1) {
            r0 = this;
            r0.value = r1
            return
    }
}
