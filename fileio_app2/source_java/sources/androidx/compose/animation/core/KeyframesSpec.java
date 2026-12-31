package androidx.compose.animation.core;
/* compiled from: AnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002\u000e\u000fB\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J,\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\b\b\u0001\u0010\n*\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\n0\rH\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Landroidx/compose/animation/core/KeyframesSpec;", "T", "Landroidx/compose/animation/core/DurationBasedAnimationSpec;", "config", "Landroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig;", "(Landroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig;)V", "getConfig", "()Landroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig;", "vectorize", "Landroidx/compose/animation/core/VectorizedKeyframesSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "converter", "Landroidx/compose/animation/core/TwoWayConverter;", "KeyframeEntity", "KeyframesSpecConfig", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class KeyframesSpec<T> implements androidx.compose.animation.core.DurationBasedAnimationSpec<T> {
    public static final int $stable = 0;
    private final androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<T> config;

    /* compiled from: AnimationSpec.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B#\b\u0000\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\"\u0010\u0006\u001a\u00020\u0007X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0014"}, d2 = {"Landroidx/compose/animation/core/KeyframesSpec$KeyframeEntity;", "T", "Landroidx/compose/animation/core/KeyframeBaseEntity;", "value", "easing", "Landroidx/compose/animation/core/Easing;", "arcMode", "Landroidx/compose/animation/core/ArcMode;", "(Ljava/lang/Object;Landroidx/compose/animation/core/Easing;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getArcMode--9T-Mq4$animation_core_release", "()I", "setArcMode-Rur9ykg$animation_core_release", "(I)V", "I", "equals", "", "other", "", "hashCode", "", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class KeyframeEntity<T> extends androidx.compose.animation.core.KeyframeBaseEntity<T> {
        public static final int $stable = 8;
        private int arcMode;

        static {
                return
        }

        private KeyframeEntity(T r2, androidx.compose.animation.core.Easing r3, int r4) {
                r1 = this;
                r0 = 0
                r1.<init>(r2, r3, r0)
                r1.arcMode = r4
                return
        }

        public /* synthetic */ KeyframeEntity(java.lang.Object r1, androidx.compose.animation.core.Easing r2, int r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
                r0 = this;
                r5 = r4 & 2
                if (r5 == 0) goto L8
                androidx.compose.animation.core.Easing r2 = androidx.compose.animation.core.EasingKt.getLinearEasing()
            L8:
                r4 = r4 & 4
                if (r4 == 0) goto L12
                androidx.compose.animation.core.ArcMode$Companion r3 = androidx.compose.animation.core.ArcMode.Companion
                int r3 = r3.m152getArcLinear9TMq4()
            L12:
                r4 = 0
                r0.<init>(r1, r2, r3, r4)
                return
        }

        public /* synthetic */ KeyframeEntity(java.lang.Object r1, androidx.compose.animation.core.Easing r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
                r0 = this;
                r0.<init>(r1, r2, r3)
                return
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r5 != r4) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.animation.core.KeyframesSpec.KeyframeEntity
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.animation.core.KeyframesSpec$KeyframeEntity r5 = (androidx.compose.animation.core.KeyframesSpec.KeyframeEntity) r5
                java.lang.Object r1 = r5.getValue$animation_core_release()
                java.lang.Object r3 = r4.getValue$animation_core_release()
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 == 0) goto L33
                androidx.compose.animation.core.Easing r1 = r5.getEasing$animation_core_release()
                androidx.compose.animation.core.Easing r3 = r4.getEasing$animation_core_release()
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 == 0) goto L33
                int r5 = r5.arcMode
                int r1 = r4.arcMode
                boolean r5 = androidx.compose.animation.core.ArcMode.m146equalsimpl0(r5, r1)
                if (r5 == 0) goto L33
                goto L34
            L33:
                r0 = r2
            L34:
                return r0
        }

        /* renamed from: getArcMode--9T-Mq4$animation_core_release  reason: not valid java name */
        public final int m155getArcMode9TMq4$animation_core_release() {
                r1 = this;
                int r0 = r1.arcMode
                return r0
        }

        public int hashCode() {
                r2 = this;
                java.lang.Object r0 = r2.getValue$animation_core_release()
                if (r0 == 0) goto Lb
                int r0 = r0.hashCode()
                goto Lc
            Lb:
                r0 = 0
            Lc:
                int r0 = r0 * 31
                int r1 = r2.arcMode
                int r1 = androidx.compose.animation.core.ArcMode.m147hashCodeimpl(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                androidx.compose.animation.core.Easing r1 = r2.getEasing$animation_core_release()
                int r1 = r1.hashCode()
                int r0 = r0 + r1
                return r0
        }

        /* renamed from: setArcMode-Rur9ykg$animation_core_release  reason: not valid java name */
        public final void m156setArcModeRur9ykg$animation_core_release(int r1) {
                r0 = this;
                r0.arcMode = r1
                return
        }
    }

    /* compiled from: AnimationSpec.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0004J\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0006\u001a\u00028\u0001H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003*\u00028\u00012\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0096\u0004¢\u0006\u0002\u0010\fJ\"\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003*\u00028\u00012\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0096\u0004¢\u0006\u0002\u0010\u0010J+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003*\b\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0087\u0004ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\u0017*\b\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0018\u001a\u00020\u0019H\u0087\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, d2 = {"Landroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig;", "T", "Landroidx/compose/animation/core/KeyframesSpecBaseConfig;", "Landroidx/compose/animation/core/KeyframesSpec$KeyframeEntity;", "()V", "createEntityFor", "value", "createEntityFor$animation_core_release", "(Ljava/lang/Object;)Landroidx/compose/animation/core/KeyframesSpec$KeyframeEntity;", "at", "timeStamp", "", "(Ljava/lang/Object;I)Landroidx/compose/animation/core/KeyframesSpec$KeyframeEntity;", "atFraction", "fraction", "", "(Ljava/lang/Object;F)Landroidx/compose/animation/core/KeyframesSpec$KeyframeEntity;", "using", "arcMode", "Landroidx/compose/animation/core/ArcMode;", "using-ngzHuyU", "(Landroidx/compose/animation/core/KeyframesSpec$KeyframeEntity;I)Landroidx/compose/animation/core/KeyframesSpec$KeyframeEntity;", "with", "", "easing", "Landroidx/compose/animation/core/Easing;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class KeyframesSpecConfig<T> extends androidx.compose.animation.core.KeyframesSpecBaseConfig<T, androidx.compose.animation.core.KeyframesSpec.KeyframeEntity<T>> {
        public static final int $stable = 0;

        static {
                return
        }

        public KeyframesSpecConfig() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        @Override // androidx.compose.animation.core.KeyframesSpecBaseConfig
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.KeyframeBaseEntity at(java.lang.Object r1, int r2) {
                r0 = this;
                androidx.compose.animation.core.KeyframesSpec$KeyframeEntity r1 = r0.at(r1, r2)
                androidx.compose.animation.core.KeyframeBaseEntity r1 = (androidx.compose.animation.core.KeyframeBaseEntity) r1
                return r1
        }

        @Override // androidx.compose.animation.core.KeyframesSpecBaseConfig
        public androidx.compose.animation.core.KeyframesSpec.KeyframeEntity<T> at(T r8, int r9) {
                r7 = this;
                androidx.compose.animation.core.KeyframesSpec$KeyframeEntity r6 = new androidx.compose.animation.core.KeyframesSpec$KeyframeEntity
                r4 = 6
                r5 = 0
                r2 = 0
                r3 = 0
                r0 = r6
                r1 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                androidx.collection.MutableIntObjectMap r8 = r7.getKeyframes$animation_core_release()
                r8.set(r9, r6)
                return r6
        }

        @Override // androidx.compose.animation.core.KeyframesSpecBaseConfig
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.KeyframeBaseEntity atFraction(java.lang.Object r1, float r2) {
                r0 = this;
                androidx.compose.animation.core.KeyframesSpec$KeyframeEntity r1 = r0.atFraction(r1, r2)
                androidx.compose.animation.core.KeyframeBaseEntity r1 = (androidx.compose.animation.core.KeyframeBaseEntity) r1
                return r1
        }

        @Override // androidx.compose.animation.core.KeyframesSpecBaseConfig
        public androidx.compose.animation.core.KeyframesSpec.KeyframeEntity<T> atFraction(T r2, float r3) {
                r1 = this;
                int r0 = r1.getDurationMillis()
                float r0 = (float) r0
                float r0 = r0 * r3
                int r3 = java.lang.Math.round(r0)
                androidx.compose.animation.core.KeyframesSpec$KeyframeEntity r2 = r1.at(r2, r3)
                return r2
        }

        @Override // androidx.compose.animation.core.KeyframesSpecBaseConfig
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.KeyframeBaseEntity createEntityFor$animation_core_release(java.lang.Object r1) {
                r0 = this;
                androidx.compose.animation.core.KeyframesSpec$KeyframeEntity r1 = r0.createEntityFor$animation_core_release(r1)
                androidx.compose.animation.core.KeyframeBaseEntity r1 = (androidx.compose.animation.core.KeyframeBaseEntity) r1
                return r1
        }

        @Override // androidx.compose.animation.core.KeyframesSpecBaseConfig
        public androidx.compose.animation.core.KeyframesSpec.KeyframeEntity<T> createEntityFor$animation_core_release(T r8) {
                r7 = this;
                androidx.compose.animation.core.KeyframesSpec$KeyframeEntity r6 = new androidx.compose.animation.core.KeyframesSpec$KeyframeEntity
                r4 = 6
                r5 = 0
                r2 = 0
                r3 = 0
                r0 = r6
                r1 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r6
        }

        /* renamed from: using-ngzHuyU  reason: not valid java name */
        public final androidx.compose.animation.core.KeyframesSpec.KeyframeEntity<T> m157usingngzHuyU(androidx.compose.animation.core.KeyframesSpec.KeyframeEntity<T> r1, int r2) {
                r0 = this;
                r1.m156setArcModeRur9ykg$animation_core_release(r2)
                return r1
        }

        @kotlin.Deprecated(message = "Use version that returns an instance of the entity so it can be re-used in other keyframe builders.", replaceWith = @kotlin.ReplaceWith(expression = "this using easing", imports = {}))
        public final void with(androidx.compose.animation.core.KeyframesSpec.KeyframeEntity<T> r1, androidx.compose.animation.core.Easing r2) {
                r0 = this;
                r1.setEasing$animation_core_release(r2)
                return
        }
    }

    static {
            return
    }

    public KeyframesSpec(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<T> r1) {
            r0 = this;
            r0.<init>()
            r0.config = r1
            return
    }

    public final androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<T> getConfig() {
            r1 = this;
            androidx.compose.animation.core.KeyframesSpec$KeyframesSpecConfig<T> r0 = r1.config
            return r0
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.VectorizedAnimationSpec vectorize(androidx.compose.animation.core.TwoWayConverter r1) {
            r0 = this;
            androidx.compose.animation.core.VectorizedKeyframesSpec r1 = r0.vectorize(r1)
            androidx.compose.animation.core.VectorizedAnimationSpec r1 = (androidx.compose.animation.core.VectorizedAnimationSpec) r1
            return r1
    }

    @Override // androidx.compose.animation.core.DurationBasedAnimationSpec, androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec vectorize(androidx.compose.animation.core.TwoWayConverter r1) {
            r0 = this;
            androidx.compose.animation.core.VectorizedKeyframesSpec r1 = r0.vectorize(r1)
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r1 = (androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec) r1
            return r1
    }

    @Override // androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.VectorizedFiniteAnimationSpec vectorize(androidx.compose.animation.core.TwoWayConverter r1) {
            r0 = this;
            androidx.compose.animation.core.VectorizedKeyframesSpec r1 = r0.vectorize(r1)
            androidx.compose.animation.core.VectorizedFiniteAnimationSpec r1 = (androidx.compose.animation.core.VectorizedFiniteAnimationSpec) r1
            return r1
    }

    @Override // androidx.compose.animation.core.DurationBasedAnimationSpec, androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public <V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.VectorizedKeyframesSpec<V> vectorize(androidx.compose.animation.core.TwoWayConverter<T, V> r21) {
            r20 = this;
            r0 = r20
            androidx.collection.MutableIntList r1 = new androidx.collection.MutableIntList
            androidx.compose.animation.core.KeyframesSpec$KeyframesSpecConfig<T> r2 = r0.config
            androidx.collection.MutableIntObjectMap r2 = r2.getKeyframes$animation_core_release()
            int r2 = r2.getSize()
            int r2 = r2 + 2
            r1.<init>(r2)
            androidx.collection.MutableIntObjectMap r2 = new androidx.collection.MutableIntObjectMap
            androidx.compose.animation.core.KeyframesSpec$KeyframesSpecConfig<T> r3 = r0.config
            androidx.collection.MutableIntObjectMap r3 = r3.getKeyframes$animation_core_release()
            int r3 = r3.getSize()
            r2.<init>(r3)
            androidx.compose.animation.core.KeyframesSpec$KeyframesSpecConfig<T> r3 = r0.config
            androidx.collection.MutableIntObjectMap r3 = r3.getKeyframes$animation_core_release()
            androidx.collection.IntObjectMap r3 = (androidx.collection.IntObjectMap) r3
            int[] r4 = r3.keys
            java.lang.Object[] r5 = r3.values
            long[] r3 = r3.metadata
            int r6 = r3.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto Lb0
            r8 = 0
        L36:
            r9 = r3[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto La3
            int r11 = r8 - r6
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = 0
        L50:
            if (r13 >= r11) goto L9b
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L8d
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r4[r14]
            r14 = r5[r14]
            androidx.compose.animation.core.KeyframesSpec$KeyframeEntity r14 = (androidx.compose.animation.core.KeyframesSpec.KeyframeEntity) r14
            r1.add(r15)
            androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo r7 = new androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo
            kotlin.jvm.functions.Function1 r12 = r21.getConvertToVector()
            r18 = r3
            java.lang.Object r3 = r14.getValue$animation_core_release()
            java.lang.Object r3 = r12.invoke(r3)
            androidx.compose.animation.core.AnimationVector r3 = (androidx.compose.animation.core.AnimationVector) r3
            androidx.compose.animation.core.Easing r12 = r14.getEasing$animation_core_release()
            int r14 = r14.m155getArcMode9TMq4$animation_core_release()
            r19 = r4
            r4 = 0
            r7.<init>(r3, r12, r14, r4)
            r2.set(r15, r7)
            r3 = 8
            goto L92
        L8d:
            r18 = r3
            r19 = r4
            r3 = r12
        L92:
            long r9 = r9 >> r3
            int r13 = r13 + 1
            r12 = r3
            r3 = r18
            r4 = r19
            goto L50
        L9b:
            r18 = r3
            r19 = r4
            r3 = r12
            if (r11 != r3) goto Lb0
            goto La7
        La3:
            r18 = r3
            r19 = r4
        La7:
            if (r8 == r6) goto Lb0
            int r8 = r8 + 1
            r3 = r18
            r4 = r19
            goto L36
        Lb0:
            androidx.compose.animation.core.KeyframesSpec$KeyframesSpecConfig<T> r3 = r0.config
            androidx.collection.MutableIntObjectMap r3 = r3.getKeyframes$animation_core_release()
            r4 = 0
            boolean r3 = r3.contains(r4)
            if (r3 != 0) goto Lc0
            r1.add(r4, r4)
        Lc0:
            androidx.compose.animation.core.KeyframesSpec$KeyframesSpecConfig<T> r3 = r0.config
            androidx.collection.MutableIntObjectMap r3 = r3.getKeyframes$animation_core_release()
            androidx.compose.animation.core.KeyframesSpec$KeyframesSpecConfig<T> r4 = r0.config
            int r4 = r4.getDurationMillis()
            boolean r3 = r3.contains(r4)
            if (r3 != 0) goto Ldb
            androidx.compose.animation.core.KeyframesSpec$KeyframesSpecConfig<T> r3 = r0.config
            int r3 = r3.getDurationMillis()
            r1.add(r3)
        Ldb:
            r1.sort()
            androidx.compose.animation.core.VectorizedKeyframesSpec r3 = new androidx.compose.animation.core.VectorizedKeyframesSpec
            r5 = r1
            androidx.collection.IntList r5 = (androidx.collection.IntList) r5
            r6 = r2
            androidx.collection.IntObjectMap r6 = (androidx.collection.IntObjectMap) r6
            androidx.compose.animation.core.KeyframesSpec$KeyframesSpecConfig<T> r1 = r0.config
            int r7 = r1.getDurationMillis()
            androidx.compose.animation.core.KeyframesSpec$KeyframesSpecConfig<T> r1 = r0.config
            int r8 = r1.getDelayMillis()
            androidx.compose.animation.core.Easing r9 = androidx.compose.animation.core.EasingKt.getLinearEasing()
            androidx.compose.animation.core.ArcMode$Companion r1 = androidx.compose.animation.core.ArcMode.Companion
            int r10 = r1.m152getArcLinear9TMq4()
            r11 = 0
            r4 = r3
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            return r3
    }
}
