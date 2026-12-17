package com.banking.database;

import java.util.UUID;
import java.util.logging.Logger;

import com.banking.exception.InvalidAccountException;
import com.banking.exception.InvalidCustomerException;
import com.banking.model.*;

import java.util.HashSet;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.mapstruct.factory.Mappers;
import com.banking.utility.CustomerMapper;

public class DatabaseConnection {
	
	private static final Logger logger = Logger.getLogger(DatabaseConnection.class.getName());
	
	CustomerMapper mapper = Mappers.getMapper(CustomerMapper.class);
	
	public Connection getConnection() {
		String dbURL = "jdbc:mysql://localhost:3306/banking?allowPublicKeyRetrieval=true&useSSL=false";
		String dbUsername = "root";
		String dbPassword = "d3v|Lhijinx";
		
		try {
			Connection conn = DriverManager.getConnection(dbURL, dbUsername, dbPassword);
			
			if(conn != null) {
				return conn;
			}
			else {
				System.out.println("Incorrect Credentials");
			}
		}
		catch(SQLException e) {
			System.out.println("DB Connection unsuccessful.\n"+e.getMessage());
			e.printStackTrace();
		}
		return null;
	}
	
	public Customer mapCustomerRow(ResultSet result) throws SQLException{
		Customer customer = new Customer();
		customer.setID(result.getInt("CustomerId"));
		customer.setEmail(result.getString("Email"));
		customer.setName(result.getString("FullName"));
		customer.setPhoneNumber(result.getString("PhoneNumber"));
		return customer;
	}
	
	public void createCustomer(CustomerDTO newCustomer){
		String sql = "INSERT INTO customer (FullName, Email, PhoneNumber) VALUES (?, ?, ?)";
		
		try(
				Connection conn = getConnection();
				PreparedStatement statement = conn.prepareStatement( sql , Statement.RETURN_GENERATED_KEYS )){
			statement.setString(1, newCustomer.getName());
			statement.setString(2, newCustomer.getEmail());
			statement.setString(3, newCustomer.getPhoneNumber());
			
			try {
				int affectedRows = statement.executeUpdate();
				if(affectedRows > 0) {
					try( ResultSet generatedKeys = statement.getGeneratedKeys()){
						if(generatedKeys.next()) {
							long newId = generatedKeys.getLong(1);
							System.out.println("New customer account created.\n\t" + newCustomer.getName() + ", ID: " + newId);
							logger.info("New customer account created.\n\t" + newCustomer.getName() + ", ID: " + newId);
						}
					} catch(Exception e) {
						e.printStackTrace();
					}
				}
			} catch(SQLException e) {
				System.out.println("New customer add failed.");
				logger.info("New customer add failed.\n" + e);
				e.printStackTrace();
			}
			
		} catch (SQLException e) {
			System.out.println("Connection failed.");
			logger.info("Connection failed.\n" + e);
			e.printStackTrace();
		}
	}
	
	public List<CustomerDTO> getAllCustomers(){
		String sql = "SELECT * FROM customer";
		
		List<CustomerDTO> customers = new ArrayList<>();
		
		try(Connection conn = getConnection();
				Statement statement = conn.createStatement();){
			ResultSet result = statement.executeQuery(sql);
			
			while(result.next()) {
				Customer c = mapCustomerRow(result);
				customers.add(mapper.toDto( c ));
			}
			logger.info("Successfully retreived all customers.");
			return customers;
		} catch (SQLException e) {
			System.out.println("Connection failed.");
			logger.info("Connection failed.\n" + e);
			e.printStackTrace();
		}
		return null;
	}
	
	public CustomerDTO getCustomer(int id) throws InvalidCustomerException{
		String sql = "SELECT * FROM customer WHERE CustomerId=?";
		
		try(
				Connection conn = getConnection();
				PreparedStatement statement = conn.prepareStatement( sql)){
			statement.setInt(1, id);
			
						
			try (ResultSet result = statement.executeQuery();){
				logger.info("Successfully checked if customer " + id + " exists.");
				if(result.next()) {
					Customer c = mapCustomerRow(result);
					return mapper.toDto(c);
				}
			} catch(Exception e) {
				System.out.println("Customer exisiting check error.");
				logger.info("Customer existing check error.");
				e.printStackTrace();
			}
			
		}catch(SQLException e) {
			System.out.println("Connection failed.");
			logger.info("Connection failed.\n" + e);
			e.printStackTrace();
		}
		throw new InvalidCustomerException("Customer " + id + " could not be found.");
	}
	
