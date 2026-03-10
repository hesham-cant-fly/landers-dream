package com.hesham_cant_fly.landers_dream;

import org.jspecify.annotations.Nullable;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SimpleAnimatedParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class ParrySparkParticle extends SimpleAnimatedParticle
{
	public static float PEAK_SIZE = 1f;
	public static float INITIAL_SIZE = 0.6f;
    ParrySparkParticle(final ClientLevel level,
                                 final double x, final double y, final double z,
                                 final double xd, final double yd, final double zd,
                                 final SpriteSet sprites)
	{
        super(level, x, y, z, sprites, 0.0125F);

        this.xd = xd;
        this.yd = yd;
        this.zd = zd;

        this.lifetime = 6; // short flash

        this.gravity = 0.0f;

        this.rCol = 1.0f;
        this.gCol = 0.9f;
        this.bCol = 0.2f;

        this.quadSize = INITIAL_SIZE;

        this.setSpriteFromAge(sprites);
    }

    @Override
    public void tick()
	{
        super.tick();

        final float life = (float) age / lifetime;

        // ultrakill-style flash scaling
        this.quadSize = PEAK_SIZE * (1.0f - life);

        // fade out
        this.alpha = 1.0f - life;

        // slight outward slowdown
        this.xd *= 0.92;
        this.yd *= 0.92;
        this.zd *= 0.92;
    }

	@Environment(EnvType.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType>
	{
        private final SpriteSet sprites;

        public Provider(final SpriteSet sprites)
		{
            this.sprites = sprites;
        }


		@Override
        public @Nullable Particle createParticle(
			final SimpleParticleType type,
			final ClientLevel level,
			final double x, final double y, final double z,
			final double xd, final double yd, final double zd,
			RandomSource randomSource)
		{
            final ParrySparkParticle p =
                new ParrySparkParticle(level, x, y, z, xd, yd, zd, sprites);

            return p;
        }
    }
}
