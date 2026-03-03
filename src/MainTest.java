import org.junit.Test;

import static org.junit.Assert.assertEquals;


public class  MainTest {


    @Test
    public void somma() {
        int result = Main.somma(10,10);
        assertEquals(20,result);
    }
}