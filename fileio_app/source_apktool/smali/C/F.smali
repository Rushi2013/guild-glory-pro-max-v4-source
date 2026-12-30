.class public final LC/F;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Z

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function0;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p2, p0, LC/F;->a:Z

    .line 5
    .line 6
    check-cast p1, LD1/j;

    .line 7
    .line 8
    iput-object p1, p0, LC/F;->b:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-static {}, Lm/e;->a()Lm/d;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, LC/F;->c:Ljava/lang/Object;

    .line 15
    .line 16
    new-instance p1, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LC/F;->d:Ljava/lang/Object;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public a(Lq0/F;FJ)V
    .locals 11

    .line 1
    iget-object v0, p0, LC/F;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lm/d;

    .line 4
    .line 5
    invoke-virtual {v0}, Lm/d;->d()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    cmpl-float v1, v0, v1

    .line 17
    .line 18
    if-lez v1, :cond_1

    .line 19
    .line 20
    invoke-static {v0, p3, p4}, LZ/t;->b(FJ)J

    .line 21
    .line 22
    .line 23
    move-result-wide v3

    .line 24
    iget-boolean p3, p0, LC/F;->a:Z

    .line 25
    .line 26
    if-eqz p3, :cond_0

    .line 27
    .line 28
    iget-object p3, p1, Lq0/F;->d:Lb0/b;

    .line 29
    .line 30
    invoke-interface {p3}, Lb0/d;->g()J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    invoke-static {v0, v1}, LY/i;->d(J)F

    .line 35
    .line 36
    .line 37
    move-result v8

    .line 38
    invoke-interface {p3}, Lb0/d;->g()J

    .line 39
    .line 40
    .line 41
    move-result-wide v0

    .line 42
    invoke-static {v0, v1}, LY/i;->b(J)F

    .line 43
    .line 44
    .line 45
    move-result v9

    .line 46
    iget-object p3, p3, Lb0/b;->e:LF0/n;

    .line 47
    .line 48
    invoke-virtual {p3}, LF0/n;->p()J

    .line 49
    .line 50
    .line 51
    move-result-wide v0

    .line 52
    invoke-virtual {p3}, LF0/n;->h()LZ/p;

    .line 53
    .line 54
    .line 55
    move-result-object p4

    .line 56
    invoke-interface {p4}, LZ/p;->h()V

    .line 57
    .line 58
    .line 59
    :try_start_0
    iget-object p4, p3, LF0/n;->b:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p4, LA/Z;

    .line 62
    .line 63
    iget-object p4, p4, LA/Z;->e:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p4, LF0/n;

    .line 66
    .line 67
    invoke-virtual {p4}, LF0/n;->h()LZ/p;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    const/4 v6, 0x0

    .line 72
    const/4 v7, 0x0

    .line 73
    const/4 v10, 0x1

    .line 74
    invoke-interface/range {v5 .. v10}, LZ/p;->p(FFFFI)V

    .line 75
    .line 76
    .line 77
    const/16 v8, 0x7c

    .line 78
    .line 79
    const-wide/16 v6, 0x0

    .line 80
    .line 81
    move-object v2, p1

    .line 82
    move v5, p2

    .line 83
    invoke-static/range {v2 .. v8}, Lb0/d;->Y(Lb0/d;JFJI)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    .line 85
    .line 86
    invoke-virtual {p3}, LF0/n;->h()LZ/p;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-interface {p1}, LZ/p;->b()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p3, v0, v1}, LF0/n;->A(J)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :catchall_0
    move-exception p1

    .line 98
    invoke-virtual {p3}, LF0/n;->h()LZ/p;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-interface {p2}, LZ/p;->b()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p3, v0, v1}, LF0/n;->A(J)V

    .line 106
    .line 107
    .line 108
    throw p1

    .line 109
    :cond_0
    const/16 v8, 0x7c

    .line 110
    .line 111
    const-wide/16 v6, 0x0

    .line 112
    .line 113
    move-object v2, p1

    .line 114
    move v5, p2

    .line 115
    invoke-static/range {v2 .. v8}, Lb0/d;->Y(Lb0/d;JFJI)V

    .line 116
    .line 117
    .line 118
    :cond_1
    :goto_0
    return-void
