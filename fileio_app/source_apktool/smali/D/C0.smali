.class public abstract LD/C0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LG/z;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, LG/W;->i:LG/W;

    .line 2
    .line 3
    sget-object v1, LD/D;->p:LD/D;

    .line 4
    .line 5
    new-instance v2, LG/z;

    .line 6
    .line 7
    invoke-direct {v2, v0, v1}, LG/z;-><init>(LG/M0;Lkotlin/jvm/functions/Function0;)V

    .line 8
    .line 9
    .line 10
    sput-object v2, LD/C0;->a:LG/z;

    .line 11
    .line 12
    return-void
.end method

.method public static final a(Lz0/G;LO/o;LG/p;I)V
    .locals 3

    .line 1
    const v0, -0x1b6f9f5f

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
    invoke-virtual {p2, p0}, LG/p;->f(Ljava/lang/Object;)Z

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
    sget-object v1, LD/C0;->a:LG/z;

    .line 57
    .line 58
    invoke-virtual {p2, v1}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Lz0/G;

    .line 63
    .line 64
    invoke-virtual {v2, p0}, Lz0/G;->d(Lz0/G;)Lz0/G;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v1, v2}, LG/z;->a(Ljava/lang/Object;)LG/q0;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    and-int/lit8 v0, v0, 0x70

    .line 73
    .line 74
    const/16 v2, 0x8

    .line 75
    .line 76
    or-int/2addr v0, v2

    .line 77
    invoke-static {v1, p1, p2, v0}, LG/d;->a(LG/q0;LO/o;LG/p;I)V

    .line 78
    .line 79
    .line 80
    :goto_4
    invoke-virtual {p2}, LG/p;->t()LG/s0;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    if-eqz p2, :cond_6

    .line 85
    .line 86
    new-instance v0, LD/A0;

    .line 87
    .line 88
    const/4 v1, 0x0

    .line 89
    invoke-direct {v0, p3, v1, p0, p1}, LD/A0;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iput-object v0, p2, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 93
    .line 94
    :cond_6
    return-void
.end method

