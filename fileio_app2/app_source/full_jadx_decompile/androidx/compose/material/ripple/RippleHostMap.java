package androidx.compose.material.ripple;
/* compiled from: RippleContainer.android.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0013\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0006H\u0086\u0002J\u0013\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0005H\u0086\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0006J\u0019\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0005H\u0086\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Landroidx/compose/material/ripple/RippleHostMap;", "", "()V", "hostToIndicationMap", "", "Landroidx/compose/material/ripple/RippleHostView;", "Landroidx/compose/material/ripple/RippleHostKey;", "indicationToHostMap", "get", "indicationInstance", "rippleHostView", "remove", "", "set", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class RippleHostMap {
    private final java.util.Map<androidx.compose.material.ripple.RippleHostView, androidx.compose.material.ripple.RippleHostKey> hostToIndicationMap;
    private final java.util.Map<androidx.compose.material.ripple.RippleHostKey, androidx.compose.material.ripple.RippleHostView> indicationToHostMap;

    public RippleHostMap() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            r1.indicationToHostMap = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            r1.hostToIndicationMap = r0
            return
    }

    public final androidx.compose.material.ripple.RippleHostKey get(androidx.compose.material.ripple.RippleHostView r2) {
            r1 = this;
            java.util.Map<androidx.compose.material.ripple.RippleHostView, androidx.compose.material.ripple.RippleHostKey> r0 = r1.hostToIndicationMap
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.material.ripple.RippleHostKey r2 = (androidx.compose.material.ripple.RippleHostKey) r2
            return r2
    }

    public final androidx.compose.material.ripple.RippleHostView get(androidx.compose.material.ripple.RippleHostKey r2) {
            r1 = this;
            java.util.Map<androidx.compose.material.ripple.RippleHostKey, androidx.compose.material.ripple.RippleHostView> r0 = r1.indicationToHostMap
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.material.ripple.RippleHostView r2 = (androidx.compose.material.ripple.RippleHostView) r2
            return r2
    }

    public final void remove(androidx.compose.material.ripple.RippleHostKey r3) {
            r2 = this;
            java.util.Map<androidx.compose.material.ripple.RippleHostKey, androidx.compose.material.ripple.RippleHostView> r0 = r2.indicationToHostMap
            java.lang.Object r0 = r0.get(r3)
            androidx.compose.material.ripple.RippleHostView r0 = (androidx.compose.material.ripple.RippleHostView) r0
            if (r0 == 0) goto L12
            java.util.Map<androidx.compose.material.ripple.RippleHostView, androidx.compose.material.ripple.RippleHostKey> r1 = r2.hostToIndicationMap
            java.lang.Object r0 = r1.remove(r0)
            androidx.compose.material.ripple.RippleHostKey r0 = (androidx.compose.material.ripple.RippleHostKey) r0
        L12:
            java.util.Map<androidx.compose.material.ripple.RippleHostKey, androidx.compose.material.ripple.RippleHostView> r0 = r2.indicationToHostMap
            r0.remove(r3)
            return
    }

    public final void set(androidx.compose.material.ripple.RippleHostKey r2, androidx.compose.material.ripple.RippleHostView r3) {
            r1 = this;
            java.util.Map<androidx.compose.material.ripple.RippleHostKey, androidx.compose.material.ripple.RippleHostView> r0 = r1.indicationToHostMap
            r0.put(r2, r3)
            java.util.Map<androidx.compose.material.ripple.RippleHostView, androidx.compose.material.ripple.RippleHostKey> r0 = r1.hostToIndicationMap
            r0.put(r3, r2)
            return
    }
}
