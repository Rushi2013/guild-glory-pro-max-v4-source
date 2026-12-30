.class public final synthetic Lo1/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lkotlin/jvm/functions/Function1;

.field public final synthetic h:Lkotlin/jvm/functions/Function0;

.field public final synthetic i:Lkotlin/jvm/functions/Function0;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ILjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/p;->d:Ljava/lang/String;

    iput p2, p0, Lo1/p;->e:I

    iput-object p3, p0, Lo1/p;->f:Ljava/lang/String;

    iput-object p4, p0, Lo1/p;->g:Lkotlin/jvm/functions/Function1;

    iput-object p5, p0, Lo1/p;->h:Lkotlin/jvm/functions/Function0;

    iput-object p6, p0, Lo1/p;->i:Lkotlin/jvm/functions/Function0;

    iput p7, p0, Lo1/p;->j:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, LG/p;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lo1/p;->j:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, LG/d;->T(I)I

    .line 14
    .line 15
    .line 16
    move-result v7

    .line 17
    iget-object v0, p0, Lo1/p;->d:Ljava/lang/String;

    .line 18
    .line 19
    iget v1, p0, Lo1/p;->e:I

    .line 20
    .line 21
    iget-object v2, p0, Lo1/p;->f:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v3, p0, Lo1/p;->g:Lkotlin/jvm/functions/Function1;

    .line 24
    .line 25
    iget-object v4, p0, Lo1/p;->h:Lkotlin/jvm/functions/Function0;

    .line 26
    .line 27
    iget-object v5, p0, Lo1/p;->i:Lkotlin/jvm/functions/Function0;

    .line 28
    .line 29
    invoke-static/range {v0 .. v7}, LY/d;->y(Ljava/lang/String;ILjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;LG/p;I)V

    .line 30
    .line 31
    .line 32
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 33
    .line 34
    return-object p1
.end method