.method public static final b(Ljava/lang/String;LS/q;JJLE0/j;LE0/l;LE0/r;JLK0/h;LK0/g;JIZIILkotlin/jvm/functions/Function1;Lz0/G;LG/p;III)V
    .locals 37

    move-wide/from16 v3, p2

    move-object/from16 v0, p21

    move/from16 v14, p22

    move/from16 v15, p23

    move/from16 v13, p24

    const v1, -0x7a7e7926

    .line 1
    invoke-virtual {v0, v1}, LG/p;->W(I)LG/p;

    and-int/lit8 v1, v14, 0x6

    if-nez v1, :cond_1

    move-object/from16 v1, p0

    invoke-virtual {v0, v1}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    const/4 v6, 0x4

    goto :goto_0

    :cond_0
    const/4 v6, 0x2

    :goto_0
    or-int/2addr v6, v14

    goto :goto_1

    :cond_1
    move-object/from16 v1, p0

    move v6, v14

    :goto_1
    and-int/lit8 v7, v13, 0x2

    if-eqz v7, :cond_3

    or-int/lit8 v6, v6, 0x30

    :cond_2
    move-object/from16 v10, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v10, v14, 0x30

    if-nez v10, :cond_2

    move-object/from16 v10, p1

    invoke-virtual {v0, v10}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_4

    const/16 v11, 0x20

    goto :goto_2

    :cond_4
    const/16 v11, 0x10

    :goto_2
    or-int/2addr v6, v11

    :goto_3
    and-int/lit16 v11, v14, 0x180

    if-nez v11, :cond_6

    invoke-virtual {v0, v3, v4}, LG/p;->e(J)Z

    move-result v11

    if-eqz v11, :cond_5

    const/16 v11, 0x100

    goto :goto_4

    :cond_5
    const/16 v11, 0x80

    :goto_4
    or-int/2addr v6, v11

    :cond_6
    and-int/lit8 v11, v13, 0x8

    const/16 v16, 0x400

    if-eqz v11, :cond_7

    or-int/lit16 v6, v6, 0xc00

    move-wide/from16 v8, p4

    goto :goto_6

    :cond_7
    and-int/lit16 v2, v14, 0xc00

    move-wide/from16 v8, p4

    if-nez v2, :cond_9

    invoke-virtual {v0, v8, v9}, LG/p;->e(J)Z

    move-result v19

    if-eqz v19, :cond_8

    const/16 v19, 0x800

    goto :goto_5

    :cond_8
    move/from16 v19, v16

    :goto_5
    or-int v6, v6, v19

    :cond_9
    :goto_6
    or-int/lit16 v2, v6, 0x6000

    and-int/lit8 v20, v13, 0x20

    const v21, 0x36000

    if-eqz v20, :cond_b

    or-int v2, v6, v21

    :cond_a
    move-object/from16 v6, p7

    goto :goto_8

    :cond_b
    const/high16 v6, 0x30000

    and-int/2addr v6, v14

    if-nez v6, :cond_a

    move-object/from16 v6, p7

    invoke-virtual {v0, v6}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v22

    if-eqz v22, :cond_c

    const/high16 v22, 0x20000

    goto :goto_7

    :cond_c
    const/high16 v22, 0x10000

    :goto_7
    or-int v2, v2, v22

    :goto_8
    and-int/lit8 v22, v13, 0x40

    const/high16 v23, 0x180000

    if-eqz v22, :cond_d

    or-int v2, v2, v23

    move-object/from16 v5, p8

    goto :goto_a

    :cond_d
    and-int v24, v14, v23

    move-object/from16 v5, p8

    if-nez v24, :cond_f

    invoke-virtual {v0, v5}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v25

    if-eqz v25, :cond_e

    const/high16 v25, 0x100000

    goto :goto_9

    :cond_e
    const/high16 v25, 0x80000

    :goto_9
    or-int v2, v2, v25

    :cond_f
    :goto_a
    and-int/lit16 v12, v13, 0x80

    const/high16 v26, 0xc00000

    if-eqz v12, :cond_10

    or-int v2, v2, v26

    move-wide/from16 v5, p9

    goto :goto_c

    :cond_10
    and-int v26, v14, v26

    move-wide/from16 v5, p9

    if-nez v26, :cond_12

    invoke-virtual {v0, v5, v6}, LG/p;->e(J)Z

    move-result v26

    if-eqz v26, :cond_11

    const/high16 v26, 0x800000

    goto :goto_b

    :cond_11
    const/high16 v26, 0x400000

    :goto_b
    or-int v2, v2, v26

    :cond_12
    :goto_c
    const/high16 v26, 0x6000000

    or-int v26, v2, v26

    and-int/lit16 v1, v13, 0x200

    if-eqz v1, :cond_14

    const/high16 v26, 0x36000000

    or-int v26, v2, v26

    :cond_13
    move-object/from16 v2, p12

    goto :goto_e

    :cond_14
    const/high16 v2, 0x30000000

    and-int/2addr v2, v14

    if-nez v2, :cond_13

    move-object/from16 v2, p12

    invoke-virtual {v0, v2}, LG/p;->f(Ljava/lang/Object;)Z

    move-result v27

    if-eqz v27, :cond_15

    const/high16 v27, 0x20000000

    goto :goto_d

    :cond_15
    const/high16 v27, 0x10000000

    :goto_d
    or-int v26, v26, v27

    :goto_e
    and-int/lit16 v2, v13, 0x400

    if-eqz v2, :cond_16

    or-int/lit8 v17, v15, 0x6

    move-wide/from16 v5, p13

    goto :goto_10

    :cond_16
    and-int/lit8 v27, v15, 0x6

    move-wide/from16 v5, p13

    if-nez v27, :cond_18

    invoke-virtual {v0, v5, v6}, LG/p;->e(J)Z

    move-result v27

    if-eqz v27, :cond_17

    const/16 v24, 0x4

    goto :goto_f

    :cond_17
    const/16 v24, 0x2

    :goto_f
    or-int v17, v15, v24

    goto :goto_10

    :cond_18
    move/from16 v17, v15

    :goto_10
    and-int/lit16 v5, v13, 0x800

    if-eqz v5, :cond_19

    or-int/lit8 v17, v17, 0x30

    :goto_11
    move/from16 v6, v17

    goto :goto_13

    :cond_19
    and-int/lit8 v6, v15, 0x30

    if-nez v6, :cond_1b

    move/from16 v6, p15

    invoke-virtual {v0, v6}, LG/p;->d(I)Z

    move-result v24

    if-eqz v24, :cond_1a

    const/16 v18, 0x20

    goto :goto_12

    :cond_1a
    const/16 v18, 0x10

    :goto_12
    or-int v17, v17, v18

    goto :goto_11

    :cond_1b
    move/from16 v6, p15

    goto :goto_11

    :goto_13
    or-int/lit16 v8, v6, 0x180

    and-int/lit16 v9, v13, 0x2000

    if-eqz v9, :cond_1d

    or-int/lit16 v8, v6, 0xd80

    :cond_1c
    move/from16 v6, p17

    goto :goto_15

    :cond_1d
    and-int/lit16 v6, v15, 0xc00

    if-nez v6, :cond_1c

    move/from16 v6, p17

    invoke-virtual {v0, v6}, LG/p;->d(I)Z

    move-result v17

    if-eqz v17, :cond_1e

    const/16 v25, 0x800

    goto :goto_14

    :cond_1e
    move/from16 v25, v16

    :goto_14
    or-int v8, v8, v25

    :goto_15
    or-int v16, v8, v21

    and-int v17, v15, v23

    if-nez v17, :cond_1f

    const v16, 0xb6000

    or-int v16, v8, v16

    :cond_1f
    const v8, 0x12492493

    and-int v8, v26, v8

    const v6, 0x12492492

    if-ne v8, v6, :cond_21

    const v6, 0x92493

    and-int v6, v16, v6

    const v8, 0x92492

    if-ne v6, v8, :cond_21

    invoke-virtual/range {p21 .. p21}, LG/p;->B()Z

    move-result v6

    if-nez v6, :cond_20

    goto :goto_16

    .line 2
    :cond_20
    invoke-virtual/range {p21 .. p21}, LG/p;->P()V

    move-wide/from16 v5, p4

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-wide/from16 v21, p13

    move/from16 v16, p15

    move/from16 v17, p16

    move/from16 v18, p17

    move/from16 v19, p18

    move-object/from16 v20, p19

    move-object/from16 v23, p20

    move-object v2, v10

    move-wide/from16 v10, p9

    goto/16 :goto_25

    .line 3
    :cond_21
    :goto_16
    invoke-virtual/range {p21 .. p21}, LG/p;->R()V

    and-int/lit8 v6, v14, 0x1

    const v8, -0x380001

    if-eqz v6, :cond_23

    invoke-virtual/range {p21 .. p21}, LG/p;->z()Z

    move-result v6

    if-eqz v6, :cond_22

    goto :goto_17

    .line 4
    :cond_22
    invoke-virtual/range {p21 .. p21}, LG/p;->P()V

    and-int v1, v16, v8

    move-wide/from16 v6, p4

    move-object/from16 v11, p6

    move-object/from16 v17, p7

    move-object/from16 v18, p8

    move-wide/from16 v19, p9

    move-object/from16 v2, p12

    move-wide/from16 v21, p13

    move/from16 v5, p15

    move/from16 v8, p16

    move/from16 v9, p17

    move/from16 v12, p18

    move-object/from16 v16, p19

    move-object/from16 v23, p20

    move/from16 v24, v1

    move-object/from16 v1, p11

    goto/16 :goto_20

    :cond_23
    :goto_17
    if-eqz v7, :cond_24

    .line 5
    sget-object v6, LS/n;->a:LS/n;

    move-object v10, v6

    :cond_24
    if-eqz v11, :cond_25

    .line 6
    sget-wide v6, LL0/m;->c:J

    goto :goto_18

    :cond_25
    move-wide/from16 v6, p4

    :goto_18
    const/4 v11, 0x0

    if-eqz v20, :cond_26

    move-object/from16 v17, v11

    goto :goto_19

    :cond_26
    move-object/from16 v17, p7

    :goto_19
    if-eqz v22, :cond_27

    move-object/from16 v18, v11

    goto :goto_1a

    :cond_27
    move-object/from16 v18, p8

    :goto_1a
    if-eqz v12, :cond_28

    .line 7
    sget-wide v19, LL0/m;->c:J

    goto :goto_1b

    :cond_28
    move-wide/from16 v19, p9

    :goto_1b
    if-eqz v1, :cond_29

    move-object v1, v11

    goto :goto_1c

    :cond_29
    move-object/from16 v1, p12

    :goto_1c
    if-eqz v2, :cond_2a

    .line 8
    sget-wide v21, LL0/m;->c:J

    goto :goto_1d

    :cond_2a
    move-wide/from16 v21, p13

    :goto_1d
    const/4 v2, 0x1

    if-eqz v5, :cond_2b

    move v5, v2

    goto :goto_1e

    :cond_2b
    move/from16 v5, p15

    :goto_1e
    if-eqz v9, :cond_2c

    const v9, 0x7fffffff

    goto :goto_1f

    :cond_2c
    move/from16 v9, p17

    .line 9
    :goto_1f
    sget-object v12, LD/C0;->a:LG/z;

    .line 10
    invoke-virtual {v0, v12}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lz0/G;

    and-int v8, v16, v8

    move/from16 v24, v8

    move-object/from16 v16, v11

    move-object/from16 v23, v12

    move v8, v2

    move v12, v8

    move-object v2, v1

    move-object/from16 v1, v16

    :goto_20
    invoke-virtual/range {p21 .. p21}, LG/p;->q()V

    const v13, -0x6cf36ecd

    .line 11
    invoke-virtual {v0, v13}, LG/p;->U(I)V

    const-wide/16 v27, 0x10

    cmp-long v13, v3, v27

    if-eqz v13, :cond_2d

    move-wide/from16 v29, p2

    const/4 v3, 0x0

    goto :goto_23

    :cond_2d
    const v4, -0x6cf36bc8

    .line 12
    invoke-virtual {v0, v4}, LG/p;->U(I)V

    .line 13
    invoke-virtual/range {v23 .. v23}, Lz0/G;->b()J

    move-result-wide v29

    cmp-long v4, v29, v27

    if-eqz v4, :cond_2e

    :goto_21
    const/4 v3, 0x0

    goto :goto_22

    .line 14
    :cond_2e
    sget-object v4, LD/I;->a:LG/z;

    .line 15
    invoke-virtual {v0, v4}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    move-result-object v4

    .line 16
    check-cast v4, LZ/t;

    .line 17
    iget-wide v3, v4, LZ/t;->a:J

    move-wide/from16 v29, v3

    goto :goto_21

    .line 18
    :goto_22
    invoke-virtual {v0, v3}, LG/p;->p(Z)V

    :goto_23
    invoke-virtual {v0, v3}, LG/p;->p(Z)V

    if-eqz v2, :cond_2f

    .line 19
    iget v3, v2, LK0/g;->a:I

    goto :goto_24

    :cond_2f
    const/high16 v3, -0x80000000

    :goto_24
    const v4, 0xfd6f50

    move-object/from16 p4, v23

    move-wide/from16 p5, v29

    move-wide/from16 p7, v6

    move-object/from16 p9, v17

    move-object/from16 p10, v11

    move-object/from16 p11, v18

    move-wide/from16 p12, v19

    move-object/from16 p14, v1

    move/from16 p15, v3

    move-wide/from16 p16, v21

    move/from16 p18, v4

    .line 20
    invoke-static/range {p4 .. p18}, Lz0/G;->e(Lz0/G;JJLE0/l;LE0/j;LE0/r;JLK0/h;IJI)Lz0/G;

    move-result-object v3

    and-int/lit8 v4, v26, 0x7e

    shr-int/lit8 v13, v24, 0x6

    and-int/lit16 v13, v13, 0x1c00

    or-int/2addr v4, v13

    shl-int/lit8 v13, v24, 0x9

    const v24, 0xe000

    and-int v24, v13, v24

    or-int v4, v4, v24

    const/high16 v24, 0x70000

    and-int v24, v13, v24

    or-int v4, v4, v24

    const/high16 v24, 0x380000

    and-int v24, v13, v24

    or-int v4, v4, v24

    const/high16 v24, 0x1c00000

    and-int v13, v13, v24

    or-int/2addr v4, v13

    const/16 v13, 0x100

    const/16 v24, 0x0

    move-object/from16 p4, p0

    move-object/from16 p5, v10

    move-object/from16 p6, v3

    move-object/from16 p7, v16

    move/from16 p8, v5

    move/from16 p9, v8

    move/from16 p10, v9

    move/from16 p11, v12

    move-object/from16 p12, v24

    move-object/from16 p13, p21

    move/from16 p14, v4

    move/from16 p15, v13

    .line 21
    invoke-static/range {p4 .. p15}, Lw/N;->a(Ljava/lang/String;LS/q;Lz0/G;Lkotlin/jvm/functions/Function1;IZIILA/Z;LG/p;II)V

    move-object v13, v2

    move-object v2, v10

    move/from16 v33, v12

    move-object v12, v1

    move-object/from16 v34, v16

    move/from16 v16, v5

    move-wide v5, v6

    move-object v7, v11

    move-wide/from16 v10, v19

    move/from16 v19, v33

    move-object/from16 v20, v34

    move-object/from16 v35, v17

    move/from16 v17, v8

    move-object/from16 v8, v35

    move-object/from16 v36, v18

    move/from16 v18, v9

    move-object/from16 v9, v36

    .line 22
    :goto_25
    invoke-virtual/range {p21 .. p21}, LG/p;->t()LG/s0;

    move-result-object v3

    if-eqz v3, :cond_30

    new-instance v4, LD/B0;

    move-object v0, v4

    move-object/from16 v1, p0

    move-object/from16 v31, v3

    move-object/from16 v32, v4

    move-wide/from16 v3, p2

    move-wide/from16 v14, v21

    move-object/from16 v21, v23

    move/from16 v22, p22

    move/from16 v23, p23

    move/from16 v24, p24

    invoke-direct/range {v0 .. v24}, LD/B0;-><init>(Ljava/lang/String;LS/q;JJLE0/j;LE0/l;LE0/r;JLK0/h;LK0/g;JIZIILkotlin/jvm/functions/Function1;Lz0/G;III)V

    move-object/from16 v0, v31

    move-object/from16 v1, v32

    .line 23
    iput-object v1, v0, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    :cond_30
    return-void
.end method
