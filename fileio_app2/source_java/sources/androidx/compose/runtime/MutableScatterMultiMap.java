package androidx.compose.runtime;
/* compiled from: Composer.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0083@\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u00020\u0003B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00028\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u0088\u0001\u0004¨\u0006 "}, d2 = {"Landroidx/compose/runtime/MutableScatterMultiMap;", "K", "V", "", "map", "Landroidx/collection/MutableScatterMap;", "constructor-impl", "(Landroidx/collection/MutableScatterMap;)Landroidx/collection/MutableScatterMap;", "getMap", "()Landroidx/collection/MutableScatterMap;", "equals", "", "other", "equals-impl", "(Landroidx/collection/MutableScatterMap;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Landroidx/collection/MutableScatterMap;)I", "pop", "key", "pop-impl", "(Landroidx/collection/MutableScatterMap;Ljava/lang/Object;)Ljava/lang/Object;", "put", "", "value", "put-impl", "(Landroidx/collection/MutableScatterMap;Ljava/lang/Object;Ljava/lang/Object;)V", "toString", "", "toString-impl", "(Landroidx/collection/MutableScatterMap;)Ljava/lang/String;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class MutableScatterMultiMap<K, V> {
    private final androidx.collection.MutableScatterMap<K, java.lang.Object> map;

    private /* synthetic */ MutableScatterMultiMap(androidx.collection.MutableScatterMap r1) {
            r0 = this;
            r0.<init>()
            r0.map = r1
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.runtime.MutableScatterMultiMap m3313boximpl(androidx.collection.MutableScatterMap r1) {
            androidx.compose.runtime.MutableScatterMultiMap r0 = new androidx.compose.runtime.MutableScatterMultiMap
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static <K, V> androidx.collection.MutableScatterMap<K, java.lang.Object> m3314constructorimpl(androidx.collection.MutableScatterMap<K, java.lang.Object> r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m3315equalsimpl(androidx.collection.MutableScatterMap<K, java.lang.Object> r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.runtime.MutableScatterMultiMap
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.runtime.MutableScatterMultiMap r3 = (androidx.compose.runtime.MutableScatterMultiMap) r3
            androidx.collection.MutableScatterMap r3 = r3.m3321unboximpl()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L13
            return r1
        L13:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m3316equalsimpl0(androidx.collection.MutableScatterMap<K, java.lang.Object> r0, androidx.collection.MutableScatterMap<K, java.lang.Object> r1) {
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m3317hashCodeimpl(androidx.collection.MutableScatterMap<K, java.lang.Object> r0) {
            int r0 = r0.hashCode()
            return r0
    }

    /* renamed from: pop-impl  reason: not valid java name */
    public static final V m3318popimpl(androidx.collection.MutableScatterMap<K, java.lang.Object> r2, K r3) {
            java.lang.Object r0 = r2.get(r3)
            if (r0 == 0) goto L29
            boolean r1 = kotlin.jvm.internal.TypeIntrinsics.isMutableList(r0)
            if (r1 == 0) goto L20
            java.util.List r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableList(r0)
            r1 = 0
            java.lang.Object r1 = r0.remove(r1)
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1e
            r2.remove(r3)
        L1e:
            r0 = r1
            goto L23
        L20:
            r2.remove(r3)
        L23:
            java.lang.String r2 = "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            goto L2a
        L29:
            r0 = 0
        L2a:
            return r0
    }

    /* renamed from: put-impl  reason: not valid java name */
    public static final void m3319putimpl(androidx.collection.MutableScatterMap<K, java.lang.Object> r4, K r5, V r6) {
            int r0 = r4.findInsertIndex(r5)
            if (r0 >= 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            if (r1 == 0) goto Ld
            r2 = 0
            goto L11
        Ld:
            java.lang.Object[] r2 = r4.values
            r2 = r2[r0]
        L11:
            if (r2 != 0) goto L14
            goto L30
        L14:
            boolean r3 = kotlin.jvm.internal.TypeIntrinsics.isMutableList(r2)
            if (r3 == 0) goto L28
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.collections.MutableList<V of androidx.compose.runtime.MutableScatterMultiMap.put_impl$lambda$0>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)
            java.util.List r2 = kotlin.jvm.internal.TypeIntrinsics.asMutableList(r2)
            r2.add(r6)
            r6 = r2
            goto L30
        L28:
            java.lang.Object[] r6 = new java.lang.Object[]{r2, r6}
            java.util.List r6 = kotlin.collections.CollectionsKt.mutableListOf(r6)
        L30:
            if (r1 == 0) goto L3c
            int r0 = ~r0
            java.lang.Object[] r1 = r4.keys
            r1[r0] = r5
            java.lang.Object[] r4 = r4.values
            r4[r0] = r6
            goto L40
        L3c:
            java.lang.Object[] r4 = r4.values
            r4[r0] = r6
        L40:
            return
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m3320toStringimpl(androidx.collection.MutableScatterMap<K, java.lang.Object> r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MutableScatterMultiMap(map="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            androidx.collection.MutableScatterMap<K, java.lang.Object> r0 = r1.map
            boolean r2 = m3315equalsimpl(r0, r2)
            return r2
    }

    public final androidx.collection.MutableScatterMap<K, java.lang.Object> getMap() {
            r1 = this;
            androidx.collection.MutableScatterMap<K, java.lang.Object> r0 = r1.map
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.collection.MutableScatterMap<K, java.lang.Object> r0 = r1.map
            int r0 = m3317hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            androidx.collection.MutableScatterMap<K, java.lang.Object> r0 = r1.map
            java.lang.String r0 = m3320toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ androidx.collection.MutableScatterMap m3321unboximpl() {
            r1 = this;
            androidx.collection.MutableScatterMap<K, java.lang.Object> r0 = r1.map
            return r0
    }
}
