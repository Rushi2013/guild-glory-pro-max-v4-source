.class public final LA/X;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw/Z;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LA/b0;


# direct methods
.method public synthetic constructor <init>(LA/b0;I)V
    .locals 0

    .line 1
    iput p2, p0, LA/X;->a:I

    iput-object p1, p0, LA/X;->b:LA/b0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final f()V
    .locals 0

    .line 1
    return-void
.end method

.method private final g()V
    .locals 0

    .line 1
    return-void
.end method

.method private final h()V
    .locals 0

    .line 1
    return-void
.end method

.method private final j()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget v0, p0, LA/X;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LA/X;->i()V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget-object v0, p0, LA/X;->b:LA/b0;

    .line 11
    .line 12
    iget-object v1, v0, LA/b0;->o:LG/j0;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v1, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, v0, LA/b0;->p:LG/j0;

    .line 19
    .line 20
    invoke-virtual {v0, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b()V
    .locals 3

    .line 1
    iget v0, p0, LA/X;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :pswitch_0
    iget-object v0, p0, LA/X;->b:LA/b0;

    .line 8
    .line 9
    iget-object v1, v0, LA/b0;->o:LG/j0;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {v1, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, v0, LA/b0;->p:LG/j0;

    .line 16
    .line 17
    invoke-virtual {v0, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final c(J)V
    .locals 13

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x1

    .line 5
    iget v4, p0, LA/X;->a:I

    .line 6
    .line 7
    packed-switch v4, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iget-object v4, p0, LA/X;->b:LA/b0;

    .line 11
    .line 12
    invoke-virtual {v4}, LA/b0;->h()Z

    .line 13
    .line 14
    .line 15
    move-result v5

    .line 16
    if-eqz v5, :cond_5

    .line 17
    .line 18
    iget-object v5, v4, LA/b0;->o:LG/j0;

    .line 19
    .line 20
    invoke-virtual {v5}, LG/j0;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    check-cast v6, Lw/F;

    .line 25
    .line 26
    if-eqz v6, :cond_0

    .line 27
    .line 28
    goto/16 :goto_1

    .line 29
    .line 30
    :cond_0
    sget-object v6, Lw/F;->f:Lw/F;

    .line 31
    .line 32
    invoke-virtual {v5, v6}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const/4 v5, -0x1

    .line 36
    iput v5, v4, LA/b0;->q:I

    .line 37
    .line 38
    invoke-virtual {v4}, LA/b0;->k()V

    .line 39
    .line 40
    .line 41
    iget-object v5, v4, LA/b0;->d:Lw/Q;

    .line 42
    .line 43
    if-eqz v5, :cond_2

    .line 44
    .line 45
    invoke-virtual {v5}, Lw/Q;->d()Lw/p0;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    if-eqz v5, :cond_2

    .line 50
    .line 51
    invoke-virtual {v5, p1, p2}, Lw/p0;->c(J)Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-ne v5, v3, :cond_2

    .line 56
    .line 57
    invoke-virtual {v4}, LA/b0;->j()LF0/y;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    iget-object v3, v3, LF0/y;->a:Lz0/f;

    .line 62
    .line 63
    iget-object v3, v3, Lz0/f;->a:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-nez v3, :cond_1

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    invoke-virtual {v4, v2}, LA/b0;->f(Z)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4}, LA/b0;->j()LF0/y;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    sget-wide v5, Lz0/F;->b:J

    .line 80
    .line 81
    const/4 v3, 0x5

    .line 82
    const/4 v7, 0x0

    .line 83
    invoke-static {v2, v7, v5, v6, v3}, LF0/y;->a(LF0/y;Lz0/f;JI)LF0/y;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    sget-object v11, LA/t;->e:LA/s;

    .line 88
    .line 89
    const/4 v9, 0x1

    .line 90
    const/4 v10, 0x0

    .line 91
    const/4 v12, 0x1

    .line 92
    move-object v5, v4

    .line 93
    move-wide v7, p1

    .line 94
    invoke-static/range {v5 .. v12}, LA/b0;->a(LA/b0;LF0/y;JZZLA/s;Z)J

    .line 95
    .line 96
    .line 97
    move-result-wide v2

    .line 98
    const/16 v5, 0x20

    .line 99
    .line 100
    shr-long/2addr v2, v5

    .line 101
    long-to-int v2, v2

    .line 102
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    iput-object v2, v4, LA/b0;->m:Ljava/lang/Integer;

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_2
    iget-object v5, v4, LA/b0;->d:Lw/Q;

    .line 110
    .line 111
    if-eqz v5, :cond_4

    .line 112
    .line 113
    invoke-virtual {v5}, Lw/Q;->d()Lw/p0;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    if-eqz v5, :cond_4

    .line 118
    .line 119
    invoke-virtual {v5, p1, p2, v3}, Lw/p0;->b(JZ)I

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    iget-object v5, v4, LA/b0;->b:LD/N;

    .line 124
    .line 125
    invoke-virtual {v5, v3}, LD/N;->b(I)I

    .line 126
    .line 127
    .line 128
    invoke-virtual {v4}, LA/b0;->j()LF0/y;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    iget-object v5, v5, LF0/y;->a:Lz0/f;

    .line 133
    .line 134
    invoke-static {v3, v3}, LY/f;->e(II)J

    .line 135
    .line 136
    .line 137
    move-result-wide v6

    .line 138
    invoke-static {v5, v6, v7}, LA/b0;->c(Lz0/f;J)LF0/y;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    invoke-virtual {v4, v2}, LA/b0;->f(Z)V

    .line 143
    .line 144
    .line 145
    iget-object v2, v4, LA/b0;->h:Lg0/a;

    .line 146
    .line 147
    if-eqz v2, :cond_3

    .line 148
    .line 149
    check-cast v2, Lg0/b;

    .line 150
    .line 151
    invoke-virtual {v2}, Lg0/b;->a()V

    .line 152
    .line 153
    .line 154
    :cond_3
    iget-object v2, v4, LA/b0;->c:LD1/j;

    .line 155
    .line 156
    invoke-interface {v2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    :cond_4
    :goto_0
    sget-object v2, Lw/G;->d:Lw/G;

    .line 160
    .line 161
    invoke-virtual {v4, v2}, LA/b0;->n(Lw/G;)V

    .line 162
    .line 163
    .line 164
    iput-wide p1, v4, LA/b0;->l:J

    .line 165
    .line 166
    new-instance v2, LY/c;

    .line 167
    .line 168
    invoke-direct {v2, p1, p2}, LY/c;-><init>(J)V

    .line 169
    .line 170
    .line 171
    iget-object p1, v4, LA/b0;->p:LG/j0;

    .line 172
    .line 173
    invoke-virtual {p1, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    iput-wide v0, v4, LA/b0;->n:J

    .line 177
    .line 178
    :cond_5
    :goto_1
    return-void

    .line 179
    :pswitch_0
    iget-object p1, p0, LA/X;->b:LA/b0;

    .line 180
    .line 181
    invoke-virtual {p1, v3}, LA/b0;->i(Z)J

    .line 182
    .line 183
    .line 184
    move-result-wide v3

    .line 185
    sget p2, LA/G;->a:F

    .line 186
    .line 187
    invoke-static {v3, v4}, LY/c;->d(J)F

    .line 188
    .line 189
    .line 190
    move-result p2

    .line 191
    invoke-static {v3, v4}, LY/c;->e(J)F

    .line 192
    .line 193
    .line 194
    move-result v3

    .line 195
    const/high16 v4, 0x3f800000    # 1.0f

    .line 196
    .line 197
    sub-float/2addr v3, v4

    .line 198
    invoke-static {p2, v3}, LY/d;->z(FF)J

    .line 199
    .line 200
    .line 201
    move-result-wide v3

    .line 202
    iget-object p2, p1, LA/b0;->d:Lw/Q;

    .line 203
    .line 204
    if-eqz p2, :cond_7

    .line 205
    .line 206
    invoke-virtual {p2}, Lw/Q;->d()Lw/p0;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    if-nez p2, :cond_6

    .line 211
    .line 212
    goto :goto_2

    .line 213
    :cond_6
    invoke-virtual {p2, v3, v4}, Lw/p0;->e(J)J

    .line 214
    .line 215
    .line 216
    move-result-wide v3

    .line 217
    iput-wide v3, p1, LA/b0;->l:J

    .line 218
    .line 219
    new-instance p2, LY/c;

    .line 220
    .line 221
    invoke-direct {p2, v3, v4}, LY/c;-><init>(J)V

    .line 222
    .line 223
    .line 224
    iget-object v3, p1, LA/b0;->p:LG/j0;

    .line 225
    .line 226
    invoke-virtual {v3, p2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    iput-wide v0, p1, LA/b0;->n:J

    .line 230
    .line 231
    sget-object p2, Lw/F;->d:Lw/F;

    .line 232
    .line 233
    iget-object v0, p1, LA/b0;->o:LG/j0;

    .line 234
    .line 235
    invoke-virtual {v0, p2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p1, v2}, LA/b0;->p(Z)V

    .line 239
    .line 240
    .line 241
    :cond_7
    :goto_2
    return-void

    .line 242
    nop

    .line 243
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final d(J)V
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p0, LA/X;->a:I

    .line 3
    .line 4
    packed-switch v1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LA/X;->b:LA/b0;

    .line 8
    .line 9
    invoke-virtual {v1}, LA/b0;->h()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_6

    .line 14
    .line 15
    invoke-virtual {v1}, LA/b0;->j()LF0/y;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object v2, v2, LF0/y;->a:Lz0/f;

    .line 20
    .line 21
    iget-object v2, v2, Lz0/f;->a:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    goto/16 :goto_2

    .line 30
    .line 31
    :cond_0
    iget-wide v2, v1, LA/b0;->n:J

    .line 32
    .line 33
    invoke-static {v2, v3, p1, p2}, LY/c;->h(JJ)J

    .line 34
    .line 35
    .line 36
    move-result-wide p1

    .line 37
    iput-wide p1, v1, LA/b0;->n:J

    .line 38
    .line 39
    iget-object p1, v1, LA/b0;->d:Lw/Q;

    .line 40
    .line 41
    const/4 p2, 0x0

    .line 42
    if-eqz p1, :cond_5

    .line 43
    .line 44
    invoke-virtual {p1}, Lw/Q;->d()Lw/p0;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_5

    .line 49
    .line 50
    iget-wide v2, v1, LA/b0;->l:J

    .line 51
    .line 52
    iget-wide v4, v1, LA/b0;->n:J

    .line 53
    .line 54
    invoke-static {v2, v3, v4, v5}, LY/c;->h(JJ)J

    .line 55
    .line 56
    .line 57
    move-result-wide v2

    .line 58
    new-instance v4, LY/c;

    .line 59
    .line 60
    invoke-direct {v4, v2, v3}, LY/c;-><init>(J)V

    .line 61
    .line 62
    .line 63
    iget-object v2, v1, LA/b0;->p:LG/j0;

    .line 64
    .line 65
    invoke-virtual {v2, v4}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-object v2, v1, LA/b0;->m:Ljava/lang/Integer;

    .line 69
    .line 70
    sget-object v8, LA/t;->e:LA/s;

    .line 71
    .line 72
    if-nez v2, :cond_2

    .line 73
    .line 74
    invoke-virtual {v1}, LA/b0;->g()LY/c;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iget-wide v2, v2, LY/c;->a:J

    .line 82
    .line 83
    invoke-virtual {p1, v2, v3}, Lw/p0;->c(J)Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-nez v2, :cond_2

    .line 88
    .line 89
    iget-object v2, v1, LA/b0;->b:LD/N;

    .line 90
    .line 91
    iget-wide v3, v1, LA/b0;->l:J

    .line 92
    .line 93
    invoke-virtual {p1, v3, v4, v0}, Lw/p0;->b(JZ)I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    invoke-virtual {v2, v3}, LD/N;->b(I)I

    .line 98
    .line 99
    .line 100
    iget-object v2, v1, LA/b0;->b:LD/N;

    .line 101
    .line 102
    invoke-virtual {v1}, LA/b0;->g()LY/c;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    invoke-static {v4}, LD1/i;->b(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iget-wide v4, v4, LY/c;->a:J

    .line 110
    .line 111
    invoke-virtual {p1, v4, v5, v0}, Lw/p0;->b(JZ)I

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    invoke-virtual {v2, p1}, LD/N;->b(I)I

    .line 116
    .line 117
    .line 118
    if-ne v3, p1, :cond_1

    .line 119
    .line 120
    sget-object p1, LA/t;->d:LA/s;

    .line 121
    .line 122
    move-object v8, p1

    .line 123
    :cond_1
    invoke-virtual {v1}, LA/b0;->j()LF0/y;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v1}, LA/b0;->g()LY/c;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-static {p1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    iget-wide v4, p1, LY/c;->a:J

    .line 135
    .line 136
    const/4 v6, 0x0

    .line 137
    const/4 v7, 0x0

    .line 138
    const/4 v9, 0x1

    .line 139
    move-object v2, v1

    .line 140
    invoke-static/range {v2 .. v9}, LA/b0;->a(LA/b0;LF0/y;JZZLA/s;Z)J

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_2
    iget-object v0, v1, LA/b0;->m:Ljava/lang/Integer;

    .line 145
    .line 146
    if-eqz v0, :cond_3

    .line 147
    .line 148
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    goto :goto_0

    .line 153
    :cond_3
    iget-wide v2, v1, LA/b0;->l:J

    .line 154
    .line 155
    invoke-virtual {p1, v2, v3, p2}, Lw/p0;->b(JZ)I

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    :goto_0
    invoke-virtual {v1}, LA/b0;->g()LY/c;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    iget-wide v2, v2, LY/c;->a:J

    .line 167
    .line 168
    invoke-virtual {p1, v2, v3, p2}, Lw/p0;->b(JZ)I

    .line 169
    .line 170
    .line 171
    move-result p1

    .line 172
    iget-object v2, v1, LA/b0;->m:Ljava/lang/Integer;

    .line 173
    .line 174
    if-nez v2, :cond_4

    .line 175
    .line 176
    if-ne v0, p1, :cond_4

    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_4
    invoke-virtual {v1}, LA/b0;->j()LF0/y;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    invoke-virtual {v1}, LA/b0;->g()LY/c;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    invoke-static {p1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    const/4 v6, 0x0

    .line 191
    const/4 v7, 0x0

    .line 192
    iget-wide v4, p1, LY/c;->a:J

    .line 193
    .line 194
    const/4 v9, 0x1

    .line 195
    move-object v2, v1

    .line 196
    invoke-static/range {v2 .. v9}, LA/b0;->a(LA/b0;LF0/y;JZZLA/s;Z)J

    .line 197
    .line 198
    .line 199
    :goto_1
    sget p1, Lz0/F;->c:I

    .line 200
    .line 201
    :cond_5
    invoke-virtual {v1, p2}, LA/b0;->p(Z)V

    .line 202
    .line 203
    .line 204
    :cond_6
    :goto_2
    return-void

    .line 205
    :pswitch_0
    iget-object v1, p0, LA/X;->b:LA/b0;

    .line 206
    .line 207
    iget-wide v2, v1, LA/b0;->n:J

    .line 208
    .line 209
    invoke-static {v2, v3, p1, p2}, LY/c;->h(JJ)J

    .line 210
    .line 211
    .line 212
    move-result-wide p1

    .line 213
    iput-wide p1, v1, LA/b0;->n:J

    .line 214
    .line 215
    iget-object p1, v1, LA/b0;->d:Lw/Q;

    .line 216
    .line 217
    if-eqz p1, :cond_a

    .line 218
    .line 219
    invoke-virtual {p1}, Lw/Q;->d()Lw/p0;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    if-eqz p1, :cond_a

    .line 224
    .line 225
    iget-wide v2, v1, LA/b0;->l:J

    .line 226
    .line 227
    iget-wide v4, v1, LA/b0;->n:J

    .line 228
    .line 229
    invoke-static {v2, v3, v4, v5}, LY/c;->h(JJ)J

    .line 230
    .line 231
    .line 232
    move-result-wide v2

    .line 233
    new-instance p2, LY/c;

    .line 234
    .line 235
    invoke-direct {p2, v2, v3}, LY/c;-><init>(J)V

    .line 236
    .line 237
    .line 238
    iget-object v2, v1, LA/b0;->p:LG/j0;

    .line 239
    .line 240
    invoke-virtual {v2, p2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    iget-object p2, v1, LA/b0;->b:LD/N;

    .line 244
    .line 245
    invoke-virtual {v1}, LA/b0;->g()LY/c;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    iget-wide v2, v2, LY/c;->a:J

    .line 253
    .line 254
    invoke-virtual {p1, v2, v3, v0}, Lw/p0;->b(JZ)I

    .line 255
    .line 256
    .line 257
    move-result p1

    .line 258
    invoke-virtual {p2, p1}, LD/N;->b(I)I

    .line 259
    .line 260
    .line 261
    invoke-static {p1, p1}, LY/f;->e(II)J

    .line 262
    .line 263
    .line 264
    move-result-wide p1

    .line 265
    invoke-virtual {v1}, LA/b0;->j()LF0/y;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    iget-wide v2, v0, LF0/y;->b:J

    .line 270
    .line 271
    invoke-static {p1, p2, v2, v3}, Lz0/F;->a(JJ)Z

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    if-eqz v0, :cond_7

    .line 276
    .line 277
    goto :goto_4

    .line 278
    :cond_7
    iget-object v0, v1, LA/b0;->d:Lw/Q;

    .line 279
    .line 280
    if-eqz v0, :cond_8

    .line 281
    .line 282
    iget-object v0, v0, Lw/Q;->q:LG/j0;

    .line 283
    .line 284
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    check-cast v0, Ljava/lang/Boolean;

    .line 289
    .line 290
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 291
    .line 292
    .line 293
    move-result v0

    .line 294
    if-nez v0, :cond_8

    .line 295
    .line 296
    goto :goto_3

    .line 297
    :cond_8
    iget-object v0, v1, LA/b0;->h:Lg0/a;

    .line 298
    .line 299
    if-eqz v0, :cond_9

    .line 300
    .line 301
    check-cast v0, Lg0/b;

    .line 302
    .line 303
    invoke-virtual {v0}, Lg0/b;->a()V

    .line 304
    .line 305
    .line 306
    :cond_9
    :goto_3
    iget-object v0, v1, LA/b0;->c:LD1/j;

    .line 307
    .line 308
    invoke-virtual {v1}, LA/b0;->j()LF0/y;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    iget-object v1, v1, LF0/y;->a:Lz0/f;

    .line 313
    .line 314
    invoke-static {v1, p1, p2}, LA/b0;->c(Lz0/f;J)LF0/y;

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    :cond_a
    :goto_4
    return-void

    .line 322
    nop

    .line 323
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final e()V
    .locals 1

    .line 1
    iget v0, p0, LA/X;->a:I

    return-void
.end method

.method public i()V
    .locals 6

    .line 1
    iget-object v0, p0, LA/X;->b:LA/b0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, v0, LA/b0;->o:LG/j0;

    .line 5
    .line 6
    invoke-virtual {v2, v1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v2, v0, LA/b0;->p:LG/j0;

    .line 10
    .line 11
    invoke-virtual {v2, v1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-virtual {v0, v2}, LA/b0;->p(Z)V

    .line 16
    .line 17
    .line 18
    iput-object v1, v0, LA/b0;->m:Ljava/lang/Integer;

    .line 19
    .line 20
    invoke-virtual {v0}, LA/b0;->j()LF0/y;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-wide v3, v1, LF0/y;->b:J

    .line 25
    .line 26
    invoke-static {v3, v4}, Lz0/F;->b(J)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    sget-object v3, Lw/G;->f:Lw/G;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    sget-object v3, Lw/G;->e:Lw/G;

    .line 36
    .line 37
    :goto_0
    invoke-virtual {v0, v3}, LA/b0;->n(Lw/G;)V

    .line 38
    .line 39
    .line 40
    iget-object v3, v0, LA/b0;->d:Lw/Q;

    .line 41
    .line 42
    const/4 v4, 0x0

    .line 43
    if-nez v3, :cond_1

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_1
    if-nez v1, :cond_2

    .line 47
    .line 48
    invoke-static {v0, v2}, La/a;->I(LA/b0;Z)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-eqz v5, :cond_2

    .line 53
    .line 54
    move v5, v2

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    move v5, v4

    .line 57
    :goto_1
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    iget-object v3, v3, Lw/Q;->m:LG/j0;

    .line 62
    .line 63
    invoke-virtual {v3, v5}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :goto_2
    iget-object v3, v0, LA/b0;->d:Lw/Q;

    .line 67
    .line 68
    if-nez v3, :cond_3

    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_3
    if-nez v1, :cond_4

    .line 72
    .line 73
    invoke-static {v0, v4}, La/a;->I(LA/b0;Z)Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-eqz v5, :cond_4

    .line 78
    .line 79
    move v5, v2

    .line 80
    goto :goto_3

    .line 81
    :cond_4
    move v5, v4

    .line 82
    :goto_3
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    iget-object v3, v3, Lw/Q;->n:LG/j0;

    .line 87
    .line 88
    invoke-virtual {v3, v5}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :goto_4
    iget-object v3, v0, LA/b0;->d:Lw/Q;

    .line 92
    .line 93
    if-nez v3, :cond_5

    .line 94
    .line 95
    goto :goto_6

    .line 96
    :cond_5
    if-eqz v1, :cond_6

    .line 97
    .line 98
    invoke-static {v0, v2}, La/a;->I(LA/b0;Z)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_6

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_6
    move v2, v4

    .line 106
    :goto_5
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iget-object v1, v3, Lw/Q;->o:LG/j0;

    .line 111
    .line 112
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :goto_6
    return-void
.end method

.method public final onCancel()V
    .locals 1

    .line 1
    iget v0, p0, LA/X;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LA/X;->i()V

    .line 7
    .line 8
    .line 9
    :pswitch_0
    return-void

    .line 10
    nop

    .line 11
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
