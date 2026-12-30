.class public final synthetic Lo1/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic d:Lq1/i;

.field public final synthetic e:Lq1/f;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Lq1/i;Lq1/f;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/s;->d:Lq1/i;

    iput-object p2, p0, Lo1/s;->e:Lq1/f;

    iput p3, p0, Lo1/s;->f:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LG/p;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    iget p2, p0, Lo1/s;->f:I

    .line 9
    .line 10
    or-int/lit8 p2, p2, 0x1

    .line 11
    .line 12
    invoke-static {p2}, LG/d;->T(I)I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    iget-object v0, p0, Lo1/s;->d:Lq1/i;

    .line 17
    .line 18
    iget-object v1, p0, Lo1/s;->e:Lq1/f;

    .line 19
    .line 20
    invoke-static {v0, v1, p1, p2}, LY/d;->D(Lq1/i;Lq1/f;LG/p;I)V

    .line 21
    .line 22
    .line 23
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 24
    .line 25
    return-object p1
.end method