	public void createAccount(Account newAccount) {
		String sql = "INSERT INTO bank_account (CustomerId, AccountType, Balance, DateCreated, InterestRate) VALUES (?, ?, ?, ?, ?)";
		
		try(
				Connection conn = getConnection();
				PreparedStatement statement = conn.prepareStatement( sql , Statement.RETURN_GENERATED_KEYS )){
			statement.setInt(1, newAccount.getCustomerId());
			statement.setString(2, newAccount.getAccountType().name());
			statement.setDouble(3, newAccount.getAccountBalance());
			statement.setObject(4, newAccount.getDateCreated());
			statement.setDouble(5, newAccount.getInterestRate());
			
			try {
				int affectedRows = statement.executeUpdate();
				if(affectedRows > 0) {
					try( ResultSet generatedKeys = statement.getGeneratedKeys()){
						if(generatedKeys.next()) {
							long newId = generatedKeys.getLong(1);
							System.out.println("New account created.\n\tCustomer ID: " + newAccount.getCustomerId() + ", ID: " + newId);
							logger.info("New account created.\n\tCustomer ID: " + newAccount.getCustomerId() + ", ID: " + newId);
						}
					}
				}
			} catch(SQLException e) {
				System.out.println("New account add failed.");
				logger.info("New account add failed.");
				e.printStackTrace();
			}
		} catch (SQLException e) {
			System.out.println("Connection failed.");
			logger.info("Connection failed.\n" + e);
			e.printStackTrace();
		}
	}
	
	public Account getAccount(long id) throws InvalidAccountException{
		String sql = "SELECT * FROM bank_account WHERE AccountNumber=?";
		
		try(
				Connection conn = getConnection();
				PreparedStatement statement = conn.prepareStatement( sql)){
			statement.setLong(1, id);
			
						
			try (ResultSet result = statement.executeQuery();){
				logger.info("Successful check of if account " + id + " exists.");
				if(result.next()) {
					return mapAccountRow(result);
				}
			} catch(Exception e) {
				System.out.println("Account exisiting check error.");
				logger.info("Account exisiting check error.");
				e.printStackTrace();
			}
			
		}catch(SQLException e) {
			System.out.println("Connection failed.");
			logger.info("Connection failed.\n" + e);
			e.printStackTrace();
		}
		throw new InvalidAccountException("Account " + id + " could not be found.");
	}

	public AccountType getAccountType(long id) {
		String sql = "SELECT AccountType FROM bank_account WHERE AccountNumber=?";
		
		try(Connection conn = getConnection();
				PreparedStatement statement = conn.prepareStatement( sql )){
			statement.setLong(1, id);
			
			
			try (ResultSet result = statement.executeQuery();){
				if(result.next()) {
					logger.info("Successful retreival of type of account " + id);
					return AccountType.valueOf(result.getString("AccountType"));
				}
			} catch(Exception e) {
				System.out.println("Account exisiting check failed.");
				logger.info("Account exisiting check failed.");
				e.printStackTrace();
			}
			
		} catch (SQLException e) {
			System.out.println("Connection failed.");
			logger.info("Connection failed.\n" + e);
			e.printStackTrace();
		}
		return null;
	}
	
	public double getAccountBalance(long id) {
		String sql = "SELECT Balance FROM bank_account WHERE AccountNumber=?";
		
		try(Connection conn = getConnection();
				PreparedStatement statement = conn.prepareStatement( sql )){
			statement.setLong(1, id);
			
			
			try (ResultSet result = statement.executeQuery();){
				if(result.next()) {
					logger.info("Successful retreival of balance of account " + id);
					return result.getDouble("Balance");
				}
			} catch(Exception e) {
				System.out.println("Account exisiting check failed.");
				logger.info("Account exisiting check failed.");
				e.printStackTrace();
			}
			
		} catch (SQLException e) {
			System.out.println("Connection failed.");
			logger.info("Connection failed.\n" + e);
			e.printStackTrace();
		}
		return 0.0;
	}
	
