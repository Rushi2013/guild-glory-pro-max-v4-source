.class public final Lr/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo0/E;


# instance fields
.field public final a:LS/i;

.field public final b:Z


# direct methods
.method public constructor <init>(LS/i;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr/q;->a:LS/i;

    .line 5
    .line 6
    iput-boolean p2, p0, Lr/q;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Lo0/G;Ljava/util/List;J)Lo0/F;
    .locals 17

    .line 1
    move-object/from16 v7, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    sget-object v8, Ls1/u;->d:Ls1/u;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static/range {p3 .. p4}, LL0/a;->j(J)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static/range {p3 .. p4}, LL0/a;->i(J)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    sget-object v2, Lr/l;->g:Lr/l;

    .line 22
    .line 23
    invoke-interface {v7, v0, v1, v8, v2}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0

    .line 28
    :cond_0
    move-object/from16 v9, p0

    .line 29
    .line 30
    iget-boolean v0, v9, Lr/q;->b:Z

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    move-wide/from16 v0, p3

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v14, 0x0

    .line 38
    const/4 v15, 0x0

    .line 39
    const/4 v12, 0x0

    .line 40
    const/4 v13, 0x0

    .line 41
    const/16 v16, 0xa

    .line 42
    .line 43
    move-wide/from16 v10, p3

    .line 44
    .line 45
    invoke-static/range {v10 .. v16}, LL0/a;->a(JIIIII)J

    .line 46
    .line 47
    .line 48
    move-result-wide v0

    .line 49
    :goto_0
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    const/4 v4, 0x1

    .line 54
    const/4 v5, 0x0

    .line 55
    if-ne v3, v4, :cond_2

    .line 56
    .line 57
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Lo0/D;

    .line 62
    .line 63
    invoke-interface {v2}, Lo0/D;->t()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    instance-of v3, v3, Lr/k;

    .line 68
    .line 69
    invoke-interface {v2, v0, v1}, Lo0/D;->a(J)Lo0/M;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-static/range {p3 .. p4}, LL0/a;->j(J)I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    iget v3, v1, Lo0/M;->d:I

    .line 78
    .line 79
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 80
    .line 81
    .line 82
    move-result v10

    .line 83
    invoke-static/range {p3 .. p4}, LL0/a;->i(J)I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    iget v3, v1, Lo0/M;->e:I

    .line 88
    .line 89
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 90
    .line 91
    .line 92
    move-result v11

    .line 93
    new-instance v12, Lr/o;

    .line 94
    .line 95
    move-object v0, v12

    .line 96
    move-object/from16 v3, p1

    .line 97
    .line 98
    move v4, v10

    .line 99
    move v5, v11

    .line 100
    move-object/from16 v6, p0

    .line 101
    .line 102
    invoke-direct/range {v0 .. v6}, Lr/o;-><init>(Lo0/M;Lo0/D;Lo0/G;IILr/q;)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v7, v10, v11, v8, v12}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    return-object v0

    .line 110
    :cond_2
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    new-array v3, v3, [Lo0/M;

    .line 115
    .line 116
    new-instance v4, LD1/r;

    .line 117
    .line 118
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 119
    .line 120
    .line 121
    invoke-static/range {p3 .. p4}, LL0/a;->j(J)I

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    iput v6, v4, LD1/r;->d:I

    .line 126
    .line 127
    new-instance v6, LD1/r;

    .line 128
    .line 129
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-static/range {p3 .. p4}, LL0/a;->i(J)I

    .line 133
    .line 134
    .line 135
    move-result v10

    .line 136
    iput v10, v6, LD1/r;->d:I

    .line 137
    .line 138
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    .line 139
    .line 140
    .line 141
    move-result v10

    .line 142
    :goto_1
    if-ge v5, v10, :cond_3

    .line 143
    .line 144
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v11

    .line 148
    check-cast v11, Lo0/D;

    .line 149
    .line 150
    invoke-interface {v11}, Lo0/D;->t()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v12

    .line 154
    instance-of v12, v12, Lr/k;

    .line 155
    .line 156
    invoke-interface {v11, v0, v1}, Lo0/D;->a(J)Lo0/M;

    .line 157
    .line 158
    .line 159
    move-result-object v11

    .line 160
    aput-object v11, v3, v5

    .line 161
    .line 162
    iget v12, v4, LD1/r;->d:I

    .line 163
    .line 164
    iget v13, v11, Lo0/M;->d:I

    .line 165
    .line 166
    invoke-static {v12, v13}, Ljava/lang/Math;->max(II)I

    .line 167
    .line 168
    .line 169
    move-result v12

    .line 170
    iput v12, v4, LD1/r;->d:I

    .line 171
    .line 172
    iget v12, v6, LD1/r;->d:I

    .line 173
    .line 174
    iget v11, v11, Lo0/M;->e:I

    .line 175
    .line 176
    invoke-static {v12, v11}, Ljava/lang/Math;->max(II)I

    .line 177
    .line 178
    .line 179
    move-result v11

    .line 180
    iput v11, v6, LD1/r;->d:I

    .line 181
    .line 182
    add-int/lit8 v5, v5, 0x1

    .line 183
    .line 184
    goto :goto_1

    .line 185
    :cond_3
    iget v10, v4, LD1/r;->d:I

    .line 186
    .line 187
    iget v11, v6, LD1/r;->d:I

    .line 188
    .line 189
    new-instance v12, Lr/p;

    .line 190
    .line 191
    move-object v0, v12

    .line 192
    move-object v1, v3

    .line 193
    move-object/from16 v2, p2

    .line 194
    .line 195
    move-object/from16 v3, p1

    .line 196
    .line 197
    move-object v5, v6

    .line 198
    move-object/from16 v6, p0

    .line 199
    .line 200
    invoke-direct/range {v0 .. v6}, Lr/p;-><init>([Lo0/M;Ljava/util/List;Lo0/G;LD1/r;LD1/r;Lr/q;)V

    .line 201
    .line 202
    .line 203
    invoke-interface {v7, v10, v11, v8, v12}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lr/q;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lr/q;

    .line 12
    .line 13
    iget-object v1, p1, Lr/q;->a:LS/i;

    .line 14
    .line 15
    iget-object v3, p0, Lr/q;->a:LS/i;

    .line 16
    .line 17
    invoke-virtual {v3, v1}, LS/i;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-boolean v1, p0, Lr/q;->b:Z

    .line 25
    .line 26
    iget-boolean p1, p1, Lr/q;->b:Z

    .line 27
    .line 28
    if-eq v1, p1, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    return v0
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lr/q;->a:LS/i;

    .line 2
    .line 3
    invoke-virtual {v0}, LS/i;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-boolean v1, p0, Lr/q;->b:Z

    .line 10
    .line 11
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "BoxMeasurePolicy(alignment="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lr/q;->a:LS/i;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", propagateMinConstraints="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-boolean v1, p0, Lr/q;->b:Z

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const/16 v1, 0x29

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method
