import dev.zeith.lzvm.jvm.*;
import dev.zeith.lzvm.molang.compiler.MoLangCompiler;
import dev.zeith.lzvm.program.LzProgramBody;
import dev.zeith.lzvm.vm.SimpleLzVariableStore;

public class TernaryMoLangTest
{
	public static void main(String[] args)
	{
		final MoLangCompiler molang = new MoLangCompiler();
		final LzJvmCompiler jvm = new LzJvmCompiler();
		
		// Step 1
		LzProgramBody body = molang.parseAndCompile("2 * math.ease_in_out_sine(0, 1, q.anim_time < 0.2 ? (q.anim_time / 0.2) : (q.anim_time < 0.8 ? 1 : (1 - (q.anim_time - 0.8) / 0.2)))");
		
		// Step 2
		LzFactory fac = jvm.expression(body);
		
		long start = System.currentTimeMillis();
		
		// Step 3
		SimpleLzVariableStore vars = new SimpleLzVariableStore();
		vars.registerReadVar("query.anim_time", () -> (System.currentTimeMillis() - start) % 100000L / 1000D);
		
		// Step 4
		LzExpression expr = fac.instantiate(vars);
		
		// Step 5
		for(int i = 0; i < 20; i++)
		{
			System.out.println(expr.get());
			try {Thread.sleep(50L);} catch(InterruptedException ignored) {}
		}
	}
}