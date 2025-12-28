package dogshitSounds;

import arc.*;
import arc.audio.Sound;
import arc.files.Fi;
import arc.struct.Seq;
import arc.util.*;
import mindustry.Vars;
import mindustry.game.EventType.*;
import mindustry.mod.*;
import mindustry.ui.dialogs.*;

public class DogShitSounds extends Mod {
    public static Seq<Sound> dogshitSounds = new Seq<>();

    @Override
    public void init() {
        Events.on(ClientLoadEvent.class, e -> {
            if (!dogshitSounds.isEmpty()) {
                Vars.content.units().each(u -> u.deathSound = dogshitSounds.random());
                Timer.schedule(() -> Vars.content.units().each(u -> u.deathSound = dogshitSounds.random()), 5f, 5f);
            }
        });
    }


    @Override
    public void loadContent() {
        Fi root = Vars.mods.getMod(getClass()).root.child("sounds");
        if (root.exists()) {
            root.walk(f -> {
                if (f.extEquals("ogg") || f.extEquals("mp3")) {
                    dogshitSounds.add(new Sound(f));
                }
            });
        }
    }

}
