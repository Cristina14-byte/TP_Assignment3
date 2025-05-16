package dataaccess;

import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.reflect.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

import connection.ConnectionFactory;

/**
 * Generic abstract DAO class to perform basic CRUD operations using java reflection
 * @param <T> type of the model
 */
public class AbstractDAO<T> {
    protected static final Logger LOGGER = Logger.getLogger(AbstractDAO.class.getName());

    private final Class<T> type;

    @SuppressWarnings("unchecked")
    public AbstractDAO() {
        this.type = (Class<T>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];

    }

    /**
     * Builds the name of the table by the name of the class
     * @return the name of the table
     */
    private String getTableName() {
        return type.getSimpleName().toLowerCase() + "s";
    }

    private String createSelectQuery(String field) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ");
        sb.append(" * ");
        sb.append(" FROM ");
        sb.append(getTableName());
        sb.append(" WHERE " + field + " = ?");
        return sb.toString();
    }

    private String findAllQuery() {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ");
        sb.append(" * ");
        sb.append(" FROM ");
        sb.append(getTableName());
        return sb.toString();
    }

    private String insertQuery() {
        StringBuilder sb = new StringBuilder();
        sb.append("INSERT INTO ");
        sb.append(getTableName());
        sb.append(" (");

        Field[] fields = type.getDeclaredFields();
        String fieldNames = Arrays.stream(fields)
                        .filter(f -> !f.getName().equals("id"))
                        .map(Field::getName)
                        .collect(Collectors.joining(", "));
        sb.append(fieldNames);

        sb.append(") VALUES (");

        String questionMarks = Arrays.stream(fields)
                        .filter(f -> !f.getName().equals("id"))
                        .map(f -> "?")
                        .collect(Collectors.joining(", "));
        sb.append(questionMarks);
        sb.append(")");

        return sb.toString();
    }

    private String updateQuery() {
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE ");
        sb.append(getTableName());
        sb.append(" SET ");

        Field[] fields = type.getDeclaredFields();
        String setClause = Arrays.stream(fields)
                .filter(f -> !f.getName().equals("id"))
                .map(f -> f.getName() + " = ?")
                .collect(Collectors.joining(", "));
        sb.append(setClause);

        sb.append(" WHERE id = ?");
        return sb.toString().replace(", WHERE", " WHERE");
    }

    private String deleteQuery() {
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM ");
        sb.append(getTableName());
        sb.append(" WHERE id = ?");
        return sb.toString().replace(", WHERE", " WHERE");
    }

    /**
     *
     * @return the list of the objects from the database or null
     */
    public List<T> findAll() {
        // TODO:
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        String query = findAllQuery();
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            resultSet = statement.executeQuery();

            return createObjects(resultSet);
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:findAll " + e.getMessage());
        } finally {
            ConnectionFactory.close(resultSet);
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }

        return null;
    }

    /**
     *
     * @param id the object's primary key
     * @return found object or null
     */
    public T findById(int id) {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        String query = createSelectQuery("id");
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            resultSet = statement.executeQuery();

            return createObjects(resultSet).get(0);
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:findById " + e.getMessage());
        } finally {
            ConnectionFactory.close(resultSet);
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
        return null;
    }

    /**
     * Builds a list of objects from the result set using reflection
     * @param resultSet the result set
     * @return list of populated objects
     */
    private List<T> createObjects(ResultSet resultSet) {
        List<T> list = new ArrayList<T>();
        Constructor[] ctors = type.getDeclaredConstructors();
        Constructor ctor = null;
        ctor = Arrays.stream(ctors)
                .filter(c -> c.getGenericParameterTypes().length == 0)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No default constructor found"));
        try {
            while (resultSet.next()) {
                ctor.setAccessible(true);
                T instance = (T)ctor.newInstance();
                Arrays.stream(type.getDeclaredFields()).forEach(field ->{
                    try {
                        String fieldName = field.getName();
                        Object value = resultSet.getObject(fieldName);
                        PropertyDescriptor propertyDescriptor = new PropertyDescriptor(fieldName, type);
                        Method method = propertyDescriptor.getWriteMethod();
                        method.invoke(instance, value);
                    } catch(Exception e){
                        LOGGER.log(Level.WARNING, type.getName() + "DAO:createObject " + e.getMessage());
                    }
                });
                list.add(instance);
            }
        } catch (InstantiationException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (SecurityException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        } catch (InvocationTargetException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Inserts an object to the database
     * @param t object to insert
     * @return the inserted object
     */
    public T insert(T t) {
        // TODO:
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        String query = insertQuery();
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            Field[] fields = type.getDeclaredFields();

            int[] paramIndex = {1};
            PreparedStatement finalStatement = statement;
            Arrays.stream(fields)
                    .filter(field -> !field.getName().equals("id"))
                    .forEach(field -> {
                        try{
                            field.setAccessible(true);
                            Object value = field.get(t);
                            finalStatement.setObject(paramIndex[0]++, value);
                        } catch (Exception e){
                            LOGGER.log(Level.WARNING, type.getName() + "DAO:insert " + e.getMessage());
                        }
                    });

            statement.executeUpdate();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:insert " + e.getMessage());
        } finally {
            ConnectionFactory.close(resultSet);
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
        return t;
    }

    /**
     * Updates a project from the database
     * @param t the object that needs to be updated
     * @return the updated project
     */
    public T update(T t) {
        // TODO:
        Connection connection = null;
        PreparedStatement statement = null;
        String query = updateQuery();

        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);

            Field[] fields = type.getDeclaredFields();
            int[] paramIndex = {1};
            final Object[] idValue = {null};

            PreparedStatement finalStatement = statement;
            Arrays.stream(fields).forEach(field -> {
               try{
                   field.setAccessible(true);
                   if(!field.getName().equals("id")) {
                       Object value = field.get(t);
                       finalStatement.setObject(paramIndex[0]++, value);
                   } else{
                       idValue[0] = field.get(t);
                   }
               } catch (Exception e){
                   LOGGER.log(Level.WARNING, type.getName() + "DAO:update " + e.getMessage());
               }
            });

            statement.setObject(paramIndex[0], idValue[0]);
            statement.executeUpdate();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:update " + e.getMessage());
        } finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
        return t;
    }

    /**
     * Deletes the object from the database by ID
     * @param id the primary key
     */
    public void delete(int id) {
        //TODO
        Connection connection = null;
        PreparedStatement statement = null;
        String query = deleteQuery();

        try{
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch(SQLException e){
            LOGGER.log(Level.WARNING, type.getName() + "DAO:delete " + e.getMessage());
        } finally {
            ConnectionFactory.close(statement);
            ConnectionFactory.close(connection);
        }
    }
}