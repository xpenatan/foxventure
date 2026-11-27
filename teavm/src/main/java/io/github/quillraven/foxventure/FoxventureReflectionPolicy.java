package io.github.quillraven.foxventure;

import com.github.xpenatan.gdx.teavm.backends.shared.config.reflection.GdxReflectionHelper;
import org.teavm.extension.Autoregistered;
import org.teavm.extension.spi.reflection.SimpleReflectionPolicy;

@Autoregistered
public class FoxventureReflectionPolicy extends SimpleReflectionPolicy {
    @Override
    protected void setup() {
        GdxReflectionHelper.applyDefaults(this::selectClasses);

        // ui.json names the generator, and FreeTypist deserializes its parameters with libGDX Json.
        selectClass("com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator").foundByName();
        selectClass("com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator$FreeTypeFontParameter")
                .reflectableFields(field -> true)
                .reflectableMethods(method -> method.isConstructor() && withParameterCount(0).test(method));
    }
}
