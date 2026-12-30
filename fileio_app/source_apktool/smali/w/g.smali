.class public abstract Lw/g;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x28

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    invoke-static {v0, v0}, Li0/c;->b(FF)J

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static final a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;LS/q;ZZLz0/G;Lw/P;Lw/O;ZIILA/s;Lkotlin/jvm/functions/Function1;Lq/i;LZ/J;Lkotlin/jvm/functions/Function3;LG/p;II)V
    .locals 45

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v7, p6

    move/from16 v15, p8

    move-object/from16 v0, p16

    move/from16 v6, p17

    move/from16 v5, p18

    const v3, 0x3857730f

    .line 1
    invoke-virtual {v0, v3}, LG/p;->W(I)LG/p;

    and-int/lit8 v3, v6, 0x6

    if-nez v3, :cond_1

    invoke-virtual {v0, v1}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v6

    goto :goto_1

    :cond_1
    move v3, v6

    :goto_1
    and-int/lit8 v8, v6, 0x30

    if-nez v8, :cond_3

    invoke-virtual {v0, v2}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    const/16 v8, 0x20

    goto :goto_2

    :cond_2
    const/16 v8, 0x10

    :goto_2
    or-int/2addr v3, v8

    :cond_3
    and-int/lit16 v8, v6, 0x180

    move-object/from16 v13, p2

    if-nez v8, :cond_5

    invoke-virtual {v0, v13}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_4

    const/16 v8, 0x100

    goto :goto_3

    :cond_4
    const/16 v8, 0x80

    :goto_3
    or-int/2addr v3, v8

    :cond_5
    or-int/lit16 v3, v3, 0x6c00

    const/high16 v8, 0x30000

    and-int v9, v6, v8

    const/high16 v11, 0x20000

    move-object/from16 v12, p5

    if-nez v9, :cond_7

    invoke-virtual {v0, v12}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_6

    move v9, v11

    goto :goto_4

    :cond_6
    const/high16 v9, 0x10000

    :goto_4
    or-int/2addr v3, v9

    :cond_7
    const/high16 v9, 0x180000

    and-int/2addr v9, v6

    if-nez v9, :cond_9

    invoke-virtual {v0, v7}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_8

    const/high16 v9, 0x100000

    goto :goto_5

    :cond_8
    const/high16 v9, 0x80000

    :goto_5
    or-int/2addr v3, v9

    :cond_9
    const/high16 v9, 0xc00000

    or-int/2addr v3, v9

    const/high16 v9, 0x6000000

    and-int/2addr v9, v6

    if-nez v9, :cond_b

    invoke-virtual {v0, v15}, LG/p;->g(Z)Z

    move-result v9

    if-eqz v9, :cond_a

    const/high16 v9, 0x4000000

    goto :goto_6

    :cond_a
    const/high16 v9, 0x2000000

    :goto_6
    or-int/2addr v3, v9

    :cond_b
    const/high16 v9, 0x30000000

    and-int/2addr v9, v6

    if-nez v9, :cond_c

    const/high16 v9, 0x10000000

    or-int/2addr v3, v9

    :cond_c
    or-int/lit16 v9, v5, 0xdb6

    and-int/lit16 v10, v5, 0x6000

    if-nez v10, :cond_e

    move-object/from16 v10, p14

    invoke-virtual {v0, v10}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_d

    const/16 v17, 0x4000

    goto :goto_7

    :cond_d
    const/16 v17, 0x2000

    :goto_7
    or-int v9, v9, v17

    goto :goto_8

    :cond_e
    move-object/from16 v10, p14

    :goto_8
    and-int/2addr v8, v5

    if-nez v8, :cond_10

    move-object/from16 v8, p15

    invoke-virtual {v0, v8}, LG/p;->h(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_f

    move/from16 v16, v11

    goto :goto_9

    :cond_f
    const/high16 v16, 0x10000

    :goto_9
    or-int v9, v9, v16

    :goto_a
    move/from16 v16, v9

    goto :goto_b

    :cond_10
    move-object/from16 v8, p15

    goto :goto_a

    :goto_b
    const v9, 0x12492493

    and-int/2addr v9, v3

    const v11, 0x12492492

    if-ne v9, v11, :cond_12

    const v9, 0x12493

    and-int v9, v16, v9

    const v11, 0x12492

    if-ne v9, v11, :cond_12

    invoke-virtual/range {p16 .. p16}, LG/p;->B()Z

    move-result v9

    if-nez v9, :cond_11

    goto :goto_c

    .line 2
    :cond_11
    invoke-virtual/range {p16 .. p16}, LG/p;->P()V

    move/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v8, p7

    move/from16 v10, p9

    move/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    goto/16 :goto_1b

    .line 3
    :cond_12
    :goto_c
    invoke-virtual/range {p16 .. p16}, LG/p;->R()V

    and-int/lit8 v9, v6, 0x1

    const v11, -0x70000001

    const/16 v19, 0x1

    if-eqz v9, :cond_14

    invoke-virtual/range {p16 .. p16}, LG/p;->z()Z

    move-result v9

    if-eqz v9, :cond_13

    goto :goto_d

    .line 4
    :cond_13
    invoke-virtual/range {p16 .. p16}, LG/p;->P()V

    and-int/2addr v3, v11

    move/from16 v35, p4

    move-object/from16 v36, p7

    move/from16 v37, p9

    move/from16 v38, p10

    move-object/from16 v39, p11

    move-object/from16 v40, p12

    move-object/from16 v41, p13

    move v11, v3

    move/from16 v3, p3

    goto :goto_f

    .line 5
    :cond_14
    :goto_d
    sget-object v9, Lw/O;->g:Lw/O;

    if-eqz v15, :cond_15

    move/from16 v20, v19

    goto :goto_e

    :cond_15
    const v20, 0x7fffffff

    :goto_e
    and-int/2addr v3, v11

    .line 6
    sget-object v11, LF0/G;->a:LA/s;

    .line 7
    sget-object v21, Lw/e;->f:Lw/e;

    move-object/from16 v36, v9

    move-object/from16 v39, v11

    move/from16 v38, v19

    move/from16 v37, v20

    move-object/from16 v40, v21

    const/16 v35, 0x0

    const/16 v41, 0x0

    move v11, v3

    move/from16 v3, v38

    .line 8
    :goto_f
    invoke-virtual/range {p16 .. p16}, LG/p;->q()V

    .line 9
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v9

    .line 10
    sget-object v4, LG/l;->a:LG/W;

    sget-object v14, LG/W;->i:LG/W;

    const/4 v5, 0x6

    if-ne v9, v4, :cond_16

    .line 11
    new-instance v9, LF0/y;

    const-wide/16 v12, 0x0

    invoke-direct {v9, v1, v12, v13, v5}, LF0/y;-><init>(Ljava/lang/String;JI)V

    .line 12
    invoke-static {v9, v14}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    move-result-object v9

    .line 13
    invoke-virtual {v0, v9}, LG/p;->e0(Ljava/lang/Object;)V

    .line 14
    :cond_16
    move-object v13, v9

    check-cast v13, LG/c0;

    .line 15
    invoke-interface {v13}, LG/S0;->getValue()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LF0/y;

    .line 16
    iget-wide v5, v9, LF0/y;->b:J

    .line 17
    new-instance v12, LF0/y;

    new-instance v8, Lz0/f;

    move/from16 p3, v3

    const/4 v3, 0x6

    const/4 v10, 0x0

    invoke-direct {v8, v1, v10, v3}, Lz0/f;-><init>(Ljava/lang/String;Ljava/util/ArrayList;I)V

    iget-object v3, v9, LF0/y;->c:Lz0/F;

    invoke-direct {v12, v8, v5, v6, v3}, LF0/y;-><init>(Lz0/f;JLz0/F;)V

    .line 18
    invoke-virtual {v0, v12}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v3

    .line 19
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v5

    if-nez v3, :cond_17

    if-ne v5, v4, :cond_18

    .line 20
    :cond_17
    new-instance v5, LA/g0;

    const/16 v3, 0xb

    invoke-direct {v5, v12, v3, v13}, LA/g0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 21
    invoke-virtual {v0, v5}, LG/p;->e0(Ljava/lang/Object;)V

    .line 22
    :cond_18
    check-cast v5, Lkotlin/jvm/functions/Function0;

    invoke-static {v5, v0}, LG/d;->g(Lkotlin/jvm/functions/Function0;LG/p;)V

    and-int/lit8 v3, v11, 0xe

    const/4 v5, 0x4

    if-ne v3, v5, :cond_19

    move/from16 v3, v19

    goto :goto_10

    :cond_19
    const/4 v3, 0x0

    .line 23
    :goto_10
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v5

    if-nez v3, :cond_1a

    if-ne v5, v4, :cond_1b

    .line 24
    :cond_1a
    invoke-static {v1, v14}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    move-result-object v5

    .line 25
    invoke-virtual {v0, v5}, LG/p;->e0(Ljava/lang/Object;)V

    .line 26
    :cond_1b
    check-cast v5, LG/c0;

    .line 27
    invoke-virtual/range {p6 .. p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    new-instance v27, LF0/m;

    .line 29
    new-instance v3, LF0/o;

    iget v6, v7, Lw/P;->a:I

    invoke-direct {v3, v6}, LF0/o;-><init>(I)V

    const/4 v8, -0x1

    .line 30
    invoke-static {v6, v8}, LF0/o;->a(II)Z

    move-result v6

    if-nez v6, :cond_1c

    goto :goto_11

    :cond_1c
    move-object v3, v10

    :goto_11
    if-eqz v3, :cond_1d

    iget v3, v3, LF0/o;->a:I

    goto :goto_12

    :cond_1d
    const/4 v3, 0x0

    .line 31
    :goto_12
    iget-object v6, v7, Lw/P;->b:Ljava/lang/Boolean;

    if-eqz v6, :cond_1e

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    goto :goto_13

    :cond_1e
    move/from16 v6, v19

    .line 32
    :goto_13
    new-instance v9, LF0/p;

    iget v14, v7, Lw/P;->c:I

    invoke-direct {v9, v14}, LF0/p;-><init>(I)V

    const/4 v8, 0x0

    .line 33
    invoke-static {v14, v8}, LF0/p;->a(II)Z

    move-result v14

    if-nez v14, :cond_1f

    goto :goto_14

    :cond_1f
    move-object v9, v10

    :goto_14
    if-eqz v9, :cond_20

    iget v9, v9, LF0/p;->a:I

    move v14, v9

    goto :goto_15

    :cond_20
    move/from16 v14, v19

    .line 34
    :goto_15
    new-instance v9, LF0/l;

    iget v8, v7, Lw/P;->d:I

    invoke-direct {v9, v8}, LF0/l;-><init>(I)V

    const/4 v10, -0x1

    .line 35
    invoke-static {v8, v10}, LF0/l;->a(II)Z

    move-result v8

    if-nez v8, :cond_21

    goto :goto_16

    :cond_21
    const/4 v9, 0x0

    :goto_16
    if-eqz v9, :cond_22

    iget v8, v9, LF0/l;->a:I

    move/from16 v18, v8

    goto :goto_17

    :cond_22
    move/from16 v18, v19

    .line 36
    :goto_17
    iget-object v8, v7, Lw/P;->f:LG0/b;

    if-nez v8, :cond_23

    .line 37
    sget-object v8, LG0/b;->f:LG0/b;

    :cond_23
    move-object/from16 v20, v8

    const/16 v21, 0x0

    move-object/from16 v8, v27

    move/from16 v9, p8

    move v10, v3

    move v3, v11

    move v11, v6

    move-object v6, v12

    move v12, v14

    move-object v14, v13

    move/from16 v13, v18

    move-object/from16 v42, v14

    const/16 v1, 0x20

    move-object/from16 v14, v20

    .line 38
    invoke-direct/range {v8 .. v14}, LF0/m;-><init>(ZIZIILG0/b;)V

    xor-int/lit8 v24, v15, 0x1

    if-eqz v15, :cond_24

    move/from16 v26, v19

    goto :goto_18

    :cond_24
    move/from16 v26, v38

    :goto_18
    if-eqz v15, :cond_25

    move/from16 v25, v19

    goto :goto_19

    :cond_25
    move/from16 v25, v37

    .line 39
    :goto_19
    invoke-virtual {v0, v5}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v8

    and-int/lit8 v9, v3, 0x70

    if-ne v9, v1, :cond_26

    goto :goto_1a

    :cond_26
    move/from16 v19, v21

    :goto_1a
    or-int v1, v8, v19

    .line 40
    invoke-virtual/range {p16 .. p16}, LG/p;->K()Ljava/lang/Object;

    move-result-object v8

    if-nez v1, :cond_27

    if-ne v8, v4, :cond_28

    .line 41
    :cond_27
    new-instance v8, LP/h;

    const/16 v1, 0xc

    move-object/from16 v9, v42

    invoke-direct {v8, v2, v9, v5, v1}, LP/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 42
    invoke-virtual {v0, v8}, LG/p;->e0(Ljava/lang/Object;)V

    .line 43
    :cond_28
    move-object/from16 v17, v8

    check-cast v17, Lkotlin/jvm/functions/Function1;

    and-int/lit16 v1, v3, 0x380

    shr-int/lit8 v4, v3, 0x6

    and-int/lit16 v4, v4, 0x1c00

    or-int/2addr v1, v4

    shl-int/lit8 v4, v16, 0x9

    const v5, 0xe000

    and-int v8, v4, v5

    or-int/2addr v1, v8

    const/high16 v8, 0x70000

    and-int v9, v4, v8

    or-int/2addr v1, v9

    const/high16 v9, 0x380000

    and-int/2addr v9, v4

    or-int/2addr v1, v9

    const/high16 v9, 0x1c00000

    and-int/2addr v4, v9

    or-int v33, v1, v4

    shr-int/lit8 v1, v3, 0xf

    and-int/lit16 v1, v1, 0x380

    and-int/lit16 v4, v3, 0x1c00

    or-int/2addr v1, v4

    and-int/2addr v3, v5

    or-int/2addr v1, v3

    and-int v3, v16, v8

    or-int v34, v1, v3

    move-object/from16 v16, v6

    move-object/from16 v18, p2

    move-object/from16 v19, p5

    move-object/from16 v20, v39

    move-object/from16 v21, v40

    move-object/from16 v22, v41

    move-object/from16 v23, p14

    move-object/from16 v28, v36

    move/from16 v29, p3

    move/from16 v30, v35

    move-object/from16 v31, p15

    move-object/from16 v32, p16

    .line 44
    invoke-static/range {v16 .. v34}, Lw/N;->c(LF0/y;Lkotlin/jvm/functions/Function1;LS/q;Lz0/G;LA/s;Lkotlin/jvm/functions/Function1;Lq/i;LZ/J;ZIILF0/m;Lw/O;ZZLkotlin/jvm/functions/Function3;LG/p;II)V

    move/from16 v4, p3

    move/from16 v5, v35

    move-object/from16 v8, v36

    move/from16 v10, v37

    move/from16 v11, v38

    move-object/from16 v12, v39

    move-object/from16 v13, v40

    move-object/from16 v14, v41

    .line 45
    :goto_1b
    invoke-virtual/range {p16 .. p16}, LG/p;->t()LG/s0;

    move-result-object v9

    if-eqz v9, :cond_29

    new-instance v6, Lw/f;

    move-object v0, v6

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v43, v6

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v44, v9

    move/from16 v9, p8

    move-object/from16 v15, p14

    move-object/from16 v16, p15

    move/from16 v17, p17

    move/from16 v18, p18

    invoke-direct/range {v0 .. v18}, Lw/f;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;LS/q;ZZLz0/G;Lw/P;Lw/O;ZIILA/s;Lkotlin/jvm/functions/Function1;Lq/i;LZ/J;Lkotlin/jvm/functions/Function3;II)V

    move-object/from16 v1, v43

    move-object/from16 v0, v44

    .line 46
    iput-object v1, v0, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    :cond_29
    return-void
.end method