	public void logTransaction(Connection conn, Transaction transaction) {
		String sql = "INSERT INTO bank_transaction (AccountNumber, TransactionType, Amount, TransactionReference, TransactionDate) VALUES (?, ?, ?, ?, ?)";
		
		try(
				PreparedStatement statement = conn.prepareStatement( sql , Statement.RETURN_GENERATED_KEYS )){
			statement.setLong(1, transaction.getAccountNumber());
			statement.setString(2, transaction.getTransactionType().name());
			statement.setDouble(3, transaction.getAmount());
			statement.setString(4, transaction.getTransactionRef());
			statement.setObject(5, transaction.getTransactionDate());
			
			try {
				int affectedRows = statement.executeUpdate();
				if(affectedRows > 0) {
					try( ResultSet generatedKeys = statement.getGeneratedKeys()){
						if(generatedKeys.next()) {
							long newId = generatedKeys.getLong(1);
							System.out.println("New transaction logged at " + transaction.getTransactionDate() + ".\n\t" + transaction.getTransactionRef() + ", ID: " + newId);
							logger.info("New transaction logged at " + transaction.getTransactionDate() + ".\n\t" + transaction.getTransactionRef() + ", ID: " + newId);
						}
					}
				}
			} catch(SQLException e) {
				System.out.println("New transaction log failed.");
				logger.info("New transaction log failed.");
				e.printStackTrace();
			}
			
		} catch (SQLException e) {
			System.out.println("Connection failed.");
			logger.info("Connection failed.\n" + e);
			e.printStackTrace();
		}
	}
	
	public void deposit(Connection conn, long id, double amount) throws SQLException{
		String sql = "UPDATE bank_account SET Balance = Balance + ? WHERE AccountNumber = ?";
		
		try(
				PreparedStatement statement = conn.prepareStatement( sql)){
				statement.setDouble(1, amount);
				statement.setLong(2, id);
						
			try{
				statement.executeUpdate();
				logger.info("Successful deposit of " + amount + " to account " + id);
			} catch(SQLException e) {
				System.out.println("Account balance update failed for account " + id);
				logger.info("Account balance update failed for account" + id);
				throw e;
			}
			
		}catch(SQLException e) {
			System.out.println("Statement creation failed.");
			logger.info("Statement creation failed.\n" + e);
			throw e;
		}
	}
	
	public void depositTransaction(long id, double amount) {
		try(Connection conn = getConnection();){
			this.deposit(conn, id, amount);
			this.logTransaction(conn, new Transaction(0, id, TransactionType.DEPOSIT, amount, id + "DX", LocalDateTime.now()));
		} catch (SQLException e) {
			System.out.println("Connection failed.");
			logger.info("Connection failed.\n" + e);
			e.printStackTrace();
		}
	}
	
	public void withdraw(Connection conn, long id, double amount) throws SQLException{
		String sql = "UPDATE bank_account SET Balance = Balance - ? WHERE AccountNumber = ?";
		
		try(
				PreparedStatement statement = conn.prepareStatement( sql)){
				statement.setDouble(1, amount);
				statement.setLong(2, id);
						
			try{
				statement.executeUpdate();
				logger.info("Successful withdrawl of " + amount + " from account " + id);
			} catch(SQLException e) {
				System.out.println("Account balance update failed for account " + id);
				logger.info("Account balance update failed for account" + id);
				throw e;
			}
			
		}catch(SQLException e) {
			System.out.println("Statement creation failed.");
			logger.info("Statement creation failed.\n" + e);
			throw e;
		}
	}
	
	public void withdrawlTransaction(long id, double amount) {
		try(Connection conn = getConnection();){
			this.withdraw(conn, id, amount);
			this.logTransaction(conn, new Transaction(0, id, TransactionType.DEPOSIT, amount, id + "WX", LocalDateTime.now()));
		} catch (SQLException e) {
			System.out.println("Connection failed.");
			logger.info("Connection failed.\n" + e);
			e.printStackTrace();
		}
	}
	
