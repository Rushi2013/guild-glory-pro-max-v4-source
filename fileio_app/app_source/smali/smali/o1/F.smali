.class public final Lo1/F;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Z)V
    .locals 0

    .line 1
    iput p1, p0, Lo1/F;->d:I

    iput-object p2, p0, Lo1/F;->f:Ljava/lang/Object;

    iput-boolean p3, p0, Lo1/F;->e:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lo1/F;->d:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object/from16 v23, p1

    .line 9
    .line 10
    check-cast v23, LG/p;

    .line 11
    .line 12
    move-object/from16 v1, p2

    .line 13
    .line 14
    check-cast v1, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    and-int/lit8 v1, v1, 0x3

    .line 21
    .line 22
    const/4 v2, 0x2

    .line 23
    if-ne v1, v2, :cond_1

    .line 24
    .line 25
    invoke-virtual/range {v23 .. v23}, LG/p;->B()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual/range {v23 .. v23}, LG/p;->P()V

    .line 33
    .line 34
    .line 35
    goto :goto_5

    .line 36
    :cond_1
    :goto_0
    iget-boolean v1, v0, Lo1/F;->e:Z

    .line 37
    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    sget-wide v2, Lq1/h;->g:J

    .line 41
    .line 42
    :goto_1
    move-wide v4, v2

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    sget-wide v2, Lq1/h;->c:J

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :goto_2
    const-wide/high16 v2, 0x402d000000000000L    # 14.5

    .line 48
    .line 49
    invoke-static {v2, v3}, LF1/a;->N(D)J

    .line 50
    .line 51
    .line 52
    move-result-wide v6

    .line 53
    if-eqz v1, :cond_3

    .line 54
    .line 55
    sget-object v1, LE0/l;->i:LE0/l;

    .line 56
    .line 57
    :goto_3
    move-object v9, v1

    .line 58
    goto :goto_4

    .line 59
    :cond_3
    sget-object v1, LE0/l;->f:LE0/l;

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :goto_4
    const/16 v22, 0x0

    .line 63
    .line 64
    const/16 v24, 0xc00

    .line 65
    .line 66
    iget-object v1, v0, Lo1/F;->f:Ljava/lang/Object;

    .line 67
    .line 68
    move-object v2, v1

    .line 69
    check-cast v2, Ljava/lang/String;

    .line 70
    .line 71
    const/4 v3, 0x0

    .line 72
    const/4 v8, 0x0

    .line 73
    const/4 v10, 0x0

    .line 74
    const-wide/16 v11, 0x0

    .line 75
    .line 76
    const/4 v13, 0x0

    .line 77
    const/4 v14, 0x0

    .line 78
    const-wide/16 v15, 0x0

    .line 79
    .line 80
    const/16 v17, 0x0

    .line 81
    .line 82
    const/16 v18, 0x0

    .line 83
    .line 84
    const/16 v19, 0x0

    .line 85
    .line 86
    const/16 v20, 0x0

    .line 87
    .line 88
    const/16 v21, 0x0

    .line 89
    .line 90
    const/16 v25, 0x0

    .line 91
    .line 92
    const v26, 0x1ffd2

    .line 93
    .line 94
    .line 95
    invoke-static/range {v2 .. v26}, LD/C0;->b(Ljava/lang/String;LS/q;JJLE0/j;LE0/l;LE0/r;JLK0/h;LK0/g;JIZIILkotlin/jvm/functions/Function1;Lz0/G;LG/p;III)V

    .line 96
    .line 97
    .line 98
    :goto_5
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 99
    .line 100
    return-object v1

    .line 101
    :pswitch_0
    move-object/from16 v23, p1

    .line 102
    .line 103
    check-cast v23, LG/p;

    .line 104
    .line 105
    move-object/from16 v1, p2

    .line 106
    .line 107
    check-cast v1, Ljava/lang/Number;

    .line 108
    .line 109
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    and-int/lit8 v1, v1, 0x3

    .line 114
    .line 115
    const/4 v2, 0x2

    .line 116
    if-ne v1, v2, :cond_5

    .line 117
    .line 118
    invoke-virtual/range {v23 .. v23}, LG/p;->B()Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-nez v1, :cond_4

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :cond_4
    invoke-virtual/range {v23 .. v23}, LG/p;->P()V

    .line 126
    .line 127
    .line 128
    goto :goto_9

    .line 129
    :cond_5
    :goto_6
    iget-object v1, v0, Lo1/F;->f:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v1, Lq1/i;

    .line 132
    .line 133
    iget v2, v1, Lq1/i;->m:I

    .line 134
    .line 135
    new-instance v3, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v2, "/"

    .line 144
    .line 145
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    iget v1, v1, Lq1/i;->n:I

    .line 149
    .line 150
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v1, " READY"

    .line 154
    .line 155
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    iget-boolean v1, v0, Lo1/F;->e:Z

    .line 163
    .line 164
    if-eqz v1, :cond_6

    .line 165
    .line 166
    sget-wide v3, Lq1/h;->j:J

    .line 167
    .line 168
    :goto_7
    move-wide v4, v3

    .line 169
    goto :goto_8

    .line 170
    :cond_6
    sget-wide v3, Lq1/h;->e:J

    .line 171
    .line 172
    goto :goto_7

    .line 173
    :goto_8
    const/16 v1, 0xb

    .line 174
    .line 175
    invoke-static {v1}, LF1/a;->O(I)J

    .line 176
    .line 177
    .line 178
    move-result-wide v6

    .line 179
    sget-object v9, LE0/l;->i:LE0/l;

    .line 180
    .line 181
    const-wide/high16 v10, 0x3fe0000000000000L    # 0.5

    .line 182
    .line 183
    invoke-static {v10, v11}, LF1/a;->N(D)J

    .line 184
    .line 185
    .line 186
    move-result-wide v11

    .line 187
    sget-object v1, LS/n;->a:LS/n;

    .line 188
    .line 189
    const/16 v3, 0xa

    .line 190
    .line 191
    int-to-float v3, v3

    .line 192
    const/4 v8, 0x6

    .line 193
    int-to-float v8, v8

    .line 194
    invoke-static {v1, v3, v8}, Landroidx/compose/foundation/layout/b;->j(LS/q;FF)LS/q;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    const/16 v25, 0x0

    .line 199
    .line 200
    const v26, 0x1ff50

    .line 201
    .line 202
    .line 203
    const/4 v8, 0x0

    .line 204
    const/4 v10, 0x0

    .line 205
    const/4 v13, 0x0

    .line 206
    const/4 v14, 0x0

    .line 207
    const-wide/16 v15, 0x0

    .line 208
    .line 209
    const/16 v17, 0x0

    .line 210
    .line 211
    const/16 v18, 0x0

    .line 212
    .line 213
    const/16 v19, 0x0

    .line 214
    .line 215
    const/16 v20, 0x0

    .line 216
    .line 217
    const/16 v21, 0x0

    .line 218
    .line 219
    const/16 v22, 0x0

    .line 220
    .line 221
    const v24, 0xc30c30

    .line 222
    .line 223
    .line 224
    invoke-static/range {v2 .. v26}, LD/C0;->b(Ljava/lang/String;LS/q;JJLE0/j;LE0/l;LE0/r;JLK0/h;LK0/g;JIZIILkotlin/jvm/functions/Function1;Lz0/G;LG/p;III)V

    .line 225
    .line 226
    .line 227
    :goto_9
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 228
    .line 229
    return-object v1

    .line 230
    nop

    .line 231
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
