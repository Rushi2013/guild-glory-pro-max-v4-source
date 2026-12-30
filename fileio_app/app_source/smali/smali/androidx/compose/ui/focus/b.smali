.class public final Landroidx/compose/ui/focus/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX/h;


# instance fields
.field public final a:Lr0/q;

.field public final b:Lr0/p;

.field public final c:LX/e;

.field public final d:LX/e;

.field public final e:Lr0/r;

.field public final f:LX/t;

.field public final g:LX/f;

.field public final h:LA/V;

.field public final i:LS/q;

.field public j:Lj/u;


# direct methods
.method public constructor <init>(Lr0/p;Lr0/q;Lr0/p;LX/e;LX/e;Lr0/r;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Landroidx/compose/ui/focus/b;->a:Lr0/q;

    .line 5
    .line 6
    iput-object p3, p0, Landroidx/compose/ui/focus/b;->b:Lr0/p;

    .line 7
    .line 8
    iput-object p4, p0, Landroidx/compose/ui/focus/b;->c:LX/e;

    .line 9
    .line 10
    iput-object p5, p0, Landroidx/compose/ui/focus/b;->d:LX/e;

    .line 11
    .line 12
    iput-object p6, p0, Landroidx/compose/ui/focus/b;->e:Lr0/r;

    .line 13
    .line 14
    new-instance p2, LX/t;

    .line 15
    .line 16
    invoke-direct {p2}, LS/p;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, Landroidx/compose/ui/focus/b;->f:LX/t;

    .line 20
    .line 21
    new-instance p2, LX/f;

    .line 22
    .line 23
    new-instance p3, LX/e;

    .line 24
    .line 25
    const-class v3, Landroidx/compose/ui/focus/b;

    .line 26
    .line 27
    const-string v4, "invalidateOwnerFocusState"

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    const-string v5, "invalidateOwnerFocusState()V"

    .line 31
    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v7, 0x1

    .line 34
    move-object v0, p3

    .line 35
    move-object v2, p0

    .line 36
    invoke-direct/range {v0 .. v7}, LX/e;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    invoke-direct {p2, p1, p3}, LX/f;-><init>(Lr0/p;LX/e;)V

    .line 40
    .line 41
    .line 42
    iput-object p2, p0, Landroidx/compose/ui/focus/b;->g:LX/f;

    .line 43
    .line 44
    new-instance p1, LA/V;

    .line 45
    .line 46
    invoke-direct {p1}, LA/V;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, Landroidx/compose/ui/focus/b;->h:LA/V;

    .line 50
    .line 51
    new-instance p1, Landroidx/compose/ui/focus/FocusPropertiesElement;

    .line 52
    .line 53
    new-instance p2, LX/m;

    .line 54
    .line 55
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-direct {p1, p2}, Landroidx/compose/ui/focus/FocusPropertiesElement;-><init>(LX/m;)V

    .line 59
    .line 60
    .line 61
    new-instance p2, Landroidx/compose/ui/focus/FocusOwnerImpl$modifier$2;

    .line 62
    .line 63
    invoke-direct {p2, p0}, Landroidx/compose/ui/focus/FocusOwnerImpl$modifier$2;-><init>(Landroidx/compose/ui/focus/b;)V

    .line 64
    .line 65
    .line 66
    invoke-interface {p1, p2}, LS/q;->i(LS/q;)LS/q;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p1, p0, Landroidx/compose/ui/focus/b;->i:LS/q;

    .line 71
    .line 72
    return-void
.end method


# virtual methods
.method public final a(IZZ)Z
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/b;->h:LA/V;

    .line 2
    .line 3
    sget-object v1, LX/g;->g:LX/g;

    .line 4
    .line 5
    :try_start_0
    iget-boolean v2, v0, LA/V;->b:Z

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    invoke-static {v0}, LA/V;->a(LA/V;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_3

    .line 15
    :cond_0
    :goto_0
    const/4 v2, 0x1

    .line 16
    iput-boolean v2, v0, LA/V;->b:Z

    .line 17
    .line 18
    iget-object v3, v0, LA/V;->d:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v3, LI/d;

    .line 21
    .line 22
    invoke-virtual {v3, v1}, LI/d;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Landroidx/compose/ui/focus/b;->f:LX/t;

    .line 26
    .line 27
    if-nez p2, :cond_2

    .line 28
    .line 29
    :try_start_1
    invoke-static {v1, p1}, LX/d;->u(LX/t;I)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    invoke-static {p1}, Lm/g;->c(I)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eq p1, v2, :cond_1

    .line 38
    .line 39
    const/4 v3, 0x2

    .line 40
    if-eq p1, v3, :cond_1

    .line 41
    .line 42
    const/4 v3, 0x3

    .line 43
    if-eq p1, v3, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const/4 p1, 0x0

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    :goto_1
    invoke-static {v1, p2, v2}, LX/d;->e(LX/t;ZZ)Z

    .line 49
    .line 50
    .line 51
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    :goto_2
    invoke-static {v0}, LA/V;->b(LA/V;)V

    .line 53
    .line 54
    .line 55
    if-eqz p1, :cond_3

    .line 56
    .line 57
    if-eqz p3, :cond_3

    .line 58
    .line 59
    iget-object p2, p0, Landroidx/compose/ui/focus/b;->c:LX/e;

    .line 60
    .line 61
    invoke-virtual {p2}, LX/e;->invoke()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    :cond_3
    return p1

    .line 65
    :goto_3
    invoke-static {v0}, LA/V;->b(LA/V;)V

    .line 66
    .line 67
    .line 68
    throw p1
.end method

.method public final b(Landroid/view/KeyEvent;Lkotlin/jvm/functions/Function0;)Z
    .locals 40

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    iget-object v2, v0, Landroidx/compose/ui/focus/b;->g:LX/f;

    invoke-virtual {v2}, LX/f;->a()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    .line 2
    const-string v1, "FocusRelatedWarning: Dispatching key event while focus system is invalidated."

    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {v2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    return v3

    .line 3
    :cond_0
    invoke-static/range {p1 .. p1}, Li0/c;->u(Landroid/view/KeyEvent;)J

    move-result-wide v4

    .line 4
    invoke-static/range {p1 .. p1}, Li0/c;->A(Landroid/view/KeyEvent;)I

    move-result v2

    const/4 v6, 0x2

    .line 5
    invoke-static {v2, v6}, LY/h;->o(II)Z

    move-result v6

    const/4 v8, 0x3

    const/4 v9, 0x1

    const/4 v15, 0x6

    const-wide/16 v16, 0x1

    const-wide/16 v18, 0x0

    const-wide v20, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    const-wide v22, 0x101010101010101L

    const/16 v24, 0x3f

    const v25, -0x3361d2af    # -8.293031E7f

    if-eqz v6, :cond_12

    .line 6
    iget-object v2, v0, Landroidx/compose/ui/focus/b;->j:Lj/u;

    if-nez v2, :cond_1

    new-instance v2, Lj/u;

    invoke-direct {v2, v8}, Lj/u;-><init>(I)V

    .line 7
    iput-object v2, v0, Landroidx/compose/ui/focus/b;->j:Lj/u;

    :cond_1
    move-object v6, v2

    .line 8
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    mul-int v2, v2, v25

    shl-int/lit8 v26, v2, 0x10

    xor-int v2, v2, v26

    ushr-int/lit8 v7, v2, 0x7

    and-int/lit8 v2, v2, 0x7f

    .line 9
    iget v3, v6, Lj/u;->c:I

    and-int v27, v7, v3

    move/from16 v28, v27

    const/16 v27, 0x0

    .line 10
    :goto_0
    iget-object v14, v6, Lj/u;->a:[J

    shr-int/lit8 v29, v28, 0x3

    and-int/lit8 v30, v28, 0x7

    shl-int/lit8 v10, v30, 0x3

    .line 11
    aget-wide v31, v14, v29

    ushr-long v31, v31, v10

    add-int/lit8 v29, v29, 0x1

    aget-wide v29, v14, v29

    rsub-int/lit8 v11, v10, 0x40

    shl-long v29, v29, v11

    int-to-long v10, v10

    neg-long v10, v10

    shr-long v10, v10, v24

    and-long v10, v29, v10

    or-long v10, v31, v10

    int-to-long v12, v2

    mul-long v31, v12, v22

    xor-long v8, v10, v31

    sub-long v31, v8, v22

    not-long v8, v8

    and-long v8, v31, v8

    and-long v8, v8, v20

    :goto_1
    cmp-long v31, v8, v18

    if-eqz v31, :cond_3

    .line 12
    invoke-static {v8, v9}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    move-result v31

    const/4 v14, 0x3

    shr-int/lit8 v31, v31, 0x3

    add-int v31, v28, v31

    and-int v31, v31, v3

    .line 13
    iget-object v14, v6, Lj/u;->b:[J

    aget-wide v33, v14, v31

    cmp-long v14, v33, v4

    if-nez v14, :cond_2

    move-wide/from16 v35, v4

    goto/16 :goto_a

    :cond_2
    sub-long v33, v8, v16

    and-long v8, v8, v33

    goto :goto_1

    :cond_3
    not-long v8, v10

    shl-long/2addr v8, v15

    and-long/2addr v8, v10

    and-long v8, v8, v20

    cmp-long v8, v8, v18

    if-eqz v8, :cond_11

    .line 14
    invoke-virtual {v6, v7}, Lj/u;->b(I)I

    move-result v2

    .line 15
    iget v3, v6, Lj/u;->e:I

    const-wide/16 v8, 0x80

    if-nez v3, :cond_4

    iget-object v3, v6, Lj/u;->a:[J

    shr-int/lit8 v10, v2, 0x3

    .line 16
    aget-wide v10, v3, v10

    and-int/lit8 v3, v2, 0x7

    const/4 v14, 0x3

    shl-int/2addr v3, v14

    shr-long/2addr v10, v3

    const-wide/16 v15, 0xff

    and-long/2addr v10, v15

    const-wide/16 v15, 0xfe

    cmp-long v3, v10, v15

    if-nez v3, :cond_5

    :cond_4
    move-wide/from16 v35, v4

    move-wide/from16 v37, v12

    goto/16 :goto_7

    .line 17
    :cond_5
    iget v2, v6, Lj/u;->c:I

    const/16 v3, 0x8

    if-le v2, v3, :cond_c

    iget v3, v6, Lj/u;->d:I

    int-to-long v10, v3

    const-wide/16 v15, 0x20

    mul-long/2addr v10, v15

    int-to-long v2, v2

    const-wide/16 v15, 0x19

    mul-long/2addr v2, v15

    const-wide/high16 v15, -0x8000000000000000L

    xor-long/2addr v10, v15

    xor-long/2addr v2, v15

    .line 18
    invoke-static {v10, v11, v2, v3}, Ljava/lang/Long;->compare(JJ)I

    move-result v2

    if-gtz v2, :cond_c

    .line 19
    iget-object v2, v6, Lj/u;->a:[J

    .line 20
    iget v3, v6, Lj/u;->c:I

    .line 21
    iget-object v10, v6, Lj/u;->b:[J

    .line 22
    invoke-static {v2, v3}, Lj/F;->a([JI)V

    const/4 v11, 0x0

    const/4 v14, -0x1

    :goto_2
    if-eq v11, v3, :cond_b

    shr-int/lit8 v17, v11, 0x3

    .line 23
    aget-wide v20, v2, v17

    and-int/lit8 v22, v11, 0x7

    const/16 v23, 0x3

    shl-int/lit8 v22, v22, 0x3

    shr-long v20, v20, v22

    const-wide/16 v27, 0xff

    and-long v20, v20, v27

    cmp-long v24, v20, v8

    if-nez v24, :cond_6

    add-int/lit8 v14, v11, 0x1

    move/from16 v39, v14

    move v14, v11

    move/from16 v11, v39

    goto :goto_2

    :cond_6
    const-wide/16 v27, 0xfe

    cmp-long v20, v20, v27

    if-eqz v20, :cond_7

    add-int/lit8 v11, v11, 0x1

    goto :goto_2

    .line 24
    :cond_7
    aget-wide v20, v10, v11

    .line 25
    invoke-static/range {v20 .. v21}, Ljava/lang/Long;->hashCode(J)I

    move-result v20

    mul-int v20, v20, v25

    shl-int/lit8 v21, v20, 0x10

    xor-int v20, v20, v21

    ushr-int/lit8 v8, v20, 0x7

    .line 26
    invoke-virtual {v6, v8}, Lj/u;->b(I)I

    move-result v9

    and-int/2addr v8, v3

    sub-int v21, v9, v8

    and-int v21, v21, v3

    const/16 v24, 0x8

    .line 27
    div-int/lit8 v15, v21, 0x8

    sub-int v8, v11, v8

    and-int/2addr v8, v3

    .line 28
    div-int/lit8 v8, v8, 0x8

    const-wide v33, 0xffffffffffffffL

    if-ne v15, v8, :cond_8

    and-int/lit8 v8, v20, 0x7f

    int-to-long v8, v8

    .line 29
    aget-wide v15, v2, v17

    const-wide/16 v20, 0xff

    shl-long v0, v20, v22

    not-long v0, v0

    and-long/2addr v0, v15

    shl-long v8, v8, v22

    or-long/2addr v0, v8

    aput-wide v0, v2, v17

    .line 30
    array-length v0, v2

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    const/4 v1, 0x0

    .line 31
    aget-wide v8, v2, v1

    and-long v8, v8, v33

    const-wide/high16 v15, -0x8000000000000000L

    or-long/2addr v8, v15

    aput-wide v8, v2, v0

    add-int/lit8 v11, v11, 0x1

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-wide/16 v8, 0x80

    const-wide/high16 v15, -0x8000000000000000L

    goto :goto_2

    :cond_8
    shr-int/lit8 v0, v9, 0x3

    .line 32
    aget-wide v15, v2, v0

    and-int/lit8 v1, v9, 0x7

    const/4 v8, 0x3

    shl-int/2addr v1, v8

    shr-long v23, v15, v1

    const-wide/16 v29, 0xff

    and-long v23, v23, v29

    const-wide/16 v27, 0x80

    cmp-long v21, v23, v27

    if-nez v21, :cond_9

    and-int/lit8 v14, v20, 0x7f

    move/from16 v21, v9

    int-to-long v8, v14

    move-wide/from16 v35, v4

    shl-long v4, v29, v1

    not-long v4, v4

    and-long/2addr v4, v15

    shl-long/2addr v8, v1

    or-long/2addr v4, v8

    .line 33
    aput-wide v4, v2, v0

    .line 34
    aget-wide v0, v2, v17

    shl-long v4, v29, v22

    not-long v4, v4

    and-long/2addr v0, v4

    const-wide/16 v4, 0x80

    shl-long v8, v4, v22

    or-long/2addr v0, v8

    aput-wide v0, v2, v17

    .line 35
    aget-wide v0, v10, v11

    aput-wide v0, v10, v21

    .line 36
    aput-wide v18, v10, v11

    move v14, v11

    move-wide/from16 v37, v12

    goto :goto_3

    :cond_9
    move-wide/from16 v35, v4

    move/from16 v21, v9

    and-int/lit8 v4, v20, 0x7f

    int-to-long v4, v4

    move-wide/from16 v37, v12

    const-wide/16 v8, 0xff

    shl-long v12, v8, v1

    not-long v8, v12

    and-long/2addr v8, v15

    shl-long/2addr v4, v1

    or-long/2addr v4, v8

    .line 37
    aput-wide v4, v2, v0

    const/4 v0, -0x1

    if-ne v14, v0, :cond_a

    add-int/lit8 v0, v11, 0x1

    .line 38
    invoke-static {v2, v0, v3}, Lj/F;->b([JII)I

    move-result v14

    .line 39
    :cond_a
    aget-wide v0, v10, v21

    aput-wide v0, v10, v14

    .line 40
    aget-wide v0, v10, v11

    aput-wide v0, v10, v21

    .line 41
    aget-wide v0, v10, v14

    aput-wide v0, v10, v11

    add-int/lit8 v11, v11, -0x1

    .line 42
    :goto_3
    array-length v0, v2

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    const/4 v4, 0x0

    .line 43
    aget-wide v8, v2, v4

    and-long v4, v8, v33

    const-wide/high16 v8, -0x8000000000000000L

    or-long/2addr v4, v8

    aput-wide v4, v2, v0

    add-int/2addr v11, v1

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-wide v15, v8

    move-wide/from16 v4, v35

    move-wide/from16 v12, v37

    const-wide/16 v8, 0x80

    goto/16 :goto_2

    :cond_b
    move-wide/from16 v35, v4

    move-wide/from16 v37, v12

    .line 44
    iget v0, v6, Lj/u;->c:I

    .line 45
    invoke-static {v0}, Lj/F;->c(I)I

    move-result v0

    iget v1, v6, Lj/u;->d:I

    sub-int/2addr v0, v1

    iput v0, v6, Lj/u;->e:I

    goto/16 :goto_6

    :cond_c
    move-wide/from16 v35, v4

    move-wide/from16 v37, v12

    .line 46
    iget v0, v6, Lj/u;->c:I

    invoke-static {v0}, Lj/F;->d(I)I

    move-result v0

    .line 47
    iget-object v1, v6, Lj/u;->a:[J

    .line 48
    iget-object v2, v6, Lj/u;->b:[J

    .line 49
    iget v3, v6, Lj/u;->c:I

    .line 50
    invoke-virtual {v6, v0}, Lj/u;->c(I)V

    .line 51
    iget-object v0, v6, Lj/u;->a:[J

    .line 52
    iget-object v4, v6, Lj/u;->b:[J

    .line 53
    iget v5, v6, Lj/u;->c:I

    const/4 v8, 0x0

    :goto_4
    if-ge v8, v3, :cond_e

    shr-int/lit8 v9, v8, 0x3

    .line 54
    aget-wide v9, v1, v9

    and-int/lit8 v11, v8, 0x7

    const/4 v12, 0x3

    shl-int/2addr v11, v12

    shr-long/2addr v9, v11

    const-wide/16 v11, 0xff

    and-long/2addr v9, v11

    const-wide/16 v11, 0x80

    cmp-long v9, v9, v11

    if-gez v9, :cond_d

    .line 55
    aget-wide v9, v2, v8

    .line 56
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v11

    mul-int v11, v11, v25

    shl-int/lit8 v12, v11, 0x10

    xor-int/2addr v11, v12

    ushr-int/lit8 v12, v11, 0x7

    .line 57
    invoke-virtual {v6, v12}, Lj/u;->b(I)I

    move-result v12

    and-int/lit8 v11, v11, 0x7f

    int-to-long v14, v11

    shr-int/lit8 v11, v12, 0x3

    and-int/lit8 v13, v12, 0x7

    const/16 v16, 0x3

    shl-int/lit8 v13, v13, 0x3

    .line 58
    aget-wide v17, v0, v11

    move-object/from16 v21, v1

    move-object/from16 v22, v2

    const-wide/16 v19, 0xff

    shl-long v1, v19, v13

    not-long v1, v1

    and-long v1, v17, v1

    shl-long v13, v14, v13

    or-long/2addr v1, v13

    aput-wide v1, v0, v11

    add-int/lit8 v11, v12, -0x7

    and-int/2addr v11, v5

    and-int/lit8 v13, v5, 0x7

    add-int/2addr v11, v13

    const/4 v13, 0x3

    shr-int/2addr v11, v13

    .line 59
    aput-wide v1, v0, v11

    .line 60
    aput-wide v9, v4, v12

    goto :goto_5

    :cond_d
    move-object/from16 v21, v1

    move-object/from16 v22, v2

    :goto_5
    add-int/lit8 v8, v8, 0x1

    move-object/from16 v1, v21

    move-object/from16 v2, v22

    goto :goto_4

    .line 61
    :cond_e
    :goto_6
    invoke-virtual {v6, v7}, Lj/u;->b(I)I

    move-result v0

    move/from16 v31, v0

    goto :goto_8

    :goto_7
    move/from16 v31, v2

    .line 62
    :goto_8
    iget v0, v6, Lj/u;->d:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, v6, Lj/u;->d:I

    .line 63
    iget v0, v6, Lj/u;->e:I

    iget-object v1, v6, Lj/u;->a:[J

    shr-int/lit8 v2, v31, 0x3

    .line 64
    aget-wide v3, v1, v2

    and-int/lit8 v5, v31, 0x7

    const/4 v7, 0x3

    shl-int/2addr v5, v7

    shr-long v7, v3, v5

    const-wide/16 v9, 0xff

    and-long/2addr v7, v9

    const-wide/16 v11, 0x80

    cmp-long v7, v7, v11

    if-nez v7, :cond_f

    const/4 v7, 0x1

    goto :goto_9

    :cond_f
    const/4 v7, 0x0

    :goto_9
    sub-int/2addr v0, v7

    .line 65
    iput v0, v6, Lj/u;->e:I

    .line 66
    iget v0, v6, Lj/u;->c:I

    shl-long v7, v9, v5

    not-long v7, v7

    and-long/2addr v3, v7

    shl-long v7, v37, v5

    or-long/2addr v3, v7

    .line 67
    aput-wide v3, v1, v2

    add-int/lit8 v2, v31, -0x7

    and-int/2addr v2, v0

    and-int/lit8 v0, v0, 0x7

    add-int/2addr v2, v0

    const/4 v0, 0x3

    shr-int/lit8 v0, v2, 0x3

    .line 68
    aput-wide v3, v1, v0

    .line 69
    :goto_a
    iget-object v0, v6, Lj/u;->b:[J

    aput-wide v35, v0, v31

    :cond_10
    move-object/from16 v1, p0

    goto/16 :goto_e

    :cond_11
    move-wide/from16 v35, v4

    const/16 v0, 0x8

    add-int/lit8 v27, v27, 0x8

    add-int v28, v28, v27

    and-int v28, v28, v3

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v8, 0x3

    const/4 v9, 0x1

    goto/16 :goto_0

    :cond_12
    move-wide/from16 v35, v4

    move v0, v9

    .line 70
    invoke-static {v2, v0}, LY/h;->o(II)Z

    move-result v1

    if-eqz v1, :cond_10

    move-object/from16 v1, p0

    .line 71
    iget-object v2, v1, Landroidx/compose/ui/focus/b;->j:Lj/u;

    if-eqz v2, :cond_16

    move-wide/from16 v3, v35

    invoke-virtual {v2, v3, v4}, Lj/u;->a(J)Z

    move-result v2

    if-ne v2, v0, :cond_16

    .line 72
    iget-object v0, v1, Landroidx/compose/ui/focus/b;->j:Lj/u;

    if-eqz v0, :cond_17

    .line 73
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    mul-int v2, v2, v25

    shl-int/lit8 v5, v2, 0x10

    xor-int/2addr v2, v5

    and-int/lit8 v5, v2, 0x7f

    .line 74
    iget v6, v0, Lj/u;->c:I

    ushr-int/lit8 v2, v2, 0x7

    and-int/2addr v2, v6

    const/4 v7, 0x0

    .line 75
    :goto_b
    iget-object v8, v0, Lj/u;->a:[J

    shr-int/lit8 v9, v2, 0x3

    and-int/lit8 v10, v2, 0x7

    const/4 v11, 0x3

    shl-int/2addr v10, v11

    .line 76
    aget-wide v11, v8, v9

    ushr-long/2addr v11, v10

    const/4 v13, 0x1

    add-int/2addr v9, v13

    aget-wide v27, v8, v9

    rsub-int/lit8 v8, v10, 0x40

    shl-long v8, v27, v8

    int-to-long v14, v10

    neg-long v14, v14

    shr-long v14, v14, v24

    and-long/2addr v8, v14

    or-long/2addr v8, v11

    int-to-long v10, v5

    mul-long v10, v10, v22

    xor-long/2addr v10, v8

    sub-long v14, v10, v22

    not-long v10, v10

    and-long/2addr v10, v14

    and-long v10, v10, v20

    :goto_c
    cmp-long v12, v10, v18

    if-eqz v12, :cond_14

    .line 77
    invoke-static {v10, v11}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    move-result v12

    const/4 v14, 0x3

    shr-int/2addr v12, v14

    add-int/2addr v12, v2

    and-int/2addr v12, v6

    .line 78
    iget-object v15, v0, Lj/u;->b:[J

    aget-wide v27, v15, v12

    cmp-long v15, v27, v3

    if-nez v15, :cond_13

    goto :goto_d

    :cond_13
    sub-long v27, v10, v16

    and-long v10, v10, v27

    goto :goto_c

    :cond_14
    not-long v10, v8

    const/4 v12, 0x6

    shl-long/2addr v10, v12

    and-long/2addr v8, v10

    and-long v8, v8, v20

    cmp-long v8, v8, v18

    if-eqz v8, :cond_15

    const/4 v12, -0x1

    :goto_d
    if-ltz v12, :cond_17

    .line 79
    iget v2, v0, Lj/u;->d:I

    const/4 v3, 0x1

    sub-int/2addr v2, v3

    iput v2, v0, Lj/u;->d:I

    .line 80
    iget-object v2, v0, Lj/u;->a:[J

    iget v0, v0, Lj/u;->c:I

    shr-int/lit8 v3, v12, 0x3

    and-int/lit8 v4, v12, 0x7

    const/4 v5, 0x3

    shl-int/2addr v4, v5

    .line 81
    aget-wide v5, v2, v3

    const-wide/16 v8, 0xff

    shl-long v7, v8, v4

    not-long v7, v7

    and-long/2addr v5, v7

    const-wide/16 v10, 0xfe

    shl-long v7, v10, v4

    or-long v4, v5, v7

    aput-wide v4, v2, v3

    add-int/lit8 v12, v12, -0x7

    and-int v3, v12, v0

    and-int/lit8 v0, v0, 0x7

    add-int/2addr v3, v0

    const/4 v13, 0x3

    shr-int/lit8 v0, v3, 0x3

    .line 82
    aput-wide v4, v2, v0

    goto :goto_e

    :cond_15
    const-wide/16 v8, 0xff

    const-wide/16 v10, 0xfe

    const/4 v13, 0x3

    const/16 v14, 0x8

    add-int/2addr v7, v14

    add-int/2addr v2, v7

    and-int/2addr v2, v6

    move v15, v12

    goto/16 :goto_b

    :cond_16
    const/4 v0, 0x0

    return v0

    .line 83
    :cond_17
    :goto_e
    iget-object v0, v1, Landroidx/compose/ui/focus/b;->f:LX/t;

    invoke-static {v0}, LX/d;->g(LX/t;)LX/t;

    move-result-object v2

    const/4 v3, 0x0

    const/16 v4, 0x10

    .line 84
    const-string v5, "visitAncestors called on an unattached node"

    if-eqz v2, :cond_1d

    .line 85
    iget-object v6, v2, LS/p;->d:LS/p;

    .line 86
    iget-boolean v7, v6, LS/p;->p:Z

    if-eqz v7, :cond_1c

    .line 87
    iget v7, v6, LS/p;->g:I

    and-int/lit16 v7, v7, 0x2400

    if-eqz v7, :cond_1a

    .line 88
    iget-object v6, v6, LS/p;->i:LS/p;

    move-object v7, v3

    :goto_f
    if-eqz v6, :cond_1b

    .line 89
    iget v8, v6, LS/p;->f:I

    and-int/lit16 v9, v8, 0x2400

    if-eqz v9, :cond_19

    and-int/lit16 v8, v8, 0x400

    if-eqz v8, :cond_18

    goto :goto_10

    :cond_18
    move-object v7, v6

    .line 90
    :cond_19
    iget-object v6, v6, LS/p;->i:LS/p;

    goto :goto_f

    :cond_1a
    move-object v7, v3

    :cond_1b
    :goto_10
    if-nez v7, :cond_39

    goto :goto_11

    .line 91
    :cond_1c
    const-string v0, "visitLocalDescendants called on an unattached node"

    .line 92
    invoke-static {v0}, LY/h;->I(Ljava/lang/String;)V

    throw v3

    :cond_1d
    :goto_11
    if-eqz v2, :cond_2b

    .line 93
    iget-object v6, v2, LS/p;->d:LS/p;

    .line 94
    iget-boolean v7, v6, LS/p;->p:Z

    if-eqz v7, :cond_2a

    .line 95
    invoke-static {v2}, Lq0/f;->t(Lq0/l;)Lq0/D;

    move-result-object v2

    :goto_12
    if-eqz v2, :cond_29

    .line 96
    iget-object v7, v2, Lq0/D;->y:LG/t;

    iget-object v7, v7, LG/t;->f:Ljava/lang/Object;

    check-cast v7, LS/p;

    .line 97
    iget v7, v7, LS/p;->g:I

    and-int/lit16 v7, v7, 0x2000

    if-eqz v7, :cond_27

    :goto_13
    if-eqz v6, :cond_27

    .line 98
    iget v7, v6, LS/p;->f:I

    and-int/lit16 v7, v7, 0x2000

    if-eqz v7, :cond_26

    move-object v8, v3

    move-object v7, v6

    :goto_14
    if-eqz v7, :cond_26

    .line 99
    instance-of v9, v7, Li0/d;

    if-eqz v9, :cond_1e

    goto/16 :goto_17

    .line 100
    :cond_1e
    iget v9, v7, LS/p;->f:I

    and-int/lit16 v9, v9, 0x2000

    if-eqz v9, :cond_25

    .line 101
    instance-of v9, v7, Lq0/m;

    if-eqz v9, :cond_25

    .line 102
    move-object v9, v7

    check-cast v9, Lq0/m;

    .line 103
    iget-object v9, v9, Lq0/m;->r:LS/p;

    move-object v10, v9

    move-object v9, v8

    move-object v8, v7

    const/4 v7, 0x0

    :goto_15
    if-eqz v10, :cond_23

    .line 104
    iget v11, v10, LS/p;->f:I

    and-int/lit16 v11, v11, 0x2000

    if-eqz v11, :cond_22

    add-int/lit8 v7, v7, 0x1

    const/4 v11, 0x1

    if-ne v7, v11, :cond_1f

    move-object v8, v10

    goto :goto_16

    :cond_1f
    if-nez v9, :cond_20

    .line 105
    new-instance v9, LI/d;

    new-array v11, v4, [LS/p;

    invoke-direct {v9, v11}, LI/d;-><init>([Ljava/lang/Object;)V

    :cond_20
    if-eqz v8, :cond_21

    .line 106
    invoke-virtual {v9, v8}, LI/d;->b(Ljava/lang/Object;)V

    move-object v8, v3

    .line 107
    :cond_21
    invoke-virtual {v9, v10}, LI/d;->b(Ljava/lang/Object;)V

    .line 108
    :cond_22
    :goto_16
    iget-object v10, v10, LS/p;->i:LS/p;

    goto :goto_15

    :cond_23
    const/4 v10, 0x1

    if-ne v7, v10, :cond_24

    move-object v7, v8

    move-object v8, v9

    goto :goto_14

    :cond_24
    move-object v8, v9

    .line 109
    :cond_25
    invoke-static {v8}, Lq0/f;->f(LI/d;)LS/p;

    move-result-object v7

    goto :goto_14

    .line 110
    :cond_26
    iget-object v6, v6, LS/p;->h:LS/p;

    goto :goto_13

    .line 111
    :cond_27
    invoke-virtual {v2}, Lq0/D;->s()Lq0/D;

    move-result-object v2

    if-eqz v2, :cond_28

    .line 112
    iget-object v6, v2, Lq0/D;->y:LG/t;

    if-eqz v6, :cond_28

    iget-object v6, v6, LG/t;->e:Ljava/lang/Object;

    check-cast v6, Lq0/n0;

    goto :goto_12

    :cond_28
    move-object v6, v3

    goto :goto_12

    :cond_29
    move-object v7, v3

    .line 113
    :goto_17
    check-cast v7, Li0/d;

    if-eqz v7, :cond_2b

    check-cast v7, LS/p;

    .line 114
    iget-object v7, v7, LS/p;->d:LS/p;

    goto/16 :goto_1e

    .line 115
    :cond_2a
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 116
    :cond_2b
    iget-object v2, v0, LS/p;->d:LS/p;

    .line 117
    iget-boolean v6, v2, LS/p;->p:Z

    if-eqz v6, :cond_60

    .line 118
    iget-object v2, v2, LS/p;->h:LS/p;

    .line 119
    invoke-static {v0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    move-result-object v0

    :goto_18
    if-eqz v0, :cond_37

    .line 120
    iget-object v6, v0, Lq0/D;->y:LG/t;

    iget-object v6, v6, LG/t;->f:Ljava/lang/Object;

    check-cast v6, LS/p;

    .line 121
    iget v6, v6, LS/p;->g:I

    and-int/lit16 v6, v6, 0x2000

    if-eqz v6, :cond_35

    :goto_19
    if-eqz v2, :cond_35

    .line 122
    iget v6, v2, LS/p;->f:I

    and-int/lit16 v6, v6, 0x2000

    if-eqz v6, :cond_34

    move-object v6, v2

    move-object v7, v3

    :goto_1a
    if-eqz v6, :cond_34

    .line 123
    instance-of v8, v6, Li0/d;

    if-eqz v8, :cond_2c

    goto/16 :goto_1d

    .line 124
    :cond_2c
    iget v8, v6, LS/p;->f:I

    and-int/lit16 v8, v8, 0x2000

    if-eqz v8, :cond_33

    .line 125
    instance-of v8, v6, Lq0/m;

    if-eqz v8, :cond_33

    .line 126
    move-object v8, v6

    check-cast v8, Lq0/m;

    .line 127
    iget-object v8, v8, Lq0/m;->r:LS/p;

    move-object v9, v8

    move-object v8, v7

    move-object v7, v6

    const/4 v6, 0x0

    :goto_1b
    if-eqz v9, :cond_31

    .line 128
    iget v10, v9, LS/p;->f:I

    and-int/lit16 v10, v10, 0x2000

    if-eqz v10, :cond_30

    add-int/lit8 v6, v6, 0x1

    const/4 v10, 0x1

    if-ne v6, v10, :cond_2d

    move-object v7, v9

    goto :goto_1c

    :cond_2d
    if-nez v8, :cond_2e

    .line 129
    new-instance v8, LI/d;

    new-array v10, v4, [LS/p;

    invoke-direct {v8, v10}, LI/d;-><init>([Ljava/lang/Object;)V

    :cond_2e
    if-eqz v7, :cond_2f

    .line 130
    invoke-virtual {v8, v7}, LI/d;->b(Ljava/lang/Object;)V

    move-object v7, v3

    .line 131
    :cond_2f
    invoke-virtual {v8, v9}, LI/d;->b(Ljava/lang/Object;)V

    .line 132
    :cond_30
    :goto_1c
    iget-object v9, v9, LS/p;->i:LS/p;

    goto :goto_1b

    :cond_31
    const/4 v9, 0x1

    if-ne v6, v9, :cond_32

    move-object v6, v7

    move-object v7, v8

    goto :goto_1a

    :cond_32
    move-object v7, v8

    .line 133
    :cond_33
    invoke-static {v7}, Lq0/f;->f(LI/d;)LS/p;

    move-result-object v6

    goto :goto_1a

    .line 134
    :cond_34
    iget-object v2, v2, LS/p;->h:LS/p;

    goto :goto_19

    .line 135
    :cond_35
    invoke-virtual {v0}, Lq0/D;->s()Lq0/D;

    move-result-object v0

    if-eqz v0, :cond_36

    .line 136
    iget-object v2, v0, Lq0/D;->y:LG/t;

    if-eqz v2, :cond_36

    iget-object v2, v2, LG/t;->e:Ljava/lang/Object;

    check-cast v2, Lq0/n0;

    goto :goto_18

    :cond_36
    move-object v2, v3

    goto :goto_18

    :cond_37
    move-object v6, v3

    .line 137
    :goto_1d
    check-cast v6, Li0/d;

    if-eqz v6, :cond_38

    check-cast v6, LS/p;

    .line 138
    iget-object v7, v6, LS/p;->d:LS/p;

    goto :goto_1e

    :cond_38
    move-object v7, v3

    :cond_39
    :goto_1e
    if-eqz v7, :cond_5e

    .line 139
    iget-object v0, v7, LS/p;->d:LS/p;

    .line 140
    iget-boolean v2, v0, LS/p;->p:Z

    if-eqz v2, :cond_5f

    .line 141
    iget-object v0, v0, LS/p;->h:LS/p;

    .line 142
    invoke-static {v7}, Lq0/f;->t(Lq0/l;)Lq0/D;

    move-result-object v2

    move-object v5, v3

    :goto_1f
    if-eqz v2, :cond_46

    .line 143
    iget-object v6, v2, Lq0/D;->y:LG/t;

    iget-object v6, v6, LG/t;->f:Ljava/lang/Object;

    check-cast v6, LS/p;

    .line 144
    iget v6, v6, LS/p;->g:I

    and-int/lit16 v6, v6, 0x2000

    if-eqz v6, :cond_44

    :goto_20
    if-eqz v0, :cond_44

    .line 145
    iget v6, v0, LS/p;->f:I

    and-int/lit16 v6, v6, 0x2000

    if-eqz v6, :cond_43

    move-object v6, v0

    move-object v8, v3

    :goto_21
    if-eqz v6, :cond_43

    .line 146
    instance-of v9, v6, Li0/d;

    if-eqz v9, :cond_3b

    if-nez v5, :cond_3a

    .line 147
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 148
    :cond_3a
    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_24

    .line 149
    :cond_3b
    iget v9, v6, LS/p;->f:I

    and-int/lit16 v9, v9, 0x2000

    if-eqz v9, :cond_42

    .line 150
    instance-of v9, v6, Lq0/m;

    if-eqz v9, :cond_42

    .line 151
    move-object v9, v6

    check-cast v9, Lq0/m;

    .line 152
    iget-object v9, v9, Lq0/m;->r:LS/p;

    move-object v10, v9

    move-object v9, v8

    move-object v8, v6

    const/4 v6, 0x0

    :goto_22
    if-eqz v10, :cond_40

    .line 153
    iget v11, v10, LS/p;->f:I

    and-int/lit16 v11, v11, 0x2000

    if-eqz v11, :cond_3f

    add-int/lit8 v6, v6, 0x1

    const/4 v11, 0x1

    if-ne v6, v11, :cond_3c

    move-object v8, v10

    goto :goto_23

    :cond_3c
    if-nez v9, :cond_3d

    .line 154
    new-instance v9, LI/d;

    new-array v11, v4, [LS/p;

    invoke-direct {v9, v11}, LI/d;-><init>([Ljava/lang/Object;)V

    :cond_3d
    if-eqz v8, :cond_3e

    .line 155
    invoke-virtual {v9, v8}, LI/d;->b(Ljava/lang/Object;)V

    move-object v8, v3

    .line 156
    :cond_3e
    invoke-virtual {v9, v10}, LI/d;->b(Ljava/lang/Object;)V

    .line 157
    :cond_3f
    :goto_23
    iget-object v10, v10, LS/p;->i:LS/p;

    goto :goto_22

    :cond_40
    const/4 v10, 0x1

    if-ne v6, v10, :cond_41

    move-object v6, v8

    move-object v8, v9

    goto :goto_21

    :cond_41
    move-object v8, v9

    .line 158
    :cond_42
    :goto_24
    invoke-static {v8}, Lq0/f;->f(LI/d;)LS/p;

    move-result-object v6

    goto :goto_21

    .line 159
    :cond_43
    iget-object v0, v0, LS/p;->h:LS/p;

    goto :goto_20

    .line 160
    :cond_44
    invoke-virtual {v2}, Lq0/D;->s()Lq0/D;

    move-result-object v2

    if-eqz v2, :cond_45

    .line 161
    iget-object v0, v2, Lq0/D;->y:LG/t;

    if-eqz v0, :cond_45

    iget-object v0, v0, LG/t;->e:Ljava/lang/Object;

    check-cast v0, Lq0/n0;

    goto :goto_1f

    :cond_45
    move-object v0, v3

    goto :goto_1f

    :cond_46
    if-eqz v5, :cond_49

    .line 162
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v0

    const/4 v2, -0x1

    add-int/2addr v0, v2

    if-ltz v0, :cond_49

    :goto_25
    add-int/lit8 v2, v0, -0x1

    .line 163
    invoke-interface {v5, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    .line 164
    check-cast v0, Li0/d;

    move-object/from16 v6, p1

    .line 165
    invoke-interface {v0, v6}, Li0/d;->n(Landroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_47

    const/4 v0, 0x1

    return v0

    :cond_47
    if-gez v2, :cond_48

    goto :goto_26

    :cond_48
    move v0, v2

    goto :goto_25

    :cond_49
    move-object/from16 v6, p1

    .line 166
    :goto_26
    iget-object v0, v7, LS/p;->d:LS/p;

    move-object v2, v3

    :goto_27
    if-eqz v0, :cond_52

    .line 167
    instance-of v8, v0, Li0/d;

    if-eqz v8, :cond_4a

    .line 168
    check-cast v0, Li0/d;

    .line 169
    invoke-interface {v0, v6}, Li0/d;->n(Landroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_51

    const/4 v0, 0x1

    return v0

    .line 170
    :cond_4a
    iget v8, v0, LS/p;->f:I

    and-int/lit16 v8, v8, 0x2000

    if-eqz v8, :cond_51

    .line 171
    instance-of v8, v0, Lq0/m;

    if-eqz v8, :cond_51

    .line 172
    move-object v8, v0

    check-cast v8, Lq0/m;

    .line 173
    iget-object v8, v8, Lq0/m;->r:LS/p;

    move-object v9, v8

    move-object v8, v2

    const/4 v2, 0x0

    :goto_28
    if-eqz v9, :cond_4f

    .line 174
    iget v10, v9, LS/p;->f:I

    and-int/lit16 v10, v10, 0x2000

    if-eqz v10, :cond_4e

    add-int/lit8 v2, v2, 0x1

    const/4 v10, 0x1

    if-ne v2, v10, :cond_4b

    move-object v0, v9

    goto :goto_29

    :cond_4b
    if-nez v8, :cond_4c

    .line 175
    new-instance v8, LI/d;

    new-array v10, v4, [LS/p;

    invoke-direct {v8, v10}, LI/d;-><init>([Ljava/lang/Object;)V

    :cond_4c
    if-eqz v0, :cond_4d

    .line 176
    invoke-virtual {v8, v0}, LI/d;->b(Ljava/lang/Object;)V

    move-object v0, v3

    .line 177
    :cond_4d
    invoke-virtual {v8, v9}, LI/d;->b(Ljava/lang/Object;)V

    .line 178
    :cond_4e
    :goto_29
    iget-object v9, v9, LS/p;->i:LS/p;

    goto :goto_28

    :cond_4f
    const/4 v9, 0x1

    if-ne v2, v9, :cond_50

    move-object v2, v8

    goto :goto_27

    :cond_50
    move-object v2, v8

    .line 179
    :cond_51
    invoke-static {v2}, Lq0/f;->f(LI/d;)LS/p;

    move-result-object v0

    goto :goto_27

    .line 180
    :cond_52
    invoke-interface/range {p2 .. p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_53

    const/4 v0, 0x1

    return v0

    :cond_53
    const/4 v0, 0x1

    .line 181
    iget-object v2, v7, LS/p;->d:LS/p;

    move-object v7, v3

    :goto_2a
    if-eqz v2, :cond_5c

    .line 182
    instance-of v8, v2, Li0/d;

    if-eqz v8, :cond_54

    .line 183
    check-cast v2, Li0/d;

    .line 184
    invoke-interface {v2, v6}, Li0/d;->r(Landroid/view/KeyEvent;)Z

    move-result v2

    if-eqz v2, :cond_5b

    return v0

    .line 185
    :cond_54
    iget v0, v2, LS/p;->f:I

    and-int/lit16 v0, v0, 0x2000

    if-eqz v0, :cond_5b

    .line 186
    instance-of v0, v2, Lq0/m;

    if-eqz v0, :cond_5b

    .line 187
    move-object v0, v2

    check-cast v0, Lq0/m;

    .line 188
    iget-object v0, v0, Lq0/m;->r:LS/p;

    move-object v8, v7

    move-object v7, v2

    const/4 v2, 0x0

    :goto_2b
    if-eqz v0, :cond_59

    .line 189
    iget v9, v0, LS/p;->f:I

    and-int/lit16 v9, v9, 0x2000

    if-eqz v9, :cond_58

    add-int/lit8 v2, v2, 0x1

    const/4 v9, 0x1

    if-ne v2, v9, :cond_55

    move-object v7, v0

    goto :goto_2c

    :cond_55
    if-nez v8, :cond_56

    .line 190
    new-instance v8, LI/d;

    new-array v9, v4, [LS/p;

    invoke-direct {v8, v9}, LI/d;-><init>([Ljava/lang/Object;)V

    :cond_56
    if-eqz v7, :cond_57

    .line 191
    invoke-virtual {v8, v7}, LI/d;->b(Ljava/lang/Object;)V

    move-object v7, v3

    .line 192
    :cond_57
    invoke-virtual {v8, v0}, LI/d;->b(Ljava/lang/Object;)V

    .line 193
    :cond_58
    :goto_2c
    iget-object v0, v0, LS/p;->i:LS/p;

    goto :goto_2b

    :cond_59
    const/4 v0, 0x1

    if-ne v2, v0, :cond_5a

    move-object v2, v7

    move-object v7, v8

    goto :goto_2a

    :cond_5a
    move-object v7, v8

    .line 194
    :cond_5b
    invoke-static {v7}, Lq0/f;->f(LI/d;)LS/p;

    move-result-object v2

    const/4 v0, 0x1

    goto :goto_2a

    :cond_5c
    if-eqz v5, :cond_5e

    .line 195
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v0

    const/4 v2, 0x0

    :goto_2d
    if-ge v2, v0, :cond_5e

    .line 196
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    .line 197
    check-cast v3, Li0/d;

    .line 198
    invoke-interface {v3, v6}, Li0/d;->r(Landroid/view/KeyEvent;)Z

    move-result v3

    if-eqz v3, :cond_5d

    const/4 v3, 0x1

    return v3

    :cond_5d
    const/4 v3, 0x1

    add-int/lit8 v2, v2, 0x1

    goto :goto_2d

    :cond_5e
    const/4 v0, 0x0

    goto :goto_2e

    .line 199
    :cond_5f
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_2e
    return v0

    .line 200
    :cond_60
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final c(ILY/e;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    iget-object v4, v0, Landroidx/compose/ui/focus/b;->f:LX/t;

    .line 10
    .line 11
    invoke-static {v4}, LX/d;->g(LX/t;)LX/t;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    iget-object v6, v0, Landroidx/compose/ui/focus/b;->e:Lr0/r;

    .line 16
    .line 17
    const/16 v7, 0x8

    .line 18
    .line 19
    const/4 v8, 0x7

    .line 20
    const/4 v9, 0x4

    .line 21
    const/4 v10, 0x3

    .line 22
    const/4 v11, 0x6

    .line 23
    const/4 v12, 0x5

    .line 24
    const/4 v13, 0x2

    .line 25
    const/4 v14, 0x1

    .line 26
    if-eqz v5, :cond_10

    .line 27
    .line 28
    invoke-virtual {v6}, Lr0/r;->get()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v16

    .line 32
    check-cast v16, LL0/k;

    .line 33
    .line 34
    invoke-virtual {v5}, LX/t;->w0()LX/l;

    .line 35
    .line 36
    .line 37
    move-result-object v15

    .line 38
    invoke-static {v1, v14}, LX/b;->a(II)Z

    .line 39
    .line 40
    .line 41
    move-result v17

    .line 42
    if-eqz v17, :cond_0

    .line 43
    .line 44
    iget-object v15, v15, LX/l;->b:LX/p;

    .line 45
    .line 46
    goto/16 :goto_2

    .line 47
    .line 48
    :cond_0
    invoke-static {v1, v13}, LX/b;->a(II)Z

    .line 49
    .line 50
    .line 51
    move-result v17

    .line 52
    if-eqz v17, :cond_1

    .line 53
    .line 54
    iget-object v15, v15, LX/l;->c:LX/p;

    .line 55
    .line 56
    goto/16 :goto_2

    .line 57
    .line 58
    :cond_1
    invoke-static {v1, v12}, LX/b;->a(II)Z

    .line 59
    .line 60
    .line 61
    move-result v17

    .line 62
    if-eqz v17, :cond_2

    .line 63
    .line 64
    iget-object v15, v15, LX/l;->d:LX/p;

    .line 65
    .line 66
    goto/16 :goto_2

    .line 67
    .line 68
    :cond_2
    invoke-static {v1, v11}, LX/b;->a(II)Z

    .line 69
    .line 70
    .line 71
    move-result v17

    .line 72
    if-eqz v17, :cond_3

    .line 73
    .line 74
    iget-object v15, v15, LX/l;->e:LX/p;

    .line 75
    .line 76
    goto/16 :goto_2

    .line 77
    .line 78
    :cond_3
    invoke-static {v1, v10}, LX/b;->a(II)Z

    .line 79
    .line 80
    .line 81
    move-result v17

    .line 82
    if-eqz v17, :cond_8

    .line 83
    .line 84
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Enum;->ordinal()I

    .line 85
    .line 86
    .line 87
    move-result v11

    .line 88
    if-eqz v11, :cond_5

    .line 89
    .line 90
    if-ne v11, v14, :cond_4

    .line 91
    .line 92
    iget-object v11, v15, LX/l;->i:LX/p;

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_4
    new-instance v1, LM1/o;

    .line 96
    .line 97
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 98
    .line 99
    .line 100
    throw v1

    .line 101
    :cond_5
    iget-object v11, v15, LX/l;->h:LX/p;

    .line 102
    .line 103
    :goto_0
    sget-object v12, LX/p;->b:LX/p;

    .line 104
    .line 105
    if-ne v11, v12, :cond_6

    .line 106
    .line 107
    const/4 v11, 0x0

    .line 108
    :cond_6
    if-nez v11, :cond_7

    .line 109
    .line 110
    iget-object v15, v15, LX/l;->f:LX/p;

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_7
    move-object v15, v11

    .line 114
    goto :goto_2

    .line 115
    :cond_8
    invoke-static {v1, v9}, LX/b;->a(II)Z

    .line 116
    .line 117
    .line 118
    move-result v11

    .line 119
    if-eqz v11, :cond_c

    .line 120
    .line 121
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Enum;->ordinal()I

    .line 122
    .line 123
    .line 124
    move-result v11

    .line 125
    if-eqz v11, :cond_a

    .line 126
    .line 127
    if-ne v11, v14, :cond_9

    .line 128
    .line 129
    iget-object v11, v15, LX/l;->h:LX/p;

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_9
    new-instance v1, LM1/o;

    .line 133
    .line 134
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 135
    .line 136
    .line 137
    throw v1

    .line 138
    :cond_a
    iget-object v11, v15, LX/l;->i:LX/p;

    .line 139
    .line 140
    :goto_1
    sget-object v12, LX/p;->b:LX/p;

    .line 141
    .line 142
    if-ne v11, v12, :cond_b

    .line 143
    .line 144
    const/4 v11, 0x0

    .line 145
    :cond_b
    if-nez v11, :cond_7

    .line 146
    .line 147
    iget-object v15, v15, LX/l;->g:LX/p;

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_c
    invoke-static {v1, v8}, LX/b;->a(II)Z

    .line 151
    .line 152
    .line 153
    move-result v11

    .line 154
    if-eqz v11, :cond_d

    .line 155
    .line 156
    iget-object v11, v15, LX/l;->j:LX/i;

    .line 157
    .line 158
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    .line 160
    .line 161
    sget-object v15, LX/p;->b:LX/p;

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_d
    invoke-static {v1, v7}, LX/b;->a(II)Z

    .line 165
    .line 166
    .line 167
    move-result v11

    .line 168
    if-eqz v11, :cond_f

    .line 169
    .line 170
    iget-object v11, v15, LX/l;->k:LX/i;

    .line 171
    .line 172
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 173
    .line 174
    .line 175
    sget-object v15, LX/p;->b:LX/p;

    .line 176
    .line 177
    :goto_2
    sget-object v11, LX/p;->c:LX/p;

    .line 178
    .line 179
    invoke-static {v15, v11}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v11

    .line 183
    if-eqz v11, :cond_e

    .line 184
    .line 185
    const/4 v11, 0x0

    .line 186
    return-object v11

    .line 187
    :cond_e
    const/4 v11, 0x0

    .line 188
    sget-object v12, LX/p;->b:LX/p;

    .line 189
    .line 190
    invoke-static {v15, v12}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v12

    .line 194
    if-nez v12, :cond_11

    .line 195
    .line 196
    invoke-virtual {v15, v3}, LX/p;->a(Lkotlin/jvm/functions/Function1;)Z

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    return-object v1

    .line 205
    :cond_f
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 206
    .line 207
    const-string v2, "invalid FocusDirection"

    .line 208
    .line 209
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    throw v1

    .line 213
    :cond_10
    const/4 v11, 0x0

    .line 214
    move-object v5, v11

    .line 215
    :cond_11
    invoke-virtual {v6}, Lr0/r;->get()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v6

    .line 219
    check-cast v6, LL0/k;

    .line 220
    .line 221
    new-instance v12, LP/h;

    .line 222
    .line 223
    invoke-direct {v12, v5, v0, v3}, LP/h;-><init>(LX/t;Landroidx/compose/ui/focus/b;Lkotlin/jvm/functions/Function1;)V

    .line 224
    .line 225
    .line 226
    invoke-static {v1, v14}, LX/b;->a(II)Z

    .line 227
    .line 228
    .line 229
    move-result v3

    .line 230
    if-eqz v3, :cond_12

    .line 231
    .line 232
    move v3, v14

    .line 233
    goto :goto_3

    .line 234
    :cond_12
    invoke-static {v1, v13}, LX/b;->a(II)Z

    .line 235
    .line 236
    .line 237
    move-result v3

    .line 238
    :goto_3
    if-eqz v3, :cond_15

    .line 239
    .line 240
    invoke-static {v1, v14}, LX/b;->a(II)Z

    .line 241
    .line 242
    .line 243
    move-result v2

    .line 244
    if-eqz v2, :cond_13

    .line 245
    .line 246
    invoke-static {v4, v12}, LX/d;->k(LX/t;LP/h;)Z

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    goto :goto_4

    .line 251
    :cond_13
    invoke-static {v1, v13}, LX/b;->a(II)Z

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    if-eqz v1, :cond_14

    .line 256
    .line 257
    invoke-static {v4, v12}, LX/d;->a(LX/t;LP/h;)Z

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    :goto_4
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 262
    .line 263
    .line 264
    move-result-object v15

    .line 265
    goto/16 :goto_10

    .line 266
    .line 267
    :cond_14
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 268
    .line 269
    const-string v2, "This function should only be used for 1-D focus search"

    .line 270
    .line 271
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    throw v1

    .line 275
    :cond_15
    invoke-static {v1, v10}, LX/b;->a(II)Z

    .line 276
    .line 277
    .line 278
    move-result v3

    .line 279
    if-eqz v3, :cond_16

    .line 280
    .line 281
    move v3, v14

    .line 282
    goto :goto_5

    .line 283
    :cond_16
    invoke-static {v1, v9}, LX/b;->a(II)Z

    .line 284
    .line 285
    .line 286
    move-result v3

    .line 287
    :goto_5
    if-eqz v3, :cond_17

    .line 288
    .line 289
    move v3, v14

    .line 290
    goto :goto_6

    .line 291
    :cond_17
    const/4 v3, 0x5

    .line 292
    invoke-static {v1, v3}, LX/b;->a(II)Z

    .line 293
    .line 294
    .line 295
    move-result v3

    .line 296
    :goto_6
    if-eqz v3, :cond_18

    .line 297
    .line 298
    move v3, v14

    .line 299
    goto :goto_7

    .line 300
    :cond_18
    const/4 v3, 0x6

    .line 301
    invoke-static {v1, v3}, LX/b;->a(II)Z

    .line 302
    .line 303
    .line 304
    move-result v3

    .line 305
    :goto_7
    if-eqz v3, :cond_19

    .line 306
    .line 307
    invoke-static {v1, v12, v4, v2}, LX/d;->L(ILP/h;LX/t;LY/e;)Ljava/lang/Boolean;

    .line 308
    .line 309
    .line 310
    move-result-object v15

    .line 311
    goto/16 :goto_10

    .line 312
    .line 313
    :cond_19
    invoke-static {v1, v8}, LX/b;->a(II)Z

    .line 314
    .line 315
    .line 316
    move-result v3

    .line 317
    if-eqz v3, :cond_1d

    .line 318
    .line 319
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 320
    .line 321
    .line 322
    move-result v1

    .line 323
    if-eqz v1, :cond_1b

    .line 324
    .line 325
    if-ne v1, v14, :cond_1a

    .line 326
    .line 327
    move v9, v10

    .line 328
    goto :goto_8

    .line 329
    :cond_1a
    new-instance v1, LM1/o;

    .line 330
    .line 331
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 332
    .line 333
    .line 334
    throw v1

    .line 335
    :cond_1b
    :goto_8
    invoke-static {v4}, LX/d;->g(LX/t;)LX/t;

    .line 336
    .line 337
    .line 338
    move-result-object v1

    .line 339
    if-eqz v1, :cond_1c

    .line 340
    .line 341
    invoke-static {v9, v12, v1, v2}, LX/d;->L(ILP/h;LX/t;LY/e;)Ljava/lang/Boolean;

    .line 342
    .line 343
    .line 344
    move-result-object v15

    .line 345
    goto/16 :goto_10

    .line 346
    .line 347
    :cond_1c
    move-object v15, v11

    .line 348
    goto/16 :goto_10

    .line 349
    .line 350
    :cond_1d
    invoke-static {v1, v7}, LX/b;->a(II)Z

    .line 351
    .line 352
    .line 353
    move-result v2

    .line 354
    if-eqz v2, :cond_2c

    .line 355
    .line 356
    invoke-static {v4}, LX/d;->g(LX/t;)LX/t;

    .line 357
    .line 358
    .line 359
    move-result-object v1

    .line 360
    const/4 v2, 0x0

    .line 361
    if-eqz v1, :cond_29

    .line 362
    .line 363
    iget-object v3, v1, LS/p;->d:LS/p;

    .line 364
    .line 365
    iget-boolean v5, v3, LS/p;->p:Z

    .line 366
    .line 367
    if-eqz v5, :cond_28

    .line 368
    .line 369
    iget-object v3, v3, LS/p;->h:LS/p;

    .line 370
    .line 371
    invoke-static {v1}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    :goto_9
    if-eqz v1, :cond_29

    .line 376
    .line 377
    iget-object v5, v1, Lq0/D;->y:LG/t;

    .line 378
    .line 379
    iget-object v5, v5, LG/t;->f:Ljava/lang/Object;

    .line 380
    .line 381
    check-cast v5, LS/p;

    .line 382
    .line 383
    iget v5, v5, LS/p;->g:I

    .line 384
    .line 385
    and-int/lit16 v5, v5, 0x400

    .line 386
    .line 387
    if-eqz v5, :cond_26

    .line 388
    .line 389
    :goto_a
    if-eqz v3, :cond_26

    .line 390
    .line 391
    iget v5, v3, LS/p;->f:I

    .line 392
    .line 393
    and-int/lit16 v5, v5, 0x400

    .line 394
    .line 395
    if-eqz v5, :cond_25

    .line 396
    .line 397
    move-object v5, v3

    .line 398
    move-object v6, v11

    .line 399
    :goto_b
    if-eqz v5, :cond_25

    .line 400
    .line 401
    instance-of v7, v5, LX/t;

    .line 402
    .line 403
    if-eqz v7, :cond_1e

    .line 404
    .line 405
    check-cast v5, LX/t;

    .line 406
    .line 407
    invoke-virtual {v5}, LX/t;->w0()LX/l;

    .line 408
    .line 409
    .line 410
    move-result-object v7

    .line 411
    iget-boolean v7, v7, LX/l;->a:Z

    .line 412
    .line 413
    if-eqz v7, :cond_24

    .line 414
    .line 415
    move-object v15, v5

    .line 416
    goto :goto_e

    .line 417
    :cond_1e
    iget v7, v5, LS/p;->f:I

    .line 418
    .line 419
    and-int/lit16 v7, v7, 0x400

    .line 420
    .line 421
    if-eqz v7, :cond_24

    .line 422
    .line 423
    instance-of v7, v5, Lq0/m;

    .line 424
    .line 425
    if-eqz v7, :cond_24

    .line 426
    .line 427
    move-object v7, v5

    .line 428
    check-cast v7, Lq0/m;

    .line 429
    .line 430
    iget-object v7, v7, Lq0/m;->r:LS/p;

    .line 431
    .line 432
    move v8, v2

    .line 433
    :goto_c
    if-eqz v7, :cond_23

    .line 434
    .line 435
    iget v9, v7, LS/p;->f:I

    .line 436
    .line 437
    and-int/lit16 v9, v9, 0x400

    .line 438
    .line 439
    if-eqz v9, :cond_22

    .line 440
    .line 441
    add-int/lit8 v8, v8, 0x1

    .line 442
    .line 443
    if-ne v8, v14, :cond_1f

    .line 444
    .line 445
    move-object v5, v7

    .line 446
    goto :goto_d

    .line 447
    :cond_1f
    if-nez v6, :cond_20

    .line 448
    .line 449
    new-instance v6, LI/d;

    .line 450
    .line 451
    const/16 v9, 0x10

    .line 452
    .line 453
    new-array v9, v9, [LS/p;

    .line 454
    .line 455
    invoke-direct {v6, v9}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 456
    .line 457
    .line 458
    :cond_20
    if-eqz v5, :cond_21

    .line 459
    .line 460
    invoke-virtual {v6, v5}, LI/d;->b(Ljava/lang/Object;)V

    .line 461
    .line 462
    .line 463
    move-object v5, v11

    .line 464
    :cond_21
    invoke-virtual {v6, v7}, LI/d;->b(Ljava/lang/Object;)V

    .line 465
    .line 466
    .line 467
    :cond_22
    :goto_d
    iget-object v7, v7, LS/p;->i:LS/p;

    .line 468
    .line 469
    goto :goto_c

    .line 470
    :cond_23
    if-ne v8, v14, :cond_24

    .line 471
    .line 472
    goto :goto_b

    .line 473
    :cond_24
    invoke-static {v6}, Lq0/f;->f(LI/d;)LS/p;

    .line 474
    .line 475
    .line 476
    move-result-object v5

    .line 477
    goto :goto_b

    .line 478
    :cond_25
    iget-object v3, v3, LS/p;->h:LS/p;

    .line 479
    .line 480
    goto :goto_a

    .line 481
    :cond_26
    invoke-virtual {v1}, Lq0/D;->s()Lq0/D;

    .line 482
    .line 483
    .line 484
    move-result-object v1

    .line 485
    if-eqz v1, :cond_27

    .line 486
    .line 487
    iget-object v3, v1, Lq0/D;->y:LG/t;

    .line 488
    .line 489
    if-eqz v3, :cond_27

    .line 490
    .line 491
    iget-object v3, v3, LG/t;->e:Ljava/lang/Object;

    .line 492
    .line 493
    check-cast v3, Lq0/n0;

    .line 494
    .line 495
    goto :goto_9

    .line 496
    :cond_27
    move-object v3, v11

    .line 497
    goto :goto_9

    .line 498
    :cond_28
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 499
    .line 500
    const-string v2, "visitAncestors called on an unattached node"

    .line 501
    .line 502
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 503
    .line 504
    .line 505
    throw v1

    .line 506
    :cond_29
    move-object v15, v11

    .line 507
    :goto_e
    if-eqz v15, :cond_2b

    .line 508
    .line 509
    invoke-virtual {v15, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 510
    .line 511
    .line 512
    move-result v1

    .line 513
    if-eqz v1, :cond_2a

    .line 514
    .line 515
    goto :goto_f

    .line 516
    :cond_2a
    invoke-virtual {v12, v15}, LP/h;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    move-result-object v1

    .line 520
    check-cast v1, Ljava/lang/Boolean;

    .line 521
    .line 522
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 523
    .line 524
    .line 525
    move-result v2

    .line 526
    :cond_2b
    :goto_f
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 527
    .line 528
    .line 529
    move-result-object v15

    .line 530
    :goto_10
    return-object v15

    .line 531
    :cond_2c
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 532
    .line 533
    new-instance v3, Ljava/lang/StringBuilder;

    .line 534
    .line 535
    const-string v4, "Focus search invoked with invalid FocusDirection "

    .line 536
    .line 537
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 538
    .line 539
    .line 540
    invoke-static/range {p1 .. p1}, LX/b;->b(I)Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v1

    .line 544
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 545
    .line 546
    .line 547
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v1

    .line 551
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object v1

    .line 555
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 556
    .line 557
    .line 558
    throw v2
.end method

.method public final d(I)Z
    .locals 5

    .line 1
    new-instance v0, LD1/t;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 7
    .line 8
    iput-object v1, v0, LD1/t;->d:Ljava/lang/Object;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/compose/ui/focus/b;->d:LX/e;

    .line 11
    .line 12
    invoke-virtual {v1}, LX/e;->invoke()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, LY/e;

    .line 17
    .line 18
    new-instance v2, LD/f0;

    .line 19
    .line 20
    const/4 v3, 0x2

    .line 21
    invoke-direct {v2, p1, v3, v0}, LD/f0;-><init>(IILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1, v1, v2}, Landroidx/compose/ui/focus/b;->c(ILY/e;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v2, 0x0

    .line 29
    if-eqz v1, :cond_6

    .line 30
    .line 31
    iget-object v3, v0, LD1/t;->d:Ljava/lang/Object;

    .line 32
    .line 33
    if-nez v3, :cond_0

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_0
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const/4 v4, 0x1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    iget-object v0, v0, LD1/t;->d:Ljava/lang/Object;

    .line 46
    .line 47
    invoke-static {v0, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    return v4

    .line 54
    :cond_1
    invoke-static {p1, v4}, LX/b;->a(II)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    move v0, v4

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    const/4 v0, 0x2

    .line 63
    invoke-static {p1, v0}, LX/b;->a(II)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    :goto_0
    if-eqz v0, :cond_5

    .line 68
    .line 69
    invoke-virtual {p0, p1, v2, v2}, Landroidx/compose/ui/focus/b;->a(IZZ)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    new-instance v0, LX/j;

    .line 76
    .line 77
    const/4 v1, 0x0

    .line 78
    invoke-direct {v0, p1, v1}, LX/j;-><init>(II)V

    .line 79
    .line 80
    .line 81
    const/4 v1, 0x0

    .line 82
    invoke-virtual {p0, p1, v1, v0}, Landroidx/compose/ui/focus/b;->c(ILY/e;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-eqz p1, :cond_3

    .line 87
    .line 88
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    move p1, v2

    .line 94
    :goto_1
    if-eqz p1, :cond_4

    .line 95
    .line 96
    move v2, v4

    .line 97
    :cond_4
    return v2

    .line 98
    :cond_5
    new-instance v0, LX/b;

    .line 99
    .line 100
    invoke-direct {v0, p1}, LX/b;-><init>(I)V

    .line 101
    .line 102
    .line 103
    iget-object p1, p0, Landroidx/compose/ui/focus/b;->b:Lr0/p;

    .line 104
    .line 105
    invoke-virtual {p1, v0}, Lr0/p;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    check-cast p1, Ljava/lang/Boolean;

    .line 110
    .line 111
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    return p1

    .line 116
    :cond_6
    :goto_2
    return v2
.end method
