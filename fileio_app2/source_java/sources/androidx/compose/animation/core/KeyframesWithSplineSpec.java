package androidx.compose.animation.core;
/* compiled from: AnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u0011B\u001f\b\u0016\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\bJ,\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\r0\f\"\b\b\u0001\u0010\r*\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\r0\u0010H\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Landroidx/compose/animation/core/KeyframesWithSplineSpec;", "T", "Landroidx/compose/animation/core/DurationBasedAnimationSpec;", "config", "Landroidx/compose/animation/core/KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig;", "periodicBias", "", "(Landroidx/compose/animation/core/KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig;F)V", "(Landroidx/compose/animation/core/KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig;)V", "getConfig", "()Landroidx/compose/animation/core/KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig;", "vectorize", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "converter", "Landroidx/compose/animation/core/TwoWayConverter;", "KeyframesWithSplineSpecConfig", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class KeyframesWithSplineSpec<T> implements androidx.compose.animation.core.DurationBasedAnimationSpec<T> {
    public static final int $stable = 0;
    private final androidx.compose.animation.core.KeyframesWithSplineSpec.KeyframesWithSplineSpecConfig<T> config;
    private float periodicBias;

    /* compiled from: AnimationSpec.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0004J\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0006\u001a\u00028\u0001H\u0010¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/animation/core/KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig;", "T", "Landroidx/compose/animation/core/KeyframesSpecBaseConfig;", "Landroidx/compose/animation/core/KeyframesSpec$KeyframeEntity;", "()V", "createEntityFor", "value", "createEntityFor$animation_core_release", "(Ljava/lang/Object;)Landroidx/compose/animation/core/KeyframesSpec$KeyframeEntity;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class KeyframesWithSplineSpecConfig<T> extends androidx.compose.animation.core.KeyframesSpecBaseConfig<T, androidx.compose.animation.core.KeyframesSpec.KeyframeEntity<T>> {
        public static final int $stable = 0;

        static {
                return
        }

        public KeyframesWithSplineSpecConfig() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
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
    }

    static {
            return
    }

    public KeyframesWithSplineSpec(androidx.compose.animation.core.KeyframesWithSplineSpec.KeyframesWithSplineSpecConfig<T> r1) {
            r0 = this;
            r0.<init>()
            r0.config = r1
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.periodicBias = r1
            return
    }

    public KeyframesWithSplineSpec(androidx.compose.animation.core.KeyframesWithSplineSpec.KeyframesWithSplineSpecConfig<T> r1, float r2) {
            r0 = this;
            r0.<init>(r1)
            r0.periodicBias = r2
            return
    }

    public final androidx.compose.animation.core.KeyframesWithSplineSpec.KeyframesWithSplineSpecConfig<T> getConfig() {
            r1 = this;
            androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig<T> r0 = r1.config
            return r0
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.VectorizedAnimationSpec vectorize(androidx.compose.animation.core.TwoWayConverter r1) {
            r0 = this;
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r1 = r0.vectorize(r1)
            androidx.compose.animation.core.VectorizedAnimationSpec r1 = (androidx.compose.animation.core.VectorizedAnimationSpec) r1
            return r1
    }

    @Override // androidx.compose.animation.core.DurationBasedAnimationSpec, androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public <V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<V> vectorize(androidx.compose.animation.core.TwoWayConverter<T, V> r20) {
            r19 = this;
            r0 = r19
            androidx.collection.MutableIntList r1 = new androidx.collection.MutableIntList
            androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig<T> r2 = r0.config
            androidx.collection.MutableIntObjectMap r2 = r2.getKeyframes$animation_core_release()
            int r2 = r2.getSize()
            int r2 = r2 + 2
            r1.<init>(r2)
            androidx.collection.MutableIntObjectMap r2 = new androidx.collection.MutableIntObjectMap
            androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig<T> r3 = r0.config
            androidx.collection.MutableIntObjectMap r3 = r3.getKeyframes$animation_core_release()
            int r3 = r3.getSize()
            r2.<init>(r3)
            androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig<T> r3 = r0.config
            androidx.collection.MutableIntObjectMap r3 = r3.getKeyframes$animation_core_release()
            androidx.collection.IntObjectMap r3 = (androidx.collection.IntObjectMap) r3
            int[] r4 = r3.keys
            java.lang.Object[] r5 = r3.values
            long[] r3 = r3.metadata
            int r6 = r3.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L9d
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
            if (r11 == 0) goto L94
            int r11 = r8 - r6
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = 0
        L50:
            if (r13 >= r11) goto L8e
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L84
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r4[r14]
            r14 = r5[r14]
            androidx.compose.animation.core.KeyframesSpec$KeyframeEntity r14 = (androidx.compose.animation.core.KeyframesSpec.KeyframeEntity) r14
            r1.add(r15)
            kotlin.Pair r7 = new kotlin.Pair
            kotlin.jvm.functions.Function1 r12 = r20.getConvertToVector()
            r18 = r3
            java.lang.Object r3 = r14.getValue$animation_core_release()
            java.lang.Object r3 = r12.invoke(r3)
            androidx.compose.animation.core.Easing r12 = r14.getEasing$animation_core_release()
            r7.<init>(r3, r12)
            r2.set(r15, r7)
            r3 = 8
            goto L87
        L84:
            r18 = r3
            r3 = r12
        L87:
            long r9 = r9 >> r3
            int r13 = r13 + 1
            r12 = r3
            r3 = r18
            goto L50
        L8e:
            r18 = r3
            r3 = r12
            if (r11 != r3) goto L9d
            goto L96
        L94:
            r18 = r3
        L96:
            if (r8 == r6) goto L9d
            int r8 = r8 + 1
            r3 = r18
            goto L36
        L9d:
            androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig<T> r3 = r0.config
            androidx.collection.MutableIntObjectMap r3 = r3.getKeyframes$animation_core_release()
            r4 = 0
            boolean r3 = r3.contains(r4)
            if (r3 != 0) goto Lad
            r1.add(r4, r4)
        Lad:
            androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig<T> r3 = r0.config
            androidx.collection.MutableIntObjectMap r3 = r3.getKeyframes$animation_core_release()
            androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig<T> r4 = r0.config
            int r4 = r4.getDurationMillis()
            boolean r3 = r3.contains(r4)
            if (r3 != 0) goto Lc8
            androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig<T> r3 = r0.config
            int r3 = r3.getDurationMillis()
            r1.add(r3)
        Lc8:
            r1.sort()
            androidx.compose.animation.core.VectorizedMonoSplineKeyframesSpec r3 = new androidx.compose.animation.core.VectorizedMonoSplineKeyframesSpec
            r5 = r1
            androidx.collection.IntList r5 = (androidx.collection.IntList) r5
            r6 = r2
            androidx.collection.IntObjectMap r6 = (androidx.collection.IntObjectMap) r6
            androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig<T> r1 = r0.config
            int r7 = r1.getDurationMillis()
            androidx.compose.animation.core.KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig<T> r1 = r0.config
            int r8 = r1.getDelayMillis()
            float r9 = r0.periodicBias
            r4 = r3
            r4.<init>(r5, r6, r7, r8, r9)
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r3 = (androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec) r3
            return r3
    }

    @Override // androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.VectorizedFiniteAnimationSpec vectorize(androidx.compose.animation.core.TwoWayConverter r1) {
            r0 = this;
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r1 = r0.vectorize(r1)
            androidx.compose.animation.core.VectorizedFiniteAnimationSpec r1 = (androidx.compose.animation.core.VectorizedFiniteAnimationSpec) r1
            return r1
    }
}
