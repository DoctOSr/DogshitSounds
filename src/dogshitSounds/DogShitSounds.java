package dogshitSounds;

import arc.Events;
import arc.audio.Sound;
import arc.files.Fi;
import arc.math.Mathf;
import arc.math.geom.Position;
import arc.struct.Seq;
import mindustry.Vars;
import mindustry.game.EventType.ClientLoadEvent;
import mindustry.gen.Unit;
import mindustry.mod.Mod;
import mindustry.type.UnitType;

public class DogShitSounds extends Mod{
    private static final Seq<Sound> pool = new Seq<>(false, 16);
    private static final Sound shuffler = new Shuffler();

    @Override
    public void init(){
        Events.on(ClientLoadEvent.class, e -> {
            try{
                acquire();
                apply();
            }catch(Throwable ignored){
            }
        });
    }

    private static void acquire(){
        if(!pool.isEmpty() || Vars.headless || Vars.mods == null) return;

        try{
            Fi dir = Vars.mods.getMod(DogShitSounds.class).root.child("sounds");
            if(!dir.exists()) return;

            dir.walk(file -> {
                if(file.isDirectory()) return;
                if(!file.extEquals("ogg") && !file.extEquals("mp3") && !file.extEquals("wav")) return;
                try{
                    Sound sound = new Sound(file);
                    sound.setMinInterval(-1);
                    pool.add(sound);
                }catch(Throwable ignored){
                }
            });
        }catch(Throwable ignored){
        }
    }

    private static void apply(){
        if(pool.isEmpty()) return;

        try{
            for(UnitType type : Vars.content.units()){
                type.deathSound = shuffler;
            }
        }catch(Throwable ignored){
        }
    }

    private static class Shuffler extends Sound{
        @Override
        public int at(Position pos, float volume, float pitch){
            if(pool.isEmpty()) return 0;
            // Interceptable missiles use the same unit-death sound hook as regular units.
            if(pos instanceof Unit){
                Unit unit = (Unit)pos;
                if(unit.isMissile() && unit.hittable()) return 0;
            }
            int i = (int)(Mathf.random() * pool.size);
            return pool.get(i).at(pos, volume, pitch);
        }
    }
}
