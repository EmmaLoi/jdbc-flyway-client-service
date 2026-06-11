import org.flywaydb.core.Flyway;

public class DatabaseMigrationService {
    public static void main(String[] args) {
        Flyway flyway = Flyway.configure()
                .dataSource("jdbc:h2:./test", null, null)
                .load();

        flyway.migrate();

        System.out.println("Database migration completed successfully");
    }
}