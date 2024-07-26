package com.example.SpringSecurity.service;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.SpringSecurity.entity.Customer;
import com.example.SpringSecurity.repository.CustomerRepository;

import io.github.classgraph.Resource;
import io.jsonwebtoken.lang.Arrays;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceImplTest {

	@Mock
	private CustomerRepository customerRepository;
	@InjectMocks
	private CustomerServiceImpl customerServiceImpl;// el @injectMocks debe ser sobre la implementacion "CustomerServiceImpl" ,no sobre la interfaz.
	@Captor
	private ArgumentCaptor<String> captor;
	
	private Customer customer1, customer2, customer3;

	
	@BeforeEach
	void initTest() {
		customer1 = new Customer();
		customer1.setId("1");
		customer1.setName("John Doe");
		customer1.setContact("johnDoe@gmail.com");

		customer2 = new Customer();
		customer2.setId("2");
		customer2.setName("vins laviana");
		customer2.setContact("vins@gmail.com");

		customer3 = new Customer();
		customer3.setId("3");
		customer3.setName("pepito");
		customer3.setContact("pepito@gmail.com");
	}

	
	
	@Test
	@DisplayName("*getCustomerByNameTest***get customer filter by name")
	void getCustomerByNameTest() {
		//simulation
		when(customerRepository.getCustomerByName(anyString())).thenReturn(Optional.of(customer1));
		//service call
		Optional<Customer> customerResponse=customerServiceImpl.getCustomerByName("John Doe");
		//assert
		assertAll("customer",
			    () -> assertTrue(customerResponse.isPresent(), "Customer should be present"),
			    () -> assertEquals("1", customerResponse.get().getId(), "ID should be 1"),
			    () -> assertEquals("John Doe", customerResponse.get().getName(), "Name should be John Doe")
			);
		//verify
        verify(customerRepository, times(1)).getCustomerByName("John Doe");
	}
	
	
	
	//esto es una prueba de ParameterizedTest, se ejecuta tantas veces como parametros tenga en ValueSource
	@ParameterizedTest(name = "{index} =>get customer filter by name ={0}")
	@ValueSource(strings = { "John Doe", "vins laviana", "pepito" })
	void getCustomerByNameParameterizedTest(String name) {
		Optional<Customer> customerResponse;
		// simulation
		if (name.equals("John Doe")) {
			when(customerRepository.getCustomerByName(name)).thenReturn(Optional.of(customer1));
			// service call
			customerResponse = customerServiceImpl.getCustomerByName(name);
		} else if (name.equals("vins laviana")) {
			when(customerRepository.getCustomerByName(name)).thenReturn(Optional.of(customer2));
			// service call
			customerResponse = customerServiceImpl.getCustomerByName(name);
		} else {
			when(customerRepository.getCustomerByName(name)).thenReturn(Optional.of(customer3));
			// service call
			customerResponse = customerServiceImpl.getCustomerByName(name);
		}
		// verify
		verify(customerRepository, times(1)).getCustomerByName(name);
	}
	
	
	
	//esto es una prueba de ParameterizedTest, se ejecuta tantas veces como parametros tenga en ValueSource
	//pero los datos se sacan de un fichero de recursos, actualmente solo hay un elemento por linea, por lo que en cada
	//ejecucion solo se carga un elemento, pero se pueden cargar mas elementos en cada ejecucion añadiendo mas elementos a la linea 
	//ejemplo:en el fichero csv por cada linea elementos separados por coma= 1,john doe,johnDoe@gmail.com
	//el metodo quedaria asi: getCustomerByNameParameterizedCsvFileSourceTest(String id, String name, String contacto)
	@ParameterizedTest(name = "{index} =>get customer filter by name ={0}")
	@CsvFileSource(resources="../resources/data.csv" )
	void getCustomerByNameParameterizedCsvFileSourceTest(String name) {
		Optional<Customer> customerResponse;
		// simulation
		if (name.equals("John Doe")) {
			when(customerRepository.getCustomerByName(name)).thenReturn(Optional.of(customer1));
			// service call
			customerResponse = customerServiceImpl.getCustomerByName(name);
		} else if (name.equals("vins laviana")) {
			when(customerRepository.getCustomerByName(name)).thenReturn(Optional.of(customer2));
			// service call
			customerResponse = customerServiceImpl.getCustomerByName(name);
		} else {
			when(customerRepository.getCustomerByName(name)).thenReturn(Optional.of(customer3));
			// service call
			customerResponse = customerServiceImpl.getCustomerByName(name);
		}
		// verify
		verify(customerRepository, times(1)).getCustomerByName(name);
	}
	
	
	
	//esto es una prueba de ParameterizedTest, se ejecuta tantas veces como parametros tenga en ValueSource
	//pero los datos se sacan de un metodo que devuelve una lista	@ParameterizedTest(name = "{index} =>get customer filter by name ={0}")
	@MethodSource("exampleList()")
	void getCustomerByNameParameterizedMethodSourceTest(String name) {
		Optional<Customer> customerResponse;
		// simulation
		if (name.equals("John Doe")) {
			when(customerRepository.getCustomerByName(name)).thenReturn(Optional.of(customer1));
			// service call
			customerResponse = customerServiceImpl.getCustomerByName(name);
		} else if (name.equals("vins laviana")) {
			when(customerRepository.getCustomerByName(name)).thenReturn(Optional.of(customer2));
			// service call
			customerResponse = customerServiceImpl.getCustomerByName(name);
		} else {
			when(customerRepository.getCustomerByName(name)).thenReturn(Optional.of(customer3));
			// service call
			customerResponse = customerServiceImpl.getCustomerByName(name);
		}
		// verify
		verify(customerRepository, times(1)).getCustomerByName(name);
	}
	
	private static List<String>exampleList(){
		return List.of("John Doe", "vins laviana", "pepito");
	}
	
	
	
	@Test
	@DisplayName("*getCustomerByIdTest***get customer filter by id")
 	void getCustomerByIdTest() {
		//simulation
		when(customerRepository.getCustomerById(anyString())).thenReturn(Optional.of(customer2));
		//service call
		Optional<Customer> customerResponse=customerServiceImpl.getCustomerById("2");
		//assert
		//La principal ventaja de usar assertAll es que todas las afirmaciones dentro de la agrupación se ejecutan, 
		//incluso si alguna falla. Esto permite obtener un informe completo de todas las fallas en lugar de detener 
		//la prueba en la primera falla, lo que facilita el diagnóstico y la depuración de errores.
		assertAll("customer",
			    () -> assertTrue(customerResponse.isPresent(), "Customer should be present"),
			    () -> assertEquals("2", customerResponse.get().getId(), "ID should be 1"),
			    () -> assertEquals("vins laviana", customerResponse.get().getName(), "Name should be John Doe")
			);
		//verify
        verify(customerRepository, times(1)).getCustomerById("2");
	}
	
	
	
	//Test para validar argumentos que se pasan a metodos
	@Test
	@DisplayName("*getCustomerByIdTest***get customer filter by id")
 	void getCustomerByIdTest_argumentCaptorTest() {
		//simulation
		when(customerRepository.getCustomerById(anyString())).thenReturn(Optional.of(customer2));
		//service call
		Optional<Customer> customerResponse=customerServiceImpl.getCustomerById("2");
		//argumentCaptor
		//HAY DOS FORMES DE HACELO, UNA YE ESTA DE ABAJO  LA OTRA YE CON UNA ANOTACION, LA LINEA SIGUIENTE SE COMENTA PARA QUE FUNCIONE LA ANOTACION
		//ArgumentCaptor<String> captor= ArgumentCaptor.forClass(String.class);// el String.class YE POR EL TIPO DE DATO QUE LLEGA POR PARAMETRO
		//verify
		verify(customerRepository).getCustomerById(captor.capture());//VA A CAPTURAR EL ARGUMENTO QUE LE LLEGA AL METODO DEL REPOSITORY
        verify(customerRepository, times(1)).getCustomerById("2");
		//assert
		assertAll("customer",
			    () -> assertTrue(customerResponse.isPresent(), "Customer should be present"),
			    () -> assertEquals("2", customerResponse.get().getId(), "ID should be 1"),
			    () -> assertEquals("vins laviana", customerResponse.get().getName(), "Name should be John Doe"),
		        () -> assertEquals("2", captor.getValue(), "the parameter is: 2")//RECOJO EL VALOR DEL PARAMETRO Y COMPARO CON "2"
			);
	}
	
	
	
	@Test
	@DisplayName("*getAllCustomersTest***get all customers")
	void getAllCustomersTest() {
		//init list
		Customer[] customerArray = { customer1,customer2,customer3 };
		ArrayList<Customer> customerList = new ArrayList<>(List.of(customerArray));
		//simulation
		when(customerRepository.findAll()).thenReturn(customerList);
		//service call.
		List<Customer> customerResponse=customerServiceImpl.getAllCustomers();
		//assert
		assertEquals(3, customerResponse.size(), "size should be 3");
		//verify
        verify(customerRepository, times(1)).findAll();

	}	
	
	
	
	
	
	
	
	
	
	/*
	 * *****NOTAS****
	 * 
	 * **1**
	 * EL 
	 * when(customerRepository.findAll()).thenThrow(Exception.class); 
	 * SE UTILIZA CUANDO EL METODO A TESTEAR RETORNA UN TIPO DE DATO
	 * PERO SI EL METODO A TESTEAR ES DE TIPO VOID NO SE PUEDE PROBAR EXCEPCIONES ASI DEBERIA SER ALGO ASI:
	 * doThrow(Exception.class).when(customerRepository).metodoVoid();
	 * 
	 * luego se hace el assert
	 * 
	 *	 assertThrows(Exception.class, ()->{
	 *      	service.metodovoiblalva();
	 *   })
	 * 
	 */
	
	
}
