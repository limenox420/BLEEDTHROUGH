package com.bleedthrough.meatscape.core.registry;

import net.minecraftforge.common.util.ForgeSoundType;

/** Custom block sound group for living tissue; suppliers resolved lazily after sound registration. */
public final class MeatscapeSoundTypes {
    public static final ForgeSoundType FLESH = new ForgeSoundType(1.0F, 0.85F,
            () -> MeatscapeSounds.FLESH_BREAK.get(),
            () -> MeatscapeSounds.FLESH_STEP.get(),
            () -> MeatscapeSounds.FLESH_PLACE.get(),
            () -> MeatscapeSounds.FLESH_STEP.get(),
            () -> MeatscapeSounds.FLESH_BREAK.get());

    private MeatscapeSoundTypes() { }
}
