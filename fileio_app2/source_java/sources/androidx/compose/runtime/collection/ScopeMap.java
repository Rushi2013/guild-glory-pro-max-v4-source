package androidx.compose.runtime.collection;
/* compiled from: ScopeMap.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\b\u000f\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0004J\u001b\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u0001¢\u0006\u0002\u0010\u0011J9\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00028\u00002!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00130\u0015H\u0086\b¢\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u001b0\u001aJ\u0006\u0010\u001c\u001a\u00020\u000eJ\u0016\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010\u001fJ9\u0010 \u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u00002!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u000e0\u0015H\u0086\b¢\u0006\u0002\u0010!J\u001b\u0010\"\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00028\u0001¢\u0006\u0002\u0010%J.\u0010&\u001a\u00020\u000e2#\b\u0004\u0010'\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00130\u0015H\u0086\bJ\u001b\u0010(\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010)\u001a\u00028\u0001¢\u0006\u0002\u0010\u0011R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006*"}, d2 = {"Landroidx/compose/runtime/collection/ScopeMap;", "Key", "", "Scope", "()V", "map", "Landroidx/collection/MutableScatterMap;", "getMap", "()Landroidx/collection/MutableScatterMap;", "size", "", "getSize", "()I", "add", "", "key", "scope", "(Ljava/lang/Object;Ljava/lang/Object;)V", "anyScopeOf", "", "block", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Z", "asMap", "", "", "clear", "contains", "element", "(Ljava/lang/Object;)Z", "forEachScopeOf", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "removeScope", "(Ljava/lang/Object;)V", "removeScopeIf", "predicate", "set", "value", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScopeMap<Key, Scope> {
    public static final int $stable = 8;
    private final androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> map;

    static {
            return
    }

    public ScopeMap() {
            r1 = this;
            r1.<init>()
            androidx.collection.MutableScatterMap r0 = androidx.collection.ScatterMapKt.mutableScatterMapOf()
            r1.map = r0
            return
    }

    public final void add(Key r9, Scope r10) {
            r8 = this;
            androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> r0 = r8.map
            int r1 = r0.findInsertIndex(r9)
            r2 = 1
            r3 = 0
            if (r1 >= 0) goto Lc
            r4 = r2
            goto Ld
        Lc:
            r4 = r3
        Ld:
            r5 = 0
            if (r4 == 0) goto L12
            r6 = r5
            goto L16
        L12:
            java.lang.Object[] r6 = r0.values
            r6 = r6[r1]
        L16:
            if (r6 != 0) goto L19
            goto L3e
        L19:
            boolean r7 = r6 instanceof androidx.collection.MutableScatterSet
            if (r7 == 0) goto L29
            java.lang.String r2 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.add$lambda$0>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r2)
            r2 = r6
            androidx.collection.MutableScatterSet r2 = (androidx.collection.MutableScatterSet) r2
            r2.add(r10)
            goto L3d
        L29:
            if (r6 == r10) goto L3d
            androidx.collection.MutableScatterSet r7 = new androidx.collection.MutableScatterSet
            r7.<init>(r3, r2, r5)
            java.lang.String r2 = "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.add$lambda$0"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r2)
            r7.add(r6)
            r7.add(r10)
            r10 = r7
            goto L3e
        L3d:
            r10 = r6
        L3e:
            if (r4 == 0) goto L4a
            int r1 = ~r1
            java.lang.Object[] r2 = r0.keys
            r2[r1] = r9
            java.lang.Object[] r9 = r0.values
            r9[r1] = r10
            goto L4e
        L4a:
            java.lang.Object[] r9 = r0.values
            r9[r1] = r10
        L4e:
            return
    }

    public final boolean anyScopeOf(Key r17, kotlin.jvm.functions.Function1<? super Scope, java.lang.Boolean> r18) {
            r16 = this;
            r0 = r18
            androidx.collection.MutableScatterMap r1 = r16.getMap()
            r2 = r17
            java.lang.Object r1 = r1.get(r2)
            r2 = 0
            if (r1 == 0) goto L71
            boolean r3 = r1 instanceof androidx.collection.MutableScatterSet
            r4 = 1
            if (r3 == 0) goto L64
            androidx.collection.MutableScatterSet r1 = (androidx.collection.MutableScatterSet) r1
            androidx.collection.ScatterSet r1 = (androidx.collection.ScatterSet) r1
            java.lang.Object[] r3 = r1.elements
            long[] r1 = r1.metadata
            int r5 = r1.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L71
            r6 = r2
        L22:
            r7 = r1[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L5f
            int r9 = r6 - r5
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = r2
        L3c:
            if (r11 >= r9) goto L5d
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L59
            int r12 = r6 << 3
            int r12 = r12 + r11
            r12 = r3[r12]
            java.lang.Object r12 = r0.invoke(r12)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L59
            return r4
        L59:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L3c
        L5d:
            if (r9 != r10) goto L71
        L5f:
            if (r6 == r5) goto L71
            int r6 = r6 + 1
            goto L22
        L64:
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L71
            return r4
        L71:
            return r2
    }

    public final java.util.Map<Key, java.util.Set<Scope>> asMap() {
            r17 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = r17
            androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> r2 = r1.map
            androidx.collection.ScatterMap r2 = (androidx.collection.ScatterMap) r2
            java.lang.Object[] r3 = r2.keys
            java.lang.Object[] r4 = r2.values
            long[] r2 = r2.metadata
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L76
            r7 = 0
        L17:
            r8 = r2[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L71
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = 0
        L31:
            if (r12 >= r10) goto L6f
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L6b
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r3[r13]
            r13 = r4[r13]
            r15 = r0
            java.util.Map r15 = (java.util.Map) r15
            java.lang.String r6 = "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap.asMap$lambda$4"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r14, r6)
            boolean r6 = r13 instanceof androidx.collection.MutableScatterSet
            if (r6 == 0) goto L5b
            java.lang.String r6 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.asMap$lambda$4>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13, r6)
            androidx.collection.MutableScatterSet r13 = (androidx.collection.MutableScatterSet) r13
            java.util.Set r6 = r13.asSet()
            goto L68
        L5b:
            java.lang.String r6 = "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.asMap$lambda$4"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13, r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r13}
            java.util.Set r6 = kotlin.collections.SetsKt.mutableSetOf(r6)
        L68:
            r15.put(r14, r6)
        L6b:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L31
        L6f:
            if (r10 != r11) goto L76
        L71:
            if (r7 == r5) goto L76
            int r7 = r7 + 1
            goto L17
        L76:
            java.util.Map r0 = (java.util.Map) r0
            return r0
    }

    public final void clear() {
            r1 = this;
            androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> r0 = r1.map
            r0.clear()
            return
    }

    public final boolean contains(Key r2) {
            r1 = this;
            androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> r0 = r1.map
            boolean r2 = r0.containsKey(r2)
            return r2
    }

    public final void forEachScopeOf(Key r14, kotlin.jvm.functions.Function1<? super Scope, kotlin.Unit> r15) {
            r13 = this;
            androidx.collection.MutableScatterMap r0 = r13.getMap()
            java.lang.Object r14 = r0.get(r14)
            if (r14 == 0) goto L58
            boolean r0 = r14 instanceof androidx.collection.MutableScatterSet
            if (r0 == 0) goto L55
            androidx.collection.MutableScatterSet r14 = (androidx.collection.MutableScatterSet) r14
            androidx.collection.ScatterSet r14 = (androidx.collection.ScatterSet) r14
            java.lang.Object[] r0 = r14.elements
            long[] r14 = r14.metadata
            int r1 = r14.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L58
            r2 = 0
            r3 = r2
        L1d:
            r4 = r14[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L50
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L37:
            if (r8 >= r6) goto L4e
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L4a
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            r15.invoke(r9)
        L4a:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L37
        L4e:
            if (r6 != r7) goto L58
        L50:
            if (r3 == r1) goto L58
            int r3 = r3 + 1
            goto L1d
        L55:
            r15.invoke(r14)
        L58:
            return
    }

    public final androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> getMap() {
            r1 = this;
            androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> r0 = r1.map
            return r0
    }

    public final int getSize() {
            r1 = this;
            androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> r0 = r1.map
            int r0 = r0.getSize()
            return r0
    }

    public final boolean remove(Key r4, Scope r5) {
            r3 = this;
            androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> r0 = r3.map
            java.lang.Object r0 = r0.get(r4)
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            boolean r2 = r0 instanceof androidx.collection.MutableScatterSet
            if (r2 == 0) goto L22
            androidx.collection.MutableScatterSet r0 = (androidx.collection.MutableScatterSet) r0
            boolean r5 = r0.remove(r5)
            if (r5 == 0) goto L21
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L21
            androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> r0 = r3.map
            r0.remove(r4)
        L21:
            return r5
        L22:
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r5 == 0) goto L2e
            androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> r5 = r3.map
            r5.remove(r4)
            r1 = 1
        L2e:
            return r1
    }

    public final void removeScope(Scope r15) {
            r14 = this;
            androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> r0 = r14.map
            r1 = r0
            androidx.collection.ScatterMap r1 = (androidx.collection.ScatterMap) r1
            long[] r1 = r1.metadata
            int r2 = r1.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L66
            r3 = 0
            r4 = r3
        Le:
            r5 = r1[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L61
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L28:
            if (r9 >= r7) goto L5f
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L5b
            int r10 = r4 << 3
            int r10 = r10 + r9
            java.lang.Object[] r11 = r0.keys
            r11 = r11[r10]
            java.lang.Object[] r11 = r0.values
            r11 = r11[r10]
            boolean r12 = r11 instanceof androidx.collection.MutableScatterSet
            if (r12 == 0) goto L51
            java.lang.String r12 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11, r12)
            androidx.collection.MutableScatterSet r11 = (androidx.collection.MutableScatterSet) r11
            r11.remove(r15)
            boolean r11 = r11.isEmpty()
            goto L56
        L51:
            if (r11 != r15) goto L55
            r11 = 1
            goto L56
        L55:
            r11 = r3
        L56:
            if (r11 == 0) goto L5b
            r0.removeValueAt(r10)
        L5b:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L28
        L5f:
            if (r7 != r8) goto L66
        L61:
            if (r4 == r2) goto L66
            int r4 = r4 + 1
            goto Le
        L66:
            return
    }

    public final void removeScopeIf(kotlin.jvm.functions.Function1<? super Scope, java.lang.Boolean> r31) {
            r30 = this;
            r0 = r31
            androidx.collection.MutableScatterMap r1 = r30.getMap()
            r2 = r1
            androidx.collection.ScatterMap r2 = (androidx.collection.ScatterMap) r2
            long[] r2 = r2.metadata
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L12f
            r5 = 0
        L11:
            r6 = r2[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r11
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r8 == 0) goto L124
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r13 = 0
        L2b:
            if (r13 >= r8) goto L115
            r14 = 255(0xff, double:1.26E-321)
            long r16 = r6 & r14
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto Lf9
            int r16 = r5 << 3
            int r4 = r16 + r13
            java.lang.Object[] r14 = r1.keys
            r14 = r14[r4]
            java.lang.Object[] r14 = r1.values
            r14 = r14[r4]
            boolean r15 = r14 instanceof androidx.collection.MutableScatterSet
            if (r15 == 0) goto Ld8
            java.lang.String r15 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r14, r15)
            androidx.collection.MutableScatterSet r14 = (androidx.collection.MutableScatterSet) r14
            java.lang.Object[] r15 = r14.elements
            r9 = r14
            androidx.collection.ScatterSet r9 = (androidx.collection.ScatterSet) r9
            long[] r9 = r9.metadata
            int r11 = r9.length
            int r11 = r11 + (-2)
            r24 = r2
            r25 = r3
            if (r11 < 0) goto Lca
            r12 = 0
        L5f:
            r2 = r9[r12]
            r26 = r8
            r27 = r9
            long r8 = ~r2
            long r8 = r8 << r10
            long r8 = r8 & r2
            r22 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r22
            int r8 = (r8 > r22 ? 1 : (r8 == r22 ? 0 : -1))
            if (r8 == 0) goto Lba
            int r8 = r12 - r11
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r9 = 0
        L7d:
            if (r9 >= r8) goto Lb1
            r20 = 255(0xff, double:1.26E-321)
            long r28 = r2 & r20
            int r28 = (r28 > r18 ? 1 : (r28 == r18 ? 0 : -1))
            if (r28 >= 0) goto L8a
            r28 = 1
            goto L8c
        L8a:
            r28 = 0
        L8c:
            if (r28 == 0) goto La6
            int r28 = r12 << 3
            int r10 = r28 + r9
            r28 = r5
            r5 = r15[r10]
            java.lang.Object r5 = r0.invoke(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto La8
            r14.removeElementAt(r10)
            goto La8
        La6:
            r28 = r5
        La8:
            r5 = 8
            long r2 = r2 >> r5
            int r9 = r9 + 1
            r5 = r28
            r10 = 7
            goto L7d
        Lb1:
            r28 = r5
            r5 = 8
            r20 = 255(0xff, double:1.26E-321)
            if (r8 != r5) goto Ld3
            goto Lbe
        Lba:
            r28 = r5
            r20 = 255(0xff, double:1.26E-321)
        Lbe:
            if (r12 == r11) goto Ld3
            int r12 = r12 + 1
            r8 = r26
            r9 = r27
            r5 = r28
            r10 = 7
            goto L5f
        Lca:
            r28 = r5
            r26 = r8
            r22 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
        Ld3:
            boolean r2 = r14.isEmpty()
            goto Lf1
        Ld8:
            r24 = r2
            r25 = r3
            r28 = r5
            r26 = r8
            r22 = r11
            java.lang.String r2 = "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r14, r2)
            java.lang.Object r2 = r0.invoke(r14)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
        Lf1:
            if (r2 == 0) goto Lf6
            r1.removeValueAt(r4)
        Lf6:
            r2 = 8
            goto L104
        Lf9:
            r24 = r2
            r25 = r3
            r28 = r5
            r26 = r8
            r22 = r11
            r2 = r9
        L104:
            long r6 = r6 >> r2
            int r13 = r13 + 1
            r9 = r2
            r11 = r22
            r2 = r24
            r3 = r25
            r8 = r26
            r5 = r28
            r10 = 7
            goto L2b
        L115:
            r24 = r2
            r25 = r3
            r28 = r5
            r2 = r9
            r9 = r8
            if (r9 != r2) goto L12f
            r3 = r25
            r4 = r28
            goto L127
        L124:
            r24 = r2
            r4 = r5
        L127:
            if (r4 == r3) goto L12f
            int r5 = r4 + 1
            r2 = r24
            goto L11
        L12f:
            return
    }

    public final void set(Key r2, Scope r3) {
            r1 = this;
            androidx.collection.MutableScatterMap<java.lang.Object, java.lang.Object> r0 = r1.map
            r0.set(r2, r3)
            return
    }
}
