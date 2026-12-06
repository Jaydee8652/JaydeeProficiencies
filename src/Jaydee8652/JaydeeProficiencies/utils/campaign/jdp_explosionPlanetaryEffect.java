package Jaydee8652.JaydeeProficiencies.utils.campaign;

import com.fs.graphics.Sprite;
import com.fs.graphics.util.B;
import com.fs.graphics.util.GLListManager;
import com.fs.starfarer.api.campaign.CampaignEngineLayers;
import com.fs.starfarer.api.campaign.SectorEntityToken;
import com.fs.starfarer.api.combat.ViewportAPI;
import com.fs.starfarer.api.impl.campaign.BaseCustomEntityPlugin;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Vector2f;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class jdp_explosionPlanetaryEffect extends BaseCustomEntityPlugin {
    public static String EXPLOSION_PLANETARY_EFFECT = "jdp_explosionPlanetaryEffect";

    public jdp_explosionPlanetaryEffect() {
    }

    public void init(SectorEntityToken entity, Object pluginParams) {
        super.init(entity, pluginParams);
        entity.setDetectionRangeDetailsOverrideMult(0.75F);
        this.readResolve();
    }

    Object readResolve() {
        return this;
    }

    public void advance(float amount) {
        float freqMult = 1.0F;
    }

    public float getRenderRange() {
        return this.entity.getRadius() + 100.0F;
    }

    public void render(CampaignEngineLayers layer, ViewportAPI viewport) {
        float alphaMult = viewport.getAlphaMult();

        if (this.shieldTex != null || this.shieldTex2 != null) {
            Object var21 = new ArrayList();
            ((java.util.List) var21).add(new Vector2f());
            ((java.util.List) var21).add(new Vector2f());
            if (this.shieldJitter != null) {
                this.shieldJitter.render((Sprite) null, 0.0F, 0.0F, this.maxShieldJitter, this.numShieldJitterCopies * 2);
                var21 = this.shieldJitter.getCollatedOffsets();
            }

            for (int var23 = 0; var23 < ((java.util.List) var21).size(); var23 += 2) {
                Vector2f var25 = (Vector2f) ((java.util.List) var21).get(var23);
                Vector2f var27 = (Vector2f) ((List) var21).get(var23 + 1);
                if (this.shieldTex != null) {
                    Color var29 = this.spec.getShieldColor();
                    if (var29 == null) {
                        var29 = Color.white;
                    }

                    GL11.glBlendFunc(770, 1);
                    B.new (B.Ô00000(Color.white, var2));
                    float var9 = (float) var29.getRed() / 255.0F;
                    float var10 = (float) var29.getGreen() / 255.0F;
                    float var11 = (float) var29.getBlue() / 255.0F;
                    float var12 = (float) var29.getAlpha() / 255.0F * var2;
                    this.fb.rewind();
                    float var13 = 0.2F;
                    float var14 = 1.0F;
                    this.fb.put(new float[]{var9 * var13, var10 * var13, var11 * var13, var12 * 1.0F});
                    this.fb.flip();
                    GL11.glMaterial(1028, 4608, this.fb);
                    this.fb.rewind();
                    this.fb.put(new float[]{var9 * var14, var10 * var14, var11 * var14, var12 * 1.0F});
                    this.fb.flip();
                    GL11.glMaterial(1028, 4609, this.fb);
                    this.fb.rewind();
                    this.fb.put(new float[]{var1.x, var1.y, this.radius * 100.0F, 1.0F});
                    this.fb.flip();
                    GL11.glLight(16384, 4611, this.fb);
                    GL11.glPushMatrix();
                    GL11.glTranslatef(var1.x + var25.x, var1.y + var25.y, 0.0F);
                    GL11.glTranslatef(0.0F, 0.0F, 100.0F);
                    GL11.glRotatef(this.tilt, 0.0F, 0.0F, 1.0F);
                    GL11.glRotatef(this.pitch, 1.0F, 0.0F, 0.0F);
                    GL11.glRotatef(this.angle, 0.0F, 1.0F, 0.0F);
                    GL11.glRotatef(-90.0F, 1.0F, 0.0F, 0.0F);
                    this.shieldTex.bind();
                    var3 = GLListManager.callList(this.listToken4);
                    if (!var3) {
                        this.listToken4 = GLListManager.beginList();
                        this.s.draw(this.radius * this.scale * (1.0F + this.spec.getShieldThickness()), this.detail, this.detail);
                        GLListManager.endList();
                    }

                    GL11.glPopMatrix();
                }

                if (this.shieldTex2 != null) {
                    Color var30 = this.spec.getShieldColor2();
                    if (var30 == null) {
                        var30 = Color.white;
                    }

                    GL11.glBlendFunc(770, 771);
                    GL11.glBlendFunc(770, 1);
                    B.new (B.Ô00000(Color.white, var2));
                    float var31 = (float) var30.getRed() / 255.0F;
                    float var32 = (float) var30.getGreen() / 255.0F;
                    float var33 = (float) var30.getBlue() / 255.0F;
                    float var34 = (float) var30.getAlpha() / 255.0F * var2;
                    this.fb.rewind();
                    float var35 = 0.2F;
                    float var36 = 1.0F;
                    this.fb.put(new float[]{var31 * var35, var32 * var35, var33 * var35, var34 * 1.0F});
                    this.fb.flip();
                    GL11.glMaterial(1028, 4608, this.fb);
                    this.fb.rewind();
                    this.fb.put(new float[]{var31 * var36, var32 * var36, var33 * var36, var34 * 1.0F});
                    this.fb.flip();
                    GL11.glMaterial(1028, 4609, this.fb);
                    this.fb.rewind();
                    this.fb.put(new float[]{var1.x, var1.y, this.radius * 100.0F, 1.0F});
                    this.fb.flip();
                    GL11.glLight(16384, 4611, this.fb);
                    GL11.glPushMatrix();
                    GL11.glTranslatef(var1.x + var27.x, var1.y + var27.y, 0.0F);
                    GL11.glTranslatef(0.0F, 0.0F, 100.0F);
                    GL11.glRotatef(this.tilt, 0.0F, 0.0F, 1.0F);
                    GL11.glRotatef(this.pitch, 1.0F, 0.0F, 0.0F);
                    GL11.glRotatef(this.angle, 0.0F, 1.0F, 0.0F);
                    GL11.glRotatef(-90.0F, 1.0F, 0.0F, 0.0F);
                    this.shieldTex2.bind();
                    var3 = GLListManager.callList(this.listToken5);
                    if (!var3) {
                        this.listToken5 = GLListManager.beginList();
                        this.s.draw(this.radius * this.scale * (1.0F + this.spec.getShieldThickness2()), this.detail, this.detail);
                        GLListManager.endList();
                    }

                    GL11.glPopMatrix();
                }
            }
        }

        GL11.glPopMatrix();
        GL11.glDisable(2884);
        GL11.glDisable(2896);
    }
}