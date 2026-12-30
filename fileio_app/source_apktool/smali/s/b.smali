.class public final Ls/b;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ls/u;

.field public final synthetic g:Lr/H;

.field public final synthetic h:Z

.field public final synthetic i:Lr/h;

.field public final synthetic j:Z

.field public final synthetic k:I

.field public final synthetic l:LS/c;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LS/q;Ls/u;Lr/H;ZLr/h;LS/c;Lp/m;ZLkotlin/jvm/functions/Function1;I)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Ls/b;->e:I

    .line 1
    iput-object p1, p0, Ls/b;->m:Ljava/lang/Object;

    iput-object p2, p0, Ls/b;->f:Ls/u;

    iput-object p3, p0, Ls/b;->g:Lr/H;

    iput-boolean p4, p0, Ls/b;->h:Z

    iput-object p5, p0, Ls/b;->i:Lr/h;

    iput-object p6, p0, Ls/b;->l:LS/c;

    iput-object p7, p0, Ls/b;->n:Ljava/lang/Object;

    iput-boolean p8, p0, Ls/b;->j:Z

    iput-object p9, p0, Ls/b;->o:Ljava/lang/Object;

    iput p10, p0, Ls/b;->k:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Ls/u;Lr/H;ZLJ1/c;Lr/h;Lr/f;ZILR1/d;LZ/A;LS/c;LS/h;)V
    .locals 0

    const/4 p6, 0x1

    iput p6, p0, Ls/b;->e:I

    .line 2
    iput-object p1, p0, Ls/b;->f:Ls/u;

    iput-object p2, p0, Ls/b;->g:Lr/H;

    iput-boolean p3, p0, Ls/b;->h:Z

    iput-object p4, p0, Ls/b;->m:Ljava/lang/Object;

    iput-object p5, p0, Ls/b;->i:Lr/h;

    iput-boolean p7, p0, Ls/b;->j:Z

    iput p8, p0, Ls/b;->k:I

    iput-object p9, p0, Ls/b;->n:Ljava/lang/Object;

    iput-object p11, p0, Ls/b;->l:LS/c;

    iput-object p12, p0, Ls/b;->o:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 53

    move-object/from16 v1, p0

    iget v0, v1, Ls/b;->e:I

    packed-switch v0, :pswitch_data_0

    .line 1
    move-object/from16 v0, p1

    check-cast v0, Lt/u;

    move-object/from16 v2, p2

    check-cast v2, LL0/a;

    .line 2
    iget-wide v14, v2, LL0/a;->a:J

    .line 3
    iget-object v13, v1, Ls/b;->f:Ls/u;

    iget-object v2, v13, Ls/u;->r:LG/c0;

    .line 4
    invoke-interface {v2}, LG/S0;->getValue()Ljava/lang/Object;

    .line 5
    iget-boolean v2, v13, Ls/u;->b:Z

    if-nez v2, :cond_1

    .line 6
    iget-object v2, v0, Lt/u;->e:Lo0/W;

    .line 7
    invoke-interface {v2}, Lo0/m;->A()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    const/16 v23, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/16 v23, 0x1

    .line 8
    :goto_1
    sget-object v10, Lp/N;->d:Lp/N;

    .line 9
    invoke-static {v14, v15, v10}, LY/h;->j(JLp/N;)V

    .line 10
    iget-object v2, v0, Lt/u;->e:Lo0/W;

    .line 11
    invoke-interface {v2}, Lo0/m;->getLayoutDirection()LL0/k;

    move-result-object v2

    .line 12
    iget-object v3, v1, Ls/b;->g:Lr/H;

    invoke-virtual {v3, v2}, Lr/H;->b(LL0/k;)F

    move-result v2

    .line 13
    iget-object v4, v0, Lt/u;->e:Lo0/W;

    invoke-interface {v4, v2}, LL0/b;->k(F)I

    move-result v2

    .line 14
    iget-object v4, v0, Lt/u;->e:Lo0/W;

    .line 15
    invoke-interface {v4}, Lo0/m;->getLayoutDirection()LL0/k;

    move-result-object v4

    .line 16
    invoke-virtual {v3, v4}, Lr/H;->c(LL0/k;)F

    move-result v4

    .line 17
    iget-object v5, v0, Lt/u;->e:Lo0/W;

    invoke-interface {v5, v4}, LL0/b;->k(F)I

    move-result v4

    .line 18
    invoke-virtual {v3}, Lr/H;->d()F

    move-result v5

    .line 19
    iget-object v6, v0, Lt/u;->e:Lo0/W;

    .line 20
    invoke-interface {v6, v5}, LL0/b;->k(F)I

    move-result v5

    .line 21
    invoke-virtual {v3}, Lr/H;->a()F

    move-result v3

    .line 22
    iget-object v9, v0, Lt/u;->e:Lo0/W;

    invoke-interface {v9, v3}, LL0/b;->k(F)I

    move-result v3

    add-int v8, v5, v3

    add-int v7, v2, v4

    .line 23
    iget-boolean v6, v1, Ls/b;->h:Z

    if-nez v6, :cond_2

    move v3, v5

    goto :goto_2

    :cond_2
    if-eqz v6, :cond_3

    goto :goto_2

    :cond_3
    move v3, v4

    :goto_2
    sub-int v26, v8, v3

    neg-int v4, v7

    neg-int v11, v8

    move-object/from16 v16, v13

    .line 24
    invoke-static {v4, v11, v14, v15}, LF1/a;->U(IIJ)J

    move-result-wide v12

    .line 25
    iget-object v4, v1, Ls/b;->m:Ljava/lang/Object;

    check-cast v4, LJ1/c;

    invoke-interface {v4}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v4

    move-object v11, v4

    check-cast v11, Ls/h;

    .line 26
    iget-object v4, v11, Ls/h;->c:Ls/c;

    move/from16 v17, v3

    .line 27
    invoke-static {v12, v13}, LL0/a;->h(J)I

    move-result v3

    move/from16 v18, v7

    .line 28
    invoke-static {v12, v13}, LL0/a;->g(J)I

    move-result v7

    move-object/from16 v19, v10

    .line 29
    iget-object v10, v4, Ls/c;->a:LG/g0;

    .line 30
    invoke-virtual {v10, v3}, LG/g0;->h(I)V

    .line 31
    iget-object v3, v4, Ls/c;->b:LG/g0;

    invoke-virtual {v3, v7}, LG/g0;->h(I)V

    .line 32
    const-string v10, "null verticalArrangement when isVertical == true"

    iget-object v7, v1, Ls/b;->i:Lr/h;

    if-eqz v7, :cond_76

    .line 33
    invoke-interface {v7}, Lr/h;->a()F

    move-result v3

    .line 34
    invoke-interface {v9, v3}, LL0/b;->k(F)I

    move-result v27

    .line 35
    invoke-virtual {v11}, Ls/h;->c()I

    move-result v3

    .line 36
    invoke-static {v14, v15}, LL0/a;->g(J)I

    move-result v4

    sub-int/2addr v4, v8

    if-eqz v6, :cond_5

    if-lez v4, :cond_4

    goto :goto_3

    :cond_4
    add-int/2addr v5, v4

    .line 37
    invoke-static {v2, v5}, La/a;->d(II)J

    move-result-wide v20

    goto :goto_4

    .line 38
    :cond_5
    :goto_3
    invoke-static {v2, v5}, La/a;->d(II)J

    move-result-wide v20

    .line 39
    :goto_4
    new-instance v5, Ls/j;

    iget-boolean v2, v1, Ls/b;->h:Z

    move-wide/from16 v24, v14

    iget-object v14, v1, Ls/b;->f:Ls/u;

    iget-object v15, v1, Ls/b;->l:LS/c;

    move/from16 v22, v2

    iget-object v2, v1, Ls/b;->o:Ljava/lang/Object;

    move-object/from16 v28, v2

    check-cast v28, LS/h;

    move-object v2, v5

    move/from16 v30, v3

    move/from16 v31, v4

    move/from16 v29, v17

    move-wide v3, v12

    move-object/from16 v32, v5

    move-object v5, v11

    move/from16 v17, v6

    move-object v6, v0

    move-object/from16 v34, v7

    move/from16 v33, v18

    move/from16 v7, v30

    move/from16 v35, v8

    move/from16 v8, v27

    move-object/from16 v36, v9

    move-object v9, v15

    move-object v15, v10

    move-object/from16 v37, v19

    move-object/from16 v10, v28

    move-object/from16 v28, v0

    move-object v0, v11

    move/from16 v11, v22

    move-wide/from16 v38, v12

    const/4 v13, 0x0

    move/from16 v12, v29

    move-object/from16 v1, v16

    move/from16 v13, v26

    move-object/from16 v16, v14

    move-object/from16 v43, v15

    move-wide/from16 v41, v24

    move-wide/from16 v14, v20

    invoke-direct/range {v2 .. v16}, Ls/j;-><init>(JLs/h;Lt/u;IILS/c;LS/h;ZIIJLs/u;)V

    .line 40
    invoke-static {}, LQ/t;->c()LQ/i;

    move-result-object v2

    if-eqz v2, :cond_6

    .line 41
    invoke-virtual {v2}, LQ/i;->f()Lkotlin/jvm/functions/Function1;

    move-result-object v4

    goto :goto_5

    :cond_6
    const/4 v4, 0x0

    .line 42
    :goto_5
    invoke-static {v2}, LQ/t;->d(LQ/i;)LQ/i;

    move-result-object v5

    .line 43
    :try_start_0
    iget-object v6, v1, Ls/u;->d:LC/F;

    .line 44
    iget-object v7, v6, LC/F;->b:Ljava/lang/Object;

    check-cast v7, LG/g0;

    .line 45
    invoke-virtual {v7}, LG/g0;->g()I

    move-result v7

    .line 46
    iget-object v8, v6, LC/F;->d:Ljava/lang/Object;

    invoke-static {v7, v8, v0}, LY/f;->r(ILjava/lang/Object;Ls/h;)I

    move-result v8

    if-eq v7, v8, :cond_7

    .line 47
    iget-object v9, v6, LC/F;->b:Ljava/lang/Object;

    check-cast v9, LG/g0;

    .line 48
    invoke-virtual {v9, v8}, LG/g0;->h(I)V

    .line 49
    iget-object v9, v6, LC/F;->e:Ljava/lang/Object;

    check-cast v9, Lt/v;

    .line 50
    iget v10, v9, Lt/v;->e:I

    if-eq v7, v10, :cond_7

    .line 51
    iput v7, v9, Lt/v;->e:I

    .line 52
    div-int/lit8 v7, v7, 0x1e

    mul-int/lit8 v7, v7, 0x1e

    add-int/lit8 v10, v7, -0x64

    const/4 v15, 0x0

    .line 53
    invoke-static {v10, v15}, Ljava/lang/Math;->max(II)I

    move-result v10

    add-int/lit16 v7, v7, 0x82

    .line 54
    invoke-static {v10, v7}, La/a;->O(II)LI1/d;

    move-result-object v7

    .line 55
    iget-object v9, v9, Lt/v;->d:LG/j0;

    .line 56
    invoke-virtual {v9, v7}, LG/j0;->setValue(Ljava/lang/Object;)V

    goto :goto_6

    :catchall_0
    move-exception v0

    goto/16 :goto_49

    :cond_7
    const/4 v15, 0x0

    .line 57
    :goto_6
    iget-object v6, v6, LC/F;->c:Ljava/lang/Object;

    check-cast v6, LG/g0;

    .line 58
    invoke-virtual {v6}, LG/g0;->g()I

    move-result v12
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    invoke-static {v2, v5, v4}, LQ/t;->f(LQ/i;LQ/i;Lkotlin/jvm/functions/Function1;)V

    .line 60
    iget-object v2, v1, Ls/u;->n:Lk0/h;

    iget-object v4, v2, Lk0/h;->a:LI/d;

    .line 61
    invoke-virtual {v4}, LI/d;->l()Z

    move-result v4

    .line 62
    sget-object v14, Ls1/t;->d:Ls1/t;

    iget-object v5, v1, Ls/u;->q:Lt/x;

    if-nez v4, :cond_8

    .line 63
    iget-object v4, v5, Lt/x;->d:LQ/s;

    .line 64
    invoke-virtual {v4}, LQ/s;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_8

    move-object v4, v14

    goto/16 :goto_b

    .line 65
    :cond_8
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 66
    iget-object v2, v2, Lk0/h;->a:LI/d;

    invoke-virtual {v2}, LI/d;->l()Z

    move-result v6

    if-eqz v6, :cond_12

    .line 67
    new-instance v6, LI1/d;

    .line 68
    invoke-virtual {v2}, LI/d;->k()Z

    move-result v7

    const-string v9, "MutableVector is empty."

    if-nez v7, :cond_11

    .line 69
    iget-object v7, v2, LI/d;->d:[Ljava/lang/Object;

    .line 70
    aget-object v10, v7, v15

    .line 71
    check-cast v10, Lt/i;

    .line 72
    iget v10, v10, Lt/i;->a:I

    .line 73
    iget v11, v2, LI/d;->f:I

    if-lez v11, :cond_b

    move v13, v15

    .line 74
    :cond_9
    aget-object v16, v7, v13

    move-object/from16 v3, v16

    check-cast v3, Lt/i;

    .line 75
    iget v3, v3, Lt/i;->a:I

    if-ge v3, v10, :cond_a

    move v10, v3

    :cond_a
    add-int/lit8 v13, v13, 0x1

    if-lt v13, v11, :cond_9

    :cond_b
    if-ltz v10, :cond_10

    .line 76
    invoke-virtual {v2}, LI/d;->k()Z

    move-result v3

    if-nez v3, :cond_f

    .line 77
    iget-object v3, v2, LI/d;->d:[Ljava/lang/Object;

    .line 78
    aget-object v7, v3, v15

    .line 79
    check-cast v7, Lt/i;

    .line 80
    iget v7, v7, Lt/i;->b:I

    .line 81
    iget v2, v2, LI/d;->f:I

    if-lez v2, :cond_e

    move v9, v15

    .line 82
    :cond_c
    aget-object v11, v3, v9

    check-cast v11, Lt/i;

    .line 83
    iget v11, v11, Lt/i;->b:I

    if-le v11, v7, :cond_d

    move v7, v11

    :cond_d
    add-int/lit8 v9, v9, 0x1

    if-lt v9, v2, :cond_c

    .line 84
    :cond_e
    invoke-virtual {v0}, Ls/h;->c()I

    move-result v2

    const/4 v3, 0x1

    sub-int/2addr v2, v3

    invoke-static {v7, v2}, Ljava/lang/Math;->min(II)I

    move-result v2

    .line 85
    invoke-direct {v6, v10, v2, v3}, LI1/b;-><init>(III)V

    goto :goto_7

    .line 86
    :cond_f
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0, v9}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 87
    :cond_10
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "negative minIndex"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 88
    :cond_11
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0, v9}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 89
    :cond_12
    sget-object v6, LI1/d;->g:LI1/d;

    .line 90
    :goto_7
    iget-object v2, v5, Lt/x;->d:LQ/s;

    .line 91
    invoke-virtual {v2}, LQ/s;->size()I

    move-result v2

    move v3, v15

    :goto_8
    if-ge v3, v2, :cond_15

    .line 92
    invoke-virtual {v5, v3}, Lt/x;->get(I)Ljava/lang/Object;

    move-result-object v7

    .line 93
    check-cast v7, Lt/w;

    .line 94
    iget-object v9, v7, Lt/w;->a:Ljava/lang/Object;

    .line 95
    iget-object v7, v7, Lt/w;->c:LG/g0;

    .line 96
    invoke-virtual {v7}, LG/g0;->g()I

    move-result v7

    .line 97
    invoke-static {v7, v9, v0}, LY/f;->r(ILjava/lang/Object;Ls/h;)I

    move-result v7

    .line 98
    iget v9, v6, LI1/b;->d:I

    .line 99
    iget v10, v6, LI1/b;->e:I

    if-gt v7, v10, :cond_13

    if-gt v9, v7, :cond_13

    goto :goto_9

    :cond_13
    if-ltz v7, :cond_14

    .line 100
    invoke-virtual {v0}, Ls/h;->c()I

    move-result v9

    if-ge v7, v9, :cond_14

    .line 101
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_14
    :goto_9
    add-int/lit8 v3, v3, 0x1

    goto :goto_8

    .line 102
    :cond_15
    iget v2, v6, LI1/b;->d:I

    .line 103
    iget v3, v6, LI1/b;->e:I

    if-gt v2, v3, :cond_16

    .line 104
    :goto_a
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eq v2, v3, :cond_16

    add-int/lit8 v2, v2, 0x1

    goto :goto_a

    .line 105
    :cond_16
    :goto_b
    invoke-interface/range {v36 .. v36}, Lo0/m;->A()Z

    move-result v2

    if-nez v2, :cond_18

    if-nez v23, :cond_17

    goto :goto_d

    .line 106
    :cond_17
    iget-object v2, v1, Ls/u;->v:Lm/j;

    .line 107
    iget-object v2, v2, Lm/j;->e:LG/j0;

    .line 108
    invoke-virtual {v2}, LG/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    .line 109
    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    :goto_c
    move-object v11, v1

    move-object/from16 v1, p0

    goto :goto_e

    .line 110
    :cond_18
    :goto_d
    iget v2, v1, Ls/u;->g:F

    goto :goto_c

    .line 111
    :goto_e
    iget-boolean v3, v1, Ls/b;->j:Z

    if-eqz v3, :cond_19

    .line 112
    iget-object v0, v0, Ls/h;->b:Ls/f;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    :cond_19
    invoke-interface/range {v36 .. v36}, Lo0/m;->A()Z

    move-result v0

    .line 114
    iget-object v3, v11, Ls/u;->c:Ls/l;

    move/from16 v5, v29

    if-ltz v5, :cond_75

    if-ltz v26, :cond_74

    .line 115
    sget-object v6, Ls1/u;->d:Ls1/u;

    move-object/from16 v7, v32

    iget-object v9, v7, Ls/j;->a:Ls/h;

    iget-object v10, v1, Ls/b;->n:Ljava/lang/Object;

    check-cast v10, LR1/d;

    move/from16 v16, v12

    iget-object v15, v11, Ls/u;->m:Landroidx/compose/foundation/lazy/layout/a;

    iget-object v9, v9, Ls/h;->d:LA/l;

    move/from16 v12, v30

    if-gtz v12, :cond_1b

    .line 116
    invoke-static/range {v38 .. v39}, LL0/a;->j(J)I

    move-result v2

    .line 117
    invoke-static/range {v38 .. v39}, LL0/a;->i(J)I

    move-result v3

    .line 118
    new-instance v19, Ljava/util/ArrayList;

    invoke-direct/range {v19 .. v19}, Ljava/util/ArrayList;-><init>()V

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v16, v15

    move/from16 v17, v2

    move/from16 v18, v3

    move-object/from16 v20, v9

    move-object/from16 v21, v7

    move/from16 v22, v0

    .line 119
    invoke-virtual/range {v16 .. v25}, Landroidx/compose/foundation/lazy/layout/a;->b(IILjava/util/ArrayList;LA/l;Ls/j;ZZII)V

    if-nez v0, :cond_1a

    .line 120
    invoke-virtual {v15}, Landroidx/compose/foundation/lazy/layout/a;->a()J

    const-wide/16 v8, 0x0

    .line 121
    invoke-static {v8, v9, v8, v9}, LL0/j;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_1a

    long-to-int v0, v8

    move-wide/from16 v2, v38

    .line 122
    invoke-static {v2, v3, v0}, LF1/a;->y(JI)I

    move-result v0

    long-to-int v4, v8

    .line 123
    invoke-static {v2, v3, v4}, LF1/a;->x(JI)I

    move-result v3

    move v2, v0

    .line 124
    :cond_1a
    sget-object v0, Ls/k;->f:Ls/k;

    add-int v2, v2, v33

    move-wide/from16 v8, v41

    .line 125
    invoke-static {v8, v9, v2}, LF1/a;->y(JI)I

    move-result v2

    add-int v3, v3, v35

    .line 126
    invoke-static {v8, v9, v3}, LF1/a;->x(JI)I

    move-result v3

    move-object/from16 v15, v36

    .line 127
    invoke-interface {v15, v2, v3, v6, v0}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    move-result-object v0

    neg-int v8, v5

    move/from16 v13, v31

    add-int v16, v13, v26

    .line 128
    new-instance v21, Ls/l;

    move-object/from16 v2, v21

    const/4 v9, 0x0

    iget-wide v12, v7, Ls/j;->c:J

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move/from16 v18, v8

    move v8, v7

    const/16 v17, 0x0

    move-object v7, v0

    move-object v0, v11

    move-object/from16 v11, v28

    move-object/from16 v45, v15

    move/from16 v15, v18

    move-object/from16 v18, v37

    move/from16 v19, v26

    move/from16 v20, v27

    invoke-direct/range {v2 .. v20}, Ls/l;-><init>(Ls/m;IZFLo0/F;FZLR1/d;LL0/b;JLjava/util/List;IIILp/N;II)V

    move-object/from16 v22, v45

    const/4 v1, 0x0

    goto/16 :goto_48

    :cond_1b
    move-object/from16 v29, v10

    move-object/from16 v18, v14

    move/from16 v13, v31

    move-object/from16 v45, v36

    move-object v14, v11

    move-wide/from16 v10, v38

    if-lt v8, v12, :cond_1c

    add-int/lit8 v8, v12, -0x1

    const/16 v16, 0x0

    .line 129
    :cond_1c
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v19

    sub-int v16, v16, v19

    if-nez v8, :cond_1d

    if-gez v16, :cond_1d

    add-int v19, v19, v16

    move/from16 v20, v8

    const/16 v16, 0x0

    goto :goto_f

    :cond_1d
    move/from16 v20, v8

    .line 130
    :goto_f
    new-instance v8, Ls1/j;

    invoke-direct {v8}, Ls1/j;-><init>()V

    move-object/from16 v30, v6

    neg-int v6, v5

    move-object/from16 v31, v14

    if-gez v27, :cond_1e

    move/from16 v21, v27

    goto :goto_10

    :cond_1e
    const/16 v21, 0x0

    :goto_10
    add-int v14, v6, v21

    add-int v16, v16, v14

    move/from16 v32, v6

    move-object/from16 v21, v9

    move-wide/from16 v38, v10

    move/from16 v9, v16

    const/4 v6, 0x0

    .line 131
    :goto_11
    iget-wide v10, v7, Ls/j;->c:J

    if-gez v9, :cond_1f

    if-lez v20, :cond_1f

    move-object/from16 v36, v15

    add-int/lit8 v15, v20, -0x1

    .line 132
    invoke-virtual {v7, v10, v11, v15}, Ls/j;->a(JI)Ls/m;

    move-result-object v10

    const/4 v11, 0x0

    .line 133
    invoke-virtual {v8, v11, v10}, Ls1/j;->add(ILjava/lang/Object;)V

    .line 134
    iget v11, v10, Ls/m;->n:I

    invoke-static {v6, v11}, Ljava/lang/Math;->max(II)I

    move-result v6

    .line 135
    iget v10, v10, Ls/m;->m:I

    add-int/2addr v9, v10

    move/from16 v20, v15

    move-object/from16 v15, v36

    goto :goto_11

    :cond_1f
    move-object/from16 v36, v15

    const/4 v15, 0x0

    if-ge v9, v14, :cond_20

    add-int v19, v19, v9

    move v9, v14

    :cond_20
    move/from16 v46, v19

    sub-int/2addr v9, v14

    add-int v40, v13, v26

    move/from16 v16, v6

    if-gez v40, :cond_21

    goto :goto_12

    :cond_21
    move/from16 v15, v40

    :goto_12
    neg-int v6, v9

    move-object/from16 v25, v3

    move/from16 v19, v9

    move/from16 v24, v20

    const/4 v9, 0x0

    const/16 v22, 0x0

    .line 136
    :goto_13
    iget v3, v8, Ls1/j;->f:I

    if-ge v9, v3, :cond_23

    if-lt v6, v15, :cond_22

    .line 137
    invoke-virtual {v8, v9}, Ls1/j;->b(I)Ljava/lang/Object;

    const/16 v22, 0x1

    goto :goto_13

    :cond_22
    add-int/lit8 v24, v24, 0x1

    .line 138
    invoke-virtual {v8, v9}, Ls1/j;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ls/m;

    .line 139
    iget v3, v3, Ls/m;->m:I

    add-int/2addr v6, v3

    add-int/lit8 v9, v9, 0x1

    goto :goto_13

    :cond_23
    move/from16 v3, v16

    move/from16 v47, v22

    move/from16 v9, v24

    :goto_14
    if-ge v9, v12, :cond_25

    if-lt v6, v15, :cond_24

    if-lez v6, :cond_24

    .line 140
    invoke-virtual {v8}, Ls1/j;->isEmpty()Z

    move-result v16

    if-eqz v16, :cond_25

    :cond_24
    move/from16 v16, v15

    goto :goto_15

    :cond_25
    move-object/from16 v22, v4

    goto :goto_17

    .line 141
    :goto_15
    invoke-virtual {v7, v10, v11, v9}, Ls/j;->a(JI)Ls/m;

    move-result-object v15

    move-object/from16 v22, v4

    .line 142
    iget v4, v15, Ls/m;->m:I

    add-int/2addr v6, v4

    if-gt v6, v14, :cond_26

    move/from16 v24, v6

    add-int/lit8 v6, v12, -0x1

    if-eq v9, v6, :cond_27

    add-int/lit8 v6, v9, 0x1

    sub-int v19, v19, v4

    move/from16 v20, v6

    const/16 v47, 0x1

    goto :goto_16

    :cond_26
    move/from16 v24, v6

    .line 143
    :cond_27
    iget v4, v15, Ls/m;->n:I

    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    move-result v3

    .line 144
    invoke-virtual {v8, v15}, Ls1/j;->addLast(Ljava/lang/Object;)V

    :goto_16
    add-int/lit8 v9, v9, 0x1

    move/from16 v15, v16

    move-object/from16 v4, v22

    move/from16 v6, v24

    goto :goto_14

    :goto_17
    if-ge v6, v13, :cond_2a

    sub-int v4, v13, v6

    sub-int v19, v19, v4

    add-int/2addr v6, v4

    move/from16 v14, v19

    :goto_18
    if-ge v14, v5, :cond_28

    if-lez v20, :cond_28

    add-int/lit8 v15, v20, -0x1

    move/from16 v48, v9

    .line 145
    invoke-virtual {v7, v10, v11, v15}, Ls/j;->a(JI)Ls/m;

    move-result-object v9

    move/from16 v16, v15

    const/4 v15, 0x0

    .line 146
    invoke-virtual {v8, v15, v9}, Ls1/j;->add(ILjava/lang/Object;)V

    .line 147
    iget v15, v9, Ls/m;->n:I

    invoke-static {v3, v15}, Ljava/lang/Math;->max(II)I

    move-result v3

    .line 148
    iget v9, v9, Ls/m;->m:I

    add-int/2addr v14, v9

    move/from16 v20, v16

    move/from16 v9, v48

    goto :goto_18

    :cond_28
    move/from16 v48, v9

    move/from16 v9, v46

    add-int v46, v9, v4

    if-gez v14, :cond_29

    add-int v46, v46, v14

    add-int/2addr v6, v14

    move/from16 v4, v46

    const/4 v14, 0x0

    goto :goto_19

    :cond_29
    move/from16 v4, v46

    goto :goto_19

    :cond_2a
    move/from16 v48, v9

    move/from16 v9, v46

    move v4, v9

    move/from16 v14, v19

    .line 149
    :goto_19
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v15

    .line 150
    invoke-static {v15}, Ljava/lang/Integer;->signum(I)I

    move-result v15

    move/from16 v16, v3

    invoke-static {v4}, Ljava/lang/Integer;->signum(I)I

    move-result v3

    if-ne v15, v3, :cond_2b

    .line 151
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v3

    .line 152
    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    move-result v3

    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    move-result v15

    if-lt v3, v15, :cond_2b

    int-to-float v3, v4

    move v15, v3

    goto :goto_1a

    :cond_2b
    move v15, v2

    :goto_1a
    sub-float/2addr v2, v15

    const/4 v3, 0x0

    if-eqz v0, :cond_2c

    if-le v4, v9, :cond_2c

    cmpg-float v19, v2, v3

    if-gtz v19, :cond_2c

    sub-int/2addr v4, v9

    int-to-float v4, v4

    add-float/2addr v4, v2

    move v9, v4

    goto :goto_1b

    :cond_2c
    move v9, v3

    :goto_1b
    if-ltz v14, :cond_73

    neg-int v2, v14

    .line 153
    invoke-virtual {v8}, Ls1/j;->first()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ls/m;

    if-gtz v5, :cond_2e

    if-gez v27, :cond_2d

    goto :goto_1c

    :cond_2d
    move-object v3, v4

    move v4, v14

    goto :goto_1e

    .line 154
    :cond_2e
    :goto_1c
    iget v5, v8, Ls1/j;->f:I

    move v3, v14

    const/4 v14, 0x0

    :goto_1d
    if-ge v14, v5, :cond_2f

    .line 155
    invoke-virtual {v8, v14}, Ls1/j;->get(I)Ljava/lang/Object;

    move-result-object v24

    move-object/from16 v46, v4

    move-object/from16 v4, v24

    check-cast v4, Ls/m;

    .line 156
    iget v4, v4, Ls/m;->m:I

    if-eqz v3, :cond_30

    if-gt v4, v3, :cond_30

    move/from16 v24, v5

    .line 157
    invoke-static {v8}, Ls1/m;->G(Ljava/util/List;)I

    move-result v5

    if-eq v14, v5, :cond_30

    sub-int/2addr v3, v4

    add-int/lit8 v14, v14, 0x1

    .line 158
    invoke-virtual {v8, v14}, Ls1/j;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ls/m;

    move/from16 v5, v24

    goto :goto_1d

    :cond_2f
    move-object/from16 v46, v4

    :cond_30
    move v4, v3

    move-object/from16 v3, v46

    .line 159
    :goto_1e
    iget v5, v1, Ls/b;->k:I

    sub-int v14, v20, v5

    const/4 v1, 0x0

    invoke-static {v1, v14}, Ljava/lang/Math;->max(II)I

    move-result v14

    move/from16 v46, v9

    const/4 v1, 0x1

    add-int/lit8 v9, v20, -0x1

    if-gt v14, v9, :cond_32

    const/4 v1, 0x0

    :goto_1f
    if-nez v1, :cond_31

    .line 160
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    :cond_31
    move/from16 v49, v4

    .line 161
    invoke-virtual {v7, v10, v11, v9}, Ls/j;->a(JI)Ls/m;

    move-result-object v4

    .line 162
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    if-eq v9, v14, :cond_33

    add-int/lit8 v9, v9, -0x1

    move/from16 v4, v49

    goto :goto_1f

    :cond_32
    move/from16 v49, v4

    const/4 v1, 0x0

    .line 163
    :cond_33
    invoke-interface/range {v22 .. v22}, Ljava/util/List;->size()I

    move-result v4

    const/4 v9, -0x1

    add-int/2addr v4, v9

    if-ltz v4, :cond_37

    :goto_20
    add-int/lit8 v20, v4, -0x1

    move-object/from16 v9, v22

    .line 164
    invoke-interface {v9, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    .line 165
    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    if-ge v4, v14, :cond_35

    if-nez v1, :cond_34

    .line 166
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 167
    :cond_34
    invoke-virtual {v7, v10, v11, v4}, Ls/j;->a(JI)Ls/m;

    move-result-object v4

    .line 168
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_35
    if-gez v20, :cond_36

    goto :goto_21

    :cond_36
    move-object/from16 v22, v9

    move/from16 v4, v20

    const/4 v9, -0x1

    goto :goto_20

    :cond_37
    move-object/from16 v9, v22

    :goto_21
    if-nez v1, :cond_38

    move-object/from16 v1, v18

    .line 169
    :cond_38
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    move/from16 v14, v16

    move/from16 v16, v2

    const/4 v2, 0x0

    :goto_22
    if-ge v2, v4, :cond_39

    .line 170
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v20

    move/from16 v22, v4

    .line 171
    move-object/from16 v4, v20

    check-cast v4, Ls/m;

    .line 172
    iget v4, v4, Ls/m;->n:I

    .line 173
    invoke-static {v14, v4}, Ljava/lang/Math;->max(II)I

    move-result v14

    add-int/lit8 v2, v2, 0x1

    move/from16 v4, v22

    goto :goto_22

    .line 174
    :cond_39
    invoke-static {v8}, Ls1/l;->V(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ls/m;

    .line 175
    iget v2, v2, Ls/m;->a:I

    add-int/2addr v2, v5

    add-int/lit8 v4, v12, -0x1

    .line 176
    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    move-result v2

    .line 177
    invoke-static {v8}, Ls1/l;->V(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ls/m;

    .line 178
    iget v5, v5, Ls/m;->a:I

    const/16 v20, 0x1

    add-int/lit8 v5, v5, 0x1

    if-gt v5, v2, :cond_3b

    const/16 v20, 0x0

    :goto_23
    if-nez v20, :cond_3a

    .line 179
    new-instance v20, Ljava/util/ArrayList;

    invoke-direct/range {v20 .. v20}, Ljava/util/ArrayList;-><init>()V

    :cond_3a
    move/from16 v50, v13

    move/from16 v22, v14

    move-object/from16 v14, v20

    .line 180
    invoke-virtual {v7, v10, v11, v5}, Ls/j;->a(JI)Ls/m;

    move-result-object v13

    .line 181
    invoke-interface {v14, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    if-eq v5, v2, :cond_3c

    add-int/lit8 v5, v5, 0x1

    move-object/from16 v20, v14

    move/from16 v14, v22

    move/from16 v13, v50

    goto :goto_23

    :cond_3b
    move/from16 v50, v13

    move/from16 v22, v14

    const/4 v14, 0x0

    :cond_3c
    if-eqz v0, :cond_4f

    if-eqz v25, :cond_4f

    move-object/from16 v5, v25

    .line 182
    iget-object v13, v5, Ls/l;->j:Ljava/lang/Object;

    invoke-interface {v13}, Ljava/util/Collection;->isEmpty()Z

    move-result v20

    if-nez v20, :cond_4f

    .line 183
    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v20

    const/16 v25, 0x1

    add-int/lit8 v20, v20, -0x1

    move/from16 v51, v0

    move-object/from16 v25, v14

    move/from16 v14, v20

    :goto_24
    const/4 v0, -0x1

    if-ge v0, v14, :cond_3f

    .line 184
    invoke-interface {v13, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v20

    move-object/from16 v0, v20

    check-cast v0, Ls/m;

    .line 185
    iget v0, v0, Ls/m;->a:I

    if-le v0, v2, :cond_3e

    if-eqz v14, :cond_3d

    add-int/lit8 v0, v14, -0x1

    .line 186
    invoke-interface {v13, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/m;

    .line 187
    iget v0, v0, Ls/m;->a:I

    if-gt v0, v2, :cond_3e

    .line 188
    :cond_3d
    invoke-interface {v13, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/m;

    goto :goto_25

    :cond_3e
    add-int/lit8 v14, v14, -0x1

    goto :goto_24

    :cond_3f
    const/4 v0, 0x0

    .line 189
    :goto_25
    invoke-static {v13}, Ls1/l;->V(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ls/m;

    if-eqz v0, :cond_45

    .line 190
    iget v14, v13, Ls/m;->a:I

    .line 191
    invoke-static {v14, v4}, Ljava/lang/Math;->min(II)I

    move-result v4

    iget v0, v0, Ls/m;->a:I

    if-gt v0, v4, :cond_45

    move-object/from16 v14, v25

    :goto_26
    if-eqz v14, :cond_42

    move/from16 v52, v6

    .line 192
    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v6

    move-object/from16 v20, v1

    const/4 v1, 0x0

    :goto_27
    if-ge v1, v6, :cond_41

    .line 193
    invoke-interface {v14, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v24

    move/from16 v25, v6

    .line 194
    move-object/from16 v6, v24

    check-cast v6, Ls/m;

    .line 195
    iget v6, v6, Ls/m;->a:I

    if-ne v6, v0, :cond_40

    goto :goto_28

    :cond_40
    add-int/lit8 v1, v1, 0x1

    move/from16 v6, v25

    goto :goto_27

    :cond_41
    const/16 v24, 0x0

    .line 196
    :goto_28
    check-cast v24, Ls/m;

    goto :goto_29

    :cond_42
    move-object/from16 v20, v1

    move/from16 v52, v6

    const/16 v24, 0x0

    :goto_29
    if-nez v24, :cond_44

    if-nez v14, :cond_43

    .line 197
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 198
    :cond_43
    invoke-virtual {v7, v10, v11, v0}, Ls/j;->a(JI)Ls/m;

    move-result-object v1

    .line 199
    invoke-interface {v14, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_44
    if-eq v0, v4, :cond_46

    add-int/lit8 v0, v0, 0x1

    move-object/from16 v1, v20

    move/from16 v6, v52

    goto :goto_26

    :cond_45
    move-object/from16 v20, v1

    move/from16 v52, v6

    move-object/from16 v14, v25

    .line 200
    :cond_46
    iget v0, v13, Ls/m;->k:I

    .line 201
    iget v1, v5, Ls/l;->l:I

    sub-int/2addr v1, v0

    iget v0, v13, Ls/m;->l:I

    sub-int/2addr v1, v0

    int-to-float v0, v1

    sub-float/2addr v0, v15

    const/4 v1, 0x0

    cmpl-float v1, v0, v1

    if-lez v1, :cond_50

    .line 202
    iget v1, v13, Ls/m;->a:I

    const/4 v4, 0x1

    add-int/2addr v1, v4

    const/4 v4, 0x0

    :goto_2a
    if-ge v1, v12, :cond_50

    int-to-float v5, v4

    cmpg-float v5, v5, v0

    if-gez v5, :cond_50

    if-gt v1, v2, :cond_49

    .line 203
    invoke-virtual {v8}, Ls1/j;->a()I

    move-result v5

    const/4 v6, 0x0

    :goto_2b
    if-ge v6, v5, :cond_48

    .line 204
    invoke-virtual {v8, v6}, Ls1/j;->get(I)Ljava/lang/Object;

    move-result-object v13

    move/from16 v19, v0

    .line 205
    move-object v0, v13

    check-cast v0, Ls/m;

    .line 206
    iget v0, v0, Ls/m;->a:I

    if-ne v0, v1, :cond_47

    goto :goto_2c

    :cond_47
    add-int/lit8 v6, v6, 0x1

    move/from16 v0, v19

    goto :goto_2b

    :cond_48
    move/from16 v19, v0

    const/4 v13, 0x0

    .line 207
    :goto_2c
    check-cast v13, Ls/m;

    goto :goto_2f

    :cond_49
    move/from16 v19, v0

    if-eqz v14, :cond_4c

    .line 208
    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v0

    const/4 v5, 0x0

    :goto_2d
    if-ge v5, v0, :cond_4b

    .line 209
    invoke-interface {v14, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    .line 210
    move-object v13, v6

    check-cast v13, Ls/m;

    .line 211
    iget v13, v13, Ls/m;->a:I

    if-ne v13, v1, :cond_4a

    goto :goto_2e

    :cond_4a
    add-int/lit8 v5, v5, 0x1

    goto :goto_2d

    :cond_4b
    const/4 v6, 0x0

    .line 212
    :goto_2e
    move-object v13, v6

    check-cast v13, Ls/m;

    goto :goto_2f

    :cond_4c
    const/4 v13, 0x0

    :goto_2f
    if-eqz v13, :cond_4d

    add-int/lit8 v1, v1, 0x1

    .line 213
    iget v0, v13, Ls/m;->m:I

    :goto_30
    add-int/2addr v4, v0

    move/from16 v0, v19

    goto :goto_2a

    :cond_4d
    if-nez v14, :cond_4e

    .line 214
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 215
    :cond_4e
    invoke-virtual {v7, v10, v11, v1}, Ls/j;->a(JI)Ls/m;

    move-result-object v0

    .line 216
    invoke-interface {v14, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    .line 217
    invoke-static {v14}, Ls1/l;->V(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/m;

    .line 218
    iget v0, v0, Ls/m;->m:I

    goto :goto_30

    :cond_4f
    move/from16 v51, v0

    move-object/from16 v20, v1

    move/from16 v52, v6

    move-object/from16 v25, v14

    move-object/from16 v14, v25

    :cond_50
    if-eqz v14, :cond_51

    .line 219
    invoke-static {v14}, Ls1/l;->V(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/m;

    .line 220
    iget v0, v0, Ls/m;->a:I

    if-le v0, v2, :cond_51

    .line 221
    invoke-static {v14}, Ls1/l;->V(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls/m;

    .line 222
    iget v2, v0, Ls/m;->a:I

    .line 223
    :cond_51
    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_31
    if-ge v1, v0, :cond_54

    .line 224
    invoke-interface {v9, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    .line 225
    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    if-le v4, v2, :cond_53

    if-nez v14, :cond_52

    .line 226
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 227
    :cond_52
    invoke-virtual {v7, v10, v11, v4}, Ls/j;->a(JI)Ls/m;

    move-result-object v4

    .line 228
    invoke-interface {v14, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_53
    add-int/lit8 v1, v1, 0x1

    goto :goto_31

    :cond_54
    if-nez v14, :cond_55

    move-object/from16 v14, v18

    .line 229
    :cond_55
    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v0

    move/from16 v2, v22

    const/4 v1, 0x0

    :goto_32
    if-ge v1, v0, :cond_56

    .line 230
    invoke-interface {v14, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    .line 231
    check-cast v4, Ls/m;

    .line 232
    iget v4, v4, Ls/m;->n:I

    .line 233
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    move-result v2

    add-int/lit8 v1, v1, 0x1

    goto :goto_32

    .line 234
    :cond_56
    invoke-virtual {v8}, Ls1/j;->first()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v3, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_57

    .line 235
    invoke-interface/range {v20 .. v20}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_57

    .line 236
    invoke-interface {v14}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_57

    move-wide/from16 v4, v38

    const/4 v0, 0x1

    goto :goto_33

    :cond_57
    move-wide/from16 v4, v38

    const/4 v0, 0x0

    .line 237
    :goto_33
    invoke-static {v4, v5, v2}, LF1/a;->y(JI)I

    move-result v1

    move/from16 v6, v52

    .line 238
    invoke-static {v4, v5, v6}, LF1/a;->x(JI)I

    move-result v2

    move/from16 v9, v50

    .line 239
    invoke-static {v2, v9}, Ljava/lang/Math;->min(II)I

    move-result v10

    if-ge v6, v10, :cond_58

    const/4 v10, 0x1

    goto :goto_34

    :cond_58
    const/4 v10, 0x0

    :goto_34
    if-eqz v10, :cond_5a

    if-nez v16, :cond_59

    goto :goto_35

    .line 240
    :cond_59
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "non-zero itemsScrollOffset"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 241
    :cond_5a
    :goto_35
    new-instance v11, Ljava/util/ArrayList;

    .line 242
    invoke-virtual {v8}, Ls1/j;->a()I

    move-result v13

    .line 243
    invoke-interface/range {v20 .. v20}, Ljava/util/List;->size()I

    move-result v18

    add-int v18, v18, v13

    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v13

    add-int v13, v13, v18

    invoke-direct {v11, v13}, Ljava/util/ArrayList;-><init>(I)V

    if-eqz v10, :cond_66

    .line 244
    invoke-interface/range {v20 .. v20}, Ljava/util/List;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_65

    invoke-interface {v14}, Ljava/util/List;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_65

    .line 245
    invoke-virtual {v8}, Ls1/j;->a()I

    move-result v10

    .line 246
    new-array v13, v10, [I

    const/4 v14, 0x0

    :goto_36
    if-ge v14, v10, :cond_5c

    if-nez v17, :cond_5b

    move/from16 v38, v15

    move v15, v14

    goto :goto_37

    :cond_5b
    sub-int v16, v10, v14

    const/16 v18, 0x1

    add-int/lit8 v16, v16, -0x1

    move/from16 v38, v15

    move/from16 v15, v16

    .line 247
    :goto_37
    invoke-virtual {v8, v15}, Ls1/j;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ls/m;

    .line 248
    iget v15, v15, Ls/m;->l:I

    .line 249
    aput v15, v13, v14

    add-int/lit8 v14, v14, 0x1

    move/from16 v15, v38

    goto :goto_36

    :cond_5c
    move/from16 v38, v15

    .line 250
    new-array v14, v10, [I

    const/4 v15, 0x0

    :goto_38
    if-ge v15, v10, :cond_5d

    const/16 v16, 0x0

    aput v16, v14, v15

    add-int/lit8 v15, v15, 0x1

    goto :goto_38

    :cond_5d
    move-object/from16 v15, v34

    if-eqz v15, :cond_64

    move-object/from16 v34, v3

    move-object/from16 v3, v28

    .line 251
    invoke-interface {v15, v2, v3, v13, v14}, Lr/h;->c(ILo0/G;[I[I)V

    if-nez v17, :cond_5e

    .line 252
    new-instance v13, LI1/d;

    add-int/lit8 v15, v10, -0x1

    move/from16 v39, v0

    move-object/from16 v28, v3

    const/4 v0, 0x1

    const/4 v3, 0x0

    .line 253
    invoke-direct {v13, v3, v15, v0}, LI1/b;-><init>(III)V

    goto :goto_39

    :cond_5e
    move/from16 v39, v0

    move-object/from16 v28, v3

    const/4 v0, 0x1

    const/4 v3, 0x0

    .line 254
    new-instance v13, LI1/d;

    add-int/lit8 v15, v10, -0x1

    .line 255
    invoke-direct {v13, v3, v15, v0}, LI1/b;-><init>(III)V

    neg-int v15, v0

    .line 256
    new-instance v0, LI1/b;

    iget v13, v13, LI1/b;->e:I

    invoke-direct {v0, v13, v3, v15}, LI1/b;-><init>(III)V

    move-object v13, v0

    .line 257
    :goto_39
    iget v0, v13, LI1/b;->d:I

    iget v15, v13, LI1/b;->e:I

    iget v13, v13, LI1/b;->f:I

    if-lez v13, :cond_5f

    if-le v0, v15, :cond_60

    :cond_5f
    if-gez v13, :cond_63

    if-gt v15, v0, :cond_63

    .line 258
    :cond_60
    :goto_3a
    aget v16, v14, v0

    if-nez v17, :cond_61

    move v3, v0

    const/16 v44, 0x1

    goto :goto_3b

    :cond_61
    sub-int v18, v10, v0

    const/16 v44, 0x1

    add-int/lit8 v18, v18, -0x1

    move/from16 v3, v18

    .line 259
    :goto_3b
    invoke-virtual {v8, v3}, Ls1/j;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ls/m;

    if-eqz v17, :cond_62

    sub-int v16, v2, v16

    move/from16 p1, v10

    .line 260
    iget v10, v3, Ls/m;->l:I

    sub-int v16, v16, v10

    :goto_3c
    move/from16 v10, v16

    goto :goto_3d

    :cond_62
    move/from16 p1, v10

    goto :goto_3c

    .line 261
    :goto_3d
    invoke-virtual {v3, v10, v1, v2}, Ls/m;->c(III)V

    .line 262
    invoke-virtual {v11, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eq v0, v15, :cond_69

    add-int/2addr v0, v13

    move/from16 v10, p1

    const/4 v3, 0x0

    goto :goto_3a

    :cond_63
    const/16 v44, 0x1

    goto/16 :goto_41

    .line 263
    :cond_64
    new-instance v0, Ljava/lang/IllegalArgumentException;

    move-object/from16 v1, v43

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 264
    :cond_65
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "no extra items"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_66
    move/from16 v39, v0

    move-object/from16 v34, v3

    move/from16 v38, v15

    const/16 v44, 0x1

    .line 265
    invoke-interface/range {v20 .. v20}, Ljava/util/List;->size()I

    move-result v0

    move/from16 v10, v16

    const/4 v3, 0x0

    :goto_3e
    if-ge v3, v0, :cond_67

    move-object/from16 v13, v20

    .line 266
    invoke-interface {v13, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    .line 267
    check-cast v15, Ls/m;

    move/from16 p1, v0

    .line 268
    iget v0, v15, Ls/m;->m:I

    sub-int/2addr v10, v0

    .line 269
    invoke-virtual {v15, v10, v1, v2}, Ls/m;->c(III)V

    .line 270
    invoke-virtual {v11, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    move/from16 v0, p1

    move-object/from16 v20, v13

    goto :goto_3e

    .line 271
    :cond_67
    invoke-virtual {v8}, Ls1/j;->a()I

    move-result v0

    move/from16 v3, v16

    const/4 v10, 0x0

    :goto_3f
    if-ge v10, v0, :cond_68

    .line 272
    invoke-virtual {v8, v10}, Ls1/j;->get(I)Ljava/lang/Object;

    move-result-object v13

    .line 273
    check-cast v13, Ls/m;

    .line 274
    invoke-virtual {v13, v3, v1, v2}, Ls/m;->c(III)V

    .line 275
    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 276
    iget v13, v13, Ls/m;->m:I

    add-int/2addr v3, v13

    add-int/lit8 v10, v10, 0x1

    goto :goto_3f

    .line 277
    :cond_68
    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v0

    const/4 v10, 0x0

    :goto_40
    if-ge v10, v0, :cond_69

    .line 278
    invoke-interface {v14, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    .line 279
    check-cast v13, Ls/m;

    .line 280
    invoke-virtual {v13, v3, v1, v2}, Ls/m;->c(III)V

    .line 281
    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 282
    iget v13, v13, Ls/m;->m:I

    add-int/2addr v3, v13

    add-int/lit8 v10, v10, 0x1

    goto :goto_40

    :cond_69
    :goto_41
    move-object/from16 v16, v36

    move/from16 v17, v1

    move/from16 v18, v2

    move-object/from16 v19, v11

    move-object/from16 v20, v21

    move-object/from16 v21, v7

    move/from16 v22, v51

    move/from16 v24, v49

    move/from16 v25, v6

    .line 283
    invoke-virtual/range {v16 .. v25}, Landroidx/compose/foundation/lazy/layout/a;->b(IILjava/util/ArrayList;LA/l;Ls/j;ZZII)V

    if-nez v51, :cond_6b

    .line 284
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/foundation/lazy/layout/a;->a()J

    const-wide/16 v13, 0x0

    .line 285
    invoke-static {v13, v14, v13, v14}, LL0/j;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_6b

    long-to-int v0, v13

    .line 286
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-static {v4, v5, v0}, LF1/a;->y(JI)I

    move-result v1

    long-to-int v0, v13

    .line 287
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    invoke-static {v4, v5, v0}, LF1/a;->x(JI)I

    move-result v0

    if-eq v0, v2, :cond_6a

    .line 288
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_42
    if-ge v3, v2, :cond_6a

    .line 289
    invoke-virtual {v11, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    .line 290
    check-cast v4, Ls/m;

    .line 291
    iput v0, v4, Ls/m;->o:I

    add-int/lit8 v3, v3, 0x1

    goto :goto_42

    :cond_6a
    move v2, v0

    :cond_6b
    move/from16 v0, v48

    if-lt v0, v12, :cond_6d

    if-le v6, v9, :cond_6c

    goto :goto_43

    :cond_6c
    const/4 v5, 0x0

    goto :goto_44

    :cond_6d
    :goto_43
    move/from16 v5, v44

    .line 292
    :goto_44
    new-instance v0, LP/h;

    move-object/from16 v14, v31

    iget-object v3, v14, Ls/u;->u:LG/c0;

    move/from16 v6, v51

    const/4 v4, 0x0

    invoke-direct {v0, v11, v4, v6, v3}, LP/h;-><init>(Ljava/util/ArrayList;Ls/m;ZLG/c0;)V

    add-int v1, v1, v33

    move-wide/from16 v3, v41

    .line 293
    invoke-static {v3, v4, v1}, LF1/a;->y(JI)I

    move-result v1

    add-int v2, v2, v35

    .line 294
    invoke-static {v3, v4, v2}, LF1/a;->x(JI)I

    move-result v2

    move-object/from16 v3, v30

    move-object/from16 v15, v45

    .line 295
    invoke-interface {v15, v1, v2, v3, v0}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    move-result-object v0

    if-eqz v39, :cond_6e

    move-object v1, v11

    goto :goto_47

    .line 296
    :cond_6e
    new-instance v1, Ljava/util/ArrayList;

    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 297
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_45
    if-ge v3, v2, :cond_72

    .line 298
    invoke-virtual {v11, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    .line 299
    move-object v6, v4

    check-cast v6, Ls/m;

    .line 300
    iget v9, v6, Ls/m;->a:I

    .line 301
    invoke-virtual {v8}, Ls1/j;->first()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ls/m;

    .line 302
    iget v10, v10, Ls/m;->a:I

    if-lt v9, v10, :cond_71

    .line 303
    invoke-virtual {v8}, Ls1/j;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_70

    iget-object v9, v8, Ls1/j;->e:[Ljava/lang/Object;

    iget v10, v8, Ls1/j;->d:I

    invoke-static {v8}, Ls1/m;->G(Ljava/util/List;)I

    move-result v13

    add-int/2addr v13, v10

    invoke-virtual {v8, v13}, Ls1/j;->h(I)I

    move-result v10

    aget-object v9, v9, v10

    .line 304
    check-cast v9, Ls/m;

    .line 305
    iget v9, v9, Ls/m;->a:I

    .line 306
    iget v6, v6, Ls/m;->a:I

    if-le v6, v9, :cond_6f

    goto :goto_46

    .line 307
    :cond_6f
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_46

    .line 308
    :cond_70
    new-instance v0, Ljava/util/NoSuchElementException;

    const-string v1, "ArrayDeque is empty."

    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_71
    :goto_46
    add-int/lit8 v3, v3, 0x1

    goto :goto_45

    .line 309
    :cond_72
    :goto_47
    new-instance v21, Ls/l;

    move-object/from16 v2, v21

    iget-wide v3, v7, Ls/j;->c:J

    move/from16 v17, v12

    move-wide v12, v3

    move-object/from16 v11, v28

    const/16 v16, 0x0

    move-object/from16 v3, v34

    move/from16 v4, v49

    move/from16 v18, v32

    move/from16 v6, v38

    move-object v7, v0

    move/from16 v8, v46

    move/from16 v9, v47

    move-object/from16 v10, v29

    move-object v0, v14

    move-object v14, v1

    move-object/from16 v22, v15

    move/from16 v1, v16

    move/from16 v15, v18

    move/from16 v16, v40

    move-object/from16 v18, v37

    move/from16 v19, v26

    move/from16 v20, v27

    invoke-direct/range {v2 .. v20}, Ls/l;-><init>(Ls/m;IZFLo0/F;FZLR1/d;LL0/b;JLjava/util/List;IIILp/N;II)V

    .line 310
    :goto_48
    invoke-interface/range {v22 .. v22}, Lo0/m;->A()Z

    move-result v3

    .line 311
    invoke-virtual {v0, v2, v3, v1}, Ls/u;->f(Ls/l;ZZ)V

    return-object v2

    .line 312
    :cond_73
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "negative currentFirstItemScrollOffset"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 313
    :cond_74
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "invalid afterContentPadding"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 314
    :cond_75
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "invalid beforeContentPadding"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 315
    :goto_49
    invoke-static {v2, v5, v4}, LQ/t;->f(LQ/i;LQ/i;Lkotlin/jvm/functions/Function1;)V

    throw v0

    :cond_76
    move-object v1, v10

    .line 316
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 317
    :pswitch_0
    move-object/from16 v11, p1

    check-cast v11, LG/p;

    move-object/from16 v0, p2

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-object/from16 v1, p0

    .line 318
    iget v0, v1, Ls/b;->k:I

    or-int/lit8 v0, v0, 0x1

    invoke-static {v0}, LG/d;->T(I)I

    move-result v12

    iget-object v7, v1, Ls/b;->l:LS/c;

    iget-object v0, v1, Ls/b;->n:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, Lp/m;

    iget-object v0, v1, Ls/b;->m:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LS/q;

    iget-object v3, v1, Ls/b;->f:Ls/u;

    iget-object v4, v1, Ls/b;->g:Lr/H;

    iget-boolean v5, v1, Ls/b;->h:Z

    iget-object v6, v1, Ls/b;->i:Lr/h;

    iget-boolean v9, v1, Ls/b;->j:Z

    iget-object v0, v1, Ls/b;->o:Ljava/lang/Object;

    move-object v10, v0

    check-cast v10, Lkotlin/jvm/functions/Function1;

    invoke-static/range {v2 .. v12}, LY/h;->a(LS/q;Ls/u;Lr/H;ZLr/h;LS/c;Lp/m;ZLkotlin/jvm/functions/Function1;LG/p;I)V

    .line 319
    sget-object v0, Lr1/m;->a:Lr1/m;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
