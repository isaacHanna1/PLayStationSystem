package playstation;

/**
 * Compatibility bridge for legacy code that still imports playstation.dataBase.
 * New database code should use playstation.db.Database directly.
 */
public class dataBase extends playstation.db.Database {
}
