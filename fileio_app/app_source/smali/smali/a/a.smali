.class public abstract La/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:LA/Z;

.field public static b:LZ/c;

.field public static c:Lb0/b;

.field public static d:Lf0/e;

.field public static e:Lf0/e;

.field public static f:Lf0/e;

.field public static g:Lf0/e;

.field public static h:Lf0/e;


# direct methods
.method public static A()LE0/l;
    .locals 1

    .line 1
    sget-object v0, LE0/l;->i:LE0/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final B()Lf0/e;
    .locals 11

    .line 1
    sget-object v0, La/a;->e:Lf0/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lf0/d;

    .line 7
    .line 8
    const-string v1, "Rounded.CloudDone"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Lf0/d;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget v1, Lf0/y;->a:I

    .line 14
    .line 15
    new-instance v1, LZ/Q;

    .line 16
    .line 17
    sget-wide v2, LZ/t;->b:J

    .line 18
    .line 19
    invoke-direct {v1, v2, v3}, LZ/Q;-><init>(J)V

    .line 20
    .line 21
    .line 22
    new-instance v2, LG/R0;

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    invoke-direct {v2, v3}, LG/R0;-><init>(I)V

    .line 26
    .line 27
    .line 28
    const v3, 0x419acccd    # 19.35f

    .line 29
    .line 30
    .line 31
    const v4, 0x4120a3d7    # 10.04f

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, v3, v4}, LG/R0;->h(FF)V

    .line 35
    .line 36
    .line 37
    const v7, 0x417a3d71    # 15.64f

    .line 38
    .line 39
    .line 40
    const/high16 v8, 0x40800000    # 4.0f

    .line 41
    .line 42
    const v5, 0x41955c29    # 18.67f

    .line 43
    .line 44
    .line 45
    const v6, 0x40d2e148    # 6.59f

    .line 46
    .line 47
    .line 48
    const/high16 v9, 0x41400000    # 12.0f

    .line 49
    .line 50
    const/high16 v10, 0x40800000    # 4.0f

    .line 51
    .line 52
    move-object v4, v2

    .line 53
    invoke-virtual/range {v4 .. v10}, LG/R0;->b(FFFFFF)V

    .line 54
    .line 55
    .line 56
    const v7, 0x40d33333    # 6.6f

    .line 57
    .line 58
    .line 59
    const v8, 0x40b47ae1    # 5.64f

    .line 60
    .line 61
    .line 62
    const v5, 0x4111c28f    # 9.11f

    .line 63
    .line 64
    .line 65
    const/high16 v6, 0x40800000    # 4.0f

    .line 66
    .line 67
    const v9, 0x40ab3333    # 5.35f

    .line 68
    .line 69
    .line 70
    const v10, 0x4100a3d7    # 8.04f

    .line 71
    .line 72
    .line 73
    invoke-virtual/range {v4 .. v10}, LG/R0;->b(FFFFFF)V

    .line 74
    .line 75
    .line 76
    const/4 v7, 0x0

    .line 77
    const v8, 0x412e8f5c    # 10.91f

    .line 78
    .line 79
    .line 80
    const v5, 0x4015c28f    # 2.34f

    .line 81
    .line 82
    .line 83
    const v6, 0x4105c28f    # 8.36f

    .line 84
    .line 85
    .line 86
    const/4 v9, 0x0

    .line 87
    const/high16 v10, 0x41600000    # 14.0f

    .line 88
    .line 89
    invoke-virtual/range {v4 .. v10}, LG/R0;->b(FFFFFF)V

    .line 90
    .line 91
    .line 92
    const v7, 0x402c28f6    # 2.69f

    .line 93
    .line 94
    .line 95
    const/high16 v8, 0x40c00000    # 6.0f

    .line 96
    .line 97
    const/4 v5, 0x0

    .line 98
    const v6, 0x4053d70a    # 3.31f

    .line 99
    .line 100
    .line 101
    const/high16 v9, 0x40c00000    # 6.0f

    .line 102
    .line 103
    const/high16 v10, 0x40c00000    # 6.0f

    .line 104
    .line 105
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 106
    .line 107
    .line 108
    const/high16 v3, 0x41500000    # 13.0f

    .line 109
    .line 110
    invoke-virtual {v2, v3}, LG/R0;->e(F)V

    .line 111
    .line 112
    .line 113
    const/high16 v7, 0x40a00000    # 5.0f

    .line 114
    .line 115
    const v8, -0x3ff0a3d7    # -2.24f

    .line 116
    .line 117
    .line 118
    const v5, 0x4030a3d7    # 2.76f

    .line 119
    .line 120
    .line 121
    const/4 v6, 0x0

    .line 122
    const/high16 v9, 0x40a00000    # 5.0f

    .line 123
    .line 124
    const/high16 v10, -0x3f600000    # -5.0f

    .line 125
    .line 126
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 127
    .line 128
    .line 129
    const v7, -0x3ffccccd    # -2.05f

    .line 130
    .line 131
    .line 132
    const v8, -0x3f670a3d    # -4.78f

    .line 133
    .line 134
    .line 135
    const/4 v5, 0x0

    .line 136
    const v6, -0x3fd70a3d    # -2.64f

    .line 137
    .line 138
    .line 139
    const v9, -0x3f6b3333    # -4.65f

    .line 140
    .line 141
    .line 142
    const v10, -0x3f6147ae    # -4.96f

    .line 143
    .line 144
    .line 145
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v2}, LG/R0;->a()V

    .line 149
    .line 150
    .line 151
    const v3, 0x412b5c29    # 10.71f

    .line 152
    .line 153
    .line 154
    const v4, 0x418251ec    # 16.29f

    .line 155
    .line 156
    .line 157
    invoke-virtual {v2, v3, v4}, LG/R0;->h(FF)V

    .line 158
    .line 159
    .line 160
    const v7, -0x407d70a4    # -1.02f

    .line 161
    .line 162
    .line 163
    const v8, 0x3ec7ae14    # 0.39f

    .line 164
    .line 165
    .line 166
    const v5, -0x413851ec    # -0.39f

    .line 167
    .line 168
    .line 169
    const v6, 0x3ec7ae14    # 0.39f

    .line 170
    .line 171
    .line 172
    const v9, -0x404b851f    # -1.41f

    .line 173
    .line 174
    .line 175
    const/4 v10, 0x0

    .line 176
    move-object v4, v2

    .line 177
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 178
    .line 179
    .line 180
    const v3, 0x40e66666    # 7.2f

    .line 181
    .line 182
    .line 183
    const v4, 0x41633333    # 14.2f

    .line 184
    .line 185
    .line 186
    invoke-virtual {v2, v3, v4}, LG/R0;->f(FF)V

    .line 187
    .line 188
    .line 189
    const v7, -0x413851ec    # -0.39f

    .line 190
    .line 191
    .line 192
    const v8, -0x407d70a4    # -1.02f

    .line 193
    .line 194
    .line 195
    const v6, -0x413851ec    # -0.39f

    .line 196
    .line 197
    .line 198
    const/4 v9, 0x0

    .line 199
    const v10, -0x404b851f    # -1.41f

    .line 200
    .line 201
    .line 202
    move-object v4, v2

    .line 203
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 204
    .line 205
    .line 206
    const v7, 0x3f828f5c    # 1.02f

    .line 207
    .line 208
    .line 209
    const v8, -0x413851ec    # -0.39f

    .line 210
    .line 211
    .line 212
    const v5, 0x3ec7ae14    # 0.39f

    .line 213
    .line 214
    .line 215
    const v9, 0x3fb47ae1    # 1.41f

    .line 216
    .line 217
    .line 218
    const/4 v10, 0x0

    .line 219
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 220
    .line 221
    .line 222
    const/high16 v3, 0x41200000    # 10.0f

    .line 223
    .line 224
    const v4, 0x4162e148    # 14.18f

    .line 225
    .line 226
    .line 227
    invoke-virtual {v2, v3, v4}, LG/R0;->f(FF)V

    .line 228
    .line 229
    .line 230
    const v3, 0x408f5c29    # 4.48f

    .line 231
    .line 232
    .line 233
    const v4, -0x3f70a3d7    # -4.48f

    .line 234
    .line 235
    .line 236
    invoke-virtual {v2, v3, v4}, LG/R0;->g(FF)V

    .line 237
    .line 238
    .line 239
    move-object v4, v2

    .line 240
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 241
    .line 242
    .line 243
    const v7, 0x3ec7ae14    # 0.39f

    .line 244
    .line 245
    .line 246
    const v8, 0x3f828f5c    # 1.02f

    .line 247
    .line 248
    .line 249
    const v6, 0x3ec7ae14    # 0.39f

    .line 250
    .line 251
    .line 252
    const/4 v9, 0x0

    .line 253
    const v10, 0x3fb47ae1    # 1.41f

    .line 254
    .line 255
    .line 256
    invoke-virtual/range {v4 .. v10}, LG/R0;->c(FFFFFF)V

    .line 257
    .line 258
    .line 259
    const v3, -0x3f5a3d71    # -5.18f

    .line 260
    .line 261
    .line 262
    const v4, 0x40a5c28f    # 5.18f

    .line 263
    .line 264
    .line 265
    invoke-virtual {v2, v3, v4}, LG/R0;->g(FF)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v2}, LG/R0;->a()V

    .line 269
    .line 270
    .line 271
    iget-object v2, v2, LG/R0;->d:Ljava/util/ArrayList;

    .line 272
    .line 273
    invoke-static {v0, v2, v1}, Lf0/d;->a(Lf0/d;Ljava/util/ArrayList;LZ/Q;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v0}, Lf0/d;->b()Lf0/e;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    sput-object v0, La/a;->e:Lf0/e;

    .line 281
    .line 282
    return-object v0
