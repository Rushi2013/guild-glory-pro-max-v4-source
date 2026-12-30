.class public abstract Lr/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lr/b;

.field public static final b:Lr/b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lr/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lr/b;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lr/c;->a:Lr/b;

    .line 8
    .line 9
    new-instance v0, Lr/b;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Lr/b;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lr/c;->b:Lr/b;

    .line 16
    .line 17
    return-void
.end method

.method public static final a(LG/p;LS/q;)V
    .locals 5

    .line 1
    sget-object v0, Lr/m;->c:Lr/m;

    .line 2
    .line 3
    iget v1, p0, LG/p;->P:I

    .line 4
    .line 5
    invoke-static {p0, p1}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0}, LG/p;->m()LG/n0;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    sget-object v3, Lq0/j;->c:Lq0/i;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    sget-object v3, Lq0/i;->b:Lq0/n;

    .line 19
    .line 20
    iget-object v4, p0, LG/p;->a:LF0/n;

    .line 21
    .line 22
    invoke-virtual {p0}, LG/p;->Y()V

    .line 23
    .line 24
    .line 25
    iget-boolean v4, p0, LG/p;->O:Z

    .line 26
    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0, v3}, LG/p;->l(Lq0/n;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {p0}, LG/p;->h0()V

    .line 34
    .line 35
    .line 36
    :goto_0
    sget-object v3, Lq0/i;->e:Lq0/h;

    .line 37
    .line 38
    invoke-static {p0, v0, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 39
    .line 40
    .line 41
    sget-object v0, Lq0/i;->d:Lq0/h;

    .line 42
    .line 43
    invoke-static {p0, v2, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 44
    .line 45
    .line 46
    sget-object v0, Lq0/i;->c:Lq0/h;

    .line 47
    .line 48
    invoke-static {p0, p1, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 49
    .line 50
    .line 51
    sget-object p1, Lq0/i;->f:Lq0/h;

    .line 52
    .line 53
    iget-boolean v0, p0, LG/p;->O:Z

    .line 54
    .line 55
    if-nez v0, :cond_1

    .line 56
    .line 57
    invoke-virtual {p0}, LG/p;->K()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-static {v0, v2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_2

    .line 70
    .line 71
    :cond_1
    invoke-static {v1, p0, v1, p1}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    const/4 p1, 0x1

    .line 75
    invoke-virtual {p0, p1}, LG/p;->p(Z)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public static final b(Lo0/D;)Lr/K;
    .locals 1

    .line 1
    invoke-interface {p0}, Lo0/D;->t()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lr/K;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lr/K;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    return-object p0
.end method

.method public static final c(Lr/K;)F
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    iget p0, p0, Lr/K;->a:F

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    :goto_0
    return p0
.end method

.method public static d(Lr/J;IIIIILo0/G;Ljava/util/List;[Lo0/M;I)Lo0/F;
    .locals 41

    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p3

    move/from16 v3, p4

    move/from16 v4, p5

    move-object/from16 v5, p7

    move/from16 v6, p9

    int-to-long v7, v4

    .line 1
    new-array v9, v6, [I

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    :goto_0
    if-ge v12, v6, :cond_5

    .line 2
    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v19

    move-object/from16 v11, v19

    check-cast v11, Lo0/D;

    .line 3
    invoke-static {v11}, Lr/c;->b(Lo0/D;)Lr/K;

    move-result-object v19

    .line 4
    invoke-static/range {v19 .. v19}, Lr/c;->c(Lr/K;)F

    move-result v19

    const/16 v18, 0x0

    cmpl-float v20, v19, v18

    if-lez v20, :cond_0

    add-float v10, v10, v19

    add-int/lit8 v13, v13, 0x1

    move-wide/from16 v20, v7

    goto :goto_6

    :cond_0
    sub-int v15, v2, v14

    .line 5
    aget-object v19, p8, v12

    if-nez v19, :cond_3

    const v1, 0x7fffffff

    if-ne v2, v1, :cond_1

    move-wide/from16 v20, v7

    const v1, 0x7fffffff

    :goto_1
    const/4 v5, 0x0

    goto :goto_3

    :cond_1
    if-gez v15, :cond_2

    const/4 v1, 0x0

    goto :goto_2

    :cond_2
    move v1, v15

    :goto_2
    move-wide/from16 v20, v7

    goto :goto_1

    .line 6
    :goto_3
    invoke-interface {v0, v5, v1, v3, v5}, Lr/J;->j(IIIZ)J

    move-result-wide v6

    .line 7
    invoke-interface {v11, v6, v7}, Lo0/D;->a(J)Lo0/M;

    move-result-object v19

    :goto_4
    move-object/from16 v1, v19

    goto :goto_5

    :cond_3
    move-wide/from16 v20, v7

    goto :goto_4

    .line 8
    :goto_5
    invoke-interface {v0, v1}, Lr/J;->i(Lo0/M;)I

    move-result v5

    .line 9
    invoke-interface {v0, v1}, Lr/J;->e(Lo0/M;)I

    move-result v6

    .line 10
    aput v5, v9, v12

    sub-int v7, v15, v5

    if-gez v7, :cond_4

    const/4 v7, 0x0

    .line 11
    :cond_4
    invoke-static {v4, v7}, Ljava/lang/Math;->min(II)I

    move-result v15

    add-int/2addr v5, v15

    add-int/2addr v14, v5

    move/from16 v5, v17

    .line 12
    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    move-result v5

    .line 13
    aput-object v1, p8, v12

    move/from16 v17, v5

    :goto_6
    add-int/lit8 v12, v12, 0x1

    move/from16 v1, p1

    move-object/from16 v5, p7

    move/from16 v6, p9

    move-wide/from16 v7, v20

    goto :goto_0

    :cond_5
    move-wide/from16 v20, v7

    move/from16 v5, v17

    if-nez v13, :cond_6

    sub-int/2addr v14, v15

    move/from16 v6, p1

    move-object v7, v0

    move v15, v5

    move-object/from16 v19, v9

    const/4 v2, 0x0

    const/4 v5, 0x0

    goto/16 :goto_f

    :cond_6
    const v1, 0x7fffffff

    if-eq v2, v1, :cond_7

    move v1, v2

    goto :goto_7

    :cond_7
    move/from16 v1, p1

    :goto_7
    add-int/lit8 v4, v13, -0x1

    int-to-long v6, v4

    mul-long v7, v20, v6

    sub-int v4, v1, v14

    int-to-long v11, v4

    sub-long/2addr v11, v7

    const-wide/16 v22, 0x0

    cmp-long v4, v11, v22

    if-gez v4, :cond_8

    move-wide/from16 v11, v22

    :cond_8
    long-to-float v4, v11

    div-float/2addr v4, v10

    move-wide/from16 v22, v11

    const/4 v6, 0x0

    .line 14
    :goto_8
    const-string v15, "weightedSize "

    move/from16 v17, v5

    const-string v5, "weightUnitSpace "

    move-object/from16 v19, v9

    const-string v9, "totalWeight "

    const-string v3, "remainingToTarget "

    move-object/from16 p5, v15

    const-string v15, "arrangementSpacingTotal "

    move-object/from16 v24, v5

    const-string v5, "fixedSpace "

    move/from16 v25, v10

    const-string v10, "weightChildrenCount "

    move-object/from16 v26, v9

    const-string v9, "arrangementSpacingPx "

    move-wide/from16 v27, v11

    const-string v11, "targetSpace "

    const-string v12, "mainAxisMin "

    move/from16 v0, p9

    if-ge v6, v0, :cond_9

    move-object/from16 v0, p7

    .line 15
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v29

    check-cast v29, Lo0/D;

    .line 16
    invoke-static/range {v29 .. v29}, Lr/c;->b(Lo0/D;)Lr/K;

    move-result-object v29

    move-object/from16 v30, v3

    invoke-static/range {v29 .. v29}, Lr/c;->c(Lr/K;)F

    move-result v3

    move-wide/from16 v31, v7

    mul-float v7, v4, v3

    .line 17
    :try_start_0
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    move-result v3
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    int-to-long v7, v3

    sub-long v22, v22, v7

    add-int/lit8 v6, v6, 0x1

    move-object/from16 v0, p0

    move/from16 v3, p4

    move/from16 v5, v17

    move-object/from16 v9, v19

    move/from16 v10, v25

    move-wide/from16 v11, v27

    move-wide/from16 v7, v31

    goto :goto_8

    :catch_0
    move-exception v0

    move-object v6, v0

    .line 18
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 19
    new-instance v8, Ljava/lang/StringBuilder;

    move-object/from16 v16, v6

    const-string v6, "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax "

    invoke-direct {v8, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v6, p1

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v1, v20

    invoke-virtual {v8, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v1, v31

    invoke-virtual {v8, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-object/from16 v1, v30

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v1, v27

    invoke-virtual {v8, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-object/from16 v1, v26

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v25

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-object/from16 v1, v24

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 20
    const-string v1, "itemWeight "

    .line 21
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-object/from16 v3, p5

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 22
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    move-object/from16 v1, v16

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    move-result-object v0

    throw v0

    :cond_9
    move/from16 v6, p1

    move-wide/from16 v33, v7

    move-wide/from16 v7, v20

    move-object/from16 v37, v24

    move-wide/from16 v35, v27

    move-object/from16 v20, v3

    move-object/from16 v24, v5

    move/from16 v21, v14

    const/4 v0, 0x0

    const/4 v3, 0x0

    move-object/from16 v14, p7

    move/from16 v5, p9

    move/from16 v40, v17

    move-object/from16 v17, v15

    move/from16 v15, v40

    :goto_9
    if-ge v0, v5, :cond_f

    .line 24
    aget-object v27, p8, v0

    if-nez v27, :cond_e

    .line 25
    invoke-interface {v14, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v27

    move-object/from16 v5, v27

    check-cast v5, Lo0/D;

    .line 26
    invoke-static {v5}, Lr/c;->b(Lo0/D;)Lr/K;

    move-result-object v14

    move/from16 v27, v13

    .line 27
    invoke-static {v14}, Lr/c;->c(Lr/K;)F

    move-result v13

    const/16 v18, 0x0

    cmpl-float v28, v13, v18

    if-lez v28, :cond_d

    move-object/from16 v28, v10

    .line 28
    invoke-static/range {v22 .. v23}, Ljava/lang/Long;->signum(J)I

    move-result v10

    move-wide/from16 v29, v7

    int-to-long v7, v10

    sub-long v22, v22, v7

    mul-float v7, v4, v13

    .line 29
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    move-result v8

    add-int/2addr v8, v10

    move/from16 v31, v10

    const/4 v10, 0x0

    .line 30
    invoke-static {v10, v8}, Ljava/lang/Math;->max(II)I

    move-result v8

    const/4 v10, 0x1

    if-eqz v14, :cond_a

    .line 31
    :try_start_1
    iget-boolean v14, v14, Lr/K;->b:Z
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_a

    :catch_1
    move-exception v0

    move/from16 v38, v4

    move-object/from16 v39, v9

    move/from16 v32, v13

    move-object/from16 v4, v20

    move/from16 v20, v7

    goto/16 :goto_d

    :cond_a
    move v14, v10

    :goto_a
    if-eqz v14, :cond_b

    const v14, 0x7fffffff

    if-eq v8, v14, :cond_c

    move/from16 v38, v4

    move v14, v8

    move-object/from16 v39, v9

    move/from16 v32, v13

    move-object/from16 v4, v20

    :goto_b
    move/from16 v13, p4

    move/from16 v20, v7

    move-object/from16 v7, p0

    goto :goto_c

    :cond_b
    const v14, 0x7fffffff

    :cond_c
    move/from16 v38, v4

    move-object/from16 v39, v9

    move/from16 v32, v13

    move-object/from16 v4, v20

    const/4 v14, 0x0

    goto :goto_b

    .line 32
    :goto_c
    :try_start_2
    invoke-interface {v7, v14, v8, v13, v10}, Lr/J;->j(IIIZ)J

    move-result-wide v8
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_2

    .line 33
    invoke-interface {v5, v8, v9}, Lo0/D;->a(J)Lo0/M;

    move-result-object v5

    .line 34
    invoke-interface {v7, v5}, Lr/J;->i(Lo0/M;)I

    move-result v8

    .line 35
    invoke-interface {v7, v5}, Lr/J;->e(Lo0/M;)I

    move-result v9

    .line 36
    aput v8, v19, v0

    add-int/2addr v3, v8

    .line 37
    invoke-static {v15, v9}, Ljava/lang/Math;->max(II)I

    move-result v8

    .line 38
    aput-object v5, p8, v0

    move v15, v8

    move-object/from16 v31, v17

    move/from16 v5, v21

    move-object/from16 v32, v24

    move/from16 v8, v25

    move/from16 v14, v27

    move-object/from16 v10, v28

    move-wide/from16 v20, v29

    move-wide/from16 v24, v33

    move-object/from16 v29, v37

    move/from16 v17, v38

    move-object/from16 v9, v39

    move-object/from16 v28, p5

    move-object/from16 v30, v26

    move-wide/from16 v26, v35

    goto/16 :goto_e

    :catch_2
    move-exception v0

    .line 39
    :goto_d
    new-instance v3, Ljava/lang/IllegalArgumentException;

    .line 40
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v7, "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax "

    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-object/from16 v9, v39

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v1, v29

    invoke-virtual {v5, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-object/from16 v10, v28

    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v14, v27

    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-object/from16 v1, v24

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v21

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-object/from16 v1, v17

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v1, v33

    invoke-virtual {v5, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v1, v35

    invoke-virtual {v5, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-object/from16 v1, v26

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v25

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-object/from16 v1, v37

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v38

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 41
    const-string v1, "weight "

    .line 42
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v32

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-object/from16 v1, p5

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v4, v20

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 43
    const-string v1, "crossAxisDesiredSize nullremainderUnit "

    .line 44
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, v31

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    const-string v1, "childMainAxisSize "

    .line 46
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 47
    invoke-direct {v3, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    move-result-object v0

    throw v0

    .line 49
    :cond_d
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "All weights <= 0 should have placeables"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_e
    move-object/from16 v28, p5

    move v14, v13

    move-object/from16 v31, v17

    move/from16 v5, v21

    move-object/from16 v32, v24

    move-object/from16 v30, v26

    move-wide/from16 v26, v35

    move-object/from16 v29, v37

    const/16 v18, 0x0

    move/from16 v13, p4

    move/from16 v17, v4

    move-object/from16 v4, v20

    move-wide/from16 v20, v7

    move/from16 v8, v25

    move-wide/from16 v24, v33

    move-object/from16 v7, p0

    :goto_e
    add-int/lit8 v0, v0, 0x1

    move v13, v14

    move-wide/from16 v33, v24

    move-wide/from16 v35, v26

    move-object/from16 p5, v28

    move-object/from16 v37, v29

    move-object/from16 v26, v30

    move-object/from16 v24, v32

    move-object/from16 v14, p7

    move/from16 v25, v8

    move-wide/from16 v7, v20

    move-object/from16 v20, v4

    move/from16 v21, v5

    move/from16 v4, v17

    move-object/from16 v17, v31

    move/from16 v5, p9

    goto/16 :goto_9

    :cond_f
    move-object/from16 v7, p0

    move/from16 v5, v21

    move-wide/from16 v24, v33

    int-to-long v0, v3

    add-long v0, v0, v24

    long-to-int v0, v0

    sub-int v1, v2, v5

    const/4 v2, 0x0

    .line 50
    invoke-static {v0, v2, v1}, La/a;->u(III)I

    move-result v0

    move v14, v5

    move v5, v0

    :goto_f
    add-int/2addr v5, v14

    if-gez v5, :cond_10

    move v5, v2

    .line 51
    :cond_10
    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    move-result v0

    move/from16 v1, p2

    .line 52
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-static {v15, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    move/from16 v3, p9

    .line 53
    new-array v4, v3, [I

    move v5, v2

    :goto_10
    if-ge v5, v3, :cond_11

    aput v2, v4, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_10

    :cond_11
    move-object/from16 v5, p6

    move-object/from16 v6, v19

    .line 54
    invoke-interface {v7, v0, v5, v6, v4}, Lr/J;->b(ILo0/G;[I[I)V

    move-object/from16 p1, p8

    move-object/from16 p2, p6

    move-object/from16 p3, v4

    move/from16 p4, v0

    move/from16 p5, v1

    .line 55
    invoke-interface/range {p0 .. p5}, Lr/J;->d([Lo0/M;Lo0/G;[III)Lo0/F;

    move-result-object v0

    return-object v0
.end method

.method public static final e(LT0/a;)Lr/D;
    .locals 4

    .line 1
    new-instance v0, Lr/D;

    .line 2
    .line 3
    iget v1, p0, LT0/a;->a:I

    .line 4
    .line 5
    iget v2, p0, LT0/a;->d:I

    .line 6
    .line 7
    iget v3, p0, LT0/a;->b:I

    .line 8
    .line 9
    iget p0, p0, LT0/a;->c:I

    .line 10
    .line 11
    invoke-direct {v0, v1, v3, p0, v2}, Lr/D;-><init>(IIII)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