	public void transferTransaction(long id1, long id2, double amount) {
		try(Connection conn = getConnection()){
			conn.setAutoCommit(false);
			try{
				this.withdraw(conn, id1, amount);
				this.deposit(conn, id2, amount);
				this.logTransaction(conn, new Transaction(0, id1, TransactionType.TRANSFER, amount, id1 + "T" + id2, LocalDateTime.now()));
			} catch(SQLException e) {
				conn.rollback();
				throw e;
			}
			conn.commit();
			logger.info("Successful transfer: " + id1 + " -> " + amount + " -> " + id2);
		} catch (SQLException e) {
			System.out.println("Connection failed.");
			logger.info("Connection failed.\n" + e);
			e.printStackTrace();
		}
	}
	
	public Transaction mapTransactionRow(ResultSet result) throws SQLException{
		Transaction transaction = new Transaction();
		transaction.setTransactionId(result.getInt("TransactionId"));
		transaction.setTransactionDate(result.getObject("TransactionDate", LocalDateTime.class));
		transaction.setAccountNumber(result.getLong("AccountNumber"));
		transaction.setAmount(result.getDouble("Amount"));
		transaction.setTransactionType(TransactionType.valueOf(result.getString("TransactionType")));
		transaction.setTransactionRef(result.getString("TransactionReference"));
		
		return transaction;
	}
	
	public List<Transaction> getAccountTransactions(long id){
		String sql = "SELECT * FROM bank_transaction WHERE AccountNumber = ? OR TransactionReference REGEXP ?";
		
		List<Transaction> transactions = new ArrayList<>();
		
		try(Connection conn = getConnection();
				PreparedStatement statement = conn.prepareStatement(sql);){
			
			statement.setLong(1, id);
			statement.setString(2, "^[0-9]+T" + id + "$");
			ResultSet result = statement.executeQuery();
			
			while(result.next()) {
				transactions.add(mapTransactionRow(result));
			}
			logger.info("Successfully retreived transactions for account " + id);
			return transactions;
		} catch (SQLException e) {
			System.out.println("Connection failed.");
			logger.info("Connection failed.\n" + e);
			e.printStackTrace();
		}
		return null;
	}
	
	private Account mapAccountRow(ResultSet result) throws SQLException, InvalidAccountException{
		Account account;
		switch(result.getString("AccountType")) {
		case("SAVINGS"):
			account = new SavingsAccount();
			((SavingsAccount) account).setInterestRate(result.getDouble("InterestRate"));
			break;
		case("CURRENT"):
			account = new CurrentAccount();
			break;
		default:
			throw new InvalidAccountException("Account lacks a type!");
		}
		
		account.setAccountBalance(result.getDouble("Balance"));
		account.setAccountNumber(result.getLong("AccountNumber"));
		account.setCustomerId(result.getInt("CustomerId"));
		account.setDateCreated(result.getObject("DateCreated", LocalDate.class));
		return account;
	}
	
	public List<Account> getCustomerAccounts(int id){
		String sql = "SELECT * FROM bank_account WHERE CustomerId = ?";
		List<Account> accounts = new ArrayList<>();
		
		try(Connection conn = getConnection();
				PreparedStatement statement = conn.prepareStatement(sql);){
			
			statement.setInt(1, id);
			ResultSet result = statement.executeQuery();
			
			while(result.next()) {
				try{
					accounts.add(mapAccountRow(result));
					logger.info("Successfully retreived accounts for customer " + id);
				} catch(InvalidAccountException e) {
					System.out.println("An account associated with customer " + id + " lacks a valid type!");
					logger.info("An account associated with customer " + id + " lacks a valid type!");
					e.printStackTrace();
				} catch (SQLException e) {
					System.out.println("An account associated with customer " + id + " lacks a valid structure!");
					logger.info("An account associated with customer " + id + " lacks a valid structure!");
					e.printStackTrace();
				}
			}
			return accounts;
		} catch (SQLException e) {
			System.out.println("Connection failed.");
			logger.info("Connection failed.\n" + e);
			e.printStackTrace();
		}
		return null;
	}
	
	public static void main(String[] args) {
		DatabaseConnection dbc = new DatabaseConnection();
		//Connection conn = dbc.getConnection();
		
		//dbc.createCustomer(new CustomerDTO(0, "Nitori Kawashiro", "nitori@kappanet.com", "+81-080-152-5524"));
		
		//dbc.logTransaction(new Transaction(0, 2, TransactionType.DEPOSIT, 20.00, "2wX", LocalDateTime.now()));
	}
}
