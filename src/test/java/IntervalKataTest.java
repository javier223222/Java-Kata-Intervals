import org.example.Interval;
import org.example.IntervalKata;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

public class IntervalKataTest {
    private final IntervalKata intervalKata=new IntervalKata();
    private static void assertEntries(List<Interval> actual,Interval[] expected){
        assertEquals(actual.size(),expected.length,"Unexpected Error");
        for (int i = 0; i < actual.size(); i++) {
            assertEquals(expected[i].start(),actual.get(i).start());
            assertEquals(expected[i].end(),actual.get(i).end());


        }


    }
    @Test
    void clasicExample(){
        List<Interval> input=new ArrayList<>();
        input.add(new Interval(1, 3));
        input.add(new Interval(2,6));
        input.add(new Interval(8,10));
        input.add(new Interval(15,18));
        Interval[]expected={
                new Interval(1,6),
                new Interval(8,10),
                new Interval(15,18)

        };
        List<Interval> actual=intervalKata.merge(input);
        assertEntries(actual,expected);
    }
    @Test
    void unorderendInput(){
        List<Interval> input=new ArrayList<>();
        input.add(new Interval(8, 10));
        input.add(new Interval(1,4));
        input.add(new Interval(2,3));
        Interval[]expected={
                new Interval(1,4),
                new Interval(8,10),
        };
        List<Interval> actual=intervalKata.merge(input);
        assertEntries(actual,expected);
    }
    @Test
    void touchStartEnd(){
        List<Interval> input=new ArrayList<>();
        input.add(new Interval(1, 2));
        input.add(new Interval(2,3));
        input.add(new Interval(3,4));
        Interval[]expected={
                new Interval(1,4)
        };
        List<Interval> actual=intervalKata.merge(input);
        assertEntries(actual,expected);

    }
    @Test
    void oneContainsOthers(){
        List<Interval> input=new ArrayList<>();
        input.add(new Interval(1, 10));
        input.add(new Interval(2,3));
        input.add(new Interval(4,8));
        Interval[]expected={
                new Interval(1,10)
        };
        List<Interval> actual=intervalKata.merge(input);
        assertEntries(actual,expected);
    }
    @Test
    void withoutOverlaps(){
        List<Interval> input=new ArrayList<>();
        input.add(new Interval(1, 2));
        input.add(new Interval(4,5));
        input.add(new Interval(7,9));
        Interval[]expected={
                new Interval(1,2),
                new Interval(4,5),
                new Interval(7,9)
        };
        List<Interval> actual=intervalKata.merge(input);
        assertEntries(actual,expected);
    }
    @Test
    void duplicates(){
        List<Interval> input=new ArrayList<>();
        input.add(new Interval(1, 3));
        input.add(new Interval(1,3));
        input.add(new Interval(2,2));
        Interval[]expected={
                new Interval(1,3)
        };
        List<Interval> actual=intervalKata.merge(input);
        assertEntries(actual,expected);
    }
    @Test
    void negativesMixed(){
        List<Interval> input=new ArrayList<>();
        input.add(new Interval(-10, -5));
        input.add(new Interval(-6,-1));
        input.add(new Interval(0,2));
        Interval[]expected={
                new Interval(-10,-1),
                new Interval(0,2)
        };
        List<Interval> actual=intervalKata.merge(input);
        assertEntries(actual,expected);
    }
    @Test
    void intervalsByOnePoint(){
        List<Interval> input=new ArrayList<>();
        input.add(new Interval(5, 5));
        input.add(new Interval(5,6));
        input.add(new Interval(7,7));
        Interval[]expected={
                new Interval(5,6),
                new Interval(7,7)
        };
        List<Interval> actual=intervalKata.merge(input);
        assertEntries(actual,expected);
    }
    @Test
    void parcialOverLaps(){
        List<Interval> input=new ArrayList<>();
        input.add(new Interval(1, 4));
        input.add(new Interval(3,5));
        input.add(new Interval(6,8));
        input.add(new Interval(7,9));
        Interval[]expected={
                new Interval(1,5),
                new Interval(6,9)
        };
        List<Interval> actual=intervalKata.merge(input);
        assertEntries(actual,expected);
    }
    @Test
    void EmptyList(){
        List<Interval> input=new ArrayList<>();
        Interval[]expected={

        };
        List<Interval> actual=intervalKata.merge(input);
        assertEntries(actual,expected);
    }

}
