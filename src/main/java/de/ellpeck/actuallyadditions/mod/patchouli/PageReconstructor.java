package de.ellpeck.actuallyadditions.mod.patchouli;

import de.ellpeck.actuallyadditions.api.ActuallyAdditionsAPI;
import de.ellpeck.actuallyadditions.mod.util.AssetUtil;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.display.FurnaceRecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.level.Level;
import vazkii.patchouli.client.book.BookContentsBuilder;
import vazkii.patchouli.client.book.BookEntry;
import vazkii.patchouli.client.book.gui.GuiBook;
import vazkii.patchouli.client.book.page.abstr.PageDoubleRecipe;

public class PageReconstructor extends PageDoubleRecipe<FurnaceRecipeDisplay> {
    @Override
    protected FurnaceRecipeDisplay loadRecipe(Level level, BookContentsBuilder builder, BookEntry entry, Identifier id, boolean link) {
        if (level == null || id == null) return null;
        for (var holder : ActuallyAdditionsAPI.CONVERSION_LASER_RECIPES) {
            if (!holder.id().identifier().equals(id)) continue;
            var recipe = holder.value();
            var output = recipe.getResultItem(level.registryAccess());
            if (link) entry.addRelevantStack(builder, output, pageNum);
            return new FurnaceRecipeDisplay(recipe.getInput().display(), SlotDisplay.Empty.INSTANCE,
                    new SlotDisplay.ItemStackSlotDisplay(ItemStackTemplate.fromNonEmptyStack(output)),
                    new SlotDisplay.ItemStackSlotDisplay(ItemStackTemplate.fromNonEmptyStack(recipe.getToastSymbol())), 0, 0);
        }
        return null;
    }

    @Override
    protected void drawRecipe(GuiGraphicsExtractor graphics, FurnaceRecipeDisplay display, ContextMap context,
                              int recipeX, int recipeY, int mouseX, int mouseY, boolean second) {
        graphics.blit(RenderPipelines.GUI_TEXTURED, AssetUtil.getBookletGuiLocation("gui_booklet_gadgets"),
                recipeX + 10, recipeY + 2, 80, 146, 68, 48, 256, 256);
        parent.drawCenteredStringNoShadow(graphics, getTitle(second).getVisualOrderText(), GuiBook.PAGE_WIDTH / 2, recipeY - 10, book.headerColor);
        var ingredients = display.ingredient().resolveForStacks(context);
        if (!ingredients.isEmpty()) {
            int index = (parent.getTicksInBook() / 20) % ingredients.size();
            parent.renderItemStack(graphics, recipeX + 11, recipeY + 15, mouseX, mouseY, ingredients.get(index));
        }
        parent.renderItemStack(graphics, recipeX + 33, recipeY + 15, mouseX, mouseY, display.craftingStation().resolveForFirstStack(context));
        parent.renderItemStack(graphics, recipeX + 57, recipeY + 15, mouseX, mouseY, display.result().resolveForFirstStack(context));
    }

    @Override
    public int getTextHeight() {
        return 60;
    }

    @Override
    public boolean shouldRenderText() {
        return true;
    }

    @Override
    protected int getRecipeHeight() {
        return 90;
    }
}
