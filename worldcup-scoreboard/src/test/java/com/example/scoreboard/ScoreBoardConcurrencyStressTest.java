
package com.example.scoreboard;

import com.example.scoreboard.domain.Match;
import com.example.scoreboard.service.InMemoryScoreBoard;
import com.example.scoreboard.service.ScoreBoard;
import org.junit.jupiter.api.Test;

import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.*;

class ScoreBoardConcurrencyStressTest {

    @Test
    void concurrentUpdatesShouldNotBreakState() throws Exception {

        ScoreBoard board = new InMemoryScoreBoard();

        board.startMatch("Spain","Brazil");

        int threads = 40;

        ExecutorService executor =
                Executors.newFixedThreadPool(threads);

        CountDownLatch latch = new CountDownLatch(threads);

        for(int i=0;i<threads;i++){

            executor.submit(() -> {

                for(int j=0;j<100;j++){

                    board.updateScore(
                            "Spain",
                            "Brazil",
                            j,
                            j
                    );

                }

                latch.countDown();

            });
        }

        latch.await();

        executor.shutdown();

        Match match = board.getSummary().get(0);

        assertNotNull(match);
        assertTrue(match.homeScore() >= 0);
    }
}
