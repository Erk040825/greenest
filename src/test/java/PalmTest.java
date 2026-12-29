import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
public class PalmTest {
    @Test
    void palmPaTreMeterBehoverEnOchEnHalvLiter(){
        Palm palm = new Palm("Testpalmen", 3.0);

        assertEquals(1.5, palm.literPerDag(), 0.0001);
    }

}
