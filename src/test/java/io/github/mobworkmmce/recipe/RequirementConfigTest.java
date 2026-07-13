package io.github.mobworkmmce.recipe;

import com.google.gson.JsonParser;
import hellfirepvp.modularmachinery.common.machine.IOType;
import org.junit.Test;

import static org.junit.Assert.assertNotNull;

public class RequirementConfigTest {
    @Test public void acceptsValidConfig() {
        assertNotNull(new RequirementTypeMobWorker().createRequirement(IOType.INPUT,
            new JsonParser().parse("{\"entity\":\"minecraft:villager\",\"radius\":8,\"work-distance\":2,\"warmup\":20,\"count\":1}").getAsJsonObject()));
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsImpossibleDistance() {
        new RequirementTypeMobWorker().createRequirement(IOType.INPUT,
            new JsonParser().parse("{\"entity\":\"minecraft:villager\",\"radius\":2,\"work-distance\":3}").getAsJsonObject());
    }
}
