package io.github.mobworkmmce.recipe;

import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import hellfirepvp.modularmachinery.common.crafting.helper.CraftCheck;
import hellfirepvp.modularmachinery.common.crafting.helper.ProcessingComponent;
import hellfirepvp.modularmachinery.common.crafting.helper.RecipeCraftingContext;
import hellfirepvp.modularmachinery.common.integration.recipe.RecipeLayoutPart;
import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.modifier.RecipeModifier;
import io.github.mobworkmmce.registry.ModContent;
import io.github.mobworkmmce.tile.TileWorkstation;
import io.github.mobworkmmce.work.WorkManager;
import net.minecraft.util.ResourceLocation;

import javax.annotation.Nonnull;
import java.awt.Point;
import java.util.Collections;
import java.util.List;

public final class RequirementMobWorker extends ComponentRequirement.PerTick<String, RequirementTypeMobWorker> {
    private final ResourceLocation entityId;
    private final double radius;
    private final double workDistance;
    private final int warmup;
    private final int count;

    RequirementMobWorker(RequirementTypeMobWorker type, ResourceLocation entityId, double radius, double workDistance, int warmup, int count) {
        super(type, IOType.INPUT);
        this.entityId = entityId;
        this.radius = radius;
        this.workDistance = workDistance;
        this.warmup = warmup;
        this.count = count;
    }

    @Override public boolean isValidComponent(ProcessingComponent<?> c, RecipeCraftingContext ctx) {
        return c.getComponent().getComponentType().equals(ModContent.WORKSTATION_COMPONENT)
            && c.getProvidedComponent() instanceof TileWorkstation;
    }

    private CraftCheck check(ProcessingComponent<?> c) {
        TileWorkstation tile = (TileWorkstation) c.getProvidedComponent();
        int active = WorkManager.INSTANCE.requestWorkers(tile, entityId, radius, workDistance, warmup, count);
        return active >= count ? CraftCheck.success() : CraftCheck.failure("craftcheck.failure.mobworkmmce.mob_worker");
    }

    @Nonnull @Override public CraftCheck canStartCrafting(ProcessingComponent<?> c, RecipeCraftingContext ctx, List<hellfirepvp.modularmachinery.common.crafting.helper.ComponentOutputRestrictor> r) { return check(c); }
    @Nonnull @Override public CraftCheck doIOTick(ProcessingComponent<?> c, RecipeCraftingContext ctx) { return check(c); }
    @Override public RequirementMobWorker deepCopy() { return (RequirementMobWorker) new RequirementMobWorker(requirementType, entityId, radius, workDistance, warmup, count).postDeepCopy(this); }
    @Override public RequirementMobWorker deepCopyModified(List<RecipeModifier> modifiers) { return deepCopy(); }
    @Nonnull @Override public String getMissingComponentErrorMessage(IOType io) { return "component.missing.mobworkmmce.workstation"; }

    @Override public JEIComponent<String> provideJEIComponent() { return null; }
}
