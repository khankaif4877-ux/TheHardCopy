import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.client.BookShopSystem.BaseUtility.BaseClass;
import com.client.BookShopSystem.ListenerUtility.ListenerUtility;

@Listeners(ListenerUtility.class)
public class ModuleOne extends BaseClass {

	@Test
	public void myNewTest() {

	}

}
