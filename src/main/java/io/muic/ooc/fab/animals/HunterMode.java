package io.muic.ooc.fab.animals;
/**
 * Hunter is immortal and acts as an ecosystem guardian.
 * - IDLE: just wanders, no killing.
 * - CULL_TIGERS: hunts tigers if foxes are endangered.
 * - CULL_FOXES: hunts foxes if rabbits are endangered.
 * - Returns to IDLE when balance recovers.
 */
public enum HunterMode {
    IDLE,
    CULL_TIGERS,
    CULL_FOXES
}
