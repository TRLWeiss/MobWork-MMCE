package io.github.mobworkmmce.recipe;

import com.google.gson.JsonObject;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import hellfirepvp.modularmachinery.common.crafting.requirement.type.RequirementType;
import hellfirepvp.modularmachinery.common.machine.IOType;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;

public final class RequirementTypeMobWorker extends RequirementType<String, RequirementMobWorker> {
    @Override
    public ComponentRequirement<String, ? extends RequirementType<String, RequirementMobWorker>> createRequirement(IOType ignored, JsonObject json) {
        String entity = JsonUtils.getString(json, "entity");
        ResourceLocation id = new ResourceLocation(entity);
        double radius = JsonUtils.getFloat(json, "radius", 8.0F);
        double workDistance = JsonUtils.getFloat(json, "work-distance", 2.25F);
        int warmup = JsonUtils.getInt(json, "warmup", 20);
        int count = JsonUtils.getInt(json, "count", 1);
        if (radius < 1 || radius > 64) throw new IllegalArgumentException("radius must be between 1 and 64");
        if (workDistance < 1 || workDistance > radius) throw new IllegalArgumentException("work-distance must be between 1 and radius");
        if (warmup < 1 || warmup > 1200) throw new IllegalArgumentException("warmup must be between 1 and 1200 ticks");
        if (count < 1 || count > 32) throw new IllegalArgumentException("count must be between 1 and 32");
        return new RequirementMobWorker(this, id, radius, workDistance, warmup, count);
    }
}
