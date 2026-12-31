.class public final synthetic Lcom/nexvo/mods/MainActivityKt$$ExternalSyntheticLambda18;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f$0:Landroid/content/SharedPreferences;

.field public final synthetic f$1:Lkotlin/jvm/functions/Function0;

.field public final synthetic f$2:I


# direct methods
.method public synthetic constructor <init>(Landroid/content/SharedPreferences;Lkotlin/jvm/functions/Function0;I)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/nexvo/mods/MainActivityKt$$ExternalSyntheticLambda18;->f$0:Landroid/content/SharedPreferences;

    iput-object p2, p0, Lcom/nexvo/mods/MainActivityKt$$ExternalSyntheticLambda18;->f$1:Lkotlin/jvm/functions/Function0;

    iput p3, p0, Lcom/nexvo/mods/MainActivityKt$$ExternalSyntheticLambda18;->f$2:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 0
    iget-object v0, p0, Lcom/nexvo/mods/MainActivityKt$$ExternalSyntheticLambda18;->f$0:Landroid/content/SharedPreferences;

    iget-object v1, p0, Lcom/nexvo/mods/MainActivityKt$$ExternalSyntheticLambda18;->f$1:Lkotlin/jvm/functions/Function0;

    iget v2, p0, Lcom/nexvo/mods/MainActivityKt$$ExternalSyntheticLambda18;->f$2:I

    check-cast p1, Landroidx/compose/runtime/Composer;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-static {v0, v1, v2, p1, p2}, Lcom/nexvo/mods/MainActivityKt;->$r8$lambda$Zqt2pBBKh9L1t0SidRbkvO1WiqE(Landroid/content/SharedPreferences;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/Composer;I)Lkotlin/Unit;

    move-result-object p1

    return-object p1
.end method
