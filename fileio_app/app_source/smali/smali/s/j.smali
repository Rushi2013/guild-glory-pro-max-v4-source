.class public final Ls/j;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ls/h;

.field public final b:Lt/u;

.field public final c:J

.field public final synthetic d:Lt/u;

.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:LS/c;

.field public final synthetic h:LS/h;

.field public final synthetic i:Z

.field public final synthetic j:I

.field public final synthetic k:I

.field public final synthetic l:J

.field public final synthetic m:Ls/u;


# direct methods
.method public constructor <init>(JLs/h;Lt/u;IILS/c;LS/h;ZIIJLs/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Ls/j;->d:Lt/u;

    .line 5
    .line 6
    iput p5, p0, Ls/j;->e:I

    .line 7
    .line 8
    iput p6, p0, Ls/j;->f:I

    .line 9
    .line 10
    iput-object p7, p0, Ls/j;->g:LS/c;

    .line 11
    .line 12
    iput-object p8, p0, Ls/j;->h:LS/h;

    .line 13
    .line 14
    iput-boolean p9, p0, Ls/j;->i:Z

    .line 15
    .line 16
    iput p10, p0, Ls/j;->j:I

    .line 17
    .line 18
    iput p11, p0, Ls/j;->k:I

    .line 19
    .line 20
    iput-wide p12, p0, Ls/j;->l:J

    .line 21
    .line 22
    iput-object p14, p0, Ls/j;->m:Ls/u;

    .line 23
    .line 24
    iput-object p3, p0, Ls/j;->a:Ls/h;

    .line 25
    .line 26
    iput-object p4, p0, Ls/j;->b:Lt/u;

    .line 27
    .line 28
    invoke-static {p1, p2}, LL0/a;->h(J)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    const p2, 0x7fffffff

    .line 33
    .line 34
    .line 35
    const/4 p3, 0x5

    .line 36
    invoke-static {p1, p2, p3}, LF1/a;->b(III)J

    .line 37
    .line 38
    .line 39
    move-result-wide p1

    .line 40
    iput-wide p1, p0, Ls/j;->c:J

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final a(JI)Ls/m;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v2, p3

    .line 4
    .line 5
    iget-object v1, v0, Ls/j;->a:Ls/h;

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Ls/h;->d(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v13

    .line 11
    invoke-virtual {v1, v2}, Ls/h;->b(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    iget-object v1, v0, Ls/j;->b:Lt/u;

    .line 15
    .line 16
    iget-object v3, v1, Lt/u;->g:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    check-cast v4, Ljava/util/List;

    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    if-eqz v4, :cond_0

    .line 30
    .line 31
    move-wide/from16 v14, p1

    .line 32
    .line 33
    move-object v3, v4

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    iget-object v4, v1, Lt/u;->f:Ls/h;

    .line 36
    .line 37
    invoke-virtual {v4, v2}, Ls/h;->d(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    invoke-virtual {v4, v2}, Ls/h;->b(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    const/4 v4, 0x0

    .line 45
    iget-object v7, v1, Lt/u;->d:Lt/r;

    .line 46
    .line 47
    invoke-virtual {v7, v6, v2, v4}, Lt/r;->a(Ljava/lang/Object;ILjava/lang/Object;)Lkotlin/jvm/functions/Function2;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    iget-object v1, v1, Lt/u;->e:Lo0/W;

    .line 52
    .line 53
    invoke-interface {v1, v6, v4}, Lo0/W;->u(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    new-instance v6, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {v6, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 64
    .line 65
    .line 66
    move v7, v5

    .line 67
    :goto_0
    if-ge v7, v4, :cond_1

    .line 68
    .line 69
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    check-cast v8, Lo0/D;

    .line 74
    .line 75
    move-wide/from16 v14, p1

    .line 76
    .line 77
    invoke-interface {v8, v14, v15}, Lo0/D;->a(J)Lo0/M;

    .line 78
    .line 79
    .line 80
    move-result-object v8

    .line 81
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    add-int/lit8 v7, v7, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_1
    move-wide/from16 v14, p1

    .line 88
    .line 89
    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v3, v1, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-object v3, v6

    .line 97
    :goto_1
    iget v1, v0, Ls/j;->e:I

    .line 98
    .line 99
    add-int/lit8 v1, v1, -0x1

    .line 100
    .line 101
    if-ne v2, v1, :cond_2

    .line 102
    .line 103
    move v10, v5

    .line 104
    goto :goto_2

    .line 105
    :cond_2
    iget v1, v0, Ls/j;->f:I

    .line 106
    .line 107
    move v10, v1

    .line 108
    :goto_2
    new-instance v18, Ls/m;

    .line 109
    .line 110
    iget-object v1, v0, Ls/j;->d:Lt/u;

    .line 111
    .line 112
    iget-object v1, v1, Lt/u;->e:Lo0/W;

    .line 113
    .line 114
    invoke-interface {v1}, Lo0/m;->getLayoutDirection()LL0/k;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    iget-object v1, v0, Ls/j;->m:Ls/u;

    .line 119
    .line 120
    iget-object v1, v1, Ls/u;->m:Landroidx/compose/foundation/lazy/layout/a;

    .line 121
    .line 122
    iget-boolean v7, v0, Ls/j;->i:Z

    .line 123
    .line 124
    iget v8, v0, Ls/j;->j:I

    .line 125
    .line 126
    iget-object v4, v0, Ls/j;->g:LS/c;

    .line 127
    .line 128
    iget-object v5, v0, Ls/j;->h:LS/h;

    .line 129
    .line 130
    iget v9, v0, Ls/j;->k:I

    .line 131
    .line 132
    iget-wide v11, v0, Ls/j;->l:J

    .line 133
    .line 134
    const/16 v16, 0x0

    .line 135
    .line 136
    move-object/from16 v14, v16

    .line 137
    .line 138
    move-object v15, v1

    .line 139
    move-object/from16 v1, v18

    .line 140
    .line 141
    move/from16 v2, p3

    .line 142
    .line 143
    move-wide/from16 v16, p1

    .line 144
    .line 145
    invoke-direct/range {v1 .. v17}, Ls/m;-><init>(ILjava/util/List;LS/c;LS/h;LL0/k;ZIIIJLjava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/a;J)V

    .line 146
    .line 147
    .line 148
    return-object v18
.end method
