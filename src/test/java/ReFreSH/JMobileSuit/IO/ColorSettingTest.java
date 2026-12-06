package ReFreSH.JMobileSuit.IO;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * ColorSetting 的默认配色和类型选择测试。
 */
public class ColorSettingTest {

    /**
     * 测试目的：验证默认配色配置完整且符合约定。
     * 测试用例：通过 getInstance 获取默认配置，逐项检查各输出类型对应的颜色。
     */
    @Test
    public void testDefaultColors() {
        ColorSetting setting = ColorSetting.getInstance();
        assertNotNull(setting);
        assertEquals(ConsoleColor.White, setting.DefaultColor);
        assertEquals(ConsoleColor.Magenta, setting.PromptColor);
        assertEquals(ConsoleColor.Red, setting.ErrorColor);
        assertEquals(ConsoleColor.Green, setting.AllOkColor);
        assertEquals(ConsoleColor.Yellow, setting.ListTitleColor);
        assertEquals(ConsoleColor.DarkCyan, setting.CustomInformationColor);
        assertEquals(ConsoleColor.DarkBlue, setting.InformationColor);
    }

    /**
     * 测试目的：验证未指定自定义颜色时，按输出类型返回对应默认颜色。
     * 测试用例：覆盖 Default、Prompt、Error、AllOk、ListTitle、CustomInfo、MobileSuitInfo。
     */
    @Test
    public void testSelectColorByOutputType() {
        ColorSetting setting = ColorSetting.getInstance();
        assertEquals(ConsoleColor.White, ColorSetting.selectColor(OutputType.Default, null, setting));
        assertEquals(ConsoleColor.Magenta, ColorSetting.selectColor(OutputType.Prompt, null, setting));
        assertEquals(ConsoleColor.Red, ColorSetting.selectColor(OutputType.Error, null, setting));
        assertEquals(ConsoleColor.Green, ColorSetting.selectColor(OutputType.AllOk, null, setting));
        assertEquals(ConsoleColor.Yellow, ColorSetting.selectColor(OutputType.ListTitle, null, setting));
        assertEquals(ConsoleColor.DarkCyan, ColorSetting.selectColor(OutputType.CustomInfo, null, setting));
        assertEquals(ConsoleColor.DarkBlue, ColorSetting.selectColor(OutputType.MobileSuitInfo, null, setting));
    }

    /**
     * 测试目的：验证自定义颜色优先于输出类型的默认颜色。
     * 测试用例：Error 类型传入 Blue，应返回 Blue 而不是默认的 Red。
     */
    @Test
    public void testCustomColorOverridesDefault() {
        ColorSetting setting = ColorSetting.getInstance();
        assertEquals(ConsoleColor.Blue, ColorSetting.selectColor(OutputType.Error, ConsoleColor.Blue, setting));
    }

    /**
     * 测试目的：验证 ConsoleColor.Null 被视为未指定颜色。
     * 测试用例：Prompt 类型传入 ConsoleColor.Null，应返回默认的 Magenta。
     */
    @Test
    public void testNullColorUsesDefault() {
        ColorSetting setting = ColorSetting.getInstance();
        assertEquals(ConsoleColor.Magenta, ColorSetting.selectColor(OutputType.Prompt, ConsoleColor.Null, setting));
    }
}
