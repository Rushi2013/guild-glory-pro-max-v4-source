.class public abstract Lz0/A;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:J

.field public static final b:J

.field public static final c:J

.field public static final d:LK0/k;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/16 v0, 0xe

    .line 2
    .line 3
    invoke-static {v0}, LF1/a;->O(I)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sput-wide v0, Lz0/A;->a:J

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-static {v0}, LF1/a;->O(I)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    sput-wide v0, Lz0/A;->b:J

    .line 15
    .line 16
    sget-wide v0, LZ/t;->f:J

    .line 17
    .line 18
    sput-wide v0, Lz0/A;->c:J

    .line 19
    .line 20
    sget-wide v0, LZ/t;->b:J

    .line 21
    .line 22
    const-wide/16 v2, 0x10

    .line 23
    .line 24
    cmp-long v2, v0, v2

    .line 25
    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    new-instance v2, LK0/c;

    .line 29
    .line 30
    invoke-direct {v2, v0, v1}, LK0/c;-><init>(J)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget-object v2, LK0/j;->a:LK0/j;

    .line 35
    .line 36
    :goto_0
    sput-object v2, Lz0/A;->d:LK0/k;

    .line 37
    .line 38
    return-void
.end method

.method public static final a(Lz0/z;JLZ/J;FJLE0/l;LE0/j;LE0/k;LE0/r;Ljava/lang/String;JLK0/a;LK0/l;LG0/b;JLK0/h;LZ/N;Lb0/c;)Lz0/z;
    .locals 19

    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    move-object/from16 v3, p3

    move/from16 v4, p4

    move-object/from16 v5, p7

    move-object/from16 v6, p8

    move-object/from16 v7, p9

    move-object/from16 v8, p10

    move-object/from16 v9, p11

    move-object/from16 v10, p14

    move-object/from16 v11, p15

    move-object/from16 v12, p16

    move-wide/from16 v13, p17

    move-object/from16 v15, p19

    .line 1
    invoke-static/range {p5 .. p6}, LF1/a;->Q(J)Z

    move-result v16

    const-wide/16 v17, 0x10

    if-nez v16, :cond_3

    .line 2
    iget-wide v13, v0, Lz0/z;->b:J

    move-wide/from16 v11, p5

    .line 3
    invoke-static {v11, v12, v13, v14}, LL0/m;->a(JJ)Z

    move-result v13

    if-eqz v13, :cond_0

    goto :goto_0

    :cond_0
    move-object/from16 v13, p15

    :cond_1
    move-wide/from16 v11, p17

    :cond_2
    move-object/from16 v15, p21

    goto/16 :goto_2

    :cond_3
    move-wide/from16 v11, p5

    :goto_0
    if-nez v3, :cond_4

    cmp-long v13, v1, v17

    if-eqz v13, :cond_4

    .line 4
    iget-object v13, v0, Lz0/z;->a:LK0/k;

    .line 5
    invoke-interface {v13}, LK0/k;->b()J

    move-result-wide v13

    invoke-static {v1, v2, v13, v14}, LZ/t;->c(JJ)Z

    move-result v13

    if-eqz v13, :cond_0

    :cond_4
    if-eqz v6, :cond_5

    .line 6
    iget-object v13, v0, Lz0/z;->d:LE0/j;

    .line 7
    invoke-virtual {v6, v13}, LE0/j;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    :cond_5
    if-eqz v5, :cond_6

    .line 8
    iget-object v13, v0, Lz0/z;->c:LE0/l;

    .line 9
    invoke-virtual {v5, v13}, LE0/l;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    :cond_6
    if-eqz v8, :cond_7

    .line 10
    iget-object v13, v0, Lz0/z;->f:LE0/r;

    if-ne v8, v13, :cond_0

    .line 11
    :cond_7
    invoke-static/range {p12 .. p13}, LF1/a;->Q(J)Z

    move-result v13

    if-nez v13, :cond_8

    .line 12
    iget-wide v13, v0, Lz0/z;->h:J

    move-wide/from16 v11, p12

    .line 13
    invoke-static {v11, v12, v13, v14}, LL0/m;->a(JJ)Z

    move-result v13

    if-eqz v13, :cond_0

    goto :goto_1

    :cond_8
    move-wide/from16 v11, p12

    :goto_1
    if-eqz v15, :cond_9

    .line 14
    iget-object v13, v0, Lz0/z;->m:LK0/h;

    .line 15
    invoke-virtual {v15, v13}, LK0/h;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    .line 16
    :cond_9
    iget-object v13, v0, Lz0/z;->a:LK0/k;

    .line 17
    invoke-interface {v13}, LK0/k;->c()LZ/J;

    move-result-object v13

    invoke-static {v3, v13}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    if-eqz v3, :cond_a

    .line 18
    iget-object v13, v0, Lz0/z;->a:LK0/k;

    invoke-interface {v13}, LK0/k;->a()F

    move-result v13

    cmpg-float v13, v4, v13

    if-nez v13, :cond_0

    :cond_a
    if-eqz v7, :cond_b

    .line 19
    iget-object v13, v0, Lz0/z;->e:LE0/k;

    invoke-virtual {v7, v13}, LE0/k;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    :cond_b
    if-eqz v9, :cond_c

    .line 20
    iget-object v13, v0, Lz0/z;->g:Ljava/lang/String;

    invoke-virtual {v9, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    :cond_c
    if-eqz v10, :cond_d

    .line 21
    iget-object v13, v0, Lz0/z;->i:LK0/a;

    invoke-virtual {v10, v13}, LK0/a;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    :cond_d
    move-object/from16 v13, p15

    if-eqz v13, :cond_e

    .line 22
    iget-object v14, v0, Lz0/z;->j:LK0/l;

    invoke-virtual {v13, v14}, LK0/l;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_1

    :cond_e
    move-object/from16 v14, p16

    if-eqz v14, :cond_f

    .line 23
    iget-object v11, v0, Lz0/z;->k:LG0/b;

    invoke-virtual {v14, v11}, LG0/b;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_1

    :cond_f
    move-wide/from16 v11, p17

    cmp-long v16, v11, v17

    if-eqz v16, :cond_10

    .line 24
    iget-wide v14, v0, Lz0/z;->l:J

    invoke-static {v11, v12, v14, v15}, LZ/t;->c(JJ)Z

    move-result v14

    if-eqz v14, :cond_2

    :cond_10
    move-object/from16 v14, p20

    if-eqz v14, :cond_11

    .line 25
    iget-object v15, v0, Lz0/z;->n:LZ/N;

    invoke-virtual {v14, v15}, LZ/N;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_2

    :cond_11
    move-object/from16 v15, p21

    if-eqz v15, :cond_12

    .line 26
    iget-object v14, v0, Lz0/z;->o:Lb0/c;

    invoke-virtual {v15, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_12

    goto :goto_2

    :cond_12
    return-object v0

    .line 27
    :goto_2
    sget-object v14, LK0/j;->a:LK0/j;

    if-eqz v3, :cond_16

    .line 28
    instance-of v1, v3, LZ/Q;

    if-eqz v1, :cond_14

    move-object v1, v3

    check-cast v1, LZ/Q;

    iget-wide v1, v1, LZ/Q;->e:J

    invoke-static {v4, v1, v2}, La/a;->J(FJ)J

    move-result-wide v1

    cmp-long v3, v1, v17

    if-eqz v3, :cond_13

    .line 29
    new-instance v3, LK0/c;

    invoke-direct {v3, v1, v2}, LK0/c;-><init>(J)V

    goto :goto_3

    :cond_13
    move-object v3, v14

    goto :goto_3

    .line 30
    :cond_14
    instance-of v1, v3, LZ/M;

    if-eqz v1, :cond_15

    new-instance v1, LK0/b;

    move-object v2, v3

    check-cast v2, LZ/M;

    invoke-direct {v1, v2, v4}, LK0/b;-><init>(LZ/M;F)V

    move-object v3, v1

    goto :goto_3

    :cond_15
    new-instance v0, LM1/o;

    .line 31
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 32
    throw v0

    :cond_16
    cmp-long v3, v1, v17

    if-eqz v3, :cond_13

    .line 33
    new-instance v3, LK0/c;

    invoke-direct {v3, v1, v2}, LK0/c;-><init>(J)V

    .line 34
    :goto_3
    iget-object v1, v0, Lz0/z;->a:LK0/k;

    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    instance-of v2, v3, LK0/b;

    if-eqz v2, :cond_18

    instance-of v4, v1, LK0/b;

    if-eqz v4, :cond_18

    .line 37
    new-instance v2, LK0/b;

    move-object v4, v3

    check-cast v4, LK0/b;

    check-cast v3, LK0/b;

    .line 38
    iget v3, v3, LK0/b;->b:F

    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    move-result v14

    if-eqz v14, :cond_17

    .line 39
    invoke-interface {v1}, LK0/k;->a()F

    move-result v3

    .line 40
    :cond_17
    iget-object v1, v4, LK0/b;->a:LZ/M;

    invoke-direct {v2, v1, v3}, LK0/b;-><init>(LZ/M;F)V

    move-object v3, v2

    goto :goto_4

    :cond_18
    if-eqz v2, :cond_19

    .line 41
    instance-of v4, v1, LK0/b;

    if-nez v4, :cond_19

    goto :goto_4

    :cond_19
    if-nez v2, :cond_1b

    .line 42
    instance-of v2, v1, LK0/b;

    if-eqz v2, :cond_1b

    :cond_1a
    move-object v3, v1

    goto :goto_4

    .line 43
    :cond_1b
    invoke-virtual {v3, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1a

    :goto_4
    if-nez v8, :cond_1c

    .line 44
    iget-object v1, v0, Lz0/z;->f:LE0/r;

    goto :goto_5

    :cond_1c
    move-object v1, v8

    .line 45
    :goto_5
    invoke-static/range {p5 .. p6}, LF1/a;->Q(J)Z

    move-result v2

    move-object/from16 p10, v1

    if-nez v2, :cond_1d

    move-wide/from16 v1, p5

    goto :goto_6

    :cond_1d
    iget-wide v1, v0, Lz0/z;->b:J

    :goto_6
    if-nez v5, :cond_1e

    .line 46
    iget-object v4, v0, Lz0/z;->c:LE0/l;

    goto :goto_7

    :cond_1e
    move-object v4, v5

    :goto_7
    if-nez v6, :cond_1f

    .line 47
    iget-object v5, v0, Lz0/z;->d:LE0/j;

    goto :goto_8

    :cond_1f
    move-object v5, v6

    :goto_8
    if-nez v7, :cond_20

    .line 48
    iget-object v6, v0, Lz0/z;->e:LE0/k;

    goto :goto_9

    :cond_20
    move-object v6, v7

    :goto_9
    if-nez v9, :cond_21

    .line 49
    iget-object v7, v0, Lz0/z;->g:Ljava/lang/String;

    goto :goto_a

    :cond_21
    move-object v7, v9

    .line 50
    :goto_a
    invoke-static/range {p12 .. p13}, LF1/a;->Q(J)Z

    move-result v8

    if-nez v8, :cond_22

    move-wide/from16 v8, p12

    goto :goto_b

    .line 51
    :cond_22
    iget-wide v8, v0, Lz0/z;->h:J

    :goto_b
    if-nez v10, :cond_23

    .line 52
    iget-object v10, v0, Lz0/z;->i:LK0/a;

    :cond_23
    if-nez v13, :cond_24

    .line 53
    iget-object v13, v0, Lz0/z;->j:LK0/l;

    :cond_24
    if-nez p16, :cond_25

    .line 54
    iget-object v14, v0, Lz0/z;->k:LG0/b;

    goto :goto_c

    :cond_25
    move-object/from16 v14, p16

    :goto_c
    cmp-long v16, v11, v17

    if-eqz v16, :cond_26

    goto :goto_d

    .line 55
    :cond_26
    iget-wide v11, v0, Lz0/z;->l:J

    :goto_d
    move-wide/from16 p14, v11

    if-nez p19, :cond_27

    .line 56
    iget-object v11, v0, Lz0/z;->m:LK0/h;

    goto :goto_e

    :cond_27
    move-object/from16 v11, p19

    :goto_e
    if-nez p20, :cond_28

    .line 57
    iget-object v12, v0, Lz0/z;->n:LZ/N;

    goto :goto_f

    :cond_28
    move-object/from16 v12, p20

    :goto_f
    if-nez v15, :cond_29

    .line 58
    iget-object v0, v0, Lz0/z;->o:Lb0/c;

    move-object v15, v0

    .line 59
    :cond_29
    new-instance v0, Lz0/z;

    move-object/from16 p0, v0

    move-object/from16 p1, v3

    move-wide/from16 p2, v1

    move-object/from16 p4, v4

    move-object/from16 p5, v5

    move-object/from16 p6, v6

    move-object/from16 p7, p10

    move-object/from16 p8, v7

    move-wide/from16 p9, v8

    move-object/from16 p11, v10

    move-object/from16 p12, v13

    move-object/from16 p13, v14

    move-object/from16 p16, v11

    move-object/from16 p17, v12

    move-object/from16 p18, v15

    invoke-direct/range {p0 .. p18}, Lz0/z;-><init>(LK0/k;JLE0/l;LE0/j;LE0/k;LE0/r;Ljava/lang/String;JLK0/a;LK0/l;LG0/b;JLK0/h;LZ/N;Lb0/c;)V

    return-object v0
.end method
