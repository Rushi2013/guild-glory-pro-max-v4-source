package androidx.compose.ui;
/* compiled from: Actual.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0018\u0010\u0006\u001a\u00020\u0007*\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0000¨\u0006\u000b"}, d2 = {"areObjectsOfSameType", "", "a", "", "b", "classKeyForObject", "tryPopulateReflectively", "", "Landroidx/compose/ui/platform/InspectorInfo;", "element", "Landroidx/compose/ui/node/ModifierNodeElement;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Actual_jvmKt {
    public static final boolean areObjectsOfSameType(java.lang.Object r0, java.lang.Object r1) {
            java.lang.Class r0 = r0.getClass()
            java.lang.Class r1 = r1.getClass()
            if (r0 != r1) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    public static final java.lang.Object classKeyForObject(java.lang.Object r0) {
            java.lang.Class r0 = r0.getClass()
            return r0
    }

    public static final void tryPopulateReflectively(androidx.compose.ui.platform.InspectorInfo r6, androidx.compose.ui.node.ModifierNodeElement<?> r7) {
            java.lang.Class r0 = r7.getClass()
            java.lang.reflect.Field[] r0 = r0.getDeclaredFields()
            androidx.compose.ui.Actual_jvmKt$tryPopulateReflectively$$inlined$sortedBy$1 r1 = new androidx.compose.ui.Actual_jvmKt$tryPopulateReflectively$$inlined$sortedBy$1
            r1.<init>()
            java.util.Comparator r1 = (java.util.Comparator) r1
            java.util.List r0 = kotlin.collections.ArraysKt.sortedWith(r0, r1)
            int r1 = r0.size()
            r2 = 0
        L18:
            if (r2 >= r1) goto L42
            java.lang.Object r3 = r0.get(r2)
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
            java.lang.Class r4 = r3.getDeclaringClass()
            java.lang.Class<androidx.compose.ui.node.ModifierNodeElement> r5 = androidx.compose.ui.node.ModifierNodeElement.class
            boolean r4 = r4.isAssignableFrom(r5)
            if (r4 != 0) goto L3f
            r4 = 1
            r3.setAccessible(r4)     // Catch: java.lang.Throwable -> L3f
            androidx.compose.ui.platform.ValueElementSequence r4 = r6.getProperties()     // Catch: java.lang.Throwable -> L3f
            java.lang.String r5 = r3.getName()     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r3 = r3.get(r7)     // Catch: java.lang.Throwable -> L3f
            r4.set(r5, r3)     // Catch: java.lang.Throwable -> L3f
        L3f:
            int r2 = r2 + 1
            goto L18
        L42:
            return
    }
}
