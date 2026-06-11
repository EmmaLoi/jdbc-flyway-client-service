import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ClientService {
    private static final int MIN_NAME_LENGTH = 2;
    private static final int MAX_NAME_LENGTH = 1000;

    public long create(String name) {
        validateName(name);

        String sql = "INSERT INTO client (name) VALUES (?)";

        try {
            Connection connection = Database.getInstance().getConnection();

            try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                statement.setString(1, name);
                statement.executeUpdate();

                try (ResultSet keys = statement.getGeneratedKeys()) {
                    if (keys.next()) {
                        return keys.getLong(1);
                    }
                }

                throw new RuntimeException("Failed to create client");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public String getById(long id) {
        validateId(id);

        String sql = "SELECT name FROM client WHERE id = ?";

        try {
            Connection connection = Database.getInstance().getConnection();

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setLong(1, id);

                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        return resultSet.getString("name");
                    }
                }

                throw new RuntimeException("Client not found by id: " + id);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void setName(long id, String name) {
        validateId(id);
        validateName(name);

        String sql = "UPDATE client SET name = ? WHERE id = ?";

        try {
            Connection connection = Database.getInstance().getConnection();

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, name);
                statement.setLong(2, id);

                int updatedRows = statement.executeUpdate();

                if (updatedRows == 0) {
                    throw new RuntimeException("Client not found by id: " + id);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteById(long id) {
        validateId(id);

        String sql = "DELETE FROM client WHERE id = ?";

        try {
            Connection connection = Database.getInstance().getConnection();

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setLong(1, id);

                int deletedRows = statement.executeUpdate();

                if (deletedRows == 0) {
                    throw new RuntimeException("Client not found by id: " + id);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Client> listAll() {
        List<Client> clients = new ArrayList<>();

        String sql = "SELECT id, name FROM client ORDER BY id";

        try {
            Connection connection = Database.getInstance().getConnection();

            try (PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    clients.add(new Client(
                            resultSet.getLong("id"),
                            resultSet.getString("name")
                    ));
                }
            }

            return clients;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void validateName(String name) {
        if (name == null || name.length() < MIN_NAME_LENGTH || name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("Client name must be from 2 to 1000 characters");
        }
    }

    private void validateId(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Client id must be positive");
        }
    }
}