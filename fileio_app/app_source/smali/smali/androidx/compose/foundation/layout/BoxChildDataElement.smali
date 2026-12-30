.class final Landroidx/compose/foundation/layout/BoxChildDataElement;
.super Lq0/S;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lq0/S;"
    }
.end annotation


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v0, p1, Landroidx/compose/foundation/layout/BoxChildDataElement;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p1, Landroidx/compose/foundation/layout/BoxChildDataElement;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 p1, 0x0

    .line 13
    :goto_0
    const/4 v0, 0x0

    .line 14
    if-nez p1, :cond_2

    .line 15
    .line 16
    return v0

    .line 17
    :cond_2
    sget-object p1, LS/b;->k:LS/i;

    .line 18
    .line 19
    invoke-virtual {p1, p1}, LS/i;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    const/16 v1, 0x1f

    .line 7
    .line 8
    mul-int/2addr v0, v1

    .line 9
    const/high16 v2, 0x3f800000    # 1.0f

    .line 10
    .line 11
    invoke-static {v2, v0, v1}, LA/m;->a(FII)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {v1}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    add-int/2addr v1, v0

    .line 21
    return v1
.end method

.method public final k()LS/p;
    .locals 2

    .line 1
    new-instance v0, Lr/k;

    .line 2
    .line 3
    invoke-direct {v0}, LS/p;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LS/b;->k:LS/i;

    .line 7
    .line 8
    iput-object v1, v0, Lr/k;->q:LS/i;

    .line 9
    .line 10
    return-object v0
.end method

.method public final l(LS/p;)V
    .locals 1

    .line 1
    check-cast p1, Lr/k;

    .line 2
    .line 3
    sget-object v0, LS/b;->k:LS/i;

    .line 4
    .line 5
    iput-object v0, p1, Lr/k;->q:LS/i;

    .line 6
    .line 7
    return-void
.end method
