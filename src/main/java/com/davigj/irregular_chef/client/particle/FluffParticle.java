package com.davigj.irregular_chef.client.particle;

import com.davigj.irregular_chef.core.other.compat.EnvironmentalCompat;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import static com.davigj.irregular_chef.core.other.compat.ModConstants.ENVIRONMENTAL;

public class FluffParticle extends TextureSheetParticle {
    private static final float GROW_UP = 1.0F / 240.0F;
    private static final float SHRIVEL_UP = 1.0F / 160.0F;

    FluffParticle(ClientLevel level, double p_105920_, double p_105921_, double p_105922_, double p_105923_, double p_105924_, double p_105925_) {
        super(level, p_105920_, p_105921_, p_105922_, 0.0D, 0.0D, 0.0D);
        this.friction = 0.7F;
        this.gravity = 0.5F;
        this.xd *= (double)0.1F;
        this.yd *= (double)0.1F;
        this.zd *= (double)0.1F;
        this.xd += p_105923_ * 0.4D;
        this.yd += p_105924_ * 0.4D;
        this.zd += p_105925_ * 0.4D;
        float f = (float)(Math.random() * (double)0.3F + (double)0.6F);
        this.rCol = f;
        this.gCol = f;
        this.bCol = f;
        this.quadSize *= 1.5F;
        this.lifetime = 400;
        this.age += level.random.nextInt(80);
        this.hasPhysics = true;
        this.tick();
    }

    public void tick() {
        super.tick();
        if (ENVIRONMENTAL && this.lifetime - this.age == 1 || this.age == 300) {
            EnvironmentalCompat.spawnCattailParticles(this.level, this.random, this.x, this.y, this.z);
        }
        if (this.onGround) this.age += 3;
        float t;
        if (this.age <= 240) {
            t = this.age * GROW_UP;
            this.quadSize *= 1.01F - 0.005F * t * t;
        } else {
            t = (this.age - 240) * SHRIVEL_UP;
            this.quadSize *= 0.995F - 0.005F * t * t;
        }
        this.gravity *= 1.01F;
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
    }

    @OnlyIn(Dist.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprite;
        public Provider(SpriteSet sprites) {
            this.sprite = sprites;
        }
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z,
                double xSpeed, double ySpeed, double zSpeed) {
            FluffParticle suspendedtownparticle = new FluffParticle(level, x, y, z, xSpeed, ySpeed, zSpeed);
            suspendedtownparticle.pickSprite(this.sprite);
            return suspendedtownparticle;
        }
    }
}
