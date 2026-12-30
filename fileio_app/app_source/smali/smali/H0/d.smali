.class public final LH0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz0/q;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lz0/G;

.field public final c:Ljava/util/List;

.field public final d:Ljava/util/List;

.field public final e:LE0/e;

.field public final f:LL0/b;

.field public final g:LH0/f;

.field public final h:Ljava/lang/CharSequence;

.field public final i:LA0/u;

.field public j:LF0/n;

.field public final k:Z

.field public final l:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Lz0/G;Ljava/util/List;Ljava/util/List;LE0/e;LL0/b;)V
    .locals 36

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    move-object/from16 v2, p5

    move-object/from16 v3, p6

    const-wide v7, 0x100000000L

    const/4 v9, 0x2

    const/4 v10, 0x0

    const/4 v11, 0x1

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v12, p1

    .line 2
    iput-object v12, v1, LH0/d;->a:Ljava/lang/String;

    .line 3
    iput-object v0, v1, LH0/d;->b:Lz0/G;

    move-object/from16 v12, p3

    .line 4
    iput-object v12, v1, LH0/d;->c:Ljava/util/List;

    move-object/from16 v13, p4

    .line 5
    iput-object v13, v1, LH0/d;->d:Ljava/util/List;

    .line 6
    iput-object v2, v1, LH0/d;->e:LE0/e;

    .line 7
    iput-object v3, v1, LH0/d;->f:LL0/b;

    .line 8
    new-instance v13, LH0/f;

    invoke-interface/range {p6 .. p6}, LL0/b;->b()F

    move-result v14

    .line 9
    invoke-direct {v13, v11}, Landroid/text/TextPaint;-><init>(I)V

    .line 10
    iput v14, v13, Landroid/text/TextPaint;->density:F

    .line 11
    sget-object v14, LK0/h;->b:LK0/h;

    iput-object v14, v13, LH0/f;->b:LK0/h;

    const/4 v14, 0x3

    .line 12
    iput v14, v13, LH0/f;->c:I

    .line 13
    sget-object v15, LZ/N;->d:LZ/N;

    .line 14
    iput-object v15, v13, LH0/f;->d:LZ/N;

    .line 15
    iput-object v13, v1, LH0/d;->g:LH0/f;

    .line 16
    iget-object v15, v0, Lz0/G;->c:Lz0/u;

    .line 17
    sget-object v15, LH0/j;->a:LA/Z;

    .line 18
    sget-object v15, LH0/j;->a:LA/Z;

    .line 19
    iget-object v4, v15, LA/Z;->e:Ljava/lang/Object;

    check-cast v4, LG/S0;

    if-eqz v4, :cond_0

    goto :goto_0

    .line 20
    :cond_0
    invoke-static {}, Lc1/i;->c()Z

    move-result v4

    if-eqz v4, :cond_1

    .line 21
    invoke-virtual {v15}, LA/Z;->r()LG/S0;

    move-result-object v4

    iput-object v4, v15, LA/Z;->e:Ljava/lang/Object;

    goto :goto_0

    .line 22
    :cond_1
    sget-object v4, LH0/k;->a:LH0/l;

    .line 23
    :goto_0
    invoke-interface {v4}, LG/S0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    iput-boolean v4, v1, LH0/d;->k:Z

    .line 24
    iget-object v4, v0, Lz0/G;->b:Lz0/r;

    .line 25
    iget v4, v4, Lz0/r;->b:I

    .line 26
    iget-object v15, v0, Lz0/G;->a:Lz0/z;

    .line 27
    iget-object v15, v15, Lz0/z;->k:LG0/b;

    const/4 v5, 0x4

    .line 28
    invoke-static {v4, v5}, LK0/i;->a(II)Z

    move-result v5

    if-eqz v5, :cond_3

    :cond_2
    :goto_1
    move v4, v9

    goto :goto_3

    :cond_3
    const/4 v5, 0x5

    .line 29
    invoke-static {v4, v5}, LK0/i;->a(II)Z

    move-result v5

    if-eqz v5, :cond_5

    :cond_4
    move v4, v14

    goto :goto_3

    .line 30
    :cond_5
    invoke-static {v4, v11}, LK0/i;->a(II)Z

    move-result v5

    if-eqz v5, :cond_6

    move v4, v10

    goto :goto_3

    .line 31
    :cond_6
    invoke-static {v4, v9}, LK0/i;->a(II)Z

    move-result v5

    if-eqz v5, :cond_7

    move v4, v11

    goto :goto_3

    .line 32
    :cond_7
    invoke-static {v4, v14}, LK0/i;->a(II)Z

    move-result v5

    if-eqz v5, :cond_8

    move v4, v11

    goto :goto_2

    :cond_8
    const/high16 v5, -0x80000000

    invoke-static {v4, v5}, LK0/i;->a(II)Z

    move-result v4

    :goto_2
    if-eqz v4, :cond_88

    if-eqz v15, :cond_9

    .line 33
    iget-object v4, v15, LG0/b;->d:Ljava/util/List;

    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LG0/a;

    .line 34
    iget-object v4, v4, LG0/a;->a:Ljava/util/Locale;

    if-nez v4, :cond_a

    .line 35
    :cond_9
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v4

    .line 36
    :cond_a
    invoke-static {v4}, Landroid/text/TextUtils;->getLayoutDirectionFromLocale(Ljava/util/Locale;)I

    move-result v4

    if-eqz v4, :cond_2

    if-eq v4, v11, :cond_4

    goto :goto_1

    .line 37
    :goto_3
    iput v4, v1, LH0/d;->l:I

    .line 38
    new-instance v4, LH0/c;

    invoke-direct {v4, v10, v1}, LH0/c;-><init>(ILjava/lang/Object;)V

    .line 39
    iget-object v5, v0, Lz0/G;->b:Lz0/r;

    .line 40
    iget-object v5, v5, Lz0/r;->i:LK0/n;

    if-nez v5, :cond_b

    .line 41
    sget-object v5, LK0/n;->c:LK0/n;

    .line 42
    :cond_b
    iget-boolean v6, v5, LK0/n;->b:Z

    if-eqz v6, :cond_c

    .line 43
    invoke-virtual {v13}, Landroid/graphics/Paint;->getFlags()I

    move-result v6

    or-int/lit16 v6, v6, 0x80

    goto :goto_4

    .line 44
    :cond_c
    invoke-virtual {v13}, Landroid/graphics/Paint;->getFlags()I

    move-result v6

    and-int/lit16 v6, v6, -0x81

    .line 45
    :goto_4
    invoke-virtual {v13, v6}, Landroid/graphics/Paint;->setFlags(I)V

    .line 46
    iget v5, v5, LK0/n;->a:I

    if-ne v5, v11, :cond_d

    move v6, v11

    goto :goto_5

    :cond_d
    move v6, v10

    :goto_5
    if-eqz v6, :cond_e

    .line 47
    invoke-virtual {v13}, Landroid/graphics/Paint;->getFlags()I

    move-result v5

    or-int/lit8 v5, v5, 0x40

    invoke-virtual {v13, v5}, Landroid/graphics/Paint;->setFlags(I)V

    .line 48
    invoke-virtual {v13, v10}, Landroid/graphics/Paint;->setHinting(I)V

    goto :goto_8

    :cond_e
    if-ne v5, v9, :cond_f

    move v6, v11

    goto :goto_6

    :cond_f
    move v6, v10

    :goto_6
    if-eqz v6, :cond_10

    .line 49
    invoke-virtual {v13}, Landroid/graphics/Paint;->getFlags()I

    .line 50
    invoke-virtual {v13, v11}, Landroid/graphics/Paint;->setHinting(I)V

    goto :goto_8

    :cond_10
    if-ne v5, v14, :cond_11

    move v5, v11

    goto :goto_7

    :cond_11
    move v5, v10

    :goto_7
    if-eqz v5, :cond_12

    .line 51
    invoke-virtual {v13}, Landroid/graphics/Paint;->getFlags()I

    .line 52
    invoke-virtual {v13, v10}, Landroid/graphics/Paint;->setHinting(I)V

    goto :goto_8

    .line 53
    :cond_12
    invoke-virtual {v13}, Landroid/graphics/Paint;->getFlags()I

    .line 54
    :goto_8
    iget-object v0, v0, Lz0/G;->a:Lz0/z;

    .line 55
    invoke-interface/range {p3 .. p3}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    .line 56
    iget-wide v14, v0, Lz0/z;->b:J

    .line 57
    invoke-static {v14, v15}, LL0/m;->b(J)J

    move-result-wide v14

    .line 58
    invoke-static {v14, v15, v7, v8}, LL0/n;->a(JJ)Z

    move-result v6

    iget-wide v9, v0, Lz0/z;->b:J

    if-eqz v6, :cond_13

    .line 59
    invoke-interface {v3, v9, v10}, LL0/b;->I(J)F

    move-result v6

    invoke-virtual {v13, v6}, Landroid/graphics/Paint;->setTextSize(F)V

    goto :goto_9

    :cond_13
    const-wide v7, 0x200000000L

    .line 60
    invoke-static {v14, v15, v7, v8}, LL0/n;->a(JJ)Z

    move-result v6

    if-eqz v6, :cond_14

    .line 61
    invoke-virtual {v13}, Landroid/graphics/Paint;->getTextSize()F

    move-result v6

    invoke-static {v9, v10}, LL0/m;->c(J)F

    move-result v7

    mul-float/2addr v7, v6

    invoke-virtual {v13, v7}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 62
    :cond_14
    :goto_9
    iget-object v6, v0, Lz0/z;->f:LE0/r;

    if-nez v6, :cond_16

    .line 63
    iget-object v7, v0, Lz0/z;->d:LE0/j;

    if-nez v7, :cond_16

    iget-object v7, v0, Lz0/z;->c:LE0/l;

    if-eqz v7, :cond_15

    goto :goto_a

    :cond_15
    const/4 v7, 0x0

    goto :goto_b

    :cond_16
    :goto_a
    move v7, v11

    :goto_b
    if-eqz v7, :cond_1b

    .line 64
    iget-object v7, v0, Lz0/z;->c:LE0/l;

    if-nez v7, :cond_17

    .line 65
    sget-object v7, LE0/l;->f:LE0/l;

    .line 66
    :cond_17
    iget-object v8, v0, Lz0/z;->d:LE0/j;

    if-eqz v8, :cond_18

    iget v8, v8, LE0/j;->a:I

    goto :goto_c

    :cond_18
    const/4 v8, 0x0

    .line 67
    :goto_c
    iget-object v9, v0, Lz0/z;->e:LE0/k;

    if-eqz v9, :cond_19

    iget v9, v9, LE0/k;->a:I

    goto :goto_d

    :cond_19
    move v9, v11

    .line 68
    :goto_d
    check-cast v2, LE0/f;

    invoke-virtual {v2, v6, v7, v8, v9}, LE0/f;->b(LE0/r;LE0/l;II)LE0/t;

    move-result-object v2

    .line 69
    instance-of v6, v2, LE0/t;

    const-string v7, "null cannot be cast to non-null type android.graphics.Typeface"

    if-nez v6, :cond_1a

    .line 70
    new-instance v6, LF0/n;

    .line 71
    iget-object v8, v1, LH0/d;->j:LF0/n;

    .line 72
    invoke-direct {v6, v2, v8}, LF0/n;-><init>(LE0/t;LF0/n;)V

    .line 73
    iput-object v6, v1, LH0/d;->j:LF0/n;

    .line 74
    iget-object v2, v6, LF0/n;->a:Ljava/lang/Object;

    invoke-static {v2, v7}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Landroid/graphics/Typeface;

    goto :goto_e

    .line 75
    :cond_1a
    iget-object v2, v2, LE0/t;->d:Ljava/lang/Object;

    .line 76
    invoke-static {v2, v7}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Landroid/graphics/Typeface;

    .line 77
    :goto_e
    invoke-virtual {v13, v2}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 78
    :cond_1b
    iget-object v2, v0, Lz0/z;->k:LG0/b;

    if-eqz v2, :cond_1e

    sget-object v6, LG0/b;->f:LG0/b;

    .line 79
    sget-object v6, LG0/c;->a:LF0/n;

    .line 80
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    invoke-static {}, Landroid/os/LocaleList;->getDefault()Landroid/os/LocaleList;

    move-result-object v7

    .line 82
    iget-object v8, v6, LF0/n;->c:Ljava/lang/Object;

    check-cast v8, LE0/a;

    monitor-enter v8

    .line 83
    :try_start_0
    iget-object v9, v6, LF0/n;->a:Ljava/lang/Object;

    check-cast v9, LG0/b;

    if-eqz v9, :cond_1c

    .line 84
    iget-object v10, v6, LF0/n;->b:Ljava/lang/Object;

    check-cast v10, Landroid/os/LocaleList;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne v7, v10, :cond_1c

    monitor-exit v8

    goto :goto_10

    .line 85
    :cond_1c
    :try_start_1
    invoke-virtual {v7}, Landroid/os/LocaleList;->size()I

    move-result v9

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10, v9}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v14, 0x0

    :goto_f
    if-ge v14, v9, :cond_1d

    .line 86
    new-instance v15, LG0/a;

    invoke-virtual {v7, v14}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    move-result-object v11

    invoke-direct {v15, v11}, LG0/a;-><init>(Ljava/util/Locale;)V

    .line 87
    invoke-virtual {v10, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v11, 0x1

    add-int/2addr v14, v11

    goto :goto_f

    :catchall_0
    move-exception v0

    goto :goto_11

    .line 88
    :cond_1d
    new-instance v9, LG0/b;

    invoke-direct {v9, v10}, LG0/b;-><init>(Ljava/util/List;)V

    .line 89
    iput-object v7, v6, LF0/n;->b:Ljava/lang/Object;

    .line 90
    iput-object v9, v6, LF0/n;->a:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    monitor-exit v8

    .line 92
    :goto_10
    invoke-virtual {v2, v9}, LG0/b;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1e

    .line 93
    sget-object v6, LI0/a;->a:LI0/a;

    invoke-virtual {v6, v13, v2}, LI0/a;->b(LH0/f;LG0/b;)V

    goto :goto_12

    .line 94
    :goto_11
    monitor-exit v8

    throw v0

    .line 95
    :cond_1e
    :goto_12
    iget-object v2, v0, Lz0/z;->g:Ljava/lang/String;

    if-eqz v2, :cond_1f

    const-string v6, ""

    .line 96
    invoke-virtual {v2, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1f

    .line 97
    invoke-virtual {v13, v2}, Landroid/graphics/Paint;->setFontFeatureSettings(Ljava/lang/String;)V

    .line 98
    :cond_1f
    iget-object v2, v0, Lz0/z;->j:LK0/l;

    if-eqz v2, :cond_20

    .line 99
    sget-object v6, LK0/l;->c:LK0/l;

    .line 100
    invoke-virtual {v2, v6}, LK0/l;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_20

    .line 101
    invoke-virtual {v13}, Landroid/graphics/Paint;->getTextScaleX()F

    move-result v6

    .line 102
    iget v7, v2, LK0/l;->a:F

    mul-float/2addr v6, v7

    .line 103
    invoke-virtual {v13, v6}, Landroid/graphics/Paint;->setTextScaleX(F)V

    .line 104
    invoke-virtual {v13}, Landroid/graphics/Paint;->getTextSkewX()F

    move-result v6

    .line 105
    iget v2, v2, LK0/l;->b:F

    add-float/2addr v6, v2

    .line 106
    invoke-virtual {v13, v6}, Landroid/graphics/Paint;->setTextSkewX(F)V

    .line 107
    :cond_20
    iget-object v2, v0, Lz0/z;->a:LK0/k;

    invoke-interface {v2}, LK0/k;->b()J

    move-result-wide v6

    .line 108
    invoke-virtual {v13, v6, v7}, LH0/f;->d(J)V

    .line 109
    invoke-interface {v2}, LK0/k;->c()LZ/J;

    move-result-object v6

    .line 110
    invoke-interface {v2}, LK0/k;->a()F

    move-result v2

    const-wide v7, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 111
    invoke-virtual {v13, v6, v7, v8, v2}, LH0/f;->c(LZ/J;JF)V

    .line 112
    iget-object v2, v0, Lz0/z;->n:LZ/N;

    invoke-virtual {v13, v2}, LH0/f;->f(LZ/N;)V

    .line 113
    iget-object v2, v0, Lz0/z;->m:LK0/h;

    invoke-virtual {v13, v2}, LH0/f;->g(LK0/h;)V

    .line 114
    iget-object v2, v0, Lz0/z;->o:Lb0/c;

    invoke-virtual {v13, v2}, LH0/f;->e(Lb0/c;)V

    .line 115
    iget-wide v6, v0, Lz0/z;->h:J

    invoke-static {v6, v7}, LL0/m;->b(J)J

    move-result-wide v8

    const-wide v10, 0x100000000L

    invoke-static {v8, v9, v10, v11}, LL0/n;->a(JJ)Z

    move-result v2

    const/4 v8, 0x0

    if-eqz v2, :cond_23

    invoke-static {v6, v7}, LL0/m;->c(J)F

    move-result v2

    cmpg-float v2, v2, v8

    if-nez v2, :cond_21

    goto :goto_13

    .line 116
    :cond_21
    invoke-virtual {v13}, Landroid/graphics/Paint;->getTextSize()F

    move-result v2

    invoke-virtual {v13}, Landroid/graphics/Paint;->getTextScaleX()F

    move-result v9

    mul-float/2addr v9, v2

    .line 117
    invoke-interface {v3, v6, v7}, LL0/b;->I(J)F

    move-result v2

    cmpg-float v3, v9, v8

    if-nez v3, :cond_22

    goto :goto_14

    :cond_22
    div-float/2addr v2, v9

    .line 118
    invoke-virtual {v13, v2}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    goto :goto_14

    .line 119
    :cond_23
    :goto_13
    invoke-static {v6, v7}, LL0/m;->b(J)J

    move-result-wide v2

    const-wide v9, 0x200000000L

    invoke-static {v2, v3, v9, v10}, LL0/n;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_24

    .line 120
    invoke-static {v6, v7}, LL0/m;->c(J)F

    move-result v2

    invoke-virtual {v13, v2}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    :cond_24
    :goto_14
    if-nez v5, :cond_26

    .line 121
    invoke-static {v6, v7}, LL0/m;->b(J)J

    move-result-wide v2

    const-wide v9, 0x100000000L

    invoke-static {v2, v3, v9, v10}, LL0/n;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_26

    invoke-static {v6, v7}, LL0/m;->c(J)F

    move-result v2

    cmpg-float v2, v2, v8

    if-nez v2, :cond_25

    goto :goto_15

    :cond_25
    const/4 v2, 0x1

    goto :goto_16

    :cond_26
    :goto_15
    const/4 v2, 0x0

    .line 122
    :goto_16
    sget-wide v9, LZ/t;->g:J

    .line 123
    iget-wide v13, v0, Lz0/z;->l:J

    invoke-static {v13, v14, v9, v10}, LZ/t;->c(JJ)Z

    move-result v3

    move-wide/from16 p4, v9

    if-nez v3, :cond_27

    .line 124
    sget-wide v8, LZ/t;->f:J

    .line 125
    invoke-static {v13, v14, v8, v9}, LZ/t;->c(JJ)Z

    move-result v3

    if-nez v3, :cond_27

    const/4 v3, 0x1

    goto :goto_17

    :cond_27
    const/4 v3, 0x0

    .line 126
    :goto_17
    iget-object v0, v0, Lz0/z;->i:LK0/a;

    if-eqz v0, :cond_29

    .line 127
    iget v5, v0, LK0/a;->a:F

    const/4 v8, 0x0

    invoke-static {v5, v8}, Ljava/lang/Float;->compare(FF)I

    move-result v5

    if-nez v5, :cond_28

    goto :goto_18

    :cond_28
    const/4 v5, 0x1

    goto :goto_19

    :cond_29
    :goto_18
    const/4 v5, 0x0

    :goto_19
    if-nez v2, :cond_2a

    if-nez v3, :cond_2a

    if-nez v5, :cond_2a

    const/4 v0, 0x0

    goto :goto_1e

    :cond_2a
    if-eqz v2, :cond_2b

    :goto_1a
    move-wide/from16 v26, v6

    goto :goto_1b

    .line 128
    :cond_2b
    sget-wide v6, LL0/m;->c:J

    goto :goto_1a

    :goto_1b
    if-eqz v3, :cond_2c

    move-wide/from16 v31, v13

    goto :goto_1c

    :cond_2c
    move-wide/from16 v31, p4

    :goto_1c
    if-eqz v5, :cond_2d

    move-object/from16 v28, v0

    goto :goto_1d

    :cond_2d
    const/16 v28, 0x0

    .line 129
    :goto_1d
    new-instance v0, Lz0/z;

    move-object/from16 v16, v0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v17, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const v35, 0xf67f

    invoke-direct/range {v16 .. v35}, Lz0/z;-><init>(JJLE0/l;LE0/j;LE0/k;LE0/r;Ljava/lang/String;JLK0/a;LK0/l;LG0/b;JLK0/h;LZ/N;I)V

    :goto_1e
    if-eqz v0, :cond_30

    .line 130
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x1

    add-int/2addr v2, v3

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v5, 0x0

    :goto_1f
    if-ge v5, v2, :cond_2f

    if-nez v5, :cond_2e

    .line 131
    new-instance v6, Lz0/d;

    .line 132
    iget-object v7, v1, LH0/d;->a:Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    const/4 v9, 0x0

    .line 133
    invoke-direct {v6, v9, v7, v0}, Lz0/d;-><init>(IILjava/lang/Object;)V

    const/4 v7, 0x1

    goto :goto_20

    .line 134
    :cond_2e
    iget-object v6, v1, LH0/d;->c:Ljava/util/List;

    const/4 v7, 0x1

    add-int/lit8 v9, v5, -0x1

    invoke-interface {v6, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lz0/d;

    .line 135
    :goto_20
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/2addr v5, v7

    goto :goto_1f

    :cond_2f
    move-object v12, v3

    .line 136
    :cond_30
    iget-object v0, v1, LH0/d;->a:Ljava/lang/String;

    .line 137
    iget-object v2, v1, LH0/d;->g:LH0/f;

    invoke-virtual {v2}, Landroid/graphics/Paint;->getTextSize()F

    move-result v2

    .line 138
    iget-object v3, v1, LH0/d;->b:Lz0/G;

    .line 139
    iget-object v5, v1, LH0/d;->d:Ljava/util/List;

    .line 140
    iget-object v6, v1, LH0/d;->f:LL0/b;

    .line 141
    iget-boolean v7, v1, LH0/d;->k:Z

    .line 142
    sget-object v9, LH0/b;->a:LH0/a;

    .line 143
    const-class v9, Lc1/v;

    if-eqz v7, :cond_43

    invoke-static {}, Lc1/i;->c()Z

    move-result v7

    if-eqz v7, :cond_43

    .line 144
    iget-object v7, v3, Lz0/G;->c:Lz0/u;

    if-eqz v7, :cond_31

    .line 145
    iget-object v7, v7, Lz0/u;->a:Lz0/t;

    .line 146
    :cond_31
    invoke-static {}, Lc1/i;->a()Lc1/i;

    move-result-object v7

    .line 147
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v10

    .line 148
    invoke-virtual {v7}, Lc1/i;->b()I

    move-result v11

    const/4 v13, 0x1

    if-ne v11, v13, :cond_32

    const/4 v11, 0x1

    goto :goto_21

    :cond_32
    const/4 v11, 0x0

    .line 149
    :goto_21
    const-string v13, "Not initialized yet"

    if-eqz v11, :cond_42

    .line 150
    const-string v11, "end cannot be negative"

    if-ltz v10, :cond_41

    if-ltz v10, :cond_33

    const/4 v11, 0x1

    goto :goto_22

    :cond_33
    const/4 v11, 0x0

    .line 151
    :goto_22
    const-string v13, "start should be <= than end"

    if-eqz v11, :cond_40

    .line 152
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v11

    if-ltz v11, :cond_34

    const/4 v11, 0x1

    goto :goto_23

    :cond_34
    const/4 v11, 0x0

    :goto_23
    const-string v13, "start should be < than charSequence length"

    if-eqz v11, :cond_3f

    .line 153
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v11

    if-gt v10, v11, :cond_35

    const/4 v11, 0x1

    goto :goto_24

    :cond_35
    const/4 v11, 0x0

    :goto_24
    const-string v13, "end should be < than charSequence length"

    if-eqz v11, :cond_3e

    .line 154
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v11

    if-eqz v11, :cond_3d

    if-nez v10, :cond_36

    goto/16 :goto_27

    .line 155
    :cond_36
    iget-object v7, v7, Lc1/i;->e:Lc1/f;

    .line 156
    iget-object v7, v7, Lc1/f;->b:LF0/n;

    .line 157
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 158
    instance-of v11, v0, Landroid/text/Spannable;

    if-eqz v11, :cond_37

    .line 159
    new-instance v11, Lc1/x;

    move-object v13, v0

    check-cast v13, Landroid/text/Spannable;

    invoke-direct {v11, v13}, Lc1/x;-><init>(Landroid/text/Spannable;)V

    goto :goto_25

    .line 160
    :cond_37
    instance-of v11, v0, Landroid/text/Spanned;

    if-eqz v11, :cond_38

    .line 161
    move-object v11, v0

    check-cast v11, Landroid/text/Spanned;

    const/4 v13, 0x1

    add-int/lit8 v14, v10, 0x1

    const/4 v13, -0x1

    invoke-interface {v11, v13, v14, v9}, Landroid/text/Spanned;->nextSpanTransition(IILjava/lang/Class;)I

    move-result v11

    if-gt v11, v10, :cond_38

    .line 162
    new-instance v11, Lc1/x;

    .line 163
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    const/4 v13, 0x0

    .line 164
    iput-boolean v13, v11, Lc1/x;->a:Z

    .line 165
    new-instance v13, Landroid/text/SpannableString;

    invoke-direct {v13, v0}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    iput-object v13, v11, Lc1/x;->b:Landroid/text/Spannable;

    goto :goto_25

    :cond_38
    const/4 v11, 0x0

    :goto_25
    if-eqz v11, :cond_3a

    .line 166
    iget-object v13, v11, Lc1/x;->b:Landroid/text/Spannable;

    const/4 v14, 0x0

    invoke-interface {v13, v14, v10, v9}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v13

    .line 167
    check-cast v13, [Lc1/v;

    if-eqz v13, :cond_3a

    .line 168
    array-length v14, v13

    if-lez v14, :cond_3a

    .line 169
    array-length v14, v13

    const/4 v8, 0x0

    const/4 v15, 0x0

    :goto_26
    if-ge v15, v14, :cond_3b

    move/from16 v16, v14

    .line 170
    aget-object v14, v13, v15

    move-object/from16 p3, v13

    .line 171
    iget-object v13, v11, Lc1/x;->b:Landroid/text/Spannable;

    invoke-interface {v13, v14}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v13

    .line 172
    iget-object v1, v11, Lc1/x;->b:Landroid/text/Spannable;

    invoke-interface {v1, v14}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v1

    if-eq v13, v10, :cond_39

    .line 173
    invoke-virtual {v11, v14}, Lc1/x;->removeSpan(Ljava/lang/Object;)V

    .line 174
    :cond_39
    invoke-static {v13, v8}, Ljava/lang/Math;->min(II)I

    move-result v8

    .line 175
    invoke-static {v1, v10}, Ljava/lang/Math;->max(II)I

    move-result v10

    const/4 v1, 0x1

    add-int/2addr v15, v1

    move-object/from16 v1, p0

    move-object/from16 v13, p3

    move/from16 v14, v16

    goto :goto_26

    :cond_3a
    const/4 v8, 0x0

    :cond_3b
    if-eq v8, v10, :cond_3d

    .line 176
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-lt v8, v1, :cond_3c

    goto :goto_27

    .line 177
    :cond_3c
    new-instance v1, Ly/s;

    iget-object v13, v7, LF0/n;->b:Ljava/lang/Object;

    check-cast v13, LE0/a;

    const/16 v14, 0x9

    invoke-direct {v1, v11, v14, v13}, Ly/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    const v20, 0x7fffffff

    const/16 v21, 0x0

    move-object/from16 v16, v7

    move-object/from16 v17, v0

    move/from16 v18, v8

    move/from16 v19, v10

    move-object/from16 v22, v1

    invoke-virtual/range {v16 .. v22}, LF0/n;->u(Ljava/lang/CharSequence;IIIZLc1/o;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc1/x;

    if-eqz v1, :cond_3d

    .line 178
    iget-object v1, v1, Lc1/x;->b:Landroid/text/Spannable;

    goto :goto_28

    :cond_3d
    :goto_27
    move-object v1, v0

    .line 179
    :goto_28
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    goto :goto_29

    .line 180
    :cond_3e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 181
    :cond_3f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 182
    :cond_40
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v13}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 183
    :cond_41
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v11}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 184
    :cond_42
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v13}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_43
    move-object v1, v0

    .line 185
    :goto_29
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_45

    .line 186
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_45

    .line 187
    iget-object v7, v3, Lz0/G;->b:Lz0/r;

    .line 188
    iget-object v7, v7, Lz0/r;->d:LK0/m;

    .line 189
    sget-object v8, LK0/m;->c:LK0/m;

    .line 190
    invoke-static {v7, v8}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_45

    .line 191
    iget-object v7, v3, Lz0/G;->b:Lz0/r;

    iget-wide v7, v7, Lz0/r;->c:J

    .line 192
    invoke-static {v7, v8}, LF1/a;->Q(J)Z

    move-result v7

    if-eqz v7, :cond_45

    :cond_44
    move-object/from16 v2, p0

    goto/16 :goto_59

    .line 193
    :cond_45
    instance-of v7, v1, Landroid/text/Spannable;

    if-eqz v7, :cond_46

    .line 194
    check-cast v1, Landroid/text/Spannable;

    goto :goto_2a

    .line 195
    :cond_46
    new-instance v7, Landroid/text/SpannableString;

    invoke-direct {v7, v1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    move-object v1, v7

    .line 196
    :goto_2a
    iget-object v7, v3, Lz0/G;->a:Lz0/z;

    .line 197
    iget-object v7, v7, Lz0/z;->m:LK0/h;

    .line 198
    sget-object v8, LK0/h;->c:LK0/h;

    invoke-static {v7, v8}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_47

    .line 199
    sget-object v7, LH0/b;->a:LH0/a;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v8, 0x0

    const/16 v10, 0x21

    .line 200
    invoke-interface {v1, v7, v8, v0, v10}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 201
    :cond_47
    iget-object v0, v3, Lz0/G;->b:Lz0/r;

    iget-object v7, v0, Lz0/r;->f:LK0/e;

    if-nez v7, :cond_48

    .line 202
    sget-object v7, LK0/e;->c:LK0/e;

    .line 203
    :cond_48
    iget-wide v10, v0, Lz0/r;->c:J

    .line 204
    invoke-static {v10, v11}, LL0/m;->b(J)J

    move-result-wide v13

    move-object/from16 p3, v9

    const-wide v8, 0x100000000L

    .line 205
    invoke-static {v13, v14, v8, v9}, LL0/n;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_4a

    .line 206
    invoke-interface {v6}, LL0/b;->q()F

    move-result v0

    float-to-double v8, v0

    const-wide v13, 0x3ff0cccccccccccdL    # 1.05

    cmpl-double v0, v8, v13

    if-lez v0, :cond_49

    .line 207
    invoke-interface {v6, v2}, LL0/b;->U(F)J

    move-result-wide v8

    .line 208
    invoke-static {v10, v11}, LL0/m;->c(J)F

    move-result v0

    invoke-static {v8, v9}, LL0/m;->c(J)F

    move-result v8

    div-float/2addr v0, v8

    :goto_2b
    mul-float/2addr v0, v2

    :goto_2c
    move/from16 v17, v0

    goto :goto_2d

    .line 209
    :cond_49
    invoke-interface {v6, v10, v11}, LL0/b;->I(J)F

    move-result v0

    goto :goto_2c

    :cond_4a
    const-wide v8, 0x200000000L

    .line 210
    invoke-static {v13, v14, v8, v9}, LL0/n;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_4b

    invoke-static {v10, v11}, LL0/m;->c(J)F

    move-result v0

    goto :goto_2b

    :cond_4b
    const/high16 v0, 0x7fc00000    # Float.NaN

    goto :goto_2c

    .line 211
    :goto_2d
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-nez v0, :cond_51

    .line 212
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_4c

    goto :goto_2e

    .line 213
    :cond_4c
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-eqz v0, :cond_50

    .line 214
    invoke-static {v1}, LL1/g;->r0(Ljava/lang/CharSequence;)I

    move-result v0

    invoke-interface {v1, v0}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    const/16 v8, 0xa

    if-ne v0, v8, :cond_4d

    .line 215
    :goto_2e
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const/4 v8, 0x1

    add-int/2addr v0, v8

    :goto_2f
    move/from16 v18, v0

    goto :goto_30

    :cond_4d
    const/4 v8, 0x1

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    goto :goto_2f

    .line 216
    :goto_30
    new-instance v0, LC0/g;

    .line 217
    iget v9, v7, LK0/e;->b:I

    and-int/lit8 v10, v9, 0x1

    if-lez v10, :cond_4e

    const/16 v19, 0x1

    goto :goto_31

    :cond_4e
    const/16 v19, 0x0

    :goto_31
    and-int/lit8 v8, v9, 0x10

    if-lez v8, :cond_4f

    const/16 v20, 0x1

    goto :goto_32

    :cond_4f
    const/16 v20, 0x0

    .line 218
    :goto_32
    iget v7, v7, LK0/e;->a:F

    move-object/from16 v16, v0

    move/from16 v21, v7

    invoke-direct/range {v16 .. v21}, LC0/g;-><init>(FIZZF)V

    .line 219
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v7

    const/4 v8, 0x0

    const/16 v9, 0x21

    .line 220
    invoke-interface {v1, v0, v8, v7, v9}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_33

    .line 221
    :cond_50
    new-instance v0, Ljava/util/NoSuchElementException;

    const-string v1, "Char sequence is empty."

    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 222
    :cond_51
    :goto_33
    iget-object v0, v3, Lz0/G;->b:Lz0/r;

    iget-object v0, v0, Lz0/r;->d:LK0/m;

    if-eqz v0, :cond_58

    const/4 v7, 0x0

    .line 223
    invoke-static {v7}, LF1/a;->O(I)J

    move-result-wide v8

    iget-wide v10, v0, LK0/m;->a:J

    invoke-static {v10, v11, v8, v9}, LL0/m;->a(JJ)Z

    move-result v8

    iget-wide v13, v0, LK0/m;->b:J

    if-eqz v8, :cond_52

    invoke-static {v7}, LF1/a;->O(I)J

    move-result-wide v8

    invoke-static {v13, v14, v8, v9}, LL0/m;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_58

    .line 224
    :cond_52
    invoke-static {v10, v11}, LF1/a;->Q(J)Z

    move-result v0

    if-nez v0, :cond_58

    invoke-static {v13, v14}, LF1/a;->Q(J)Z

    move-result v0

    if-eqz v0, :cond_53

    goto/16 :goto_36

    .line 225
    :cond_53
    invoke-static {v10, v11}, LL0/m;->b(J)J

    move-result-wide v7

    move-object/from16 p4, v4

    move-object v0, v5

    const-wide v4, 0x100000000L

    .line 226
    invoke-static {v7, v8, v4, v5}, LL0/n;->a(JJ)Z

    move-result v9

    if-eqz v9, :cond_54

    invoke-interface {v6, v10, v11}, LL0/b;->I(J)F

    move-result v8

    const-wide v4, 0x200000000L

    goto :goto_34

    :cond_54
    const-wide v4, 0x200000000L

    .line 227
    invoke-static {v7, v8, v4, v5}, LL0/n;->a(JJ)Z

    move-result v7

    if-eqz v7, :cond_55

    invoke-static {v10, v11}, LL0/m;->c(J)F

    move-result v7

    mul-float v8, v7, v2

    goto :goto_34

    :cond_55
    const/4 v8, 0x0

    .line 228
    :goto_34
    invoke-static {v13, v14}, LL0/m;->b(J)J

    move-result-wide v9

    const-wide v4, 0x100000000L

    .line 229
    invoke-static {v9, v10, v4, v5}, LL0/n;->a(JJ)Z

    move-result v7

    if-eqz v7, :cond_56

    invoke-interface {v6, v13, v14}, LL0/b;->I(J)F

    move-result v2

    goto :goto_35

    :cond_56
    const-wide v4, 0x200000000L

    .line 230
    invoke-static {v9, v10, v4, v5}, LL0/n;->a(JJ)Z

    move-result v7

    if-eqz v7, :cond_57

    invoke-static {v13, v14}, LL0/m;->c(J)F

    move-result v4

    mul-float/2addr v2, v4

    goto :goto_35

    :cond_57
    const/4 v2, 0x0

    .line 231
    :goto_35
    new-instance v4, Landroid/text/style/LeadingMarginSpan$Standard;

    float-to-double v7, v8

    .line 232
    invoke-static {v7, v8}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v7

    double-to-float v5, v7

    float-to-int v5, v5

    float-to-double v7, v2

    .line 233
    invoke-static {v7, v8}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v7

    double-to-float v2, v7

    float-to-int v2, v2

    .line 234
    invoke-direct {v4, v5, v2}, Landroid/text/style/LeadingMarginSpan$Standard;-><init>(II)V

    .line 235
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    const/4 v5, 0x0

    const/16 v7, 0x21

    .line 236
    invoke-interface {v1, v4, v5, v2, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_37

    :cond_58
    :goto_36
    move-object/from16 p4, v4

    move-object v0, v5

    .line 237
    :goto_37
    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 238
    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_38
    if-ge v5, v4, :cond_5d

    .line 239
    invoke-interface {v12, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    .line 240
    move-object v8, v7

    check-cast v8, Lz0/d;

    .line 241
    iget-object v8, v8, Lz0/d;->a:Ljava/lang/Object;

    .line 242
    move-object v9, v8

    check-cast v9, Lz0/z;

    .line 243
    iget-object v10, v9, Lz0/z;->f:LE0/r;

    if-nez v10, :cond_5a

    .line 244
    iget-object v10, v9, Lz0/z;->d:LE0/j;

    if-nez v10, :cond_5a

    iget-object v9, v9, Lz0/z;->c:LE0/l;

    if-eqz v9, :cond_59

    goto :goto_39

    :cond_59
    const/4 v9, 0x0

    goto :goto_3a

    :cond_5a
    :goto_39
    const/4 v9, 0x1

    :goto_3a
    if-nez v9, :cond_5c

    .line 245
    check-cast v8, Lz0/z;

    .line 246
    iget-object v8, v8, Lz0/z;->e:LE0/k;

    if-eqz v8, :cond_5b

    goto :goto_3c

    :cond_5b
    :goto_3b
    const/4 v7, 0x1

    goto :goto_3d

    .line 247
    :cond_5c
    :goto_3c
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3b

    :goto_3d
    add-int/2addr v5, v7

    goto :goto_38

    .line 248
    :cond_5d
    iget-object v3, v3, Lz0/G;->a:Lz0/z;

    .line 249
    iget-object v4, v3, Lz0/z;->f:LE0/r;

    if-nez v4, :cond_5f

    .line 250
    iget-object v5, v3, Lz0/z;->d:LE0/j;

    if-nez v5, :cond_5f

    iget-object v5, v3, Lz0/z;->c:LE0/l;

    if-eqz v5, :cond_5e

    goto :goto_3e

    :cond_5e
    const/4 v5, 0x0

    goto :goto_3f

    :cond_5f
    :goto_3e
    const/4 v5, 0x1

    :goto_3f
    if-nez v5, :cond_61

    .line 251
    iget-object v5, v3, Lz0/z;->e:LE0/k;

    if-eqz v5, :cond_60

    goto :goto_40

    :cond_60
    const/4 v5, 0x0

    goto :goto_41

    .line 252
    :cond_61
    :goto_40
    new-instance v5, Lz0/z;

    move-object/from16 v16, v5

    iget-object v7, v3, Lz0/z;->c:LE0/l;

    move-object/from16 v21, v7

    iget-object v7, v3, Lz0/z;->d:LE0/j;

    move-object/from16 v22, v7

    iget-object v3, v3, Lz0/z;->e:LE0/k;

    move-object/from16 v23, v3

    const/16 v34, 0x0

    const v35, 0xffc3

    const-wide/16 v17, 0x0

    const-wide/16 v19, 0x0

    const/16 v25, 0x0

    const-wide/16 v26, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const-wide/16 v31, 0x0

    const/16 v33, 0x0

    move-object/from16 v24, v4

    invoke-direct/range {v16 .. v35}, Lz0/z;-><init>(JJLE0/l;LE0/j;LE0/k;LE0/r;Ljava/lang/String;JLK0/a;LK0/l;LG0/b;JLK0/h;LZ/N;I)V

    .line 253
    :goto_41
    new-instance v3, LA/J;

    move-object/from16 v4, p4

    const/4 v7, 0x1

    invoke-direct {v3, v1, v7, v4}, LA/J;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 254
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v4

    if-gt v4, v7, :cond_63

    .line 255
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_6c

    const/4 v4, 0x0

    .line 256
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lz0/d;

    .line 257
    iget-object v7, v7, Lz0/d;->a:Ljava/lang/Object;

    .line 258
    check-cast v7, Lz0/z;

    if-nez v5, :cond_62

    goto :goto_42

    .line 259
    :cond_62
    invoke-virtual {v5, v7}, Lz0/z;->c(Lz0/z;)Lz0/z;

    move-result-object v7

    .line 260
    :goto_42
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lz0/d;

    .line 261
    iget v5, v5, Lz0/d;->b:I

    .line 262
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 263
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lz0/d;

    .line 264
    iget v2, v2, Lz0/d;->c:I

    .line 265
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 266
    invoke-virtual {v3, v7, v5, v2}, LA/J;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_4a

    .line 267
    :cond_63
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v7, 0x2

    mul-int/lit8 v9, v4, 0x2

    .line 268
    new-array v7, v9, [Ljava/lang/Integer;

    const/4 v8, 0x0

    :goto_43
    if-ge v8, v9, :cond_64

    const/4 v10, 0x0

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    aput-object v11, v7, v8

    const/4 v10, 0x1

    add-int/2addr v8, v10

    goto :goto_43

    .line 269
    :cond_64
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v8

    const/4 v10, 0x0

    :goto_44
    if-ge v10, v8, :cond_65

    .line 270
    invoke-virtual {v2, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    .line 271
    check-cast v11, Lz0/d;

    .line 272
    iget v13, v11, Lz0/d;->b:I

    .line 273
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    aput-object v13, v7, v10

    add-int v13, v10, v4

    .line 274
    iget v11, v11, Lz0/d;->c:I

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    aput-object v11, v7, v13

    const/4 v11, 0x1

    add-int/2addr v10, v11

    goto :goto_44

    :cond_65
    const/4 v11, 0x1

    .line 275
    move-object v4, v7

    check-cast v4, [Ljava/lang/Comparable;

    .line 276
    array-length v8, v4

    if-le v8, v11, :cond_66

    invoke-static {v4}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    :cond_66
    if-eqz v9, :cond_87

    const/4 v4, 0x0

    .line 277
    aget-object v8, v7, v4

    .line 278
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v4

    const/4 v8, 0x0

    :goto_45
    if-ge v8, v9, :cond_6c

    .line 279
    aget-object v10, v7, v8

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v11

    if-ne v11, v4, :cond_67

    move-object/from16 p4, v2

    move-object/from16 p5, v5

    move-object/from16 v16, v7

    const/4 v2, 0x1

    goto :goto_49

    .line 280
    :cond_67
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v13

    move-object v15, v5

    const/4 v14, 0x0

    :goto_46
    if-ge v14, v13, :cond_6a

    .line 281
    invoke-virtual {v2, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v16

    move-object/from16 p4, v2

    .line 282
    move-object/from16 v2, v16

    check-cast v2, Lz0/d;

    move-object/from16 p5, v5

    .line 283
    iget v5, v2, Lz0/d;->b:I

    move-object/from16 v16, v7

    .line 284
    iget v7, v2, Lz0/d;->c:I

    if-eq v5, v7, :cond_69

    .line 285
    invoke-static {v4, v11, v5, v7}, Lz0/g;->c(IIII)Z

    move-result v5

    if-eqz v5, :cond_69

    .line 286
    iget-object v2, v2, Lz0/d;->a:Ljava/lang/Object;

    check-cast v2, Lz0/z;

    if-nez v15, :cond_68

    :goto_47
    move-object v15, v2

    goto :goto_48

    .line 287
    :cond_68
    invoke-virtual {v15, v2}, Lz0/z;->c(Lz0/z;)Lz0/z;

    move-result-object v2

    goto :goto_47

    :cond_69
    :goto_48
    const/4 v2, 0x1

    add-int/2addr v14, v2

    move-object/from16 v2, p4

    move-object/from16 v5, p5

    move-object/from16 v7, v16

    goto :goto_46

    :cond_6a
    move-object/from16 p4, v2

    move-object/from16 p5, v5

    move-object/from16 v16, v7

    const/4 v2, 0x1

    if-eqz v15, :cond_6b

    .line 288
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v15, v4, v10}, LA/J;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6b
    move v4, v11

    :goto_49
    add-int/2addr v8, v2

    move-object/from16 v2, p4

    move-object/from16 v5, p5

    move-object/from16 v7, v16

    goto :goto_45

    .line 289
    :cond_6c
    :goto_4a
    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x0

    const/4 v9, 0x0

    :goto_4b
    if-ge v9, v2, :cond_7e

    .line 290
    invoke-interface {v12, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lz0/d;

    .line 291
    iget v5, v4, Lz0/d;->b:I

    if-ltz v5, :cond_6d

    .line 292
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v7

    if-ge v5, v7, :cond_6d

    iget v7, v4, Lz0/d;->c:I

    if-le v7, v5, :cond_6d

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v5

    if-le v7, v5, :cond_6e

    :cond_6d
    const/4 v15, 0x0

    goto/16 :goto_53

    .line 293
    :cond_6e
    iget-object v5, v4, Lz0/d;->a:Ljava/lang/Object;

    check-cast v5, Lz0/z;

    .line 294
    iget-object v7, v5, Lz0/z;->i:LK0/a;

    .line 295
    iget v8, v4, Lz0/d;->b:I

    iget v4, v4, Lz0/d;->c:I

    if-eqz v7, :cond_6f

    .line 296
    new-instance v10, LC0/a;

    iget v7, v7, LK0/a;->a:F

    const/4 v11, 0x0

    invoke-direct {v10, v7, v11}, LC0/a;-><init>(FI)V

    const/16 v7, 0x21

    .line 297
    invoke-interface {v1, v10, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 298
    :cond_6f
    iget-object v7, v5, Lz0/z;->a:LK0/k;

    invoke-interface {v7}, LK0/k;->b()J

    move-result-wide v10

    .line 299
    invoke-static {v1, v10, v11, v8, v4}, LF1/a;->b0(Landroid/text/Spannable;JII)V

    .line 300
    invoke-interface {v7}, LK0/k;->c()LZ/J;

    move-result-object v10

    .line 301
    invoke-interface {v7}, LK0/k;->a()F

    move-result v7

    if-eqz v10, :cond_71

    .line 302
    instance-of v11, v10, LZ/Q;

    if-eqz v11, :cond_70

    .line 303
    check-cast v10, LZ/Q;

    iget-wide v10, v10, LZ/Q;->e:J

    invoke-static {v1, v10, v11, v8, v4}, LF1/a;->b0(Landroid/text/Spannable;JII)V

    goto :goto_4c

    .line 304
    :cond_70
    new-instance v11, LJ0/b;

    check-cast v10, LZ/M;

    invoke-direct {v11, v10, v7}, LJ0/b;-><init>(LZ/M;F)V

    const/16 v7, 0x21

    .line 305
    invoke-interface {v1, v11, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 306
    :cond_71
    :goto_4c
    iget-object v7, v5, Lz0/z;->m:LK0/h;

    if-eqz v7, :cond_74

    .line 307
    new-instance v10, LC0/j;

    .line 308
    iget v7, v7, LK0/h;->a:I

    const/4 v11, 0x1

    or-int/lit8 v13, v7, 0x1

    if-ne v13, v7, :cond_72

    const/4 v11, 0x1

    :goto_4d
    const/4 v13, 0x2

    goto :goto_4e

    :cond_72
    const/4 v11, 0x0

    goto :goto_4d

    :goto_4e
    or-int/lit8 v14, v7, 0x2

    if-ne v14, v7, :cond_73

    const/4 v7, 0x1

    goto :goto_4f

    :cond_73
    const/4 v7, 0x0

    .line 309
    :goto_4f
    invoke-direct {v10, v11, v7}, LC0/j;-><init>(ZZ)V

    const/16 v7, 0x21

    .line 310
    invoke-interface {v1, v10, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_50

    :cond_74
    const/4 v13, 0x2

    .line 311
    :goto_50
    iget-wide v10, v5, Lz0/z;->b:J

    move-object/from16 v16, v1

    move-wide/from16 v17, v10

    move-object/from16 v19, v6

    move/from16 v20, v8

    move/from16 v21, v4

    invoke-static/range {v16 .. v21}, LF1/a;->c0(Landroid/text/Spannable;JLL0/b;II)V

    .line 312
    iget-object v7, v5, Lz0/z;->g:Ljava/lang/String;

    if-eqz v7, :cond_75

    .line 313
    new-instance v10, LC0/b;

    const/4 v11, 0x0

    invoke-direct {v10, v11, v7}, LC0/b;-><init>(ILjava/lang/Object;)V

    const/16 v7, 0x21

    .line 314
    invoke-interface {v1, v10, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_51

    :cond_75
    const/16 v7, 0x21

    .line 315
    :goto_51
    iget-object v10, v5, Lz0/z;->j:LK0/l;

    if-eqz v10, :cond_76

    .line 316
    new-instance v11, Landroid/text/style/ScaleXSpan;

    iget v14, v10, LK0/l;->a:F

    invoke-direct {v11, v14}, Landroid/text/style/ScaleXSpan;-><init>(F)V

    .line 317
    invoke-interface {v1, v11, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 318
    new-instance v11, LC0/a;

    iget v10, v10, LK0/l;->b:F

    const/4 v14, 0x1

    invoke-direct {v11, v10, v14}, LC0/a;-><init>(FI)V

    .line 319
    invoke-interface {v1, v11, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 320
    :cond_76
    iget-object v10, v5, Lz0/z;->k:LG0/b;

    if-eqz v10, :cond_77

    .line 321
    sget-object v11, LI0/a;->a:LI0/a;

    invoke-virtual {v11, v10}, LI0/a;->a(LG0/b;)Ljava/lang/Object;

    move-result-object v10

    .line 322
    invoke-interface {v1, v10, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 323
    :cond_77
    iget-wide v10, v5, Lz0/z;->l:J

    const-wide/16 v14, 0x10

    cmp-long v7, v10, v14

    if-eqz v7, :cond_78

    .line 324
    new-instance v7, Landroid/text/style/BackgroundColorSpan;

    invoke-static {v10, v11}, LZ/J;->B(J)I

    move-result v10

    invoke-direct {v7, v10}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    const/16 v10, 0x21

    .line 325
    invoke-interface {v1, v7, v8, v4, v10}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 326
    :cond_78
    iget-object v7, v5, Lz0/z;->n:LZ/N;

    if-eqz v7, :cond_7a

    .line 327
    new-instance v10, LC0/i;

    .line 328
    iget-wide v14, v7, LZ/N;->a:J

    invoke-static {v14, v15}, LZ/J;->B(J)I

    move-result v11

    .line 329
    iget-wide v14, v7, LZ/N;->b:J

    invoke-static {v14, v15}, LY/c;->d(J)F

    move-result v13

    .line 330
    invoke-static {v14, v15}, LY/c;->e(J)F

    move-result v14

    .line 331
    iget v7, v7, LZ/N;->c:F

    const/4 v15, 0x0

    cmpg-float v16, v7, v15

    if-nez v16, :cond_79

    const/4 v7, 0x1

    .line 332
    :cond_79
    invoke-direct {v10, v13, v14, v7, v11}, LC0/i;-><init>(FFFI)V

    const/16 v7, 0x21

    .line 333
    invoke-interface {v1, v10, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    goto :goto_52

    :cond_7a
    const/16 v7, 0x21

    const/4 v15, 0x0

    .line 334
    :goto_52
    iget-object v10, v5, Lz0/z;->o:Lb0/c;

    if-eqz v10, :cond_7b

    .line 335
    new-instance v11, LJ0/a;

    invoke-direct {v11, v10}, LJ0/a;-><init>(Lb0/c;)V

    .line 336
    invoke-interface {v1, v11, v8, v4, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 337
    :cond_7b
    iget-wide v7, v5, Lz0/z;->h:J

    .line 338
    invoke-static {v7, v8}, LL0/m;->b(J)J

    move-result-wide v7

    const-wide v10, 0x100000000L

    invoke-static {v7, v8, v10, v11}, LL0/n;->a(JJ)Z

    move-result v4

    if-nez v4, :cond_7c

    iget-wide v4, v5, Lz0/z;->h:J

    invoke-static {v4, v5}, LL0/m;->b(J)J

    move-result-wide v4

    const-wide v7, 0x200000000L

    invoke-static {v4, v5, v7, v8}, LL0/n;->a(JJ)Z

    move-result v4

    if-eqz v4, :cond_7d

    :cond_7c
    const/4 v3, 0x1

    :cond_7d
    :goto_53
    const/4 v4, 0x1

    add-int/2addr v9, v4

    goto/16 :goto_4b

    :cond_7e
    if-eqz v3, :cond_84

    .line 339
    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v2

    const/4 v9, 0x0

    :goto_54
    if-ge v9, v2, :cond_84

    .line 340
    invoke-interface {v12, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lz0/d;

    .line 341
    iget v4, v3, Lz0/d;->b:I

    .line 342
    iget-object v5, v3, Lz0/d;->a:Ljava/lang/Object;

    check-cast v5, Lz0/z;

    if-ltz v4, :cond_83

    .line 343
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v7

    if-ge v4, v7, :cond_83

    iget v3, v3, Lz0/d;->c:I

    if-le v3, v4, :cond_83

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v7

    if-le v3, v7, :cond_7f

    const/4 v3, 0x1

    const/16 v7, 0x21

    const-wide v13, 0x200000000L

    goto :goto_57

    .line 344
    :cond_7f
    iget-wide v7, v5, Lz0/z;->h:J

    .line 345
    invoke-static {v7, v8}, LL0/m;->b(J)J

    move-result-wide v10

    const-wide v13, 0x100000000L

    .line 346
    invoke-static {v10, v11, v13, v14}, LL0/n;->a(JJ)Z

    move-result v5

    if-eqz v5, :cond_80

    .line 347
    new-instance v5, LC0/f;

    invoke-interface {v6, v7, v8}, LL0/b;->I(J)F

    move-result v7

    invoke-direct {v5, v7}, LC0/f;-><init>(F)V

    const-wide v13, 0x200000000L

    goto :goto_55

    :cond_80
    const-wide v13, 0x200000000L

    .line 348
    invoke-static {v10, v11, v13, v14}, LL0/n;->a(JJ)Z

    move-result v5

    if-eqz v5, :cond_81

    .line 349
    new-instance v5, LC0/e;

    invoke-static {v7, v8}, LL0/m;->c(J)F

    move-result v7

    invoke-direct {v5, v7}, LC0/e;-><init>(F)V

    goto :goto_55

    :cond_81
    const/4 v5, 0x0

    :goto_55
    const/16 v7, 0x21

    if-eqz v5, :cond_82

    .line 350
    invoke-interface {v1, v5, v4, v3, v7}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    :cond_82
    :goto_56
    const/4 v3, 0x1

    goto :goto_57

    :cond_83
    const/16 v7, 0x21

    const-wide v13, 0x200000000L

    goto :goto_56

    :goto_57
    add-int/2addr v9, v3

    goto :goto_54

    .line 351
    :cond_84
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    if-lez v2, :cond_44

    const/4 v2, 0x0

    .line 352
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    .line 353
    check-cast v0, Lz0/d;

    .line 354
    iget-object v3, v0, Lz0/d;->a:Ljava/lang/Object;

    if-nez v3, :cond_86

    .line 355
    iget v3, v0, Lz0/d;->b:I

    iget v0, v0, Lz0/d;->c:I

    move-object/from16 v4, p3

    invoke-interface {v1, v3, v0, v4}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    .line 356
    array-length v3, v0

    move v10, v2

    :goto_58
    if-ge v10, v3, :cond_85

    aget-object v2, v0, v10

    check-cast v2, Lc1/v;

    .line 357
    invoke-interface {v1, v2}, Landroid/text/Spannable;->removeSpan(Ljava/lang/Object;)V

    const/4 v2, 0x1

    add-int/2addr v10, v2

    goto :goto_58

    .line 358
    :cond_85
    new-instance v0, LC0/h;

    const/4 v0, 0x0

    .line 359
    throw v0

    .line 360
    :cond_86
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    .line 361
    :goto_59
    iput-object v1, v2, LH0/d;->h:Ljava/lang/CharSequence;

    .line 362
    new-instance v0, LA0/u;

    iget-object v3, v2, LH0/d;->g:LH0/f;

    iget v4, v2, LH0/d;->l:I

    invoke-direct {v0, v1, v3, v4}, LA0/u;-><init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;I)V

    iput-object v0, v2, LH0/d;->i:LA0/u;

    return-void

    :cond_87
    move-object/from16 v2, p0

    .line 363
    new-instance v0, Ljava/util/NoSuchElementException;

    const-string v1, "Array is empty."

    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_88
    move-object v2, v1

    .line 364
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 365
    const-string v1, "Invalid TextDirection."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final a()F
    .locals 11

    .line 1
    iget-object v0, p0, LH0/d;->i:LA0/u;

    .line 2
    .line 3
    iget v1, v0, LA0/u;->e:F

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    iget v0, v0, LA0/u;->e:F

    .line 12
    .line 13
    goto/16 :goto_3

    .line 14
    .line 15
    :cond_0
    iget-object v1, v0, LA0/u;->b:Landroid/text/TextPaint;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/graphics/Paint;->getTextLocale()Ljava/util/Locale;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v2}, Ljava/text/BreakIterator;->getLineInstance(Ljava/util/Locale;)Ljava/text/BreakIterator;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    new-instance v3, LA0/p;

    .line 26
    .line 27
    iget-object v4, v0, LA0/u;->a:Ljava/lang/CharSequence;

    .line 28
    .line 29
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    invoke-direct {v3, v4, v5}, LA0/p;-><init>(Ljava/lang/CharSequence;I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v3}, Ljava/text/BreakIterator;->setText(Ljava/text/CharacterIterator;)V

    .line 37
    .line 38
    .line 39
    new-instance v3, Ljava/util/PriorityQueue;

    .line 40
    .line 41
    new-instance v5, LA0/v;

    .line 42
    .line 43
    const/4 v6, 0x0

    .line 44
    invoke-direct {v5, v6}, LA0/v;-><init>(I)V

    .line 45
    .line 46
    .line 47
    const/16 v6, 0xa

    .line 48
    .line 49
    invoke-direct {v3, v6, v5}, Ljava/util/PriorityQueue;-><init>(ILjava/util/Comparator;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/text/BreakIterator;->next()I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    const/4 v7, 0x0

    .line 57
    :goto_0
    const/4 v8, -0x1

    .line 58
    if-eq v5, v8, :cond_3

    .line 59
    .line 60
    invoke-virtual {v3}, Ljava/util/PriorityQueue;->size()I

    .line 61
    .line 62
    .line 63
    move-result v8

    .line 64
    if-ge v8, v6, :cond_1

    .line 65
    .line 66
    new-instance v8, Lr1/g;

    .line 67
    .line 68
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    invoke-direct {v8, v7, v9}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v3, v8}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    invoke-virtual {v3}, Ljava/util/PriorityQueue;->peek()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    check-cast v8, Lr1/g;

    .line 88
    .line 89
    if-eqz v8, :cond_2

    .line 90
    .line 91
    iget-object v9, v8, Lr1/g;->e:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v9, Ljava/lang/Number;

    .line 94
    .line 95
    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    .line 96
    .line 97
    .line 98
    move-result v9

    .line 99
    iget-object v8, v8, Lr1/g;->d:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v8, Ljava/lang/Number;

    .line 102
    .line 103
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 104
    .line 105
    .line 106
    move-result v8

    .line 107
    sub-int/2addr v9, v8

    .line 108
    sub-int v8, v5, v7

    .line 109
    .line 110
    if-ge v9, v8, :cond_2

    .line 111
    .line 112
    invoke-virtual {v3}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    new-instance v8, Lr1/g;

    .line 116
    .line 117
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object v7

    .line 121
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    invoke-direct {v8, v7, v9}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3, v8}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    :cond_2
    :goto_1
    invoke-virtual {v2}, Ljava/text/BreakIterator;->next()I

    .line 132
    .line 133
    .line 134
    move-result v7

    .line 135
    move v10, v7

    .line 136
    move v7, v5

    .line 137
    move v5, v10

    .line 138
    goto :goto_0

    .line 139
    :cond_3
    invoke-virtual {v3}, Ljava/util/PriorityQueue;->iterator()Ljava/util/Iterator;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    const/4 v3, 0x0

    .line 144
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 145
    .line 146
    .line 147
    move-result v5

    .line 148
    if-eqz v5, :cond_4

    .line 149
    .line 150
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    check-cast v5, Lr1/g;

    .line 155
    .line 156
    iget-object v6, v5, Lr1/g;->d:Ljava/lang/Object;

    .line 157
    .line 158
    check-cast v6, Ljava/lang/Number;

    .line 159
    .line 160
    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    .line 161
    .line 162
    .line 163
    move-result v6

    .line 164
    iget-object v5, v5, Lr1/g;->e:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v5, Ljava/lang/Number;

    .line 167
    .line 168
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    invoke-static {v4, v6, v5, v1}, Landroid/text/Layout;->getDesiredWidth(Ljava/lang/CharSequence;IILandroid/text/TextPaint;)F

    .line 173
    .line 174
    .line 175
    move-result v5

    .line 176
    invoke-static {v3, v5}, Ljava/lang/Math;->max(FF)F

    .line 177
    .line 178
    .line 179
    move-result v3

    .line 180
    goto :goto_2

    .line 181
    :cond_4
    iput v3, v0, LA0/u;->e:F

    .line 182
    .line 183
    move v0, v3

    .line 184
    :goto_3
    return v0
.end method

.method public final b()Z
    .locals 3

    .line 1
    iget-object v0, p0, LH0/d;->j:LF0/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, LF0/n;->s()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    if-nez v0, :cond_3

    .line 13
    .line 14
    iget-boolean v0, p0, LH0/d;->k:Z

    .line 15
    .line 16
    if-nez v0, :cond_4

    .line 17
    .line 18
    iget-object v0, p0, LH0/d;->b:Lz0/G;

    .line 19
    .line 20
    iget-object v0, v0, Lz0/G;->c:Lz0/u;

    .line 21
    .line 22
    sget-object v0, LH0/j;->a:LA/Z;

    .line 23
    .line 24
    sget-object v0, LH0/j;->a:LA/Z;

    .line 25
    .line 26
    iget-object v2, v0, LA/Z;->e:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v2, LG/S0;

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-static {}, Lc1/i;->c()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    invoke-virtual {v0}, LA/Z;->r()LG/S0;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iput-object v2, v0, LA/Z;->e:Ljava/lang/Object;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    sget-object v2, LH0/k;->a:LH0/l;

    .line 47
    .line 48
    :goto_1
    invoke-interface {v2}, LG/S0;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Ljava/lang/Boolean;

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_4

    .line 59
    .line 60
    :cond_3
    const/4 v1, 0x1

    .line 61
    :cond_4
    return v1
.end method

.method public final c()F
    .locals 1

    .line 1
    iget-object v0, p0, LH0/d;->i:LA0/u;

    .line 2
    .line 3
    invoke-virtual {v0}, LA0/u;->b()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
