.class public final Ls/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo0/F;


# instance fields
.field public final a:Ls/m;

.field public b:I

.field public c:Z

.field public d:F

.field public final e:F

.field public final f:Z

.field public final g:LR1/d;

.field public final h:LL0/b;

.field public final i:J

.field public final j:Ljava/lang/Object;

.field public final k:I

.field public final l:I

.field public final m:I

.field public final n:Lp/N;

.field public final o:I

.field public final p:I

.field public final synthetic q:Lo0/F;


# direct methods
.method public constructor <init>(Ls/m;IZFLo0/F;FZLR1/d;LL0/b;JLjava/util/List;IIILp/N;II)V
    .locals 3

    move-object v0, p0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object v1, p1

    .line 2
    iput-object v1, v0, Ls/l;->a:Ls/m;

    move v1, p2

    .line 3
    iput v1, v0, Ls/l;->b:I

    move v1, p3

    .line 4
    iput-boolean v1, v0, Ls/l;->c:Z

    move v1, p4

    .line 5
    iput v1, v0, Ls/l;->d:F

    move v1, p6

    .line 6
    iput v1, v0, Ls/l;->e:F

    move v1, p7

    .line 7
    iput-boolean v1, v0, Ls/l;->f:Z

    move-object v1, p8

    .line 8
    iput-object v1, v0, Ls/l;->g:LR1/d;

    move-object v1, p9

    .line 9
    iput-object v1, v0, Ls/l;->h:LL0/b;

    move-wide v1, p10

    .line 10
    iput-wide v1, v0, Ls/l;->i:J

    move-object v1, p12

    .line 11
    iput-object v1, v0, Ls/l;->j:Ljava/lang/Object;

    move/from16 v1, p13

    .line 12
    iput v1, v0, Ls/l;->k:I

    move/from16 v1, p14

    .line 13
    iput v1, v0, Ls/l;->l:I

    move/from16 v1, p15

    .line 14
    iput v1, v0, Ls/l;->m:I

    move-object/from16 v1, p16

    .line 15
    iput-object v1, v0, Ls/l;->n:Lp/N;

    move/from16 v1, p17

    .line 16
    iput v1, v0, Ls/l;->o:I

    move/from16 v1, p18

    .line 17
    iput v1, v0, Ls/l;->p:I

    move-object v1, p5

    .line 18
    iput-object v1, v0, Ls/l;->q:Lo0/F;

    return-void
.end method


