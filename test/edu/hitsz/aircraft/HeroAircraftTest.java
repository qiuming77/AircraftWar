package edu.hitsz.aircraft;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;



class HeroAircraftTest {
    private HeroAircraft heroAircraft;

    @BeforeEach
    void setUp() {
        heroAircraft = HeroAircraft.getInstance();

    }

    @AfterEach
    void tearDown() {
        heroAircraft = null;
    }

    @Test
    void decreaseHp() {
        heroAircraft.decreaseHp(10);
        assertEquals(190, heroAircraft.getHp(), "HeroAircraft should have 90 HP after decreasing by 10.");
    }

    @Test
    void getHp() {
        assertEquals(200, heroAircraft.getHp(), "Initial HP should be 100 as set in setUp method.");
    }

    @Test
    void getSpeedY() {

        assertEquals(0, heroAircraft.getSpeedY(), "The speed of the hero machine in the Y direction should be 1 ");
    }
}