.end method

.method public static final C(LD1/e;)Ljava/lang/Class;
    .locals 1

    .line 1
    invoke-interface {p0}, LD1/d;->a()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>"

    .line 6
    .line 7
    invoke-static {p0, v0}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public static final D(LJ1/b;)Ljava/lang/Class;
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p0, LD1/d;

    .line 7
    .line 8
    invoke-interface {p0}, LD1/d;->a()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    sparse-switch v1, :sswitch_data_0

    .line 28
    .line 29
    .line 30
    goto/16 :goto_0

    .line 31
    .line 32
    :sswitch_0
    const-string v1, "short"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    goto/16 :goto_0

    .line 41
    .line 42
    :cond_1
    const-class p0, Ljava/lang/Short;

    .line 43
    .line 44
    goto/16 :goto_0

    .line 45
    .line 46
    :sswitch_1
    const-string v1, "float"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_2

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    const-class p0, Ljava/lang/Float;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :sswitch_2
    const-string v1, "boolean"

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_3

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    const-class p0, Ljava/lang/Boolean;

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :sswitch_3
    const-string v1, "void"

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_4

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_4
    const-class p0, Ljava/lang/Void;

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :sswitch_4
    const-string v1, "long"

    .line 83
    .line 84
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-nez v0, :cond_5

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_5
    const-class p0, Ljava/lang/Long;

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :sswitch_5
    const-string v1, "char"

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-nez v0, :cond_6

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_6
    const-class p0, Ljava/lang/Character;

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :sswitch_6
    const-string v1, "byte"

    .line 107
    .line 108
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-nez v0, :cond_7

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_7
    const-class p0, Ljava/lang/Byte;

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :sswitch_7
    const-string v1, "int"

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-nez v0, :cond_8

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_8
    const-class p0, Ljava/lang/Integer;

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :sswitch_8
    const-string v1, "double"

    .line 131
    .line 132
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-nez v0, :cond_9

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_9
    const-class p0, Ljava/lang/Double;

    .line 140
    .line 141
    :goto_0
    return-object p0

    .line 142
    nop

    .line 143
    :sswitch_data_0
    .sparse-switch
        -0x4f08842f -> :sswitch_8
        0x197ef -> :sswitch_7
        0x2e6108 -> :sswitch_6
        0x2e9356 -> :sswitch_5
        0x32c67c -> :sswitch_4
        0x375194 -> :sswitch_3
        0x3db6c28 -> :sswitch_2
        0x5d0225c -> :sswitch_1
        0x685847c -> :sswitch_0
    .end sparse-switch
.end method

.method public static E()LE0/l;
    .locals 1

    .line 1
    sget-object v0, LE0/l;->g:LE0/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final F(Lz0/D;I)LK0/f;
    .locals 3

    .line 1
    iget-object v0, p0, Lz0/D;->a:Lz0/C;

    .line 2
    .line 3
    iget-object v1, v0, Lz0/C;->a:Lz0/f;

    .line 4
    .line 5
    iget-object v1, v1, Lz0/f;->a:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0, p1}, Lz0/D;->e(I)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    add-int/lit8 v2, p1, -0x1

    .line 21
    .line 22
    invoke-virtual {p0, v2}, Lz0/D;->e(I)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eq v1, v2, :cond_2

    .line 27
    .line 28
    :cond_1
    iget-object v0, v0, Lz0/C;->a:Lz0/f;

    .line 29
    .line 30
    iget-object v0, v0, Lz0/f;->a:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eq p1, v0, :cond_3

    .line 37
    .line 38
    add-int/lit8 v0, p1, 0x1

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Lz0/D;->e(I)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eq v1, v0, :cond_2

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-virtual {p0, p1}, Lz0/D;->a(I)LK0/f;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    :goto_0
    invoke-virtual {p0, p1}, Lz0/D;->i(I)LK0/f;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    :goto_1
    return-object p0
.end method

.method public static final G(II)I
    .locals 0

    .line 1
    shr-int/2addr p0, p1

    .line 2
    and-int/lit8 p0, p0, 0x1f

    .line 3
    .line 4
    return p0
.end method

.method public static H(I)Z
    .locals 1

    .line 1
    invoke-static {p0}, Ljava/lang/Character;->getType(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/16 v0, 0x17

    .line 6
    .line 7
    if-eq p0, v0, :cond_1

    .line 8
    .line 9
    const/16 v0, 0x14

    .line 10
    .line 11
    if-eq p0, v0, :cond_1

    .line 12
    .line 13
    const/16 v0, 0x16

    .line 14
    .line 15
    if-eq p0, v0, :cond_1

    .line 16
    .line 17
    const/16 v0, 0x1e

    .line 18
    .line 19
    if-eq p0, v0, :cond_1

    .line 20
    .line 21
    const/16 v0, 0x1d

    .line 22
    .line 23
    if-eq p0, v0, :cond_1

    .line 24
    .line 25
    const/16 v0, 0x18

    .line 26
    .line 27
    if-eq p0, v0, :cond_1

    .line 28
    .line 29
    const/16 v0, 0x15

    .line 30
    .line 31
    if-ne p0, v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 37
    :goto_1
    return p0
.end method

.method public static final I(LA/b0;Z)Z
    .locals 4

    .line 1
    iget-object v0, p0, LA/b0;->d:Lw/Q;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lw/Q;->c()Lo0/p;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-static {v0}, Li0/c;->K(Lo0/p;)LY/e;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p0, p1}, LA/b0;->i(Z)J

    .line 17
    .line 18
    .line 19
    move-result-wide p0

    .line 20
    invoke-static {p0, p1}, LY/c;->d(J)F

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    iget v3, v0, LY/e;->a:F

    .line 25
    .line 26
    cmpg-float v3, v3, v2

    .line 27
    .line 28
    if-gtz v3, :cond_0

    .line 29
    .line 30
    iget v3, v0, LY/e;->c:F

    .line 31
    .line 32
    cmpg-float v2, v2, v3

    .line 33
    .line 34
    if-gtz v2, :cond_0

    .line 35
    .line 36
    invoke-static {p0, p1}, LY/c;->e(J)F

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    iget p1, v0, LY/e;->b:F

    .line 41
    .line 42
    cmpg-float p1, p1, p0

    .line 43
    .line 44
    if-gtz p1, :cond_0

    .line 45
    .line 46
    iget p1, v0, LY/e;->d:F

    .line 47
    .line 48
    cmpg-float p0, p0, p1

    .line 49
    .line 50
    if-gtz p0, :cond_0

    .line 51
    .line 52
    const/4 v1, 0x1

    .line 53
    :cond_0
    return v1
.end method

.method public static final J(FJ)J
    .locals 1

    .line 1
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    const/high16 v0, 0x3f800000    # 1.0f

    .line 8
    .line 9
    cmpl-float v0, p0, v0

    .line 10
    .line 11
    if-ltz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {p1, p2}, LZ/t;->d(J)F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    mul-float/2addr v0, p0

    .line 19
    invoke-static {v0, p1, p2}, LZ/t;->b(FJ)J

    .line 20
    .line 21
    .line 22
    move-result-wide p1

    .line 23
    :cond_1
    :goto_0
    return-wide p1
.end method

.method public static final K(J)J
    .locals 4

    .line 1
    invoke-static {p0, p1}, LY/c;->d(J)F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {p0, p1}, LY/c;->e(J)F

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    int-to-long v0, v0

    .line 18
    const/16 p1, 0x20

    .line 19
    .line 20
    shl-long/2addr v0, p1

    .line 21
    int-to-long p0, p0

    .line 22
    const-wide v2, 0xffffffffL

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    and-long/2addr p0, v2

    .line 28
    or-long/2addr p0, v0

    .line 29
    return-wide p0
.end method

