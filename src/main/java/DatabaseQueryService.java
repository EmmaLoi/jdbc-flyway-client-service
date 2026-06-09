import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DatabaseQueryService {
    public List<MaxProjectCountClient> findMaxProjectsClient() {
        List<MaxProjectCountClient> result = new ArrayList<>();

        try {
            String sql = Files.readString(Path.of("sql/find_max_projects_client.sql"));
            Connection connection = Database.getInstance().getConnection();

            try (PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    String name = resultSet.getString("name");
                    int projectCount = resultSet.getInt("project_count");

                    result.add(new MaxProjectCountClient(name, projectCount));
                }
            }

            return result;
        } catch (IOException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<MaxSalaryWorker> findMaxSalaryWorker() {
        List<MaxSalaryWorker> result = new ArrayList<>();

        try {
            String sql = Files.readString(Path.of("sql/find_max_salary_worker.sql"));
            Connection connection = Database.getInstance().getConnection();

            try (PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    String name = resultSet.getString("name");
                    int salary = resultSet.getInt("salary");

                    result.add(new MaxSalaryWorker(name, salary));
                }
            }

            return result;
        } catch (IOException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<LongestProject> findLongestProject() {
        List<LongestProject> result = new ArrayList<>();

        try {
            String sql = Files.readString(Path.of("sql/find_longest_project.sql"));
            Connection connection = Database.getInstance().getConnection();

            try (PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    int name = resultSet.getInt("name");
                    int monthCount = resultSet.getInt("month_count");

                    result.add(new LongestProject(name, monthCount));
                }
            }

            return result;
        } catch (IOException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<YoungestEldestWorker> findYoungestEldestWorkers() {
        List<YoungestEldestWorker> result = new ArrayList<>();

        try {
            String sql = Files.readString(Path.of("sql/find_youngest_eldest_workers.sql"));
            Connection connection = Database.getInstance().getConnection();

            try (PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    String type = resultSet.getString("type");
                    String name = resultSet.getString("name");

                    result.add(new YoungestEldestWorker(
                            type,
                            name,
                            resultSet.getDate("birthday").toLocalDate()
                    ));
                }
            }

            return result;
        } catch (IOException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<ProjectPrice> printProjectPrices() {
        List<ProjectPrice> result = new ArrayList<>();

        try {
            String sql = Files.readString(Path.of("sql/print_project_prices.sql"));
            Connection connection = Database.getInstance().getConnection();

            try (PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    int name = resultSet.getInt("name");
                    int price = resultSet.getInt("price");

                    result.add(new ProjectPrice(name, price));
                }
            }

            return result;
        } catch (IOException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        DatabaseQueryService service = new DatabaseQueryService();

        System.out.println(service.findMaxProjectsClient());
        System.out.println(service.findMaxSalaryWorker());
        System.out.println(service.findLongestProject());
        System.out.println(service.findYoungestEldestWorkers());
        System.out.println(service.printProjectPrices());
    }
}