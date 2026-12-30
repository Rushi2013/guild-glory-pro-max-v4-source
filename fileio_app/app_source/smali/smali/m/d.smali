.class public final Lm/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ly/s;

.field public final b:Ljava/lang/Object;

.field public final c:Lm/j;

.field public final d:LG/j0;

.field public final e:LG/j0;

.field public final f:Lm/O;

.field public final g:Lm/o;

.field public final h:Lm/o;

.field public final i:Lm/o;

.field public final j:Lm/o;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ly/s;Ljava/lang/Object;I)V
    .locals 2

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p4, :cond_0

    .line 5
    .line 6
    move-object p3, v0

    .line 7
    :cond_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p2, p0, Lm/d;->a:Ly/s;

    .line 11
    .line 12
    iput-object p3, p0, Lm/d;->b:Ljava/lang/Object;

    .line 13
    .line 14
    new-instance p4, Lm/j;

    .line 15
    .line 16
    const/16 v1, 0x3c

    .line 17
    .line 18
    invoke-direct {p4, p2, p1, v0, v1}, Lm/j;-><init>(Ly/s;Ljava/lang/Object;Lm/o;I)V

    .line 19
    .line 20
    .line 21
    iput-object p4, p0, Lm/d;->c:Lm/j;

    .line 22
    .line 23
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 24
    .line 25
    sget-object v0, LG/W;->i:LG/W;

    .line 26
    .line 27
    invoke-static {p2, v0}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    iput-object p2, p0, Lm/d;->d:LG/j0;

    .line 32
    .line 33
    invoke-static {p1, v0}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lm/d;->e:LG/j0;

    .line 38
    .line 39
    new-instance p1, Lm/O;

    .line 40
    .line 41
    invoke-direct {p1}, Lm/O;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lm/d;->f:Lm/O;

    .line 45
    .line 46
    new-instance p1, Lm/Q;

    .line 47
    .line 48
    invoke-direct {p1, p3}, Lm/Q;-><init>(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p4, Lm/j;->f:Lm/o;

    .line 52
    .line 53
    instance-of p2, p1, Lm/k;

    .line 54
    .line 55
    if-eqz p2, :cond_1

    .line 56
    .line 57
    sget-object p3, Lm/e;->e:Lm/k;

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    instance-of p3, p1, Lm/l;

    .line 61
    .line 62
    if-eqz p3, :cond_2

    .line 63
    .line 64
    sget-object p3, Lm/e;->f:Lm/l;

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    instance-of p3, p1, Lm/m;

    .line 68
    .line 69
    if-eqz p3, :cond_3

    .line 70
    .line 71
    sget-object p3, Lm/e;->g:Lm/m;

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    sget-object p3, Lm/e;->h:Lm/n;

    .line 75
    .line 76
    :goto_0
    iput-object p3, p0, Lm/d;->g:Lm/o;

    .line 77
    .line 78
    if-eqz p2, :cond_4

    .line 79
    .line 80
    sget-object p1, Lm/e;->a:Lm/k;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    instance-of p2, p1, Lm/l;

    .line 84
    .line 85
    if-eqz p2, :cond_5

    .line 86
    .line 87
    sget-object p1, Lm/e;->b:Lm/l;

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_5
    instance-of p1, p1, Lm/m;

    .line 91
    .line 92
    if-eqz p1, :cond_6

    .line 93
    .line 94
    sget-object p1, Lm/e;->c:Lm/m;

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_6
    sget-object p1, Lm/e;->d:Lm/n;

    .line 98
    .line 99
    :goto_1
    iput-object p1, p0, Lm/d;->h:Lm/o;

    .line 100
    .line 101
    iput-object p3, p0, Lm/d;->i:Lm/o;

    .line 102
    .line 103
    iput-object p1, p0, Lm/d;->j:Lm/o;

    .line 104
    .line 105
    return-void
.end method

.method public static final a(Lm/d;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, Lm/d;->g:Lm/o;

    .line 2
    .line 3
    iget-object v1, p0, Lm/d;->i:Lm/o;

    .line 4
    .line 5
    invoke-static {v1, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v2, p0, Lm/d;->j:Lm/o;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lm/d;->h:Lm/o;

    .line 14
    .line 15
    invoke-static {v2, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    iget-object p0, p0, Lm/d;->a:Ly/s;

    .line 23
    .line 24
    iget-object v0, p0, Ly/s;->e:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 27
    .line 28
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lm/o;

    .line 33
    .line 34
    invoke-virtual {v0}, Lm/o;->b()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    const/4 v4, 0x0

    .line 39
    move v5, v4

    .line 40
    :goto_0
    if-ge v4, v3, :cond_3

    .line 41
    .line 42
    invoke-virtual {v0, v4}, Lm/o;->a(I)F

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    invoke-virtual {v1, v4}, Lm/o;->a(I)F

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    cmpg-float v6, v6, v7

    .line 51
    .line 52
    if-ltz v6, :cond_1

    .line 53
    .line 54
    invoke-virtual {v0, v4}, Lm/o;->a(I)F

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    invoke-virtual {v2, v4}, Lm/o;->a(I)F

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    cmpl-float v6, v6, v7

    .line 63
    .line 64
    if-lez v6, :cond_2

    .line 65
    .line 66
    :cond_1
    invoke-virtual {v0, v4}, Lm/o;->a(I)F

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    invoke-virtual {v1, v4}, Lm/o;->a(I)F

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    invoke-virtual {v2, v4}, Lm/o;->a(I)F

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    invoke-static {v5, v6, v7}, La/a;->t(FFF)F

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    invoke-virtual {v0, v5, v4}, Lm/o;->e(FI)V

    .line 83
    .line 84
    .line 85
    const/4 v5, 0x1

    .line 86
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_3
    if-eqz v5, :cond_4

    .line 90
    .line 91
    iget-object p0, p0, Ly/s;->f:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast p0, Lkotlin/jvm/functions/Function1;

    .line 94
    .line 95
    invoke-interface {p0, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    :cond_4
    :goto_1
    return-object p1
.end method

.method public static final b(Lm/d;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lm/d;->c:Lm/j;

    .line 2
    .line 3
    iget-object v1, v0, Lm/j;->f:Lm/o;

    .line 4
    .line 5
    invoke-virtual {v1}, Lm/o;->d()V

    .line 6
    .line 7
    .line 8
    const-wide/high16 v1, -0x8000000000000000L

    .line 9
    .line 10
    iput-wide v1, v0, Lm/j;->g:J

    .line 11
    .line 12
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 13
    .line 14
    iget-object p0, p0, Lm/d;->d:LG/j0;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static c(Lm/d;Ljava/lang/Object;Lm/y;Lkotlin/jvm/functions/Function1;Lv1/d;I)Ljava/lang/Object;
    .locals 15

    .line 1
    move-object v8, p0

    .line 2
    iget-object v0, v8, Lm/d;->a:Ly/s;

    .line 3
    .line 4
    iget-object v0, v0, Ly/s;->f:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    iget-object v1, v8, Lm/d;->c:Lm/j;

    .line 9
    .line 10
    iget-object v1, v1, Lm/j;->f:Lm/o;

    .line 11
    .line 12
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    and-int/lit8 v0, p5, 0x8

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    move-object v6, v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object/from16 v6, p3

    .line 24
    .line 25
    :goto_0
    invoke-virtual {p0}, Lm/d;->d()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v12

    .line 29
    new-instance v3, Lm/Y;

    .line 30
    .line 31
    iget-object v11, v8, Lm/d;->a:Ly/s;

    .line 32
    .line 33
    iget-object v0, v11, Ly/s;->e:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 36
    .line 37
    invoke-interface {v0, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    move-object v14, v0

    .line 42
    check-cast v14, Lm/o;

    .line 43
    .line 44
    move-object v9, v3

    .line 45
    move-object/from16 v10, p2

    .line 46
    .line 47
    move-object/from16 v13, p1

    .line 48
    .line 49
    invoke-direct/range {v9 .. v14}, Lm/Y;-><init>(Lm/i;Ly/s;Ljava/lang/Object;Ljava/lang/Object;Lm/o;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, v8, Lm/d;->c:Lm/j;

    .line 53
    .line 54
    iget-wide v4, v0, Lm/j;->g:J

    .line 55
    .line 56
    new-instance v9, Lm/b;

    .line 57
    .line 58
    const/4 v7, 0x0

    .line 59
    move-object v0, v9

    .line 60
    move-object v1, p0

    .line 61
    invoke-direct/range {v0 .. v7}, Lm/b;-><init>(Lm/d;Ljava/lang/Object;Lm/Y;JLkotlin/jvm/functions/Function1;Lv1/d;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, v8, Lm/d;->f:Lm/O;

    .line 65
    .line 66
    move-object/from16 v1, p4

    .line 67
    .line 68
    invoke-static {v0, v9, v1}, Lm/O;->a(Lm/O;Lkotlin/jvm/functions/Function1;Lv1/d;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    return-object v0
.end method


# virtual methods
.method public final d()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lm/d;->c:Lm/j;

    .line 2
    .line 3
    iget-object v0, v0, Lm/j;->e:LG/j0;

    .line 4
    .line 5
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final e(Ljava/lang/Object;Lv1/d;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lm/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lm/c;-><init>(Lm/d;Ljava/lang/Object;Lv1/d;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lm/d;->f:Lm/O;

    .line 8
    .line 9
    invoke-static {p1, v0, p2}, Lm/O;->a(Lm/O;Lkotlin/jvm/functions/Function1;Lv1/d;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    sget-object p2, Lw1/a;->d:Lw1/a;

    .line 14
    .line 15
    if-ne p1, p2, :cond_0

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 19
    .line 20
    return-object p1
.end method