# virtual methods
.method public final a(IZ)Z
    .locals 10

    .line 1
    iget-boolean v0, p0, Ls/l;->f:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_6

    .line 5
    .line 6
    iget-object v0, p0, Ls/l;->j:Ljava/lang/Object;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_6

    .line 13
    .line 14
    iget-object v2, p0, Ls/l;->a:Ls/m;

    .line 15
    .line 16
    if-eqz v2, :cond_6

    .line 17
    .line 18
    iget v3, p0, Ls/l;->b:I

    .line 19
    .line 20
    sub-int/2addr v3, p1

    .line 21
    if-ltz v3, :cond_6

    .line 22
    .line 23
    iget v2, v2, Ls/m;->m:I

    .line 24
    .line 25
    if-ge v3, v2, :cond_6

    .line 26
    .line 27
    invoke-static {v0}, Ls1/l;->P(Ljava/util/List;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Ls/m;

    .line 32
    .line 33
    invoke-static {v0}, Ls1/l;->V(Ljava/util/List;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Ls/m;

    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    iget v4, p0, Ls/l;->l:I

    .line 46
    .line 47
    iget v5, p0, Ls/l;->k:I

    .line 48
    .line 49
    if-gez p1, :cond_0

    .line 50
    .line 51
    iget v6, v2, Ls/m;->k:I

    .line 52
    .line 53
    iget v2, v2, Ls/m;->m:I

    .line 54
    .line 55
    add-int/2addr v6, v2

    .line 56
    sub-int/2addr v6, v5

    .line 57
    iget v2, v3, Ls/m;->k:I

    .line 58
    .line 59
    iget v3, v3, Ls/m;->m:I

    .line 60
    .line 61
    add-int/2addr v2, v3

    .line 62
    sub-int/2addr v2, v4

    .line 63
    invoke-static {v6, v2}, Ljava/lang/Math;->min(II)I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    neg-int v3, p1

    .line 68
    if-le v2, v3, :cond_6

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    iget v2, v2, Ls/m;->k:I

    .line 72
    .line 73
    sub-int/2addr v5, v2

    .line 74
    iget v2, v3, Ls/m;->k:I

    .line 75
    .line 76
    sub-int/2addr v4, v2

    .line 77
    invoke-static {v5, v4}, Ljava/lang/Math;->min(II)I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-le v2, p1, :cond_6

    .line 82
    .line 83
    :goto_0
    iget v2, p0, Ls/l;->b:I

    .line 84
    .line 85
    sub-int/2addr v2, p1

    .line 86
    iput v2, p0, Ls/l;->b:I

    .line 87
    .line 88
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    move v3, v1

    .line 93
    :goto_1
    const/4 v4, 0x1

    .line 94
    if-ge v3, v2, :cond_4

    .line 95
    .line 96
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    check-cast v5, Ls/m;

    .line 101
    .line 102
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    iget v6, v5, Ls/m;->k:I

    .line 106
    .line 107
    add-int/2addr v6, p1

    .line 108
    iput v6, v5, Ls/m;->k:I

    .line 109
    .line 110
    iget-object v6, v5, Ls/m;->p:[I

    .line 111
    .line 112
    array-length v7, v6

    .line 113
    move v8, v1

    .line 114
    :goto_2
    if-ge v8, v7, :cond_2

    .line 115
    .line 116
    rem-int/lit8 v9, v8, 0x2

    .line 117
    .line 118
    if-eq v9, v4, :cond_1

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_1
    aget v9, v6, v8

    .line 122
    .line 123
    add-int/2addr v9, p1

    .line 124
    aput v9, v6, v8

    .line 125
    .line 126
    :goto_3
    add-int/lit8 v8, v8, 0x1

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_2
    if-eqz p2, :cond_3

    .line 130
    .line 131
    iget-object v4, v5, Ls/m;->b:Ljava/util/List;

    .line 132
    .line 133
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    move v6, v1

    .line 138
    :goto_4
    if-ge v6, v4, :cond_3

    .line 139
    .line 140
    iget-object v7, v5, Ls/m;->h:Ljava/lang/Object;

    .line 141
    .line 142
    iget-object v8, v5, Ls/m;->j:Landroidx/compose/foundation/lazy/layout/a;

    .line 143
    .line 144
    iget-object v8, v8, Landroidx/compose/foundation/lazy/layout/a;->a:Lj/z;

    .line 145
    .line 146
    invoke-virtual {v8, v7}, Lj/z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    invoke-static {v7}, LA/m;->m(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    add-int/lit8 v6, v6, 0x1

    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_4
    int-to-float p2, p1

    .line 160
    iput p2, p0, Ls/l;->d:F

    .line 161
    .line 162
    iget-boolean p2, p0, Ls/l;->c:Z

    .line 163
    .line 164
    if-nez p2, :cond_5

    .line 165
    .line 166
    if-lez p1, :cond_5

    .line 167
    .line 168
    iput-boolean v4, p0, Ls/l;->c:Z

    .line 169
    .line 170
    :cond_5
    move v1, v4

    .line 171
    :cond_6
    return v1
.end method

.method public final f()I
    .locals 1

    .line 1
    iget-object v0, p0, Ls/l;->q:Lo0/F;

    .line 2
    .line 3
    invoke-interface {v0}, Lo0/F;->f()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final h()I
    .locals 1

    .line 1
    iget-object v0, p0, Ls/l;->q:Lo0/F;

    .line 2
    .line 3
    invoke-interface {v0}, Lo0/F;->h()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final i()Ljava/util/Map;
    .locals 1

    .line 1
    iget-object v0, p0, Ls/l;->q:Lo0/F;

    .line 2
    .line 3
    invoke-interface {v0}, Lo0/F;->i()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final j()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls/l;->q:Lo0/F;

    .line 2
    .line 3
    invoke-interface {v0}, Lo0/F;->j()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final k()Lkotlin/jvm/functions/Function1;
    .locals 1

    .line 1
    iget-object v0, p0, Ls/l;->q:Lo0/F;

    .line 2
    .line 3
    invoke-interface {v0}, Lo0/F;->k()Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