.method public static final L(LR1/r;LR1/r;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    :try_start_0
    invoke-static {v0, p2}, LD1/w;->d(ILjava/lang/Object;)V

    .line 3
    .line 4
    .line 5
    invoke-interface {p2, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    new-instance p2, LM1/m;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-direct {p2, p1, v0}, LM1/m;-><init>(Ljava/lang/Throwable;Z)V

    .line 15
    .line 16
    .line 17
    move-object p1, p2

    .line 18
    :goto_0
    sget-object p2, Lw1/a;->d:Lw1/a;

    .line 19
    .line 20
    if-ne p1, p2, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    invoke-virtual {p0, p1}, LM1/d0;->V(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    sget-object p1, LM1/x;->e:LR1/u;

    .line 28
    .line 29
    if-ne p0, p1, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    instance-of p1, p0, LM1/m;

    .line 33
    .line 34
    if-nez p1, :cond_2

    .line 35
    .line 36
    invoke-static {p0}, LM1/x;->u(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    :goto_1
    return-object p2

    .line 41
    :cond_2
    check-cast p0, LM1/m;

    .line 42
    .line 43
    iget-object p0, p0, LM1/m;->a:Ljava/lang/Throwable;

    .line 44
    .line 45
    throw p0
.end method

.method public static M(LI1/d;)LI1/b;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LI1/b;->f:I

    .line 7
    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, -0x2

    .line 13
    :goto_0
    new-instance v1, LI1/b;

    .line 14
    .line 15
    iget v2, p0, LI1/b;->d:I

    .line 16
    .line 17
    iget p0, p0, LI1/b;->e:I

    .line 18
    .line 19
    invoke-direct {v1, v2, p0, v0}, LI1/b;-><init>(III)V

    .line 20
    .line 21
    .line 22
    return-object v1
.end method

.method public static final N(LF0/y;)Landroid/view/inputmethod/ExtractedText;
    .locals 5

    .line 1
    new-instance v0, Landroid/view/inputmethod/ExtractedText;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/view/inputmethod/ExtractedText;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LF0/y;->a:Lz0/f;

    .line 7
    .line 8
    iget-object v1, v1, Lz0/f;->a:Ljava/lang/String;

    .line 9
    .line 10
    iput-object v1, v0, Landroid/view/inputmethod/ExtractedText;->text:Ljava/lang/CharSequence;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    iput v2, v0, Landroid/view/inputmethod/ExtractedText;->startOffset:I

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->partialEndOffset:I

    .line 20
    .line 21
    const/4 v1, -0x1

    .line 22
    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->partialStartOffset:I

    .line 23
    .line 24
    iget-wide v3, p0, LF0/y;->b:J

    .line 25
    .line 26
    invoke-static {v3, v4}, Lz0/F;->e(J)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->selectionStart:I

    .line 31
    .line 32
    invoke-static {v3, v4}, Lz0/F;->d(J)I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iput v1, v0, Landroid/view/inputmethod/ExtractedText;->selectionEnd:I

    .line 37
    .line 38
    iget-object p0, p0, LF0/y;->a:Lz0/f;

    .line 39
    .line 40
    iget-object p0, p0, Lz0/f;->a:Ljava/lang/String;

    .line 41
    .line 42
    const-string v1, "<this>"

    .line 43
    .line 44
    invoke-static {p0, v1}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const/4 v1, 0x2

    .line 48
    const/16 v3, 0xa

    .line 49
    .line 50
    invoke-static {p0, v3, v2, v2, v1}, LL1/g;->u0(Ljava/lang/CharSequence;CIZI)I

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    const/4 v1, 0x1

    .line 55
    if-ltz p0, :cond_0

    .line 56
    .line 57
    move v2, v1

    .line 58
    :cond_0
    xor-int/lit8 p0, v2, 0x1

    .line 59
    .line 60
    iput p0, v0, Landroid/view/inputmethod/ExtractedText;->flags:I

    .line 61
    .line 62
    return-object v0
.end method

.method public static O(II)LI1/d;
    .locals 2

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    if-gt p1, v0, :cond_0

    .line 4
    .line 5
    sget-object p0, LI1/d;->g:LI1/d;

    .line 6
    .line 7
    sget-object p0, LI1/d;->g:LI1/d;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, LI1/d;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    sub-int/2addr p1, v1

    .line 14
    invoke-direct {v0, p0, p1, v1}, LI1/b;-><init>(III)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public static final a(FF)J
    .locals 4

    .line 1
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    int-to-long v0, p0

    .line 6
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    int-to-long p0, p0

    .line 11
    const/16 v2, 0x20

    .line 12
    .line 13
    shl-long/2addr v0, v2

    .line 14
    const-wide v2, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long/2addr p0, v2

    .line 20
    or-long/2addr p0, v0

    .line 21
    sget v0, LY/a;->b:I

    .line 22
    .line 23
    return-wide p0
.end method

.method public static b()LL0/c;
    .locals 2

    .line 1
    new-instance v0, LL0/c;

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    invoke-direct {v0, v1, v1}, LL0/c;-><init>(FF)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static final c(Lkotlin/jvm/functions/Function0;LO0/w;LO/o;LG/p;I)V
    .locals 21

    .line 1
    move-object/from16 v6, p3

    .line 2
    .line 3
    move/from16 v7, p4

    .line 4
    .line 5
    const v0, -0x792b3ec6

    .line 6
    .line 7
    .line 8
    invoke-virtual {v6, v0}, LG/p;->W(I)LG/p;

    .line 9
    .line 10
    .line 11
    and-int/lit8 v0, v7, 0x6

    .line 12
    .line 13
    move-object/from16 v15, p0

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v6, v15}, LG/p;->h(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v0, 0x2

    .line 26
    :goto_0
    or-int/2addr v0, v7

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move v0, v7

    .line 29
    :goto_1
    and-int/lit8 v1, v7, 0x30

    .line 30
    .line 31
    const/16 v14, 0x20

    .line 32
    .line 33
    move-object/from16 v13, p1

    .line 34
    .line 35
    if-nez v1, :cond_3

    .line 36
    .line 37
    invoke-virtual {v6, v13}, LG/p;->f(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    move v1, v14

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v1, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v0, v1

    .line 48
    :cond_3
    and-int/lit16 v1, v7, 0x180

    .line 49
    .line 50
    move-object/from16 v12, p2

    .line 51
    .line 52
    if-nez v1, :cond_5

    .line 53
    .line 54
    invoke-virtual {v6, v12}, LG/p;->h(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_4

    .line 59
    .line 60
    const/16 v1, 0x100

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_4
    const/16 v1, 0x80

    .line 64
    .line 65
    :goto_3
    or-int/2addr v0, v1

    .line 66
    :cond_5
    move v11, v0

    .line 67
    and-int/lit16 v0, v11, 0x93

    .line 68
    .line 69
    const/16 v1, 0x92

    .line 70
    .line 71
    if-ne v0, v1, :cond_7

    .line 72
    .line 73
    invoke-virtual/range {p3 .. p3}, LG/p;->B()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_6

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_6
    invoke-virtual/range {p3 .. p3}, LG/p;->P()V

    .line 81
    .line 82
    .line 83
    goto/16 :goto_a

    .line 84
    .line 85
    :cond_7
    :goto_4
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:LG/T0;

    .line 86
    .line 87
    invoke-virtual {v6, v0}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    move-object v10, v0

    .line 92
    check-cast v10, Landroid/view/View;

    .line 93
    .line 94
    sget-object v0, Lr0/m0;->f:LG/T0;

    .line 95
    .line 96
    invoke-virtual {v6, v0}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    move-object v9, v0

    .line 101
    check-cast v9, LL0/b;

    .line 102
    .line 103
    sget-object v0, Lr0/m0;->l:LG/T0;

    .line 104
    .line 105
    invoke-virtual {v6, v0}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    move-object v5, v0

    .line 110
    check-cast v5, LL0/k;

    .line 111
    .line 112
    invoke-static/range {p3 .. p3}, LG/d;->L(LG/p;)LG/n;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-static/range {p2 .. p3}, LG/d;->M(Ljava/lang/Object;LG/p;)LG/c0;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    const/4 v2, 0x0

    .line 121
    new-array v0, v2, [Ljava/lang/Object;

    .line 122
    .line 123
    sget-object v16, LO0/e;->f:LO0/e;

    .line 124
    .line 125
    const/16 v17, 0x6

    .line 126
    .line 127
    const/4 v1, 0x0

    .line 128
    const/16 v18, 0xc00

    .line 129
    .line 130
    move/from16 v19, v2

    .line 131
    .line 132
    move-object/from16 v2, v16

    .line 133
    .line 134
    move-object v8, v3

    .line 135
    move-object/from16 v3, p3

    .line 136
    .line 137
    move-object/from16 v20, v4

    .line 138
    .line 139
    move/from16 v4, v18

    .line 140
    .line 141
    move-object/from16 v18, v5

    .line 142
    .line 143
    move/from16 v5, v17

    .line 144
    .line 145
    invoke-static/range {v0 .. v5}, Li0/c;->G([Ljava/lang/Object;Ly/s;Lkotlin/jvm/functions/Function0;LG/p;II)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    check-cast v0, Ljava/util/UUID;

    .line 150
    .line 151
    invoke-virtual {v6, v10}, LG/p;->f(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    invoke-virtual {v6, v9}, LG/p;->f(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    or-int/2addr v1, v2

    .line 160
    invoke-virtual/range {p3 .. p3}, LG/p;->K()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    sget-object v3, LG/l;->a:LG/W;

    .line 165
    .line 166
    const/4 v4, 0x1

    .line 167
    if-nez v1, :cond_9

    .line 168
    .line 169
    if-ne v2, v3, :cond_8

    .line 170
    .line 171
    goto :goto_5

    .line 172
    :cond_8
    move/from16 v17, v11

    .line 173
    .line 174
    move v5, v14

    .line 175
    goto :goto_7

    .line 176
    :cond_9
    :goto_5
    new-instance v2, LO0/y;

    .line 177
    .line 178
    move-object v1, v9

    .line 179
    move-object v9, v2

    .line 180
    move-object v5, v10

    .line 181
    move-object/from16 v10, p0

    .line 182
    .line 183
    move/from16 v17, v11

    .line 184
    .line 185
    move-object/from16 v11, p1

    .line 186
    .line 187
    move-object v12, v5

    .line 188
    move-object/from16 v13, v18

    .line 189
    .line 190
    move v5, v14

    .line 191
    move-object v14, v1

    .line 192
    move-object v15, v0

    .line 193
    invoke-direct/range {v9 .. v15}, LO0/y;-><init>(Lkotlin/jvm/functions/Function0;LO0/w;Landroid/view/View;LL0/k;LL0/b;Ljava/util/UUID;)V

    .line 194
    .line 195
    .line 196
    new-instance v0, LD/q;

    .line 197
    .line 198
    const/4 v1, 0x2

    .line 199
    invoke-direct {v0, v8, v1}, LD/q;-><init>(LG/c0;I)V

    .line 200
    .line 201
    .line 202
    new-instance v1, LO/o;

    .line 203
    .line 204
    const v8, 0x1d1a4619

    .line 205
    .line 206
    .line 207
    invoke-direct {v1, v8, v0, v4}, LO/o;-><init>(ILjava/lang/Object;Z)V

    .line 208
    .line 209
    .line 210
    iget-object v0, v2, LO0/y;->j:LO0/v;

    .line 211
    .line 212
    move-object/from16 v8, v20

    .line 213
    .line 214
    invoke-virtual {v0, v8}, Lr0/a;->setParentCompositionContext(LG/r;)V

    .line 215
    .line 216
    .line 217
    iget-object v8, v0, LO0/v;->m:LG/j0;

    .line 218
    .line 219
    invoke-virtual {v8, v1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    iput-boolean v4, v0, LO0/v;->o:Z

    .line 223
    .line 224
    iget-object v1, v0, Lr0/a;->g:LG/r;

    .line 225
    .line 226
    if-nez v1, :cond_b

    .line 227
    .line 228
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    if-eqz v1, :cond_a

    .line 233
    .line 234
    goto :goto_6

    .line 235
    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 236
    .line 237
    const-string v1, "createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference."

    .line 238
    .line 239
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    throw v0

    .line 243
    :cond_b
    :goto_6
    invoke-virtual {v0}, Lr0/a;->c()V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v6, v2}, LG/p;->e0(Ljava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    :goto_7
    move-object v10, v2

    .line 250
    check-cast v10, LO0/y;

    .line 251
    .line 252
    invoke-virtual {v6, v10}, LG/p;->h(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    invoke-virtual/range {p3 .. p3}, LG/p;->K()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    if-nez v0, :cond_c

    .line 261
    .line 262
    if-ne v1, v3, :cond_d

    .line 263
    .line 264
    :cond_c
    new-instance v1, LO0/b;

    .line 265
    .line 266
    const/4 v0, 0x0

    .line 267
    invoke-direct {v1, v10, v0}, LO0/b;-><init>(LO0/y;I)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v6, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    :cond_d
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 274
    .line 275
    invoke-static {v10, v1, v6}, LG/d;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LG/p;)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v6, v10}, LG/p;->h(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v0

    .line 282
    and-int/lit8 v1, v17, 0xe

    .line 283
    .line 284
    const/4 v2, 0x4

    .line 285
    if-ne v1, v2, :cond_e

    .line 286
    .line 287
    move v2, v4

    .line 288
    goto :goto_8

    .line 289
    :cond_e
    move/from16 v2, v19

    .line 290
    .line 291
    :goto_8
    or-int/2addr v0, v2

    .line 292
    and-int/lit8 v1, v17, 0x70

    .line 293
    .line 294
    if-ne v1, v5, :cond_f

    .line 295
    .line 296
    move v2, v4

    .line 297
    goto :goto_9

    .line 298
    :cond_f
    move/from16 v2, v19

    .line 299
    .line 300
    :goto_9
    or-int/2addr v0, v2

    .line 301
    move-object/from16 v1, v18

    .line 302
    .line 303
    invoke-virtual {v6, v1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v2

    .line 307
    or-int/2addr v0, v2

    .line 308
    invoke-virtual/range {p3 .. p3}, LG/p;->K()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    if-nez v0, :cond_10

    .line 313
    .line 314
    if-ne v2, v3, :cond_11

    .line 315
    .line 316
    :cond_10
    new-instance v2, LO0/c;

    .line 317
    .line 318
    const/4 v14, 0x0

    .line 319
    move-object v9, v2

    .line 320
    move-object/from16 v11, p0

    .line 321
    .line 322
    move-object/from16 v12, p1

    .line 323
    .line 324
    move-object v13, v1

    .line 325
    invoke-direct/range {v9 .. v14}, LO0/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v6, v2}, LG/p;->e0(Ljava/lang/Object;)V

    .line 329
    .line 330
    .line 331
    :cond_11
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 332
    .line 333
    invoke-static {v2, v6}, LG/d;->g(Lkotlin/jvm/functions/Function0;LG/p;)V

    .line 334
    .line 335
    .line 336
    :goto_a
    invoke-virtual/range {p3 .. p3}, LG/p;->t()LG/s0;

    .line 337
    .line 338
    .line 339
    move-result-object v6

    .line 340
    if-eqz v6, :cond_12

    .line 341
    .line 342
    new-instance v8, LA/a;

    .line 343
    .line 344
    const/4 v5, 0x3

    .line 345
    move-object v0, v8

    .line 346
    move-object/from16 v1, p0

    .line 347
    .line 348
    move-object/from16 v2, p1

    .line 349
    .line 350
    move-object/from16 v3, p2

    .line 351
    .line 352
    move/from16 v4, p4

    .line 353
    .line 354
    invoke-direct/range {v0 .. v5}, LA/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;II)V

    .line 355
    .line 356
    .line 357
    iput-object v8, v6, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 358
    .line 359
    :cond_12
    return-void
.end method

.method public static final d(II)J
    .locals 4

    .line 1
    int-to-long v0, p0

    .line 2
    const/16 p0, 0x20

    .line 3
    .line 4
    shl-long/2addr v0, p0

    .line 5
    int-to-long p0, p1

    .line 6
    const-wide v2, 0xffffffffL

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    and-long/2addr p0, v2

    .line 12
    or-long/2addr p0, v0

    .line 13
    return-wide p0
.end method

.method public static final e(ZLK0/f;LA/b0;LG/p;I)V
    .locals 14

    .line 1
    move v9, p0

    .line 2
    move-object v10, p1

    .line 3
    move-object/from16 v11, p2

    .line 4
    .line 5
    move-object/from16 v12, p3

    .line 6
    .line 7
    move/from16 v13, p4

    .line 8
    .line 9
    const v0, -0x50245748

    .line 10
    .line 11
    .line 12
    invoke-virtual {v12, v0}, LG/p;->W(I)LG/p;

    .line 13
    .line 14
    .line 15
    and-int/lit8 v0, v13, 0x6

    .line 16
    .line 17
    const/4 v1, 0x4

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v12, p0}, LG/p;->g(Z)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    move v0, v1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x2

    .line 29
    :goto_0
    or-int/2addr v0, v13

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v0, v13

    .line 32
    :goto_1
    and-int/lit8 v2, v13, 0x30

    .line 33
    .line 34
    if-nez v2, :cond_3

    .line 35
    .line 36
    invoke-virtual {v12, p1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    const/16 v2, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v2, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v0, v2

    .line 48
    :cond_3
    and-int/lit16 v2, v13, 0x180

    .line 49
    .line 50
    if-nez v2, :cond_5

    .line 51
    .line 52
    invoke-virtual {v12, v11}, LG/p;->h(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_4

    .line 57
    .line 58
    const/16 v2, 0x100

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_4
    const/16 v2, 0x80

    .line 62
    .line 63
    :goto_3
    or-int/2addr v0, v2

    .line 64
    :cond_5
    and-int/lit16 v2, v0, 0x93

    .line 65
    .line 66
    const/16 v3, 0x92

    .line 67
    .line 68
    if-ne v2, v3, :cond_7

    .line 69
    .line 70
    invoke-virtual/range {p3 .. p3}, LG/p;->B()Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-nez v2, :cond_6

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_6
    invoke-virtual/range {p3 .. p3}, LG/p;->P()V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_6

    .line 81
    .line 82
    :cond_7
    :goto_4
    and-int/lit8 v2, v0, 0xe

    .line 83
    .line 84
    const/4 v3, 0x0

    .line 85
    const/4 v4, 0x1

    .line 86
    if-ne v2, v1, :cond_8

    .line 87
    .line 88
    move v5, v4

    .line 89
    goto :goto_5

    .line 90
    :cond_8
    move v5, v3

    .line 91
    :goto_5
    invoke-virtual {v12, v11}, LG/p;->f(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    or-int/2addr v5, v6

    .line 96
    invoke-virtual/range {p3 .. p3}, LG/p;->K()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    sget-object v7, LG/l;->a:LG/W;

    .line 101
    .line 102
    if-nez v5, :cond_9

    .line 103
    .line 104
    if-ne v6, v7, :cond_a

    .line 105
    .line 106
    :cond_9
    new-instance v6, LA/Y;

    .line 107
    .line 108
    invoke-direct {v6, v11, p0}, LA/Y;-><init>(LA/b0;Z)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v12, v6}, LG/p;->e0(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_a
    check-cast v6, Lw/Z;

    .line 115
    .line 116
    invoke-virtual {v12, v11}, LG/p;->h(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    if-ne v2, v1, :cond_b

    .line 121
    .line 122
    move v3, v4

    .line 123
    :cond_b
    or-int v1, v5, v3

    .line 124
    .line 125
    invoke-virtual/range {p3 .. p3}, LG/p;->K()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    if-nez v1, :cond_c

    .line 130
    .line 131
    if-ne v2, v7, :cond_d

    .line 132
    .line 133
    :cond_c
    new-instance v2, LA/c0;

    .line 134
    .line 135
    invoke-direct {v2, v11, p0}, LA/c0;-><init>(LA/b0;Z)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v12, v2}, LG/p;->e0(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    :cond_d
    move-object v1, v2

    .line 142
    check-cast v1, LA/o;

    .line 143
    .line 144
    invoke-virtual/range {p2 .. p2}, LA/b0;->j()LF0/y;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    iget-wide v2, v2, LF0/y;->b:J

    .line 149
    .line 150
    invoke-static {v2, v3}, Lz0/F;->f(J)Z

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    sget-object v2, LS/n;->a:LS/n;

    .line 155
    .line 156
    invoke-virtual {v12, v6}, LG/p;->h(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    invoke-virtual/range {p3 .. p3}, LG/p;->K()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    if-nez v4, :cond_e

    .line 165
    .line 166
    if-ne v5, v7, :cond_f

    .line 167
    .line 168
    :cond_e
    new-instance v5, LA/d0;

    .line 169
    .line 170
    const/4 v4, 0x0

    .line 171
    invoke-direct {v5, v6, v4}, LA/d0;-><init>(Lw/Z;Lv1/d;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v12, v5}, LG/p;->e0(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    :cond_f
    check-cast v5, Lkotlin/jvm/functions/Function2;

    .line 178
    .line 179
    invoke-static {v2, v6, v5}, Lk0/w;->a(LS/q;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)LS/q;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    shl-int/lit8 v0, v0, 0x3

    .line 184
    .line 185
    and-int/lit16 v8, v0, 0x3f0

    .line 186
    .line 187
    const-wide/16 v4, 0x0

    .line 188
    .line 189
    move-object v0, v1

    .line 190
    move v1, p0

    .line 191
    move-object v2, p1

    .line 192
    move-object/from16 v7, p3

    .line 193
    .line 194
    invoke-static/range {v0 .. v8}, LF1/a;->d(LA/o;ZLK0/f;ZJLS/q;LG/p;I)V

    .line 195
    .line 196
    .line 197
    :goto_6
    invoke-virtual/range {p3 .. p3}, LG/p;->t()LG/s0;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    if-eqz v0, :cond_10

    .line 202
    .line 203
    new-instance v1, LA/g;

    .line 204
    .line 205
    invoke-direct {v1, p0, p1, v11, v13}, LA/g;-><init>(ZLK0/f;LA/b0;I)V

    .line 206
    .line 207
    .line 208
    iput-object v1, v0, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 209
    .line 210
    :cond_10
    return-void
.end method

.method public static final f(FF)J
    .locals 4

    .line 1
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    int-to-long v0, p0

    .line 6
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    int-to-long p0, p0

    .line 11
    const/16 v2, 0x20

    .line 12
    .line 13
    shl-long/2addr v0, v2

    .line 14
    const-wide v2, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long/2addr p0, v2

    .line 20
    or-long/2addr p0, v0

    .line 21
    return-wide p0
.end method

.method public static final g(LS/q;LO/o;LG/p;I)V
    .locals 7

    .line 1
    const v0, -0x4634f888

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2, v0}, LG/p;->W(I)LG/p;

    .line 5
    .line 6
    .line 7
    and-int/lit8 v0, p3, 0x6

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p2, p0}, LG/p;->f(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x2

    .line 20
    :goto_0
    or-int/2addr v0, p3

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move v0, p3

    .line 23
    :goto_1
    and-int/lit8 v1, p3, 0x30

    .line 24
    .line 25
    if-nez v1, :cond_3

    .line 26
    .line 27
    invoke-virtual {p2, p1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    const/16 v1, 0x20

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const/16 v1, 0x10

    .line 37
    .line 38
    :goto_2
    or-int/2addr v0, v1

    .line 39
    :cond_3
    and-int/lit8 v1, v0, 0x13

    .line 40
    .line 41
    const/16 v2, 0x12

    .line 42
    .line 43
    if-ne v1, v2, :cond_5

    .line 44
    .line 45
    invoke-virtual {p2}, LG/p;->B()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_4

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_4
    invoke-virtual {p2}, LG/p;->P()V

    .line 53
    .line 54
    .line 55
    goto :goto_5

    .line 56
    :cond_5
    :goto_3
    sget-object v1, LO0/f;->b:LO0/f;

    .line 57
    .line 58
    shr-int/lit8 v2, v0, 0x3

    .line 59
    .line 60
    and-int/lit8 v2, v2, 0xe

    .line 61
    .line 62
    or-int/lit16 v2, v2, 0x180

    .line 63
    .line 64
    shl-int/lit8 v0, v0, 0x3

    .line 65
    .line 66
    and-int/lit8 v0, v0, 0x70

    .line 67
    .line 68
    or-int/2addr v0, v2

    .line 69
    iget v2, p2, LG/p;->P:I

    .line 70
    .line 71
    invoke-virtual {p2}, LG/p;->m()LG/n0;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-static {p2, p0}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    sget-object v5, Lq0/j;->c:Lq0/i;

    .line 80
    .line 81
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 82
    .line 83
    .line 84
    sget-object v5, Lq0/i;->b:Lq0/n;

    .line 85
    .line 86
    shl-int/lit8 v0, v0, 0x6

    .line 87
    .line 88
    and-int/lit16 v0, v0, 0x380

    .line 89
    .line 90
    or-int/lit8 v0, v0, 0x6

    .line 91
    .line 92
    invoke-virtual {p2}, LG/p;->Y()V

    .line 93
    .line 94
    .line 95
    iget-boolean v6, p2, LG/p;->O:Z

    .line 96
    .line 97
    if-eqz v6, :cond_6

    .line 98
    .line 99
    invoke-virtual {p2, v5}, LG/p;->l(Lq0/n;)V

    .line 100
    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_6
    invoke-virtual {p2}, LG/p;->h0()V

    .line 104
    .line 105
    .line 106
    :goto_4
    sget-object v5, Lq0/i;->e:Lq0/h;

    .line 107
    .line 108
    invoke-static {p2, v1, v5}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 109
    .line 110
    .line 111
    sget-object v1, Lq0/i;->d:Lq0/h;

    .line 112
    .line 113
    invoke-static {p2, v3, v1}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 114
    .line 115
    .line 116
    sget-object v1, Lq0/i;->f:Lq0/h;

    .line 117
    .line 118
    iget-boolean v3, p2, LG/p;->O:Z

    .line 119
    .line 120
    if-nez v3, :cond_7

    .line 121
    .line 122
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    invoke-static {v3, v5}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    if-nez v3, :cond_8

    .line 135
    .line 136
    :cond_7
    invoke-static {v2, p2, v2, v1}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 137
    .line 138
    .line 139
    :cond_8
    sget-object v1, Lq0/i;->c:Lq0/h;

    .line 140
    .line 141
    invoke-static {p2, v4, v1}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 142
    .line 143
    .line 144
    shr-int/lit8 v0, v0, 0x6

    .line 145
    .line 146
    and-int/lit8 v0, v0, 0xe

    .line 147
    .line 148
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {p1, p2, v0}, LO/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    const/4 v0, 0x1

    .line 156
    invoke-virtual {p2, v0}, LG/p;->p(Z)V

    .line 157
    .line 158
    .line 159
    :goto_5
    invoke-virtual {p2}, LG/p;->t()LG/s0;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    if-eqz p2, :cond_9

    .line 164
    .line 165
    new-instance v0, LA/U;

    .line 166
    .line 167
    const/4 v1, 0x1

    .line 168
    invoke-direct {v0, p0, p1, p3, v1}, LA/U;-><init>(LS/q;LO/o;II)V

    .line 169
    .line 170
    .line 171
    iput-object v0, p2, LG/s0;->d:Lkotlin/jvm/functions/Function2;

    .line 172
    .line 173
    :cond_9
    return-void
.end method

.method public static final h(LV/f;J)Z
    .locals 6

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, LS/p;

    .line 3
    .line 4
    iget-object v0, v0, LS/p;->d:LS/p;

    .line 5
    .line 6
    iget-boolean v0, v0, LS/p;->p:Z

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {p0}, Lq0/f;->t(Lq0/l;)Lq0/D;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    iget-object p0, p0, Lq0/D;->y:LG/t;

    .line 17
    .line 18
    iget-object p0, p0, LG/t;->c:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lq0/t;

    .line 21
    .line 22
    iget-object v0, p0, Lq0/t;->M:Lq0/n0;

    .line 23
    .line 24
    iget-boolean v0, v0, LS/p;->p:Z

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-wide v2, p0, Lo0/M;->f:J

    .line 30
    .line 31
    const/16 v0, 0x20

    .line 32
    .line 33
    shr-long v4, v2, v0

    .line 34
    .line 35
    long-to-int v0, v4

    .line 36
    const-wide v4, 0xffffffffL

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    and-long/2addr v2, v4

    .line 42
    long-to-int v2, v2

    .line 43
    const-wide/16 v3, 0x0

    .line 44
    .line 45
    invoke-virtual {p0, v3, v4}, Lq0/Z;->M(J)J

    .line 46
    .line 47
    .line 48
    move-result-wide v3

    .line 49
    invoke-static {v3, v4}, LY/c;->d(J)F

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    invoke-static {v3, v4}, LY/c;->e(J)F

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    int-to-float v0, v0

    .line 58
    add-float/2addr v0, p0

    .line 59
    int-to-float v2, v2

    .line 60
    add-float/2addr v2, v3

    .line 61
    invoke-static {p1, p2}, LY/c;->d(J)F

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    cmpg-float p0, p0, v4

    .line 66
    .line 67
    if-gtz p0, :cond_2

    .line 68
    .line 69
    cmpg-float p0, v4, v0

    .line 70
    .line 71
    if-gtz p0, :cond_2

    .line 72
    .line 73
    invoke-static {p1, p2}, LY/c;->e(J)F

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    cmpg-float p1, v3, p0

    .line 78
    .line 79
    if-gtz p1, :cond_2

    .line 80
    .line 81
    cmpg-float p0, p0, v2

    .line 82
    .line 83
    if-gtz p0, :cond_2

    .line 84
    .line 85
    const/4 v1, 0x1

    .line 86
    :cond_2
    :goto_0
    return v1
.end method

.method public static final i([Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 3

    .line 1
    array-length v0, p0

    .line 2
    add-int/lit8 v0, v0, 0x2

    .line 3
    .line 4
    new-array v0, v0, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x6

    .line 8
    invoke-static {p0, v0, v1, p1, v2}, Ls1/k;->v0([Ljava/lang/Object;[Ljava/lang/Object;III)V

    .line 9
    .line 10
    .line 11
    add-int/lit8 v1, p1, 0x2

    .line 12
    .line 13
    array-length v2, p0

    .line 14
    invoke-static {p0, v0, v1, p1, v2}, Ls1/k;->t0([Ljava/lang/Object;[Ljava/lang/Object;III)V

    .line 15
    .line 16
    .line 17
    aput-object p2, v0, p1

    .line 18
    .line 19
    add-int/lit8 p1, p1, 0x1

    .line 20
    .line 21
    aput-object p3, v0, p1

    .line 22
    .line 23
    return-object v0
.end method

.method public static final j(I[Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 3

    .line 1
    array-length v0, p1

    .line 2
    add-int/lit8 v0, v0, -0x2

    .line 3
    .line 4
    new-array v0, v0, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x6

    .line 8
    invoke-static {p1, v0, v1, p0, v2}, Ls1/k;->v0([Ljava/lang/Object;[Ljava/lang/Object;III)V

    .line 9
    .line 10
    .line 11
    add-int/lit8 v1, p0, 0x2

    .line 12
    .line 13
    array-length v2, p1

    .line 14
    invoke-static {p1, v0, p0, v1, v2}, Ls1/k;->t0([Ljava/lang/Object;[Ljava/lang/Object;III)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public static final k(I[Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 3

    .line 1
    array-length v0, p1

    .line 2
    add-int/lit8 v0, v0, -0x1

    .line 3
    .line 4
    new-array v0, v0, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x6

    .line 8
    invoke-static {p1, v0, v1, p0, v2}, Ls1/k;->v0([Ljava/lang/Object;[Ljava/lang/Object;III)V

    .line 9
    .line 10
    .line 11
    add-int/lit8 v1, p0, 0x1

    .line 12
    .line 13
    array-length v2, p1

    .line 14
    invoke-static {p1, v0, p0, v1, v2}, Ls1/k;->t0([Ljava/lang/Object;[Ljava/lang/Object;III)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public static final l(II)V
    .locals 3

    .line 1
    if-ltz p0, :cond_0

    .line 2
    .line 3
    if-ge p0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 7
    .line 8
    const-string v1, "index: "

    .line 9
    .line 10
    const-string v2, ", size: "

    .line 11
    .line 12
    invoke-static {v1, p0, v2, p1}, LA/m;->e(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method public static final m(II)V
    .locals 3

    .line 1
    if-ltz p0, :cond_0

    .line 2
    .line 3
    if-gt p0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 7
    .line 8
    const-string v1, "index: "

    .line 9
    .line 10
    const-string v2, ", size: "

    .line 11
    .line 12
    invoke-static {v1, p0, v2, p1}, LA/m;->e(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw v0
.end method

.method public static final n(III)V
    .locals 3

    .line 1
    const-string v0, "fromIndex: "

    .line 2
    .line 3
    if-ltz p0, :cond_1

    .line 4
    .line 5
    if-gt p1, p2, :cond_1

    .line 6
    .line 7
    if-gt p0, p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string v1, " > toIndex: "

    .line 13
    .line 14
    invoke-static {v0, p0, v1, p1}, LA/m;->e(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-direct {p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p2

    .line 22
    :cond_1
    new-instance v1, Ljava/lang/IndexOutOfBoundsException;

    .line 23
    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p0, ", toIndex: "

    .line 33
    .line 34
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string p0, ", size: "

    .line 41
    .line 42
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-direct {v1, p0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v1
.end method

.method public static o(Landroid/content/Context;Ljava/lang/String;)I
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    if-ge v0, v1, :cond_1

    .line 6
    .line 7
    const-string v0, "android.permission.POST_NOTIFICATIONS"

    .line 8
    .line 9
    invoke-static {v0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    new-instance p1, LQ0/i;

    .line 16
    .line 17
    invoke-direct {p1, p0}, LQ0/i;-><init>(Landroid/content/Context;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p1, LQ0/i;->a:Landroid/app/NotificationManager;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/app/NotificationManager;->areNotificationsEnabled()Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    const/4 p0, 0x0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p0, -0x1

    .line 31
    :goto_0
    return p0

    .line 32
    :cond_1
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-virtual {p0, p1, v0, v1}, Landroid/content/Context;->checkPermission(Ljava/lang/String;II)I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    return p0
.end method

.method public static final p(LS/q;LZ/O;)LS/q;
    .locals 6

    .line 1
    const/4 v2, 0x0

    .line 2
    const/4 v4, 0x1

    .line 3
    const/4 v1, 0x0

    .line 4
    const v5, 0x1e7ff

    .line 5
    .line 6
    .line 7
    move-object v0, p0

    .line 8
    move-object v3, p1

    .line 9
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/graphics/a;->b(LS/q;FFLZ/O;ZI)LS/q;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static final q(LS/q;)LS/q;
    .locals 6

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v4, 0x1

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const v5, 0x1efff

    .line 6
    .line 7
    .line 8
    move-object v0, p0

    .line 9
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/graphics/a;->b(LS/q;FFLZ/O;ZI)LS/q;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static r(FF)F
    .locals 1

    .line 1
    cmpl-float v0, p0, p1

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    move p0, p1

    .line 6
    :cond_0
    return p0
.end method

.method public static s(DDD)D
    .locals 1

    .line 1
    cmpl-double v0, p2, p4

    .line 2
    .line 3
    if-gtz v0, :cond_2

    .line 4
    .line 5
    cmpg-double v0, p0, p2

    .line 6
    .line 7
    if-gez v0, :cond_0

    .line 8
    .line 9
    return-wide p2

    .line 10
    :cond_0
    cmpl-double p2, p0, p4

    .line 11
    .line 12
    if-lez p2, :cond_1

    .line 13
    .line 14
    return-wide p4

    .line 15
    :cond_1
    return-wide p0

    .line 16
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    new-instance p1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v0, "Cannot coerce value to an empty range: maximum "

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p4, p5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string p4, " is less than minimum "

    .line 29
    .line 30
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const/16 p2, 0x2e

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0
.end method

.method public static t(FFF)F
    .locals 2

    .line 1
    cmpl-float v0, p1, p2

    .line 2
    .line 3
    if-gtz v0, :cond_2

    .line 4
    .line 5
    cmpg-float v0, p0, p1

    .line 6
    .line 7
    if-gez v0, :cond_0

    .line 8
    .line 9
    return p1

    .line 10
    :cond_0
    cmpl-float p1, p0, p2

    .line 11
    .line 12
    if-lez p1, :cond_1

    .line 13
    .line 14
    return p2

    .line 15
    :cond_1
    return p0

    .line 16
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    new-instance v0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v1, "Cannot coerce value to an empty range: maximum "

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string p2, " is less than minimum "

    .line 29
    .line 30
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const/16 p1, 0x2e

    .line 37
    .line 38
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0
.end method

.method public static u(III)I
    .locals 2

    .line 1
    if-gt p1, p2, :cond_2

    .line 2
    .line 3
    if-ge p0, p1, :cond_0

    .line 4
    .line 5
    return p1

    .line 6
    :cond_0
    if-le p0, p2, :cond_1

    .line 7
    .line 8
    return p2

    .line 9
    :cond_1
    return p0

    .line 10
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v1, "Cannot coerce value to an empty range: maximum "

    .line 15
    .line 16
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p2, " is less than minimum "

    .line 23
    .line 24
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const/16 p1, 0x2e

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p0
.end method

.method public static v(JJJ)J
    .locals 1

    .line 1
    cmp-long v0, p2, p4

    .line 2
    .line 3
    if-gtz v0, :cond_2

    .line 4
    .line 5
    cmp-long v0, p0, p2

    .line 6
    .line 7
    if-gez v0, :cond_0

    .line 8
    .line 9
    return-wide p2

    .line 10
    :cond_0
    cmp-long p2, p0, p4

    .line 11
    .line 12
    if-lez p2, :cond_1

    .line 13
    .line 14
    return-wide p4

    .line 15
    :cond_1
    return-wide p0

    .line 16
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    new-instance p1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v0, "Cannot coerce value to an empty range: maximum "

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, p4, p5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string p4, " is less than minimum "

    .line 29
    .line 30
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const/16 p2, 0x2e

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0
.end method

.method public static w(Ljava/lang/Float;LI1/a;)Ljava/lang/Comparable;
    .locals 2

    .line 1
    invoke-virtual {p1}, LI1/a;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    iget v0, p1, LI1/a;->a:F

    .line 8
    .line 9
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {p0, v1}, LI1/a;->b(Ljava/lang/Float;Ljava/lang/Float;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1, p0}, LI1/a;->b(Ljava/lang/Float;Ljava/lang/Float;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget p1, p1, LI1/a;->b:F

    .line 35
    .line 36
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {v0, p0}, LI1/a;->b(Ljava/lang/Float;Ljava/lang/Float;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {p0, v0}, LI1/a;->b(Ljava/lang/Float;Ljava/lang/Float;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_1

    .line 55
    .line 56
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    :cond_1
    :goto_0
    return-object p0

    .line 61
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 62
    .line 63
    new-instance v0, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    const-string v1, "Cannot coerce value to an empty range: "

    .line 66
    .line 67
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const/16 p1, 0x2e

    .line 74
    .line 75
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw p0
.end method

.method public static final x(II)Z
    .locals 0

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    :goto_0
    return p0
.end method

.method public static final y(II)Z
    .locals 0

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    :goto_0
    return p0
.end method

.method public static final z()Lf0/e;
    .locals 22

    .line 1
    const/high16 v2, 0x41380000    # 11.5f

    .line 2
    .line 3
    const/high16 v3, 0x41000000    # 8.0f

    .line 4
    .line 5
    const/high16 v4, 0x41180000    # 9.5f

    .line 6
    .line 7
    const/high16 v5, 0x41b00000    # 22.0f

    .line 8
    .line 9
    const v6, 0x419451ec    # 18.54f

    .line 10
    .line 11
    .line 12
    const/high16 v7, 0x41800000    # 16.0f

    .line 13
    .line 14
    const/high16 v8, 0x3fe00000    # 1.75f

    .line 15
    .line 16
    const v9, -0x40b5c28f    # -0.79f

    .line 17
    .line 18
    .line 19
    const/high16 v10, -0x40200000    # -1.75f

    .line 20
    .line 21
    const v11, 0x3f4a3d71    # 0.79f

    .line 22
    .line 23
    .line 24
    const v12, 0x419bae14    # 19.46f

    .line 25
    .line 26
    .line 27
    sget-object v13, La/a;->d:Lf0/e;

    .line 28
    .line 29
    if-eqz v13, :cond_0

    .line 30
    .line 31
    return-object v13

    .line 32
    :cond_0
    new-instance v13, Lf0/d;

    .line 33
    .line 34
    const-string v14, "Rounded.AutoAwesome"

    .line 35
    .line 36
    invoke-direct {v13, v14}, Lf0/d;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sget v14, Lf0/y;->a:I

    .line 40
    .line 41
    new-instance v14, LZ/Q;

    .line 42
    .line 43
    sget-wide v0, LZ/t;->b:J

    .line 44
    .line 45
    invoke-direct {v14, v0, v1}, LZ/Q;-><init>(J)V

    .line 46
    .line 47
    .line 48
    new-instance v0, LG/R0;

    .line 49
    .line 50
    const/4 v1, 0x1

    .line 51
    invoke-direct {v0, v1}, LG/R0;-><init>(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v12, v3}, LG/R0;->h(FF)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v11, v10}, LG/R0;->g(FF)V

    .line 58
    .line 59
    .line 60
    const v1, 0x40aeb852    # 5.46f

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v5, v1}, LG/R0;->f(FF)V

    .line 64
    .line 65
    .line 66
    const v18, 0x3ec7ae14    # 0.39f

    .line 67
    .line 68
    .line 69
    const v19, -0x40c51eb8    # -0.73f

    .line 70
    .line 71
    .line 72
    const/16 v20, 0x0

    .line 73
    .line 74
    const v21, -0x40970a3d    # -0.91f

    .line 75
    .line 76
    .line 77
    const v16, 0x3ec7ae14    # 0.39f

    .line 78
    .line 79
    .line 80
    const v17, -0x41c7ae14    # -0.18f

    .line 81
    .line 82
    .line 83
    move-object v15, v0

    .line 84
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v10, v9}, LG/R0;->g(FF)V

    .line 88
    .line 89
    .line 90
    const/high16 v1, 0x40000000    # 2.0f

    .line 91
    .line 92
    invoke-virtual {v0, v12, v1}, LG/R0;->f(FF)V

    .line 93
    .line 94
    .line 95
    const v18, -0x40c51eb8    # -0.73f

    .line 96
    .line 97
    .line 98
    const v19, -0x413851ec    # -0.39f

    .line 99
    .line 100
    .line 101
    const v20, -0x40970a3d    # -0.91f

    .line 102
    .line 103
    .line 104
    const/16 v21, 0x0

    .line 105
    .line 106
    const v16, -0x41c7ae14    # -0.18f

    .line 107
    .line 108
    .line 109
    const v17, -0x413851ec    # -0.39f

    .line 110
    .line 111
    .line 112
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v9, v8}, LG/R0;->g(FF)V

    .line 116
    .line 117
    .line 118
    const v1, 0x409147ae    # 4.54f

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v7, v1}, LG/R0;->f(FF)V

    .line 122
    .line 123
    .line 124
    const v18, -0x413851ec    # -0.39f

    .line 125
    .line 126
    .line 127
    const v19, 0x3f3ae148    # 0.73f

    .line 128
    .line 129
    .line 130
    const/16 v20, 0x0

    .line 131
    .line 132
    const v21, 0x3f68f5c3    # 0.91f

    .line 133
    .line 134
    .line 135
    const v16, -0x413851ec    # -0.39f

    .line 136
    .line 137
    .line 138
    const v17, 0x3e3851ec    # 0.18f

    .line 139
    .line 140
    .line 141
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v8, v11}, LG/R0;->g(FF)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v6, v3}, LG/R0;->f(FF)V

    .line 148
    .line 149
    .line 150
    const v18, 0x419a3d71    # 19.28f

    .line 151
    .line 152
    .line 153
    const v19, 0x41063d71    # 8.39f

    .line 154
    .line 155
    .line 156
    const v20, 0x419bae14    # 19.46f

    .line 157
    .line 158
    .line 159
    const/high16 v21, 0x41000000    # 8.0f

    .line 160
    .line 161
    const v16, 0x4195c28f    # 18.72f

    .line 162
    .line 163
    .line 164
    const v17, 0x41063d71    # 8.39f

    .line 165
    .line 166
    .line 167
    invoke-virtual/range {v15 .. v21}, LG/R0;->b(FFFFFF)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0}, LG/R0;->a()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v0, v2, v4}, LG/R0;->h(FF)V

    .line 174
    .line 175
    .line 176
    const v1, 0x411e8f5c    # 9.91f

    .line 177
    .line 178
    .line 179
    const/high16 v3, 0x40c00000    # 6.0f

    .line 180
    .line 181
    invoke-virtual {v0, v1, v3}, LG/R0;->f(FF)V

    .line 182
    .line 183
    .line 184
    const v18, 0x41070a3d    # 8.44f

    .line 185
    .line 186
    .line 187
    const v19, 0x40a70a3d    # 5.22f

    .line 188
    .line 189
    .line 190
    const v20, 0x410170a4    # 8.09f

    .line 191
    .line 192
    .line 193
    const/high16 v21, 0x40c00000    # 6.0f

    .line 194
    .line 195
    const v16, 0x4118f5c3    # 9.56f

    .line 196
    .line 197
    .line 198
    const v17, 0x40a70a3d    # 5.22f

    .line 199
    .line 200
    .line 201
    invoke-virtual/range {v15 .. v21}, LG/R0;->b(FFFFFF)V

    .line 202
    .line 203
    .line 204
    const/high16 v1, 0x40d00000    # 6.5f

    .line 205
    .line 206
    invoke-virtual {v0, v1, v4}, LG/R0;->f(FF)V

    .line 207
    .line 208
    .line 209
    const/high16 v1, 0x40400000    # 3.0f

    .line 210
    .line 211
    const v3, 0x413170a4    # 11.09f

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0, v1, v3}, LG/R0;->f(FF)V

    .line 215
    .line 216
    .line 217
    const v18, -0x40b851ec    # -0.78f

    .line 218
    .line 219
    .line 220
    const v19, 0x3fbc28f6    # 1.47f

    .line 221
    .line 222
    .line 223
    const/16 v20, 0x0

    .line 224
    .line 225
    const v21, 0x3fe8f5c3    # 1.82f

    .line 226
    .line 227
    .line 228
    const v16, -0x40b851ec    # -0.78f

    .line 229
    .line 230
    .line 231
    const v17, 0x3eb851ec    # 0.36f

    .line 232
    .line 233
    .line 234
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 235
    .line 236
    .line 237
    const/high16 v1, 0x40600000    # 3.5f

    .line 238
    .line 239
    const v3, 0x3fcb851f    # 1.59f

    .line 240
    .line 241
    .line 242
    invoke-virtual {v0, v1, v3}, LG/R0;->g(FF)V

    .line 243
    .line 244
    .line 245
    const v1, 0x410170a4    # 8.09f

    .line 246
    .line 247
    .line 248
    const/high16 v3, 0x41900000    # 18.0f

    .line 249
    .line 250
    invoke-virtual {v0, v1, v3}, LG/R0;->f(FF)V

    .line 251
    .line 252
    .line 253
    const v18, 0x3fbc28f6    # 1.47f

    .line 254
    .line 255
    .line 256
    const v19, 0x3f47ae14    # 0.78f

    .line 257
    .line 258
    .line 259
    const v20, 0x3fe8f5c3    # 1.82f

    .line 260
    .line 261
    .line 262
    const/16 v21, 0x0

    .line 263
    .line 264
    const v16, 0x3eb851ec    # 0.36f

    .line 265
    .line 266
    .line 267
    const v17, 0x3f47ae14    # 0.78f

    .line 268
    .line 269
    .line 270
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 271
    .line 272
    .line 273
    const/high16 v1, -0x3fa00000    # -3.5f

    .line 274
    .line 275
    const v3, 0x3fcb851f    # 1.59f

    .line 276
    .line 277
    .line 278
    invoke-virtual {v0, v3, v1}, LG/R0;->g(FF)V

    .line 279
    .line 280
    .line 281
    const v1, -0x40347ae1    # -1.59f

    .line 282
    .line 283
    .line 284
    const/high16 v3, 0x40600000    # 3.5f

    .line 285
    .line 286
    invoke-virtual {v0, v3, v1}, LG/R0;->g(FF)V

    .line 287
    .line 288
    .line 289
    const v18, 0x3f47ae14    # 0.78f

    .line 290
    .line 291
    .line 292
    const v19, -0x4043d70a    # -1.47f

    .line 293
    .line 294
    .line 295
    const/16 v20, 0x0

    .line 296
    .line 297
    const v21, -0x40170a3d    # -1.82f

    .line 298
    .line 299
    .line 300
    const v16, 0x3f47ae14    # 0.78f

    .line 301
    .line 302
    .line 303
    const v17, -0x4147ae14    # -0.36f

    .line 304
    .line 305
    .line 306
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v0, v2, v4}, LG/R0;->f(FF)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v0}, LG/R0;->a()V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v0, v6, v7}, LG/R0;->h(FF)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v0, v9, v8}, LG/R0;->g(FF)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v0, v7, v6}, LG/R0;->f(FF)V

    .line 322
    .line 323
    .line 324
    const v18, -0x413851ec    # -0.39f

    .line 325
    .line 326
    .line 327
    const v19, 0x3f3ae148    # 0.73f

    .line 328
    .line 329
    .line 330
    const v21, 0x3f68f5c3    # 0.91f

    .line 331
    .line 332
    .line 333
    const v16, -0x413851ec    # -0.39f

    .line 334
    .line 335
    .line 336
    const v17, 0x3e3851ec    # 0.18f

    .line 337
    .line 338
    .line 339
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v0, v8, v11}, LG/R0;->g(FF)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {v0, v6, v5}, LG/R0;->f(FF)V

    .line 346
    .line 347
    .line 348
    const v18, 0x3f3ae148    # 0.73f

    .line 349
    .line 350
    .line 351
    const v19, 0x3ec7ae14    # 0.39f

    .line 352
    .line 353
    .line 354
    const v20, 0x3f68f5c3    # 0.91f

    .line 355
    .line 356
    .line 357
    const/16 v21, 0x0

    .line 358
    .line 359
    const v16, 0x3e3851ec    # 0.18f

    .line 360
    .line 361
    .line 362
    const v17, 0x3ec7ae14    # 0.39f

    .line 363
    .line 364
    .line 365
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {v0, v11, v10}, LG/R0;->g(FF)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {v0, v5, v12}, LG/R0;->f(FF)V

    .line 372
    .line 373
    .line 374
    const v18, 0x3ec7ae14    # 0.39f

    .line 375
    .line 376
    .line 377
    const v19, -0x40c51eb8    # -0.73f

    .line 378
    .line 379
    .line 380
    const/16 v20, 0x0

    .line 381
    .line 382
    const v21, -0x40970a3d    # -0.91f

    .line 383
    .line 384
    .line 385
    const v16, 0x3ec7ae14    # 0.39f

    .line 386
    .line 387
    .line 388
    const v17, -0x41c7ae14    # -0.18f

    .line 389
    .line 390
    .line 391
    invoke-virtual/range {v15 .. v21}, LG/R0;->c(FFFFFF)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v0, v10, v9}, LG/R0;->g(FF)V

    .line 395
    .line 396
    .line 397
    invoke-virtual {v0, v12, v7}, LG/R0;->f(FF)V

    .line 398
    .line 399
    .line 400
    const v18, 0x4195c28f    # 18.72f

    .line 401
    .line 402
    .line 403
    const v19, 0x4179c28f    # 15.61f

    .line 404
    .line 405
    .line 406
    const v20, 0x419451ec    # 18.54f

    .line 407
    .line 408
    .line 409
    const/high16 v21, 0x41800000    # 16.0f

    .line 410
    .line 411
    const v16, 0x419a3d71    # 19.28f

    .line 412
    .line 413
    .line 414
    const v17, 0x4179c28f    # 15.61f

    .line 415
    .line 416
    .line 417
    invoke-virtual/range {v15 .. v21}, LG/R0;->b(FFFFFF)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v0}, LG/R0;->a()V

    .line 421
    .line 422
    .line 423
    iget-object v0, v0, LG/R0;->d:Ljava/util/ArrayList;

    .line 424
    .line 425
    invoke-static {v13, v0, v14}, Lf0/d;->a(Lf0/d;Ljava/util/ArrayList;LZ/Q;)V

    .line 426
    .line 427
    .line 428
    invoke-virtual {v13}, Lf0/d;->b()Lf0/e;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    sput-object v0, La/a;->d:Lf0/e;

    .line 433
    .line 434
    return-object v0
.end method