.end method

.method public b(Lq/h;LM1/w;)V
    .locals 7

    .line 1
    instance-of v0, p1, Lq/f;

    .line 2
    .line 3
    iget-object v1, p0, LC/F;->d:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    instance-of v2, p1, Lq/g;

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    move-object v2, p1

    .line 18
    check-cast v2, Lq/g;

    .line 19
    .line 20
    iget-object v2, v2, Lq/g;->a:Lq/f;

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    instance-of v2, p1, Lq/d;

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    instance-of v2, p1, Lq/e;

    .line 35
    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    move-object v2, p1

    .line 39
    check-cast v2, Lq/e;

    .line 40
    .line 41
    iget-object v2, v2, Lq/e;->a:Lq/d;

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    instance-of v2, p1, Lq/b;

    .line 48
    .line 49
    if-eqz v2, :cond_4

    .line 50
    .line 51
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_4
    instance-of v2, p1, Lq/c;

    .line 56
    .line 57
    if-eqz v2, :cond_5

    .line 58
    .line 59
    move-object v2, p1

    .line 60
    check-cast v2, Lq/c;

    .line 61
    .line 62
    iget-object v2, v2, Lq/c;->a:Lq/b;

    .line 63
    .line 64
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_5
    instance-of v2, p1, Lq/a;

    .line 69
    .line 70
    if-eqz v2, :cond_10

    .line 71
    .line 72
    move-object v2, p1

    .line 73
    check-cast v2, Lq/a;

    .line 74
    .line 75
    iget-object v2, v2, Lq/a;->a:Lq/b;

    .line 76
    .line 77
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    :goto_0
    invoke-static {v1}, Ls1/l;->W(Ljava/util/List;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Lq/h;

    .line 85
    .line 86
    iget-object v2, p0, LC/F;->e:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v2, Lq/h;

    .line 89
    .line 90
    invoke-static {v2, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-nez v2, :cond_10

    .line 95
    .line 96
    const/4 v2, 0x3

    .line 97
    const/4 v3, 0x0

    .line 98
    const/4 v4, 0x0

    .line 99
    if-eqz v1, :cond_c

    .line 100
    .line 101
    iget-object v5, p0, LC/F;->b:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v5, LD1/j;

    .line 104
    .line 105
    invoke-interface {v5}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    check-cast v5, LC/h;

    .line 110
    .line 111
    if-eqz v0, :cond_6

    .line 112
    .line 113
    iget p1, v5, LC/h;->c:F

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_6
    instance-of v0, p1, Lq/d;

    .line 117
    .line 118
    if-eqz v0, :cond_7

    .line 119
    .line 120
    iget p1, v5, LC/h;->b:F

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_7
    instance-of p1, p1, Lq/b;

    .line 124
    .line 125
    if-eqz p1, :cond_8

    .line 126
    .line 127
    iget p1, v5, LC/h;->a:F

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_8
    const/4 p1, 0x0

    .line 131
    :goto_1
    sget-object v0, LC/w;->a:Lm/m0;

    .line 132
    .line 133
    instance-of v0, v1, Lq/f;

    .line 134
    .line 135
    sget-object v5, LC/w;->a:Lm/m0;

    .line 136
    .line 137
    if-eqz v0, :cond_9

    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_9
    instance-of v0, v1, Lq/d;

    .line 141
    .line 142
    const/16 v6, 0x2d

    .line 143
    .line 144
    if-eqz v0, :cond_a

    .line 145
    .line 146
    new-instance v5, Lm/m0;

    .line 147
    .line 148
    sget-object v0, Lm/x;->c:LA/s;

    .line 149
    .line 150
    invoke-direct {v5, v6, v4, v0}, Lm/m0;-><init>(IILm/w;)V

    .line 151
    .line 152
    .line 153
    goto :goto_2

    .line 154
    :cond_a
    instance-of v0, v1, Lq/b;

    .line 155
    .line 156
    if-eqz v0, :cond_b

    .line 157
    .line 158
    new-instance v5, Lm/m0;

    .line 159
    .line 160
    sget-object v0, Lm/x;->c:LA/s;

    .line 161
    .line 162
    invoke-direct {v5, v6, v4, v0}, Lm/m0;-><init>(IILm/w;)V

    .line 163
    .line 164
    .line 165
    :cond_b
    :goto_2
    new-instance v0, LC/D;

    .line 166
    .line 167
    invoke-direct {v0, p0, p1, v5, v3}, LC/D;-><init>(LC/F;FLm/m0;Lv1/d;)V

    .line 168
    .line 169
    .line 170
    invoke-static {p2, v3, v4, v0, v2}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 171
    .line 172
    .line 173
    goto :goto_4

    .line 174
    :cond_c
    iget-object p1, p0, LC/F;->e:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast p1, Lq/h;

    .line 177
    .line 178
    sget-object v0, LC/w;->a:Lm/m0;

    .line 179
    .line 180
    instance-of v0, p1, Lq/f;

    .line 181
    .line 182
    sget-object v5, LC/w;->a:Lm/m0;

    .line 183
    .line 184
    if-eqz v0, :cond_d

    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_d
    instance-of v0, p1, Lq/d;

    .line 188
    .line 189
    if-eqz v0, :cond_e

    .line 190
    .line 191
    goto :goto_3

    .line 192
    :cond_e
    instance-of p1, p1, Lq/b;

    .line 193
    .line 194
    if-eqz p1, :cond_f

    .line 195
    .line 196
    new-instance v5, Lm/m0;

    .line 197
    .line 198
    sget-object p1, Lm/x;->c:LA/s;

    .line 199
    .line 200
    const/16 v0, 0x96

    .line 201
    .line 202
    invoke-direct {v5, v0, v4, p1}, Lm/m0;-><init>(IILm/w;)V

    .line 203
    .line 204
    .line 205
    :cond_f
    :goto_3
    new-instance p1, LC/E;

    .line 206
    .line 207
    invoke-direct {p1, p0, v5, v3}, LC/E;-><init>(LC/F;Lm/m0;Lv1/d;)V

    .line 208
    .line 209
    .line 210
    invoke-static {p2, v3, v4, p1, v2}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 211
    .line 212
    .line 213
    :goto_4
    iput-object v1, p0, LC/F;->e:Ljava/lang/Object;

    .line 214
    .line 215
    :cond_10
    return-void
.end method

.method public c(Ly/s;Lr0/w;Z)I
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, LC/F;->e:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lq0/r;

    .line 6
    .line 7
    iget-boolean v2, v1, LC/F;->a:Z

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    return v3

    .line 13
    :cond_0
    const/4 v2, 0x1

    .line 14
    :try_start_0
    iput-boolean v2, v1, LC/F;->a:Z

    .line 15
    .line 16
    iget-object v4, v1, LC/F;->d:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v4, LA/Z;

    .line 19
    .line 20
    move-object/from16 v5, p1

    .line 21
    .line 22
    move-object/from16 v6, p2

    .line 23
    .line 24
    invoke-virtual {v4, v5, v6}, LA/Z;->w(Ly/s;Lr0/w;)Ly/s;

    .line 25
    .line 26
    .line 27
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    iget-object v5, v4, Ly/s;->e:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v5, Lj/m;

    .line 31
    .line 32
    :try_start_1
    invoke-virtual {v5}, Lj/m;->c()I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    move v7, v3

    .line 37
    :goto_0
    if-ge v7, v6, :cond_3

    .line 38
    .line 39
    invoke-virtual {v5, v7}, Lj/m;->d(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    check-cast v8, Lk0/s;

    .line 44
    .line 45
    iget-boolean v9, v8, Lk0/s;->d:Z

    .line 46
    .line 47
    if-nez v9, :cond_2

    .line 48
    .line 49
    iget-boolean v8, v8, Lk0/s;->h:Z

    .line 50
    .line 51
    if-eqz v8, :cond_1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    :goto_1
    move v6, v3

    .line 58
    goto :goto_2

    .line 59
    :catchall_0
    move-exception v0

    .line 60
    goto/16 :goto_6

    .line 61
    .line 62
    :cond_3
    move v6, v2

    .line 63
    :goto_2
    invoke-virtual {v5}, Lj/m;->c()I

    .line 64
    .line 65
    .line 66
    move-result v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    move v8, v3

    .line 68
    :goto_3
    iget-object v9, v1, LC/F;->c:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v9, LF0/n;

    .line 71
    .line 72
    if-ge v8, v7, :cond_6

    .line 73
    .line 74
    :try_start_2
    invoke-virtual {v5, v8}, Lj/m;->d(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v10

    .line 78
    check-cast v10, Lk0/s;

    .line 79
    .line 80
    if-nez v6, :cond_4

    .line 81
    .line 82
    invoke-static {v10}, Lk0/q;->a(Lk0/s;)Z

    .line 83
    .line 84
    .line 85
    move-result v11

    .line 86
    if-eqz v11, :cond_5

    .line 87
    .line 88
    :cond_4
    iget v11, v10, Lk0/s;->i:I

    .line 89
    .line 90
    invoke-static {v11, v2}, Lk0/q;->e(II)Z

    .line 91
    .line 92
    .line 93
    move-result v16

    .line 94
    iget-object v11, v1, LC/F;->b:Ljava/lang/Object;

    .line 95
    .line 96
    move-object v12, v11

    .line 97
    check-cast v12, Lq0/D;

    .line 98
    .line 99
    iget-wide v13, v10, Lk0/s;->c:J

    .line 100
    .line 101
    iget-object v11, v1, LC/F;->e:Ljava/lang/Object;

    .line 102
    .line 103
    move-object v15, v11

    .line 104
    check-cast v15, Lq0/r;

    .line 105
    .line 106
    const/16 v17, 0x1

    .line 107
    .line 108
    invoke-virtual/range {v12 .. v17}, Lq0/D;->w(JLq0/r;ZZ)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0}, Lq0/r;->isEmpty()Z

    .line 112
    .line 113
    .line 114
    move-result v11

    .line 115
    if-nez v11, :cond_5

    .line 116
    .line 117
    iget-wide v11, v10, Lk0/s;->a:J

    .line 118
    .line 119
    invoke-static {v10}, Lk0/q;->a(Lk0/s;)Z

    .line 120
    .line 121
    .line 122
    move-result v10

    .line 123
    invoke-virtual {v9, v11, v12, v0, v10}, LF0/n;->a(JLjava/util/List;Z)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0}, Lq0/r;->clear()V

    .line 127
    .line 128
    .line 129
    :cond_5
    add-int/lit8 v8, v8, 0x1

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_6
    iget-object v0, v9, LF0/n;->a:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast v0, Lk0/h;

    .line 135
    .line 136
    invoke-virtual {v0}, Lk0/h;->d()V

    .line 137
    .line 138
    .line 139
    move/from16 v0, p3

    .line 140
    .line 141
    invoke-virtual {v9, v4, v0}, LF0/n;->c(Ly/s;Z)Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    invoke-virtual {v5}, Lj/m;->c()I

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    move v6, v3

    .line 150
    :goto_4
    if-ge v6, v4, :cond_8

    .line 151
    .line 152
    invoke-virtual {v5, v6}, Lj/m;->d(I)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    check-cast v7, Lk0/s;

    .line 157
    .line 158
    invoke-static {v7, v2}, Lk0/q;->h(Lk0/s;Z)J

    .line 159
    .line 160
    .line 161
    move-result-wide v8

    .line 162
    const-wide/16 v10, 0x0

    .line 163
    .line 164
    invoke-static {v8, v9, v10, v11}, LY/c;->b(JJ)Z

    .line 165
    .line 166
    .line 167
    move-result v8

    .line 168
    if-nez v8, :cond_7

    .line 169
    .line 170
    invoke-virtual {v7}, Lk0/s;->b()Z

    .line 171
    .line 172
    .line 173
    move-result v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 174
    if-eqz v7, :cond_7

    .line 175
    .line 176
    const/4 v2, 0x2

    .line 177
    goto :goto_5

    .line 178
    :cond_7
    add-int/lit8 v6, v6, 0x1

    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_8
    move v2, v3

    .line 182
    :goto_5
    or-int/2addr v0, v2

    .line 183
    iput-boolean v3, v1, LC/F;->a:Z

    .line 184
    .line 185
    return v0

    .line 186
    :goto_6
    iput-boolean v3, v1, LC/F;->a:Z

    .line 187
    .line 188
    throw v0
.end method

.method public d()V
    .locals 6

    .line 1
    iget-boolean v0, p0, LC/F;->a:Z

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, LC/F;->d:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, LA/Z;

    .line 8
    .line 9
    iget-object v0, v0, LA/Z;->e:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v0, Lj/m;

    .line 12
    .line 13
    iget v1, v0, Lj/m;->g:I

    .line 14
    .line 15
    iget-object v2, v0, Lj/m;->f:[Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    move v4, v3

    .line 19
    :goto_0
    if-ge v4, v1, :cond_0

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    aput-object v5, v2, v4

    .line 23
    .line 24
    add-int/lit8 v4, v4, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iput v3, v0, Lj/m;->g:I

    .line 28
    .line 29
    iput-boolean v3, v0, Lj/m;->d:Z

    .line 30
    .line 31
    iget-object v0, p0, LC/F;->c:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, LF0/n;

    .line 34
    .line 35
    iget-object v1, v0, LF0/n;->a:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v1, Lk0/h;

    .line 38
    .line 39
    iget-object v1, v1, Lk0/h;->a:LI/d;

    .line 40
    .line 41
    iget v2, v1, LI/d;->f:I

    .line 42
    .line 43
    if-lez v2, :cond_2

    .line 44
    .line 45
    iget-object v1, v1, LI/d;->d:[Ljava/lang/Object;

    .line 46
    .line 47
    :cond_1
    aget-object v4, v1, v3

    .line 48
    .line 49
    check-cast v4, Lk0/g;

    .line 50
    .line 51
    invoke-virtual {v4}, Lk0/g;->f()V

    .line 52
    .line 53
    .line 54
    add-int/lit8 v3, v3, 0x1

    .line 55
    .line 56
    if-lt v3, v2, :cond_1

    .line 57
    .line 58
    :cond_2
    iget-object v0, v0, LF0/n;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Lk0/h;

    .line 61
    .line 62
    iget-object v0, v0, Lk0/h;->a:LI/d;

    .line 63
    .line 64
    invoke-virtual {v0}, LI/d;->g()V

    .line 65
    .line 66
    .line 67
    :cond_3
    return-void
.end method

.method public e(II)V
    .locals 3

    .line 1
    int-to-float v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    cmpl-float v0, v0, v1

    .line 4
    .line 5
    if-ltz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, LC/F;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, LG/g0;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG/g0;->h(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LC/F;->e:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lt/v;

    .line 17
    .line 18
    iget v1, v0, Lt/v;->e:I

    .line 19
    .line 20
    if-eq p1, v1, :cond_0

    .line 21
    .line 22
    iput p1, v0, Lt/v;->e:I

    .line 23
    .line 24
    div-int/lit8 p1, p1, 0x1e

    .line 25
    .line 26
    mul-int/lit8 p1, p1, 0x1e

    .line 27
    .line 28
    add-int/lit8 v1, p1, -0x64

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    add-int/lit16 p1, p1, 0x82

    .line 36
    .line 37
    invoke-static {v1, p1}, La/a;->O(II)LI1/d;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object v0, v0, Lt/v;->d:LG/j0;

    .line 42
    .line 43
    invoke-virtual {v0, p1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    iget-object p1, p0, LC/F;->c:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p1, LG/g0;

    .line 49
    .line 50
    invoke-virtual {p1, p2}, LG/g0;->h(I)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    const-string v0, "Index should be non-negative ("

    .line 57
    .line 58
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const/16 p1, 0x29

    .line 65
    .line 66
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw p2
.end method
