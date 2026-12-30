package probe;
import net.minecraft.block.Blocks;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.world.biome.FoliageColors;
import net.minecraft.world.BlockRenderView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.registry.Registries;
public class Check implements net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint {
 public void onPreLaunch(){
  try{
   net.minecraft.SharedConstants.createGameVersion();net.minecraft.Bootstrap.initialize();
   new net.hecco.tintedflowers.BiomeTintedFlowers().onInitializeClient();
   var colors=BlockColors.create();
   int count=0;
   for(var block:Registries.BLOCK){
    String name=Registries.BLOCK.getId(block).getPath();
    if(!java.nio.file.Files.isRegularFile(java.nio.file.Path.of("../src/main/resources/assets/minecraft/blockstates/"+name+".json")))continue;
    var state=block.getDefaultState();
    if(colors.getColor(state,null,null,0)!=FoliageColors.getDefaultColor())throw new AssertionError(name+" fallback");
    for(int rgb:new int[]{0x68ad39,0xb5a86c}){
     var view=(BlockRenderView)java.lang.reflect.Proxy.newProxyInstance(getClass().getClassLoader(),new Class[]{BlockRenderView.class},(o,m,a)->{if(m.getName().equals("getColor"))return rgb;throw new AssertionError(m);});
     if(colors.getColor(state,view,BlockPos.ORIGIN,0)!=rgb)throw new AssertionError(name);
    }
    count++;
   }
   if(count!=30)throw new AssertionError(count);
   System.out.println("PASS 30 block providers with fallback and two simulated biome colors");
   Runtime.getRuntime().halt(0);
  }catch(Throwable e){e.printStackTrace();Runtime.getRuntime().halt(1);}
 }
}
