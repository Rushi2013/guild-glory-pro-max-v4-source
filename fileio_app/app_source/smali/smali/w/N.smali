.class public abstract Lw/N;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lw/K;

.field public static final b:Lk0/a;

.field public static final c:LD/N;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lw/K;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lw/K;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lw/N;->a:Lw/K;

    .line 8
    .line 9
    new-instance v0, Lk0/a;

    .line 10
    .line 11
    const/16 v1, 0x3f0

    .line 12
    .line 13
    invoke-direct {v0, v1}, Lk0/a;-><init>(I)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lw/N;->b:Lk0/a;

    .line 17
    .line 18
    new-instance v0, LD/N;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-direct {v0, v1, v1}, LD/N;-><init>(II)V

    .line 22
    .line 23
    .line 24
    sput-object v0, Lw/N;->c:LD/N;

    .line 25
    .line 26
    return-void
.end method

.method public static final a(Ljava/lang/String;LS/q;Lz0/G;Lkotlin/jvm/functions/Function1;IZIILA/Z;LG/p;II)V
    .locals 24

    move-object/from16 v9, p0

    move/from16 v8, p6

    move-object/from16 v7, p9

    move/from16 v6, p10

    move/from16 v5, p11

    const v0, -0x46bd8e2e

    .line 1
    invoke-virtual {v7, v0}, LG/p;->W(I)LG/p;

    and-int/lit8 v0, v6, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v7, v9}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v6

    goto :goto_1

    :cond_1
    move v0, v6

    :goto_1
    and-int/lit8 v1, v6, 0x30

    move-object/from16 v4, p1

    if-nez v1, :cond_3

    invoke-virtual {v7, v4}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v6, 0x180

    move-object/from16 v3, p2

    if-nez v1, :cond_5

    invoke-virtual {v7, v3}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit8 v1, v5, 0x8

    if-eqz v1, :cond_7

    or-int/lit16 v0, v0, 0xc00

    :cond_6
    move-object/from16 v2, p3

    goto :goto_5

    :cond_7
    and-int/lit16 v2, v6, 0xc00

    if-nez v2, :cond_6

    move-object/from16 v2, p3

    invoke-virtual {v7, v2}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_8

    const/16 v10, 0x800

    goto :goto_4

    :cond_8
    const/16 v10, 0x400

    :goto_4
    or-int/2addr v0, v10

    :goto_5
    and-int/lit8 v10, v5, 0x10

    if-eqz v10, :cond_a

    or-int/lit16 v0, v0, 0x6000

    :cond_9
    move/from16 v11, p4

    goto :goto_7

    :cond_a
    and-int/lit16 v11, v6, 0x6000

    if-nez v11, :cond_9

    move/from16 v11, p4

    invoke-virtual {v7, v11}, LG/p;->d(I)Z

    move-result v12

    if-eqz v12, :cond_b

    const/16 v12, 0x4000

    goto :goto_6

    :cond_b
    const/16 v12, 0x2000

    :goto_6
    or-int/2addr v0, v12

    :goto_7
    and-int/lit8 v12, v5, 0x20

    const/high16 v13, 0x30000

    if-eqz v12, :cond_d

    or-int/2addr v0, v13

    :cond_c
    move/from16 v13, p5

    goto :goto_9

    :cond_d
    and-int/2addr v13, v6

    if-nez v13, :cond_c

    move/from16 v13, p5

    invoke-virtual {v7, v13}, LG/p;->g(Z)Z

    move-result v14

    if-eqz v14, :cond_e

    const/high16 v14, 0x20000

    goto :goto_8

    :cond_e
    const/high16 v14, 0x10000

    :goto_8
    or-int/2addr v0, v14

    :goto_9
    const/high16 v14, 0x180000

    and-int/2addr v14, v6

    if-nez v14, :cond_10

    invoke-virtual {v7, v8}, LG/p;->d(I)Z

    move-result v14

    if-eqz v14, :cond_f

    const/high16 v14, 0x100000

    goto :goto_a

    :cond_f
    const/high16 v14, 0x80000

    :goto_a
    or-int/2addr v0, v14

    :cond_10
    and-int/lit16 v14, v5, 0x80

    const/high16 v15, 0xc00000

    if-eqz v14, :cond_12

    or-int/2addr v0, v15

    :cond_11
    move/from16 v15, p7

    goto :goto_c

    :cond_12
    and-int/2addr v15, v6

    if-nez v15, :cond_11

    move/from16 v15, p7

    invoke-virtual {v7, v15}, LG/p;->d(I)Z

    move-result v16

    if-eqz v16, :cond_13

    const/high16 v16, 0x800000

    goto :goto_b

    :cond_13
    const/high16 v16, 0x400000

    :goto_b
    or-int v0, v0, v16

    :goto_c
    const/high16 v16, 0x6000000

    or-int v0, v0, v16

    const v16, 0x2492493

    and-int v0, v0, v16

    const v2, 0x2492492

    if-ne v0, v2, :cond_15

    invoke-virtual/range {p9 .. p9}, LG/p;->B()Z

    move-result v0

    if-nez v0, :cond_14

    goto :goto_d

    .line 2
    :cond_14
    invoke-virtual/range {p9 .. p9}, LG/p;->P()V

    move-object/from16 v4, p3

    move-object/from16 v20, p8

    move-object v12, v7

    move v5, v11

    move v6, v13

    move v8, v15

    goto/16 :goto_14

    :cond_15
    :goto_d
    const/16 v20, 0x0

    if-eqz v1, :cond_16

    move-object/from16 v21, v20

    goto :goto_e

    :cond_16
    move-object/from16 v21, p3

    :goto_e
    if-eqz v10, :cond_17

    const/16 v22, 0x1

    goto :goto_f

    :cond_17
    move/from16 v22, v11

    :goto_f
    if-eqz v12, :cond_18

    const/16 v23, 0x1

    goto :goto_10

    :cond_18
    move/from16 v23, v13

    :goto_10
    if-eqz v14, :cond_19

    const/4 v1, 0x1

    goto :goto_11

    :cond_19
    move v1, v15

    .line 3
    :goto_11
    invoke-static {v1, v8}, Lw/N;->s(II)V

    .line 4
    sget-object v0, LA/Q;->a:LG/z;

    .line 5
    invoke-virtual {v7, v0}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_1f

    const v0, -0x5eb16ea6

    .line 6
    invoke-virtual {v7, v0}, LG/p;->U(I)V

    const/4 v0, 0x0

    .line 7
    invoke-virtual {v7, v0}, LG/p;->p(Z)V

    if-eqz v21, :cond_1a

    const v10, -0x5eaf9054

    .line 8
    invoke-virtual {v7, v10}, LG/p;->U(I)V

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const v15, 0x1ffff

    move-object/from16 v10, p1

    .line 9
    invoke-static/range {v10 .. v15}, Landroidx/compose/ui/graphics/a;->b(LS/q;FFLZ/O;ZI)LS/q;

    move-result-object v15

    .line 10
    new-instance v11, Lz0/f;

    const/4 v10, 0x0

    const/4 v12, 0x6

    invoke-direct {v11, v9, v10, v12}, Lz0/f;-><init>(Ljava/lang/String;Ljava/util/ArrayList;I)V

    .line 11
    sget-object v10, Lr0/m0;->i:LG/T0;

    .line 12
    invoke-virtual {v7, v10}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    move-result-object v10

    move-object v13, v10

    check-cast v13, LE0/e;

    .line 13
    new-instance v14, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;

    move-object v10, v14

    move-object/from16 v12, p2

    move-object v2, v14

    move-object/from16 v14, v21

    move-object v0, v15

    move/from16 v15, v22

    move/from16 v16, v23

    move/from16 v17, p6

    move/from16 v18, v1

    move-object/from16 v19, v20

    invoke-direct/range {v10 .. v19}, Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;-><init>(Lz0/f;Lz0/G;LE0/e;Lkotlin/jvm/functions/Function1;IZIILA/Z;)V

    .line 14
    sget-object v10, LS/n;->a:LS/n;

    invoke-interface {v0, v10}, LS/q;->i(LS/q;)LS/q;

    move-result-object v0

    invoke-interface {v0, v2}, LS/q;->i(LS/q;)LS/q;

    move-result-object v0

    const/4 v2, 0x0

    .line 15
    invoke-virtual {v7, v2}, LG/p;->p(Z)V

    move v15, v1

    move-object v12, v7

    const/4 v14, 0x1

    goto :goto_12

    :cond_1a
    move v2, v0

    const v0, -0x5ea4eadf

    .line 16
    invoke-virtual {v7, v0}, LG/p;->U(I)V

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const v15, 0x1ffff

    move-object/from16 v10, p1

    .line 17
    invoke-static/range {v10 .. v15}, Landroidx/compose/ui/graphics/a;->b(LS/q;FFLZ/O;ZI)LS/q;

    move-result-object v10

    new-instance v11, Landroidx/compose/foundation/text/modifiers/TextStringSimpleElement;

    .line 18
    sget-object v0, Lr0/m0;->i:LG/T0;

    .line 19
    invoke-virtual {v7, v0}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v12, v0

    check-cast v12, LE0/e;

    move v13, v2

    move-object v0, v11

    move v15, v1

    move-object/from16 v1, p0

    const/4 v14, 0x1

    move-object/from16 v2, p2

    move-object v3, v12

    move/from16 v4, v22

    move/from16 v5, v23

    move/from16 v6, p6

    move-object v12, v7

    move v7, v15

    move-object/from16 v8, v20

    .line 20
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/text/modifiers/TextStringSimpleElement;-><init>(Ljava/lang/String;Lz0/G;LE0/e;IZIILA/Z;)V

    .line 21
    invoke-interface {v10, v11}, LS/q;->i(LS/q;)LS/q;

    move-result-object v0

    .line 22
    invoke-virtual {v12, v13}, LG/p;->p(Z)V

    .line 23
    :goto_12
    sget-object v1, Lw/E;->a:Lw/E;

    .line 24
    iget v2, v12, LG/p;->P:I

    .line 25
    invoke-static {v12, v0}, LS/a;->d(LG/p;LS/q;)LS/q;

    move-result-object v0

    .line 26
    invoke-virtual/range {p9 .. p9}, LG/p;->m()LG/n0;

    move-result-object v3

    .line 27
    sget-object v4, Lq0/j;->c:Lq0/i;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    sget-object v4, Lq0/i;->b:Lq0/n;

    .line 29
    invoke-virtual/range {p9 .. p9}, LG/p;->Y()V

    .line 30
    iget-boolean v5, v12, LG/p;->O:Z

    if-eqz v5, :cond_1b

    .line 31
    invoke-virtual {v12, v4}, LG/p;->l(Lq0/n;)V

    goto :goto_13

    .line 32
    :cond_1b
    invoke-virtual/range {p9 .. p9}, LG/p;->h0()V

    .line 33
    :goto_13
    sget-object v4, Lq0/i;->e:Lq0/h;

    .line 34
    invoke-static {v12, v1, v4}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 35
    sget-object v1, Lq0/i;->d:Lq0/h;

    .line 36
    invoke-static {v12, v3, v1}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 37
    sget-object v1, Lq0/i;->c:Lq0/h;

    .line 38
    invoke-static {v12, v0, v1}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 39
    sget-object v0, Lq0/i;->f:Lq0/h;

    .line 40
    iget-boolean v1, v12, LG/p;->O:Z

    if-nez v1, :cond_1c

    .line 41
    invoke-virtual/range {p9 .. p9}, LG/p;->K()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    .line 42
    :cond_1c
    invoke-static {v2, v12, v2, v0}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 43
    :cond_1d
    invoke-virtual {v12, v14}, LG/p;->p(Z)V

    move v8, v15

    move-object/from16 v4, v21

    move/from16 v5, v22

    move/from16 v6, v23

    .line 44
    :goto_14
    invoke-virtual/range {p9 .. p9}, LG/p;->t()LG/s0;

    move-result-object v12

    if-eqz v12, :cond_1e

    new-instance v13, Lw/h;

    move-object v0, v13

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v7, p6

    move-object/from16 v9, v20

    move/from16 v10, p10

    move/from16 v11, p11

    invoke-direct/range {v0 .. v11}, Lw/h;-><init>(Ljava/lang/String;LS/q;Lz0/G;Lkotlin/jvm/functions/Function1;IZIILA/Z;II)V

    .line 45
    iput-object v13, v12, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    :cond_1e
    return-void

    .line 46
    :cond_1f
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0
.end method

