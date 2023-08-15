package fr.wahsarcraft.arakeri10.wahsarutils.Items.materials;

import fr.wahsarcraft.arakeri10.wahsarutils.Items.item.WahsarItem;
import fr.wahsarcraft.arakeri10.wahsarutils.WahsarUtils;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.LazyLoadedValue;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.function.Supplier;

public enum WahsarArmorMaterials implements ArmorMaterial {
    VYROXERES("vyroxeres", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    BRONZE("bronze", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    STEELEAF("steeleaf", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    DAMASCUS_STEEL("damascus_steel", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    SILVER("silver", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    MITHRIL("mithril", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    ORICHALCUM("orichalcum", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    CERUCLASE("ceruclase", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    VULCANITE("vulcanite", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    STEEL("steel", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    CELENEGIL("celenegil", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    ARCTICARMOR("arcticarmor", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    PLATINUM("platinum", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    BRASS("brass", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    NAGA("naga", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    TARTARITE("tartarite", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    ADAMANTINE("adamantine", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    SHADOW_IRON("shadow_iron", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    AMORDRINE("amordrine", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    DESICHALKOS("desichalkos", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    ELECTRUM("electrum", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    INOLASHITE("inolashite", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    COPPER("copper", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get())),
    EMERALD("emerald", 0, new int[]{0, 0, 0, 0}, 0, SoundEvents.ARMOR_EQUIP_NETHERITE, 0.0f, 0.0f, () -> Ingredient.of(WahsarItem.WAHSAR_LOGO.get()));;

    private static final int[] HEALTH_PER_SLOT = new int[]{13, 15, 16, 11};
    private final String name;
    private final int durabilityMultiplier;
    private final int[] slotProtections;
    private final int enchantmentValue;
    private final SoundEvent sound;
    private final float toughness;
    private final float knockbackResistance;
    private final LazyLoadedValue<Ingredient> repairIngredient;

    private WahsarArmorMaterials(String pName, int pDurabilityMultiplier, int[] pSlotProtections, int pEnchantmentValue, SoundEvent pSound, float pToughness, float pKnockbackResistance, Supplier<Ingredient> pRepairIngredient) {
        this.name = pName;
        this.durabilityMultiplier = pDurabilityMultiplier;
        this.slotProtections = pSlotProtections;
        this.enchantmentValue = pEnchantmentValue;
        this.sound = pSound;
        this.toughness = pToughness;
        this.knockbackResistance = pKnockbackResistance;
        this.repairIngredient = new LazyLoadedValue<>(pRepairIngredient);
    }

    public int getDurabilityForSlot(EquipmentSlot pSlot) {
        return HEALTH_PER_SLOT[pSlot.getIndex()] * this.durabilityMultiplier;
    }

    public int getDefenseForSlot(EquipmentSlot pSlot) {
        return this.slotProtections[pSlot.getIndex()];
    }

    public int getEnchantmentValue() {
        return this.enchantmentValue;
    }

    public SoundEvent getEquipSound() {
        return this.sound;
    }

    public Ingredient getRepairIngredient() {
        return this.repairIngredient.get();
    }

    public String getName() {
        return WahsarUtils.MODID + ":" + this.name;
    }

    public float getToughness() {
        return this.toughness;
    }

    /**
     * Gets the percentage of knockback resistance provided by armor of the material.
     */
    public float getKnockbackResistance() {
        return this.knockbackResistance;
    }

}