.method public static final b(LA/b0;LO/o;LG/p;I)V
    .locals 11

    .line 1
    const v0, -0x7658948d

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2, v0}, LG/p;->W(I)LG/p;

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p3, 0x6

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p2, p0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x2

    .line 20
    :goto_0
    or-int/2addr v0, p3

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v0, p3

    .line 23
    :goto_1
    and-int/lit8 v1, p3, 0x30

    .line 24
    .line 25
    if-nez v1, :cond_3

    .line 26
    .line 27
    invoke-virtual {p2, p1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    const/16 v1, 0x20

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const/16 v1, 0x10

    .line 37
    .line 38
    :goto_2
    or-int/2addr v0, v1

    .line 39
    :cond_3
    and-int/lit8 v1, v0, 0x13

    .line 40
    .line 41
    const/16 v2, 0x12

    .line 42
    .line 43
    if-ne v1, v2, :cond_5

    .line 44
    .line 45
    invoke-virtual {p2}, LG/p;->B()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_4

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_4
    invoke-virtual {p2}, LG/p;->P()V

    .line 53
    .line 54
    .line 55
    goto :goto_4

    .line 56
    :cond_5
    :goto_3
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    sget-object v2, LG/l;->a:LG/W;

    .line 61
    .line 62
    if-ne v1, v2, :cond_6

    .line 63
    .line 64
    new-instance v1, Lo/o;

    .line 65
    .line 66
    invoke-direct {v1}, Lo/o;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    :cond_6
    move-object v3, v1

    .line 73
    check-cast v3, Lo/o;

    .line 74
    .line 75
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    if-ne v1, v2, :cond_7

    .line 80
    .line 81
    new-instance v1, Lw/i;

    .line 82
    .line 83
    const/4 v2, 0x0

    .line 84
    invoke-direct {v1, v2, v3}, Lw/i;-><init>(ILjava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_7
    move-object v4, v1

    .line 91
    check-cast v4, Lkotlin/jvm/functions/Function0;

    .line 92
    .line 93
    new-instance v5, LA/y;

    .line 94
    .line 95
    const/4 v1, 0x1

    .line 96
    invoke-direct {v5, p0, v1, v3}, LA/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0}, LA/b0;->h()Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    shl-int/lit8 v0, v0, 0xc

    .line 104
    .line 105
    const/high16 v1, 0x70000

    .line 106
    .line 107
    and-int/2addr v0, v1

    .line 108
    or-int/lit8 v10, v0, 0x36

    .line 109
    .line 110
    const/4 v6, 0x0

    .line 111
    move-object v8, p1

    .line 112
    move-object v9, p2

    .line 113
    invoke-static/range {v3 .. v10}, LY/d;->m(Lo/o;Lkotlin/jvm/functions/Function0;LA/y;LS/q;ZLO/o;LG/p;I)V

    .line 114
    .line 115
    .line 116
    :goto_4
    invoke-virtual {p2}, LG/p;->t()LG/s0;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    if-eqz p2, :cond_8

    .line 121
    .line 122
    new-instance v0, LD/A0;

    .line 123
    .line 124
    const/16 v1, 0xa

    .line 125
    .line 126
    invoke-direct {v0, p3, v1, p0, p1}, LD/A0;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    iput-object v0, p2, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 130
    .line 131
    :cond_8
    return-void
.end method

.method public static final c(LF0/y;Lkotlin/jvm/functions/Function1;LS/q;Lz0/G;LA/s;Lkotlin/jvm/functions/Function1;Lq/i;LZ/J;ZIILF0/m;Lw/O;ZZLkotlin/jvm/functions/Function3;LG/p;II)V
    .locals 88

    move-object/from16 v15, p0

    move-object/from16 v14, p1

    move-object/from16 v13, p2

    move-object/from16 v12, p3

    move-object/from16 v11, p4

    move-object/from16 v10, p6

    move/from16 v9, p8

    move/from16 v8, p9

    move-object/from16 v7, p11

    move-object/from16 v6, p12

    move/from16 v5, p13

    move/from16 v4, p14

    move-object/from16 v3, p16

    move/from16 v2, p17

    move/from16 v1, p18

    const v0, -0x3924b996

    .line 1
    invoke-virtual {v3, v0}, LG/p;->W(I)LG/p;

    and-int/lit8 v0, v2, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v3, v15}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v2

    goto :goto_1

    :cond_1
    move v0, v2

    :goto_1
    and-int/lit8 v17, v2, 0x30

    const/16 v18, 0x10

    if-nez v17, :cond_3

    invoke-virtual {v3, v14}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_2

    const/16 v17, 0x20

    goto :goto_2

    :cond_2
    move/from16 v17, v18

    :goto_2
    or-int v0, v0, v17

    :cond_3
    const/16 v15, 0x180

    and-int/lit16 v14, v2, 0x180

    const/16 v17, 0x100

    if-nez v14, :cond_5

    invoke-virtual {v3, v13}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_4

    move/from16 v14, v17

    goto :goto_3

    :cond_4
    const/16 v14, 0x80

    :goto_3
    or-int/2addr v0, v14

    :cond_5
    and-int/lit16 v14, v2, 0xc00

    const/16 v19, 0x400

    if-nez v14, :cond_7

    invoke-virtual {v3, v12}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_6

    const/16 v14, 0x800

    goto :goto_4

    :cond_6
    move/from16 v14, v19

    :goto_4
    or-int/2addr v0, v14

    :cond_7
    and-int/lit16 v14, v2, 0x6000

    const/16 v21, 0x2000

    if-nez v14, :cond_9

    invoke-virtual {v3, v11}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_8

    const/16 v14, 0x4000

    goto :goto_5

    :cond_8
    move/from16 v14, v21

    :goto_5
    or-int/2addr v0, v14

    :cond_9
    const/high16 v14, 0x30000

    and-int v28, v2, v14

    const/high16 v29, 0x10000

    const/high16 v30, 0x20000

    move-object/from16 v15, p5

    if-nez v28, :cond_b

    invoke-virtual {v3, v15}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v31

    if-eqz v31, :cond_a

    move/from16 v31, v30

    goto :goto_6

    :cond_a
    move/from16 v31, v29

    :goto_6
    or-int v0, v0, v31

    :cond_b
    const/high16 v31, 0x180000

    and-int v31, v2, v31

    if-nez v31, :cond_d

    invoke-virtual {v3, v10}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v31

    if-eqz v31, :cond_c

    const/high16 v31, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v31, 0x80000

    :goto_7
    or-int v0, v0, v31

    :cond_d
    const/high16 v31, 0xc00000

    and-int v31, v2, v31

    move-object/from16 v14, p7

    if-nez v31, :cond_f

    invoke-virtual {v3, v14}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v32

    if-eqz v32, :cond_e

    const/high16 v32, 0x800000

    goto :goto_8

    :cond_e
    const/high16 v32, 0x400000

    :goto_8
    or-int v0, v0, v32

    :cond_f
    const/high16 v32, 0x6000000

    and-int v32, v2, v32

    if-nez v32, :cond_11

    invoke-virtual {v3, v9}, LG/p;->g(Z)Z

    move-result v32

    if-eqz v32, :cond_10

    const/high16 v32, 0x4000000

    goto :goto_9

    :cond_10
    const/high16 v32, 0x2000000

    :goto_9
    or-int v0, v0, v32

    :cond_11
    const/high16 v32, 0x30000000

    and-int v32, v2, v32

    if-nez v32, :cond_13

    invoke-virtual {v3, v8}, LG/p;->d(I)Z

    move-result v32

    if-eqz v32, :cond_12

    const/high16 v32, 0x20000000

    goto :goto_a

    :cond_12
    const/high16 v32, 0x10000000

    :goto_a
    or-int v0, v0, v32

    :cond_13
    and-int/lit8 v32, v1, 0x6

    move/from16 v15, p10

    if-nez v32, :cond_15

    invoke-virtual {v3, v15}, LG/p;->d(I)Z

    move-result v32

    if-eqz v32, :cond_14

    const/16 v32, 0x4

    goto :goto_b

    :cond_14
    const/16 v32, 0x2

    :goto_b
    or-int v32, v1, v32

    goto :goto_c

    :cond_15
    move/from16 v32, v1

    :goto_c
    and-int/lit8 v33, v1, 0x30

    if-nez v33, :cond_17

    invoke-virtual {v3, v7}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v33

    if-eqz v33, :cond_16

    const/16 v18, 0x20

    :cond_16
    or-int v32, v32, v18

    :cond_17
    const/16 v10, 0x180

    and-int/lit16 v14, v1, 0x180

    if-nez v14, :cond_19

    invoke-virtual {v3, v6}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_18

    goto :goto_d

    :cond_18
    const/16 v17, 0x80

    :goto_d
    or-int v32, v32, v17

    :cond_19
    and-int/lit16 v14, v1, 0xc00

    if-nez v14, :cond_1b

    invoke-virtual {v3, v5}, LG/p;->g(Z)Z

    move-result v14

    if-eqz v14, :cond_1a

    const/16 v19, 0x800

    :cond_1a
    or-int v32, v32, v19

    :cond_1b
    and-int/lit16 v14, v1, 0x6000

    if-nez v14, :cond_1d

    invoke-virtual {v3, v4}, LG/p;->g(Z)Z

    move-result v14

    if-eqz v14, :cond_1c

    const/16 v21, 0x4000

    :cond_1c
    or-int v32, v32, v21

    :cond_1d
    const/high16 v14, 0x30000

    and-int/2addr v14, v1

    if-nez v14, :cond_1f

    move-object/from16 v14, p15

    invoke-virtual {v3, v14}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_1e

    move/from16 v29, v30

    :cond_1e
    or-int v32, v32, v29

    :goto_e
    move/from16 v6, v32

    goto :goto_f

    :cond_1f
    move-object/from16 v14, p15

    goto :goto_e

    :goto_f
    const v17, 0x12492493

    and-int v10, v0, v17

    const v1, 0x12492492

    if-ne v10, v1, :cond_21

    const v1, 0x12493

    and-int/2addr v1, v6

    const v10, 0x12492

    if-ne v1, v10, :cond_21

    invoke-virtual/range {p16 .. p16}, LG/p;->B()Z

    move-result v1

    if-nez v1, :cond_20

    goto :goto_10

    .line 2
    :cond_20
    invoke-virtual/range {p16 .. p16}, LG/p;->P()V

    move-object v1, v3

    goto/16 :goto_4d

    .line 3
    :cond_21
    :goto_10
    invoke-virtual/range {p16 .. p16}, LG/p;->R()V

    const/4 v1, 0x1

    and-int/lit8 v10, v2, 0x1

    if-eqz v10, :cond_23

    invoke-virtual/range {p16 .. p16}, LG/p;->z()Z

    move-result v1

    if-eqz v1, :cond_22

    goto :goto_11

    .line 4
    :cond_22
    invoke-virtual/range {p16 .. p16}, LG/p;->P()V

    :cond_23
    :goto_11
    invoke-virtual/range {p16 .. p16}, LG/p;->q()V

    .line 5
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v1

    .line 6
    sget-object v10, LG/l;->a:LG/W;

    if-ne v1, v10, :cond_24

    .line 7
    new-instance v1, LX/p;

    invoke-direct {v1}, LX/p;-><init>()V

    .line 8
    invoke-virtual {v3, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 9
    :cond_24
    check-cast v1, LX/p;

    move-object/from16 v29, v1

    .line 10
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v10, :cond_25

    .line 11
    sget-object v1, Ly/x;->a:Ly/w;

    .line 12
    new-instance v1, Ly/f;

    .line 13
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 14
    invoke-virtual {v3, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 15
    :cond_25
    check-cast v1, Ly/f;

    .line 16
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v10, :cond_26

    .line 17
    new-instance v2, LF0/z;

    invoke-direct {v2, v1}, LF0/z;-><init>(LF0/t;)V

    .line 18
    invoke-virtual {v3, v2}, LG/p;->e0(Ljava/lang/Object;)V

    .line 19
    :cond_26
    check-cast v2, LF0/z;

    move-object/from16 v30, v1

    .line 20
    sget-object v1, Lr0/m0;->f:LG/T0;

    .line 21
    invoke-virtual {v3, v1}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    move-result-object v1

    .line 22
    check-cast v1, LL0/b;

    move-object/from16 v31, v1

    .line 23
    sget-object v1, Lr0/m0;->i:LG/T0;

    .line 24
    invoke-virtual {v3, v1}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    move-result-object v1

    .line 25
    check-cast v1, LE0/e;

    move-object/from16 v32, v1

    .line 26
    sget-object v1, LA/m0;->a:LG/z;

    .line 27
    invoke-virtual {v3, v1}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LA/l0;

    .line 28
    iget-wide v4, v1, LA/l0;->b:J

    .line 29
    sget-object v1, Lr0/m0;->g:LG/T0;

    .line 30
    invoke-virtual {v3, v1}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    move-result-object v1

    .line 31
    check-cast v1, LX/h;

    move-object/from16 v33, v1

    .line 32
    sget-object v1, Lr0/m0;->r:LG/T0;

    .line 33
    invoke-virtual {v3, v1}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    move-result-object v1

    .line 34
    check-cast v1, Lr0/c1;

    move-object/from16 v34, v1

    .line 35
    sget-object v1, Lr0/m0;->n:LG/T0;

    .line 36
    invoke-virtual {v3, v1}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    move-result-object v1

    .line 37
    check-cast v1, Lr0/S0;

    move-object/from16 v35, v2

    const/4 v2, 0x1

    if-ne v8, v2, :cond_27

    if-nez v9, :cond_27

    .line 38
    iget-boolean v2, v7, LF0/m;->a:Z

    if-eqz v2, :cond_27

    .line 39
    sget-object v2, Lp/N;->e:Lp/N;

    goto :goto_12

    :cond_27
    sget-object v2, Lp/N;->d:Lp/N;

    .line 40
    :goto_12
    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v17

    .line 41
    sget-object v18, Lw/n0;->f:Ly/s;

    .line 42
    invoke-virtual {v3, v2}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v19

    move-wide/from16 v36, v4

    .line 43
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v4

    if-nez v19, :cond_28

    if-ne v4, v10, :cond_29

    .line 44
    :cond_28
    new-instance v4, Lw/i;

    const/4 v5, 0x2

    invoke-direct {v4, v5, v2}, Lw/i;-><init>(ILjava/lang/Object;)V

    .line 45
    invoke-virtual {v3, v4}, LG/p;->e0(Ljava/lang/Object;)V

    .line 46
    :cond_29
    move-object v2, v4

    check-cast v2, Lkotlin/jvm/functions/Function0;

    const/16 v20, 0x0

    const/16 v21, 0x4

    move-object/from16 v16, v17

    move-object/from16 v17, v18

    move-object/from16 v18, v2

    move-object/from16 v19, p16

    .line 47
    invoke-static/range {v16 .. v21}, Li0/c;->G([Ljava/lang/Object;Ly/s;Lkotlin/jvm/functions/Function0;LG/p;II)Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Lw/n0;

    and-int/lit8 v4, v0, 0xe

    const/4 v2, 0x4

    if-ne v4, v2, :cond_2a

    const/16 v16, 0x1

    goto :goto_13

    :cond_2a
    const/16 v16, 0x0

    :goto_13
    const v17, 0xe000

    and-int v0, v0, v17

    const/16 v2, 0x4000

    if-ne v0, v2, :cond_2b

    const/4 v0, 0x1

    goto :goto_14

    :cond_2b
    const/4 v0, 0x0

    :goto_14
    or-int v0, v16, v0

    .line 48
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v2

    move/from16 v18, v4

    move/from16 v16, v6

    move-object/from16 v6, p0

    .line 49
    iget-object v4, v6, LF0/y;->c:Lz0/F;

    iget-object v14, v6, LF0/y;->a:Lz0/f;

    if-nez v0, :cond_2d

    if-ne v2, v10, :cond_2c

    goto :goto_15

    :cond_2c
    move-object/from16 v19, v5

    const/16 v20, 0x20

    goto :goto_17

    .line 50
    :cond_2d
    :goto_15
    invoke-static {v11, v14}, Lw/N;->l(LA/s;Lz0/f;)LF0/F;

    move-result-object v0

    if-eqz v4, :cond_2e

    .line 51
    iget-object v2, v0, LF0/F;->b:LD/N;

    .line 52
    sget v19, Lz0/F;->c:I

    move-object/from16 v19, v5

    .line 53
    iget-wide v5, v4, Lz0/F;->a:J

    const/16 v20, 0x20

    shr-long v7, v5, v20

    long-to-int v7, v7

    .line 54
    invoke-virtual {v2, v7}, LD/N;->a(I)I

    const-wide v38, 0xffffffffL

    and-long v5, v5, v38

    long-to-int v5, v5

    .line 55
    invoke-virtual {v2, v5}, LD/N;->a(I)I

    .line 56
    invoke-static {v7, v5}, Ljava/lang/Math;->min(II)I

    move-result v6

    .line 57
    invoke-static {v7, v5}, Ljava/lang/Math;->max(II)I

    move-result v5

    .line 58
    new-instance v7, Lz0/c;

    iget-object v0, v0, LF0/F;->a:Lz0/f;

    invoke-direct {v7, v0}, Lz0/c;-><init>(Lz0/f;)V

    .line 59
    new-instance v0, Lz0/z;

    move-object/from16 v38, v0

    sget-object v55, LK0/h;->c:LK0/h;

    const/16 v52, 0x0

    const v57, 0xefff

    const-wide/16 v39, 0x0

    const-wide/16 v41, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const-wide/16 v48, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const-wide/16 v53, 0x0

    const/16 v56, 0x0

    invoke-direct/range {v38 .. v57}, Lz0/z;-><init>(JJLE0/l;LE0/j;LE0/k;LE0/r;Ljava/lang/String;JLK0/a;LK0/l;LG0/b;JLK0/h;LZ/N;I)V

    .line 60
    invoke-virtual {v7, v0, v6, v5}, Lz0/c;->a(Lz0/z;II)V

    .line 61
    invoke-virtual {v7}, Lz0/c;->c()Lz0/f;

    move-result-object v0

    .line 62
    new-instance v5, LF0/F;

    invoke-direct {v5, v0, v2}, LF0/F;-><init>(Lz0/f;LD/N;)V

    move-object v2, v5

    goto :goto_16

    :cond_2e
    move-object/from16 v19, v5

    const/16 v20, 0x20

    move-object v2, v0

    .line 63
    :goto_16
    invoke-virtual {v3, v2}, LG/p;->e0(Ljava/lang/Object;)V

    .line 64
    :goto_17
    move-object v8, v2

    check-cast v8, LF0/F;

    .line 65
    iget-object v7, v8, LF0/F;->a:Lz0/f;

    .line 66
    invoke-virtual/range {p16 .. p16}, LG/p;->y()LG/s0;

    move-result-object v6

    if-eqz v6, :cond_7d

    .line 67
    iget v0, v6, LG/s0;->a:I

    const/4 v2, 0x1

    or-int/2addr v0, v2

    iput v0, v6, LG/s0;->a:I

    .line 68
    invoke-virtual {v3, v1}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v0

    .line 69
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v21, v6

    .line 70
    sget-object v6, Ls1/t;->d:Ls1/t;

    if-nez v0, :cond_30

    if-ne v5, v10, :cond_2f

    goto :goto_18

    :cond_2f
    move-object/from16 v67, v4

    move-object/from16 v72, v7

    move-object/from16 v73, v8

    move v15, v9

    move/from16 v70, v16

    move/from16 v66, v18

    move-object/from16 v68, v19

    move-object/from16 v58, v29

    move-object/from16 v59, v30

    move-object/from16 v60, v33

    move-object/from16 v61, v34

    move-object/from16 v63, v35

    move-wide/from16 v64, v36

    move-object v9, v3

    move-object/from16 v16, v6

    goto :goto_19

    .line 71
    :cond_30
    :goto_18
    new-instance v5, Lw/Q;

    .line 72
    new-instance v0, Lw/Y;

    const/16 v25, 0x1

    const/16 v26, 0x1

    const v38, 0x7fffffff

    move-object/from16 v22, v0

    const/4 v2, 0x0

    move-object/from16 v62, v1

    move-object/from16 v58, v29

    move-object/from16 v59, v30

    move-object/from16 v60, v33

    move-object/from16 v61, v34

    move-object v1, v7

    move-object/from16 v63, v35

    move-object/from16 v2, p3

    move/from16 v3, v38

    move-object/from16 v67, v4

    move/from16 v66, v18

    move-wide/from16 v64, v36

    move/from16 v4, v25

    move-object/from16 v69, v5

    move-object/from16 v68, v19

    move/from16 v5, p8

    move/from16 v70, v16

    move-object/from16 v71, v21

    move-object/from16 v16, v6

    move/from16 v6, v26

    move-object/from16 v72, v7

    move-object/from16 v7, v31

    move-object/from16 v73, v8

    move-object/from16 v8, v32

    move v15, v9

    move-object/from16 v9, v16

    .line 73
    invoke-direct/range {v0 .. v9}, Lw/Y;-><init>(Lz0/f;Lz0/G;IIZILL0/b;LE0/e;Ljava/util/List;)V

    move-object/from16 v3, v22

    move-object/from16 v1, v62

    move-object/from16 v2, v69

    move-object/from16 v0, v71

    .line 74
    invoke-direct {v2, v3, v0, v1}, Lw/Q;-><init>(Lw/Y;LG/s0;Lr0/S0;)V

    move-object/from16 v9, p16

    .line 75
    invoke-virtual {v9, v2}, LG/p;->e0(Ljava/lang/Object;)V

    move-object v5, v2

    .line 76
    :goto_19
    move-object v8, v5

    check-cast v8, Lw/Q;

    move-object/from16 v7, p1

    .line 77
    iput-object v7, v8, Lw/Q;->s:Lkotlin/jvm/functions/Function1;

    move-wide/from16 v0, v64

    .line 78
    iput-wide v0, v8, Lw/Q;->w:J

    .line 79
    iget-object v0, v8, Lw/Q;->r:LF0/n;

    move-object/from16 v6, p12

    iput-object v6, v0, LF0/n;->a:Ljava/lang/Object;

    move-object/from16 v5, v60

    .line 80
    iput-object v5, v0, LF0/n;->c:Ljava/lang/Object;

    .line 81
    iput-object v14, v8, Lw/Q;->j:Lz0/f;

    .line 82
    iget-object v0, v8, Lw/Q;->a:Lw/Y;

    .line 83
    iget-object v1, v0, Lw/Y;->a:Lz0/f;

    move-object/from16 v2, v72

    invoke-static {v1, v2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v4, 0x1

    const/4 v3, 0x1

    if-eqz v1, :cond_34

    .line 84
    iget-object v1, v0, Lw/Y;->b:Lz0/G;

    invoke-static {v1, v12}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_34

    .line 85
    iget-boolean v1, v0, Lw/Y;->e:Z

    if-ne v1, v15, :cond_34

    .line 86
    iget v1, v0, Lw/Y;->f:I

    invoke-static {v1, v4}, Li0/c;->p(II)Z

    move-result v1

    if-eqz v1, :cond_34

    .line 87
    iget v1, v0, Lw/Y;->c:I

    const v4, 0x7fffffff

    if-ne v1, v4, :cond_34

    .line 88
    iget v1, v0, Lw/Y;->d:I

    if-ne v1, v3, :cond_34

    .line 89
    iget-object v1, v0, Lw/Y;->g:LL0/b;

    move-object/from16 v4, v31

    invoke-static {v1, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_33

    .line 90
    iget-object v1, v0, Lw/Y;->i:Ljava/util/List;

    move-object/from16 v6, v16

    invoke-static {v1, v6}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_32

    .line 91
    iget-object v1, v0, Lw/Y;->h:LE0/e;

    move-object/from16 v16, v6

    move-object/from16 v6, v32

    if-eq v1, v6, :cond_31

    goto :goto_1b

    :cond_31
    move-object/from16 v19, v4

    move-object/from16 v74, v5

    move-object v15, v9

    move-object v9, v8

    goto :goto_1c

    :cond_32
    move-object/from16 v16, v6

    :cond_33
    :goto_1a
    move-object/from16 v6, v32

    goto :goto_1b

    :cond_34
    move-object/from16 v4, v31

    goto :goto_1a

    .line 92
    :goto_1b
    new-instance v20, Lw/Y;

    move-object/from16 v0, v20

    move-object v1, v2

    move-object/from16 v2, p3

    move/from16 v18, v3

    const v3, 0x7fffffff

    move-object/from16 v19, v4

    const/16 v21, 0x1

    move/from16 v4, v18

    move-object/from16 v74, v5

    move/from16 v5, p8

    move-object/from16 v18, v16

    move-object/from16 v16, v6

    move/from16 v6, v21

    move-object/from16 v7, v19

    move-object/from16 v75, v8

    move-object/from16 v8, v16

    move-object v15, v9

    move-object/from16 v9, v18

    invoke-direct/range {v0 .. v9}, Lw/Y;-><init>(Lz0/f;Lz0/G;IIZILL0/b;LE0/e;Ljava/util/List;)V

    move-object/from16 v9, v75

    .line 93
    :goto_1c
    iget-object v1, v9, Lw/Q;->a:Lw/Y;

    const/4 v8, 0x1

    if-eq v1, v0, :cond_35

    iput-boolean v8, v9, Lw/Q;->p:Z

    .line 94
    :cond_35
    iput-object v0, v9, Lw/Q;->a:Lw/Y;

    .line 95
    iget-object v0, v9, Lw/Q;->e:LF0/E;

    .line 96
    iget-object v1, v9, Lw/Q;->d:Ly/s;

    iget-object v2, v1, Ly/s;->f:Ljava/lang/Object;

    check-cast v2, LF0/j;

    invoke-virtual {v2}, LF0/j;->c()Lz0/F;

    move-result-object v2

    move-object/from16 v3, v67

    invoke-static {v3, v2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    .line 97
    iget-object v4, v1, Ly/s;->e:Ljava/lang/Object;

    check-cast v4, LF0/y;

    .line 98
    iget-object v4, v4, LF0/y;->a:Lz0/f;

    .line 99
    invoke-static {v4, v14}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    move-object/from16 v7, p0

    iget-wide v5, v7, LF0/y;->b:J

    if-nez v4, :cond_36

    .line 100
    new-instance v4, LF0/j;

    invoke-direct {v4, v14, v5, v6}, LF0/j;-><init>(Lz0/f;J)V

    iput-object v4, v1, Ly/s;->f:Ljava/lang/Object;

    move-object/from16 v75, v9

    const/4 v4, 0x0

    goto :goto_1e

    .line 101
    :cond_36
    iget-object v4, v1, Ly/s;->e:Ljava/lang/Object;

    check-cast v4, LF0/y;

    move-object/from16 v75, v9

    .line 102
    iget-wide v8, v4, LF0/y;->b:J

    .line 103
    invoke-static {v8, v9, v5, v6}, Lz0/F;->a(JJ)Z

    move-result v4

    if-nez v4, :cond_37

    .line 104
    iget-object v4, v1, Ly/s;->f:Ljava/lang/Object;

    check-cast v4, LF0/j;

    invoke-static {v5, v6}, Lz0/F;->e(J)I

    move-result v8

    invoke-static {v5, v6}, Lz0/F;->d(J)I

    move-result v5

    invoke-virtual {v4, v8, v5}, LF0/j;->f(II)V

    const/4 v4, 0x1

    :goto_1d
    const/4 v8, 0x0

    goto :goto_1e

    :cond_37
    const/4 v4, 0x0

    goto :goto_1d

    :goto_1e
    const/4 v5, -0x1

    if-nez v3, :cond_38

    .line 105
    iget-object v3, v1, Ly/s;->f:Ljava/lang/Object;

    check-cast v3, LF0/j;

    .line 106
    iput v5, v3, LF0/j;->d:I

    .line 107
    iput v5, v3, LF0/j;->e:I

    goto :goto_1f

    .line 108
    :cond_38
    iget-wide v5, v3, Lz0/F;->a:J

    invoke-static {v5, v6}, Lz0/F;->b(J)Z

    move-result v3

    if-nez v3, :cond_39

    .line 109
    iget-object v3, v1, Ly/s;->f:Ljava/lang/Object;

    check-cast v3, LF0/j;

    invoke-static {v5, v6}, Lz0/F;->e(J)I

    move-result v14

    invoke-static {v5, v6}, Lz0/F;->d(J)I

    move-result v5

    invoke-virtual {v3, v14, v5}, LF0/j;->e(II)V

    :cond_39
    :goto_1f
    const-wide/16 v5, 0x0

    const/4 v14, 0x0

    if-nez v8, :cond_3b

    if-nez v4, :cond_3a

    if-nez v2, :cond_3a

    goto :goto_20

    :cond_3a
    move-object v2, v7

    goto :goto_21

    .line 110
    :cond_3b
    :goto_20
    iget-object v2, v1, Ly/s;->f:Ljava/lang/Object;

    check-cast v2, LF0/j;

    const/4 v3, -0x1

    .line 111
    iput v3, v2, LF0/j;->d:I

    .line 112
    iput v3, v2, LF0/j;->e:I

    const/4 v2, 0x3

    .line 113
    invoke-static {v7, v14, v5, v6, v2}, LF0/y;->a(LF0/y;Lz0/f;JI)LF0/y;

    move-result-object v2

    .line 114
    :goto_21
    iget-object v3, v1, Ly/s;->e:Ljava/lang/Object;

    check-cast v3, LF0/y;

    .line 115
    iput-object v2, v1, Ly/s;->e:Ljava/lang/Object;

    if-eqz v0, :cond_3c

    .line 116
    invoke-virtual {v0, v3, v2}, LF0/E;->a(LF0/y;LF0/y;)V

    .line 117
    :cond_3c
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v10, :cond_3d

    .line 118
    new-instance v0, Lw/q0;

    invoke-direct {v0}, Lw/q0;-><init>()V

    .line 119
    invoke-virtual {v15, v0}, LG/p;->e0(Ljava/lang/Object;)V

    .line 120
    :cond_3d
    move-object v9, v0

    check-cast v9, Lw/q0;

    .line 121
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 122
    iget-boolean v2, v9, Lw/q0;->f:Z

    if-nez v2, :cond_3f

    .line 123
    iget-object v2, v9, Lw/q0;->e:Ljava/lang/Long;

    if-eqz v2, :cond_3e

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    :cond_3e
    const/16 v2, 0x1388

    int-to-long v2, v2

    add-long/2addr v5, v2

    cmp-long v2, v0, v5

    if-lez v2, :cond_40

    .line 124
    :cond_3f
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, v9, Lw/q0;->e:Ljava/lang/Long;

    .line 125
    invoke-virtual {v9, v7}, Lw/q0;->a(LF0/y;)V

    .line 126
    :cond_40
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v10, :cond_41

    .line 127
    new-instance v0, LA/b0;

    invoke-direct {v0, v9}, LA/b0;-><init>(Lw/q0;)V

    .line 128
    invoke-virtual {v15, v0}, LG/p;->e0(Ljava/lang/Object;)V

    .line 129
    :cond_41
    move-object v8, v0

    check-cast v8, LA/b0;

    move-object/from16 v6, v73

    .line 130
    iget-object v5, v6, LF0/F;->b:LD/N;

    .line 131
    iput-object v5, v8, LA/b0;->b:LD/N;

    move-object/from16 v4, v75

    .line 132
    iget-object v0, v4, Lw/Q;->t:Lw/r;

    iput-object v0, v8, LA/b0;->c:LD1/j;

    .line 133
    iput-object v4, v8, LA/b0;->d:Lw/Q;

    .line 134
    iget-object v0, v8, LA/b0;->e:LG/j0;

    .line 135
    invoke-virtual {v0, v7}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 136
    sget-object v0, Lr0/m0;->d:LG/T0;

    .line 137
    invoke-virtual {v15, v0}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr0/j0;

    .line 138
    iput-object v0, v8, LA/b0;->f:Lr0/j0;

    .line 139
    sget-object v0, Lr0/m0;->o:LG/T0;

    .line 140
    invoke-virtual {v15, v0}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr0/T0;

    .line 141
    iput-object v0, v8, LA/b0;->g:Lr0/T0;

    .line 142
    sget-object v0, Lr0/m0;->j:LG/T0;

    .line 143
    invoke-virtual {v15, v0}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg0/a;

    .line 144
    iput-object v0, v8, LA/b0;->h:Lg0/a;

    move-object/from16 v3, v58

    .line 145
    iput-object v3, v8, LA/b0;->i:LX/p;

    const/16 v16, 0x1

    xor-int/lit8 v18, p14, 0x1

    .line 146
    invoke-static/range {v18 .. v18}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    .line 147
    iget-object v1, v8, LA/b0;->j:LG/j0;

    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 148
    invoke-static/range {p13 .. p13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    .line 149
    iget-object v1, v8, LA/b0;->k:LG/j0;

    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 150
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v10, :cond_42

    .line 151
    invoke-static/range {p16 .. p16}, LG/d;->x(LG/p;)LR1/d;

    move-result-object v0

    .line 152
    new-instance v1, LG/y;

    invoke-direct {v1, v0}, LG/y;-><init>(LR1/d;)V

    .line 153
    invoke-virtual {v15, v1}, LG/p;->e0(Ljava/lang/Object;)V

    move-object v0, v1

    .line 154
    :cond_42
    check-cast v0, LG/y;

    .line 155
    iget-object v2, v0, LG/y;->d:LR1/d;

    .line 156
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v10, :cond_43

    .line 157
    new-instance v0, Lu/c;

    invoke-direct {v0}, Lu/c;-><init>()V

    .line 158
    invoke-virtual {v15, v0}, LG/p;->e0(Ljava/lang/Object;)V

    .line 159
    :cond_43
    move-object v1, v0

    check-cast v1, Lu/c;

    .line 160
    sget-object v0, LS/n;->a:LS/n;

    .line 161
    invoke-virtual {v15, v4}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v20

    move/from16 v14, v70

    and-int/lit16 v11, v14, 0x1c00

    move-object/from16 v22, v0

    const/16 v0, 0x800

    if-ne v11, v0, :cond_44

    move/from16 v0, v16

    goto :goto_22

    :cond_44
    const/4 v0, 0x0

    :goto_22
    or-int v0, v20, v0

    and-int v12, v14, v17

    move-object/from16 v58, v3

    const/16 v3, 0x4000

    if-ne v12, v3, :cond_45

    move/from16 v3, v16

    goto :goto_23

    :cond_45
    const/4 v3, 0x0

    :goto_23
    or-int/2addr v0, v3

    move-object/from16 v3, v63

    invoke-virtual {v15, v3}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v17

    or-int v0, v0, v17

    move/from16 v17, v11

    move/from16 v13, v66

    const/4 v11, 0x4

    if-ne v13, v11, :cond_46

    move/from16 v20, v16

    goto :goto_24

    :cond_46
    const/16 v20, 0x0

    :goto_24
    or-int v0, v0, v20

    and-int/lit8 v20, v14, 0x70

    xor-int/lit8 v11, v20, 0x30

    move/from16 v66, v13

    const/16 v13, 0x20

    if-le v11, v13, :cond_48

    move-object/from16 v13, p11

    invoke-virtual {v15, v13}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v20

    move-object/from16 v63, v3

    if-nez v20, :cond_47

    goto :goto_25

    :cond_47
    move-object/from16 v73, v6

    goto :goto_26

    :cond_48
    move-object/from16 v13, p11

    move-object/from16 v63, v3

    :goto_25
    and-int/lit8 v3, v14, 0x30

    move-object/from16 v73, v6

    const/16 v6, 0x20

    if-ne v3, v6, :cond_49

    :goto_26
    move/from16 v3, v16

    goto :goto_27

    :cond_49
    const/4 v3, 0x0

    :goto_27
    or-int/2addr v0, v3

    invoke-virtual {v15, v5}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v15, v2}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v15, v1}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v15, v8}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    .line 162
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_4b

    if-ne v3, v10, :cond_4a

    goto :goto_28

    :cond_4a
    move-object/from16 v13, p6

    move-object/from16 v20, v1

    move-object/from16 v29, v5

    move-object/from16 v31, v8

    move-object/from16 v16, v9

    move-object/from16 v77, v10

    move/from16 v24, v12

    move/from16 v70, v14

    move-object/from16 v30, v22

    move-object/from16 v23, v58

    move-object/from16 v76, v73

    move-object v14, v4

    goto :goto_29

    .line 163
    :cond_4b
    :goto_28
    new-instance v6, Lw/t;

    move-object/from16 v3, v22

    move-object v0, v6

    move-object/from16 v20, v1

    move-object v1, v4

    move-object/from16 v22, v2

    move/from16 v2, p13

    move/from16 v24, v12

    move-object/from16 v23, v58

    move-object v12, v3

    move/from16 v3, p14

    move-object/from16 v25, v4

    move-object/from16 v4, v63

    move-object/from16 v29, v5

    move-object/from16 v5, p0

    move-object/from16 v30, v12

    move-object/from16 v76, v73

    move-object v12, v6

    move-object/from16 v6, p11

    move-object/from16 v7, v29

    move-object/from16 v31, v8

    move-object/from16 v16, v9

    move/from16 v70, v14

    move-object/from16 v14, v25

    move-object/from16 v9, v22

    move-object/from16 v13, p6

    move-object/from16 v77, v10

    move-object/from16 v10, v20

    invoke-direct/range {v0 .. v10}, Lw/t;-><init>(Lw/Q;ZZLF0/z;LF0/y;LF0/m;LD/N;LA/b0;LM1/w;Lu/c;)V

    .line 164
    invoke-virtual {v15, v12}, LG/p;->e0(Ljava/lang/Object;)V

    move-object v3, v12

    .line 165
    :goto_29
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 166
    invoke-static/range {v23 .. v23}, Landroidx/compose/ui/focus/a;->a(LX/p;)LS/q;

    move-result-object v0

    .line 167
    invoke-static {v0, v3}, Landroidx/compose/ui/focus/a;->b(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    move-result-object v0

    move/from16 v12, p13

    .line 168
    invoke-static {v0, v12, v13}, Landroidx/compose/foundation/c;->a(LS/q;ZLq/i;)LS/q;

    move-result-object v10

    if-eqz v12, :cond_4c

    if-nez p14, :cond_4c

    const/4 v0, 0x1

    goto :goto_2a

    :cond_4c
    const/4 v0, 0x0

    .line 169
    :goto_2a
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0, v15}, LG/d;->M(Ljava/lang/Object;LG/p;)LG/c0;

    move-result-object v9

    .line 170
    sget-object v7, Lr1/m;->a:Lr1/m;

    invoke-virtual {v15, v9}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v15, v14}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v8, v63

    invoke-virtual {v15, v8}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v6, v31

    invoke-virtual {v15, v6}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    const/16 v1, 0x20

    move-object/from16 v5, p11

    if-le v11, v1, :cond_4d

    invoke-virtual {v15, v5}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4e

    :cond_4d
    and-int/lit8 v2, v70, 0x30

    if-ne v2, v1, :cond_4f

    :cond_4e
    const/4 v1, 0x1

    goto :goto_2b

    :cond_4f
    const/4 v1, 0x0

    :goto_2b
    or-int/2addr v0, v1

    .line 171
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v4, v77

    if-nez v0, :cond_51

    if-ne v1, v4, :cond_50

    goto :goto_2c

    :cond_50
    move-object/from16 v63, v8

    move-object/from16 v25, v9

    move-object/from16 v31, v10

    move-object v10, v4

    move-object v8, v6

    goto :goto_2d

    .line 172
    :cond_51
    :goto_2c
    new-instance v3, Lw/k;

    const/16 v22, 0x0

    move-object v0, v3

    move-object v1, v14

    move-object v2, v9

    move-object/from16 v25, v9

    move-object v9, v3

    move-object v3, v8

    move-object/from16 v31, v10

    move-object v10, v4

    move-object v4, v6

    move-object/from16 v63, v8

    move-object v8, v5

    move-object/from16 v5, p11

    move-object v8, v6

    move-object/from16 v6, v22

    invoke-direct/range {v0 .. v6}, Lw/k;-><init>(Lw/Q;LG/c0;LF0/z;LA/b0;LF0/m;Lv1/d;)V

    .line 173
    invoke-virtual {v15, v9}, LG/p;->e0(Ljava/lang/Object;)V

    move-object v1, v9

    .line 174
    :goto_2d
    check-cast v1, Lkotlin/jvm/functions/Function2;

    invoke-static {v15, v7, v1}, LG/d;->e(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 175
    invoke-virtual {v15, v14}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v0

    .line 176
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_53

    if-ne v1, v10, :cond_52

    goto :goto_2e

    :cond_52
    const/4 v9, 0x1

    goto :goto_2f

    .line 177
    :cond_53
    :goto_2e
    new-instance v1, Lw/r;

    const/4 v9, 0x1

    invoke-direct {v1, v14, v9}, Lw/r;-><init>(Lw/Q;I)V

    .line 178
    invoke-virtual {v15, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 179
    :goto_2f
    check-cast v1, Lkotlin/jvm/functions/Function1;

    const v0, 0x845fed

    .line 180
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v2, LA/E;

    const/4 v3, 0x0

    invoke-direct {v2, v1, v3}, LA/E;-><init>(Lkotlin/jvm/functions/Function1;Lv1/d;)V

    move-object/from16 v7, v30

    invoke-static {v7, v0, v2}, Lk0/w;->a(LS/q;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)LS/q;

    move-result-object v6

    .line 181
    invoke-virtual {v15, v14}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v0

    move/from16 v5, v24

    const/16 v1, 0x4000

    if-ne v5, v1, :cond_54

    move v1, v9

    goto :goto_30

    :cond_54
    const/4 v1, 0x0

    :goto_30
    or-int/2addr v0, v1

    move/from16 v4, v17

    const/16 v1, 0x800

    if-ne v4, v1, :cond_55

    move v1, v9

    goto :goto_31

    :cond_55
    const/4 v1, 0x0

    :goto_31
    or-int/2addr v0, v1

    move-object/from16 v3, v29

    invoke-virtual {v15, v3}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v15, v8}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    .line 182
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_57

    if-ne v1, v10, :cond_56

    goto :goto_32

    :cond_56
    move-object/from16 v29, v3

    move/from16 v22, v4

    move/from16 v78, v5

    move/from16 v17, v11

    move-object v11, v6

    goto :goto_33

    .line 183
    :cond_57
    :goto_32
    new-instance v2, Lw/v;

    move-object v0, v2

    move-object v1, v14

    move-object v9, v2

    move-object/from16 v2, v23

    move-object/from16 v29, v3

    move/from16 v3, p14

    move/from16 v17, v11

    move v11, v4

    move/from16 v4, p13

    move/from16 v78, v5

    move-object v5, v8

    move/from16 v22, v11

    move-object v11, v6

    move-object/from16 v6, v29

    invoke-direct/range {v0 .. v6}, Lw/v;-><init>(Lw/Q;LX/p;ZZLA/b0;LD/N;)V

    .line 184
    invoke-virtual {v15, v9}, LG/p;->e0(Ljava/lang/Object;)V

    move-object v1, v9

    .line 185
    :goto_33
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 186
    sget-object v9, Lr0/n;->k:Lr0/n;

    if-eqz v12, :cond_58

    new-instance v0, LA/J;

    invoke-direct {v0, v1, v13}, LA/J;-><init>(Lkotlin/jvm/functions/Function1;Lq/i;)V

    .line 187
    invoke-static {v11, v9, v0}, LS/a;->b(LS/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)LS/q;

    move-result-object v6

    goto :goto_34

    :cond_58
    move-object v6, v11

    .line 188
    :goto_34
    new-instance v0, LA/A;

    iget-object v1, v8, LA/b0;->u:LA/Z;

    iget-object v2, v8, LA/b0;->t:LA/X;

    const/4 v3, 0x0

    invoke-direct {v0, v1, v2, v3}, LA/A;-><init>(LA/Z;Lw/Z;Lv1/d;)V

    .line 189
    new-instance v3, Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;

    const/4 v4, 0x4

    invoke-direct {v3, v1, v2, v0, v4}, Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;-><init>(Ljava/lang/Object;Lw/Z;Lkotlin/jvm/functions/Function2;I)V

    invoke-interface {v6, v3}, LS/q;->i(LS/q;)LS/q;

    move-result-object v0

    .line 190
    new-instance v1, Landroidx/compose/ui/input/pointer/PointerHoverIconModifierElement;

    const/4 v11, 0x0

    invoke-direct {v1, v11}, Landroidx/compose/ui/input/pointer/PointerHoverIconModifierElement;-><init>(Z)V

    invoke-interface {v0, v1}, LS/q;->i(LS/q;)LS/q;

    move-result-object v6

    .line 191
    invoke-virtual {v15, v14}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v0

    move/from16 v5, v66

    if-ne v5, v4, :cond_59

    const/4 v1, 0x1

    goto :goto_35

    :cond_59
    move v1, v11

    :goto_35
    or-int/2addr v0, v1

    move-object/from16 v4, v29

    invoke-virtual {v15, v4}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    .line 192
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_5b

    if-ne v1, v10, :cond_5a

    goto :goto_36

    :cond_5a
    move-object/from16 v3, p0

    goto :goto_37

    .line 193
    :cond_5b
    :goto_36
    new-instance v1, LP/h;

    const/16 v0, 0xd

    move-object/from16 v3, p0

    invoke-direct {v1, v14, v3, v4, v0}, LP/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 194
    invoke-virtual {v15, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 195
    :goto_37
    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-static {v7, v1}, Landroidx/compose/ui/draw/a;->a(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    move-result-object v21

    .line 196
    invoke-virtual {v15, v14}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v0

    move/from16 v2, v22

    const/16 v1, 0x800

    if-ne v2, v1, :cond_5c

    const/4 v1, 0x1

    goto :goto_38

    :cond_5c
    move v1, v11

    :goto_38
    or-int/2addr v0, v1

    move-object/from16 v1, v61

    invoke-virtual {v15, v1}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v22

    or-int v0, v0, v22

    invoke-virtual {v15, v8}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v22

    or-int v0, v0, v22

    const/4 v11, 0x4

    if-ne v5, v11, :cond_5d

    const/4 v11, 0x1

    goto :goto_39

    :cond_5d
    const/4 v11, 0x0

    :goto_39
    or-int/2addr v0, v11

    invoke-virtual {v15, v4}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v11

    or-int/2addr v0, v11

    .line 197
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v11

    if-nez v0, :cond_5f

    if-ne v11, v10, :cond_5e

    goto :goto_3a

    :cond_5e
    move-object/from16 v22, v1

    move-object/from16 v30, v4

    move v13, v5

    move-object/from16 v79, v6

    move-object/from16 v29, v9

    move v9, v2

    goto :goto_3b

    .line 198
    :cond_5f
    :goto_3a
    new-instance v11, Lw/u;

    move-object v0, v11

    move-object/from16 v22, v1

    move-object v1, v14

    move-object/from16 v29, v9

    move v9, v2

    move/from16 v2, p13

    move-object/from16 v3, v22

    move-object/from16 v30, v4

    move-object v4, v8

    move v13, v5

    move-object/from16 v5, p0

    move-object/from16 v79, v6

    move-object/from16 v6, v30

    invoke-direct/range {v0 .. v6}, Lw/u;-><init>(Lw/Q;ZLr0/c1;LA/b0;LF0/y;LD/N;)V

    .line 199
    invoke-virtual {v15, v11}, LG/p;->e0(Ljava/lang/Object;)V

    .line 200
    :goto_3b
    check-cast v11, Lkotlin/jvm/functions/Function1;

    invoke-static {v7, v11}, Landroidx/compose/ui/layout/a;->b(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    move-result-object v11

    move-object/from16 v2, v76

    .line 201
    invoke-virtual {v15, v2}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x4

    if-ne v13, v1, :cond_60

    const/4 v1, 0x1

    goto :goto_3c

    :cond_60
    const/4 v1, 0x0

    :goto_3c
    or-int/2addr v0, v1

    const/16 v1, 0x800

    if-ne v9, v1, :cond_61

    const/4 v1, 0x1

    goto :goto_3d

    :cond_61
    const/4 v1, 0x0

    :goto_3d
    or-int/2addr v0, v1

    const/4 v1, 0x0

    invoke-virtual {v15, v1}, LG/p;->g(Z)Z

    move-result v3

    or-int/2addr v0, v3

    move/from16 v3, v78

    const/16 v1, 0x4000

    if-ne v3, v1, :cond_62

    const/4 v1, 0x1

    goto :goto_3e

    :cond_62
    const/4 v1, 0x0

    :goto_3e
    or-int/2addr v0, v1

    invoke-virtual {v15, v14}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move-object/from16 v9, v30

    invoke-virtual {v15, v9}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v15, v8}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move/from16 v6, v17

    const/16 v1, 0x20

    move-object v5, v8

    move-object/from16 v8, p11

    if-le v6, v1, :cond_63

    invoke-virtual {v15, v8}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_64

    :cond_63
    and-int/lit8 v3, v70, 0x30

    if-ne v3, v1, :cond_65

    :cond_64
    const/4 v1, 0x1

    goto :goto_3f

    :cond_65
    const/4 v1, 0x0

    :goto_3f
    or-int/2addr v0, v1

    .line 202
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_67

    if-ne v1, v10, :cond_66

    goto :goto_40

    :cond_66
    move-object/from16 v27, v5

    move/from16 v80, v6

    move-object/from16 v77, v10

    move-object/from16 v17, v11

    move/from16 v66, v13

    move-object/from16 v28, v25

    move-object/from16 v81, v63

    const/4 v10, 0x1

    move-object v13, v7

    move-object/from16 v25, v9

    goto :goto_41

    .line 203
    :cond_67
    :goto_40
    new-instance v4, Lw/x;

    move-object v0, v4

    move-object v1, v2

    move-object/from16 v2, p0

    move/from16 v3, p13

    move-object/from16 v17, v11

    move-object v11, v4

    move/from16 v4, p14

    move-object/from16 v27, v5

    move-object/from16 v5, p11

    move/from16 v80, v6

    move-object v6, v14

    move/from16 v66, v13

    move-object v13, v7

    move-object v7, v9

    move-object/from16 v81, v63

    move-object/from16 v8, v27

    move-object/from16 v77, v10

    move-object/from16 v28, v25

    const/4 v10, 0x1

    move-object/from16 v25, v9

    move-object/from16 v9, v23

    invoke-direct/range {v0 .. v9}, Lw/x;-><init>(LF0/F;LF0/y;ZZLF0/m;Lw/Q;LD/N;LA/b0;LX/p;)V

    .line 204
    invoke-virtual {v15, v11}, LG/p;->e0(Ljava/lang/Object;)V

    move-object v1, v11

    .line 205
    :goto_41
    check-cast v1, Lkotlin/jvm/functions/Function1;

    sget-object v0, Lx0/j;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 206
    new-instance v11, Landroidx/compose/ui/semantics/AppendedSemanticsElement;

    invoke-direct {v11, v1, v10}, Landroidx/compose/ui/semantics/AppendedSemanticsElement;-><init>(Lkotlin/jvm/functions/Function1;Z)V

    if-eqz v12, :cond_69

    if-nez p14, :cond_69

    .line 207
    move-object/from16 v1, v22

    check-cast v1, Lr0/d1;

    invoke-virtual {v1}, Lr0/d1;->a()Z

    move-result v0

    if-eqz v0, :cond_69

    .line 208
    iget-object v0, v14, Lw/Q;->x:LG/j0;

    .line 209
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lz0/F;

    .line 210
    iget-wide v0, v0, Lz0/F;->a:J

    .line 211
    invoke-static {v0, v1}, Lz0/F;->b(J)Z

    move-result v0

    if-eqz v0, :cond_69

    .line 212
    iget-object v0, v14, Lw/Q;->y:LG/j0;

    .line 213
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lz0/F;

    .line 214
    iget-wide v0, v0, Lz0/F;->a:J

    .line 215
    invoke-static {v0, v1}, Lz0/F;->b(J)Z

    move-result v0

    if-nez v0, :cond_68

    goto :goto_42

    :cond_68
    move v0, v10

    goto :goto_43

    :cond_69
    :goto_42
    const/4 v0, 0x0

    .line 216
    :goto_43
    sget v1, Lw/b0;->a:F

    if-eqz v0, :cond_6a

    .line 217
    new-instance v6, Ll/d;

    const/4 v5, 0x1

    move-object v0, v6

    move-object/from16 v1, p7

    move-object v2, v14

    move-object/from16 v3, p0

    move-object/from16 v4, v25

    invoke-direct/range {v0 .. v5}, Ll/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object/from16 v9, v29

    .line 218
    invoke-static {v13, v9, v6}, LS/a;->b(LS/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)LS/q;

    move-result-object v0

    move-object/from16 v8, v27

    move-object/from16 v27, v0

    goto :goto_44

    :cond_6a
    move-object/from16 v9, v29

    move-object/from16 v8, v27

    move-object/from16 v27, v13

    .line 219
    :goto_44
    invoke-virtual {v15, v8}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v0

    .line 220
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v7, v77

    if-nez v0, :cond_6b

    if-ne v1, v7, :cond_6c

    .line 221
    :cond_6b
    new-instance v1, Lw/l;

    const/4 v0, 0x0

    invoke-direct {v1, v8, v0}, Lw/l;-><init>(LA/b0;I)V

    .line 222
    invoke-virtual {v15, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 223
    :cond_6c
    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-static {v8, v1, v15}, LG/d;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LG/p;)V

    .line 224
    invoke-virtual {v15, v14}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v0

    move-object/from16 v2, v81

    invoke-virtual {v15, v2}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    move/from16 v1, v66

    const/4 v3, 0x4

    if-ne v1, v3, :cond_6d

    move v1, v10

    goto :goto_45

    :cond_6d
    const/4 v1, 0x0

    :goto_45
    or-int/2addr v0, v1

    move/from16 v6, v80

    const/16 v1, 0x20

    move-object/from16 v5, p11

    if-le v6, v1, :cond_6e

    invoke-virtual {v15, v5}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6f

    :cond_6e
    and-int/lit8 v3, v70, 0x30

    if-ne v3, v1, :cond_70

    :cond_6f
    move v1, v10

    goto :goto_46

    :cond_70
    const/4 v1, 0x0

    :goto_46
    or-int/2addr v0, v1

    .line 225
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_72

    if-ne v1, v7, :cond_71

    goto :goto_47

    :cond_71
    move-object/from16 v30, v11

    move-object v11, v5

    goto :goto_48

    .line 226
    :cond_72
    :goto_47
    new-instance v4, Lm/a;

    const/16 v29, 0x4

    move-object v0, v4

    move-object v1, v14

    move-object/from16 v3, p0

    move-object v10, v4

    move-object/from16 v4, p11

    move-object/from16 v30, v11

    move-object v11, v5

    move/from16 v5, v29

    invoke-direct/range {v0 .. v5}, Lm/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 227
    invoke-virtual {v15, v10}, LG/p;->e0(Ljava/lang/Object;)V

    move-object v1, v10

    .line 228
    :goto_48
    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-static {v11, v1, v15}, LG/d;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LG/p;)V

    move/from16 v10, p9

    const/4 v5, 0x1

    if-ne v10, v5, :cond_73

    move/from16 v29, v5

    goto :goto_49

    :cond_73
    const/16 v29, 0x0

    .line 229
    :goto_49
    iget v4, v11, LF0/m;->e:I

    .line 230
    new-instance v3, Lw/e0;

    iget-object v2, v14, Lw/Q;->t:Lw/r;

    move-object v0, v3

    move-object v1, v14

    move-object/from16 v32, v2

    move-object v2, v8

    move-object v10, v3

    move-object/from16 v3, p0

    move/from16 v33, v4

    move/from16 v4, v18

    move/from16 v18, v5

    move/from16 v5, v29

    move v12, v6

    move-object/from16 v6, v25

    move-object/from16 v82, v7

    move-object/from16 v7, v16

    move-object/from16 v83, v8

    move-object/from16 v8, v32

    move-object v11, v9

    move/from16 v9, v33

    invoke-direct/range {v0 .. v9}, Lw/e0;-><init>(Lw/Q;LA/b0;LF0/y;ZZLD/N;Lw/q0;Lw/r;I)V

    .line 231
    invoke-static {v13, v11, v10}, LS/a;->b(LS/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)LS/q;

    move-result-object v6

    .line 232
    invoke-interface/range {v28 .. v28}, LG/S0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    .line 233
    invoke-virtual {v15, v14}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x20

    move-object v8, v11

    move-object/from16 v11, p11

    if-le v12, v1, :cond_74

    invoke-virtual {v15, v11}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_75

    :cond_74
    and-int/lit8 v2, v70, 0x30

    if-ne v2, v1, :cond_76

    :cond_75
    move/from16 v1, v18

    goto :goto_4a

    :cond_76
    const/4 v1, 0x0

    :goto_4a
    or-int/2addr v0, v1

    move-object/from16 v9, v59

    invoke-virtual {v15, v9}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    .line 234
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_77

    move-object/from16 v0, v82

    if-ne v1, v0, :cond_78

    .line 235
    :cond_77
    new-instance v10, LO0/c;

    const/4 v5, 0x2

    move-object v0, v10

    move-object v1, v14

    move-object/from16 v2, v23

    move-object/from16 v3, p11

    move-object v4, v9

    invoke-direct/range {v0 .. v5}, LO0/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 236
    invoke-virtual {v15, v10}, LG/p;->e0(Ljava/lang/Object;)V

    move-object v1, v10

    .line 237
    :cond_78
    check-cast v1, Lkotlin/jvm/functions/Function0;

    invoke-static {v1, v7}, Landroidx/compose/foundation/text/handwriting/a;->a(Lkotlin/jvm/functions/Function0;Z)LS/q;

    move-result-object v0

    move-object/from16 v12, p2

    move-object/from16 v10, v83

    .line 238
    invoke-static {v12, v9, v14, v10}, Landroidx/compose/foundation/text/input/internal/a;->a(LS/q;Ly/f;Lw/Q;LA/b0;)LS/q;

    move-result-object v1

    .line 239
    invoke-interface {v1, v0}, LS/q;->i(LS/q;)LS/q;

    move-result-object v0

    move-object/from16 v1, v31

    .line 240
    invoke-interface {v0, v1}, LS/q;->i(LS/q;)LS/q;

    move-result-object v0

    .line 241
    new-instance v1, Lr0/c0;

    const/4 v2, 0x5

    move-object/from16 v3, v74

    invoke-direct {v1, v3, v2, v14}, Lr0/c0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-static {v0, v1}, Landroidx/compose/ui/input/key/a;->b(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    move-result-object v0

    .line 242
    new-instance v1, Lr0/c0;

    const/4 v2, 0x4

    invoke-direct {v1, v14, v2, v10}, Lr0/c0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-static {v0, v1}, Landroidx/compose/ui/input/key/a;->b(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    move-result-object v0

    .line 243
    invoke-interface {v0, v6}, LS/q;->i(LS/q;)LS/q;

    move-result-object v0

    .line 244
    new-instance v1, Lw/l0;

    move-object/from16 v9, p6

    move/from16 v7, p13

    move-object/from16 v6, v68

    invoke-direct {v1, v6, v7, v9}, Lw/l0;-><init>(Lw/n0;ZLq/i;)V

    invoke-static {v0, v8, v1}, LS/a;->b(LS/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)LS/q;

    move-result-object v0

    move-object/from16 v1, v79

    .line 245
    invoke-interface {v0, v1}, LS/q;->i(LS/q;)LS/q;

    move-result-object v0

    move-object/from16 v1, v30

    .line 246
    invoke-interface {v0, v1}, LS/q;->i(LS/q;)LS/q;

    move-result-object v0

    .line 247
    new-instance v1, Lw/r;

    const/4 v2, 0x0

    invoke-direct {v1, v14, v2}, Lw/r;-><init>(Lw/Q;I)V

    invoke-static {v0, v1}, Landroidx/compose/ui/layout/a;->b(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    move-result-object v5

    if-eqz v7, :cond_79

    .line 248
    invoke-virtual {v14}, Lw/Q;->b()Z

    move-result v0

    if-eqz v0, :cond_79

    .line 249
    iget-object v0, v14, Lw/Q;->q:LG/j0;

    .line 250
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_79

    .line 251
    move-object/from16 v1, v22

    check-cast v1, Lr0/d1;

    invoke-virtual {v1}, Lr0/d1;->a()Z

    move-result v0

    if-eqz v0, :cond_79

    goto :goto_4b

    :cond_79
    const/16 v18, 0x0

    :goto_4b
    if-eqz v18, :cond_7b

    .line 252
    invoke-static {}, Ln/U;->a()Z

    move-result v0

    if-nez v0, :cond_7a

    move-object v0, v13

    goto :goto_4c

    .line 253
    :cond_7a
    new-instance v0, LA/j0;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v10}, LA/j0;-><init>(ILjava/lang/Object;)V

    .line 254
    invoke-static {v13, v8, v0}, LS/a;->b(LS/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)LS/q;

    move-result-object v0

    :goto_4c
    move-object v13, v0

    .line 255
    :cond_7b
    new-instance v8, Lw/q;

    move-object v0, v8

    move-object/from16 v1, p15

    move-object v2, v14

    move-object/from16 v3, p3

    move/from16 v4, p10

    move-object v14, v5

    move/from16 v5, p9

    move-object/from16 v7, p0

    move-object/from16 v84, v8

    move-object/from16 v8, p4

    move-object/from16 v9, v27

    move-object/from16 v31, v10

    move-object/from16 v10, v21

    move-object/from16 v11, v17

    move-object v12, v13

    move-object/from16 v13, v20

    move-object/from16 v85, v14

    move-object/from16 v14, v31

    move/from16 v15, v18

    move/from16 v16, p14

    move-object/from16 v17, p5

    move-object/from16 v18, v25

    invoke-direct/range {v0 .. v19}, Lw/q;-><init>(Lkotlin/jvm/functions/Function3;Lw/Q;Lz0/G;IILw/n0;LF0/y;LA/s;LS/q;LS/q;LS/q;LS/q;Lu/c;LA/b0;ZZLkotlin/jvm/functions/Function1;LD/N;LL0/b;)V

    const v0, -0x164ff220

    move-object/from16 v1, p16

    move-object/from16 v2, v84

    invoke-static {v0, v2, v1}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    move-result-object v0

    move-object/from16 v2, v31

    move-object/from16 v3, v85

    const/16 v4, 0x180

    invoke-static {v3, v2, v0, v1, v4}, Lw/N;->d(LS/q;LA/b0;LO/o;LG/p;I)V

    .line 256
    :goto_4d
    invoke-virtual/range {p16 .. p16}, LG/p;->t()LG/s0;

    move-result-object v15

    if-eqz v15, :cond_7c

    new-instance v14, Lw/f;

    move-object v0, v14

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    move/from16 v10, p9

    move/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v86, v14

    move/from16 v14, p13

    move-object/from16 v87, v15

    move/from16 v15, p14

    move-object/from16 v16, p15

    move/from16 v17, p17

    move/from16 v18, p18

    invoke-direct/range {v0 .. v18}, Lw/f;-><init>(LF0/y;Lkotlin/jvm/functions/Function1;LS/q;Lz0/G;LA/s;Lkotlin/jvm/functions/Function1;Lq/i;LZ/J;ZIILF0/m;Lw/O;ZZLkotlin/jvm/functions/Function3;II)V

    move-object/from16 v1, v86

    move-object/from16 v0, v87

    .line 257
    iput-object v1, v0, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    :cond_7c
    return-void

    .line 258
    :cond_7d
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "no recompose scope found"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final d(LS/q;LA/b0;LO/o;LG/p;I)V
    .locals 8

    .line 1
    const v0, -0x1399887

    .line 2
    .line 3
    .line 4
    invoke-virtual {p3, v0}, LG/p;->W(I)LG/p;

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p4, 0x6

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p3, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x2

    .line 20
    :goto_0
    or-int/2addr v0, p4

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v0, p4

    .line 23
    :goto_1
    and-int/lit8 v1, p4, 0x30

    .line 24
    .line 25
    if-nez v1, :cond_3

    .line 26
    .line 27
    invoke-virtual {p3, p1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    const/16 v1, 0x20

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const/16 v1, 0x10

    .line 37
    .line 38
    :goto_2
    or-int/2addr v0, v1

    .line 39
    :cond_3
    and-int/lit16 v1, p4, 0x180

    .line 40
    .line 41
    if-nez v1, :cond_5

    .line 42
    .line 43
    invoke-virtual {p3, p2}, LG/p;->h(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_4

    .line 48
    .line 49
    const/16 v1, 0x100

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_4
    const/16 v1, 0x80

    .line 53
    .line 54
    :goto_3
    or-int/2addr v0, v1

    .line 55
    :cond_5
    and-int/lit16 v1, v0, 0x93

    .line 56
    .line 57
    const/16 v2, 0x92

    .line 58
    .line 59
    if-ne v1, v2, :cond_7

    .line 60
    .line 61
    invoke-virtual {p3}, LG/p;->B()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_6

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_6
    invoke-virtual {p3}, LG/p;->P()V

    .line 69
    .line 70
    .line 71
    goto :goto_6

    .line 72
    :cond_7
    :goto_4
    sget-object v1, LS/b;->d:LS/i;

    .line 73
    .line 74
    const/4 v2, 0x1

    .line 75
    invoke-static {v1, v2}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    iget v3, p3, LG/p;->P:I

    .line 80
    .line 81
    invoke-virtual {p3}, LG/p;->m()LG/n0;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-static {p3, p0}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    sget-object v6, Lq0/j;->c:Lq0/i;

    .line 90
    .line 91
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    sget-object v6, Lq0/i;->b:Lq0/n;

    .line 95
    .line 96
    invoke-virtual {p3}, LG/p;->Y()V

    .line 97
    .line 98
    .line 99
    iget-boolean v7, p3, LG/p;->O:Z

    .line 100
    .line 101
    if-eqz v7, :cond_8

    .line 102
    .line 103
    invoke-virtual {p3, v6}, LG/p;->l(Lq0/n;)V

    .line 104
    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_8
    invoke-virtual {p3}, LG/p;->h0()V

    .line 108
    .line 109
    .line 110
    :goto_5
    sget-object v6, Lq0/i;->e:Lq0/h;

    .line 111
    .line 112
    invoke-static {p3, v1, v6}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 113
    .line 114
    .line 115
    sget-object v1, Lq0/i;->d:Lq0/h;

    .line 116
    .line 117
    invoke-static {p3, v4, v1}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 118
    .line 119
    .line 120
    sget-object v1, Lq0/i;->f:Lq0/h;

    .line 121
    .line 122
    iget-boolean v4, p3, LG/p;->O:Z

    .line 123
    .line 124
    if-nez v4, :cond_9

    .line 125
    .line 126
    invoke-virtual {p3}, LG/p;->K()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    invoke-static {v4, v6}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v4

    .line 138
    if-nez v4, :cond_a

    .line 139
    .line 140
    :cond_9
    invoke-static {v3, p3, v3, v1}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 141
    .line 142
    .line 143
    :cond_a
    sget-object v1, Lq0/i;->c:Lq0/h;

    .line 144
    .line 145
    invoke-static {p3, v5, v1}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 146
    .line 147
    .line 148
    shr-int/lit8 v0, v0, 0x3

    .line 149
    .line 150
    and-int/lit8 v0, v0, 0x7e

    .line 151
    .line 152
    invoke-static {p1, p2, p3, v0}, Lw/N;->b(LA/b0;LO/o;LG/p;I)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p3, v2}, LG/p;->p(Z)V

    .line 156
    .line 157
    .line 158
    :goto_6
    invoke-virtual {p3}, LG/p;->t()LG/s0;

    .line 159
    .line 160
    .line 161
    move-result-object p3

    .line 162
    if-eqz p3, :cond_b

    .line 163
    .line 164
    new-instance v6, LA/a;

    .line 165
    .line 166
    const/16 v5, 0x9

    .line 167
    .line 168
    move-object v0, v6

    .line 169
    move-object v1, p0

    .line 170
    move-object v2, p1

    .line 171
    move-object v3, p2

    .line 172
    move v4, p4

    .line 173
    invoke-direct/range {v0 .. v5}, LA/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;II)V

    .line 174
    .line 175
    .line 176
    iput-object v6, p3, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 177
    .line 178
    :cond_b
    return-void
.end method

.method public static final e(LA/b0;LG/p;I)V
    .locals 15

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v7, p1

    .line 3
    .line 4
    move/from16 v8, p2

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v9, 0x0

    .line 8
    const v2, -0x5597ad88

    .line 9
    .line 10
    .line 11
    invoke-virtual {v7, v2}, LG/p;->W(I)LG/p;

    .line 12
    .line 13
    .line 14
    const/4 v10, 0x6

    .line 15
    and-int/lit8 v2, v8, 0x6

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v7, p0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    const/4 v2, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v2, v3

    .line 29
    :goto_0
    or-int/2addr v2, v8

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v2, v8

    .line 32
    :goto_1
    and-int/lit8 v2, v2, 0x3

    .line 33
    .line 34
    if-ne v2, v3, :cond_3

    .line 35
    .line 36
    invoke-virtual/range {p1 .. p1}, LG/p;->B()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-virtual/range {p1 .. p1}, LG/p;->P()V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_5

    .line 47
    .line 48
    :cond_3
    :goto_2
    iget-object v2, v0, LA/b0;->d:Lw/Q;

    .line 49
    .line 50
    if-eqz v2, :cond_e

    .line 51
    .line 52
    iget-object v2, v2, Lw/Q;->o:LG/j0;

    .line 53
    .line 54
    invoke-virtual {v2}, LG/j0;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    check-cast v2, Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-ne v2, v1, :cond_e

    .line 65
    .line 66
    iget-object v2, v0, LA/b0;->d:Lw/Q;

    .line 67
    .line 68
    const/4 v4, 0x0

    .line 69
    if-eqz v2, :cond_4

    .line 70
    .line 71
    iget-object v2, v2, Lw/Q;->a:Lw/Y;

    .line 72
    .line 73
    iget-object v2, v2, Lw/Y;->a:Lz0/f;

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_4
    move-object v2, v4

    .line 77
    :goto_3
    if-eqz v2, :cond_e

    .line 78
    .line 79
    iget-object v2, v2, Lz0/f;->a:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-lez v2, :cond_e

    .line 86
    .line 87
    const v2, -0x11039298

    .line 88
    .line 89
    .line 90
    invoke-virtual {v7, v2}, LG/p;->U(I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v7, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    invoke-virtual/range {p1 .. p1}, LG/p;->K()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    sget-object v6, LG/l;->a:LG/W;

    .line 102
    .line 103
    if-nez v2, :cond_5

    .line 104
    .line 105
    if-ne v5, v6, :cond_6

    .line 106
    .line 107
    :cond_5
    new-instance v5, LA/X;

    .line 108
    .line 109
    invoke-direct {v5, p0, v9}, LA/X;-><init>(LA/b0;I)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v7, v5}, LG/p;->e0(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :cond_6
    check-cast v5, Lw/Z;

    .line 116
    .line 117
    sget-object v2, Lr0/m0;->f:LG/T0;

    .line 118
    .line 119
    invoke-virtual {v7, v2}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    check-cast v2, LL0/b;

    .line 124
    .line 125
    iget-object v11, v0, LA/b0;->b:LD/N;

    .line 126
    .line 127
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 128
    .line 129
    .line 130
    move-result-object v12

    .line 131
    iget-wide v12, v12, LF0/y;->b:J

    .line 132
    .line 133
    sget v14, Lz0/F;->c:I

    .line 134
    .line 135
    const/16 v14, 0x20

    .line 136
    .line 137
    shr-long/2addr v12, v14

    .line 138
    long-to-int v12, v12

    .line 139
    invoke-virtual {v11, v12}, LD/N;->a(I)I

    .line 140
    .line 141
    .line 142
    iget-object v11, v0, LA/b0;->d:Lw/Q;

    .line 143
    .line 144
    if-eqz v11, :cond_7

    .line 145
    .line 146
    invoke-virtual {v11}, Lw/Q;->d()Lw/p0;

    .line 147
    .line 148
    .line 149
    move-result-object v11

    .line 150
    goto :goto_4

    .line 151
    :cond_7
    move-object v11, v4

    .line 152
    :goto_4
    invoke-static {v11}, LD1/i;->b(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    iget-object v11, v11, Lw/p0;->a:Lz0/D;

    .line 156
    .line 157
    iget-object v13, v11, Lz0/D;->a:Lz0/C;

    .line 158
    .line 159
    iget-object v13, v13, Lz0/C;->a:Lz0/f;

    .line 160
    .line 161
    iget-object v13, v13, Lz0/f;->a:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 164
    .line 165
    .line 166
    move-result v13

    .line 167
    invoke-static {v12, v9, v13}, La/a;->u(III)I

    .line 168
    .line 169
    .line 170
    move-result v12

    .line 171
    invoke-virtual {v11, v12}, Lz0/D;->c(I)LY/e;

    .line 172
    .line 173
    .line 174
    move-result-object v11

    .line 175
    sget v12, Lw/b0;->a:F

    .line 176
    .line 177
    invoke-interface {v2, v12}, LL0/b;->H(F)F

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    int-to-float v3, v3

    .line 182
    div-float/2addr v2, v3

    .line 183
    iget v3, v11, LY/e;->a:F

    .line 184
    .line 185
    add-float/2addr v2, v3

    .line 186
    iget v3, v11, LY/e;->d:F

    .line 187
    .line 188
    invoke-static {v2, v3}, LY/d;->z(FF)J

    .line 189
    .line 190
    .line 191
    move-result-wide v2

    .line 192
    invoke-virtual {v7, v2, v3}, LG/p;->e(J)Z

    .line 193
    .line 194
    .line 195
    move-result v11

    .line 196
    invoke-virtual/range {p1 .. p1}, LG/p;->K()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v12

    .line 200
    if-nez v11, :cond_8

    .line 201
    .line 202
    if-ne v12, v6, :cond_9

    .line 203
    .line 204
    :cond_8
    new-instance v12, Lw/y;

    .line 205
    .line 206
    invoke-direct {v12, v2, v3}, Lw/y;-><init>(J)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v7, v12}, LG/p;->e0(Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    :cond_9
    move-object v11, v12

    .line 213
    check-cast v11, LA/o;

    .line 214
    .line 215
    sget-object v12, LS/n;->a:LS/n;

    .line 216
    .line 217
    invoke-virtual {v7, v5}, LG/p;->h(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v13

    .line 221
    invoke-virtual {v7, p0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    move-result v14

    .line 225
    or-int/2addr v13, v14

    .line 226
    invoke-virtual/range {p1 .. p1}, LG/p;->K()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v14

    .line 230
    if-nez v13, :cond_a

    .line 231
    .line 232
    if-ne v14, v6, :cond_b

    .line 233
    .line 234
    :cond_a
    new-instance v14, Lw/C;

    .line 235
    .line 236
    invoke-direct {v14, v5, p0, v4}, Lw/C;-><init>(Lw/Z;LA/b0;Lv1/d;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v7, v14}, LG/p;->e0(Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    :cond_b
    check-cast v14, Lkotlin/jvm/functions/Function2;

    .line 243
    .line 244
    invoke-static {v12, v5, v14}, Lk0/w;->a(LS/q;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)LS/q;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    invoke-virtual {v7, v2, v3}, LG/p;->e(J)Z

    .line 249
    .line 250
    .line 251
    move-result v5

    .line 252
    invoke-virtual/range {p1 .. p1}, LG/p;->K()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v12

    .line 256
    if-nez v5, :cond_c

    .line 257
    .line 258
    if-ne v12, v6, :cond_d

    .line 259
    .line 260
    :cond_c
    new-instance v12, Lw/b;

    .line 261
    .line 262
    invoke-direct {v12, v2, v3, v1}, Lw/b;-><init>(JI)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v7, v12}, LG/p;->e0(Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    :cond_d
    check-cast v12, Lkotlin/jvm/functions/Function1;

    .line 269
    .line 270
    invoke-static {v4, v12}, Lx0/j;->a(LS/q;Lkotlin/jvm/functions/Function1;)LS/q;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    const/4 v6, 0x0

    .line 275
    const-wide/16 v3, 0x0

    .line 276
    .line 277
    move-object v1, v11

    .line 278
    move-object/from16 v5, p1

    .line 279
    .line 280
    invoke-static/range {v1 .. v6}, Lw/d;->a(LA/o;LS/q;JLG/p;I)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v7, v9}, LG/p;->p(Z)V

    .line 284
    .line 285
    .line 286
    goto :goto_5

    .line 287
    :cond_e
    const v1, -0x10f16b42

    .line 288
    .line 289
    .line 290
    invoke-virtual {v7, v1}, LG/p;->U(I)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v7, v9}, LG/p;->p(Z)V

    .line 294
    .line 295
    .line 296
    :goto_5
    invoke-virtual/range {p1 .. p1}, LG/p;->t()LG/s0;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    if-eqz v1, :cond_f

    .line 301
    .line 302
    new-instance v2, LO0/u;

    .line 303
    .line 304
    invoke-direct {v2, v8, v10, p0}, LO0/u;-><init>(IILjava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    iput-object v2, v1, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 308
    .line 309
    :cond_f
    return-void
.end method

.method public static final f(LA/b0;ZLG/p;I)V
    .locals 10

    .line 1
    const v0, 0x25552d88

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2, v0}, LG/p;->W(I)LG/p;

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p3, 0x6

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p2, p0}, LG/p;->h(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x2

    .line 20
    :goto_0
    or-int/2addr v0, p3

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v0, p3

    .line 23
    :goto_1
    and-int/lit8 v1, p3, 0x30

    .line 24
    .line 25
    const/16 v2, 0x20

    .line 26
    .line 27
    if-nez v1, :cond_3

    .line 28
    .line 29
    invoke-virtual {p2, p1}, LG/p;->g(Z)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    move v1, v2

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v1, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr v0, v1

    .line 40
    :cond_3
    and-int/lit8 v1, v0, 0x13

    .line 41
    .line 42
    const/16 v3, 0x12

    .line 43
    .line 44
    if-ne v1, v3, :cond_5

    .line 45
    .line 46
    invoke-virtual {p2}, LG/p;->B()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_4

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    invoke-virtual {p2}, LG/p;->P()V

    .line 54
    .line 55
    .line 56
    goto/16 :goto_a

    .line 57
    .line 58
    :cond_5
    :goto_3
    const/4 v1, 0x0

    .line 59
    if-eqz p1, :cond_f

    .line 60
    .line 61
    const v3, -0x4caa8122

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2, v3}, LG/p;->U(I)V

    .line 65
    .line 66
    .line 67
    iget-object v3, p0, LA/b0;->d:Lw/Q;

    .line 68
    .line 69
    const/4 v4, 0x0

    .line 70
    const/4 v5, 0x1

    .line 71
    if-eqz v3, :cond_7

    .line 72
    .line 73
    invoke-virtual {v3}, Lw/Q;->d()Lw/p0;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    if-eqz v3, :cond_7

    .line 78
    .line 79
    iget-object v3, v3, Lw/p0;->a:Lz0/D;

    .line 80
    .line 81
    iget-object v6, p0, LA/b0;->d:Lw/Q;

    .line 82
    .line 83
    if-eqz v6, :cond_6

    .line 84
    .line 85
    iget-boolean v6, v6, Lw/Q;->p:Z

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_6
    move v6, v5

    .line 89
    :goto_4
    if-nez v6, :cond_7

    .line 90
    .line 91
    move-object v4, v3

    .line 92
    :cond_7
    if-nez v4, :cond_9

    .line 93
    .line 94
    const v0, -0x4ca6908c

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2, v0}, LG/p;->U(I)V

    .line 98
    .line 99
    .line 100
    :cond_8
    :goto_5
    invoke-virtual {p2, v1}, LG/p;->p(Z)V

    .line 101
    .line 102
    .line 103
    goto/16 :goto_9

    .line 104
    .line 105
    :cond_9
    const v3, -0x4ca6908b

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2, v3}, LG/p;->U(I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    iget-wide v6, v3, LF0/y;->b:J

    .line 116
    .line 117
    invoke-static {v6, v7}, Lz0/F;->b(J)Z

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    if-nez v3, :cond_c

    .line 122
    .line 123
    const v3, -0x642c2aa0

    .line 124
    .line 125
    .line 126
    invoke-virtual {p2, v3}, LG/p;->U(I)V

    .line 127
    .line 128
    .line 129
    iget-object v3, p0, LA/b0;->b:LD/N;

    .line 130
    .line 131
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    iget-wide v6, v6, LF0/y;->b:J

    .line 136
    .line 137
    shr-long/2addr v6, v2

    .line 138
    long-to-int v2, v6

    .line 139
    invoke-virtual {v3, v2}, LD/N;->a(I)I

    .line 140
    .line 141
    .line 142
    iget-object v3, p0, LA/b0;->b:LD/N;

    .line 143
    .line 144
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 145
    .line 146
    .line 147
    move-result-object v6

    .line 148
    iget-wide v6, v6, LF0/y;->b:J

    .line 149
    .line 150
    const-wide v8, 0xffffffffL

    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    and-long/2addr v6, v8

    .line 156
    long-to-int v6, v6

    .line 157
    invoke-virtual {v3, v6}, LD/N;->a(I)I

    .line 158
    .line 159
    .line 160
    invoke-virtual {v4, v2}, Lz0/D;->a(I)LK0/f;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    sub-int/2addr v6, v5

    .line 165
    invoke-static {v6, v1}, Ljava/lang/Math;->max(II)I

    .line 166
    .line 167
    .line 168
    move-result v3

    .line 169
    invoke-virtual {v4, v3}, Lz0/D;->a(I)LK0/f;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    iget-object v4, p0, LA/b0;->d:Lw/Q;

    .line 174
    .line 175
    if-eqz v4, :cond_a

    .line 176
    .line 177
    iget-object v4, v4, Lw/Q;->m:LG/j0;

    .line 178
    .line 179
    invoke-virtual {v4}, LG/j0;->getValue()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v4

    .line 183
    check-cast v4, Ljava/lang/Boolean;

    .line 184
    .line 185
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 186
    .line 187
    .line 188
    move-result v4

    .line 189
    if-ne v4, v5, :cond_a

    .line 190
    .line 191
    const v4, -0x642610e1

    .line 192
    .line 193
    .line 194
    invoke-virtual {p2, v4}, LG/p;->U(I)V

    .line 195
    .line 196
    .line 197
    shl-int/lit8 v4, v0, 0x6

    .line 198
    .line 199
    and-int/lit16 v4, v4, 0x380

    .line 200
    .line 201
    or-int/lit8 v4, v4, 0x6

    .line 202
    .line 203
    invoke-static {v5, v2, p0, p2, v4}, La/a;->e(ZLK0/f;LA/b0;LG/p;I)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p2, v1}, LG/p;->p(Z)V

    .line 207
    .line 208
    .line 209
    goto :goto_6

    .line 210
    :cond_a
    const v2, -0x642262a6

    .line 211
    .line 212
    .line 213
    invoke-virtual {p2, v2}, LG/p;->U(I)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p2, v1}, LG/p;->p(Z)V

    .line 217
    .line 218
    .line 219
    :goto_6
    iget-object v2, p0, LA/b0;->d:Lw/Q;

    .line 220
    .line 221
    if-eqz v2, :cond_b

    .line 222
    .line 223
    iget-object v2, v2, Lw/Q;->n:LG/j0;

    .line 224
    .line 225
    invoke-virtual {v2}, LG/j0;->getValue()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    check-cast v2, Ljava/lang/Boolean;

    .line 230
    .line 231
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    if-ne v2, v5, :cond_b

    .line 236
    .line 237
    const v2, -0x64212d60

    .line 238
    .line 239
    .line 240
    invoke-virtual {p2, v2}, LG/p;->U(I)V

    .line 241
    .line 242
    .line 243
    shl-int/lit8 v0, v0, 0x6

    .line 244
    .line 245
    and-int/lit16 v0, v0, 0x380

    .line 246
    .line 247
    or-int/lit8 v0, v0, 0x6

    .line 248
    .line 249
    invoke-static {v1, v3, p0, p2, v0}, La/a;->e(ZLK0/f;LA/b0;LG/p;I)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {p2, v1}, LG/p;->p(Z)V

    .line 253
    .line 254
    .line 255
    goto :goto_7

    .line 256
    :cond_b
    const v0, -0x641d82e6

    .line 257
    .line 258
    .line 259
    invoke-virtual {p2, v0}, LG/p;->U(I)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {p2, v1}, LG/p;->p(Z)V

    .line 263
    .line 264
    .line 265
    :goto_7
    invoke-virtual {p2, v1}, LG/p;->p(Z)V

    .line 266
    .line 267
    .line 268
    goto :goto_8

    .line 269
    :cond_c
    const v0, -0x641d3d26

    .line 270
    .line 271
    .line 272
    invoke-virtual {p2, v0}, LG/p;->U(I)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {p2, v1}, LG/p;->p(Z)V

    .line 276
    .line 277
    .line 278
    :goto_8
    iget-object v0, p0, LA/b0;->d:Lw/Q;

    .line 279
    .line 280
    if-eqz v0, :cond_8

    .line 281
    .line 282
    iget-object v2, p0, LA/b0;->r:LF0/y;

    .line 283
    .line 284
    iget-object v2, v2, LF0/y;->a:Lz0/f;

    .line 285
    .line 286
    iget-object v2, v2, Lz0/f;->a:Ljava/lang/String;

    .line 287
    .line 288
    invoke-virtual {p0}, LA/b0;->j()LF0/y;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    iget-object v3, v3, LF0/y;->a:Lz0/f;

    .line 293
    .line 294
    iget-object v3, v3, Lz0/f;->a:Ljava/lang/String;

    .line 295
    .line 296
    invoke-static {v2, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v2

    .line 300
    iget-object v3, v0, Lw/Q;->l:LG/j0;

    .line 301
    .line 302
    if-nez v2, :cond_d

    .line 303
    .line 304
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 305
    .line 306
    invoke-virtual {v3, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 307
    .line 308
    .line 309
    :cond_d
    invoke-virtual {v0}, Lw/Q;->b()Z

    .line 310
    .line 311
    .line 312
    move-result v0

    .line 313
    if-eqz v0, :cond_8

    .line 314
    .line 315
    invoke-virtual {v3}, LG/j0;->getValue()Ljava/lang/Object;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    check-cast v0, Ljava/lang/Boolean;

    .line 320
    .line 321
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    if-eqz v0, :cond_e

    .line 326
    .line 327
    invoke-virtual {p0}, LA/b0;->o()V

    .line 328
    .line 329
    .line 330
    goto/16 :goto_5

    .line 331
    .line 332
    :cond_e
    invoke-virtual {p0}, LA/b0;->k()V

    .line 333
    .line 334
    .line 335
    goto/16 :goto_5

    .line 336
    .line 337
    :goto_9
    invoke-virtual {p2, v1}, LG/p;->p(Z)V

    .line 338
    .line 339
    .line 340
    goto :goto_a

    .line 341
    :cond_f
    const v0, 0x26d2223f

    .line 342
    .line 343
    .line 344
    invoke-virtual {p2, v0}, LG/p;->U(I)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {p2, v1}, LG/p;->p(Z)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {p0}, LA/b0;->k()V

    .line 351
    .line 352
    .line 353
    :goto_a
    invoke-virtual {p2}, LG/p;->t()LG/s0;

    .line 354
    .line 355
    .line 356
    move-result-object p2

    .line 357
    if-eqz p2, :cond_10

    .line 358
    .line 359
    new-instance v0, Lc/d;

    .line 360
    .line 361
    invoke-direct {v0, p0, p1, p3}, Lc/d;-><init>(LA/b0;ZI)V

    .line 362
    .line 363
    .line 364
    iput-object v0, p2, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 365
    .line 366
    :cond_10
    return-void
.end method

.method public static final g(Lw/Q;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lw/Q;->e:LF0/E;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    iget-object v2, p0, Lw/Q;->d:Ly/s;

    .line 7
    .line 8
    iget-object v2, v2, Ly/s;->e:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v2, LF0/y;

    .line 11
    .line 12
    const/4 v3, 0x3

    .line 13
    const-wide/16 v4, 0x0

    .line 14
    .line 15
    invoke-static {v2, v1, v4, v5, v3}, LF0/y;->a(LF0/y;Lz0/f;JI)LF0/y;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object v3, p0, Lw/Q;->t:Lw/r;

    .line 20
    .line 21
    invoke-virtual {v3, v2}, Lw/r;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    iget-object v2, v0, LF0/E;->a:LF0/z;

    .line 25
    .line 26
    iget-object v3, v2, LF0/z;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 27
    .line 28
    :cond_0
    invoke-virtual {v3, v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    iget-object v0, v2, LF0/z;->a:LF0/t;

    .line 35
    .line 36
    invoke-interface {v0}, LF0/t;->f()V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    if-eq v4, v0, :cond_0

    .line 45
    .line 46
    :cond_2
    :goto_0
    iput-object v1, p0, Lw/Q;->e:LF0/E;

    .line 47
    .line 48
    return-void
.end method

.method public static final h(LL0/b;ILF0/F;Lz0/D;ZI)LY/e;
    .locals 1

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    iget-object p2, p2, LF0/F;->b:LD/N;

    .line 4
    .line 5
    invoke-virtual {p2, p1}, LD/N;->a(I)I

    .line 6
    .line 7
    .line 8
    invoke-virtual {p3, p1}, Lz0/D;->c(I)LY/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object p1, LY/e;->e:LY/e;

    .line 14
    .line 15
    :goto_0
    sget p2, Lw/b0;->a:F

    .line 16
    .line 17
    invoke-interface {p0, p2}, LL0/b;->k(F)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    iget p2, p1, LY/e;->a:F

    .line 22
    .line 23
    if-eqz p4, :cond_1

    .line 24
    .line 25
    int-to-float p3, p5

    .line 26
    sub-float/2addr p3, p2

    .line 27
    int-to-float v0, p0

    .line 28
    sub-float/2addr p3, v0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move p3, p2

    .line 31
    :goto_1
    if-eqz p4, :cond_2

    .line 32
    .line 33
    int-to-float p0, p5

    .line 34
    sub-float/2addr p0, p2

    .line 35
    goto :goto_2

    .line 36
    :cond_2
    int-to-float p0, p0

    .line 37
    add-float/2addr p0, p2

    .line 38
    :goto_2
    new-instance p2, LY/e;

    .line 39
    .line 40
    iget p4, p1, LY/e;->b:F

    .line 41
    .line 42
    iget p1, p1, LY/e;->d:F

    .line 43
    .line 44
    invoke-direct {p2, p3, p4, p0, p1}, LY/e;-><init>(FFFF)V

    .line 45
    .line 46
    .line 47
    return-object p2
.end method

.method public static final i(Landroid/view/KeyEvent;I)Z
    .locals 2

    .line 1
    invoke-static {p0}, Li0/c;->u(Landroid/view/KeyEvent;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/16 p0, 0x20

    .line 6
    .line 7
    shr-long/2addr v0, p0

    .line 8
    long-to-int p0, v0

    .line 9
    if-ne p0, p1, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    :goto_0
    return p0
.end method

.method public static final j(LF0/z;Lw/Q;LF0/y;LF0/m;LD/N;)V
    .locals 5

    .line 1
    new-instance v0, LD1/t;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LP/h;

    .line 7
    .line 8
    iget-object v2, p1, Lw/Q;->d:Ly/s;

    .line 9
    .line 10
    iget-object v3, p1, Lw/Q;->t:Lw/r;

    .line 11
    .line 12
    const/16 v4, 0xe

    .line 13
    .line 14
    invoke-direct {v1, v2, v3, v0, v4}, LP/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, LF0/z;->a:LF0/t;

    .line 18
    .line 19
    iget-object v3, p1, Lw/Q;->u:Lw/r;

    .line 20
    .line 21
    invoke-interface {v2, p2, p3, v1, v3}, LF0/t;->d(LF0/y;LF0/m;LP/h;Lw/r;)V

    .line 22
    .line 23
    .line 24
    new-instance p3, LF0/E;

    .line 25
    .line 26
    invoke-direct {p3, p0, v2}, LF0/E;-><init>(LF0/z;LF0/t;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, LF0/z;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 30
    .line 31
    invoke-virtual {p0, p3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iput-object p3, v0, LD1/t;->d:Ljava/lang/Object;

    .line 35
    .line 36
    iput-object p3, p1, Lw/Q;->e:LF0/E;

    .line 37
    .line 38
    invoke-static {p1, p2, p4}, Lw/N;->q(Lw/Q;LF0/y;LD/N;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public static final k(F)I
    .locals 2

    .line 1
    float-to-double v0, p0

    .line 2
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    double-to-float p0, v0

    .line 7
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static final l(LA/s;Lz0/f;)LF0/F;
    .locals 6

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p0, p1, Lz0/f;->a:Ljava/lang/String;

    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    iget-object v0, p1, Lz0/f;->a:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/16 v2, 0x64

    .line 17
    .line 18
    invoke-static {p0, v2}, Ljava/lang/Math;->min(II)I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    const/4 v4, 0x0

    .line 23
    move v5, v4

    .line 24
    :goto_0
    if-ge v5, v3, :cond_0

    .line 25
    .line 26
    invoke-static {v5, v1, v5}, Lw/N;->t(III)V

    .line 27
    .line 28
    .line 29
    add-int/lit8 v5, v5, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-static {p0, v1, p0}, Lw/N;->t(III)V

    .line 33
    .line 34
    .line 35
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    :goto_1
    if-ge v4, v2, :cond_1

    .line 40
    .line 41
    invoke-static {v4, p0, v4}, Lw/N;->u(III)V

    .line 42
    .line 43
    .line 44
    add-int/lit8 v4, v4, 0x1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-static {v1, p0, v1}, Lw/N;->u(III)V

    .line 48
    .line 49
    .line 50
    new-instance p0, LF0/F;

    .line 51
    .line 52
    new-instance v1, LD/N;

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-direct {v1, v2, v0}, LD/N;-><init>(II)V

    .line 63
    .line 64
    .line 65
    invoke-direct {p0, p1, v1}, LF0/F;-><init>(Lz0/f;LD/N;)V

    .line 66
    .line 67
    .line 68
    return-object p0
.end method

.method public static final m(Ljava/lang/String;I)I
    .locals 9

    .line 1
    invoke-static {}, Lc1/i;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lc1/i;->a()Lc1/i;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lc1/i;->b()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x1

    .line 17
    if-ne v2, v3, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v0, v1

    .line 21
    :goto_0
    if-eqz v0, :cond_5

    .line 22
    .line 23
    iget-object v0, v0, Lc1/i;->e:Lc1/f;

    .line 24
    .line 25
    iget-object v2, v0, Lc1/f;->b:LF0/n;

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    const/4 v0, -0x1

    .line 31
    if-ltz p1, :cond_3

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-lt p1, v3, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    instance-of v3, p0, Landroid/text/Spanned;

    .line 41
    .line 42
    const/4 v4, 0x0

    .line 43
    if-eqz v3, :cond_2

    .line 44
    .line 45
    move-object v3, p0

    .line 46
    check-cast v3, Landroid/text/Spanned;

    .line 47
    .line 48
    add-int/lit8 v5, p1, 0x1

    .line 49
    .line 50
    const-class v6, Lc1/v;

    .line 51
    .line 52
    invoke-interface {v3, p1, v5, v6}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    check-cast v5, [Lc1/v;

    .line 57
    .line 58
    array-length v6, v5

    .line 59
    if-lez v6, :cond_2

    .line 60
    .line 61
    aget-object v2, v5, v4

    .line 62
    .line 63
    invoke-interface {v3, v2}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    goto :goto_2

    .line 68
    :cond_2
    add-int/lit8 v3, p1, -0x10

    .line 69
    .line 70
    invoke-static {v4, v3}, Ljava/lang/Math;->max(II)I

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    add-int/lit8 v5, p1, 0x10

    .line 79
    .line 80
    invoke-static {v3, v5}, Ljava/lang/Math;->min(II)I

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    new-instance v8, Lc1/p;

    .line 85
    .line 86
    invoke-direct {v8, p1}, Lc1/p;-><init>(I)V

    .line 87
    .line 88
    .line 89
    const v6, 0x7fffffff

    .line 90
    .line 91
    .line 92
    const/4 v7, 0x1

    .line 93
    move-object v3, p0

    .line 94
    invoke-virtual/range {v2 .. v8}, LF0/n;->u(Ljava/lang/CharSequence;IIIZLc1/o;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    check-cast v2, Lc1/p;

    .line 99
    .line 100
    iget v2, v2, Lc1/p;->f:I

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_3
    :goto_1
    move v2, v0

    .line 104
    :goto_2
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    if-ne v2, v0, :cond_4

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_4
    move-object v1, v3

    .line 112
    :cond_5
    :goto_3
    if-eqz v1, :cond_6

    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    return p0

    .line 119
    :cond_6
    invoke-static {}, Ljava/text/BreakIterator;->getCharacterInstance()Ljava/text/BreakIterator;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v0, p0}, Ljava/text/BreakIterator;->setText(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0, p1}, Ljava/text/BreakIterator;->following(I)I

    .line 127
    .line 128
    .line 129
    move-result p0

    .line 130
    return p0
.end method

.method public static final n(Ljava/lang/CharSequence;I)I
    .locals 3

    .line 1
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    :goto_0
    if-ge p1, v0, :cond_1

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/16 v2, 0xa

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    return p1

    .line 16
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0
.end method

.method public static final o(Ljava/lang/CharSequence;I)I
    .locals 2

    .line 1
    :goto_0
    if-lez p1, :cond_1

    .line 2
    .line 3
    add-int/lit8 v0, p1, -0x1

    .line 4
    .line 5
    invoke-interface {p0, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0xa

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    return p1

    .line 14
    :cond_0
    add-int/lit8 p1, p1, -0x1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public static final p(Ljava/lang/String;I)I
    .locals 11

    .line 1
    invoke-static {}, Lc1/i;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lc1/i;->a()Lc1/i;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lc1/i;->b()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x1

    .line 17
    if-ne v2, v3, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v0, v1

    .line 21
    :goto_0
    if-eqz v0, :cond_5

    .line 22
    .line 23
    add-int/lit8 v2, p1, -0x1

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    iget-object v0, v0, Lc1/i;->e:Lc1/f;

    .line 31
    .line 32
    iget-object v4, v0, Lc1/f;->b:LF0/n;

    .line 33
    .line 34
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    const/4 v0, -0x1

    .line 38
    if-ltz v2, :cond_3

    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-lt v2, v5, :cond_1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    instance-of v5, p0, Landroid/text/Spanned;

    .line 48
    .line 49
    if-eqz v5, :cond_2

    .line 50
    .line 51
    move-object v5, p0

    .line 52
    check-cast v5, Landroid/text/Spanned;

    .line 53
    .line 54
    add-int/lit8 v6, v2, 0x1

    .line 55
    .line 56
    const-class v7, Lc1/v;

    .line 57
    .line 58
    invoke-interface {v5, v2, v6, v7}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    check-cast v6, [Lc1/v;

    .line 63
    .line 64
    array-length v7, v6

    .line 65
    if-lez v7, :cond_2

    .line 66
    .line 67
    aget-object v2, v6, v3

    .line 68
    .line 69
    invoke-interface {v5, v2}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    goto :goto_2

    .line 74
    :cond_2
    add-int/lit8 v5, v2, -0x10

    .line 75
    .line 76
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    add-int/lit8 v5, v2, 0x10

    .line 85
    .line 86
    invoke-static {v3, v5}, Ljava/lang/Math;->min(II)I

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    new-instance v10, Lc1/p;

    .line 91
    .line 92
    invoke-direct {v10, v2}, Lc1/p;-><init>(I)V

    .line 93
    .line 94
    .line 95
    const v8, 0x7fffffff

    .line 96
    .line 97
    .line 98
    const/4 v9, 0x1

    .line 99
    move-object v5, p0

    .line 100
    invoke-virtual/range {v4 .. v10}, LF0/n;->u(Ljava/lang/CharSequence;IIIZLc1/o;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    check-cast v2, Lc1/p;

    .line 105
    .line 106
    iget v2, v2, Lc1/p;->e:I

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_3
    :goto_1
    move v2, v0

    .line 110
    :goto_2
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    if-ne v2, v0, :cond_4

    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_4
    move-object v1, v3

    .line 118
    :cond_5
    :goto_3
    if-eqz v1, :cond_6

    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    return p0

    .line 125
    :cond_6
    invoke-static {}, Ljava/text/BreakIterator;->getCharacterInstance()Ljava/text/BreakIterator;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v0, p0}, Ljava/text/BreakIterator;->setText(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, p1}, Ljava/text/BreakIterator;->preceding(I)I

    .line 133
    .line 134
    .line 135
    move-result p0

    .line 136
    return p0
.end method

.method public static final q(Lw/Q;LF0/y;LD/N;)V
    .locals 11

    .line 1
    invoke-static {}, LQ/t;->c()LQ/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, LQ/i;->f()Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    invoke-static {v0}, LQ/t;->d(LQ/i;)LQ/i;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    :try_start_0
    invoke-virtual {p0}, Lw/Q;->d()Lw/p0;

    .line 18
    .line 19
    .line 20
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    if-nez v3, :cond_1

    .line 22
    .line 23
    invoke-static {v0, v2, v1}, LQ/t;->f(LQ/i;LQ/i;Lkotlin/jvm/functions/Function1;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    :try_start_1
    iget-object v8, p0, Lw/Q;->e:LF0/E;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    .line 29
    if-nez v8, :cond_2

    .line 30
    .line 31
    invoke-static {v0, v2, v1}, LQ/t;->f(LQ/i;LQ/i;Lkotlin/jvm/functions/Function1;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    :try_start_2
    invoke-virtual {p0}, Lw/Q;->c()Lo0/p;

    .line 36
    .line 37
    .line 38
    move-result-object v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 39
    if-nez v7, :cond_3

    .line 40
    .line 41
    invoke-static {v0, v2, v1}, LQ/t;->f(LQ/i;LQ/i;Lkotlin/jvm/functions/Function1;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_3
    :try_start_3
    iget-object v5, p0, Lw/Q;->a:Lw/Y;

    .line 46
    .line 47
    iget-object v6, v3, Lw/p0;->a:Lz0/D;

    .line 48
    .line 49
    invoke-virtual {p0}, Lw/Q;->b()Z

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    move-object v4, p1

    .line 54
    move-object v10, p2

    .line 55
    invoke-static/range {v4 .. v10}, Lw/N;->r(LF0/y;Lw/Y;Lz0/D;Lo0/p;LF0/E;ZLD/N;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 56
    .line 57
    .line 58
    invoke-static {v0, v2, v1}, LQ/t;->f(LQ/i;LQ/i;Lkotlin/jvm/functions/Function1;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :catchall_0
    move-exception p0

    .line 63
    invoke-static {v0, v2, v1}, LQ/t;->f(LQ/i;LQ/i;Lkotlin/jvm/functions/Function1;)V

    .line 64
    .line 65
    .line 66
    throw p0
.end method

.method public static r(LF0/y;Lw/Y;Lz0/D;Lo0/p;LF0/E;ZLD/N;)V
    .locals 2

    .line 1
    if-nez p5, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-wide v0, p0, LF0/y;->b:J

    .line 5
    .line 6
    invoke-static {v0, v1}, Lz0/F;->d(J)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    invoke-virtual {p6, p0}, LD/N;->a(I)I

    .line 11
    .line 12
    .line 13
    iget-object p5, p2, Lz0/D;->a:Lz0/C;

    .line 14
    .line 15
    iget-object p5, p5, Lz0/C;->a:Lz0/f;

    .line 16
    .line 17
    iget-object p5, p5, Lz0/f;->a:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result p5

    .line 23
    if-ge p0, p5, :cond_1

    .line 24
    .line 25
    invoke-virtual {p2, p0}, Lz0/D;->b(I)LY/e;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    if-eqz p0, :cond_2

    .line 31
    .line 32
    add-int/lit8 p0, p0, -0x1

    .line 33
    .line 34
    invoke-virtual {p2, p0}, Lz0/D;->b(I)LY/e;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    iget-object p0, p1, Lw/Y;->g:LL0/b;

    .line 40
    .line 41
    iget-object p2, p1, Lw/Y;->h:LE0/e;

    .line 42
    .line 43
    iget-object p1, p1, Lw/Y;->b:Lz0/G;

    .line 44
    .line 45
    invoke-static {p1, p0, p2}, Lw/c0;->b(Lz0/G;LL0/b;LE0/e;)J

    .line 46
    .line 47
    .line 48
    move-result-wide p0

    .line 49
    new-instance p2, LY/e;

    .line 50
    .line 51
    const-wide p5, 0xffffffffL

    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    and-long/2addr p0, p5

    .line 57
    long-to-int p0, p0

    .line 58
    int-to-float p0, p0

    .line 59
    const/4 p1, 0x0

    .line 60
    const/high16 p5, 0x3f800000    # 1.0f

    .line 61
    .line 62
    invoke-direct {p2, p1, p1, p5, p0}, LY/e;-><init>(FFFF)V

    .line 63
    .line 64
    .line 65
    move-object p0, p2

    .line 66
    :goto_0
    iget p1, p0, LY/e;->a:F

    .line 67
    .line 68
    iget p2, p0, LY/e;->b:F

    .line 69
    .line 70
    invoke-static {p1, p2}, LY/d;->z(FF)J

    .line 71
    .line 72
    .line 73
    move-result-wide p1

    .line 74
    invoke-interface {p3, p1, p2}, Lo0/p;->M(J)J

    .line 75
    .line 76
    .line 77
    move-result-wide p1

    .line 78
    invoke-static {p1, p2}, LY/c;->d(J)F

    .line 79
    .line 80
    .line 81
    move-result p3

    .line 82
    invoke-static {p1, p2}, LY/c;->e(J)F

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    invoke-static {p3, p1}, LY/d;->z(FF)J

    .line 87
    .line 88
    .line 89
    move-result-wide p1

    .line 90
    invoke-virtual {p0}, LY/e;->c()F

    .line 91
    .line 92
    .line 93
    move-result p3

    .line 94
    invoke-virtual {p0}, LY/e;->b()F

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    invoke-static {p3, p0}, LY/d;->E(FF)J

    .line 99
    .line 100
    .line 101
    move-result-wide p5

    .line 102
    invoke-static {p1, p2, p5, p6}, LY/f;->d(JJ)LY/e;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    iget-object p1, p4, LF0/E;->a:LF0/z;

    .line 107
    .line 108
    iget-object p1, p1, LF0/z;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, LF0/E;

    .line 115
    .line 116
    invoke-static {p1, p4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_3

    .line 121
    .line 122
    iget-object p1, p4, LF0/E;->b:LF0/t;

    .line 123
    .line 124
    invoke-interface {p1, p0}, LF0/t;->a(LY/e;)V

    .line 125
    .line 126
    .line 127
    :cond_3
    return-void
.end method

.method public static final s(II)V
    .locals 2

    .line 1
    if-lez p0, :cond_1

    .line 2
    .line 3
    if-lez p1, :cond_1

    .line 4
    .line 5
    if-gt p0, p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const-string v0, "minLines "

    .line 9
    .line 10
    const-string v1, " must be less than or equal to maxLines "

    .line 11
    .line 12
    invoke-static {v0, p0, v1, p1}, LA/m;->e(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1

    .line 26
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string v1, "both minLines "

    .line 29
    .line 30
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p0, " and maxLines "

    .line 37
    .line 38
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string p0, " must be greater than zero"

    .line 45
    .line 46
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 54
    .line 55
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p1
.end method

.method public static final t(III)V
    .locals 2

    .line 1
    if-ltz p0, :cond_0

    .line 2
    .line 3
    if-gt p0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v1, "OffsetMapping.originalToTransformed returned invalid mapping: "

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p2, " -> "

    .line 17
    .line 18
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p0, " is not in range of transformed text [0, "

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const/16 p0, 0x5d

    .line 30
    .line 31
    invoke-static {v0, p1, p0}, LA/m;->g(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p1
.end method

.method public static final u(III)V
    .locals 2

    .line 1
    if-ltz p0, :cond_0

    .line 2
    .line 3
    if-gt p0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v1, "OffsetMapping.transformedToOriginal returned invalid mapping: "

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p2, " -> "

    .line 17
    .line 18
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p0, " is not in range of original text [0, "

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const/16 p0, 0x5d

    .line 30
    .line 31
    invoke-static {v0, p1, p0}, LA/m;->g(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p1
.end method
